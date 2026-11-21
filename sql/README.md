# SQL Interview Problem-Solving Guide

This folder is a practical SQL interview course built from:

- `queries.sql` - 20 worked interview problems with heavily commented solutions.
- `The Complete 12 SQL Patterns Masterclass Handbook.pdf` - the pattern-based mental model, visual traces, reusable templates, and production edge cases.
- `The 12 SQL Patterns Practice Workbook.pdf` - 24 progressive warm-up and challenge problems.
- `The SQL Functions & Window Mechanics Visual Reference.pdf` - execution order, windows, frames, ranking, offsets, conditional aggregation, NULL behavior, recursion, and dialect differences.

The goal is not to memorize query shapes. The goal is to look at a prompt, identify the **grain**, choose the **pattern**, build visible helper columns, and only then write the final filter or aggregation.

---

## 1. The interview method: turn words into rows

Before writing SQL, answer these five questions:

1. **What is one input row?**  
   One transaction, login, employee, event, order line, or daily metric?
2. **What should one output row represent?**  
   One user, one department, one day, one session, or one streak?
3. **Which rows belong together?**  
   This becomes `PARTITION BY`, `GROUP BY`, or a join key.
4. **Do I need to preserve rows or collapse them?**  
   `GROUP BY` collapses; a window function calculates across rows while keeping them.
5. **What happens at the boundaries?**  
   First row has no previous value, a user may have no activity, a denominator may be zero, and dates may be missing.

### Prompt words → likely pattern

| Prompt wording | Pattern to consider | Main mechanism |
|---|---|---|
| latest, first, one row per user | Deduplication | `ROW_NUMBER()` |
| cumulative, running, balance to date | Running total | `SUM() OVER` |
| month-over-month, year-over-year | Period growth | `LAG()` |
| consecutive, streak, missing IDs, contiguous | Gaps and islands | row number + stable group key |
| session, inactivity timeout | Sessionization | `LAG()` + running `SUM()` |
| funnel, conversion, step 1 → step 2 | Funnel analysis | conditional aggregation |
| cohort, retained on day 1, month 0 | Retention | cohort + conditional counts |
| top 3 per department, nth highest | Top-N per group | `DENSE_RANK()` or `ROW_NUMBER()` |
| columns by status/month/category | Pivot/cross-tab | `CASE` inside aggregate |
| manager, previous day, pairs in same order | Self-join | same table with aliases |
| all direct and indirect reports | Hierarchy | recursive CTE |
| rolling, moving average, prior 7 days | Sliding window | explicit `ROWS` or `RANGE` frame |

### The reusable CTE pipeline

Most advanced queries become easier when each CTE has one job:

```text
raw rows
   │
   ├─ CTE 1: normalize grain (deduplicate, truncate date, aggregate a day)
   │
   ├─ CTE 2: add helper columns (rank, lag, flag, group id)
   │
   ├─ CTE 3: collapse or enrich (group sessions, calculate streaks)
   │
   └─ final SELECT: apply the business filter and present the answer
```

Do not try to filter a window result in the same `WHERE` clause where it is created. SQL evaluates `WHERE` before window functions. Put the window expression in a CTE and filter in the outer query.

---

## 2. Logical execution order: visualize the engine

SQL is written top-to-bottom, but its logical processing is approximately:

| Step | Clause | What happens |
|---:|---|---|
| 1 | `FROM` / `JOIN` | Source tables are combined into a working row set. |
| 2 | `WHERE` | Individual raw rows are removed. |
| 3 | `GROUP BY` / `HAVING` | Rows collapse into one row per group. |
| 4 | Window functions | `RANK`, `LAG`, running totals, and frames inspect rows without collapsing them. |
| 5 | `SELECT` / `DISTINCT` | Expressions and aliases are evaluated; duplicates may be removed. |
| 6 | `ORDER BY` / `LIMIT` | The final result is sorted and sliced. |

### `GROUP BY` versus a window function

Input:

| department | employee | salary |
|---|---|---:|
| Engineering | Ana | 100 |
| Engineering | Ben | 80 |

`GROUP BY department` produces one row:

| department | `AVG(salary)` |
|---|---:|
| Engineering | 90 |

`AVG(salary) OVER (PARTITION BY department)` preserves both employees:

| department | employee | salary | department average |
|---|---|---:|---:|
| Engineering | Ana | 100 | 90 |
| Engineering | Ben | 80 | 90 |

Use `GROUP BY` when the output grain is the group. Use `OVER` when the output still needs the original rows.

---

## 3. Window functions: the mechanics you must know

The general shape is:

```sql
FUNCTION(value) OVER (
    PARTITION BY grouping_columns
    ORDER BY sequence_columns
    ROWS BETWEEN frame_start AND frame_end
)
```

- `PARTITION BY` creates independent mini-tables but does **not** remove rows.
- `ORDER BY` defines the direction in which “previous”, “next”, and running calculations work.
- `ROWS` counts physical rows.
- `RANGE` uses the value of the ordering column, which is useful for calendar intervals.

### Ranking functions

For salaries `150, 150, 140, 120`:

| salary | `ROW_NUMBER()` | `RANK()` | `DENSE_RANK()` |
|---:|---:|---:|---:|
| 150 | 1 | 1 | 1 |
| 150 | 2 | 1 | 1 |
| 140 | 3 | 3 | 2 |
| 120 | 4 | 4 | 3 |

- Use `ROW_NUMBER()` for exactly one deterministic row, such as the latest record.
- Use `RANK()` when ties should consume positions and create gaps.
- Use `DENSE_RANK()` when ties share a salary tier, such as top three unique salaries.
- Add a unique tie-breaker (`id DESC`) to `ROW_NUMBER()` whenever timestamps can tie.

### Offset functions

| Function | Meaning | Boundary result |
|---|---|---|
| `LAG(value, 1)` | Value one row earlier | `NULL` on the first row |
| `LEAD(value, 1)` | Value one row later | `NULL` on the last row |
| `FIRST_VALUE(value)` | First value in the frame | First row's value |
| `LAST_VALUE(value)` | Last value in the frame | Often the current row unless the frame is extended |

For the true last value across a partition:

```sql
LAST_VALUE(revenue) OVER (
    PARTITION BY region
    ORDER BY revenue_month
    ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING
)
```

### Window-frame visual

For current row **Day 5**:

| Frame | Rows included |
|---|---|
| `ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW` | Days 1–5 |
| `ROWS BETWEEN 2 PRECEDING AND CURRENT ROW` | Days 3–5 |
| `ROWS BETWEEN 6 PRECEDING AND CURRENT ROW` | Days 1–5 when only five exist; up to seven rows later |
| `ROWS BETWEEN 7 PRECEDING AND 1 PRECEDING` | Previous seven rows, excluding today |
| `ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING` | Entire partition |

`ROWS` and `RANGE` are not interchangeable. If two rows share a date, `RANGE` treats them as peers; `ROWS` moves one physical row at a time. For a strict row-by-row running total, write the `ROWS` frame explicitly. For a calendar interval over sparse dates, use a `RANGE` interval where the dialect supports it.

---

## 4. NULL, counting, and safe arithmetic

### Counting after a `LEFT JOIN`

`COUNT(*)` counts the preserved left row even when the right side did not match. To count matched child records, count a nullable right-side key:

```sql
COUNT(order_id)                  -- matched orders only
COUNT(DISTINCT user_id)          -- unique non-NULL users
COUNT(CASE WHEN status = 'PAID' THEN 1 END)
```

`COUNT(CASE WHEN ... THEN 1 END)` works because non-matching rows produce `NULL`, and `COUNT(expression)` ignores `NULL`. Do not add `ELSE 0` to that form: zero is non-NULL and would count every row.

For numeric pivots, use:

```sql
SUM(CASE WHEN status = 'PAID' THEN amount ELSE 0 END)
```

### Safe percentages

```sql
ROUND(
    numerator * 100.0 / NULLIF(denominator, 0),
    2
)
```

- `100.0` prevents integer division in engines where both operands are integers.
- `NULLIF(denominator, 0)` converts a zero denominator to `NULL` rather than throwing an error.
- `COALESCE(value, 0)` turns a missing metric into zero when that is the intended business meaning.

### `NOT IN` versus `NOT EXISTS`

If a subquery can return `NULL`, `NOT IN` can return no rows because comparisons with `NULL` are unknown:

```sql
-- Safer anti-join
WHERE NOT EXISTS (
    SELECT 1
    FROM churned_users c
    WHERE c.user_id = u.user_id
)
```

---

## 5. The 12 patterns

Each pattern below includes: when to use it, the visual transformation, a reusable construction, an interview example, and the edge cases to check.

### Pattern 1: Deduplication and one row per entity

**Use when:** a user, subscription, or entity has multiple versions and the output requires the first or latest one.

**Visual transformation**

```text
subscriptions
user  changed_at           plan       rn
U1    2026-01-10 09:00     Basic       2
U1    2026-02-01 10:00     Pro         1  ← keep
U2    2026-01-04 12:00     Basic       1  ← keep
```

**Reusable template**

```sql
WITH ranked AS (
    SELECT
        s.*,
        ROW_NUMBER() OVER (
            PARTITION BY user_id
            ORDER BY changed_at DESC, sub_id DESC
        ) AS row_num
    FROM subscriptions s
)
SELECT user_id, plan_name, changed_at
FROM ranked
WHERE row_num = 1;
```

The partition resets numbering for each user. The descending order puts the newest record first. The ID tie-breaker makes the result deterministic.

**Interview variant: second highest salary**

```sql
SELECT salary
FROM (
    SELECT
        salary,
        DENSE_RANK() OVER (ORDER BY salary DESC) AS salary_rank
    FROM Employee
) ranked_salaries
WHERE salary_rank = 2;
```

`DENSE_RANK` returns the second **distinct** salary and naturally returns no row when none exists. If the required result must be one row containing `NULL`, wrap this query in a scalar aggregate or use a database-specific outer projection.

**Source query:** `queries.sql` problems 1 and 8; workbook 1A and 1B.

**Edge cases:** duplicate timestamps, duplicate emails, whether “second” means second row or second distinct value, and whether a delete should be previewed with a `SELECT` first.

---

### Pattern 2: Running totals and cumulative metrics

**Use when:** the value should accumulate from the beginning up to the current row.

**Visual transformation**

| date | signed amount | frame | running balance |
|---|---:|---|---:|
| Jan 1 | 100 | Jan 1 | 100 |
| Jan 2 | -30 | Jan 1–Jan 2 | 70 |
| Jan 3 | 50 | Jan 1–Jan 3 | 120 |

