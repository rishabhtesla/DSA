# HackerRank Problems: Visual Problem Guide

This directory contains **7 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | 132 Pattern | [`Solution132Pattern.java`](Solution132Pattern.java) | Array, string, or simulation |
| 2 | Common Child | [`CommonChildSolution.java`](CommonChildSolution.java) | Array, string, or simulation |
| 3 | choose characters from each string in left-to-right order, | [`CommonChildSolver.java`](CommonChildSolver.java) | Array, string, or simulation |
| 4 | solve(i - 1, j - 1). | [`CriticalThinkingLCS.java`](CriticalThinkingLCS.java) | Array, string, or simulation |
| 5 | Jumping On Clouds | [`JumpingOnCloudsSolution.java`](JumpingOnCloudsSolution.java) | Array, string, or simulation |
| 6 | Repeated String | [`RepeatedStringSolution.java`](RepeatedStringSolution.java) | Array, string, or simulation |
| 7 | Utopian Tree | [`UtopianTreeSolution.java`](UtopianTreeSolution.java) | Array, string, or simulation |

---

## 1. 132 Pattern

**Class:** `Solution132Pattern`
**Source:** [`Solution132Pattern.java`](Solution132Pattern.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
LEETCODE 456: 132 Pattern

1. PROBLEM STATEMENT
Given an array of n integers nums, a 132 pattern is a subsequence of three
integers nums[i], nums[j] and nums[k] such that:
        i < j < k  AND  nums[i] < nums[k] < nums[j]

Return true if there is a 132 pattern in nums, otherwise return false.

Note: Subsequence means indices i, j, k do not need to be contiguous.

2. EXAMPLES
Example 1:
Input: nums = [1, 2, 3, 4]
Output: false
Explanation: There is no 132 pattern (it is strictly increasing).

Example 2:
Input: nums = [3, 1, 4, 2]
Output: true
Explanation: The sequence contains [1, 4, 2] where 1 < 2 < 4 and indices 1 < 2 < 3.

Example 3:
Input: nums = [-1, 3, 2, 0]
Output: true
Explanation: There are three valid 132 patterns: [-1, 3, 2], [-1, 3, 0], and [-1, 2, 0].

3. INTUITION & APPROACH (Monotonic Decreasing Stack from Right-to-Left)
Goal: Find three values matching:
      nums[i]   <   nums[k]   <   nums[j]
      ('1')         ('2')         ('3')
      index i   <   index k   (where j < k)

Strategy:
1. Scan from RIGHT to LEFT (k and j are evaluated before i).
2. Maintain `nums[k]` (our '2' candidate) as the largest possible valid value
   found so far to the right of our current pointer.
3. Use a monotonic decreasing stack to store potential candidates for `nums[j]` ('3').
4. While traversing backwards with current element as `nums[j]`:
   - If `nums[current] < nums[k]`:
     We immediately found a valid `nums[i]` ('1') because `nums[k]` ('2')
     was already confirmed to have a larger `nums[j]` ('3') to its left! Return true.
   - While stack is not empty and `nums[current] > stack.peek()`:
     Current element is greater than the stack top, making current element a valid '3'
     and the popped stack element a valid '2' (`nums[k]`).
     We greedily update `nums[k] = stack.pop()`.
   - Push `nums[current]` onto the stack (as a candidate for '3').

4. STEP-BY-STEP DRY RUN (Example 2: nums = [3, 1, 4, 2])
Initial State:
  stack = []
  nums_k ('2') = -INFINITY

Step 1: index = 3, num = 2
  - num (2) < nums_k (-INF)? No.
  - Stack is empty.
  - Push 2 -> stack = [2]
  - nums_k remains -INF.

Step 2: index = 2, num = 4
  - num (4) < nums_k (-INF)? No.
  - num (4) > stack.peek() (2)? Yes:
      nums_k = stack.pop() = 2   <-- We found a valid '3' (4) and '2' (2) pair!
  - Push 4 -> stack = [4]
  - nums_k = 2

Step 3: index = 1, num = 1
  - num (1) < nums_k (2)? YES!
    -> 1 serves as nums[i] ('1')
    -> 4 is nums[j] ('3')
    -> 2 is nums[k] ('2')
    -> Condition met: 1 < 2 < 4 and indices 1 < 2 < 3.
  - Immediately return TRUE.

5. COMPLEXITY ANALYSIS
- Time Complexity:  O(N)
  Every element is pushed onto and popped from the stack at most once.
- Space Complexity: O(N)
  Stack stores at most N elements in the worst case (strictly increasing array).

Determines if a 132 pattern exists in the given array.

@param nums Array of integers
@return true if any valid 132 pattern subsequence exists, otherwise false

Holds candidates for nums[j] ('3') in monotonically decreasing order
Holds the largest valid nums[k] ('2') found so far
Traverse from right to left
If current element is less than numsK, we found nums[i] ('1')
If current element can act as nums[j] ('3') for elements in stack,
pop them and greedily take the largest popped value as nums[k] ('2')
Push current element as a potential nums[j] ('3')
Test 1: [1, 2, 3, 4] -> false
Test 2: [3, 1, 4, 2] -> true
Test 3: [-1, 3, 2, 0] -> true
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
4. STEP-BY-STEP DRY RUN (Example 2: nums = [3, 1, 4, 2])
Initial State:
  stack = []
  nums_k ('2') = -INFINITY

Step 1: index = 3, num = 2
  - num (2) < nums_k (-INF)? No.
  - Stack is empty.
  - Push 2 -> stack = [2]
  - nums_k remains -INF.

Step 2: index = 2, num = 4
  - num (4) < nums_k (-INF)? No.
  - num (4) > stack.peek() (2)? Yes:
      nums_k = stack.pop() = 2   <-- We found a valid '3' (4) and '2' (2) pair!
  - Push 4 -> stack = [4]
  - nums_k = 2

Step 3: index = 1, num = 1
  - num (1) < nums_k (2)? YES!
    -> 1 serves as nums[i] ('1')
    -> 4 is nums[j] ('3')
    -> 2 is nums[k] ('2')
    -> Condition met: 1 < 2 < 4 and indices 1 < 2 < 3.
  - Immediately return TRUE.

5. COMPLEXITY ANALYSIS
- Time Complexity:  O(N)
  Every element is pushed onto and popped from the stack at most once.
- Space Complexity: O(N)
  Stack stores at most N elements in the worst case (strictly increasing array).

Determines if a 132 pattern exists in the given array.

@param nums Array of integers
@return true if any valid 132 pattern subsequence exists, otherwise false

Holds candidates for nums[j] ('3') in monotonically decreasing order
Holds the largest valid nums[k] ('2') found so far
Traverse from right to left
If current element is less than numsK, we found nums[i] ('1')
If current element can act as nums[j] ('3') for elements in stack,
pop them and greedily take the largest popped value as nums[k] ('2')
Push current element as a potential nums[j] ('3')
Test 1: [1, 2, 3, 4] -> false
Test 2: [3, 1, 4, 2] -> true
Test 3: [-1, 3, 2, 0] -> true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) |
| Space Complexity: O(N) |

### Exact solution code

