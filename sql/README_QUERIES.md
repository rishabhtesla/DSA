# SQL Queries: Step-by-Step Visual Execution Guide

This README is the query-only companion to the broader SQL guide. It contains every worked query from:

- `queries.sql` - 20 interview problems.
- `The Complete 12 SQL Patterns Masterclass Handbook.pdf` - 12 pattern solutions.
- `The 12 SQL Patterns Practice Workbook.pdf` - 24 drills.
- `The SQL Functions & Window Mechanics Visual Reference.pdf` - function and window-mechanics examples.

The purpose is to make the SQL engine's row transformations visible. For every query, follow:

```text
source rows
    -> FROM / JOIN creates a working table
    -> WHERE removes rows
    -> GROUP BY compresses rows into groups
    -> window functions add helper columns without removing rows
    -> outer query filters helper columns
    -> final SELECT presents the answer
```

## How to read the visual tables

| SQL operation | What happens to rows |
|---|---|
| `FROM` | Reads the source table. |
| `JOIN` | Matches rows and may add columns or multiply rows. |
| `LEFT JOIN` | Keeps every left row; unmatched right columns become `NULL`. |
| `WHERE` | Removes rows that do not satisfy the condition. |
| `GROUP BY` | Compresses many rows into one row per group. |
| `DISTINCT` | Removes duplicate output combinations. |
| `ROW_NUMBER`, `RANK`, `DENSE_RANK`, `LAG`, `LEAD` | Add columns while preserving the number of rows. |
| `SUM(...) OVER`, `AVG(...) OVER` | Add a calculation column while preserving rows. |
| Recursive CTE | Adds rows in passes until the recursive member returns no new rows. |

### The difference between `GROUP BY` and `PARTITION BY`

```text
GROUP BY department:
  five employee rows -> one department row

PARTITION BY department:
  five employee rows -> five employee rows, each can see its department
```

`GROUP BY` changes the grain. `PARTITION BY` only defines the independent window in which a function operates.

### The general debugging technique

When a query is difficult, temporarily expose every helper column:

```sql
SELECT *
FROM helper_cte
ORDER BY user_id, event_time;
```

Do not hide `row_num`, `previous_value`, `is_new_session`, `group_id`, or `month_index until you can explain each row.

---

# Part I - Queries from `queries.sql`

## Query 1 - Second-highest salary

**Goal:** Return the second distinct salary from `Employee`.

### Step 0: Source grain

One row represents one employee salary.

| employee | salary |
|---|---:|
| A | 100 |
| B | 100 |
| C | 80 |
| D | 70 |

### Step 1: Add a dense rank

```sql
DENSE_RANK() OVER (ORDER BY Salary DESC)
```

`ORDER BY Salary DESC` puts the largest salary first. `DENSE_RANK` gives equal salaries the same rank and does not skip the next rank.

| employee | salary | salary_rank |
|---|---:|---:|
| A | 100 | 1 |
| B | 100 | 1 |
| C | 80 | 2 |
| D | 70 | 3 |

This is a window calculation: four input rows remain four rows.

### Step 2: Filter in the outer query

`WHERE salary_rank = 2` removes ranks 1 and 3.

| salary |
|---:|
| 80 |

### Final query

```sql
SELECT Salary
FROM (
    SELECT
        Salary,
        DENSE_RANK() OVER (ORDER BY Salary DESC) AS salary_rank
    FROM Employee
) ranked_salaries
WHERE salary_rank = 2;
```

**Function to remember:** `DENSE_RANK` is for the Nth distinct value. Use `ROW_NUMBER` when the prompt requires exactly one physical row.

## Query 2 - Employees earning more than their managers

**Goal:** Compare each employee with the employee referenced by `ManagerId`.

### Step 0: Source rows

| id | name | salary | manager_id |
|---:|---|---:|---:|
| 1 | Lee | 80 | `NULL` |
| 2 | Sam | 90 | 1 |
| 3 | John | 75 | 1 |

### Step 1: Self-join

```sql
Employee e
JOIN Employee m ON e.ManagerId = m.Id
```

The table is read twice. `e` is the worker role; `m` is the manager role.

| e.name | e.salary | m.name | m.salary |
|---|---:|---|---:|
| Sam | 90 | Lee | 80 |
| John | 75 | Lee | 80 |

Lee disappears because an inner join requires a manager match.

### Step 2: Compare columns

| employee | employee salary | manager salary | `e.salary > m.salary` |
|---|---:|---:|---|
| Sam | 90 | 80 | true -> keep |
| John | 75 | 80 | false -> remove |

### Final query

```sql
SELECT e.Name AS Employee
FROM Employee e
JOIN Employee m
    ON e.ManagerId = m.Id