```sql
SELECT
    account_id,
    tx_id,
    tx_date,
    SUM(
        CASE
            WHEN tx_type = 'DEPOSIT' THEN amount
            ELSE -amount
        END
    ) OVER (
        PARTITION BY account_id
        ORDER BY tx_date, tx_id
        ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
    ) AS running_balance
FROM transactions
ORDER BY account_id, tx_date, tx_id;
```

The `CASE` normalizes withdrawals before the window runs. `tx_id` is needed when two transactions share a date.

**Milestone variant:** aggregate product sales to one row per product and date first, compute a cumulative revenue, then filter the first date where the cumulative amount reaches `$10,000`.

**Source query:** `queries.sql` problem 3; workbook 2A and 2B.

**Edge cases:** same-day ordering, withdrawals stored as positive values, resetting per account/product, and duplicate dates. If same-day rows need strict sequence, use `ROWS` plus a unique order key.

---

### Pattern 3: MoM and YoY growth

**Use when:** the current period must be compared with a prior period.

**Visual transformation**

| month | MAU | previous MAU | formula | growth |
|---|---:|---:|---|---:|
| Jan | 100 | `NULL` | unavailable | `NULL` |
| Feb | 125 | 100 | `(125-100)/100` | 25% |
| Mar | 150 | 125 | `(150-125)/125` | 20% |

```sql
WITH monthly_mau AS (
    SELECT
        DATE_TRUNC('month', login_date) AS month_start,
        COUNT(DISTINCT user_id) AS mau
    FROM app_logins
    GROUP BY DATE_TRUNC('month', login_date)
),
with_previous AS (
    SELECT
        month_start,
        mau,
        LAG(mau) OVER (ORDER BY month_start) AS previous_mau
    FROM monthly_mau
)
SELECT
    month_start,
    mau,
    ROUND(
        (mau - previous_mau) * 100.0 / NULLIF(previous_mau, 0),
        2
    ) AS mom_pct
FROM with_previous
ORDER BY month_start;
```

For YoY same-month comparison, partition by month number and order by year, or use `LAG(revenue, 12)` only when the monthly series is complete.

**Source query:** workbook 3A and 3B; handbook Pattern 3.

**Edge cases:** missing months, zero prior revenue, incomplete first period, fiscal calendars, and seasonality. A missing month means the previous row may not actually be the previous calendar month; use a date spine when that distinction matters.

---

### Pattern 4: Gaps and islands

**Use when:** consecutive values need to be grouped into streaks or gaps.

#### Consecutive integer/date values

For values `1, 2, 3, 7, 8, 12`:

| value | row number | value - row number | island |
|---:|---:|---:|---|
| 1 | 1 | 0 | A |
| 2 | 2 | 0 | A |
| 3 | 3 | 0 | A |
| 7 | 4 | 3 | B |
| 8 | 5 | 3 | B |
| 12 | 6 | 6 | C |

```sql
WITH islands AS (
    SELECT
        seat_id,
        seat_id - ROW_NUMBER() OVER (ORDER BY seat_id) AS island_id
    FROM available_seats
)
SELECT
    MIN(seat_id) AS start_seat,
    MAX(seat_id) AS end_seat,
    COUNT(*) AS block_size
FROM islands
GROUP BY island_id
ORDER BY start_seat;
```

The subtraction is constant while values are consecutive, so that constant becomes a group key.

#### Calendar login streaks

For dates, use date arithmetic (`login_date - row_number days` in PostgreSQL-style SQL) after removing duplicate user/date rows. Then group by `(user_id, island_id)` and calculate `MIN`, `MAX`, and `COUNT`.

**Source query:** `queries.sql` problems 5 and 16; workbook 4A and 4B.

**Edge cases:** duplicate dates break the row-number math, and “consecutive matches” may mean consecutive rows rather than consecutive calendar dates. The workbook's winning-streak problem deliberately uses match sequence, not dates.

---

### Pattern 5: Sessionization

**Use when:** events belong to the same session until the inactivity gap exceeds a timeout.

**Visual transformation**

| user | click time | gap from previous | new session flag | session id |
|---|---|---:|---:|---:|
| U1 | 09:00 | — | 1 | 1 |
| U1 | 09:08 | 8 min | 0 | 1 |
| U1 | 09:40 | 32 min | 1 | 2 |
| U1 | 09:45 | 5 min | 0 | 2 |

```sql
WITH event_gaps AS (
    SELECT
        user_id,
        click_ts,
        LAG(click_ts) OVER (
            PARTITION BY user_id
            ORDER BY click_ts
        ) AS previous_click
    FROM clicks
),
session_flags AS (
    SELECT
        user_id,
        click_ts,
        CASE
            WHEN previous_click IS NULL THEN 1
            WHEN EXTRACT(EPOCH FROM (click_ts - previous_click)) > 900 THEN 1
            ELSE 0
        END AS is_new_session
    FROM event_gaps
),
numbered_sessions AS (
    SELECT
        user_id,
        click_ts,
        SUM(is_new_session) OVER (
            PARTITION BY user_id
            ORDER BY click_ts
            ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
        ) AS session_id
    FROM session_flags
)
SELECT
    user_id,
    session_id,
    MIN(click_ts) AS session_start,
    MAX(click_ts) AS session_end,
    COUNT(*) AS event_count
FROM numbered_sessions
GROUP BY user_id, session_id;
```

The flag marks boundaries; the running sum turns boundaries into a stable session number; the final `GROUP BY` collapses events into session summaries.

**Source:** workbook 5A and 5B; handbook Pattern 5.

**Edge cases:** exactly-at-timeout behavior (`>` versus `>=`), duplicate timestamps, and whether the timeout is 15 or 30 minutes. For bounce rate, aggregate sessions first, then count sessions whose `event_count = 1`.

---

### Pattern 6: Funnel analysis

**Use when:** users must be counted at multiple stages, often in a required order.

**Visual transformation**

```text
events
   ├─ first view per user
   ├─ first cart per user
   └─ first purchase per user
          │
          └─ keep only timestamps that satisfy view <= cart <= purchase
```

```sql
WITH user_steps AS (
    SELECT
        user_id,
        MIN(CASE WHEN event_name = 'view' THEN event_time END) AS view_time,
        MIN(CASE WHEN event_name = 'cart' THEN event_time END) AS cart_time,
        MIN(CASE WHEN event_name = 'purchase' THEN event_time END) AS purchase_time
    FROM product_events
    GROUP BY user_id
)
SELECT
    COUNT(view_time) AS viewers,
    COUNT(CASE WHEN cart_time >= view_time THEN 1 END) AS cart_users,
    COUNT(CASE
              WHEN cart_time >= view_time
               AND purchase_time >= cart_time
              THEN 1
         END) AS purchasers,
    ROUND(
        COUNT(CASE WHEN cart_time >= view_time
                   AND purchase_time >= cart_time THEN 1 END) * 100.0
        / NULLIF(COUNT(view_time), 0),
        2
    ) AS conversion_pct
FROM user_steps;
```

`MIN(CASE...)` pivots multiple event rows into one row per user. Conditions in the final aggregate enforce strict sequence. If repeated events are possible, count users, not event rows.

**Source:** handbook Pattern 6; workbook 6A and 6B.

**Edge cases:** a purchase before a cart is not a valid conversion, duplicate events, missing stages, and whether the denominator is all signups or only users who reached the preceding stage.

---

### Pattern 7: Retention cohorts

**Use when:** users are grouped by their first activity/install month and measured in later periods.

**Visual transformation**

```text
user U1 first invoice: Jan 2026 → cohort_month = Jan 2026
U1 activity: Jan, Feb, Apr
month index:             0    1    3
```

**Day-1/day-7 retention**

```sql
SELECT
    i.install_date,
    COUNT(DISTINCT i.user_id) AS cohort_size,
    ROUND(
        COUNT(DISTINCT CASE
            WHEN a.active_date = i.install_date + 1 THEN i.user_id
        END) * 100.0 / NULLIF(COUNT(DISTINCT i.user_id), 0),
        2
    ) AS day_1_pct,
    ROUND(
        COUNT(DISTINCT CASE
            WHEN a.active_date = i.install_date + 7 THEN i.user_id
        END) * 100.0 / NULLIF(COUNT(DISTINCT i.user_id), 0),
        2
    ) AS day_7_pct
FROM installs i
LEFT JOIN activity a
    ON a.user_id = i.user_id
GROUP BY i.install_date
ORDER BY i.install_date;
```

The `LEFT JOIN` preserves cohorts with zero retained users. Conditional distinct counts keep repeated activity from inflating retention.

**Month-index retention**

```sql
WITH user_cohorts AS (
    SELECT
        user_id,
        DATE_TRUNC('month', MIN(order_date)) AS cohort_month
    FROM orders
    GROUP BY user_id
),
activity_by_month AS (
    SELECT DISTINCT
        o.user_id,
        c.cohort_month,
        (
            (EXTRACT(YEAR FROM DATE_TRUNC('month', o.order_date))
             - EXTRACT(YEAR FROM c.cohort_month)) * 12
            + EXTRACT(MONTH FROM DATE_TRUNC('month', o.order_date))
            - EXTRACT(MONTH FROM c.cohort_month)
        ) AS month_number
    FROM orders o
    JOIN user_cohorts c ON c.user_id = o.user_id
)
SELECT
    cohort_month,
    month_number,
    COUNT(DISTINCT user_id) AS active_users,
    ROUND(
        COUNT(DISTINCT user_id) * 100.0
        / FIRST_VALUE(COUNT(DISTINCT user_id)) OVER (
            PARTITION BY cohort_month
            ORDER BY month_number
        ),
        2
    ) AS retention_pct
FROM activity_by_month
GROUP BY cohort_month, month_number
ORDER BY cohort_month, month_number;
```

**Source:** `queries.sql` problem 13; workbook 7A and 7B; handbook Pattern 7.

**Edge cases:** multiple events in one month, missing zero-activity months, users with activity before an install, and cohort denominator definition.

---

### Pattern 8: Top-N per group

**Use when:** the limit applies independently inside each department, category, or region.

```sql
WITH product_totals AS (
    SELECT
        category,
        product_name,
        SUM(revenue) AS total_revenue
    FROM sales
    GROUP BY category, product_name
),
ranked_products AS (
    SELECT
        product_totals.*,
        DENSE_RANK() OVER (
            PARTITION BY category
            ORDER BY total_revenue DESC
        ) AS revenue_rank
    FROM product_totals
)
SELECT category, product_name, total_revenue
FROM ranked_products
WHERE revenue_rank <= 2;
```

Use `DENSE_RANK` to include ties by distinct value. Use `ROW_NUMBER` when the requirement is exactly two rows and you have a deterministic tie-breaker.

