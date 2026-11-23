# Interval Problems: Visual Problem Guide

This directory contains **4 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | SUMMARY RANGES (LeetCode 228) | [`P25_SummaryRanges.java`](P25_SummaryRanges.java) | Array, string, or simulation |
| 2 | MERGE INTERVALS (LeetCode 56) | [`P26_MergeIntervals.java`](P26_MergeIntervals.java) | Array, string, or simulation |
| 3 | INSERT INTERVAL (LeetCode 57) | [`P27_InsertInterval.java`](P27_InsertInterval.java) | Array, string, or simulation |
| 4 | MINIMUM NUMBER OF ARROWS TO BURST BALLOONS (LeetCode 452) | [`P28_MinimumNumberOfArrowsToBurstBalloons.java`](P28_MinimumNumberOfArrowsToBurstBalloons.java) | Dynamic programming |

---

## 1. SUMMARY RANGES (LeetCode 228)

**Class:** `P25_SummaryRanges`
**Source:** [`P25_SummaryRanges.java`](P25_SummaryRanges.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[25 / 28] - SUMMARY RANGES (LeetCode 228)

PROBLEM STATEMENT:
Given a sorted unique integer array `nums`, return the smallest sorted list of
ranges that cover all the numbers in the array exactly.
Each range `[a, b]` should be formatted as:
- `"a->b"` if `a != b`
- `"a"`    if `a == b`

INTERVIEW INTUITION & EVOLUTION:
1. Two-Pointer / Sliding Window (Anchor & Explorer) Approach:
   - **Step 1:** Set an anchor `start = nums[i]` at the beginning of each potential range.
   - **Step 2:** Look ahead to find consecutive elements using the condition `nums[i] + 1 == nums[i + 1]`.
     *Interview Pro-Tip on Integer Overflow:* Avoid writing `nums[i + 1] - nums[i] == 1`, because subtraction
     can overflow for extreme values like `Integer.MAX_VALUE` or negative numbers. Always use addition (`nums[i] + 1 == nums[i + 1]`).
   - **Step 3:** When the consecutive chain breaks, format and append the range:
     - If `start == nums[i]`, append single value string `"start"`.
     - Else, append range string `"start->nums[i]"`.

COMPLEXITY:
- Time:  O(n) - Single linear pass where the inner lookahead loop advances index `i` through each element at most once.
- Space: O(1) - Constant auxiliary memory space (ignoring the output result list).

EXAMPLES:
- `nums = [0, 1, 2, 4, 5, 7]`         -> `["0->2", "4->5", "7"]`
- `nums = [0, 2, 3, 4, 6, 8, 9]`     -> `["0", "2->4", "6", "8->9"]`

VISUAL DRY RUN (for `[0, 1, 2, 4, 5, 7]`):
  - Start range at `0`. Lookahead finds `1` and `2` are consecutive, so `i` advances to index `2`.
    Since `start (0) != nums[i] (2)`, emits `"0->2"`.
  - Next range starts at `4`. Lookahead finds `5` is consecutive, advances `i` to index `4`. Emits `"4->5"`.
  - Next range starts at `7`. No successor exists (`7 + 1 != ...`), emits single value `"7"`.
  - Returns `["0->2", "4->5", "7"]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is addition preferred over subtraction when checking for consecutive numbers?
   (Addition (`nums[i] + 1 == nums[i + 1]`) avoids potential integer overflow errors that can occur when subtracting negative and positive bounds near `Integer.MIN_VALUE` or `Integer.MAX_VALUE`.)
2. What edge cases are handled automatically?
   (Empty arrays return an empty list immediately, and single-element arrays correctly bypass the lookahead loop and format as a single string.)

Scan consecutive numbers using addition to prevent integer overflow
Append the formatted range based on whether it's a single element or a span
Expected: ["0->2", "4->5", "7"]
Expected: ["0", "2->4", "6", "8->9"]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "start"

index : 0 1 2 3 4
value : s t a r t
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[0, 1, 2, 4, 5, 7]`):
  - Start range at `0`. Lookahead finds `1` and `2` are consecutive, so `i` advances to index `2`.
    Since `start (0) != nums[i] (2)`, emits `"0->2"`.
  - Next range starts at `4`. Lookahead finds `5` is consecutive, advances `i` to index `4`. Emits `"4->5"`.
  - Next range starts at `7`. No successor exists (`7 + 1 != ...`), emits single value `"7"`.
  - Returns `["0->2", "4->5", "7"]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is addition preferred over subtraction when checking for consecutive numbers?
   (Addition (`nums[i] + 1 == nums[i + 1]`) avoids potential integer overflow errors that can occur when subtracting negative and positive bounds near `Integer.MIN_VALUE` or `Integer.MAX_VALUE`.)
2. What edge cases are handled automatically?
   (Empty arrays return an empty list immediately, and single-element arrays correctly bypass the lookahead loop and format as a single string.)

Scan consecutive numbers using addition to prevent integer overflow
Append the formatted range based on whether it's a single element or a span
Expected: ["0->2", "4->5", "7"]
Expected: ["0", "2->4", "6", "8->9"]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass where the inner lookahead loop advances index `i` through each element at most once. |
| Space: O(1) - Constant auxiliary memory space (ignoring the output result list). |

### Exact solution code

<details>
<summary>Open `P25_SummaryRanges.java`</summary>

```java
package DSA.Intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * [25 / 28] - SUMMARY RANGES (LeetCode 228)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a sorted unique integer array `nums`, return the smallest sorted list of
 * ranges that cover all the numbers in the array exactly.
 * Each range `[a, b]` should be formatted as:
 * - `"a->b"` if `a != b`
 * - `"a"`    if `a == b`
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Two-Pointer / Sliding Window (Anchor & Explorer) Approach:
 *    - **Step 1:** Set an anchor `start = nums[i]` at the beginning of each potential range.
 *    - **Step 2:** Look ahead to find consecutive elements using the condition `nums[i] + 1 == nums[i + 1]`.
 *      *Interview Pro-Tip on Integer Overflow:* Avoid writing `nums[i + 1] - nums[i] == 1`, because subtraction
 *      can overflow for extreme values like `Integer.MAX_VALUE` or negative numbers. Always use addition (`nums[i] + 1 == nums[i + 1]`).
 *    - **Step 3:** When the consecutive chain breaks, format and append the range:
 *      - If `start == nums[i]`, append single value string `"start"`.
 *      - Else, append range string `"start->nums[i]"`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass where the inner lookahead loop advances index `i` through each element at most once.
 * - Space: O(1) - Constant auxiliary memory space (ignoring the output result list).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `nums = [0, 1, 2, 4, 5, 7]`         -> `["0->2", "4->5", "7"]`
 * - `nums = [0, 2, 3, 4, 6, 8, 9]`     -> `["0", "2->4", "6", "8->9"]`
 *
 * VISUAL DRY RUN (for `[0, 1, 2, 4, 5, 7]`):
 *   - Start range at `0`. Lookahead finds `1` and `2` are consecutive, so `i` advances to index `2`.
 *     Since `start (0) != nums[i] (2)`, emits `"0->2"`.
 *   - Next range starts at `4`. Lookahead finds `5` is consecutive, advances `i` to index `4`. Emits `"4->5"`.
 *   - Next range starts at `7`. No successor exists (`7 + 1 != ...`), emits single value `"7"`.
 *   - Returns `["0->2", "4->5", "7"]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is addition preferred over subtraction when checking for consecutive numbers?
 *    (Addition (`nums[i] + 1 == nums[i + 1]`) avoids potential integer overflow errors that can occur when subtracting negative and positive bounds near `Integer.MIN_VALUE` or `Integer.MAX_VALUE`.)
 * 2. What edge cases are handled automatically?
 *    (Empty arrays return an empty list immediately, and single-element arrays correctly bypass the lookahead loop and format as a single string.)
 */
public class P25_SummaryRanges {

    public static List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int start = nums[i];

            // Scan consecutive numbers using addition to prevent integer overflow
            while (i + 1 < n && nums[i] + 1 == nums[i + 1]) {
                i++;
            }

            // Append the formatted range based on whether it's a single element or a span
            if (start == nums[i]) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + nums[i]);
            }

            i++; // Advance to the start of the next range
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums1 = {0, 1, 2, 4, 5, 7};
        int[] nums2 = {0, 2, 3, 4, 6, 8, 9};

        System.out.println("P25 Output (Test 1): " + summaryRanges(nums1));
        // Expected: ["0->2", "4->5", "7"]
        System.out.println("P25 Output (Test 2): " + summaryRanges(nums2));
        // Expected: ["0", "2->4", "6", "8->9"]
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 2. MERGE INTERVALS (LeetCode 56)

**Class:** `P26_MergeIntervals`
**Source:** [`P26_MergeIntervals.java`](P26_MergeIntervals.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[26 / 28] - MERGE INTERVALS (LeetCode 56)

PROBLEM STATEMENT:
Given an array of intervals where `intervals[i] = [start_i, end_i]`, merge all
overlapping intervals, and return an array of the non-overlapping intervals
that cover all the intervals in the input.

INTERVIEW INTUITION & EVOLUTION:
1. Brute Force Approach:
   - Compare every interval against every other interval to detect overlaps,
     which requires multiple passes and complex cascading adjustments. (Inefficient: O(n^2)).

2. Optimal Sorting & Tracking Approach (O(n log n) Time | O(log n) to O(n) Space):
   - **The Core Insight:** Once intervals are sorted by their **start times** (`start_0 <= start_1 <= ... <= start_n`),
     any overlapping intervals will be adjacent to each other.
   - Two adjacent intervals `A = [start_A, end_A]` and `B = [start_B, end_B]` overlap
     if and only if: `start_B <= end_A`.
   - **Step 1:** Sort intervals by start time using `Arrays.sort()`.
   - **Step 2:** Maintain a `currentInterval` reference (initialized to the first interval).
   - **Step 3:** Iterate through the remaining intervals:
     - If `nextStart <= currentEnd`, an overlap occurs -> expand the end point: `currentInterval[1] = Math.max(currentEnd, nextEnd)`.
     - Otherwise, no overlap -> update `currentInterval` to the new interval and add it to our `merged` list.

COMPLEXITY:
- Time:  O(n log n) - Dominated by the sorting step of the intervals array.
- Space: O(log n) to O(n) - Auxiliary space required for sorting recursion stack / output list conversion.

EXAMPLES:
- `intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]` -> `[[1, 6], [8, 10], [15, 18]]`

VISUAL DRY RUN (for `[[1, 3], [2, 6], [8, 10], [15, 18]]`):
  - Sorted (already sorted by start times).
  - Start with `currentInterval = [1, 3]`.
  - Next is `[2, 6]`: Since `2 <= 3` (overlap!), merge by updating end: `currentInterval[1] = Math.max(3, 6) = 6` (`[1, 6]`).
  - Next is `[8, 10]`: Since `8 > 6` (no overlap), add `[1, 6]` to results and shift active interval to `[8, 10]`.
  - Next is `[15, 18]`: Since `15 > 10` (no overlap), add `[8, 10]` to results and shift active interval to `[15, 18]`.
  - Loop ends, adds final interval `[15, 18]`. Returns `[[1, 6], [8, 10], [15, 18]]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is sorting by start time critical for this algorithm?
   (It guarantees that potential overlapping intervals are positioned contiguously,
   allowing us to process them in a single linear sweep from left to right.)