WHERE e.Salary > m.Salary;
```

**Function to remember:** A self-join creates two logical roles from one physical table.

## Query 3 - Cumulative transaction balance

**Goal:** Calculate a running total ordered by transaction date.

### Step 0: Source rows

| date | amount |
|---|---:|
| Jan 1 | 100 |
| Jan 2 | -30 |
| Jan 3 | 50 |

### Step 1: Build the window frame for each row

```sql
SUM(Amount) OVER (
    ORDER BY TransactionDate
    ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
)
```

| current row | frame included | sum |
|---|---|---:|
| Jan 1 | Jan 1 | 100 |
| Jan 2 | Jan 1, Jan 2 | 70 |
| Jan 3 | Jan 1, Jan 2, Jan 3 | 120 |

The window function adds `RunningBalance`; it does not compress the rows.

### Final query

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

**Function to remember:** `ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW` means “everything from the first ordered row through this row.”

## Query 4 - Highest salary in each department

**Goal:** Return all employees tied for the highest salary in their department.

### Step 0: Source rows

| department_id | employee | salary |
|---:|---|---:|
| 10 | Ana | 100 |
| 10 | Ben | 100 |
| 10 | Cara | 80 |
| 20 | Dan | 90 |

### Step 1: Partition and rank

```sql
RANK() OVER (
    PARTITION BY DepartmentId
    ORDER BY Salary DESC
)
```

| department_id | employee | salary | rank |
|---:|---|---:|---:|
| 10 | Ana | 100 | 1 |
| 10 | Ben | 100 | 1 |
| 10 | Cara | 80 | 3 |
| 20 | Dan | 90 | 1 |

`PARTITION BY` resets the ranking at department 20. It does not merge rows.

### Step 2: Filter rank 1 and join the department name

| department | employee | salary |
|---|---|---:|
| Engineering | Ana | 100 |
| Engineering | Ben | 100 |
| Sales | Dan | 90 |

### Final query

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

**Function to remember:** `RANK` includes ties but leaves gaps after ties. Use `DENSE_RANK` when the next distinct value should be rank 2.

## Query 5 - Users with three consecutive login days

**Goal:** Find users who logged in on a date, the next day, and the day after that.

### Step 0: Source rows

| user | login date |
|---|---|
| U1 | Jan 1 |
| U1 | Jan 2 |
| U1 | Jan 3 |
| U1 | Jan 5 |

### Step 1: Look forward without removing rows

```sql
LEAD(LoginDate, 1)
LEAD(LoginDate, 2)
```

| login date | next day | day after next |
|---|---|---|
| Jan 1 | Jan 2 | Jan 3 |
| Jan 2 | Jan 3 | Jan 5 |
| Jan 3 | Jan 5 | `NULL` |
| Jan 5 | `NULL` | `NULL` |

### Step 2: Apply date predicates

| login date | next = current + 1? | after-next = current + 2? | keep |
|---|---|---|---|
| Jan 1 | yes | yes | U1 |
| Jan 2 | yes | no | no |
| Jan 3 | no | no | no |

### Final query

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

**Function to remember:** `LEAD` looks forward inside the ordered partition. `DISTINCT` prevents one long streak from returning the user repeatedly.

## Query 6 - Seven-day rolling average

**Goal:** Average the current daily value and the six preceding daily values.

### Step 0: Source grain

This query assumes one row per day.

| date | volume |
|---|---:|
| Day 1 | 10 |
| Day 2 | 20 |
| Day 3 | 30 |
| ... | ... |
| Day 7 | 70 |

### Step 1: Move the seven-row frame

| current date | frame | average |
|---|---|---:|
| Day 1 | Day 1 | 10 |
| Day 2 | Days 1-2 | 15 |
| Day 3 | Days 1-3 | 20 |
| Day 7 | Days 1-7 | 40 |

### Final query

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

**Function to remember:** `ROWS` counts records. If dates can be missing and the requirement is calendar days, build a date spine or use a date-based `RANGE`.

## Query 7 - Daily payment failure rate

**Goal:** Count failed payments divided by all payments per day.

### Step 0: Convert each status into a numeric contribution

| payment | status | failed flag |
|---:|---|---:|
| 1 | Completed | 0 |
| 2 | Failed | 1 |
| 3 | Pending | 0 |

### Step 1: Compress by date

| date | failed count | all rows |
|---|---:|---:|
| Jan 1 | 1 | 3 |

### Step 2: Safe division

`1 / 3 * 100 = 33.33` or, without multiplying by 100, `0.33` depending on the requested output definition.

### Final query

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

**Functions to remember:** `CASE` creates the flag, `SUM` counts failed rows, `COUNT(*)` counts all rows, and `NULLIF` prevents division by zero.

## Query 8 - Keep the lowest-ID copy of each email

**Goal:** Keep one row per email, choosing the lowest ID.

### Step 0: Source rows

| id | email |
|---:|---|
| 1 | a@example.com |
| 3 | a@example.com |
| 5 | b@example.com |

### Step 1: Number within each email

| id | email | row number |
|---:|---|---:|
| 1 | a@example.com | 1 |
| 3 | a@example.com | 2 |
| 5 | b@example.com | 1 |

### Step 2: Keep row number 1

| id | email |
|---:|---|
| 1 | a@example.com |
| 5 | b@example.com |

### Final query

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

**Function to remember:** `ROW_NUMBER` gives a unique position. It is the usual choice when exactly one row must survive.

## Query 9 - Monthly revenue pivot

**Goal:** Convert month rows into January, February, and March columns.

### Step 0: Source rows

| department | month | amount |
|---:|---|---:|
| 10 | Jan | 100 |
| 10 | Feb | 50 |
| 10 | Mar | 20 |

### Step 1: Evaluate each `CASE`

| month | Jan expression | Feb expression | Mar expression |
|---|---:|---:|---:|
| Jan | 100 | 0 | 0 |
| Feb | 0 | 50 | 0 |
| Mar | 0 | 0 | 20 |

### Step 2: Group and sum

| department | Jan revenue | Feb revenue | Mar revenue |
|---:|---:|---:|---:|
| 10 | 100 | 50 | 20 |

### Final query

```sql
SELECT
    DepartmentId,
    SUM(CASE WHEN Month = 'Jan' THEN Amount ELSE 0 END) AS Jan_Revenue,
    SUM(CASE WHEN Month = 'Feb' THEN Amount ELSE 0 END) AS Feb_Revenue,
    SUM(CASE WHEN Month = 'Mar' THEN Amount ELSE 0 END) AS Mar_Revenue
FROM Revenue
GROUP BY DepartmentId;
```

**Function to remember:** `SUM(CASE...)` is conditional aggregation. `GROUP BY` compresses the month rows into one department row.

## Query 10 - First and latest transaction dates

**Goal:** Return the earliest and latest transaction date for every user.

### Step 0: Source rows

| user | transaction date |
|---|---|
| U1 | Jan 1 |
| U1 | Jan 5 |
| U2 | Jan 3 |

### Step 1: Group by user

| user group | rows inside group |
|---|---|
| U1 | Jan 1, Jan 5 |
| U2 | Jan 3 |

### Step 2: Apply aggregates

| user | `MIN(date)` | `MAX(date)` |
|---|---|---|
| U1 | Jan 1 | Jan 5 |
| U2 | Jan 3 | Jan 3 |

### Final query

```sql
SELECT
    UserId,
    MIN(TransactionDate) AS FirstTransactionDate,
    MAX(TransactionDate) AS LastTransactionDate
FROM Transactions
GROUP BY UserId;
```

**Functions to remember:** `MIN` and `MAX` return values, but they do not return other columns from the same source row. Use `ROW_NUMBER` when the first/latest amount is also needed.

## Query 11 - Third transaction per user

**Goal:** Return each user's third chronological transaction.

### Step 0: Source rows

| user | transaction date | amount |
|---|---|---:|
| U1 | Jan 1 | 100 |
| U1 | Jan 4 | 130 |
| U1 | Jan 8 | 90 |
| U2 | Jan 2 | 50 |

### Step 1: Number within each user

| user | date | transaction number |
|---|---|---:|
| U1 | Jan 1 | 1 |
| U1 | Jan 4 | 2 |
| U1 | Jan 8 | 3 |
| U2 | Jan 2 | 1 |

### Step 2: Filter number 3

| user | selected date | amount |
|---|---|---:|
| U1 | Jan 8 | 90 |

### Final query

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
        ) AS transaction_number
    FROM Transactions
)
SELECT UserId, TransactionId, TransactionDate, Amount
FROM numbered_transactions
WHERE transaction_number = 3;
```

**Function to remember:** `ROW_NUMBER` preserves rows while adding an ordinal; the outer `WHERE` then selects the requested ordinal.

## Query 12 - Difference from the previous transaction

**Goal:** Compare each transaction amount with the same user's previous amount.