**Source:** `queries.sql` problem 14; workbook 8A and 8B.

**Median variant:** rank salary ascending and descending within each department; rows where `ABS(rn_asc - rn_desc) <= 1` are the middle one or two rows. Average those rows to support both odd and even counts.

---

### Pattern 9: Pivot and cross-tab reports

**Use when:** row values such as status, month, or attribute key should become output columns.

```sql
SELECT
    store_id,
    COUNT(CASE WHEN status = 'COMPLETED' THEN 1 END) AS completed_count,
    COUNT(CASE WHEN status = 'CANCELLED' THEN 1 END) AS cancelled_count,
    COUNT(CASE WHEN status = 'RETURNED' THEN 1 END) AS returned_count,
    ROUND(
        COUNT(CASE WHEN status = 'CANCELLED' THEN 1 END) * 100.0
        / NULLIF(COUNT(*), 0),
        2
    ) AS cancel_rate_pct
FROM store_orders
GROUP BY store_id;
```

For amounts, use `SUM(CASE ... ELSE 0 END)`. For a string EAV table, `MAX(CASE WHEN attr_key = 'country' THEN attr_val END)` converts one key into one column.

**Source query:** `queries.sql` problem 9; workbook 9A and 9B; handbook Pattern 9.

**Edge cases:** whether missing values should be `NULL` or zero, duplicate EAV attributes, and whether status counts are rows or unique orders/users.

---

### Pattern 10: Self-joins

**Use when:** two logical roles come from one physical table.

**Employee-to-manager**

```sql
SELECT
    employee.name AS employee_name,
    employee.salary AS employee_salary,
    manager.name AS manager_name,
    manager.salary AS manager_salary
FROM Employee employee
JOIN Employee manager
    ON employee.ManagerId = manager.Id
WHERE employee.Salary > manager.Salary;
```

The table is read twice: once as the worker and once as the manager. An `INNER JOIN` excludes employees without a manager; use `LEFT JOIN` when the root employee must remain visible.

**Pairing products without mirrors**

```sql
SELECT
    a.product_id AS product_1,
    b.product_id AS product_2,
    COUNT(*) AS times_bought_together
FROM order_items a
JOIN order_items b
    ON a.order_id = b.order_id
   AND a.product_id < b.product_id
GROUP BY a.product_id, b.product_id
ORDER BY times_bought_together DESC
LIMIT 5;
```

The strict `<` prevents `(A,A)` and prevents both `(A,B)` and `(B,A)`.

**Source query:** `queries.sql` problem 2; workbook 10A and 10B.

**Edge cases:** duplicate product rows in an order, exact date adjacency versus previous available row, and `NULL` manager IDs.

---

### Pattern 11: Recursive CTEs and hierarchies

**Use when:** the depth is unknown and direct plus indirect descendants are required.

```sql
WITH RECURSIVE org_chart AS (
    -- Anchor: one root, level 0
    SELECT
        id,
        name,
        manager_id,
        0 AS hierarchy_level
    FROM Employee
    WHERE id = 1

    UNION ALL

    -- Recursive member: add children of every discovered row
    SELECT
        employee.id,
        employee.name,
        employee.manager_id,
        org_chart.hierarchy_level + 1
    FROM Employee employee
    JOIN org_chart
        ON employee.manager_id = org_chart.id
)
SELECT id, name, manager_id, hierarchy_level
FROM org_chart
WHERE hierarchy_level > 0
ORDER BY hierarchy_level, name;
```

**Visual expansion**

```text
Pass 0: Sarah (level 0)
Pass 1: ├─ David (level 1)
         └─ Mina  (level 1)
Pass 2:    └─ Priya (level 2)
Pass 3:       └─ Liam (level 3)
```

The anchor runs once. Each recursive pass joins employees to the rows found in the prior pass. Recursion stops when no new rows are produced. Use `UNION ALL` to preserve the tree and avoid unnecessary duplicate elimination. If cycles are possible, add a depth cap or a visited-path guard.

**Date spine**

```sql
WITH RECURSIVE date_spine AS (
    SELECT CAST('2026-01-01' AS DATE) AS calendar_date
    UNION ALL
    SELECT CAST(calendar_date + INTERVAL '1 day' AS DATE)
    FROM date_spine
    WHERE calendar_date < CAST('2026-01-31' AS DATE)
)
SELECT calendar_date
FROM date_spine;
```

A date spine is useful before a moving average when missing calendar days must count as zero.

**Source query:** `queries.sql` problems 17 and 18; workbook 11A and 11B; handbook Pattern 11.

---

### Pattern 12: Moving averages and sliding windows

**Use when:** a noisy time series must be smoothed over the current period plus prior periods.

First establish the correct grain. If the table has multiple visits per day, aggregate to one row per day before a 7-day average:

```sql
WITH daily_revenue AS (
    SELECT
        visit_date,
        SUM(amount) AS daily_total
    FROM customer_visits
    GROUP BY visit_date
),
rolling_calc AS (
    SELECT
        visit_date,
        daily_total,
        AVG(daily_total) OVER (
            ORDER BY visit_date
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ) AS rolling_7_day_avg,
        COUNT(*) OVER (
            ORDER BY visit_date
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ) AS day_count
    FROM daily_revenue
)
SELECT
    visit_date,
    daily_total,
    ROUND(rolling_7_day_avg, 2) AS rolling_7_day_avg
FROM rolling_calc
WHERE day_count = 7
ORDER BY visit_date;
```

The first six rows are intentionally excluded because they do not have a complete seven-row window. If missing dates must count as zero, create a date spine, `LEFT JOIN` daily totals onto it, and `COALESCE(daily_total, 0)` before applying the window.

**Calendar-time versus row-time**

```sql
SUM(amount) OVER (
    PARTITION BY account_id
    ORDER BY txn_date
    RANGE BETWEEN INTERVAL '30' DAY PRECEDING AND CURRENT ROW
) AS rolling_30_day_sum
```

`ROWS BETWEEN 29 PRECEDING` means the previous 29 records. `RANGE ... INTERVAL '30' DAY` means the previous 30 calendar days and is the right concept when days can be missing.

**Anomaly baseline:** use `ROWS BETWEEN 7 PRECEDING AND 1 PRECEDING` so today's spike is not included in its own baseline; require `COUNT(*) = 7` before comparing against `2.5 * prior_7_day_avg`.

**Source query:** `queries.sql` problems 6 and 19; workbook 12A and 12B; handbook Pattern 12.

---

## 6. Worked problems from `queries.sql`

The repository query file contains the following interview-ready problems. Use the comments in that file as the line-by-line implementation reference; use this section to choose the right pattern before opening the solution.

| `queries.sql` problem | Output goal | Pattern |
|---:|---|---|
| 1 | Second distinct highest salary | Deduplication/ranking |
| 2 | Employees earning more than their managers | Self-join |
| 3 | Cumulative transaction balance | Running total |
| 4 | Highest salary per department | Partitioned ranking |
| 5 | Users with three consecutive login days | Offset/consecutive dates |
| 6 | Seven-day rolling average | Moving window |
| 7 | Payment failure rate by day | Conditional aggregation |
| 8 | Keep the lowest-ID copy of each email | Deduplication |
| 9 | Monthly revenue pivot | Pivot/cross-tab |
| 10 | First and latest transaction dates | `MIN`/`MAX` aggregation |
| 11 | Third transaction per user | `ROW_NUMBER` |
| 12 | Difference from previous transaction | `LAG` |
| 13 | Missing integer ledger IDs | Recursive sequence + anti-join |
| 14 | January-to-February retention | Monthly cohort/self-join |
| 15 | Top three unique salaries per department | `DENSE_RANK` |
| 16 | Users with overlapping sessions | `LEAD` |
| 17 | Start/end/length of login streaks | Gaps and islands |
| 18 | All direct and indirect reports | Recursive hierarchy |
| 19 | Rolling 30-day account total | `RANGE` window |
| 20 | Historical rate active on a date | `LEAD` effective-end date |

### Two particularly reusable translations

#### First/latest row versus first/latest value

If only dates are needed:

```sql
SELECT
    user_id,
    MIN(transaction_date) AS first_transaction_date,
    MAX(transaction_date) AS last_transaction_date
FROM transactions
GROUP BY user_id;
```

If the amount or another column from the actual first row is needed, use two `ROW_NUMBER()` calculations and filter `ascending_rank = 1 OR descending_rank = 1`.

#### Effective-dated history

Rows with only an effective start date can be turned into half-open intervals:

```sql
WITH rate_history AS (
    SELECT
        account_type,
        interest_rate,
        effective_start_date,
        COALESCE(
            LEAD(effective_start_date) OVER (
                PARTITION BY account_type
                ORDER BY effective_start_date
            ),
            CAST('9999-12-31' AS DATE)
        ) AS effective_end_date
    FROM interest_rates
)
SELECT account_type, interest_rate
FROM rate_history
WHERE account_type = 'SAVINGS'
  AND CAST('2025-06-15' AS DATE) >= effective_start_date
  AND CAST('2025-06-15' AS DATE) < effective_end_date;
```

The interval is `[start, end)`: inclusive at the start and exclusive at the next change. This prevents two rates from being active at the same instant.

---

## 7. Query-by-query visual walkthrough

This appendix mirrors every problem in `queries.sql`. The visual line is the calculation plan; the SQL block is the compact solution. The longer comments in `queries.sql` explain the same solution line by line.

### 7.1 Second-highest salary

```text
Employee salaries → DENSE_RANK(descending) → keep rank 2 → second distinct salary
```

```sql
SELECT Salary
FROM (
    SELECT Salary,
           DENSE_RANK() OVER (ORDER BY Salary DESC) AS salary_rank
    FROM Employee
) ranked_salaries
WHERE salary_rank = 2;
```

`DENSE_RANK` means duplicate top salaries share rank 1 and do not consume rank 2.

### 7.2 Employees earning more than their managers

```text
Employee as worker ── ManagerId = manager.Id ── Employee as manager
       salary > manager salary → keep worker
```

```sql
SELECT e.Name AS Employee
FROM Employee e
JOIN Employee m ON e.ManagerId = m.Id
WHERE e.Salary > m.Salary;
```

The same physical table is treated as two logical tables. The inner join naturally excludes the top-level employee with no manager.

### 7.3 Cumulative transaction balance

```text
deposit/withdrawal rows → normalize to +/- amount
→ order by date → running SUM from first row to current row
```

```sql
SELECT
    TransactionDate,
    Amount,
    SUM(Amount) OVER (
        ORDER BY TransactionDate
        ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
    ) AS RunningBalance
FROM Transactions
ORDER BY TransactionDate;
```