2. Why do we use `Math.max(currentEnd, nextEnd)` when merging overlapping intervals?
   (Because one interval could be entirely nested inside another (e.g., `[1, 5]` and `[2, 4]`).
   Taking the max ensures we don't accidentally truncate a longer outer interval with a shorter nested one.)

Sort by start times
Overlap detected: merge by extending the end point
Disjoint interval: push to list and shift active interval
Expected: [1, 6] [8, 10] [15, 18]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[[1, 3], [2, 6], [8, 10], [15, 18]]`):
  - Sorted (already sorted by start times).
  - Start with `currentInterval = [1, 3]`.
  - Next is `[2, 6]`: Since `2 <= 3` (overlap!), merge by updating end: `currentInterval[1] = Math.max(3, 6) = 6` (`[1, 6]`).
  - Next is `[8, 10]`: Since `8 > 6` (no overlap), add `[1, 6]` to results and shift active interval to `[8, 10]`.
  - Next is `[15, 18]`: Since `15 > 10` (no overlap), add `[8, 10]` to results and shift active interval to `[15, 18]`.
  - Loop ends, adds final interval `[15, 18]`. Returns `[[1, 6], [8, 10], [15, 18]]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is sorting by start time critical for this algorithm?
   (It guarantees that potential overlapping intervals are positioned contiguously,
   allowing us to process them in a single linear sweep from left to right.)
2. Why do we use `Math.max(currentEnd, nextEnd)` when merging overlapping intervals?
   (Because one interval could be entirely nested inside another (e.g., `[1, 5]` and `[2, 4]`).
   Taking the max ensures we don't accidentally truncate a longer outer interval with a shorter nested one.)

Sort by start times
Overlap detected: merge by extending the end point
Disjoint interval: push to list and shift active interval
Expected: [1, 6] [8, 10] [15, 18]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n log n) - Dominated by the sorting step of the intervals array. |
| Space: O(log n) to O(n) - Auxiliary space required for sorting recursion stack / output list conversion. |

### Exact solution code

<details>
<summary>Open `P26_MergeIntervals.java`</summary>

```java
package DSA.Intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================================
 * [26 / 28] - MERGE INTERVALS (LeetCode 56)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an array of intervals where `intervals[i] = [start_i, end_i]`, merge all
 * overlapping intervals, and return an array of the non-overlapping intervals
 * that cover all the intervals in the input.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Brute Force Approach:
 *    - Compare every interval against every other interval to detect overlaps,
 *      which requires multiple passes and complex cascading adjustments. (Inefficient: O(n^2)).
 *
 * 2. Optimal Sorting & Tracking Approach (O(n log n) Time | O(log n) to O(n) Space):
 *    - **The Core Insight:** Once intervals are sorted by their **start times** (`start_0 <= start_1 <= ... <= start_n`),
 *      any overlapping intervals will be adjacent to each other.
 *    - Two adjacent intervals `A = [start_A, end_A]` and `B = [start_B, end_B]` overlap
 *      if and only if: `start_B <= end_A`.
 *    - **Step 1:** Sort intervals by start time using `Arrays.sort()`.
 *    - **Step 2:** Maintain a `currentInterval` reference (initialized to the first interval).
 *    - **Step 3:** Iterate through the remaining intervals:
 *      - If `nextStart <= currentEnd`, an overlap occurs -> expand the end point: `currentInterval[1] = Math.max(currentEnd, nextEnd)`.
 *      - Otherwise, no overlap -> update `currentInterval` to the new interval and add it to our `merged` list.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n log n) - Dominated by the sorting step of the intervals array.
 * - Space: O(log n) to O(n) - Auxiliary space required for sorting recursion stack / output list conversion.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]` -> `[[1, 6], [8, 10], [15, 18]]`
 *
 * VISUAL DRY RUN (for `[[1, 3], [2, 6], [8, 10], [15, 18]]`):
 *   - Sorted (already sorted by start times).
 *   - Start with `currentInterval = [1, 3]`.
 *   - Next is `[2, 6]`: Since `2 <= 3` (overlap!), merge by updating end: `currentInterval[1] = Math.max(3, 6) = 6` (`[1, 6]`).
 *   - Next is `[8, 10]`: Since `8 > 6` (no overlap), add `[1, 6]` to results and shift active interval to `[8, 10]`.
 *   - Next is `[15, 18]`: Since `15 > 10` (no overlap), add `[8, 10]` to results and shift active interval to `[15, 18]`.
 *   - Loop ends, adds final interval `[15, 18]`. Returns `[[1, 6], [8, 10], [15, 18]]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is sorting by start time critical for this algorithm?
 *    (It guarantees that potential overlapping intervals are positioned contiguously,
 *    allowing us to process them in a single linear sweep from left to right.)
 * 2. Why do we use `Math.max(currentEnd, nextEnd)` when merging overlapping intervals?
 *    (Because one interval could be entirely nested inside another (e.g., `[1, 5]` and `[2, 4]`).
 *    Taking the max ensures we don't accidentally truncate a longer outer interval with a shorter nested one.)
 */
public class P26_MergeIntervals {

    public static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }

        // Sort by start times
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] currentInterval = intervals[0];
        merged.add(currentInterval);

        for (int i = 1; i < intervals.length; i++) {
            int currentEnd = currentInterval[1];
            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];

            // Overlap detected: merge by extending the end point
            if (nextStart <= currentEnd) {
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                // Disjoint interval: push to list and shift active interval
                currentInterval = intervals[i];
                merged.add(currentInterval);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] result = merge(intervals);
        System.out.print("P26 Output: ");
        for (int[] interval : result) {
            System.out.print(Arrays.toString(interval) + " ");
        }
        System.out.println();
        // Expected: [1, 6] [8, 10] [15, 18]
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 3. INSERT INTERVAL (LeetCode 57)

**Class:** `P27_InsertInterval`
**Source:** [`P27_InsertInterval.java`](P27_InsertInterval.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[27 / 28] - INSERT INTERVAL (LeetCode 57)

PROBLEM STATEMENT:
You are given an array of non-overlapping intervals sorted in ascending order
by start time, and a `newInterval = [start, end]`.
Insert `newInterval` into `intervals` such that the resulting array is still sorted
and non-overlapping (merging if necessary).

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Append & Sort Approach (O(n log n) Time):
   - Append the new interval to the array and re-sort all intervals.
   - Inefficient because it completely ignores the fact that the input array is **already sorted**.

2. Optimal Three-Phase Linear Scan Approach (O(n) Time | O(n) Space):
   - **The Core Insight:** Since the input is already sorted, we can partition the process
     cleanly into **3 chronological phases** without any sorting overhead:
   - **Phase 1 (Before):** Add all intervals that finish strictly before `newInterval` starts
     (`intervals[i][1] < newInterval[0]`) directly to the result.
   - **Phase 2 (Overlap):** Merge all overlapping intervals with `newInterval`
     (`intervals[i][0] <= newInterval[1]`) by updating bounds:
     - `newInterval[0] = Math.min(newInterval[0], intervals[i][0])`
     - `newInterval[1] = Math.max(newInterval[1], intervals[i][1])`
     Once all overlaps are absorbed, add the final merged `newInterval`.
   - **Phase 3 (After):** Add all remaining intervals that start after `newInterval` ends.

COMPLEXITY:
- Time:  O(n) - Single linear pass visiting each interval at most once.
- Space: O(n) - Auxiliary space required to store the resulting list of intervals.

EXAMPLE: `intervals = [[1, 2], [3, 5], [6, 7], [8, 10], [12, 16]]`, `newInterval = [4, 8]`

VISUAL DRY RUN:
  - Phase 1: `[1, 2]` finishes before 4 starts -> Added to result.
  - Phase 2: `[3, 5]` overlaps (`3 <= 8`) -> `newInterval` expands to `[3, 8]`.
             `[6, 7]` overlaps (`6 <= 8`) -> `newInterval` expands to `[3, 8]`.
             `[8, 10]` overlaps (`8 <= 8` boundary touch) -> `newInterval` expands to `[3, 10]`.
             Merged `[3, 10]` added to result.
  - Phase 3: `[12, 16]` starts after 10 -> Added directly.
  - Returns `[[1, 2], [3, 10], [12, 16]]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is this solution more optimal than standard interval merging?
   (It leverages the pre-sorted invariant of the input array, dropping the time complexity from O(n log n) down to O(n).)
2. How does the condition `intervals[i][0] <= newInterval[1]` correctly capture all overlaps?
   (It checks whether an existing interval's start time occurs on or before the new interval's end time,
   which, combined with Phase 1 filtering, guarantees a complete overlap intersection.)

Phase 1: Add all intervals ending before newInterval starts
Phase 2: Merge all overlapping intervals into newInterval
Phase 3: Add all remaining intervals that start after newInterval ends
Expected: [1, 2] [3, 10] [12, 16]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Phase 1: `[1, 2]` finishes before 4 starts -> Added to result.
  - Phase 2: `[3, 5]` overlaps (`3 <= 8`) -> `newInterval` expands to `[3, 8]`.
             `[6, 7]` overlaps (`6 <= 8`) -> `newInterval` expands to `[3, 8]`.
             `[8, 10]` overlaps (`8 <= 8` boundary touch) -> `newInterval` expands to `[3, 10]`.
             Merged `[3, 10]` added to result.
  - Phase 3: `[12, 16]` starts after 10 -> Added directly.
  - Returns `[[1, 2], [3, 10], [12, 16]]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is this solution more optimal than standard interval merging?
   (It leverages the pre-sorted invariant of the input array, dropping the time complexity from O(n log n) down to O(n).)
2. How does the condition `intervals[i][0] <= newInterval[1]` correctly capture all overlaps?
   (It checks whether an existing interval's start time occurs on or before the new interval's end time,
   which, combined with Phase 1 filtering, guarantees a complete overlap intersection.)

Phase 1: Add all intervals ending before newInterval starts
Phase 2: Merge all overlapping intervals into newInterval
Phase 3: Add all remaining intervals that start after newInterval ends
Expected: [1, 2] [3, 10] [12, 16]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass visiting each interval at most once. |
| Space: O(n) - Auxiliary space required to store the resulting list of intervals. |
| (It leverages the pre-sorted invariant of the input array, dropping the time complexity from O(n log n) down to O(n).) |

### Exact solution code

<details>
<summary>Open `P27_InsertInterval.java`</summary>

```java
package DSA.Intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================================
 * [27 / 28] - INSERT INTERVAL (LeetCode 57)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * You are given an array of non-overlapping intervals sorted in ascending order
 * by start time, and a `newInterval = [start, end]`.
 * Insert `newInterval` into `intervals` such that the resulting array is still sorted
 * and non-overlapping (merging if necessary).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Append & Sort Approach (O(n log n) Time):
 *    - Append the new interval to the array and re-sort all intervals.
 *    - Inefficient because it completely ignores the fact that the input array is **already sorted**.
 *
 * 2. Optimal Three-Phase Linear Scan Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight:** Since the input is already sorted, we can partition the process
 *      cleanly into **3 chronological phases** without any sorting overhead:
 *    - **Phase 1 (Before):** Add all intervals that finish strictly before `newInterval` starts
 *      (`intervals[i][1] < newInterval[0]`) directly to the result.
 *    - **Phase 2 (Overlap):** Merge all overlapping intervals with `newInterval`
 *      (`intervals[i][0] <= newInterval[1]`) by updating bounds:
 *      - `newInterval[0] = Math.min(newInterval[0], intervals[i][0])`
 *      - `newInterval[1] = Math.max(newInterval[1], intervals[i][1])`
 *      Once all overlaps are absorbed, add the final merged `newInterval`.
 *    - **Phase 3 (After):** Add all remaining intervals that start after `newInterval` ends.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass visiting each interval at most once.
 * - Space: O(n) - Auxiliary space required to store the resulting list of intervals.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE: `intervals = [[1, 2], [3, 5], [6, 7], [8, 10], [12, 16]]`, `newInterval = [4, 8]`
 *
 * VISUAL DRY RUN:
 *   - Phase 1: `[1, 2]` finishes before 4 starts -> Added to result.
 *   - Phase 2: `[3, 5]` overlaps (`3 <= 8`) -> `newInterval` expands to `[3, 8]`.
 *              `[6, 7]` overlaps (`6 <= 8`) -> `newInterval` expands to `[3, 8]`.
 *              `[8, 10]` overlaps (`8 <= 8` boundary touch) -> `newInterval` expands to `[3, 10]`.
 *              Merged `[3, 10]` added to result.
 *   - Phase 3: `[12, 16]` starts after 10 -> Added directly.
 *   - Returns `[[1, 2], [3, 10], [12, 16]]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is this solution more optimal than standard interval merging?
 *    (It leverages the pre-sorted invariant of the input array, dropping the time complexity from O(n log n) down to O(n).)
 * 2. How does the condition `intervals[i][0] <= newInterval[1]` correctly capture all overlaps?
 *    (It checks whether an existing interval's start time occurs on or before the new interval's end time,
 *    which, combined with Phase 1 filtering, guarantees a complete overlap intersection.)
 */
public class P27_InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;

        // Phase 1: Add all intervals ending before newInterval starts
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }

        // Phase 2: Merge all overlapping intervals into newInterval
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        // Phase 3: Add all remaining intervals that start after newInterval ends
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] newInterval = {4, 8};
        int[][] result = insert(intervals, newInterval);

        System.out.print("P27 Output: ");
        for (int[] interval : result) {
            System.out.print(Arrays.toString(interval) + " ");
        }
        System.out.println();
        // Expected: [1, 2] [3, 10] [12, 16]
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 4. MINIMUM NUMBER OF ARROWS TO BURST BALLOONS (LeetCode 452)

**Class:** `P28_MinimumNumberOfArrowsToBurstBalloons`
**Source:** [`P28_MinimumNumberOfArrowsToBurstBalloons.java`](P28_MinimumNumberOfArrowsToBurstBalloons.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[28 / 28] - MINIMUM NUMBER OF ARROWS TO BURST BALLOONS (LeetCode 452)

PROBLEM STATEMENT:
There are spherical balloons taped to a flat wall. Each balloon is represented
by a 2D integer array `points` where `points[i] = [x_start, x_end]`.
An arrow shot vertically at position `x` bursts all balloons where `x_start <= x <= x_end`.
Find the minimum number of arrows required to burst all balloons.

INTERVIEW INTUITION & EVOLUTION:
1. Classic Interval Scheduling / Greedy Choice Approach:
   - **The Core Insight:** Sort the balloons by their **end coordinate** (`x_end`), NOT their start coordinate.
   - Why sort by end? The balloon that finishes earliest forces our hand: we *must* burst it at or before
     its end coordinate. To burst as many overlapping balloons as possible with that same single shot,
     we shoot greedily at the **very latest possible valid point**: `currentBalloon[1]`.
   - **Step 1:** Sort intervals by endpoint using `Integer.compare(a[1], b[1])`.
   - **Step 2:** Initialize `arrows = 1` and set our first `arrowPos = points[0][1]`.
   - **Step 3:** Iterate through subsequent balloons:
     - If `nextBalloon[0] <= arrowPos`, this balloon overlaps our current shot and bursts for free.
     - If `nextBalloon[0] > arrowPos`, it starts strictly after our shot position -> we need a new arrow.
       Increment `arrows++` and update `arrowPos = nextBalloon[1]`.

*Interview Pro-Tip on Comparator Underflow/Overflow:*
Never use `(a, b) -> a[1] - b[1]`! If points contain extreme values like `-2147483648` and `2147483647`,
integer subtraction will overflow or underflow. Always use `Integer.compare(a[1], b[1])`.

COMPLEXITY:
- Time:  O(n log n) - Dominated by sorting the balloons array by endpoint.
- Space: O(log n) - Auxiliary space for the sorting recursion stack.

EXAMPLES:
- `points = [[10, 16], [2, 8], [1, 6], [7, 12]]` -> 2 (shots at x=6 and x=12)
- `points = [[1, 2], [3, 4], [5, 6], [7, 8]]`     -> 4

VISUAL DRY RUN (for Test 1):
  - Sorted by endpoints: `[1, 6], [2, 8], [7, 12], [10, 16]`
  - Start with `arrowPos = 6` (bursts `[1, 6]` and `[2, 8]` since their starts `1` and `2` are `<= 6`).
  - Next balloon is `[7, 12]`: Its start (`7`) is `> 6`, so it misses our arrow!
    -> Shoot new arrow: `arrows = 2`, `arrowPos = 12` (bursts `[7, 12]` and `[10, 16]`).
  - Total arrows = 2.

CRITICAL THINKING CHECKPOINTS:
1. Why is sorting by end coordinate superior to sorting by start coordinate for this problem?
   (Sorting by end coordinate guarantees we pick the earliest mandatory boundary constraint,
   allowing us to place our greedy shot at the maximum possible overlap horizon.)
2. Why is `Integer.compare()` mandatory instead of subtraction inside custom comparators?
   (Subtraction causes integer overflow/underflow when comparing large negative and positive coordinate boundaries.)

Sort by end coordinate. Use Integer.compare to prevent arithmetic overflow!
If the current balloon starts after the last arrow position, shoot a new arrow
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for Test 1):
  - Sorted by endpoints: `[1, 6], [2, 8], [7, 12], [10, 16]`
  - Start with `arrowPos = 6` (bursts `[1, 6]` and `[2, 8]` since their starts `1` and `2` are `<= 6`).
  - Next balloon is `[7, 12]`: Its start (`7`) is `> 6`, so it misses our arrow!
    -> Shoot new arrow: `arrows = 2`, `arrowPos = 12` (bursts `[7, 12]` and `[10, 16]`).
  - Total arrows = 2.

CRITICAL THINKING CHECKPOINTS:
1. Why is sorting by end coordinate superior to sorting by start coordinate for this problem?
   (Sorting by end coordinate guarantees we pick the earliest mandatory boundary constraint,
   allowing us to place our greedy shot at the maximum possible overlap horizon.)
2. Why is `Integer.compare()` mandatory instead of subtraction inside custom comparators?
   (Subtraction causes integer overflow/underflow when comparing large negative and positive coordinate boundaries.)

Sort by end coordinate. Use Integer.compare to prevent arithmetic overflow!
If the current balloon starts after the last arrow position, shoot a new arrow
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n log n) - Dominated by sorting the balloons array by endpoint. |
| Space: O(log n) - Auxiliary space for the sorting recursion stack. |

### Exact solution code

<details>
<summary>Open `P28_MinimumNumberOfArrowsToBurstBalloons.java`</summary>

```java
package DSA.Intervals;

import java.util.Arrays;

/**
 * ============================================================================
 * [28 / 28] - MINIMUM NUMBER OF ARROWS TO BURST BALLOONS (LeetCode 452)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * There are spherical balloons taped to a flat wall. Each balloon is represented
 * by a 2D integer array `points` where `points[i] = [x_start, x_end]`.
 * An arrow shot vertically at position `x` bursts all balloons where `x_start <= x <= x_end`.
 * Find the minimum number of arrows required to burst all balloons.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Classic Interval Scheduling / Greedy Choice Approach:
 *    - **The Core Insight:** Sort the balloons by their **end coordinate** (`x_end`), NOT their start coordinate.
 *    - Why sort by end? The balloon that finishes earliest forces our hand: we *must* burst it at or before
 *      its end coordinate. To burst as many overlapping balloons as possible with that same single shot,
 *      we shoot greedily at the **very latest possible valid point**: `currentBalloon[1]`.
 *    - **Step 1:** Sort intervals by endpoint using `Integer.compare(a[1], b[1])`.
 *    - **Step 2:** Initialize `arrows = 1` and set our first `arrowPos = points[0][1]`.
 *    - **Step 3:** Iterate through subsequent balloons:
 *      - If `nextBalloon[0] <= arrowPos`, this balloon overlaps our current shot and bursts for free.
 *      - If `nextBalloon[0] > arrowPos`, it starts strictly after our shot position -> we need a new arrow.
 *        Increment `arrows++` and update `arrowPos = nextBalloon[1]`.
 *
 * *Interview Pro-Tip on Comparator Underflow/Overflow:*
 * Never use `(a, b) -> a[1] - b[1]`! If points contain extreme values like `-2147483648` and `2147483647`,
 * integer subtraction will overflow or underflow. Always use `Integer.compare(a[1], b[1])`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n log n) - Dominated by sorting the balloons array by endpoint.
 * - Space: O(log n) - Auxiliary space for the sorting recursion stack.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `points = [[10, 16], [2, 8], [1, 6], [7, 12]]` -> 2 (shots at x=6 and x=12)
 * - `points = [[1, 2], [3, 4], [5, 6], [7, 8]]`     -> 4
 *
 * VISUAL DRY RUN (for Test 1):
 *   - Sorted by endpoints: `[1, 6], [2, 8], [7, 12], [10, 16]`
 *   - Start with `arrowPos = 6` (bursts `[1, 6]` and `[2, 8]` since their starts `1` and `2` are `<= 6`).
 *   - Next balloon is `[7, 12]`: Its start (`7`) is `> 6`, so it misses our arrow!
 *     -> Shoot new arrow: `arrows = 2`, `arrowPos = 12` (bursts `[7, 12]` and `[10, 16]`).
 *   - Total arrows = 2.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is sorting by end coordinate superior to sorting by start coordinate for this problem?
 *    (Sorting by end coordinate guarantees we pick the earliest mandatory boundary constraint,
 *    allowing us to place our greedy shot at the maximum possible overlap horizon.)
 * 2. Why is `Integer.compare()` mandatory instead of subtraction inside custom comparators?
 *    (Subtraction causes integer overflow/underflow when comparing large negative and positive coordinate boundaries.)
 */
public class P28_MinimumNumberOfArrowsToBurstBalloons {

    public static int findMinArrowShots(int[][] points) {
        if (points == null || points.length == 0) return 0;

        // Sort by end coordinate. Use Integer.compare to prevent arithmetic overflow!
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

        int arrows = 1;
        int arrowPos = points[0][1];

        for (int i = 1; i < points.length; i++) {
            // If the current balloon starts after the last arrow position, shoot a new arrow
            if (points[i][0] > arrowPos) {
                arrows++;
                arrowPos = points[i][1];
            }
        }

        return arrows;
    }

    public static void main(String[] args) {
        int[][] points1 = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        int[][] points2 = {{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        int[][] points3 = {{-2147483646, -2147483645}, {2147483646, 2147483647}};

        System.out.println("P28 Output (Test 1): " + findMinArrowShots(points1)); // Expected: 2 (at x=6, x=12)
        System.out.println("P28 Output (Test 2): " + findMinArrowShots(points2)); // Expected: 4
        System.out.println("P28 Output (Test 3): " + findMinArrowShots(points3)); // Expected: 2 (tests integer overflow)
    }
}
```

</details>

### Debugging checkpoints

1. State meaning: what exact subproblem does `dp[...]` represent?
2. Transition: are all predecessor states already computed?
3. Boundary: verify zero-length, zero-capacity, and impossible states.
4. Check whether the requested answer is a cell, a row maximum, or a reconstructed path.

---