### Step 0: Source rows

| user | date | amount |
|---|---|---:|
| U1 | Jan 1 | 100 |
| U1 | Jan 4 | 130 |
| U1 | Jan 8 | 90 |

### Step 1: Read the previous row

| date | amount | `LAG(amount)` |
|---|---:|---:|
| Jan 1 | 100 | `NULL` |
| Jan 4 | 130 | 100 |
| Jan 8 | 90 | 130 |

### Step 2: Subtract

| date | amount | previous | difference |
|---|---:|---:|---:|
| Jan 1 | 100 | `NULL` | `NULL` |
| Jan 4 | 130 | 100 | 30 |
| Jan 8 | 90 | 130 | -40 |

### Final query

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

**Function to remember:** `LAG` reads a previous row without joining the table to itself. The first row has no predecessor and therefore returns `NULL`.

## Query 13 - Missing IDs in a ledger

**Goal:** Find IDs missing between the minimum and maximum ledger ID.

### Step 0: Source rows

Actual ledger IDs: `1, 2, 4, 5`.

### Step 1: Recursive sequence generation

| recursion pass | generated expected ID |
|---:|---:|
| anchor | 1 |
| 1 | 2 |
| 2 | 3 |
| 3 | 4 |
| 4 | 5 |

The anchor returns `MIN(Id)`. The recursive member adds one while the current value is below `MAX(Id)`.

### Step 2: Anti-join against actual rows

| expected ID | exists in `Ledger` | final action |
|---:|---|---|
| 1 | yes | remove |
| 2 | yes | remove |
| 3 | no | return |
| 4 | yes | remove |
| 5 | yes | remove |

### Final query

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

**Functions to remember:** A recursive CTE adds rows by passes. `NOT EXISTS` is a NULL-safe anti-join; it is safer than `NOT IN` when the subquery can contain `NULL`.

## Query 14 - January-to-February retention

**Goal:** Count January users and how many of them were also active in February.

### Step 0: Remove repeated activity within a month

| user | activity date | normalized month |
|---|---|---|
| U1 | Jan 2 | Jan |
| U1 | Jan 8 | Jan |
| U1 | Feb 4 | Feb |
| U2 | Jan 3 | Jan |

`SELECT DISTINCT UserId, DATE_TRUNC(...)` compresses repeated user/month activity.

### Step 1: Left join January to the next month

| January user | February match |
|---|---|
| U1 | U1 |
| U2 | `NULL` |

The `LEFT JOIN` keeps U2, even though no February row exists.

### Step 2: Count

| January cohort | active users | retained users |
|---|---:|---:|
| Jan | 2 | 1 |

### Final query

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

**Functions to remember:** `DATE_TRUNC` changes timestamp grain to month; `DISTINCT` prevents repeated events from inflating users; `COUNT(DISTINCT ...)` counts people rather than activity rows.

## Query 15 - Top three unique salaries per department

**Goal:** Return employees whose salary belongs to one of the department's top three distinct salary tiers.

### Step 0: Partition and rank

| department | employee | salary | dense rank |
|---|---|---:|---:|
| Engineering | A | 100 | 1 |
| Engineering | B | 100 | 1 |
| Engineering | C | 90 | 2 |
| Engineering | D | 80 | 3 |
| Engineering | E | 70 | 4 |

### Step 1: Filter ranks 1-3

| employee | salary | returned? |
|---|---:|---|
| A | 100 | yes |
| B | 100 | yes |
| C | 90 | yes |
| D | 80 | yes |
| E | 70 | no |

### Final query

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

**Function to remember:** `DENSE_RANK` ranks value tiers. A tie does not cause the next unique salary to skip a number.

## Query 16 - Users with overlapping sessions

**Goal:** Identify users whose next session begins before the current session ends.

### Step 0: Source rows

| user | session | start | end |
|---|---|---|---|
| U1 | S1 | 09:00 | 10:00 |
| U1 | S2 | 09:30 | 11:00 |
| U2 | S3 | 09:00 | 10:00 |
| U2 | S4 | 10:00 | 11:00 |

### Step 1: Add next session start

| user | session | end | next start |
|---|---|---|---|
| U1 | S1 | 10:00 | 09:30 |
| U1 | S2 | 11:00 | `NULL` |
| U2 | S3 | 10:00 | 10:00 |
| U2 | S4 | 11:00 | `NULL` |

### Step 2: Compare end and next start

`10:00 > 09:30` is true for U1. `10:00 > 10:00` is false for U2 because touching boundaries do not overlap under the strict comparison.

### Final query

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

**Function to remember:** `LEAD` supplies the next row's value. `DISTINCT` returns a user once even if they have multiple overlapping pairs.

## Query 17 - Login streak start, end, and length

**Goal:** Group consecutive login dates into islands.

### Step 0: Remove duplicate user/date rows

| user | login date |
|---|---|
| U1 | Jan 1 |
| U1 | Jan 2 |
| U1 | Jan 3 |
| U1 | Jan 5 |
| U1 | Jan 6 |

### Step 1: Add a row number and subtract it from the date

| date | row number | date - row number | island |
|---|---:|---|---|
| Jan 1 | 1 | Dec 31 | A |
| Jan 2 | 2 | Dec 31 | A |
| Jan 3 | 3 | Dec 31 | A |
| Jan 5 | 4 | Jan 1 | B |
| Jan 6 | 5 | Jan 1 | B |

Consecutive dates and consecutive row numbers advance together, so their difference stays constant.

### Step 2: Group the islands

| user | island | start | end | length |
|---|---|---|---|---:|
| U1 | A | Jan 1 | Jan 3 | 3 |
| U1 | B | Jan 5 | Jan 6 | 2 |

### Final query

```sql
WITH grouped_days AS (
    SELECT
        UserId,
        LoginDate,
        LoginDate
          - (
                ROW_NUMBER() OVER (
                    PARTITION BY UserId
                    ORDER BY LoginDate
                ) * INTERVAL '1 day'
            ) AS streak_group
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

**Functions to remember:** `ROW_NUMBER` creates the sequence; `MIN`, `MAX`, and `COUNT` compress each island into its summary.

## Query 18 - All direct and indirect reports

**Goal:** Traverse an employee hierarchy below manager ID 1.

### Step 0: Source tree

```text
CEO (1)
└── Manager (2)
    └── Developer (3)