If `Amount` stores withdrawals as positive values, use the `CASE` normalization shown in Pattern 2. Add a transaction ID to the order when dates can tie.

### 7.4 Highest salary in each department

```text
employees → partition by DepartmentId → rank salary descending
→ keep rank 1 → join department name
```

```sql
WITH ranked_employees AS (
    SELECT
        DepartmentId,
        Name AS EmployeeName,
        Salary,
        RANK() OVER (
            PARTITION BY DepartmentId
            ORDER BY Salary DESC
        ) AS salary_rank
    FROM Employee
)
SELECT
    d.Name AS Department,
    r.EmployeeName AS Employee,
    r.Salary
FROM ranked_employees r
JOIN Department d ON d.Id = r.DepartmentId
WHERE r.salary_rank = 1;
```

`RANK` includes all employees tied for the highest salary. Use `ROW_NUMBER` if exactly one winner is required.

### 7.5 Users with three consecutive login days

```text
each user's dates → next date + date after next
→ current + 1 day and current + 2 days → qualifying user
```

```sql
WITH next_logins AS (
    SELECT
        UserId,
        LoginDate,
        LEAD(LoginDate, 1) OVER (
            PARTITION BY UserId ORDER BY LoginDate
        ) AS next_day,
        LEAD(LoginDate, 2) OVER (
            PARTITION BY UserId ORDER BY LoginDate
        ) AS day_after_next
    FROM Logins
)
SELECT DISTINCT UserId
FROM next_logins
WHERE next_day = LoginDate + INTERVAL '1 day'
  AND day_after_next = LoginDate + INTERVAL '2 days';
```

`DISTINCT` prevents a four-day streak from returning the same user more than once. If duplicate login rows are possible, deduplicate `(UserId, LoginDate)` first.

### 7.6 Seven-day rolling average

```text
daily metric rows → current row + prior 6 rows → AVG
```

```sql
SELECT
    MetricDate,
    TotalVolume,
    AVG(TotalVolume) OVER (
        ORDER BY MetricDate
        ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
    ) AS Rolling7DayAvg
FROM DailyMetrics
ORDER BY MetricDate;
```

This assumes one row per calendar day. For a complete seven-day result only, add a `COUNT(*)` window and filter `day_count = 7` in an outer query.

### 7.7 Daily payment failure rate

```text
payment rows → group by day
→ failed rows become 1, all others 0 → failed count / all count
```

```sql
SELECT
    PaymentDate,
    ROUND(
        SUM(CASE WHEN Status = 'Failed' THEN 1 ELSE 0 END)
        / NULLIF(COUNT(*) * 1.0, 0),
        2
    ) AS FailureRate
FROM Payments
GROUP BY PaymentDate
ORDER BY PaymentDate;
```

The `CASE` creates the numerator without a second scan. `1.0` preserves the fractional result and `NULLIF` protects the denominator.

### 7.8 Keep one row per email

```text
users → partition by Email, order by Id ascending
→ rn = 1 is the lowest ID → keep it
```

```sql
WITH ranked_users AS (
    SELECT
        Id,
        Email,
        CreatedAt,
        ROW_NUMBER() OVER (
            PARTITION BY Email
            ORDER BY Id
        ) AS row_num
    FROM Users
)
SELECT Id, Email, CreatedAt
FROM ranked_users
WHERE row_num = 1;
```

This is a safe preview. A production delete should be tested with this result first and should use a transaction.

### 7.9 Monthly revenue pivot

```text
department/month rows → each CASE selects one month
→ SUM collapses one department into one wide row
```

```sql
SELECT
    DepartmentId,
    SUM(CASE WHEN Month = 'Jan' THEN Amount ELSE 0 END) AS Jan_Revenue,
    SUM(CASE WHEN Month = 'Feb' THEN Amount ELSE 0 END) AS Feb_Revenue,
    SUM(CASE WHEN Month = 'Mar' THEN Amount ELSE 0 END) AS Mar_Revenue
FROM Revenue
GROUP BY DepartmentId;
```

Each `CASE` is a column-specific filter. `ELSE 0` makes an absent month display as zero.

### 7.10 First and latest transaction dates

```text
transactions → group by UserId → MIN(date) and MAX(date)
```

```sql
SELECT
    UserId,
    MIN(TransactionDate) AS FirstTransactionDate,
    MAX(TransactionDate) AS LastTransactionDate
FROM Transactions
GROUP BY UserId;
```

This is the simplest correct solution when only dates are needed. To return the amount from the first or latest row, use the two `ROW_NUMBER` approach in `queries.sql`.

### 7.11 Third transaction per user

```text
transactions → partition by user → chronological row number
→ keep txn_number = 3
```

```sql
WITH numbered_transactions AS (
    SELECT
        TransactionId,
        UserId,
        TransactionDate,
        Amount,
        ROW_NUMBER() OVER (
            PARTITION BY UserId
            ORDER BY TransactionDate, TransactionId
        ) AS txn_number
    FROM Transactions
)
SELECT UserId, TransactionId, TransactionDate, Amount
FROM numbered_transactions
WHERE txn_number = 3;
```

Users with fewer than three rows disappear automatically. The ID tie-breaker makes the third row deterministic.

### 7.12 Difference from the previous transaction

```text
user transaction history → LAG(amount)
→ current amount - previous amount → first row is NULL
```

```sql
SELECT
    TransactionId,
    UserId,
    TransactionDate,
    Amount,
    LAG(Amount) OVER (
        PARTITION BY UserId
        ORDER BY TransactionDate, TransactionId
    ) AS PreviousAmount,
    Amount - LAG(Amount) OVER (
        PARTITION BY UserId
        ORDER BY TransactionDate, TransactionId
    ) AS AmountDifference
FROM Transactions
ORDER BY UserId, TransactionDate, TransactionId;
```

The first transaction has no predecessor, so `LAG` and the difference are `NULL`. Use `COALESCE` only if the business definition explicitly wants zero.

### 7.13 Missing IDs in a ledger

```text
MIN(Id) → recursively generate every ID through MAX(Id)
→ generated IDs NOT EXISTS in Ledger → missing IDs
```

```sql
WITH RECURSIVE sequence_generator AS (
    SELECT MIN(Id) AS expected_id
    FROM Ledger
    UNION ALL
    SELECT expected_id + 1
    FROM sequence_generator
    WHERE expected_id < (SELECT MAX(Id) FROM Ledger)
)
SELECT s.expected_id AS MissingId
FROM sequence_generator s
WHERE NOT EXISTS (
    SELECT 1
    FROM Ledger l
    WHERE l.Id = s.expected_id
);
```

`NOT EXISTS` is used here instead of `NOT IN` so a nullable value in the source cannot invalidate the anti-join. A recursive sequence needs a finite max and may need a recursion limit in some engines.

### 7.14 January-to-February user retention

```text
activity rows → one row per user/month
→ January rows LEFT JOIN same user's February row
→ count January users and matched February users
```

```sql
WITH monthly_active_users AS (
    SELECT DISTINCT
        UserId,
        DATE_TRUNC('month', ActivityDate) AS ActivityMonth
    FROM UserActivity
)
SELECT
    jan.ActivityMonth AS CohortMonth,
    COUNT(DISTINCT jan.UserId) AS Jan_Active_Users,
    COUNT(DISTINCT feb.UserId) AS Retained_In_Feb
FROM monthly_active_users jan
LEFT JOIN monthly_active_users feb
    ON feb.UserId = jan.UserId
   AND feb.ActivityMonth = jan.ActivityMonth + INTERVAL '1 month'
WHERE jan.ActivityMonth = DATE '2026-01-01'
GROUP BY jan.ActivityMonth;
```

The first CTE prevents repeated activity in one month from inflating either count. The left join preserves users who were not retained.

### 7.15 Top three unique salaries per department

```text
employees → DENSE_RANK within department → salary_rank <= 3
```

```sql
WITH ranked_salaries AS (
    SELECT
        DepartmentId,
        Name AS EmployeeName,
        Salary,
        DENSE_RANK() OVER (
            PARTITION BY DepartmentId
            ORDER BY Salary DESC
        ) AS salary_rank
    FROM Employee
)
SELECT
    d.Name AS Department,
    r.EmployeeName AS Employee,
    r.Salary
FROM ranked_salaries r
JOIN Department d ON d.Id = r.DepartmentId
WHERE r.salary_rank <= 3
ORDER BY Department, Salary DESC;
```

Equal salaries share one tier, so all employees in the third salary tier are included.

### 7.16 Users with overlapping sessions

```text
sessions per user → LEAD(next start time)
→ current end > next start → overlap
```

```sql
WITH next_sessions AS (
    SELECT
        SessionId,
        UserId,
        StartTime,
        EndTime,
        LEAD(StartTime) OVER (
            PARTITION BY UserId
            ORDER BY StartTime, SessionId
        ) AS NextStartTime
    FROM UserSessions
)
SELECT DISTINCT UserId
FROM next_sessions
WHERE EndTime > NextStartTime;
```

The strict `>` treats a session ending exactly when the next begins as non-overlapping. Use `>=` only if touching intervals count as overlap.

### 7.17 Login streak start, end, and length

```text
user dates → row number → date - row number = stable island key
→ group island → MIN, MAX, COUNT
```

```sql
WITH grouped_days AS (
    SELECT
        UserId,
        LoginDate,
        LoginDate
          - (ROW_NUMBER() OVER (
                PARTITION BY UserId ORDER BY LoginDate
            ) * INTERVAL '1 day') AS streak_group
    FROM (
        SELECT DISTINCT UserId, LoginDate
        FROM UserLogins
    ) unique_logins
)
SELECT
    UserId,
    MIN(LoginDate) AS StreakStartDate,
    MAX(LoginDate) AS StreakEndDate,
    COUNT(*) AS StreakLength
FROM grouped_days
GROUP BY UserId, streak_group
ORDER BY UserId, StreakStartDate;
```

The stable key is the same for every date in one consecutive run. The explicit `DISTINCT` protects the row-number math from duplicate daily logins.

### 7.18 All direct and indirect reports

```text
anchor manager level 0 → join children repeatedly
→ every discovered descendant with its hierarchy level
```

```sql
WITH RECURSIVE org_chart AS (
    SELECT Id, Name, ManagerId, 0 AS HierarchyLevel
    FROM Employee
    WHERE Id = 1
    UNION ALL
    SELECT e.Id, e.Name, e.ManagerId, oc.HierarchyLevel + 1
    FROM Employee e
    JOIN org_chart oc ON e.ManagerId = oc.Id
)
SELECT Id, Name, ManagerId, HierarchyLevel
FROM org_chart
WHERE HierarchyLevel > 0
ORDER BY HierarchyLevel, Name;
```