<details>
<summary>Open `Solution132Pattern.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * LEETCODE 456: 132 Pattern[cite: 1, 2]
 * ============================================================================
 *
 * ----------------------------------------------------------------------------
 * 1. PROBLEM STATEMENT
 * ----------------------------------------------------------------------------
 * Given an array of n integers nums, a 132 pattern is a subsequence of three[cite: 1, 2]
 * integers nums[i], nums[j] and nums[k] such that:[cite: 1, 2]
 *         i < j < k  AND  nums[i] < nums[k] < nums[j][cite: 1, 2]
 *
 * Return true if there is a 132 pattern in nums, otherwise return false[cite: 1, 2].
 *
 * Note: Subsequence means indices i, j, k do not need to be contiguous[cite: 1, 2].
 *
 * ----------------------------------------------------------------------------
 * 2. EXAMPLES
 * ----------------------------------------------------------------------------
 * Example 1:
 * Input: nums = [1, 2, 3, 4][cite: 1, 2]
 * Output: false[cite: 1, 2]
 * Explanation: There is no 132 pattern (it is strictly increasing)[cite: 1, 2].
 *
 * Example 2:
 * Input: nums = [3, 1, 4, 2][cite: 1, 2]
 * Output: true[cite: 1, 2]
 * Explanation: The sequence contains [1, 4, 2] where 1 < 2 < 4 and indices 1 < 2 < 3[cite: 1, 2].
 *
 * Example 3:
 * Input: nums = [-1, 3, 2, 0][cite: 1, 2]
 * Output: true[cite: 1, 2]
 * Explanation: There are three valid 132 patterns: [-1, 3, 2], [-1, 3, 0], and [-1, 2, 0][cite: 1, 2].
 *
 * ----------------------------------------------------------------------------
 * 3. INTUITION & APPROACH (Monotonic Decreasing Stack from Right-to-Left)
 * ----------------------------------------------------------------------------
 * Goal: Find three values matching:
 *       nums[i]   <   nums[k]   <   nums[j]
 *       ('1')         ('2')         ('3')
 *       index i   <   index k   (where j < k)
 *
 * Strategy:
 * 1. Scan from RIGHT to LEFT (k and j are evaluated before i).
 * 2. Maintain `nums[k]` (our '2' candidate) as the largest possible valid value
 *    found so far to the right of our current pointer.
 * 3. Use a monotonic decreasing stack to store potential candidates for `nums[j]` ('3').
 * 4. While traversing backwards with current element as `nums[j]`:
 *    - If `nums[current] < nums[k]`:
 *      We immediately found a valid `nums[i]` ('1') because `nums[k]` ('2')
 *      was already confirmed to have a larger `nums[j]` ('3') to its left! Return true.
 *    - While stack is not empty and `nums[current] > stack.peek()`:
 *      Current element is greater than the stack top, making current element a valid '3'
 *      and the popped stack element a valid '2' (`nums[k]`).
 *      We greedily update `nums[k] = stack.pop()`.
 *    - Push `nums[current]` onto the stack (as a candidate for '3').
 *
 * ----------------------------------------------------------------------------
 * 4. STEP-BY-STEP DRY RUN (Example 2: nums = [3, 1, 4, 2])[cite: 1, 2]
 * ----------------------------------------------------------------------------
 * Initial State:
 *   stack = []
 *   nums_k ('2') = -INFINITY
 *
 * Step 1: index = 3, num = 2
 *   - num (2) < nums_k (-INF)? No.
 *   - Stack is empty.
 *   - Push 2 -> stack = [2]
 *   - nums_k remains -INF.
 *
 * Step 2: index = 2, num = 4
 *   - num (4) < nums_k (-INF)? No.
 *   - num (4) > stack.peek() (2)? Yes:
 *       nums_k = stack.pop() = 2   <-- We found a valid '3' (4) and '2' (2) pair!
 *   - Push 4 -> stack = [4]
 *   - nums_k = 2
 *
 * Step 3: index = 1, num = 1
 *   - num (1) < nums_k (2)? YES!
 *     -> 1 serves as nums[i] ('1')
 *     -> 4 is nums[j] ('3')
 *     -> 2 is nums[k] ('2')
 *     -> Condition met: 1 < 2 < 4 and indices 1 < 2 < 3.
 *   - Immediately return TRUE.
 *
 * ----------------------------------------------------------------------------
 * 5. COMPLEXITY ANALYSIS
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N)
 *   Every element is pushed onto and popped from the stack at most once.
 * - Space Complexity: O(N)
 *   Stack stores at most N elements in the worst case (strictly increasing array).
 * ============================================================================
 */
public class Solution132Pattern {

    /**
     * Determines if a 132 pattern exists in the given array.
     *
     * @param nums Array of integers
     * @return true if any valid 132 pattern subsequence exists, otherwise false
     */
    public boolean find132pattern(int[] nums) {
        if (nums == null || nums.length < 3) {
            return false;
        }

        // Holds candidates for nums[j] ('3') in monotonically decreasing order
        Deque<Integer> stack = new ArrayDeque<>();

        // Holds the largest valid nums[k] ('2') found so far
        int numsK = Integer.MIN_VALUE;

        // Traverse from right to left
        for (int i = nums.length - 1; i >= 0; i--) {
            // If current element is less than numsK, we found nums[i] ('1')
            if (nums[i] < numsK) {
                return true;
            }

            // If current element can act as nums[j] ('3') for elements in stack,
            // pop them and greedily take the largest popped value as nums[k] ('2')
            while (!stack.isEmpty() && nums[i] > stack.peek()) {
                numsK = stack.pop();
            }

            // Push current element as a potential nums[j] ('3')
            stack.push(nums[i]);
        }

        return false;
    }

    public static void main(String[] args) {
        Solution132Pattern solver = new Solution132Pattern();

        // Test 1: [1, 2, 3, 4] -> false[cite: 1, 2]
        int[] test1 = {1, 2, 3, 4}; //[cite: 1, 2]
        System.out.println("Test 1: " + solver.find132pattern(test1)); // Output: false[cite: 1, 2]

        // Test 2: [3, 1, 4, 2] -> true[cite: 1, 2]
        int[] test2 = {3, 1, 4, 2}; //[cite: 1, 2]
        System.out.println("Test 2: " + solver.find132pattern(test2)); // Output: true[cite: 1, 2]

        // Test 3: [-1, 3, 2, 0] -> true[cite: 1, 2]
        int[] test3 = {-1, 3, 2, 0}; //[cite: 1, 2]
        System.out.println("Test 3: " + solver.find132pattern(test3)); // Output: true[cite: 1, 2]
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

## 2. Common Child

**Class:** `CommonChildSolution`
**Source:** [`CommonChildSolution.java`](CommonChildSolution.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM BREAKDOWN: "COMMON CHILD" (HackerRank) / LCS (LeetCode 1143)

1. WHAT DOES "CHILD STRING" ACTUALLY MEAN?
A string S_child is a "child" of S_parent if you can create S_child by
DELETING 0 or more characters from S_parent WITHOUT rearranging the order.

In standard Computer Science terminology:
  "Child String" == "Subsequence"
  "Longest Common Child" == "Longest Common Subsequence (LCS)"

NOTE THE DIFFERENCE:
  - Substring   -> MUST be contiguous (e.g., "ARR" is a substring of "HARRY").
  - Subsequence -> Can have gaps (e.g., "AY" is formed by deleting 'H', 'R', 'R'
                   from "HARRY" -> order is strictly preserved).


2. COMPREHENSIVE TEST CASES & INTUITION:
Case 1: s1 = "HARRY", s2 = "SALLY"
  - Potential common letters: 'A', 'Y'
  - Relative order in s1: 'A' appears before 'Y'.
  - Relative order in s2: 'A' appears before 'Y'.
  - Valid common child: "AY" (Length = 2).

Case 2: s1 = "SHINCHAN", s2 = "NOHARAAA"
  - Look for matching letters appearing in identical left-to-right order:
    s1: S  [H]  I  [N]  C  H  [A]  N
    s2: [N]  O  [H]  A  R  [A]  A  A  -> Order mismatch between 'N' and 'H'.
    Valid matching subsequence preserving order: "NHA" (Length = 3).

Case 3: s1 = "ABCD", s2 = "DCBA"
  - Characters are reversed. You cannot pick more than 1 character while
    preserving order (e.g., picking 'A', 'B', 'C', or 'D').
  - Output: 1

Case 4: s1 = "ABC", s2 = "DEF"
  - Completely disjoint sets of characters.
  - Output: 0


3. DYNAMIC PROGRAMMING RECURRENCE & DECISION TREE:
Let DP[i][j] = length of the Longest Common Child using prefixes:
               s1[0 ... i-1] (first i characters of s1)
               s2[0 ... j-1] (first j characters of s2)

At any pair of characters (s1[i-1], s2[j-1]), there are two possible decisions:

Case A: Characters MATCH (s1[i - 1] == s2[j - 1])
  - Both characters contribute to the common child!
  - Formula: DP[i][j] = 1 + DP[i - 1][j - 1]   (Diagonal top-left + 1)

Case B: Characters MISMATCH (s1[i - 1] != s2[j - 1])
  - Both characters CANNOT match at this step. We take the best option between:
      1. Drop current char of s1: DP[i - 1][j] (look at the cell above)
      2. Drop current char of s2: DP[i][j - 1] (look at the cell to the left)
  - Formula: DP[i][j] = Math.max(DP[i - 1][j], DP[i][j - 1])

Base Cases:
  - DP[0][j] = 0 (comparing empty string against prefix of s2)
  - DP[i][0] = 0 (comparing prefix of s1 against empty string)


4. WHY MEMORY OPTIMIZATION IS CRITICAL:
Constraints: |s1|, |s2| <= 5000.

- 2D Table:
    A table of size 5001 x 5001 int values requires:
    5001 * 5001 * 4 bytes ≈ 100,040,000 bytes ≈ 95.4 MB.
    In competitive programming platforms like HackerRank, a 100 MB allocation
    frequently triggers Memory Limit Exceeded (MLE) or heavy Garbage Collection pauses.

- 1D Rolling Rows:
    To calculate `currRow[j]`, we ONLY need:
      1. `prevRow[j - 1]` (top-left diagonal)
      2. `prevRow[j]`     (cell directly above)
      3. `currRow[j - 1]` (cell to the left)
    We only need TWO rows of size (N + 1):
    2 * 5001 * 4 bytes ≈ 40 KB (a 2500x memory reduction!).


5. COMPLEXITY:
- Time:  O(M * N) -> Nested loop visiting each character pair once.
- Space: O(N)     -> Two 1D arrays of size (N + 1) for the optimized version.
         O(M * N) -> Full table for the textbook 2D version.

Memory-Optimized DP Solution (Recommended for HackerRank & Production)
Time Complexity:  O(M * N) where M = s1.length(), N = s2.length()
Space Complexity: O(N) using only two 1D rows

Standard 2D Table DP Solution (Classic textbook LCS representation)
Time Complexity:  O(M * N)
Space Complexity: O(M * N)

TEST CASE 1 & DRY RUN: commonChild2D()
Input: s1 = "HARRY", s2 = "SALLY"
Grid Dimensions: (5 + 1) x (5 + 1) = 6x6 Matrix initialized to 0

Grid Setup:
         j:     0( )  1(S)  2(A)  3(L)  4(L)  5(Y)
  i=0( ):     [  0,    0,    0,    0,    0,    0  ]

Row-by-Row Execution:

i=1 ('H'):
  j=1 ('H' != 'S') -> max(dp[0][1], dp[1][0]) = max(0, 0) = 0
  j=2 ('H' != 'A') -> max(dp[0][2], dp[1][1]) = max(0, 0) = 0
  j=3 ('H' != 'L') -> max(dp[0][3], dp[1][2]) = max(0, 0) = 0
  j=4 ('H' != 'L') -> max(dp[0][4], dp[1][3]) = max(0, 0) = 0
  j=5 ('H' != 'Y') -> max(dp[0][5], dp[1][4]) = max(0, 0) = 0
  Row 1: [0, 0, 0, 0, 0, 0]

i=2 ('A'):
  j=1 ('A' != 'S') -> max(dp[1][1], dp[2][0]) = max(0, 0) = 0
  j=2 ('A' == 'A') -> MATCH! 1 + dp[1][1] = 1 + 0 = 1
  j=3 ('A' != 'L') -> max(dp[1][3], dp[2][2]) = max(0, 1) = 1
  j=4 ('A' != 'L') -> max(dp[1][4], dp[2][3]) = max(0, 1) = 1
  j=5 ('A' != 'Y') -> max(dp[1][5], dp[2][4]) = max(0, 1) = 1
  Row 2: [0, 0, 1, 1, 1, 1]

i=3 ('R'):
  'R' is not in "SALLY", so every cell carries forward max(top, left).
  Row 3: [0, 0, 1, 1, 1, 1]

i=4 ('R'):
  'R' is not in "SALLY", carries forward previous values.
  Row 4: [0, 0, 1, 1, 1, 1]

i=5 ('Y'):
  j=1 ('Y' != 'S') -> max(dp[4][1], dp[5][0]) = max(0, 0) = 0
  j=2 ('Y' != 'A') -> max(dp[4][2], dp[5][1]) = max(1, 0) = 1
  j=3 ('Y' != 'L') -> max(dp[4][3], dp[5][2]) = max(1, 1) = 1
  j=4 ('Y' != 'L') -> max(dp[4][4], dp[5][3]) = max(1, 1) = 1
  j=5 ('Y' == 'Y') -> MATCH! 1 + dp[4][4] = 1 + 1 = 2
  Row 5: [0, 0, 1, 1, 1, 2]

Result: dp[5][5] = 2 (The common child is "AY")

TEST CASE 2 & DRY RUN: commonChild() [1D Array Space-Optimized]
Input: s1 = "SHIN", s2 = "NOHA"
Array length: n + 1 = 5

Initial State:
  prevRow = [0, 0, 0, 0, 0]
  currRow = [0, 0, 0, 0, 0]

Pass 1: i = 1, c1 = 'S' (comparing 'S' with "NOHA")
  j=1 ('S' != 'N') -> max(curr[0], prev[1]) = max(0, 0) = 0
  j=2 ('S' != 'O') -> max(curr[1], prev[2]) = max(0, 0) = 0
  j=3 ('S' != 'H') -> max(curr[2], prev[3]) = max(0, 0) = 0
  j=4 ('S' != 'A') -> max(curr[3], prev[4]) = max(0, 0) = 0
  currRow becomes: [0, 0, 0, 0, 0]
  Copy to prevRow: [0, 0, 0, 0, 0]

Pass 2: i = 2, c1 = 'H' (comparing 'H' with "NOHA")
  j=1 ('H' != 'N') -> max(curr[0], prev[1]) = max(0, 0) = 0
  j=2 ('H' != 'O') -> max(curr[1], prev[2]) = max(0, 0) = 0
  j=3 ('H' == 'H') -> MATCH! 1 + prevRow[2] = 1 + 0 = 1
  j=4 ('H' != 'A') -> max(curr[3], prev[4]) = max(1, 0) = 1
  currRow becomes: [0, 0, 0, 1, 1]
  Copy to prevRow: [0, 0, 0, 1, 1]

Pass 3: i = 3, c1 = 'I' (comparing 'I' with "NOHA")
  No matches found, cells propagate maximums from left and above:
  currRow becomes: [0, 0, 0, 1, 1]
  Copy to prevRow: [0, 0, 0, 1, 1]

Pass 4: i = 4, c1 = 'N' (comparing 'N' with "NOHA")
  j=1 ('N' == 'N') -> MATCH! 1 + prevRow[0] = 1 + 0 = 1
  j=2 ('N' != 'O') -> max(curr[1], prev[2]) = max(1, 0) = 1
  j=3 ('N' != 'H') -> max(curr[2], prev[3]) = max(1, 1) = 1
  j=4 ('N' != 'A') -> max(curr[3], prev[4]) = max(1, 1) = 1
  currRow becomes: [0, 1, 1, 1, 1]

Result: currRow[4] = 1 (The common child is "H" or "N")

Match: diagonal value + 1
Mismatch: max of left (currRow[j - 1]) and top (prevRow[j])
Copy currRow to prevRow for the next character of s1
Custom Console Run
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
TEST CASE 1 & DRY RUN: commonChild2D()
Input: s1 = "HARRY", s2 = "SALLY"
Grid Dimensions: (5 + 1) x (5 + 1) = 6x6 Matrix initialized to 0

Grid Setup:
         j:     0( )  1(S)  2(A)  3(L)  4(L)  5(Y)
  i=0( ):     [  0,    0,    0,    0,    0,    0  ]

Row-by-Row Execution:

i=1 ('H'):
  j=1 ('H' != 'S') -> max(dp[0][1], dp[1][0]) = max(0, 0) = 0
  j=2 ('H' != 'A') -> max(dp[0][2], dp[1][1]) = max(0, 0) = 0
  j=3 ('H' != 'L') -> max(dp[0][3], dp[1][2]) = max(0, 0) = 0
  j=4 ('H' != 'L') -> max(dp[0][4], dp[1][3]) = max(0, 0) = 0
  j=5 ('H' != 'Y') -> max(dp[0][5], dp[1][4]) = max(0, 0) = 0
  Row 1: [0, 0, 0, 0, 0, 0]

i=2 ('A'):
  j=1 ('A' != 'S') -> max(dp[1][1], dp[2][0]) = max(0, 0) = 0
  j=2 ('A' == 'A') -> MATCH! 1 + dp[1][1] = 1 + 0 = 1
  j=3 ('A' != 'L') -> max(dp[1][3], dp[2][2]) = max(0, 1) = 1
  j=4 ('A' != 'L') -> max(dp[1][4], dp[2][3]) = max(0, 1) = 1
  j=5 ('A' != 'Y') -> max(dp[1][5], dp[2][4]) = max(0, 1) = 1
  Row 2: [0, 0, 1, 1, 1, 1]

i=3 ('R'):
  'R' is not in "SALLY", so every cell carries forward max(top, left).
  Row 3: [0, 0, 1, 1, 1, 1]

i=4 ('R'):
  'R' is not in "SALLY", carries forward previous values.
  Row 4: [0, 0, 1, 1, 1, 1]

i=5 ('Y'):
  j=1 ('Y' != 'S') -> max(dp[4][1], dp[5][0]) = max(0, 0) = 0
  j=2 ('Y' != 'A') -> max(dp[4][2], dp[5][1]) = max(1, 0) = 1
  j=3 ('Y' != 'L') -> max(dp[4][3], dp[5][2]) = max(1, 1) = 1
  j=4 ('Y' != 'L') -> max(dp[4][4], dp[5][3]) = max(1, 1) = 1
  j=5 ('Y' == 'Y') -> MATCH! 1 + dp[4][4] = 1 + 1 = 2
  Row 5: [0, 0, 1, 1, 1, 2]

Result: dp[5][5] = 2 (The common child is "AY")

TEST CASE 2 & DRY RUN: commonChild() [1D Array Space-Optimized]
Input: s1 = "SHIN", s2 = "NOHA"
Array length: n + 1 = 5

Initial State:
  prevRow = [0, 0, 0, 0, 0]
  currRow = [0, 0, 0, 0, 0]

Pass 1: i = 1, c1 = 'S' (comparing 'S' with "NOHA")
  j=1 ('S' != 'N') -> max(curr[0], prev[1]) = max(0, 0) = 0
  j=2 ('S' != 'O') -> max(curr[1], prev[2]) = max(0, 0) = 0
  j=3 ('S' != 'H') -> max(curr[2], prev[3]) = max(0, 0) = 0
  j=4 ('S' != 'A') -> max(curr[3], prev[4]) = max(0, 0) = 0
  currRow becomes: [0, 0, 0, 0, 0]
  Copy to prevRow: [0, 0, 0, 0, 0]

Pass 2: i = 2, c1 = 'H' (comparing 'H' with "NOHA")
  j=1 ('H' != 'N') -> max(curr[0], prev[1]) = max(0, 0) = 0
  j=2 ('H' != 'O') -> max(curr[1], prev[2]) = max(0, 0) = 0
  j=3 ('H' == 'H') -> MATCH! 1 + prevRow[2] = 1 + 0 = 1
  j=4 ('H' != 'A') -> max(curr[3], prev[4]) = max(1, 0) = 1
  currRow becomes: [0, 0, 0, 1, 1]
  Copy to prevRow: [0, 0, 0, 1, 1]

Pass 3: i = 3, c1 = 'I' (comparing 'I' with "NOHA")
  No matches found, cells propagate maximums from left and above:
  currRow becomes: [0, 0, 0, 1, 1]
  Copy to prevRow: [0, 0, 0, 1, 1]

Pass 4: i = 4, c1 = 'N' (comparing 'N' with "NOHA")
  j=1 ('N' == 'N') -> MATCH! 1 + prevRow[0] = 1 + 0 = 1
  j=2 ('N' != 'O') -> max(curr[1], prev[2]) = max(1, 0) = 1
  j=3 ('N' != 'H') -> max(curr[2], prev[3]) = max(1, 1) = 1
  j=4 ('N' != 'A') -> max(curr[3], prev[4]) = max(1, 1) = 1
  currRow becomes: [0, 1, 1, 1, 1]

Result: currRow[4] = 1 (The common child is "H" or "N")

Match: diagonal value + 1
Mismatch: max of left (currRow[j - 1]) and top (prevRow[j])
Copy currRow to prevRow for the next character of s1
Custom Console Run
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time: O(M * N) -> Nested loop visiting each character pair once. |
| Space: O(N) -> Two 1D arrays of size (N + 1) for the optimized version. |
| Time Complexity: O(M * N) where M = s1.length(), N = s2.length() |
| Space Complexity: O(N) using only two 1D rows |
| Time Complexity: O(M * N) |
| Space Complexity: O(M * N) |

### Exact solution code

<details>
<summary>Open `CommonChildSolution.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.Scanner;