```

### Step 1: Anchor member

| id | name | level |
|---:|---|---:|
| 1 | CEO | 0 |

### Step 2: Recursive member adds children

| pass | id | name | manager_id | level |
|---:|---:|---|---:|---:|
| 1 | 2 | Manager | 1 | 1 |
| 2 | 3 | Developer | 2 | 2 |

### Step 3: Exclude the root

The final `WHERE HierarchyLevel > 0` returns Manager and Developer, not CEO.

### Final query

```sql
WITH RECURSIVE org_chart AS (
    SELECT Id, Name, ManagerId, 0 AS HierarchyLevel
    FROM Employee
    WHERE Id = 1

    UNION ALL

    SELECT
        e.Id,
        e.Name,
        e.ManagerId,
        oc.HierarchyLevel + 1
    FROM Employee e
    JOIN org_chart oc ON e.ManagerId = oc.Id
)
SELECT Id, Name, ManagerId, HierarchyLevel
FROM org_chart
WHERE HierarchyLevel > 0
ORDER BY HierarchyLevel, Name;
```

**Function to remember:** A recursive CTE has an anchor and a recursive member. It adds rows level by level until no child matches remain.

## Query 19 - Rolling 30-day account total

**Goal:** Sum amounts in the previous 30 calendar days, including the current date.

### Step 0: Source rows

| account | date | amount |
|---|---|---:|
| A1 | Jan 1 | 100 |
| A1 | Jan 20 | 50 |
| A1 | Feb 15 | 25 |

### Step 1: Apply the calendar-value frame

| current date | dates within current date - 30 days through current date | sum |
|---|---|---:|
| Jan 1 | Jan 1 | 100 |
| Jan 20 | Jan 1, Jan 20 | 150 |
| Feb 15 | Jan 20, Feb 15 | 75 |

Jan 1 is 45 days before Feb 15 and is excluded. `RANGE` examines date values; `ROWS` would examine a number of records.

### Final query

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

**Function to remember:** `RANGE` defines a value interval. Use it for calendar windows when dates can be missing.

## Query 20 - Historical interest rate at a point in time

**Goal:** Find the rate active for `SAVINGS` on `2025-06-15`.

### Step 0: Source history

| account type | effective start | rate |
|---|---|---:|
| SAVINGS | Jan 1 | 1.00 |
| SAVINGS | Jun 1 | 1.50 |

### Step 1: Use `LEAD` to create end dates

| start | next start as end | interval |
|---|---|---|
| Jan 1 | Jun 1 | Jan 1 inclusive to Jun 1 exclusive |
| Jun 1 | 9999-12-31 | Jun 1 inclusive to open future |

### Step 2: Point-in-time predicate

`target >= EffectiveStartDate AND target < EffectiveEndDate` matches only the second row, so the active rate is `1.50`.

### Final query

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

**Functions to remember:** `LEAD` finds the next change, and `COALESCE` supplies an end date for the current row.

---

# Part II - Queries from the Practice Workbook PDF

## Drill 1A - Latest subscription plan per user

| user | changed_at | plan | `ROW_NUMBER` |
|---|---|---|---:|
| U1 | Jan 1 | Basic | 2 |
| U1 | Feb 1 | Pro | 1 -> keep |

`PARTITION BY user_id` starts a separate sequence for each user. Descending date and ID order places the current row first.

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

## Drill 1B - First product for repeat buyers

| customer | product | row number | total orders |
|---|---|---:|---:|
| C1 | P10 | 1 -> keep | 2 |
| C1 | P20 | 2 | 2 |
| C2 | P30 | 1 | 1 -> exclude |

`ROW_NUMBER` identifies the first order while `COUNT(*) OVER` adds the customer's order count without collapsing rows.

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
SELECT customer_id, product_id AS first_product_id
FROM customer_orders
WHERE row_num = 1
  AND total_orders >= 2;
```

## Drill 2A - Account ledger running balance

| type | amount | signed amount | running balance |
|---|---:|---:|---:|
| DEPOSIT | 100 | 100 | 100 |
| WITHDRAWAL | 30 | -30 | 70 |
| DEPOSIT | 20 | 20 | 90 |

`CASE` changes the sign, then the explicit running `SUM` accumulates values by account.

```sql
SELECT
    account_id,
    tx_id,
    tx_date,
    SUM(
        CASE WHEN tx_type = 'DEPOSIT' THEN amount ELSE -amount END
    ) OVER (
        PARTITION BY account_id
        ORDER BY tx_date, tx_id
        ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
    ) AS running_balance
FROM transactions
ORDER BY account_id, tx_date, tx_id;
```

## Drill 2B - First date product revenue reaches $10,000

### Step 1: Compress sales to one product/day

| product | date | sales on date | daily revenue |
|---|---|---|---:|
| P1 | Jan 1 | 2,000 + 4,000 | 6,000 |
| P1 | Jan 2 | 4,000 | 4,000 |

### Step 2: Add cumulative revenue

| product | date | daily revenue | cumulative revenue |
|---|---|---:|---:|
| P1 | Jan 1 | 6,000 | 6,000 |
| P1 | Jan 2 | 4,000 | 10,000 -> first match |

```sql
WITH daily AS (
    SELECT product_id, sale_date, SUM(revenue) AS day_revenue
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
SELECT product_id, MIN(sale_date) AS milestone_date
FROM running
WHERE cumulative_revenue >= 10000
GROUP BY product_id;
```

The first `GROUP BY` establishes daily grain. The second `GROUP BY` selects the earliest qualifying date.

## Drill 3A - Month-over-month active-user growth

| month | distinct users | MAU | previous MAU | growth |
|---|---|---:|---:|---:|
| Jan | U1, U2 | 2 | `NULL` | `NULL` |
| Feb | U1, U2, U3 | 3 | 2 | 50% |

`DATE_TRUNC` creates month buckets, `COUNT(DISTINCT)` compresses events into users, and `LAG` adds the previous bucket's value.

```sql
WITH monthly_mau AS (
    SELECT
        DATE_TRUNC('month', login_date) AS month_start,
        COUNT(DISTINCT user_id) AS mau
    FROM app_logins
    GROUP BY DATE_TRUNC('month', login_date)
)
SELECT
    month_start,
    mau,
    ROUND(
        (mau - LAG(mau) OVER (ORDER BY month_start)) * 100.0
        / NULLIF(LAG(mau) OVER (ORDER BY month_start), 0),
        2
    ) AS mom_pct
FROM monthly_mau
ORDER BY month_start;
```

## Drill 3B - Year-over-year same-month revenue

| year | month | revenue | previous same month | growth |
|---:|---:|---:|---:|---:|
| 2025 | May | 100 | `NULL` | `NULL` |
| 2026 | May | 125 | 100 | 25% |

`PARTITION BY mth` means May is compared with May rather than with the previous calendar row.

```sql
SELECT
    yr,
    mth,
    revenue,
    LAG(revenue) OVER (
        PARTITION BY mth ORDER BY yr
    ) AS last_year_same_month_revenue,
    ROUND(
        (revenue - LAG(revenue) OVER (
            PARTITION BY mth ORDER BY yr
        )) * 100.0
        / NULLIF(LAG(revenue) OVER (
            PARTITION BY mth ORDER BY yr
        ), 0),
        2
    ) AS yoy_pct
FROM monthly_revenue
ORDER BY yr, mth;
```