The anchor is the requested manager. The final filter removes the anchor and returns only direct and indirect reports.

### 7.19 Rolling 30-day account total

```text
account/date rows → partition by account
→ RANGE uses calendar values, not the previous 30 physical rows
```

```sql
SELECT
    AccountId,
    TxnDate,
    Amount,
    SUM(Amount) OVER (
        PARTITION BY AccountId
        ORDER BY TxnDate
        RANGE BETWEEN INTERVAL '30 days' PRECEDING AND CURRENT ROW
    ) AS Rolling30DaySum
FROM AccountTransactions
ORDER BY AccountId, TxnDate;
```

Use `RANGE` for a calendar interval. If the engine cannot apply interval ranges to the date type, create a date spine or use a correlated range join.

### 7.20 Historical interest rate at a point in time

```text
rate starts → LEAD(next start) creates end
→ target >= start AND target < end → active rate
```

```sql
WITH rate_history AS (
    SELECT
        AccountType,
        InterestRate,
        EffectiveStartDate,
        COALESCE(
            LEAD(EffectiveStartDate) OVER (
                PARTITION BY AccountType
                ORDER BY EffectiveStartDate
            ),
            DATE '9999-12-31'
        ) AS EffectiveEndDate
    FROM InterestRates
)
SELECT AccountType, InterestRate, EffectiveStartDate
FROM rate_history
WHERE AccountType = 'SAVINGS'
  AND DATE '2025-06-15' >= EffectiveStartDate
  AND DATE '2025-06-15' < EffectiveEndDate;
```

`LEAD` supplies the next change date. The last rate receives a far-future end date, and the half-open interval prevents adjacent records from both matching.

---

## 8. Workbook drills: practice in increasing difficulty

The workbook has two exercises for each pattern. Attempt each one before reading the matching solution in the PDF.

| Pattern | Warm-up | Challenge | Main skill |
|---:|---|---|---|
| 1 | Latest subscription plan per user | First product for repeat buyers | deterministic row selection |
| 2 | Account ledger balance | First date product reaches $10,000 | normalize sign and grain |
| 3 | Monthly active-user growth | Same-month YoY revenue | `LAG` and seasonality |
| 4 | Contiguous seat blocks | Longest winning streak | island keys |
| 5 | Session duration summary | Bounce rate | flags + session aggregation |
| 6 | Onboarding funnel by channel | Cart-to-payment duration | conditional milestones |
| 7 | Day-1/day-7 retention | Net dollar retention | cohorts and baseline |
| 8 | Top two products per category | Department median salary | top-N and middle rows |
| 9 | Store status breakdown | EAV attributes to columns | conditional pivot |
| 10 | Products bought together | Rising temperature days | self-join pair logic |
| 11 | Dynamic date spine | Team headcount under every manager | recursion |
| 12 | Three-month product rolling average | Seven-day anomaly threshold | explicit frames |

### Complete workbook query solutions with visualizations

The following section contains the SQL for every workbook drill. Try to write the helper CTE yourself first, then compare it with the solution.

#### 1A. Latest subscription plan per user

```text
subscription history → partition by user → newest timestamp and ID first
→ rn = 1 → current plan
```

```sql
WITH ranked_subscriptions AS (
    SELECT
        user_id,
        plan_name,
        changed_at,
        ROW_NUMBER() OVER (
            PARTITION BY user_id
            ORDER BY changed_at DESC, sub_id DESC
        ) AS row_num
    FROM subscriptions
)
SELECT user_id, plan_name, changed_at
FROM ranked_subscriptions
WHERE row_num = 1;
```

#### 1B. First product for repeat buyers

```text
orders → per-customer chronological row number + order count
→ keep first row where total_orders >= 2
```

```sql
WITH customer_orders AS (
    SELECT
        customer_id,
        product_id,
        order_date,
        ROW_NUMBER() OVER (
            PARTITION BY customer_id
            ORDER BY order_date, order_id
        ) AS row_num,
        COUNT(*) OVER (PARTITION BY customer_id) AS total_orders
    FROM orders
)
SELECT
    customer_id,
    product_id AS first_product_id
FROM customer_orders
WHERE row_num = 1
  AND total_orders >= 2;
```

#### 2A. Account ledger running balance

```text
transactions → withdrawals become negative
→ partition by account and order → cumulative SUM
```

```sql
SELECT
    account_id,
    tx_id,
    tx_date,
    SUM(
        CASE
            WHEN tx_type = 'DEPOSIT' THEN amount
            ELSE -amount
        END
    ) OVER (
        PARTITION BY account_id
        ORDER BY tx_date, tx_id
        ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
    ) AS running_balance
FROM transactions
ORDER BY account_id, tx_date, tx_id;
```

#### 2B. First date product revenue reaches $10,000

```text
sales → daily product revenue → cumulative product revenue
→ rows at/above 10,000 → earliest qualifying date
```

```sql
WITH daily AS (
    SELECT
        product_id,
        sale_date,
        SUM(revenue) AS day_revenue
    FROM product_sales
    GROUP BY product_id, sale_date
),
running AS (
    SELECT
        product_id,
        sale_date,
        SUM(day_revenue) OVER (
            PARTITION BY product_id
            ORDER BY sale_date
            ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
        ) AS cumulative_revenue
    FROM daily
)
SELECT
    product_id,
    MIN(sale_date) AS milestone_date
FROM running
WHERE cumulative_revenue >= 10000
GROUP BY product_id;
```

The daily CTE is essential: without it, multiple sales on one date would make the milestone operate at transaction grain rather than calendar-day grain.

#### 3A. Month-over-month active-user growth

```text
login events → one distinct user per month → monthly count
→ previous month's count → percentage change
```

```sql
WITH monthly_mau AS (
    SELECT
        DATE_TRUNC('month', login_date) AS month_start,
        COUNT(DISTINCT user_id) AS mau
    FROM app_logins
    GROUP BY DATE_TRUNC('month', login_date)
),
with_previous AS (
    SELECT
        month_start,
        mau,
        LAG(mau) OVER (ORDER BY month_start) AS previous_mau
    FROM monthly_mau
)
SELECT
    month_start,
    mau,
    ROUND(
        (mau - previous_mau) * 100.0
        / NULLIF(previous_mau, 0),
        2
    ) AS mom_pct
FROM with_previous
ORDER BY month_start;
```

#### 3B. Year-over-year same-month revenue

```text
year/month revenue → partition by calendar month
→ previous year's same month → percentage comparison
```

```sql
WITH comparable AS (
    SELECT
        yr,
        mth,
        revenue,
        LAG(revenue) OVER (
            PARTITION BY mth
            ORDER BY yr
        ) AS last_year_revenue
    FROM monthly_revenue
)
SELECT
    yr,
    mth,
    revenue,
    last_year_revenue,
    ROUND(
        (revenue - last_year_revenue) * 100.0
        / NULLIF(last_year_revenue, 0),
        2
    ) AS yoy_pct
FROM comparable
ORDER BY yr, mth;
```

Partitioning by month compares May with May instead of comparing May with April.

#### 4A. Contiguous available-seat blocks

```text
seat IDs → row number → seat_id - row_number
→ constant island key → MIN/MAX/COUNT per block
```

```sql
WITH islands AS (
    SELECT
        seat_id,
        seat_id - ROW_NUMBER() OVER (ORDER BY seat_id) AS island_id
    FROM available_seats
)
SELECT
    MIN(seat_id) AS start_seat,
    MAX(seat_id) AS end_seat,
    COUNT(*) AS block_size
FROM islands
GROUP BY island_id
ORDER BY start_seat;
```

#### 4B. Longest consecutive winning streak per player

```text
all matches → rn_all
→ keep wins and calculate rn_win → rn_all - rn_win identifies each win island
→ count islands → maximum per player
```

```sql
WITH numbered_matches AS (
    SELECT
        player_id,
        match_date,
        result,
        ROW_NUMBER() OVER (
            PARTITION BY player_id
            ORDER BY match_date
        ) AS all_row_num
    FROM matches
),
win_islands AS (
    SELECT
        player_id,
        all_row_num
          - ROW_NUMBER() OVER (
                PARTITION BY player_id
                ORDER BY match_date
            ) AS win_group
    FROM numbered_matches
    WHERE result = 'WIN'
),
streaks AS (
    SELECT
        player_id,
        win_group,
        COUNT(*) AS streak_length
    FROM win_islands
    GROUP BY player_id, win_group
)
SELECT
    player_id,
    MAX(streak_length) AS max_win_streak
FROM streaks
GROUP BY player_id;
```

This is a consecutive-match streak, not a consecutive-calendar-day streak. The loss rows create the gaps.

#### 5A. Session duration summary

```text
clicks → previous click → inactivity flag
→ running SUM creates session_id → group session rows
```

```sql
WITH click_gaps AS (
    SELECT
        user_id,
        click_ts,
        LAG(click_ts) OVER (
            PARTITION BY user_id
            ORDER BY click_ts
        ) AS previous_click
    FROM clicks
),
flags AS (
    SELECT
        user_id,
        click_ts,
        CASE
            WHEN previous_click IS NULL THEN 1
            WHEN EXTRACT(EPOCH FROM (click_ts - previous_click)) > 900 THEN 1
            ELSE 0
        END AS is_new_session
    FROM click_gaps
),
sessions AS (
    SELECT
        user_id,
        click_ts,
        SUM(is_new_session) OVER (
            PARTITION BY user_id
            ORDER BY click_ts
            ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
        ) AS session_id
    FROM flags
)
SELECT
    user_id,
    session_id,
    MIN(click_ts) AS session_start,
    MAX(click_ts) AS session_end,
    COUNT(*) AS event_count
FROM sessions
GROUP BY user_id, session_id;
```

The first event for each user starts session 1. A gap over 15 minutes starts the next session.

#### 5B. Bounce rate

```text
clicks → session flags → session IDs → one row per session
→ event_count = 1 → bounced sessions / all sessions
```

```sql
WITH click_gaps AS (
    SELECT
        user_id,
        click_ts,
        LAG(click_ts) OVER (
            PARTITION BY user_id ORDER BY click_ts
        ) AS previous_click
    FROM clicks
),
flags AS (
    SELECT
        user_id,
        click_ts,
        CASE
            WHEN previous_click IS NULL THEN 1
            WHEN EXTRACT(EPOCH FROM (click_ts - previous_click)) > 1800 THEN 1
            ELSE 0
        END AS is_new_session
    FROM click_gaps
),
session_events AS (
    SELECT
        user_id,
        click_ts,
        SUM(is_new_session) OVER (
            PARTITION BY user_id
            ORDER BY click_ts
            ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
        ) AS session_id
    FROM flags
),
session_counts AS (
    SELECT
        user_id,
        session_id,
        COUNT(*) AS event_count
    FROM session_events
    GROUP BY user_id, session_id
)
SELECT ROUND(
    COUNT(CASE WHEN event_count = 1 THEN 1 END) * 100.0
    / NULLIF(COUNT(*), 0),
    2
) AS bounce_rate_pct
FROM session_counts;
```