/**
 * ============================================================================
 * PROBLEM BREAKDOWN: "COMMON CHILD" (HackerRank) / LCS (LeetCode 1143)
 * ============================================================================
 *
 * 1. WHAT DOES "CHILD STRING" ACTUALLY MEAN?
 * ----------------------------------------------------------------------------
 * A string S_child is a "child" of S_parent if you can create S_child by
 * DELETING 0 or more characters from S_parent WITHOUT rearranging the order.
 *
 * In standard Computer Science terminology:
 *   "Child String" == "Subsequence"
 *   "Longest Common Child" == "Longest Common Subsequence (LCS)"
 *
 * NOTE THE DIFFERENCE:
 *   - Substring   -> MUST be contiguous (e.g., "ARR" is a substring of "HARRY").
 *   - Subsequence -> Can have gaps (e.g., "AY" is formed by deleting 'H', 'R', 'R'
 *                    from "HARRY" -> order is strictly preserved).
 *
 *
 * 2. COMPREHENSIVE TEST CASES & INTUITION:
 * ----------------------------------------------------------------------------
 * Case 1: s1 = "HARRY", s2 = "SALLY"
 *   - Potential common letters: 'A', 'Y'
 *   - Relative order in s1: 'A' appears before 'Y'.
 *   - Relative order in s2: 'A' appears before 'Y'.
 *   - Valid common child: "AY" (Length = 2).
 *
 * Case 2: s1 = "SHINCHAN", s2 = "NOHARAAA"
 *   - Look for matching letters appearing in identical left-to-right order:
 *     s1: S  [H]  I  [N]  C  H  [A]  N
 *     s2: [N]  O  [H]  A  R  [A]  A  A  -> Order mismatch between 'N' and 'H'.
 *     Valid matching subsequence preserving order: "NHA" (Length = 3).
 *
 * Case 3: s1 = "ABCD", s2 = "DCBA"
 *   - Characters are reversed. You cannot pick more than 1 character while
 *     preserving order (e.g., picking 'A', 'B', 'C', or 'D').
 *   - Output: 1
 *
 * Case 4: s1 = "ABC", s2 = "DEF"
 *   - Completely disjoint sets of characters.
 *   - Output: 0
 *
 *
 * 3. DYNAMIC PROGRAMMING RECURRENCE & DECISION TREE:
 * ----------------------------------------------------------------------------
 * Let DP[i][j] = length of the Longest Common Child using prefixes:
 *                s1[0 ... i-1] (first i characters of s1)
 *                s2[0 ... j-1] (first j characters of s2)
 *
 * At any pair of characters (s1[i-1], s2[j-1]), there are two possible decisions:
 *
 * Case A: Characters MATCH (s1[i - 1] == s2[j - 1])
 *   - Both characters contribute to the common child!
 *   - Formula: DP[i][j] = 1 + DP[i - 1][j - 1]   (Diagonal top-left + 1)
 *
 * Case B: Characters MISMATCH (s1[i - 1] != s2[j - 1])
 *   - Both characters CANNOT match at this step. We take the best option between:
 *       1. Drop current char of s1: DP[i - 1][j] (look at the cell above)
 *       2. Drop current char of s2: DP[i][j - 1] (look at the cell to the left)
 *   - Formula: DP[i][j] = Math.max(DP[i - 1][j], DP[i][j - 1])
 *
 * Base Cases:
 *   - DP[0][j] = 0 (comparing empty string against prefix of s2)
 *   - DP[i][0] = 0 (comparing prefix of s1 against empty string)
 *
 *
 * 4. WHY MEMORY OPTIMIZATION IS CRITICAL:
 * ----------------------------------------------------------------------------
 * Constraints: |s1|, |s2| <= 5000.
 *
 * - 2D Table:
 *     A table of size 5001 x 5001 int values requires:
 *     5001 * 5001 * 4 bytes ≈ 100,040,000 bytes ≈ 95.4 MB.
 *     In competitive programming platforms like HackerRank, a 100 MB allocation
 *     frequently triggers Memory Limit Exceeded (MLE) or heavy Garbage Collection pauses.
 *
 * - 1D Rolling Rows:
 *     To calculate `currRow[j]`, we ONLY need:
 *       1. `prevRow[j - 1]` (top-left diagonal)
 *       2. `prevRow[j]`     (cell directly above)
 *       3. `currRow[j - 1]` (cell to the left)
 *     We only need TWO rows of size (N + 1):
 *     2 * 5001 * 4 bytes ≈ 40 KB (a 2500x memory reduction!).
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time:  O(M * N) -> Nested loop visiting each character pair once.
 * - Space: O(N)     -> Two 1D arrays of size (N + 1) for the optimized version.
 *          O(M * N) -> Full table for the textbook 2D version.
 */