## Drill 4A - Contiguous stadium seat blocks

| seat | row number | `seat_id - row_number` |
|---:|---:|---:|
| 1 | 1 | 0 |
| 2 | 2 | 0 |
| 3 | 3 | 0 |
| 7 | 4 | 3 |
| 8 | 5 | 3 |

The constant difference is an island key. Group key 0 becomes seats 1-3; key 3 becomes seats 7-8.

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

## Drill 4B - Longest unbroken winning streak

| result | all-match row | win row | island key |
|---|---:|---:|---:|
| WIN | 1 | 1 | 0 |
| WIN | 2 | 2 | 0 |
| LOSS | 3 | - | - |
| WIN | 4 | 3 | 1 |
| WIN | 5 | 4 | 1 |
| WIN | 6 | 5 | 1 |

The two win groups contain 2 and 3 rows. `MAX(streak_length)` returns 3.

```sql
WITH numbered_matches AS (
    SELECT
        player_id,
        match_date,
        result,
        ROW_NUMBER() OVER (
            PARTITION BY player_id ORDER BY match_date
        ) AS all_row_num
    FROM matches
),
win_islands AS (
    SELECT
        player_id,
        all_row_num - ROW_NUMBER() OVER (
            PARTITION BY player_id ORDER BY match_date
        ) AS win_group
    FROM numbered_matches
    WHERE result = 'WIN'
),
streaks AS (
    SELECT player_id, win_group, COUNT(*) AS streak_length
    FROM win_islands
    GROUP BY player_id, win_group
)
SELECT player_id, MAX(streak_length) AS max_win_streak
FROM streaks
GROUP BY player_id;
```

## Drill 5A - Session duration summary

### Step 1: Read the previous event

| click | previous click | gap |
|---|---|---:|
| 09:00 | `NULL` | - |
| 09:10 | 09:00 | 10 min |
| 09:30 | 09:10 | 20 min |

### Step 2: Convert gaps to flags and a running session ID

| click | new-session flag | session ID |
|---|---:|---:|
| 09:00 | 1 | 1 |
| 09:10 | 0 | 1 |
| 09:30 | 1 | 2 |

### Step 3: Compress by session

| session | start | end | event count |
|---:|---|---|---:|
| 1 | 09:00 | 09:10 | 2 |
| 2 | 09:30 | 09:30 | 1 |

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

## Drill 5B - Bounce rate

With the 30-minute timeout, clicks at 09:00, 09:10, and 10:00 become:

| session | event count | bounced |
|---:|---:|---|
| 1 | 2 | no |
| 2 | 1 | yes |

One of two sessions is a bounce, so the rate is 50%.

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
            PARTITION BY user_id ORDER BY click_ts
        ) AS session_id
    FROM flags
),
session_counts AS (
    SELECT user_id, session_id, COUNT(*) AS event_count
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

## Drill 6A - Onboarding funnel by acquisition channel

### Step-by-step visualization

| user | channel | event |
|---|---|---|
| U1 | Ads | signup |
| U1 | Ads | verify_email |
| U2 | Ads | signup |

Conditional distinct counts produce:

| channel | signups | verified | first posts |
|---|---:|---:|---:|
| Ads | 2 | 1 | 0 |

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

`COUNT(DISTINCT CASE...)` returns only users whose row satisfies that stage condition.

## Drill 6B - Average time from cart to payment

### Step 1: Collapse events to first milestones

| user | first cart | first payment |
|---|---|---|
| U1 | 10:00 | 10:20 |
| U2 | 10:30 | 10:10 |

### Step 2: Validate chronology

| user | duration | valid? |
|---|---:|---|
| U1 | 20 minutes | yes |
| U2 | -20 minutes | no |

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

`MIN(CASE...)` pivots event rows into one row per user before calculating time.

## Drill 7A - Day-1 and day-7 mobile retention

### Step-by-step visualization

| install date | user | matching activity |
|---|---|---|
| Jan 1 | U1 | Jan 2 |
| Jan 1 | U1 | Jan 8 |
| Jan 1 | U2 | `NULL` |

The cohort size is 2. Conditional distinct counts find one Day-1 user and one Day-7 user, so both percentages are 50%.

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

## Drill 7B - Revenue retention by cohort

### Step 1: Assign a cohort

| customer | invoice months | cohort month |
|---|---|---|
| C1 | Jan, Feb | Jan |
| C2 | Jan | Jan |

### Step 2: Calculate a month index and aggregate revenue

| cohort | month index | revenue | month-0 baseline | retention |
|---|---:|---:|---:|---:|
| Jan | 0 | 100 | 100 | 100% |
| Jan | 1 | 50 | 100 | 50% |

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
            PARTITION BY cohort_month ORDER BY month_index
        ),
        2
    ) AS net_dollar_retention_pct
FROM revenue_by_index
WHERE month_index BETWEEN 0 AND 2
ORDER BY cohort_month, month_index;
```

`FIRST_VALUE` repeats the month-0 revenue within the cohort, so no extra self-join is needed.

## Drill 8A - Top two products per category

| product | total revenue | dense rank |
|---|---:|---:|
| A | 100 | 1 |
| B | 80 | 2 |
| C | 80 | 2 |

`DENSE_RANK <= 2` returns A, B, and C because B and C tie at rank 2.

```sql
WITH product_totals AS (
    SELECT category, product_name, SUM(revenue) AS total_revenue
    FROM sales
    GROUP BY category, product_name
),
ranked_products AS (
    SELECT
        product_totals.*,
        DENSE_RANK() OVER (
            PARTITION BY category ORDER BY total_revenue DESC
        ) AS revenue_rank
    FROM product_totals
)
SELECT category, product_name, total_revenue
FROM ranked_products
WHERE revenue_rank <= 2;
```

The first `GROUP BY` is necessary because ranking must use total product revenue, not one sale row.

## Drill 8B - Median salary per department

| salary | ascending rank | descending rank | absolute difference |
|---:|---:|---:|---:|
| 80 | 1 | 3 | 2 |
| 100 | 2 | 2 | 0 -> keep |
| 120 | 3 | 1 | 2 |

For an even number of employees, two middle rows have difference 1 and `AVG` calculates their midpoint.

```sql
WITH ranked AS (
    SELECT
        dept,
        salary,
        ROW_NUMBER() OVER (
            PARTITION BY dept ORDER BY salary, emp_id
        ) AS ascending_rank,
        ROW_NUMBER() OVER (
            PARTITION BY dept ORDER BY salary DESC, emp_id DESC
        ) AS descending_rank
    FROM employees
)
SELECT dept, AVG(salary) AS median_salary
FROM ranked
WHERE ABS(ascending_rank - descending_rank) <= 1
GROUP BY dept;
```

## Drill 9A - Order status breakdown by store

### Step-by-step visualization

| status | completed flag | cancelled flag | returned flag |
|---|---:|---:|---:|
| COMPLETED | 1 | `NULL` | `NULL` |
| CANCELLED | `NULL` | 1 | `NULL` |
| RETURNED | `NULL` | `NULL` | 1 |

After `GROUP BY store_id`, the counts are completed 1, cancelled 1, returned 1. The cancellation rate is `1 / 3 * 100 = 33.33%`.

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

`COUNT(CASE WHEN...)` counts only non-NULL condition results. Do not write `ELSE 0` inside this counting pattern because zero is still non-NULL.

## Drill 9B - EAV attributes to a wide profile

### Step-by-step visualization

Input:

| user | key | value |
|---|---|---|
| U1 | country | US |
| U1 | tier | Pro |

Conditional expressions:

| key | country expression | tier expression | theme expression |
|---|---|---|---|
| country | US | `NULL` | `NULL` |
| tier | `NULL` | Pro | `NULL` |

After grouping and taking `MAX`:

| user | country | tier | theme |
|---|---|---|---|
| U1 | US | Pro | `NULL` |

```sql
SELECT
    user_id,
    MAX(CASE WHEN attr_key = 'country' THEN attr_val END) AS country,
    MAX(CASE WHEN attr_key = 'tier' THEN attr_val END) AS tier,
    MAX(CASE WHEN attr_key = 'theme' THEN attr_val END) AS theme