The timeout is 30 minutes for this drill, intentionally different from 5A's 15-minute timeout.

#### 6A. Onboarding funnel by acquisition channel

```text
users + events → preserve users with LEFT JOIN
→ conditional distinct counts → one funnel row per channel
```

```sql
SELECT
    u.channel,
    COUNT(DISTINCT CASE WHEN e.step = 'signup' THEN u.user_id END) AS signups,
    COUNT(DISTINCT CASE WHEN e.step = 'verify_email' THEN u.user_id END) AS verified,
    COUNT(DISTINCT CASE WHEN e.step = 'first_post' THEN u.user_id END) AS posted
FROM users u
LEFT JOIN user_events e ON e.user_id = u.user_id
GROUP BY u.channel;
```

`COUNT(DISTINCT ...)` prevents repeated events for one user from inflating a funnel stage.

#### 6B. Average time from cart to payment

```text
events → first cart and first payment per user
→ keep payment after cart → timestamp difference → average minutes
```

```sql
WITH milestones AS (
    SELECT
        user_id,
        MIN(CASE WHEN event_name = 'cart' THEN ts END) AS cart_ts,
        MIN(CASE WHEN event_name = 'payment' THEN ts END) AS payment_ts
    FROM checkout_events
    GROUP BY user_id
)
SELECT ROUND(
    AVG(EXTRACT(EPOCH FROM (payment_ts - cart_ts)) / 60.0),
    2
) AS avg_minutes_to_pay
FROM milestones
WHERE payment_ts > cart_ts;
```

The timestamp order predicate removes users whose first payment occurred before their first cart.

#### 7A. Day-1 and day-7 mobile retention

```text
install cohorts LEFT JOIN activity → conditional distinct users
→ retained users / cohort size
```

```sql
SELECT
    i.install_date,
    COUNT(DISTINCT i.user_id) AS cohort_size,
    ROUND(
        COUNT(DISTINCT CASE
            WHEN a.active_date = i.install_date + INTERVAL '1 day'
            THEN i.user_id
        END) * 100.0
        / NULLIF(COUNT(DISTINCT i.user_id), 0),
        2
    ) AS day_1_pct,
    ROUND(
        COUNT(DISTINCT CASE
            WHEN a.active_date = i.install_date + INTERVAL '7 days'
            THEN i.user_id
        END) * 100.0
        / NULLIF(COUNT(DISTINCT i.user_id), 0),
        2
    ) AS day_7_pct
FROM installs i
LEFT JOIN activity a ON a.user_id = i.user_id
GROUP BY i.install_date
ORDER BY i.install_date;
```

The `LEFT JOIN` keeps a cohort even when no users return.

#### 7B. Revenue retention by cohort

```text
invoices → first invoice month per customer
→ month index from cohort → revenue per cohort/index
→ divide by month-0 revenue
```

```sql
WITH cohorts AS (
    SELECT
        customer_id,
        DATE_TRUNC('month', MIN(inv_date)) AS cohort_month
    FROM invoices
    GROUP BY customer_id
),
revenue_by_index AS (
    SELECT
        c.cohort_month,
        (
            (EXTRACT(YEAR FROM i.inv_date)
             - EXTRACT(YEAR FROM c.cohort_month)) * 12
            + EXTRACT(MONTH FROM i.inv_date)
            - EXTRACT(MONTH FROM c.cohort_month)
        ) AS month_index,
        SUM(i.amount) AS revenue
    FROM invoices i
    JOIN cohorts c ON c.customer_id = i.customer_id
    GROUP BY c.cohort_month, month_index
)
SELECT
    cohort_month,
    month_index,
    revenue,
    ROUND(
        revenue * 100.0
        / FIRST_VALUE(revenue) OVER (
            PARTITION BY cohort_month
            ORDER BY month_index
        ),
        2
    ) AS net_dollar_retention_pct
FROM revenue_by_index
WHERE month_index BETWEEN 0 AND 2
ORDER BY cohort_month, month_index;
```

`FIRST_VALUE` repeats the month-0 baseline on every row in the cohort.

#### 8A. Top two products per category

```text
sales → total revenue per category/product
→ DENSE_RANK within category → keep ranks 1 and 2
```

```sql
WITH product_totals AS (
    SELECT
        category,
        product_name,
        SUM(revenue) AS total_revenue
    FROM sales
    GROUP BY category, product_name
),
ranked_products AS (
    SELECT
        product_totals.*,
        DENSE_RANK() OVER (
            PARTITION BY category
            ORDER BY total_revenue DESC
        ) AS revenue_rank
    FROM product_totals
)
SELECT category, product_name, total_revenue
FROM ranked_products
WHERE revenue_rank <= 2;
```

Aggregate before ranking. Otherwise a product with many sale rows could be ranked by individual transactions rather than total product revenue.

#### 8B. Median salary per department

```text
employees → ascending and descending row numbers
→ middle rows have rank distance 0 or 1 → average middle salaries
```

```sql
WITH ranked AS (
    SELECT
        dept,
        salary,
        ROW_NUMBER() OVER (
            PARTITION BY dept
            ORDER BY salary, emp_id
        ) AS ascending_rank,
        ROW_NUMBER() OVER (
            PARTITION BY dept
            ORDER BY salary DESC, emp_id DESC
        ) AS descending_rank
    FROM employees
)
SELECT
    dept,
    AVG(salary) AS median_salary
FROM ranked
WHERE ABS(ascending_rank - descending_rank) <= 1
GROUP BY dept;
```

For an odd number of rows, one row survives. For an even number, the two middle rows survive and `AVG` returns their midpoint.

#### 9A. Order status breakdown by store

```text
orders → each status condition produces one counter
→ group by store → cancellation count / all orders
```

```sql
SELECT
    store_id,
    COUNT(CASE WHEN status = 'COMPLETED' THEN 1 END) AS completed_count,
    COUNT(CASE WHEN status = 'CANCELLED' THEN 1 END) AS cancelled_count,
    COUNT(CASE WHEN status = 'RETURNED' THEN 1 END) AS returned_count,
    ROUND(
        COUNT(CASE WHEN status = 'CANCELLED' THEN 1 END) * 100.0
        / NULLIF(COUNT(*), 0),
        2
    ) AS cancel_rate_pct
FROM store_orders
GROUP BY store_id;
```

#### 9B. Entity-attribute-value rows to a wide profile

```text
user_id/key/value rows → each key becomes a conditional expression
→ MAX collapses one value per key into one user row
```

```sql
SELECT
    user_id,
    MAX(CASE WHEN attr_key = 'country' THEN attr_val END) AS country,
    MAX(CASE WHEN attr_key = 'tier' THEN attr_val END) AS tier,
    MAX(CASE WHEN attr_key = 'theme' THEN attr_val END) AS theme
FROM user_attrs
GROUP BY user_id;
```

`MAX` is used as a pivoting aggregate for strings. It assumes there is at most one meaningful value for each user/key.

#### 10A. Products frequently bought together

```text
order items → self-join same order
→ product_1 < product_2 removes self/mirror pairs
→ count pairs → top five
```

```sql
SELECT
    a.product_id AS product_1,
    b.product_id AS product_2,
    COUNT(*) AS times_bought_together
FROM order_items a
JOIN order_items b
    ON a.order_id = b.order_id
   AND a.product_id < b.product_id
GROUP BY a.product_id, b.product_id
ORDER BY times_bought_together DESC
LIMIT 5;
```

If duplicate item rows are possible, deduplicate `(order_id, product_id)` before the self-join.

#### 10B. Rising-temperature days

```text
today weather ── exact previous calendar date ── yesterday weather
→ today's temperature > yesterday's → return today's ID
```

```sql
SELECT today.id
FROM weather today
JOIN weather yesterday
    ON today.record_date = yesterday.record_date + INTERVAL '1 day'
WHERE today.temperature > yesterday.temperature;
```

The date join prevents a record two days later from being treated as “yesterday” when the intervening date is missing.

#### 11A. Dynamic calendar date spine

```text
anchor start date → add one day repeatedly while below end date
→ complete calendar sequence
```

```sql
WITH RECURSIVE date_spine AS (
    SELECT CAST('2026-01-01' AS DATE) AS calendar_date
    UNION ALL
    SELECT CAST(calendar_date + INTERVAL '1 day' AS DATE)
    FROM date_spine
    WHERE calendar_date < CAST('2026-01-31' AS DATE)
)
SELECT calendar_date
FROM date_spine
ORDER BY calendar_date;
```

The spine can be left-joined to sparse facts and filled with `COALESCE(fact_value, 0)` before a calendar-based window.

#### 11B. Total direct and indirect subordinates per manager

```text
every employee starts as a possible root
→ walk down children recursively → count descendants where depth > 0
```

```sql
WITH RECURSIVE subtree AS (
    SELECT
        emp_id AS manager_root_id,
        emp_id AS descendant_id,
        0 AS depth
    FROM org

    UNION ALL

    SELECT
        s.manager_root_id,
        o.emp_id,
        s.depth + 1
    FROM org o
    JOIN subtree s ON o.manager_id = s.descendant_id
)
SELECT
    manager_root_id,
    COUNT(*) AS total_subordinates
FROM subtree
WHERE depth > 0
GROUP BY manager_root_id
ORDER BY total_subordinates DESC;
```

Starting every employee as a root allows the same recursion to calculate a subtree for every manager in one query.

#### 12A. Three-month rolling revenue per product line

```text
product-line/month rows → partition by product line
→ current month + previous two rows → AVG
```

```sql
SELECT
    product_line,
    rev_month,
    amount,
    ROUND(
        AVG(amount) OVER (
            PARTITION BY product_line
            ORDER BY rev_month
            ROWS BETWEEN 2 PRECEDING AND CURRENT ROW
        ),
        2
    ) AS rolling_3_month_avg
FROM line_revenue
ORDER BY product_line, rev_month;
```

This assumes one row per product line per month. If months can be missing, use a month spine when “three months” means three calendar months rather than three available rows.

#### 12B. Seven-day anomaly threshold

```text
daily errors → prior seven rows only, excluding today
→ require seven-row baseline → flag today > 2.5 × baseline
```