public class CommonChildSolution {

    /**
     * Memory-Optimized DP Solution (Recommended for HackerRank & Production)
     * Time Complexity:  O(M * N) where M = s1.length(), N = s2.length()
     * Space Complexity: O(N) using only two 1D rows
     */
    public static int commonChild(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        int[] prevRow = new int[n + 1];
        int[] currRow = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            char c1 = s1.charAt(i - 1);

            for (int j = 1; j <= n; j++) {
                char c2 = s2.charAt(j - 1);

                if (c1 == c2) {
                    // Match: diagonal value + 1
                    currRow[j] = 1 + prevRow[j - 1];
                } else {
                    // Mismatch: max of left (currRow[j - 1]) and top (prevRow[j])
                    currRow[j] = Math.max(currRow[j - 1], prevRow[j]);
                }
            }

            // Copy currRow to prevRow for the next character of s1
            System.arraycopy(currRow, 0, prevRow, 0, n + 1);
        }

        return currRow[n];
    }

    /**
     * Standard 2D Table DP Solution (Classic textbook LCS representation)
     * Time Complexity:  O(M * N)
     * Space Complexity: O(M * N)
     */
    public static int commonChild2D(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {

        /*
         * ====================================================================
         * TEST CASE 1 & DRY RUN: commonChild2D()
         * ====================================================================
         * Input: s1 = "HARRY", s2 = "SALLY"
         * Grid Dimensions: (5 + 1) x (5 + 1) = 6x6 Matrix initialized to 0
         *
         * Grid Setup:
         *          j:     0( )  1(S)  2(A)  3(L)  4(L)  5(Y)
         *   i=0( ):     [  0,    0,    0,    0,    0,    0  ]
         *
         * Row-by-Row Execution:
         *
         * i=1 ('H'):
         *   j=1 ('H' != 'S') -> max(dp[0][1], dp[1][0]) = max(0, 0) = 0
         *   j=2 ('H' != 'A') -> max(dp[0][2], dp[1][1]) = max(0, 0) = 0
         *   j=3 ('H' != 'L') -> max(dp[0][3], dp[1][2]) = max(0, 0) = 0
         *   j=4 ('H' != 'L') -> max(dp[0][4], dp[1][3]) = max(0, 0) = 0
         *   j=5 ('H' != 'Y') -> max(dp[0][5], dp[1][4]) = max(0, 0) = 0
         *   Row 1: [0, 0, 0, 0, 0, 0]
         *
         * i=2 ('A'):
         *   j=1 ('A' != 'S') -> max(dp[1][1], dp[2][0]) = max(0, 0) = 0
         *   j=2 ('A' == 'A') -> MATCH! 1 + dp[1][1] = 1 + 0 = 1
         *   j=3 ('A' != 'L') -> max(dp[1][3], dp[2][2]) = max(0, 1) = 1
         *   j=4 ('A' != 'L') -> max(dp[1][4], dp[2][3]) = max(0, 1) = 1
         *   j=5 ('A' != 'Y') -> max(dp[1][5], dp[2][4]) = max(0, 1) = 1
         *   Row 2: [0, 0, 1, 1, 1, 1]
         *
         * i=3 ('R'):
         *   'R' is not in "SALLY", so every cell carries forward max(top, left).
         *   Row 3: [0, 0, 1, 1, 1, 1]
         *
         * i=4 ('R'):
         *   'R' is not in "SALLY", carries forward previous values.
         *   Row 4: [0, 0, 1, 1, 1, 1]
         *
         * i=5 ('Y'):
         *   j=1 ('Y' != 'S') -> max(dp[4][1], dp[5][0]) = max(0, 0) = 0
         *   j=2 ('Y' != 'A') -> max(dp[4][2], dp[5][1]) = max(1, 0) = 1
         *   j=3 ('Y' != 'L') -> max(dp[4][3], dp[5][2]) = max(1, 1) = 1
         *   j=4 ('Y' != 'L') -> max(dp[4][4], dp[5][3]) = max(1, 1) = 1
         *   j=5 ('Y' == 'Y') -> MATCH! 1 + dp[4][4] = 1 + 1 = 2
         *   Row 5: [0, 0, 1, 1, 1, 2]
         *
         * Result: dp[5][5] = 2 (The common child is "AY")
         */
        System.out.println("=== TEST CASE 1: commonChild2D ===");
        String s1 = "HARRY";
        String s2 = "SALLY";
        int result2D = commonChild2D(s1, s2);
        System.out.println("Input: s1 = \"" + s1 + "\", s2 = \"" + s2 + "\"");
        System.out.println("Output length: " + result2D + " (Expected: 2 -> \"AY\")\n");

        /*
         * ====================================================================
         * TEST CASE 2 & DRY RUN: commonChild() [1D Array Space-Optimized]
         * ====================================================================
         * Input: s1 = "SHIN", s2 = "NOHA"
         * Array length: n + 1 = 5
         *
         * Initial State:
         *   prevRow = [0, 0, 0, 0, 0]
         *   currRow = [0, 0, 0, 0, 0]
         *
         * Pass 1: i = 1, c1 = 'S' (comparing 'S' with "NOHA")
         *   j=1 ('S' != 'N') -> max(curr[0], prev[1]) = max(0, 0) = 0
         *   j=2 ('S' != 'O') -> max(curr[1], prev[2]) = max(0, 0) = 0
         *   j=3 ('S' != 'H') -> max(curr[2], prev[3]) = max(0, 0) = 0
         *   j=4 ('S' != 'A') -> max(curr[3], prev[4]) = max(0, 0) = 0
         *   currRow becomes: [0, 0, 0, 0, 0]
         *   Copy to prevRow: [0, 0, 0, 0, 0]
         *
         * Pass 2: i = 2, c1 = 'H' (comparing 'H' with "NOHA")
         *   j=1 ('H' != 'N') -> max(curr[0], prev[1]) = max(0, 0) = 0
         *   j=2 ('H' != 'O') -> max(curr[1], prev[2]) = max(0, 0) = 0
         *   j=3 ('H' == 'H') -> MATCH! 1 + prevRow[2] = 1 + 0 = 1
         *   j=4 ('H' != 'A') -> max(curr[3], prev[4]) = max(1, 0) = 1
         *   currRow becomes: [0, 0, 0, 1, 1]
         *   Copy to prevRow: [0, 0, 0, 1, 1]
         *
         * Pass 3: i = 3, c1 = 'I' (comparing 'I' with "NOHA")
         *   No matches found, cells propagate maximums from left and above:
         *   currRow becomes: [0, 0, 0, 1, 1]
         *   Copy to prevRow: [0, 0, 0, 1, 1]
         *
         * Pass 4: i = 4, c1 = 'N' (comparing 'N' with "NOHA")
         *   j=1 ('N' == 'N') -> MATCH! 1 + prevRow[0] = 1 + 0 = 1
         *   j=2 ('N' != 'O') -> max(curr[1], prev[2]) = max(1, 0) = 1
         *   j=3 ('N' != 'H') -> max(curr[2], prev[3]) = max(1, 1) = 1
         *   j=4 ('N' != 'A') -> max(curr[3], prev[4]) = max(1, 1) = 1
         *   currRow becomes: [0, 1, 1, 1, 1]
         *
         * Result: currRow[4] = 1 (The common child is "H" or "N")
         */
        System.out.println("=== TEST CASE 2: commonChild (Memory Optimized) ===");
        String s3 = "SHIN";
        String s4 = "NOHA";
        int resultOptimized = commonChild(s3, s4);
        System.out.println("Input: s1 = \"" + s3 + "\", s2 = \"" + s4 + "\"");
        System.out.println("Output length: " + resultOptimized + " (Expected: 1 -> \"H\" or \"N\")\n");

        // Custom Console Run
        System.out.println("--- Run Custom Test ---");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string 1: ");
        if (scanner.hasNext()) {
            String custom1 = scanner.next();
            System.out.print("Enter string 2: ");
            String custom2 = scanner.next();
            System.out.println("Result: " + commonChild(custom1, custom2));
        }
        scanner.close();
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

## 3. choose characters from each string in left-to-right order,

**Class:** `CommonChildSolver`
**Source:** [`CommonChildSolver.java`](CommonChildSolver.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Computes the length of a longest common subsequence of two strings.

<p>Problem: choose characters from each string in left-to-right order,
allowing skips, and maximize the common child length. Examples:
{@code "HARRY","SALLY" -> 2} and {@code "AA","BB" -> 0}. Brute-force
subsequence enumeration is exponential; the table recurrence is O(mn)
time, while the rolling-row version uses O(n) space.</p>

<p>Invariant: dp[i][j] (or the current row) is the best answer for the
prefixes ending before i and j. For a matching character, take the diagonal
plus one; otherwise take the larger value from above or left. A dry run on
{@code "CAT","ACT"} reaches length 2. Ask why a common subsequence need not
be contiguous.</p>

Easy explanation:
We compare the strings one character at a time.

If the current characters match:
    dp[i][j] = dp[i - 1][j - 1] + 1
Because we found one more matching character.

If they do not match:
    dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])
Because we can skip a character from either string.

This is the normal 2D Dynamic Programming solution.
Time: O(m * n)
Space: O(m * n)

This version saves memory.

We do not need the whole 2D table.
We only need the previous row and the current row.

Why? Because every cell only depends on:
- the cell above
- the cell to the left
- the diagonal cell

So we keep only 2 rows.
Time: O(m * n)
Space: O(n)

dp[i][j] = longest common subsequence length for s1[0..i-1] and s2[0..j-1]
Match found: take the diagonal answer and add 1
No match: take the better option
Move current row to previous row for the next round
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "HARRY"

index : 0 1 2 3 4
value : H A R R Y
```

#### Actual state trace from the source

```text
plus one; otherwise take the larger value from above or left. A dry run on
{@code "CAT","ACT"} reaches length 2. Ask why a common subsequence need not
be contiguous.</p>

Easy explanation:
We compare the strings one character at a time.

If the current characters match:
    dp[i][j] = dp[i - 1][j - 1] + 1
Because we found one more matching character.

If they do not match:
    dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])
Because we can skip a character from either string.

This is the normal 2D Dynamic Programming solution.
Time: O(m * n)
Space: O(m * n)

This version saves memory.

We do not need the whole 2D table.
We only need the previous row and the current row.

Why? Because every cell only depends on:
- the cell above
- the cell to the left
- the diagonal cell