FROM user_attrs
GROUP BY user_id;
```

`MAX` is acting as a pivoting aggregate for a string value. It assumes one meaningful value per user/key.

## Drill 10A - Products frequently bought together

### Step 0: One order with products 1, 2, and 3

The self-join tests every pair, but `a.product_id < b.product_id` keeps only:

| left product | right product | pair |
|---:|---:|---|
| 1 | 2 | (1, 2) |
| 1 | 3 | (1, 3) |
| 2 | 3 | (2, 3) |

### Step 1: Count the same pair across orders

| product 1 | product 2 | number of orders |
|---:|---:|---:|
| 1 | 2 | 25 |
| 1 | 3 | 18 |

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

The strict inequality prevents `(1, 1)` and prevents both `(1, 2)` and `(2, 1)`.

## Drill 10B - Rising-temperature days

### Step-by-step visualization

| today date | today temperature | previous date found | yesterday temperature | result |
|---|---:|---|---:|---|
| Jan 1 | 10 | no | - | no |
| Jan 2 | 12 | Jan 1 | 10 | keep |
| Jan 4 | 11 | Jan 3 missing | - | no |

The self-join requires an exact one-day date relationship.

```sql
SELECT today.id
FROM weather today
JOIN weather yesterday
    ON today.record_date = yesterday.record_date + INTERVAL '1 day'
WHERE today.temperature > yesterday.temperature;
```

## Drill 11A - Dynamic calendar date spine

### Step-by-step recursion

| pass | current row generated |
|---:|---|
| anchor | 2026-01-01 |
| 1 | 2026-01-02 |
| 2 | 2026-01-03 |
| ... | ... |
| final | 2026-01-31 |

The recursive member adds one day. The `WHERE` condition stops the next pass after the end date.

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

## Drill 11B - Total direct and indirect subordinates per manager

### Step 0: Start every employee as a possible root

| manager root | descendant | depth |
|---|---|---:|
| CEO | CEO | 0 |
| Manager | Manager | 0 |
| Developer | Developer | 0 |

### Step 1: Add children recursively

| manager root | descendant | depth |
|---|---|---:|
| CEO | Manager | 1 |
| CEO | Developer | 2 |
| Manager | Developer | 1 |

### Step 2: Remove depth 0 and count

| manager root | direct + indirect subordinates |
|---|---:|
| CEO | 2 |
| Manager | 1 |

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

## Drill 12A - Three-month rolling revenue per product line

### Step-by-step visualization

| month | amount | frame | average |
|---|---:|---|---:|
| Jan | 100 | Jan | 100 |
| Feb | 200 | Jan-Feb | 150 |
| Mar | 300 | Jan-Mar | 200 |

`PARTITION BY product_line` gives every product line its own moving window. `ROWS BETWEEN 2 PRECEDING AND CURRENT ROW` includes at most three rows.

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

## Drill 12B - Seven-day anomaly threshold

### Step-by-step visualization

| current day | current errors | previous seven values | baseline average | threshold | flag |
|---|---:|---|---:|---:|---|
| Day 8 | 30 | 1, 2, 3, 4, 5, 6, 7 | 4 | 10 | yes |

The current value is excluded by ending the frame at `1 PRECEDING`. The row is eligible only when `COUNT(*) = 7`.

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

---

# Part III - Additional solved queries from the Masterclass Handbook PDF

The handbook repeats several ideas found in the workbook, but it also contains these standalone solved examples. They are included here so the query catalog covers that PDF as well.

## Handbook 1 - Latest record per email

### Step-by-step visualization

| id | email | updated | row number |
|---:|---|---|---:|
| 104 | amy@mail.com | May 10 | 1 -> keep |
| 101 | amy@mail.com | May 1 | 2 -> remove |
| 105 | bob@mail.com | May 12 | 1 -> keep |

```sql
WITH ranked_records AS (
    SELECT
        customer_id,
        email,
        created_at,
        ROW_NUMBER() OVER (
            PARTITION BY email
            ORDER BY created_at DESC, customer_id DESC
        ) AS row_num
    FROM customers
)
SELECT customer_id, email, created_at
FROM ranked_records
WHERE row_num = 1;
```

`ROW_NUMBER` selects one deterministic row per email. The second ordering column resolves equal timestamps.

## Handbook 2 - Running total partitioned by gender

### Step-by-step visualization

| gender | day | points | frame sum |
|---|---|---:|---:|
| F | Jan 1 | 17 | 17 |
| F | Jan 2 | 23 | 40 |
| F | Jan 3 | 10 | 50 |
| M | Jan 1 | 20 | 20 |
| M | Jan 2 | 15 | 35 |

The frame resets when `PARTITION BY gender` changes from F to M.

```sql
SELECT
    gender,
    day,
    SUM(score_points) OVER (
        PARTITION BY gender
        ORDER BY day
        ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
    ) AS total