```sql
WITH baseline AS (
    SELECT
        err_date,
        error_count,
        AVG(error_count) OVER (
            ORDER BY err_date
            ROWS BETWEEN 7 PRECEDING AND 1 PRECEDING
        ) AS prior_7_day_avg,
        COUNT(*) OVER (
            ORDER BY err_date
            ROWS BETWEEN 7 PRECEDING AND 1 PRECEDING
        ) AS prior_day_count
    FROM daily_api_errors
)
SELECT
    err_date,
    error_count,
    ROUND(prior_7_day_avg, 2) AS baseline_avg
FROM baseline
WHERE prior_day_count = 7
  AND error_count > 2.5 * prior_7_day_avg;
```

Excluding the current row prevents an unusually large error count from increasing its own baseline and hiding the anomaly.

### A suggested practice loop

For every workbook problem:

1. Write the expected output grain in one sentence.
2. Draw three to five input rows.
3. Write the helper column you wish existed (`rn`, `previous_value`, `is_new`, `island_id`, or `month_number`).
4. Put that helper in a CTE.
5. Aggregate or filter only after inspecting the helper rows.
6. Add tie-breakers, `NULLIF`, `COALESCE`, and missing-period handling.

---

## 9. Visual execution traces for every query

The traces below use small illustrative datasets. Read each one from left to right: **source rows -> helper column -> filter or aggregate -> final result**. The values are intentionally small so the effect of each SQL clause is visible.

### `queries.sql` traces

#### Query 1: Second-highest salary

| salary | dense rank |
|---:|---:|
| 100 | 1 |
| 100 | 1 |
| 80 | 2 |
| 70 | 3 |

`WHERE salary_rank = 2` removes ranks 1 and 3, leaving `80`. Duplicate top salaries do not consume rank 2.

#### Query 2: Employees earning more than their managers

| worker | worker salary | manager | manager salary | result |
|---|---:|---|---:|---|
| Sam | 90 | Lee | 80 | keep |
| John | 75 | Lee | 80 | remove |

The self-join creates both salary columns. The `WHERE e.Salary > m.Salary` comparison is applied after the join.

#### Query 3: Running transaction balance

| date | amount | current frame | running balance |
|---|---:|---|---:|
| Jan 1 | 100 | `[100]` | 100 |
| Jan 2 | -30 | `[100, -30]` | 70 |
| Jan 3 | 50 | `[100, -30, 50]` | 120 |

The `ROWS` frame grows from the first row through the current row.

#### Query 4: Highest salary in each department

| department | employee | salary | rank |
|---|---|---:|---:|
| Engineering | Ana | 100 | 1 |
| Engineering | Ben | 100 | 1 |
| Engineering | Cara | 80 | 3 |
| Sales | Dan | 90 | 1 |

`RANK() = 1` keeps Ana, Ben, and Dan, including the tie.

#### Query 5: Three consecutive login days

| user | login date | next day | day after next | qualifies |
|---|---|---|---|---|
| U1 | Jan 1 | Jan 2 | Jan 3 | yes |
| U1 | Jan 2 | Jan 3 | Jan 5 | no |
| U1 | Jan 3 | Jan 5 | `NULL` | no |

`LEAD` supplies the two future rows. The first row satisfies both exact date comparisons, so `DISTINCT UserId` returns `U1`.

#### Query 6: Seven-day rolling average

| date | volume | rows in frame | average |
|---|---:|---|---:|
| Day 1 | 10 | Day 1 | 10 |
| Day 2 | 20 | Days 1-2 | 15 |
| ... | ... | ... | ... |
| Day 7 | 70 | Days 1-7 | 40 |

The first six rows have partial frames. Add a frame `COUNT(*)` and filter `day_count = 7` when only complete windows are wanted.

#### Query 7: Daily payment failure rate

| status | CASE value |
|---|---:|
| Completed | 0 |
| Failed | 1 |
| Pending | 0 |

After grouping: `SUM(CASE...) = 1`, `COUNT(*) = 3`, therefore `FailureRate = 1 / 3 = 0.33`.

#### Query 8: Keep the lowest-ID email row

| id | email | row number within email |
|---:|---|---:|
| 1 | a@example.com | 1 -> keep |
| 3 | a@example.com | 2 -> remove |
| 5 | b@example.com | 1 -> keep |

`PARTITION BY Email` restarts numbering for every email.

#### Query 9: Monthly revenue pivot

Input rows:

| department | month | amount |
|---:|---|---:|
| 10 | Jan | 100 |
| 10 | Feb | 50 |

After `SUM(CASE...)`:

| department | Jan revenue | Feb revenue | Mar revenue |
|---:|---:|---:|---:|
| 10 | 100 | 50 | 0 |

Each conditional sum contributes only to its matching output column.

#### Query 10: First and latest transaction

| user | source dates | MIN | MAX |
|---|---|---|---|
| U1 | Jan 1, Jan 5 | Jan 1 | Jan 5 |
| U2 | Jan 3 | Jan 3 | Jan 3 |

`GROUP BY UserId` changes the grain from one row per transaction to one row per user.

#### Query 11: Third transaction per user

| user | date | row number |
|---|---|---:|
| U1 | Jan 1 | 1 |
| U1 | Jan 4 | 2 |
| U1 | Jan 8 | 3 -> keep |

The window preserves all transaction rows; the outer query filters only row 3.

#### Query 12: Difference from previous transaction

| user | amount | `LAG(amount)` | difference |
|---|---:|---:|---:|
| U1 | 100 | `NULL` | `NULL` |
| U1 | 130 | 100 | 30 |
| U1 | 90 | 130 | -40 |

`LAG` reads backward inside the ordered user partition.

#### Query 13: Missing ledger IDs

Actual IDs: `[1, 2, 4, 5]`.

| generated ID | found in ledger | action |
|---:|---|---|
| 1 | yes | remove |
| 2 | yes | remove |
| 3 | no | return |
| 4 | yes | remove |
| 5 | yes | remove |

The recursive CTE generates the expected sequence; `NOT EXISTS` removes values already present.

#### Query 14: January-to-February retention

| user | January active | February active |
|---|---|---|
| U1 | yes | yes |
| U2 | yes | no |

The `LEFT JOIN` preserves both January users. The final counts are cohort size `2` and retained users `1`.

#### Query 15: Top three unique salaries per department

| salary | dense rank |
|---:|---:|
| 100 | 1 |
| 100 | 1 |
| 90 | 2 |
| 80 | 3 |
| 70 | 4 |

`salary_rank <= 3` returns every employee earning 100, 90, or 80.

#### Query 16: Overlapping sessions

| session | start | end | next start | overlap |
|---|---|---|---|---|
| S1 | 09:00 | 10:00 | 09:30 | yes |
| S2 | 09:30 | 11:00 | `NULL` | no comparison |

`LEAD(StartTime)` gives the next session's start. `EndTime > NextStartTime` identifies the overlap.

#### Query 17: Login streak islands

| login date | row number | date minus row number | island |
|---|---:|---|---|
| Jan 1 | 1 | Dec 31 | A |
| Jan 2 | 2 | Dec 31 | A |
| Jan 3 | 3 | Dec 31 | A |
| Jan 5 | 4 | Jan 1 | B |
| Jan 6 | 5 | Jan 1 | B |

Grouping by the stable date key produces streaks Jan 1-3 and Jan 5-6.

#### Query 18: Direct and indirect reports

| pass | employee | manager | hierarchy level |
|---:|---|---|---:|
| 0 | CEO | `NULL` | 0 |
| 1 | Manager | CEO | 1 |
| 2 | Developer | Manager | 2 |

The anchor selects the CEO. Each recursive pass finds the next level of children.

#### Query 19: Rolling 30-day account total

| current date | dates in `RANGE` | amounts | total |
|---|---|---:|---:|
| Jan 1 | Jan 1 | 100 | 100 |
| Jan 20 | Jan 1, Jan 20 | 150 | 150 |
| Feb 15 | Jan 20, Feb 15 | 75 | 75 |

Jan 1 is outside the 30-calendar-day interval for Feb 15. This is why `RANGE` is different from the previous 30 physical rows.

#### Query 20: Historical interest rate

| rate start | next start/end | target | selected |
|---|---|---|---|
| Jan 1 | Jun 1 | Jun 15 | no |
| Jun 1 | 9999-12-31 | Jun 15 | yes |

`LEAD` creates half-open intervals `[start, end)`.

### Workbook traces

#### Drill 1A: Latest subscription plan

| user | changed at | plan | row number |
|---|---|---|---:|
| U1 | Jan 1 | Basic | 2 |
| U1 | Feb 1 | Pro | 1 -> keep |

Descending timestamp order places the current plan at row 1.

#### Drill 1B: First product for repeat buyers

| customer | product | row number | total orders |
|---|---|---:|---:|
| C1 | P10 | 1 -> keep | 2 |
| C1 | P20 | 2 | 2 |
| C2 | P30 | 1 | 1 -> exclude |

The final condition is `row_num = 1 AND total_orders >= 2`.

#### Drill 2A: Account ledger balance

| type | amount | signed amount | running balance |
|---|---:|---:|---:|
| DEPOSIT | 100 | 100 | 100 |
| WITHDRAWAL | 30 | -30 | 70 |
| DEPOSIT | 20 | 20 | 90 |

The `CASE` changes the sign before the windowed `SUM`.

#### Drill 2B: Product milestone revenue

| date | daily revenue | cumulative revenue |
|---|---:|---:|
| Jan 1 | 6,000 | 6,000 |
| Jan 2 | 4,000 | 10,000 -> first match |
| Jan 3 | 1,000 | 11,000 |

The daily aggregation must happen before cumulative revenue is calculated.

#### Drill 3A: Month-over-month active-user growth

| month | MAU | previous MAU | growth |
|---|---:|---:|---:|
| Jan | 2 | `NULL` | `NULL` |
| Feb | 3 | 2 | 50% |

The first month has no prior comparison period.

#### Drill 3B: Same-month year-over-year revenue

| year | month | revenue | previous same month | growth |
|---:|---:|---:|---:|---:|
| 2025 | May | 100 | `NULL` | `NULL` |
| 2026 | May | 125 | 100 | 25% |

`PARTITION BY mth` keeps May comparisons separate from other months.

#### Drill 4A: Available-seat islands

| seat | row number | seat minus row number |
|---:|---:|---:|
| 1 | 1 | 0 |
| 2 | 2 | 0 |
| 3 | 3 | 0 |
| 7 | 4 | 3 |
| 8 | 5 | 3 |

Stable keys `0` and `3` produce blocks `1-3` and `7-8`.

#### Drill 4B: Winning islands