So we keep only 2 rows.
Time: O(m * n)
Space: O(n)

dp[i][j] = longest common subsequence length for s1[0..i-1] and s2[0..j-1]
Match found: take the diagonal answer and add 1
No match: take the better option
Move current row to previous row for the next round
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time: O(m * n) |
| Space: O(m * n) |
| Space: O(n) |

### Exact solution code

<details>
<summary>Open `CommonChildSolver.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.Scanner;

/**
 * Computes the length of a longest common subsequence of two strings.
 *
 * <p>Problem: choose characters from each string in left-to-right order,
 * allowing skips, and maximize the common child length. Examples:
 * {@code "HARRY","SALLY" -> 2} and {@code "AA","BB" -> 0}. Brute-force
 * subsequence enumeration is exponential; the table recurrence is O(mn)
 * time, while the rolling-row version uses O(n) space.</p>
 *
 * <p>Invariant: dp[i][j] (or the current row) is the best answer for the
 * prefixes ending before i and j. For a matching character, take the diagonal
 * plus one; otherwise take the larger value from above or left. A dry run on
 * {@code "CAT","ACT"} reaches length 2. Ask why a common subsequence need not
 * be contiguous.</p>
 */
public class CommonChildSolver {

    /**
     * Easy explanation:
     * We compare the strings one character at a time.
     *
     * If the current characters match:
     *     dp[i][j] = dp[i - 1][j - 1] + 1
     * Because we found one more matching character.
     *
     * If they do not match:
     *     dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])
     * Because we can skip a character from either string.
     *
     * This is the normal 2D Dynamic Programming solution.
     * Time: O(m * n)
     * Space: O(m * n)
     */
    public static int longestCommonSubsequence2D(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // dp[i][j] = longest common subsequence length for s1[0..i-1] and s2[0..j-1]
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    /**
     * This version saves memory.
     *
     * We do not need the whole 2D table.
     * We only need the previous row and the current row.
     *
     * Why? Because every cell only depends on:
     * - the cell above
     * - the cell to the left
     * - the diagonal cell
     *
     * So we keep only 2 rows.
     * Time: O(m * n)
     * Space: O(n)
     */
    public static int longestCommonSubsequenceOptimized(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        int[] previous = new int[n + 1];
        int[] current = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    // Match found: take the diagonal answer and add 1
                    current[j] = previous[j - 1] + 1;
                } else {
                    // No match: take the better option
                    current[j] = Math.max(current[j - 1], previous[j]);
                }
            }

            // Move current row to previous row for the next round
            int[] temp = previous;
            previous = current;
            current = temp;
        }

        return previous[n];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = scanner.nextLine().trim();

        System.out.print("Enter second string: ");
        String s2 = scanner.nextLine().trim();

        int result = longestCommonSubsequenceOptimized(s1, s2);
        System.out.println("Longest common subsequence length: " + result);

        scanner.close();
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

## 4. solve(i - 1, j - 1).

**Class:** `CriticalThinkingLCS`
**Source:** [`CriticalThinkingLCS.java`](CriticalThinkingLCS.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
CRITICAL THINKING STUDY CLASS: Longest Common Subsequence (HackerRank "Common Child")

STEP 1: UNDERSTAND THE REAL-WORLD ANALOGY
Imagine you and a friend each have a shelf of numbered books in a row.
You want to see how many matching books you can both pick while:
  1. Preserving their left-to-right order.
  2. Skipping/throwing away any book that doesn't help match.

You cannot swap books around. You can only keep or throw away.

STEP 2: THE "LAST CHARACTER" DECISION TREE
Look at the ends of both strings: String A of length i, String B of length j.
There are only TWO possibilities for the last pair of characters:

  CASE 1: The characters MATCH (A.last == B.last)
    - We MUST include this character! It contributes +1 to our score.
    - Now, we remove that character from both strings and solve the smaller
      problem: solve(i - 1, j - 1).

  CASE 2: The characters DO NOT MATCH (A.last != B.last)
    - They cannot both be part of the same ending match.
    - We have a choice:
        a) Throw away A's last character and see what matches with B: solve(i - 1, j)
        b) Throw away B's last character and see what matches with A: solve(i, j - 1)
    - Since we want the LONGEST child, we take the maximum:
      max(solve(i - 1, j), solve(i, j - 1))

STEP 3: WHY WE USE A TABLE (DYNAMIC PROGRAMMING)
If you write this recursively:
  solve("HARRY", "SALLY") branch out into:
    - solve("HARR", "SALLY") and solve("HARRY", "SALL")
Both of those branches will eventually ask: "What is solve('HARR', 'SALL')?"
Recomputing this over and over creates an exponential tree of 2^(N+M) steps!

To fix this waste, we create a 2D grid where grid[i][j] stores the answer
to solve(i, j) so we compute each combination EXACTLY ONCE.

STEP 4: VISUAL DP TABLE DRY RUN (s1 = "CAT", s2 = "ACT")

        0(ø)   1('A')   2('C')   3('T')   <-- s2 (columns: j)
 0(ø)  [  0   |   0    |   0    |   0   ]
 1('C')[  0   |   0    |  (1)   |   1   ]  ('C' matches 'C' at col 2 -> 1 + dp[0][1] = 1)
 2('A')[  0   |  (1)   |   1    |   1   ]  ('A' matches 'A' at col 1 -> 1 + dp[1][0] = 1)
 3('T')[  0   |   1    |   1    |  (2)  ]  ('T' matches 'T' at col 3 -> 1 + dp[2][2] = 2)
  ^
 s1 (rows: i)

Final Answer: dp[3][3] = 2 (The common letters are "CT" or "AT")

Standard 2D DP Table (Best for building intuition)
Time Complexity:  O(M * N)
Space Complexity: O(M * N)

Memory-Optimized DP (Required when N and M are large, e.g., 5000)

Notice: To calculate any cell in row 'i', we only ever look at:
  1. The cell directly above it: dp[i - 1][j]
  2. The cell diagonally above-left: dp[i - 1][j - 1]
  3. The cell directly to the left: dp[i][j - 1]

We never look at row i-2, i-3, etc. Therefore, keeping all 5000 rows is wasted memory!
We only need two rows: 'prevRow' and 'currRow'.

Time Complexity:  O(M * N)
Space Complexity: O(N)

dp[i][j] stores the length of LCS for s1[0...i-1] and s2[0...j-1]
Fill row by row from top-left to bottom-right
Match found: Take diagonal (result without these 2 chars) + 1
No match: Take the best outcome by ignoring either charFromS1 or charFromS2
Transfer currRow data to prevRow for the next turn
Demonstrations and Tests
Example 1
Example 2
Interactive Testing
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Common Child"

index :  0  1  2  3  4  5  6  7  8  9 10 11
value : C o m m o n _ C h i l d
```

#### Actual state trace from the source

```text
STEP 4: VISUAL DP TABLE DRY RUN (s1 = "CAT", s2 = "ACT")

        0(ø)   1('A')   2('C')   3('T')   <-- s2 (columns: j)
 0(ø)  [  0   |   0    |   0    |   0   ]
 1('C')[  0   |   0    |  (1)   |   1   ]  ('C' matches 'C' at col 2 -> 1 + dp[0][1] = 1)
 2('A')[  0   |  (1)   |   1    |   1   ]  ('A' matches 'A' at col 1 -> 1 + dp[1][0] = 1)
 3('T')[  0   |   1    |   1    |  (2)  ]  ('T' matches 'T' at col 3 -> 1 + dp[2][2] = 2)
  ^
 s1 (rows: i)

Final Answer: dp[3][3] = 2 (The common letters are "CT" or "AT")

Standard 2D DP Table (Best for building intuition)
Time Complexity:  O(M * N)
Space Complexity: O(M * N)

Memory-Optimized DP (Required when N and M are large, e.g., 5000)

Notice: To calculate any cell in row 'i', we only ever look at:
  1. The cell directly above it: dp[i - 1][j]
  2. The cell diagonally above-left: dp[i - 1][j - 1]
  3. The cell directly to the left: dp[i][j - 1]

We never look at row i-2, i-3, etc. Therefore, keeping all 5000 rows is wasted memory!
We only need two rows: 'prevRow' and 'currRow'.

Time Complexity:  O(M * N)
Space Complexity: O(N)

dp[i][j] stores the length of LCS for s1[0...i-1] and s2[0...j-1]
Fill row by row from top-left to bottom-right
Match found: Take diagonal (result without these 2 chars) + 1
No match: Take the best outcome by ignoring either charFromS1 or charFromS2
Transfer currRow data to prevRow for the next turn
Demonstrations and Tests
Example 1
Example 2
Interactive Testing
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(M * N) |
| Space Complexity: O(M * N) |
| Space Complexity: O(N) |

### Exact solution code

<details>
<summary>Open `CriticalThinkingLCS.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.Scanner;

/**
 * ============================================================================
 * CRITICAL THINKING STUDY CLASS: Longest Common Subsequence (HackerRank "Common Child")
 * ============================================================================
 *
 * ----------------------------------------------------------------------------
 * STEP 1: UNDERSTAND THE REAL-WORLD ANALOGY
 * ----------------------------------------------------------------------------
 * Imagine you and a friend each have a shelf of numbered books in a row.
 * You want to see how many matching books you can both pick while:
 *   1. Preserving their left-to-right order.
 *   2. Skipping/throwing away any book that doesn't help match.
 *
 * You cannot swap books around. You can only keep or throw away.
 *
 * ----------------------------------------------------------------------------
 * STEP 2: THE "LAST CHARACTER" DECISION TREE
 * ----------------------------------------------------------------------------
 * Look at the ends of both strings: String A of length i, String B of length j.
 * There are only TWO possibilities for the last pair of characters:
 *
 *   CASE 1: The characters MATCH (A.last == B.last)
 *     - We MUST include this character! It contributes +1 to our score.
 *     - Now, we remove that character from both strings and solve the smaller
 *       problem: solve(i - 1, j - 1).
 *
 *   CASE 2: The characters DO NOT MATCH (A.last != B.last)
 *     - They cannot both be part of the same ending match.
 *     - We have a choice:
 *         a) Throw away A's last character and see what matches with B: solve(i - 1, j)
 *         b) Throw away B's last character and see what matches with A: solve(i, j - 1)
 *     - Since we want the LONGEST child, we take the maximum:
 *       max(solve(i - 1, j), solve(i, j - 1))
 *
 * ----------------------------------------------------------------------------
 * STEP 3: WHY WE USE A TABLE (DYNAMIC PROGRAMMING)
 * ----------------------------------------------------------------------------
 * If you write this recursively:
 *   solve("HARRY", "SALLY") branch out into:
 *     - solve("HARR", "SALLY") and solve("HARRY", "SALL")
 * Both of those branches will eventually ask: "What is solve('HARR', 'SALL')?"
 * Recomputing this over and over creates an exponential tree of 2^(N+M) steps!
 *
 * To fix this waste, we create a 2D grid where grid[i][j] stores the answer
 * to solve(i, j) so we compute each combination EXACTLY ONCE.
 *
 * ----------------------------------------------------------------------------
 * STEP 4: VISUAL DP TABLE DRY RUN (s1 = "CAT", s2 = "ACT")
 * ----------------------------------------------------------------------------
 *
 *         0(ø)   1('A')   2('C')   3('T')   <-- s2 (columns: j)
 *  0(ø)  [  0   |   0    |   0    |   0   ]
 *  1('C')[  0   |   0    |  (1)   |   1   ]  ('C' matches 'C' at col 2 -> 1 + dp[0][1] = 1)
 *  2('A')[  0   |  (1)   |   1    |   1   ]  ('A' matches 'A' at col 1 -> 1 + dp[1][0] = 1)
 *  3('T')[  0   |   1    |   1    |  (2)  ]  ('T' matches 'T' at col 3 -> 1 + dp[2][2] = 2)
 *   ^
 *  s1 (rows: i)
 *
 * Final Answer: dp[3][3] = 2 (The common letters are "CT" or "AT")
 * ============================================================================
 */