FROM scores
ORDER BY gender, day;
```

## Handbook 3 - Annual host YoY growth

### Step-by-step visualization

| year | current hosts | previous hosts | growth |
|---:|---:|---:|---:|
| 2023 | 100 | `NULL` | `NULL` |
| 2024 | 125 | 100 | 25% |
| 2025 | 150 | 125 | 20% |

First `GROUP BY` creates one row per year; `LAG` then adds the prior year's count.

```sql
WITH yearly_hosts AS (
    SELECT
        EXTRACT(YEAR FROM created_at) AS reg_year,
        COUNT(DISTINCT host_id) AS current_hosts
    FROM hosts
    GROUP BY EXTRACT(YEAR FROM created_at)
),
lagged_hosts AS (
    SELECT
        reg_year,
        current_hosts,
        LAG(current_hosts) OVER (ORDER BY reg_year) AS previous_hosts
    FROM yearly_hosts
)
SELECT
    reg_year,
    current_hosts,
    previous_hosts,
    ROUND(
        (current_hosts - previous_hosts) * 100.0
        / NULLIF(previous_hosts, 0),
        2
    ) AS yoy_growth_pct
FROM lagged_hosts
ORDER BY reg_year;
```

## Handbook 4 - Consecutive login users with a three-day streak

### Step-by-step visualization

| login date | row number | date minus row number | island |
|---|---:|---|---|
| Mar 1 | 1 | Feb 28 | A |
| Mar 2 | 2 | Feb 28 | A |
| Mar 3 | 3 | Feb 28 | A |
| Mar 6 | 4 | Mar 2 | B |
| Mar 7 | 5 | Mar 2 | B |

Group A has three rows, so the user qualifies.

```sql
WITH distinct_logins AS (
    SELECT DISTINCT
        user_id,
        CAST(login_timestamp AS DATE) AS login_date
    FROM user_logins
),
islands AS (
    SELECT
        user_id,
        login_date,
        login_date - (
            ROW_NUMBER() OVER (
                PARTITION BY user_id ORDER BY login_date
            ) * INTERVAL '1 day'
        ) AS island_id
    FROM distinct_logins
)
SELECT DISTINCT user_id
FROM islands
GROUP BY user_id, island_id
HAVING COUNT(*) >= 3;
```

The first `DISTINCT` is required because duplicate logins on one date would break the subtraction invariant.

## Handbook 5 - Event sessionization with a 30-minute timeout

### Step-by-step visualization

| event time | gap | new-session flag | session ID |
|---|---:|---:|---:|
| 10:00 | `NULL` | 1 | 1 |
| 10:12 | 12 | 0 | 1 |
| 10:28 | 16 | 0 | 1 |
| 11:15 | 47 | 1 | 2 |
| 11:25 | 10 | 0 | 2 |

```sql
WITH event_gaps AS (
    SELECT
        user_id,
        event_time,
        event_type,
        CASE
            WHEN LAG(event_time) OVER (
                PARTITION BY user_id ORDER BY event_time
            ) IS NULL THEN 1
            WHEN EXTRACT(EPOCH FROM (
                event_time - LAG(event_time) OVER (
                    PARTITION BY user_id ORDER BY event_time
                )
            )) / 60.0 > 30 THEN 1
            ELSE 0
        END AS is_new_session
    FROM user_events
)
SELECT
    user_id,
    event_time,
    event_type,
    SUM(is_new_session) OVER (
        PARTITION BY user_id ORDER BY event_time
    ) AS session_id
FROM event_gaps;
```

`LAG` measures the gap; `CASE` creates a boundary; running `SUM` converts boundaries into stable IDs.

## Handbook 6 - Strict product funnel

### Step-by-step visualization

Raw events collapse to milestones:

| user | view time | cart time | purchase time | reached purchase? |
|---|---|---|---|---|
| U1 | 09:00 | 09:05 | 09:10 | yes |
| U2 | 10:00 | 10:04 | `NULL` | no |
| U3 | 11:00 | `NULL` | 11:20 | no: skipped cart |

The user-level CTE changes many event rows into one row per user. Conditional counts then compress users into funnel metrics.

```sql
WITH user_steps AS (
    SELECT
        user_id,
        MIN(CASE WHEN event_name = 'page_view' THEN event_time END) AS view_ts,
        MIN(CASE WHEN event_name = 'add_to_cart' THEN event_time END) AS cart_ts,
        MIN(CASE WHEN event_name = 'purchase' THEN event_time END) AS buy_ts
    FROM events
    GROUP BY user_id
)
SELECT
    COUNT(view_ts) AS step1_views,
    COUNT(CASE
        WHEN cart_ts >= view_ts THEN 1
    END) AS step2_carts,
    COUNT(CASE
        WHEN cart_ts >= view_ts
         AND buy_ts >= cart_ts THEN 1
    END) AS step3_purchases,
    ROUND(
        COUNT(CASE
            WHEN cart_ts >= view_ts
             AND buy_ts >= cart_ts THEN 1
        END) * 100.0 / NULLIF(COUNT(view_ts), 0),
        2
    ) AS overall_conversion_pct
FROM user_steps;
```

## Handbook 7 - Monthly cohort retention matrix

### Step-by-step visualization

| cohort month | cohort size | month 0 | month 1 | month 2 |
|---|---:|---:|---:|---:|
| Jan | 200 | 200 / 100% | 90 / 45% | 60 / 30% |
| Feb | 250 | 250 / 100% | 120 / 48% | - |

```sql
WITH user_cohorts AS (
    SELECT
        user_id,
        DATE_TRUNC('month', MIN(order_date)) AS cohort_month
    FROM orders
    GROUP BY user_id
),
user_activities AS (
    SELECT DISTINCT
        o.user_id,
        c.cohort_month,
        (
            (EXTRACT(YEAR FROM o.order_date)
             - EXTRACT(YEAR FROM c.cohort_month)) * 12
            + EXTRACT(MONTH FROM o.order_date)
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
            PARTITION BY cohort_month ORDER BY month_number
        ),
        2
    ) AS retention_pct
FROM user_activities
GROUP BY cohort_month, month_number
ORDER BY cohort_month, month_number;
```

The first CTE finds the baseline cohort. The second assigns activity to a month index. The final grouping compresses users into the cohort matrix.

## Handbook 8 - Top N employees per department

### Step-by-step visualization

| department | employee | salary | dense rank |
|---|---|---:|---:|
| Eng | Alice | 150,000 | 1 |
| Eng | Bob | 150,000 | 1 |
| Eng | Cara | 140,000 | 2 |

```sql
WITH ranked_employees AS (
    SELECT
        department_id,
        employee_name,
        salary,
        DENSE_RANK() OVER (
            PARTITION BY department_id
            ORDER BY salary DESC
        ) AS rank_number
    FROM employees
)
SELECT department_id, employee_name, salary
FROM ranked_employees
WHERE rank_number <= 3;
```

`DENSE_RANK` includes all employees in the top three salary tiers.

## Handbook 9 - Regional sales pivot

### Step-by-step visualization

Input:

| quarter | region | revenue |
|---|---|---:|
| Q1 | North | 500 |
| Q1 | South | 300 |
| Q1 | West | 200 |

Conditional expressions produce one output row:

| quarter | north sales | south sales | west sales | total |
|---|---:|---:|---:|---:|
| Q1 | 500 | 300 | 200 | 1,000 |

```sql
SELECT
    quarter,
    SUM(CASE WHEN region = 'North' THEN revenue ELSE 0 END) AS north_sales,
    SUM(CASE WHEN region = 'South' THEN revenue ELSE 0 END) AS south_sales,
    SUM(CASE WHEN region = 'West' THEN revenue ELSE 0 END) AS west_sales,
    SUM(revenue) AS total_sales