| result | all-match row | win row | island key |
|---|---:|---:|---:|
| WIN | 1 | 1 | 0 |
| WIN | 2 | 2 | 0 |
| LOSS | 3 | - | - |
| WIN | 4 | 3 | 1 |
| WIN | 5 | 4 | 1 |
| WIN | 6 | 5 | 1 |

The win islands have lengths 2 and 3, so the maximum streak is 3.

#### Drill 5A: Session duration summary

| click | gap | new-session flag | session ID |
|---|---:|---:|---:|
| 09:00 | - | 1 | 1 |
| 09:10 | 10 min | 0 | 1 |
| 09:30 | 20 min | 1 | 2 |

The final grouping yields session 1 with two events and session 2 with one event.

#### Drill 5B: Bounce rate

| session | event count | bounced |
|---:|---:|---|
| 1 | 2 | no |
| 2 | 1 | yes |

One of two sessions bounced, producing `50.00%`.

#### Drill 6A: Onboarding funnel

| channel | signups | verified | first post |
|---|---:|---:|---:|
| Ads | 2 | 1 | 0 |

Each conditional distinct count scans the same joined rows but counts one stage.

#### Drill 6B: Cart-to-payment duration

| user | first cart | first payment | minutes | included |
|---|---|---|---:|---|
| U1 | 10:00 | 10:20 | 20 | yes |
| U2 | 10:30 | 10:10 | -20 | no |

`payment_ts > cart_ts` removes an invalid negative duration.

#### Drill 7A: Day-1 and day-7 retention

| install cohort | cohort size | day 1 users | day 7 users |
|---|---:|---:|---:|
| Jan 1 | 2 | 1 | 1 |
| percentage | - | 50% | 50% |

The left join preserves the cohort even when a day has zero activity.

#### Drill 7B: Revenue retention

| cohort month | month index | revenue | month-0 baseline | retention |
|---|---:|---:|---:|---:|
| Jan | 0 | 100 | 100 | 100% |
| Jan | 1 | 50 | 100 | 50% |

`FIRST_VALUE(revenue)` supplies the denominator for every month in the cohort.

#### Drill 8A: Top products per category

| product | total revenue | dense rank |
|---|---:|---:|
| A | 100 | 1 |
| B | 80 | 2 |
| C | 80 | 2 |

`rnk <= 2` returns A, B, and C because the tie is included.

#### Drill 8B: Median salary

| salary | ascending rank | descending rank | distance |
|---:|---:|---:|---:|
| 80 | 1 | 3 | 2 |
| 100 | 2 | 2 | 0 -> keep |
| 120 | 3 | 1 | 2 |

For an even number of employees, two rows have distance `1`; `AVG` returns their midpoint.

#### Drill 9A: Store status cross-tab

| status | conditional count |
|---|---:|
| COMPLETED | 1 |
| CANCELLED | 1 |
| RETURNED | 1 |

The output is one store row with three counts and a cancellation rate of `33.33%`.

#### Drill 9B: EAV profile pivot

Input:

| user | key | value |
|---|---|---|
| U1 | country | US |
| U1 | tier | Pro |

Output:

| user | country | tier | theme |
|---|---|---|---|
| U1 | US | Pro | `NULL` |

Each `MAX(CASE...)` moves one key/value row into its own column.

#### Drill 10A: Products bought together

For one order containing products 1, 2, and 3:

| left product | right product | generated pair |
|---:|---:|---|
| 1 | 2 | (1, 2) |
| 1 | 3 | (1, 3) |
| 2 | 3 | (2, 3) |

The strict `<` prevents self-pairs and mirror duplicates.

#### Drill 10B: Rising-temperature days

| date | temperature | exact previous date exists | result |
|---|---:|---|---|
| Jan 1 | 10 | no | no comparison |
| Jan 2 | 12 | Jan 1 | return ID |
| Jan 4 | 11 | Jan 3 missing | no comparison |

The self-join requires the previous calendar date, not merely the previous available row.

#### Drill 11A: Dynamic date spine

| recursion pass | generated date |
|---:|---|
| anchor | 2026-01-01 |
| 1 | 2026-01-02 |
| 2 | 2026-01-03 |

The recursive member adds one day until the end-date predicate becomes false.

#### Drill 11B: Team headcount under every manager

| root manager | descendant | depth |
|---|---|---:|
| CEO | Manager | 1 |
| CEO | Developer | 2 |
| Manager | Developer | 1 |

After `WHERE depth > 0`, grouping gives CEO = 2 subordinates and Manager = 1.

#### Drill 12A: Three-month rolling revenue

| month | amount | frame | average |
|---|---:|---|---:|
| Jan | 100 | Jan | 100 |
| Feb | 200 | Jan-Feb | 150 |
| Mar | 300 | Jan-Mar | 200 |

The frame is calculated independently for every product line.

#### Drill 12B: Seven-day anomaly threshold

| day | errors | prior seven-day average | threshold | flag |
|---|---:|---:|---:|---|
| Day 8 | 30 | 4 | 10 | yes, `30 > 10` |

`ROWS BETWEEN 7 PRECEDING AND 1 PRECEDING` excludes today's spike from its own baseline.

---

## 10. Functions and syntax reference

### Conditional aggregation

```sql
SUM(CASE WHEN condition THEN amount ELSE 0 END)
COUNT(CASE WHEN condition THEN 1 END)
MIN(CASE WHEN condition THEN event_time END)
MAX(CASE WHEN condition THEN attr_val END)
```

Use `SUM` for numeric totals, `COUNT` for matching rows, and `MIN`/`MAX` for first/last milestone values or one-value pivots.

### Date and time helpers

| Construct | Meaning |
|---|---|
| `DATE_TRUNC('month', ts)` | Snap to the first instant of the month. |
| `EXTRACT(EPOCH FROM (t2 - t1)) / 60.0` | Elapsed minutes in PostgreSQL-style SQL. |
| `EXTRACT(YEAR FROM dt)` | Year component for period-index calculations. |
| `EXTRACT(MONTH FROM dt)` | Month component from 1 to 12. |
| `NULLIF(denominator, 0)` | Prevent division by zero. |
| `COALESCE(value, 0)` | Replace missing metric with zero when appropriate. |

### Dialect translation

The examples use PostgreSQL-style syntax where it makes the logic clearest. Core window functions are broadly portable, but date operations differ:

| Operation | PostgreSQL / Snowflake | BigQuery | MySQL 8+ / SQL Server |
|---|---|---|---|
| Truncate month | `DATE_TRUNC('month', dt)` | `DATE_TRUNC(dt, MONTH)` | `DATE_FORMAT(dt, '%Y-%m-01')` / `DATETRUNC(month, dt)` |
| Add/subtract days | `dt - INTERVAL '7 days'` | `DATE_SUB(dt, INTERVAL 7 DAY)` | `DATE_SUB(dt, INTERVAL 7 DAY)` / `DATEADD(day, -7, dt)` |
| Difference in minutes | `EXTRACT(EPOCH FROM t2 - t1) / 60` | `TIMESTAMP_DIFF(t2, t1, MINUTE)` | `TIMESTAMPDIFF(MINUTE, t1, t2)` / `DATEDIFF` for dates |
| Date spine | `GENERATE_SERIES(d1, d2, '1 day')` | `GENERATE_DATE_ARRAY(d1, d2)` | recursive CTE |
| String list | `STRING_AGG(col, ', ')` | `STRING_AGG(col, ', ')` | `GROUP_CONCAT(col)` / `STRING_AGG` |

Always verify interval syntax and recursive-CTE limits in the engine used by the interview or production system.

---

## 11. Common mistakes and how to debug them

### Mistake 1: Wrong grain

You calculate a seven-day average directly over raw transactions, but a day has five transactions. The result is a seven-transaction average, not a seven-day average.

**Fix:** aggregate to daily grain in CTE 1, then window over daily rows.

### Mistake 2: Filtering before a window is computed

```sql
-- Invalid in most engines: rn does not exist during WHERE
SELECT ROW_NUMBER() OVER (...) AS rn
FROM users
WHERE rn = 1;
```

**Fix:** put the row number in a CTE and filter in the outer query.

### Mistake 3: Choosing the wrong rank function

- `ROW_NUMBER` can split ties.
- `RANK` can skip rank numbers.
- `DENSE_RANK` ranks distinct value tiers.

Read “top three rows” and “top three salaries” differently.

### Mistake 4: Missing tie-breakers

`ROW_NUMBER() OVER (PARTITION BY user_id ORDER BY changed_at DESC)` is unstable when two changes share a timestamp. Add `sub_id DESC`.

### Mistake 5: Losing zero activity

An `INNER JOIN` removes a cohort/store/day with no matching activity. Use `LEFT JOIN`, count a right-side key, and decide whether the missing metric should be `NULL` or zero.

### Mistake 6: `ROWS` is not a calendar window

`ROWS BETWEEN 29 PRECEDING` is the previous 29 records. It is not necessarily the previous 30 calendar days when dates are sparse. Use `RANGE` or a date spine.

### Mistake 7: Invalid retention or funnel order

A payment timestamp may exist before a cart timestamp. Explicitly require `payment_ts > cart_ts`.

### Mistake 8: Recursive cycles

An employee can accidentally report to themselves through a cycle. Add a depth limit or visited-node path in untrusted hierarchy data.

### Debugging workflow

When a result looks wrong, temporarily select every helper column:

```sql
SELECT *
FROM helper_cte
ORDER BY user_id, event_time;
```

Check:

1. Is one row really one intended entity/event/day?
2. Are partition boundaries correct?
3. Are rows in the intended order?
4. Does the first/last row correctly produce `NULL`?
5. Are ties deterministic?
6. Are missing dates, zero denominators, and duplicate events handled?

Only after the intermediate rows look correct should you restore the final filter and presentation columns.

---

## 12. Final five-step checklist

| Step | Question | Action |
|---:|---|---|
| 1. Grain check | Can duplicate rows distort the calculation? | Deduplicate or pre-aggregate in CTE 1. |
| 2. Date spine | Do missing dates/months need to count? | Generate a calendar and left join metrics. |
| 3. Helper columns | Do I need rank, previous value, flag, or group ID? | Add `ROW_NUMBER`, `LAG`, `LEAD`, or running `SUM` in CTE 2. |
| 4. Outer filter | Am I filtering on a window result? | Filter in the outer query, not the same `WHERE`. |
| 5. NULL/zero safety | Can a denominator be zero or an anti-join contain `NULL`? | Use `NULLIF`, `COALESCE`, and `NOT EXISTS`. |

If you can explain the input grain, the helper columns, and the row transformation at each CTE boundary, you can usually reconstruct the query during an interview instead of memorizing it.