public class CriticalThinkingLCS {

    /**
     * Standard 2D DP Table (Best for building intuition)
     * Time Complexity:  O(M * N)
     * Space Complexity: O(M * N)
     */
    public static int longestCommonChild2D(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // dp[i][j] stores the length of LCS for s1[0...i-1] and s2[0...j-1]
        int[][] dp = new int[m + 1][n + 1];

        // Fill row by row from top-left to bottom-right
        for (int i = 1; i <= m; i++) {
            char charFromS1 = s1.charAt(i - 1);

            for (int j = 1; j <= n; j++) {
                char charFromS2 = s2.charAt(j - 1);

                if (charFromS1 == charFromS2) {
                    // Match found: Take diagonal (result without these 2 chars) + 1
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    // No match: Take the best outcome by ignoring either charFromS1 or charFromS2
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    /**
     * Memory-Optimized DP (Required when N and M are large, e.g., 5000)
     *
     * Notice: To calculate any cell in row 'i', we only ever look at:
     *   1. The cell directly above it: dp[i - 1][j]
     *   2. The cell diagonally above-left: dp[i - 1][j - 1]
     *   3. The cell directly to the left: dp[i][j - 1]
     *
     * We never look at row i-2, i-3, etc. Therefore, keeping all 5000 rows is wasted memory!
     * We only need two rows: 'prevRow' and 'currRow'.
     *
     * Time Complexity:  O(M * N)
     * Space Complexity: O(N)
     */
    public static int longestCommonChildOptimized(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        int[] prevRow = new int[n + 1];
        int[] currRow = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            char charFromS1 = s1.charAt(i - 1);

            for (int j = 1; j <= n; j++) {
                char charFromS2 = s2.charAt(j - 1);

                if (charFromS1 == charFromS2) {
                    currRow[j] = 1 + prevRow[j - 1];
                } else {
                    currRow[j] = Math.max(currRow[j - 1], prevRow[j]);
                }
            }

            // Transfer currRow data to prevRow for the next turn
            System.arraycopy(currRow, 0, prevRow, 0, n + 1);
        }

        return currRow[n];
    }

    // Demonstrations and Tests
    public static void main(String[] args) {
        System.out.println("=== TEST RUN: Understand through Examples ===");

        // Example 1
        String s1 = "HARRY";
        String s2 = "SALLY";
        System.out.println("Input: s1 = \"" + s1 + "\", s2 = \"" + s2 + "\"");
        System.out.println("Common Child Length: " + longestCommonChildOptimized(s1, s2));
        System.out.println("Explanation: Matching letters in order are 'A' and 'Y' -> Length 2\n");

        // Example 2
        String s3 = "SHINCHAN";
        String s4 = "NOHARAAA";
        System.out.println("Input: s1 = \"" + s3 + "\", s2 = \"" + s4 + "\"");
        System.out.println("Common Child Length: " + longestCommonChildOptimized(s3, s4));
        System.out.println("Explanation: Matching letters in order are 'N', 'H', 'A' -> Length 3\n");

        // Interactive Testing
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Try your own inputs ---");
        System.out.print("Enter string 1: ");
        if (scanner.hasNext()) {
            String custom1 = scanner.next().toUpperCase();
            System.out.print("Enter string 2: ");
            String custom2 = scanner.next().toUpperCase();
            System.out.println("Length: " + longestCommonChildOptimized(custom1, custom2));
        }
        scanner.close();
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

## 5. Jumping On Clouds

**Class:** `JumpingOnCloudsSolution`
**Source:** [`JumpingOnCloudsSolution.java`](JumpingOnCloudsSolution.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. PROBLEM STATEMENT (HackerRank: "Jumping on the Clouds")
Emma is playing a mobile game with consecutively numbered clouds starting at 0.
Some clouds are safe cumulus clouds (marked as 0) and others are thunderheads
that must be avoided (marked as 1).

Rules:
  - Emma starts at cloud 0.
  - From index i, Emma can jump either to (i + 1) or (i + 2).
  - Emma must only land on safe clouds (c[target] == 0).
  - It is guaranteed that the game is always winnable.

Goal:
  Determine the MINIMUM number of jumps Emma needs to reach the last cloud
  (index c.length - 1).

Example 1:
  c = [0, 0, 1, 0, 0, 1, 0] (length 7)
  Indices: 0 -> 1 -> 3 -> 4 -> 6
  Path:
    - Jump 0 -> 1 (since index 2 is 1/unsafe)
    - Jump 1 -> 3 (index 3 is safe, 2 steps)
    - Jump 3 -> 4 (index 5 is 1/unsafe)
    - Jump 4 -> 6 (index 6 is safe, 2 steps)
  Total jumps = 4.

Example 2:
  c = [0, 0, 0, 0, 1, 0] (length 6)
  Path:
    - Jump 0 -> 2 (2 steps)
    - Jump 2 -> 3 (index 4 is 1/unsafe, take 1 step)
    - Jump 3 -> 5 (2 steps)
  Total jumps = 3.

Constraints:
  - 2 <= n <= 100
  - c[i] is either 0 or 1
  - c[0] = c[n - 1] = 0 (Start and end are always safe)

2. LOGIC & GREEDY STRATEGY
To MINIMIZE the total number of jumps, Emma should always be greedy:
  - Try to jump 2 steps (i + 2) whenever possible.
  - Only jump 1 step (i + 1) if jumping 2 steps would land on a thunderhead (c[i + 2] == 1)
    or overshoot beyond the end of the array (i + 2 >= c.length).

--- Why initialize count to -1? ---
In an iteration running `for (int i = 0; i < len; ...)`, when Emma reaches the
last cloud (i == len - 1), the condition `i < len` is still true. The loop body
executes once more and advances `i` past the end of the array, triggering one
extraneous jump count. Setting `count = -1` ahead of time perfectly cancels out
that extra +1 jump at the finish line.

--- How the Code Compresses into a One-Liner ---
1. Base Logic:
     if (i + 2 < len && c[i + 2] == 0) { i += 2; }
     else { i += 1; }
     count++;

2. Remove 'else':
     Every valid iteration moves by AT LEAST 1 step.
     So, if the 2-step jump condition is met, advance `i++` inside the `if`,
     and perform another `i++` outside the `if` unconditionally.

3. Move updates into the for-loop increment section:
     for (int i = 0; i < len - 1; i++, count++) { ... }
     Because a for-loop allows multiple statements separated by commas in its
     step clause, the body reduces to a single conditional ternary or `i++`.

Version 1: Readable Standard Greedy Implementation
Time Complexity:  O(n) - Single pass through the clouds
Space Complexity: O(1) - In-place counters

Version 2: JAVAAID's Compressed Idiomatic Java Loop
Time Complexity:  O(n)
Space Complexity: O(1)

Version 3: The HackerRank One-Liner (as shown in the video)
Time Complexity:  O(n)
Space Complexity: O(1)

Greedy choice: If 2 steps ahead is within bounds and safe, take it
Driver method demonstrating test cases
Test case 1: c = [0, 0, 1, 0, 0, 1, 0] -> expected 4
Test case 2: c = [0, 0, 0, 0, 1, 0] -> expected 3
Interactive Testing
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Jumping on the Clouds"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18 19 20
value : J u m p i n g _ o n _ t h e _ C l o u d s
```

#### Actual state trace from the source

```text
Concrete greedy jump trace:

clouds = [0,0,1,0,0,1,0]
index 0 -> index 1 (index 2 is unsafe), jumps=1
index 1 -> index 3 (two-step landing is safe), jumps=2
index 3 -> index 4 (index 5 is unsafe), jumps=3
index 4 -> index 6 (two-step landing is safe), jumps=4

Always try i+2 first; otherwise i+1. Return 4.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(n) - Single pass through the clouds |
| Space Complexity: O(1) - In-place counters |
| Time Complexity: O(n) |
| Space Complexity: O(1) |

### Exact solution code

<details>
<summary>Open `JumpingOnCloudsSolution.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.Scanner;

/**
 * ============================================================================
 * 1. PROBLEM STATEMENT (HackerRank: "Jumping on the Clouds")
 * ============================================================================
 * Emma is playing a mobile game with consecutively numbered clouds starting at 0.
 * Some clouds are safe cumulus clouds (marked as 0) and others are thunderheads
 * that must be avoided (marked as 1).
 *
 * Rules:
 *   - Emma starts at cloud 0.
 *   - From index i, Emma can jump either to (i + 1) or (i + 2).
 *   - Emma must only land on safe clouds (c[target] == 0).
 *   - It is guaranteed that the game is always winnable.
 *
 * Goal:
 *   Determine the MINIMUM number of jumps Emma needs to reach the last cloud
 *   (index c.length - 1).
 *
 * Example 1:
 *   c = [0, 0, 1, 0, 0, 1, 0] (length 7)
 *   Indices: 0 -> 1 -> 3 -> 4 -> 6
 *   Path:
 *     - Jump 0 -> 1 (since index 2 is 1/unsafe)
 *     - Jump 1 -> 3 (index 3 is safe, 2 steps)
 *     - Jump 3 -> 4 (index 5 is 1/unsafe)
 *     - Jump 4 -> 6 (index 6 is safe, 2 steps)
 *   Total jumps = 4.
 *
 * Example 2:
 *   c = [0, 0, 0, 0, 1, 0] (length 6)
 *   Path:
 *     - Jump 0 -> 2 (2 steps)
 *     - Jump 2 -> 3 (index 4 is 1/unsafe, take 1 step)
 *     - Jump 3 -> 5 (2 steps)
 *   Total jumps = 3.
 *
 * Constraints:
 *   - 2 <= n <= 100
 *   - c[i] is either 0 or 1
 *   - c[0] = c[n - 1] = 0 (Start and end are always safe)
 *
 * ============================================================================
 * 2. LOGIC & GREEDY STRATEGY
 * ============================================================================
 * To MINIMIZE the total number of jumps, Emma should always be greedy:
 *   - Try to jump 2 steps (i + 2) whenever possible.
 *   - Only jump 1 step (i + 1) if jumping 2 steps would land on a thunderhead (c[i + 2] == 1)
 *     or overshoot beyond the end of the array (i + 2 >= c.length).
 *
 * --- Why initialize count to -1? ---
 * In an iteration running `for (int i = 0; i < len; ...)`, when Emma reaches the
 * last cloud (i == len - 1), the condition `i < len` is still true. The loop body
 * executes once more and advances `i` past the end of the array, triggering one
 * extraneous jump count. Setting `count = -1` ahead of time perfectly cancels out
 * that extra +1 jump at the finish line.
 *
 * --- How the Code Compresses into a One-Liner ---
 * 1. Base Logic:
 *      if (i + 2 < len && c[i + 2] == 0) { i += 2; }
 *      else { i += 1; }
 *      count++;
 *
 * 2. Remove 'else':
 *      Every valid iteration moves by AT LEAST 1 step.
 *      So, if the 2-step jump condition is met, advance `i++` inside the `if`,
 *      and perform another `i++` outside the `if` unconditionally.
 *
 * 3. Move updates into the for-loop increment section:
 *      for (int i = 0; i < len - 1; i++, count++) { ... }
 *      Because a for-loop allows multiple statements separated by commas in its
 *      step clause, the body reduces to a single conditional ternary or `i++`.
 * ============================================================================
 */
public class JumpingOnCloudsSolution {

    /**
     * Version 1: Readable Standard Greedy Implementation
     * Time Complexity:  O(n) - Single pass through the clouds
     * Space Complexity: O(1) - In-place counters
     */
    public static int jumpingOnCloudsStandard(int[] c) {
        int jumps = 0;
        int i = 0;
        int len = c.length;

        while (i < len - 1) {
            // Greedy choice: If 2 steps ahead is within bounds and safe, take it
            if (i + 2 < len && c[i + 2] == 0) {
                i += 2;
            } else {
                i += 1;
            }
            jumps++;
        }


        return jumps;
    }

    /**
     * Version 2: JAVAAID's Compressed Idiomatic Java Loop
     * Time Complexity:  O(n)
     * Space Complexity: O(1)
     */
    public static int jumpingOnCloudsCompact(int[] c) {


        int count = -1;
        for (int i = 0; i < c.length; i++, count++) {
            if (i + 2 < c.length && c[i + 2] == 0) {
                i++; // Adds second step when 2-step jump is available
            }
        }
        return count;
    }

    /**
     * Version 3: The HackerRank One-Liner (as shown in the video)
     * Time Complexity:  O(n)
     * Space Complexity: O(1)
     */
    public static int jumpingOnCloudsOneLiner(int[] c) {
        int count = -1;
        for (int i = 0; i < c.length; i += (i + 2 < c.length && c[i + 2] == 0) ? 2 : 1, count++);
        return count;
    }

    // Driver method demonstrating test cases
    public static void main(String[] args) {
        // Test case 1: c = [0, 0, 1, 0, 0, 1, 0] -> expected 4
        int[] test1 = {0, 0, 1, 0, 0, 1, 0};
        System.out.println("Test Case 1 (Expected: 4):");
        System.out.println("  Standard : " + jumpingOnCloudsStandard(test1));
        System.out.println("  Compact  : " + jumpingOnCloudsCompact(test1));
        System.out.println("  One-Liner: " + jumpingOnCloudsOneLiner(test1));

        // Test case 2: c = [0, 0, 0, 0, 1, 0] -> expected 3
        int[] test2 = {0, 0, 0, 0, 1, 0};
        System.out.println("\nTest Case 2 (Expected: 3):");
        System.out.println("  Standard : " + jumpingOnCloudsStandard(test2));
        System.out.println("  Compact  : " + jumpingOnCloudsCompact(test2));
        System.out.println("  One-Liner: " + jumpingOnCloudsOneLiner(test2));

        // Interactive Testing
        System.out.println("\n--- Run Custom Test ---");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of clouds (n): ");
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] clouds = new int[n];
            System.out.print("Enter " + n + " cloud values (0 or 1 separated by space): ");
            for (int i = 0; i < n; i++) {
                clouds[i] = sc.nextInt();
            }
            System.out.println("Minimum jumps needed: " + jumpingOnCloudsStandard(clouds));
        }
        sc.close();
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

## 6. Repeated String

**Class:** `RepeatedStringSolution`
**Source:** [`RepeatedStringSolution.java`](RepeatedStringSolution.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. PROBLEM STATEMENT (HackerRank: "Repeated String")
There is a string 's' of lowercase English letters that is repeated
infinitely many times. Given an integer 'n', find and print the total number
of occurrences of the letter 'a' in the first 'n' characters of the
infinitely repeated string.

Example 1:
  Input: s = "abcac", n = 10
  The repeated string is: "abcacabcac..."
  The first 10 characters are: "abcacabcac"
  Total occurrences of 'a': 4 (at indices 0, 3, 5, 8)

Example 2:
  Input: s = "aba", n = 10
  The repeated string is: "abaabaabaa..."
  The first 10 characters are: "abaabaabaa"
  Total occurrences of 'a': 7

Constraints:
  - 1 <= s.length() <= 100
  - 1 <= n <= 10^12

2. LOGIC & MATHEMATICAL DERIVATION
NAIVE APPROACH (Why it fails):
  Building the repeated string of length 'n' in memory causes an
  OutOfMemoryError or Time Limit Exceeded (TLE) because 'n' can be up to 10^12.
  Even allocating 10^12 characters requires ~1 Terabyte of RAM.

OPTIMAL APPROACH (O(|s|) Time, O(1) Space):
  Instead of expanding the string, we use integer division and modulo:

  1. Count 'a' in one complete instance of string 's'.
     Let this count be: countA_Full

  2. Find how many complete copies of 's' fit inside 'n':
     fullRepeats = n / s.length()

  3. Find how many leftover characters remain:
     remainder = n % s.length()

  4. Count 'a' in the prefix of 's' up to index (remainder - 1).
     Let this count be: countA_Remainder

  5. Total 'a' = (fullRepeats * countA_Full) + countA_Remainder

  Example with s = "aba", n = 10:
    - length = 3
    - countA_Full in "aba" = 2
    - fullRepeats = 10 / 3 = 3  ("aba aba aba" -> 3 * 2 = 6 'a's)
    - remainder   = 10 % 3 = 1  (prefix of length 1 is "a" -> 1 'a')
    - total = (3 * 2) + 1 = 7

Computes the number of occurrences of 'a' in the first 'n' characters.

@param s The base string that repeats infinitely.
@param n The total prefix length to evaluate (up to 10^12).
@return Total count of the character 'a'.

Helper method to count occurrences of 'a' up to 'limit' characters of 's'.

@param s     The string to inspect.
@param limit The number of characters from the start to check.
@return Number of times 'a' appears in s.substring(0, limit).

Step 1: Count 'a' in the full base string
Optimization: If the string contains zero 'a's, return 0 immediately
Step 2: Compute full string repetitions and the partial remainder length
Step 3: Total 'a's contributed by the fully repeated strings
Step 4: Add 'a's from the remaining prefix (if any)
Interactive Driver Method to demonstrate execution
Built-in test cases
Custom user input
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "abcac"

index : 0 1 2 3 4
value : a b c a c
```

#### Actual state trace from the source

```text
Concrete repetition-count trace:

s = "aba", n = 10
one copy: "aba" -> countA_Full = 2
fullRepeats = 10 / 3 = 3 -> contribution = 3 * 2 = 6
remainderLength = 10 % 3 = 1 -> prefix "a" contributes 1
total = 6 + 1 = 7

The infinite string is never materialized; division and modulo identify the complete copies and prefix.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `RepeatedStringSolution.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.Scanner;

/**
 * ============================================================================
 * 1. PROBLEM STATEMENT (HackerRank: "Repeated String")
 * ============================================================================
 * There is a string 's' of lowercase English letters that is repeated
 * infinitely many times. Given an integer 'n', find and print the total number
 * of occurrences of the letter 'a' in the first 'n' characters of the
 * infinitely repeated string.
 *
 * Example 1:
 *   Input: s = "abcac", n = 10
 *   The repeated string is: "abcacabcac..."
 *   The first 10 characters are: "abcacabcac"
 *   Total occurrences of 'a': 4 (at indices 0, 3, 5, 8)
 *
 * Example 2:
 *   Input: s = "aba", n = 10
 *   The repeated string is: "abaabaabaa..."
 *   The first 10 characters are: "abaabaabaa"
 *   Total occurrences of 'a': 7
 *
 * Constraints:
 *   - 1 <= s.length() <= 100
 *   - 1 <= n <= 10^12
 *
 * ============================================================================
 * 2. LOGIC & MATHEMATICAL DERIVATION
 * ============================================================================
 * NAIVE APPROACH (Why it fails):
 *   Building the repeated string of length 'n' in memory causes an
 *   OutOfMemoryError or Time Limit Exceeded (TLE) because 'n' can be up to 10^12.
 *   Even allocating 10^12 characters requires ~1 Terabyte of RAM.
 *
 * OPTIMAL APPROACH (O(|s|) Time, O(1) Space):
 *   Instead of expanding the string, we use integer division and modulo:
 *
 *   1. Count 'a' in one complete instance of string 's'.
 *      Let this count be: countA_Full
 *
 *   2. Find how many complete copies of 's' fit inside 'n':
 *      fullRepeats = n / s.length()
 *
 *   3. Find how many leftover characters remain:
 *      remainder = n % s.length()
 *
 *   4. Count 'a' in the prefix of 's' up to index (remainder - 1).
 *      Let this count be: countA_Remainder
 *
 *   5. Total 'a' = (fullRepeats * countA_Full) + countA_Remainder
 *
 *   Example with s = "aba", n = 10:
 *     - length = 3
 *     - countA_Full in "aba" = 2
 *     - fullRepeats = 10 / 3 = 3  ("aba aba aba" -> 3 * 2 = 6 'a's)
 *     - remainder   = 10 % 3 = 1  (prefix of length 1 is "a" -> 1 'a')
 *     - total = (3 * 2) + 1 = 7
 * ============================================================================
 */
public class RepeatedStringSolution {

    /**
     * Computes the number of occurrences of 'a' in the first 'n' characters.
     *
     * @param s The base string that repeats infinitely.
     * @param n The total prefix length to evaluate (up to 10^12).
     * @return Total count of the character 'a'.
     */
    public static long repeatedString(String s, long n) {
        long strLen = s.length();

        // Step 1: Count 'a' in the full base string
        long countInFullString = countOccurrencesOfA(s, strLen);

        // Optimization: If the string contains zero 'a's, return 0 immediately
        if (countInFullString == 0) {
            return 0;
        }

        // Step 2: Compute full string repetitions and the partial remainder length
        long fullRepeats = n / strLen;
        long remainderLength = n % strLen;

        // Step 3: Total 'a's contributed by the fully repeated strings
        long totalAs = fullRepeats * countInFullString;

        // Step 4: Add 'a's from the remaining prefix (if any)
        if (remainderLength > 0) {
            totalAs += countOccurrencesOfA(s, remainderLength);
        }

        return totalAs;
    }

    /**
     * Helper method to count occurrences of 'a' up to 'limit' characters of 's'.
     *
     * @param s     The string to inspect.
     * @param limit The number of characters from the start to check.
     * @return Number of times 'a' appears in s.substring(0, limit).
     */
    private static long countOccurrencesOfA(String s, long limit) {
        long count = 0;
        for (int i = 0; i < limit; i++) {
            if (s.charAt(i) == 'a') {
                count++;
            }
        }
        return count;
    }

    // Interactive Driver Method to demonstrate execution
    public static void main(String[] args) {
        // Built-in test cases
        System.out.println("--- Test Case 1 ---");
        String s1 = "aba";
        long n1 = 10L;
        System.out.println("Input: s = \"" + s1 + "\", n = " + n1);
        System.out.println("Output: " + repeatedString(s1, n1)); // Expected: 7

        System.out.println("\n--- Test Case 2 ---");
        String s2 = "a";
        long n2 = 1000000000000L; // 10^12
        System.out.println("Input: s = \"" + s2 + "\", n = " + n2);
        System.out.println("Output: " + repeatedString(s2, n2)); // Expected: 1000000000000

        System.out.println("\n--- Test Case 3 ---");
        String s3 = "ceeb";
        long n3 = 15L;
        System.out.println("Input: s = \"" + s3 + "\", n = " + n3);
        System.out.println("Output: " + repeatedString(s3, n3)); // Expected: 0

        // Custom user input
        System.out.println("\n--- Run Custom Test ---");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string: ");
        String customStr = scanner.next();
        System.out.print("Enter n: ");
        long customN = scanner.nextLong();

        System.out.println("Occurrences of 'a': " + repeatedString(customStr, customN));
        scanner.close();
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

## 7. Utopian Tree

**Class:** `UtopianTreeSolution`
**Source:** [`UtopianTreeSolution.java`](UtopianTreeSolution.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. PROBLEM STATEMENT (HackerRank: "Utopian Tree")
The Utopian Tree goes through 2 growth cycles each year:
  - Each Spring, it doubles in height (height = height * 2).
  - Each Summer, its height increases by 1 meter (height = height + 1).

A sapling is planted at the onset of spring with an initial height of 1 meter.
Given an integer 'n' representing the number of growth cycles that have passed,
find and print the height of the tree.

Example Growth Progression:
  - Cycle 0 (Planting):           Height = 1
  - Cycle 1 (Spring - Doubles):   Height = 1 * 2 = 2
  - Cycle 2 (Summer - +1):        Height = 2 + 1 = 3
  - Cycle 3 (Spring - Doubles):   Height = 3 * 2 = 6
  - Cycle 4 (Summer - +1):        Height = 6 + 1 = 7
  - Cycle 5 (Spring - Doubles):   Height = 7 * 2 = 14

Input Format:
  - First line: T (number of test cases)
  - Next T lines: Integer n (number of cycles for each test case)

Constraints:
  - 1 <= T <= 10
  - 0 <= n <= 60

2. LOGIC & MATHEMATICAL DERIVATION

--- APPROACH 1: Simulation (O(n) Time, O(1) Space) ---
  Start with height = 1.
  Iterate from cycle 1 to n:
    - If cycle is odd (Spring): height *= 2
    - If cycle is even (Summer): height += 1

--- APPROACH 2: Bitwise / Mathematical One-Liner (O(1) Time, O(1) Space) ---
  Notice the pattern of heights at even cycles (n = 0, 2, 4, 6...):
    n = 0  -> 1  = 2^1 - 1  (binary: 0001)
    n = 2  -> 3  = 2^2 - 1  (binary: 0011)
    n = 4  -> 7  = 2^3 - 1  (binary: 0111)
    n = 6  -> 15 = 2^4 - 1  (binary: 1111)

  General formula for even n:
    height = 2^((n / 2) + 1) - 1
    Using bit shift: (1 << ((n >> 1) + 1)) - 1

  Notice what happens when n is odd (n = 1, 3, 5...):
    The tree doubles after the preceding even cycle:
    n = 1  -> 2  = (2^2 - 1) - 1 = 3 - 1
    n = 3  -> 6  = (2^3 - 1) - 1 = 7 - 1
    n = 5  -> 14 = (2^4 - 1) - 1 = 15 - 1

  Unified One-Liner Formula:
    If we evaluate (1 << ((n >> 1) + 1)) - 1:
      - When n is even: this exact value is the answer.
      - When n is odd:  subtract 1 from the power of two expansion, or
        shift by ((n + 1) / 2) and adjust:

    Formula: ((1 << ((n >> 1) + 1)) - 1) - (n & 1)
    Or alternatively:
      n is even: ~(~1 << (n / 2))
      unified:   (1 << ((n + 2) / 2)) - 1 - (n % 2)

Approach 1: Iterative Simulation
Time Complexity:  O(n)
Space Complexity: O(1)

Approach 2: Optimal Bitwise One-Liner
Time Complexity:  O(1)
Space Complexity: O(1)

Spring: tree doubles
Summer: tree grows by 1
(1 << ((n >> 1) + 1)) computes 2^(floor(n/2) + 1)
Subtract 1 gives the all-ones bitmask for even cycles
Subtract (n & 1) accounts for odd cycles where spring just doubled
Driver method demonstrating test cases
Custom console testing
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Utopian Tree"

index :  0  1  2  3  4  5  6  7  8  9 10 11
value : U t o p i a n _ T r e e
```

#### Actual state trace from the source

```text
Concrete growth trace:

| cycle | season | height |
|---:|---|---:|
| 0 | planted | 1 |
| 1 | spring: *2 | 2 |
| 2 | summer: +1 | 3 |
| 3 | spring: *2 | 6 |
| 4 | summer: +1 | 7 |
| 5 | spring: *2 | 14 |

For n=5 both the iterative simulation and bitwise formula return 14.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(n) |
| Space Complexity: O(1) |
| Time Complexity: O(1) |

### Exact solution code

<details>
<summary>Open `UtopianTreeSolution.java`</summary>

```java
package DSA.Coding.Hackerrank;

import java.util.Scanner;

/**
 * ============================================================================
 * 1. PROBLEM STATEMENT (HackerRank: "Utopian Tree")
 * ============================================================================
 * The Utopian Tree goes through 2 growth cycles each year:
 *   - Each Spring, it doubles in height (height = height * 2).
 *   - Each Summer, its height increases by 1 meter (height = height + 1).
 *
 * A sapling is planted at the onset of spring with an initial height of 1 meter.
 * Given an integer 'n' representing the number of growth cycles that have passed,
 * find and print the height of the tree.
 *
 * Example Growth Progression:
 *   - Cycle 0 (Planting):           Height = 1
 *   - Cycle 1 (Spring - Doubles):   Height = 1 * 2 = 2
 *   - Cycle 2 (Summer - +1):        Height = 2 + 1 = 3
 *   - Cycle 3 (Spring - Doubles):   Height = 3 * 2 = 6
 *   - Cycle 4 (Summer - +1):        Height = 6 + 1 = 7
 *   - Cycle 5 (Spring - Doubles):   Height = 7 * 2 = 14
 *
 * Input Format:
 *   - First line: T (number of test cases)
 *   - Next T lines: Integer n (number of cycles for each test case)
 *
 * Constraints:
 *   - 1 <= T <= 10
 *   - 0 <= n <= 60
 *
 * ============================================================================
 * 2. LOGIC & MATHEMATICAL DERIVATION
 * ============================================================================
 *
 * --- APPROACH 1: Simulation (O(n) Time, O(1) Space) ---
 *   Start with height = 1.
 *   Iterate from cycle 1 to n:
 *     - If cycle is odd (Spring): height *= 2
 *     - If cycle is even (Summer): height += 1
 *
 * --- APPROACH 2: Bitwise / Mathematical One-Liner (O(1) Time, O(1) Space) ---
 *   Notice the pattern of heights at even cycles (n = 0, 2, 4, 6...):
 *     n = 0  -> 1  = 2^1 - 1  (binary: 0001)
 *     n = 2  -> 3  = 2^2 - 1  (binary: 0011)
 *     n = 4  -> 7  = 2^3 - 1  (binary: 0111)
 *     n = 6  -> 15 = 2^4 - 1  (binary: 1111)
 *
 *   General formula for even n:
 *     height = 2^((n / 2) + 1) - 1
 *     Using bit shift: (1 << ((n >> 1) + 1)) - 1
 *
 *   Notice what happens when n is odd (n = 1, 3, 5...):
 *     The tree doubles after the preceding even cycle:
 *     n = 1  -> 2  = (2^2 - 1) - 1 = 3 - 1
 *     n = 3  -> 6  = (2^3 - 1) - 1 = 7 - 1
 *     n = 5  -> 14 = (2^4 - 1) - 1 = 15 - 1
 *
 *   Unified One-Liner Formula:
 *     If we evaluate (1 << ((n >> 1) + 1)) - 1:
 *       - When n is even: this exact value is the answer.
 *       - When n is odd:  subtract 1 from the power of two expansion, or
 *         shift by ((n + 1) / 2) and adjust:
 *
 *     Formula: ((1 << ((n >> 1) + 1)) - 1) - (n & 1)
 *     Or alternatively:
 *       n is even: ~(~1 << (n / 2))
 *       unified:   (1 << ((n + 2) / 2)) - 1 - (n % 2)
 * ============================================================================
 */
public class UtopianTreeSolution {

    /**
     * Approach 1: Iterative Simulation
     * Time Complexity:  O(n)
     * Space Complexity: O(1)
     */
    public static int utopianTreeIterative(int n) {
        int height = 1;
        for (int cycle = 1; cycle <= n; cycle++) {
            if (cycle % 2 != 0) {
                // Spring: tree doubles
                height *= 2;
            } else {
                // Summer: tree grows by 1
                height += 1;
            }
        }
        return height;
    }

    /**
     * Approach 2: Optimal Bitwise One-Liner
     * Time Complexity:  O(1)
     * Space Complexity: O(1)
     */
    public static int utopianTreeOptimal(int n) {
        // (1 << ((n >> 1) + 1)) computes 2^(floor(n/2) + 1)
        // Subtract 1 gives the all-ones bitmask for even cycles
        // Subtract (n & 1) accounts for odd cycles where spring just doubled
        return ((1 << ((n >> 1) + 1)) - 1) - (n & 1);
    }

    // Driver method demonstrating test cases
    public static void main(String[] args) {
        int[] testCases = {0, 1, 2, 3, 4, 5, 6};

        System.out.println("Cycle | Iterative | Bitwise (O(1))");
        System.out.println("----------------------------------");
        for (int n : testCases) {
            int ansIterative = utopianTreeIterative(n);
            int ansOptimal = utopianTreeOptimal(n);
            System.out.printf("  %-4d|    %-7d|    %-7d%n", n, ansIterative, ansOptimal);
        }

        // Custom console testing
        System.out.println("\n--- Test with custom input ---");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of cycles (n): ");
        if (scanner.hasNextInt()) {
            int customN = scanner.nextInt();
            System.out.println("Height after " + customN + " cycles: " + utopianTreeOptimal(customN));
        }
        scanner.close();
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