FROM regional_sales
GROUP BY quarter
ORDER BY quarter;
```

`GROUP BY quarter` compresses all region rows for one quarter; each `CASE` routes a value to one column.

## Handbook 10 - Employees earning more than their manager

### Step-by-step visualization

| employee | employee salary | manager | manager salary | result |
|---|---:|---|---:|---|
| Joe | 95,000 | Sam | 80,000 | keep |
| Henry | 75,000 | Max | 90,000 | remove |

```sql
SELECT
    e.name AS employee_name,
    e.salary AS employee_salary,
    m.name AS manager_name,
    m.salary AS manager_salary
FROM employees e
JOIN employees m
    ON e.manager_id = m.employee_id
WHERE e.salary > m.salary;
```

This is the handbook's generic version of the same self-join used in Query 2.

## Handbook 11 - Recursive direct and indirect reports

### Step-by-step visualization

```text
Pass 0: Sarah (level 0)
Pass 1: David (level 1)
Pass 2: Priya (level 2)
Pass 3: Liam (level 3)
```

```sql
WITH RECURSIVE org_hierarchy AS (
    SELECT
        employee_id,
        employee_name,
        manager_id,
        0 AS level
    FROM employees
    WHERE employee_id = 1

    UNION ALL

    SELECT
        e.employee_id,
        e.employee_name,
        e.manager_id,
        h.level + 1
    FROM employees e
    JOIN org_hierarchy h
        ON e.manager_id = h.employee_id
)
SELECT employee_id, employee_name, level
FROM org_hierarchy
WHERE level > 0;
```

The anchor creates the root row. The recursive member appends children until the hierarchy has no more matches.

## Handbook 12 - Seven-day restaurant moving average

### Step 1: Compress visits to one row per day

| date | visit amounts | daily total |
|---|---|---:|
| Jan 1 | 20 + 30 | 50 |
| Jan 2 | 60 | 60 |
| Jan 3 | 70 | 70 |

### Step 2: Move the seven-row frame

| current day | frame | average | count |
|---|---|---:|---:|
| Day 6 | Days 1-6 | partial | 6 |
| Day 7 | Days 1-7 | 78.57 | 7 |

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
        ROUND(AVG(daily_total) OVER (
            ORDER BY visit_date
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ), 2) AS average_amount,
        COUNT(*) OVER (
            ORDER BY visit_date
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ) AS day_count
    FROM daily_revenue
)
SELECT visit_date, daily_total, average_amount
FROM rolling_calc
WHERE day_count = 7
ORDER BY visit_date;
```

The first CTE establishes day grain. The second CTE adds both the average and the frame count; the outer query removes incomplete windows.

---

# Visual checklist before writing any query

Before writing a query, draw the expected table after each stage:

1. **Source grain:** What does one raw row represent?
2. **Join result:** Did the join preserve, remove, or multiply rows?
3. **Window helper:** Did `PARTITION BY` keep rows while resetting the calculation?
4. **Group result:** Which rows did `GROUP BY` compress into one row?
5. **Outer filter:** Am I filtering a window result only after it exists?
6. **NULL/zero behavior:** What does the first row, missing join, or zero denominator become?
7. **Final grain:** Does one output row now represent exactly what the prompt requested?

If you can draw the intermediate table, the SQL usually becomes a translation of that drawing.

---

# Part IV - Combined mechanics query from the Functions & Window Mechanics PDF

The visual reference ends with a production-style query that combines date truncation, conditional aggregation, offsets, moving windows, ranking, and safe percentage math.

## Combined daily metrics query

### Step 0: Raw order rows

| created_at | status | amount |
|---|---|---:|
| Jan 1 09:00 | PAID | 100 |
| Jan 1 11:00 | REFUNDED | 20 |
| Jan 2 10:00 | PAID | 150 |

### Step 1: `daily_clean` compresses to one row per day

`DATE_TRUNC('day', created_at)` maps timestamps to days. The conditional `SUM` counts only paid revenue.

| day | paid revenue |
|---|---:|
| Jan 1 | 100 |
| Jan 2 | 150 |

### Step 2: `window_metrics` adds columns without removing daily rows

| day | paid revenue | previous day revenue | rolling 7-day average | rank by revenue |
|---|---:|---:|---:|---:|
| Jan 1 | 100 | `NULL` | 100 | 2 |
| Jan 2 | 150 | 100 | 125 | 1 |

`LAG` adds the prior day, `AVG OVER` calculates the moving frame, and `DENSE_RANK` ranks days globally.

### Step 3: Final safe growth calculation

For Jan 2: `(150 - 100) * 100 / 100 = 50%`. Jan 1 has no previous day, so its growth is `NULL`.

### Final query

```sql
WITH daily_clean AS (
    SELECT
        DATE_TRUNC('day', created_at) AS metric_date,
        SUM(
            CASE WHEN status = 'PAID' THEN amount ELSE 0 END
        ) AS paid_revenue
    FROM orders
    GROUP BY DATE_TRUNC('day', created_at)
),
window_metrics AS (
    SELECT
        metric_date,
        paid_revenue,
        LAG(paid_revenue) OVER (
            ORDER BY metric_date
        ) AS previous_day_revenue,
        AVG(paid_revenue) OVER (
            ORDER BY metric_date
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ) AS rolling_7_day_average,
        DENSE_RANK() OVER (
            ORDER BY paid_revenue DESC
        ) AS best_day_rank
    FROM daily_clean
)
SELECT
    metric_date,
    paid_revenue,
    ROUND(rolling_7_day_average, 2) AS rolling_7_day_average,
    best_day_rank,
    ROUND(
        (paid_revenue - previous_day_revenue) * 100.0
        / NULLIF(previous_day_revenue, 0),
        2
    ) AS day_over_day_growth_pct
FROM window_metrics
ORDER BY metric_date;
```

**What each construct does:** `DATE_TRUNC` establishes date grain; `CASE` controls which rows contribute to revenue; `GROUP BY` compresses timestamps into daily rows; `LAG`, `AVG OVER`, and `DENSE_RANK` add independent helper columns; `NULLIF` makes the percentage safe when the prior value is zero.
