# JPMC HR Interview Problems: Visual Problem Guide

This directory contains **15 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Child directory guides

- [JPMC HR FAQ Problems](FAQ/README.md)

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Balanced Audit Log Transactions | [`SolutionBalancedAuditLogs.java`](SolutionBalancedAuditLogs.java) | Array, string, or simulation |
| 2 | Bit Count Sort | [`SolutionBitCountSort.java`](SolutionBitCountSort.java) | Array, string, or simulation |
| 3 | Break a Palindrome | [`SolutionBreakPalindrome.java`](SolutionBreakPalindrome.java) | Array, string, or simulation |
| 4 | Character Reprogramming | [`SolutionCharacterReprogramming.java`](SolutionCharacterReprogramming.java) | Array, string, or simulation |
| 5 | Minimum Settlement Denominations | [`SolutionCoinChange.java`](SolutionCoinChange.java) | Dynamic programming |
| 6 | Consecutive Character Replacement | [`SolutionConsecutiveReplacements.java`](SolutionConsecutiveReplacements.java) | Array, string, or simulation |
| 7 | Longest Unique Token Sequence | [`SolutionLongestUniqueSubstring.java`](SolutionLongestUniqueSubstring.java) | Array, string, or simulation |
| 8 | High-Throughput LRU Cache | [`SolutionLRUCache.java`](SolutionLRUCache.java) | Array, string, or simulation |
| 9 | Maximize Array Value After Prefix Redistribution | [`SolutionMaximizeArrayValue.java`](SolutionMaximizeArrayValue.java) | Array, string, or simulation |
| 10 | Continuous Median of Financial Trade Stream | [`SolutionMedianStream.java`](SolutionMedianStream.java) | Array, string, or simulation |
| 11 | Merge Overlapping Intervals | [`SolutionMergeIntervals.java`](SolutionMergeIntervals.java) | Array, string, or simulation |
| 12 | Minimum Start Value | [`SolutionMinimumStartValue.java`](SolutionMinimumStartValue.java) | Array, string, or simulation |
| 13 | Subarray Transaction Sum Target | [`SolutionSubarraySumTarget.java`](SolutionSubarraySumTarget.java) | Dynamic programming |
| 14 | Top K Frequent Security Identifiers | [`SolutionTopKFrequent.java`](SolutionTopKFrequent.java) | Array, string, or simulation |
| 15 | Trapping Rain Water | [`SolutionTrappingRainWater.java`](SolutionTrappingRainWater.java) | Array, string, or simulation |

---

## 1. Balanced Audit Log Transactions

**Class:** `SolutionBalancedAuditLogs`
**Source:** [`SolutionBalancedAuditLogs.java`](SolutionBalancedAuditLogs.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 8: Balanced Audit Log Transactions

Problem Statement:
A transaction log records open and close audit checkpoints represented as
'(' for transaction start and ')' for transaction end.

A log string is balanced if:
1. It is the empty string, or
2. It can be written as AB (A concatenated with B), where A and B are valid, or
3. It can be written as (A), where A is valid.

You are given a transaction log string s. In one move, you can insert a
'(' or ')' at any position.

Return the minimum number of insertions required to make the log balanced.

Input Format for Custom Testing:
- Line 1: String s.

Constraints:
- 1 <= s.length() <= 10^5
- s consists only of '(' and ')'

Example 1:
Input:
  ())
Output:
  1
Explanation: Insert '(' at index 0 to produce "()()".

Example 2:
Input:
  (((
Output:
  3
Explanation: Insert three ')' at the end to produce "((()))".

LOGIC & APPROACH:
1. Balance Variable:
   Track `openCount` representing unmatched '(' observed so far.
   Track `insertionsNeeded` for unmatched ')' encountered without any prior '('.

2. Linear Scan:
   - For character '(':
       increment `openCount++`.
   - For character ')':
       - If `openCount > 0`, it matches an open bracket: decrement `openCount--`.
       - If `openCount == 0`, no open bracket exists to close this:
         we must insert a '(' before it: increment `insertionsNeeded++`.

3. Final Reconciliation:
   Any remaining unmatched '(' (`openCount`) will need corresponding ')'
   inserted at the end.
   Total insertions required = `insertionsNeeded + openCount`.

Complexity:
- Time: O(n) single pass
- Space: O(1) auxiliary space (no stack required)

DRY RUN (s = "())"):
Initial: openCount = 0, insertionsNeeded = 0

i = 0: ch = '(' -> openCount = 1, insertionsNeeded = 0
i = 1: ch = ')' -> openCount > 0 -> matched! openCount = 0, insertionsNeeded = 0
i = 2: ch = ')' -> openCount == 0 -> unmatched close! insertionsNeeded = 1

End of traversal:
Total required = insertionsNeeded (1) + openCount (0) = 1.
Output: 1
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "())"

index : 0 1 2
value : ( ) )
```

#### Actual state trace from the source

```text
DRY RUN (s = "())"):
Initial: openCount = 0, insertionsNeeded = 0

i = 0: ch = '(' -> openCount = 1, insertionsNeeded = 0
i = 1: ch = ')' -> openCount > 0 -> matched! openCount = 0, insertionsNeeded = 0
i = 2: ch = ')' -> openCount == 0 -> unmatched close! insertionsNeeded = 1

End of traversal:
Total required = insertionsNeeded (1) + openCount (0) = 1.
Output: 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass |
| Space: O(1) auxiliary space (no stack required) |

### Exact solution code

<details>
<summary>Open `SolutionBalancedAuditLogs.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * ============================================================================
 * HACKERRANK QUESTION 8: Balanced Audit Log Transactions
 * ============================================================================
 *
 * Problem Statement:
 * A transaction log records open and close audit checkpoints represented as
 * '(' for transaction start and ')' for transaction end.
 *
 * A log string is balanced if:
 * 1. It is the empty string, or
 * 2. It can be written as AB (A concatenated with B), where A and B are valid, or
 * 3. It can be written as (A), where A is valid.
 *
 * You are given a transaction log string s. In one move, you can insert a
 * '(' or ')' at any position.
 *
 * Return the minimum number of insertions required to make the log balanced.
 *
 * Input Format for Custom Testing:
 * - Line 1: String s.
 *
 * Constraints:
 * - 1 <= s.length() <= 10^5
 * - s consists only of '(' and ')'
 *
 * Example 1:
 * Input:
 *   ())
 * Output:
 *   1
 * Explanation: Insert '(' at index 0 to produce "()()".
 *
 * Example 2:
 * Input:
 *   (((
 * Output:
 *   3
 * Explanation: Insert three ')' at the end to produce "((()))".
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Balance Variable:
 *    Track `openCount` representing unmatched '(' observed so far.
 *    Track `insertionsNeeded` for unmatched ')' encountered without any prior '('.
 *
 * 2. Linear Scan:
 *    - For character '(':
 *        increment `openCount++`.
 *    - For character ')':
 *        - If `openCount > 0`, it matches an open bracket: decrement `openCount--`.
 *        - If `openCount == 0`, no open bracket exists to close this:
 *          we must insert a '(' before it: increment `insertionsNeeded++`.
 *
 * 3. Final Reconciliation:
 *    Any remaining unmatched '(' (`openCount`) will need corresponding ')'
 *    inserted at the end.
 *    Total insertions required = `insertionsNeeded + openCount`.
 *
 * Complexity:
 * - Time: O(n) single pass
 * - Space: O(1) auxiliary space (no stack required)
 *
 * ============================================================================
 * DRY RUN (s = "())"):
 * ============================================================================
 * Initial: openCount = 0, insertionsNeeded = 0
 *
 * i = 0: ch = '(' -> openCount = 1, insertionsNeeded = 0
 * i = 1: ch = ')' -> openCount > 0 -> matched! openCount = 0, insertionsNeeded = 0
 * i = 2: ch = ')' -> openCount == 0 -> unmatched close! insertionsNeeded = 1
 *
 * End of traversal:
 * Total required = insertionsNeeded (1) + openCount (0) = 1.
 * Output: 1
 * ============================================================================
 */
public class SolutionBalancedAuditLogs {

    public static int minInsertionsToBalance(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int openCount = 0;
        int insertionsNeeded = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                openCount++;
            } else if (ch == ')') {
                if (openCount > 0) {
                    openCount--;
                } else {
                    insertionsNeeded++;
                }
            }
        }

        return insertionsNeeded + openCount;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String line = bufferedReader.readLine();
        if (line != null) {
            System.out.println(minInsertionsToBalance(line.trim()));
        }

        bufferedReader.close();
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

## 2. Bit Count Sort

**Class:** `SolutionBitCountSort`
**Source:** [`SolutionBitCountSort.java`](SolutionBitCountSort.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 4: Bit Count Sort

Problem Statement:
Given an array of integers, sort the integers in ascending order based on the
number of set bits (1s) in their binary representations.

If two or more integers have the same number of set bits, sort them in ascending
order based on their decimal value.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the size of the array nums.
- Next n lines: Each line contains an integer nums[i].

Constraints:
- 1 <= n <= 10^5
- 1 <= nums[i] <= 10^9

Example:
Input:
  5
  5
  3
  7
  10
  14
Output:
  3
  5
  10
  7
  14

Explanation:
- Binary representations & set bit counts:
    3  -> binary 0011 -> 2 set bits
    5  -> binary 0101 -> 2 set bits
    10 -> binary 1010 -> 2 set bits
    7  -> binary 0111 -> 3 set bits
    14 -> binary 1110 -> 3 set bits
- Sorted primarily by bit count:
    Numbers with 2 set bits: [3, 5, 10] (already in ascending decimal order)
    Numbers with 3 set bits: [7, 14] (already in ascending decimal order)
- Resulting ordered array: [3, 5, 10, 7, 14]

LOGIC & APPROACH:
1. Set Bit Calculation:
   Use Java's built-in `Integer.bitCount(int i)`, which runs in O(1) time
   using hardware-accelerated popcount bitwise arithmetic.

2. Comparator Formulation:
   Define a 2-tier ordering rule:
     Tier 1: Compare bit count of a vs bit count of b:
             `Integer.compare(Integer.bitCount(a), Integer.bitCount(b))`
     Tier 2: If bit counts are identical, tiebreak using natural decimal order:
             `Integer.compare(a, b)`

3. Sorting Mechanism:
   Sort using `Collections.sort()` (TimSort implementation).

Complexity:
- Time: O(n log n) comparisons, each taking O(1) time.
- Space: O(n) to store and re-order elements.

DRY RUN (nums = [5, 3, 7, 10, 14]):
Computed Metadata:
- num = 5  -> bitCount = 2
- num = 3  -> bitCount = 2
- num = 7  -> bitCount = 3
- num = 10 -> bitCount = 2
- num = 14 -> bitCount = 3

Comparator Comparisons:
- Compare 5 and 3: same bits (2 == 2), 3 < 5 -> [3, 5]
- Compare 10 and 5: same bits (2 == 2), 5 < 10 -> [3, 5, 10]
- Compare 7 and 10: bits(7)=3 > bits(10)=2 -> 10 precedes 7 -> [3, 5, 10, 7]
- Compare 14 and 7: same bits (3 == 3), 7 < 14 -> [3, 5, 10, 7, 14]

Final Ordered List: [3, 5, 10, 7, 14]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [5, 3, 7, 10, 14]):
Computed Metadata:
- num = 5  -> bitCount = 2
- num = 3  -> bitCount = 2
- num = 7  -> bitCount = 3
- num = 10 -> bitCount = 2
- num = 14 -> bitCount = 3

Comparator Comparisons:
- Compare 5 and 3: same bits (2 == 2), 3 < 5 -> [3, 5]
- Compare 10 and 5: same bits (2 == 2), 5 < 10 -> [3, 5, 10]
- Compare 7 and 10: bits(7)=3 > bits(10)=2 -> 10 precedes 7 -> [3, 5, 10, 7]
- Compare 14 and 7: same bits (3 == 3), 7 < 14 -> [3, 5, 10, 7, 14]

Final Ordered List: [3, 5, 10, 7, 14]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n log n) comparisons, each taking O(1) time. |
| Space: O(n) to store and re-order elements. |

### Exact solution code

<details>
<summary>Open `SolutionBitCountSort.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION 4: Bit Count Sort
 * ============================================================================
 *
 * Problem Statement:
 * Given an array of integers, sort the integers in ascending order based on the
 * number of set bits (1s) in their binary representations.
 *
 * If two or more integers have the same number of set bits, sort them in ascending
 * order based on their decimal value.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the size of the array nums.
 * - Next n lines: Each line contains an integer nums[i].
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 1 <= nums[i] <= 10^9
 *
 * Example:
 * Input:
 *   5
 *   5
 *   3
 *   7
 *   10
 *   14
 * Output:
 *   3
 *   5
 *   10
 *   7
 *   14
 *
 * Explanation:
 * - Binary representations & set bit counts:
 *     3  -> binary 0011 -> 2 set bits
 *     5  -> binary 0101 -> 2 set bits
 *     10 -> binary 1010 -> 2 set bits
 *     7  -> binary 0111 -> 3 set bits
 *     14 -> binary 1110 -> 3 set bits
 * - Sorted primarily by bit count:
 *     Numbers with 2 set bits: [3, 5, 10] (already in ascending decimal order)
 *     Numbers with 3 set bits: [7, 14] (already in ascending decimal order)
 * - Resulting ordered array: [3, 5, 10, 7, 14]
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Set Bit Calculation:
 *    Use Java's built-in `Integer.bitCount(int i)`, which runs in O(1) time
 *    using hardware-accelerated popcount bitwise arithmetic.
 *
 * 2. Comparator Formulation:
 *    Define a 2-tier ordering rule:
 *      Tier 1: Compare bit count of a vs bit count of b:
 *              `Integer.compare(Integer.bitCount(a), Integer.bitCount(b))`
 *      Tier 2: If bit counts are identical, tiebreak using natural decimal order:
 *              `Integer.compare(a, b)`
 *
 * 3. Sorting Mechanism:
 *    Sort using `Collections.sort()` (TimSort implementation).
 *
 * Complexity:
 * - Time: O(n log n) comparisons, each taking O(1) time.
 * - Space: O(n) to store and re-order elements.
 *
 * ============================================================================
 * DRY RUN (nums = [5, 3, 7, 10, 14]):
 * ============================================================================
 * Computed Metadata:
 * - num = 5  -> bitCount = 2
 * - num = 3  -> bitCount = 2
 * - num = 7  -> bitCount = 3
 * - num = 10 -> bitCount = 2
 * - num = 14 -> bitCount = 3
 *
 * Comparator Comparisons:
 * - Compare 5 and 3: same bits (2 == 2), 3 < 5 -> [3, 5]
 * - Compare 10 and 5: same bits (2 == 2), 5 < 10 -> [3, 5, 10]
 * - Compare 7 and 10: bits(7)=3 > bits(10)=2 -> 10 precedes 7 -> [3, 5, 10, 7]
 * - Compare 14 and 7: same bits (3 == 3), 7 < 14 -> [3, 5, 10, 7, 14]
 *
 * Final Ordered List: [3, 5, 10, 7, 14]
 * ============================================================================
 */
public class SolutionBitCountSort {

    public static List<Integer> sortByBitCount(List<Integer> nums) {
        if (nums == null || nums.size() <= 1) {
            return nums;
        }

        Collections.sort(nums, (a, b) -> {
            int countA = Integer.bitCount(a);
            int countB = Integer.bitCount(b);

            if (countA != countB) {
                return Integer.compare(countA, countB);
            }
            return Integer.compare(a, b);
        });

        return nums;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        List<Integer> result = sortByBitCount(nums);
        for (int val : result) {
            System.out.println(val);
        }

        bufferedReader.close();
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

## 3. Break a Palindrome

**Class:** `SolutionBreakPalindrome`
**Source:** [`SolutionBreakPalindrome.java`](SolutionBreakPalindrome.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 2: Break a Palindrome

Problem Statement:
Given a palindromic string of lowercase English letters, replace exactly ONE
character with any lowercase English letter such that the resulting string:
  1. Is NOT a palindrome.
  2. Is lexicographically as small as possible.

If it is impossible to satisfy these conditions (e.g., single-character string),
return the string "IMPOSSIBLE".

Input Format for Custom Testing:
- Line 1: A string palindromeStr.

Constraints:
- 1 <= palindromeStr.length() <= 10^5
- palindromeStr consists only of lowercase English letters and is guaranteed
  to be a palindrome initially.

Example 1:
Input:
  abccba
Output:
  aaccba

Example 2:
Input:
  a
Output:
  IMPOSSIBLE

Example 3:
Input:
  aba
Output:
  abb

LOGIC & APPROACH (Greedy Replacement):
1. Corner Case:
   - Any string of length <= 1 cannot break palindromic symmetry by changing
     one character (it remains length 1, trivially a palindrome). Return "IMPOSSIBLE".

2. Lexicographically Smallest Goal:
   - Changing the earliest possible non-'a' character in the first half (0 to n/2 - 1)
     to 'a' guarantees the smallest lexicographical outcome.
   - Note: Never modify the middle element of an odd-length string (e.g., 'b' in "aba").
     Replacing the middle element from 'b' to 'a' leaves the string as "aaa",
     which is STILL a palindrome!

3. All 'a's in the first half (e.g., "aaaa" or "aabaa"):
   - If all characters in the first half are already 'a', the only way to make it
     non-palindromic with minimal lexicographical penalty is to change the very
     last character to 'b'.

Complexity:
- Time: O(n)
- Space: O(n) to construct the result character array.

DRY RUN (palindromeStr = "aba"):
n = 3, n / 2 = 1.
Loop index i = 0:
- chars[0] is 'a'. It is already 'a', continue.
Loop terminates.
Fallback: change last character (chars[2]) to 'b'.
Result: "abb".
"abb" is not a palindrome and is lexicographically minimal.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "IMPOSSIBLE"

index : 0 1 2 3 4 5 6 7 8 9
value : I M P O S S I B L E
```

#### Actual state trace from the source

```text
DRY RUN (palindromeStr = "aba"):
n = 3, n / 2 = 1.
Loop index i = 0:
- chars[0] is 'a'. It is already 'a', continue.
Loop terminates.
Fallback: change last character (chars[2]) to 'b'.
Result: "abb".
"abb" is not a palindrome and is lexicographically minimal.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) |
| Space: O(n) to construct the result character array. |

### Exact solution code

<details>
<summary>Open `SolutionBreakPalindrome.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * ============================================================================
 * HACKERRANK QUESTION 2: Break a Palindrome
 * ============================================================================
 *
 * Problem Statement:
 * Given a palindromic string of lowercase English letters, replace exactly ONE
 * character with any lowercase English letter such that the resulting string:
 *   1. Is NOT a palindrome.
 *   2. Is lexicographically as small as possible.
 *
 * If it is impossible to satisfy these conditions (e.g., single-character string),
 * return the string "IMPOSSIBLE".
 *
 * Input Format for Custom Testing:
 * - Line 1: A string palindromeStr.
 *
 * Constraints:
 * - 1 <= palindromeStr.length() <= 10^5
 * - palindromeStr consists only of lowercase English letters and is guaranteed
 *   to be a palindrome initially.
 *
 * Example 1:
 * Input:
 *   abccba
 * Output:
 *   aaccba
 *
 * Example 2:
 * Input:
 *   a
 * Output:
 *   IMPOSSIBLE
 *
 * Example 3:
 * Input:
 *   aba
 * Output:
 *   abb
 *
 * ============================================================================
 * LOGIC & APPROACH (Greedy Replacement):
 * ============================================================================
 * 1. Corner Case:
 *    - Any string of length <= 1 cannot break palindromic symmetry by changing
 *      one character (it remains length 1, trivially a palindrome). Return "IMPOSSIBLE".
 *
 * 2. Lexicographically Smallest Goal:
 *    - Changing the earliest possible non-'a' character in the first half (0 to n/2 - 1)
 *      to 'a' guarantees the smallest lexicographical outcome.
 *    - Note: Never modify the middle element of an odd-length string (e.g., 'b' in "aba").
 *      Replacing the middle element from 'b' to 'a' leaves the string as "aaa",
 *      which is STILL a palindrome!
 *
 * 3. All 'a's in the first half (e.g., "aaaa" or "aabaa"):
 *    - If all characters in the first half are already 'a', the only way to make it
 *      non-palindromic with minimal lexicographical penalty is to change the very
 *      last character to 'b'.
 *
 * Complexity:
 * - Time: O(n)
 * - Space: O(n) to construct the result character array.
 *
 * ============================================================================
 * DRY RUN (palindromeStr = "aba"):
 * ============================================================================
 * n = 3, n / 2 = 1.
 * Loop index i = 0:
 * - chars[0] is 'a'. It is already 'a', continue.
 * Loop terminates.
 * Fallback: change last character (chars[2]) to 'b'.
 * Result: "abb".
 * "abb" is not a palindrome and is lexicographically minimal.
 * ============================================================================
 */
public class SolutionBreakPalindrome {

    public static String breakPalindrome(String palindromeStr) {
        if (palindromeStr == null || palindromeStr.length() <= 1) {
            return "IMPOSSIBLE";
        }

        char[] chars = palindromeStr.toCharArray();
        int n = chars.length;

        for (int i = 0; i < n / 2; i++) {
            if (chars[i] != 'a') {
                chars[i] = 'a';
                return new String(chars);
            }
        }

        chars[n - 1] = 'b';
        return new String(chars);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String line = bufferedReader.readLine();
        if (line != null) {
            System.out.println(breakPalindrome(line.trim()));
        }
        bufferedReader.close();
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

## 4. Character Reprogramming

**Class:** `SolutionCharacterReprogramming`
**Source:** [`SolutionCharacterReprogramming.java`](SolutionCharacterReprogramming.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 1: Character Reprogramming

Problem Statement:
An automated rover on a Cartesian grid moves based on a string of instructions
s containing characters:
  - 'U': move (x, y + 1)
  - 'D': move (x, y - 1)
  - 'L': move (x - 1, y)
  - 'R': move (x + 1, y)

Starting from coordinate (0, 0), the rover executes all moves in order to
reach its destination (destX, destY).

You want to optimize the rover's memory by deleting as many instructions as
possible such that if the remaining instructions are executed in order, the
rover STILL terminates at the exact same final position (destX, destY).

Find the maximum number of instructions that can be deleted.

Input Format for Custom Testing:
- Line 1: String s, denoting the instructions.

Constraints:
- 1 <= s.length() <= 10^5
- s contains only 'U', 'D', 'L', 'R'

Example:
Input:
  URDR
Output:
  2
Explanation:
- Net displacement: U(+1 Y), R(+1 X), D(-1 Y), R(+1 X) -> Final (2, 0).
- Minimum moves to reach (2, 0) from (0, 0) is 2 moves ('R', 'R').
- Deletions allowed = total moves (4) - minimum required (2) = 2.

LOGIC & APPROACH:
1. Count occurrences of each direction: U, D, L, R.
2. Calculate net coordinate displacement from (0, 0):
   - netX = |R - L|
   - netY = |U - D|
3. Any pair of opposing moves ('U' and 'D', or 'L' and 'R') cancel each
   other's contribution to the net displacement.
4. The minimum number of steps strictly required to reach (destX, destY)
   is Manhattan distance = netX + netY.
5. Maximum instructions to remove = total length - (netX + netY).

Complexity:
- Time: O(n) single pass
- Space: O(1) auxiliary space

DRY RUN (s = "URDR"):
Characters:
- 'U' -> count U = 1
- 'R' -> count R = 1
- 'D' -> count D = 1
- 'R' -> count R = 2

Net calculations:
- netY = |1 - 1| = 0
- netX = |2 - 0| = 2
- minMoves = 0 + 2 = 2
- maxDeletions = 4 - 2 = 2

Output: 2
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "URDR"

index : 0 1 2 3
value : U R D R
```

#### Actual state trace from the source

```text
DRY RUN (s = "URDR"):
Characters:
- 'U' -> count U = 1
- 'R' -> count R = 1
- 'D' -> count D = 1
- 'R' -> count R = 2

Net calculations:
- netY = |1 - 1| = 0
- netX = |2 - 0| = 2
- minMoves = 0 + 2 = 2
- maxDeletions = 4 - 2 = 2

Output: 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass |
| Space: O(1) auxiliary space |

### Exact solution code

<details>
<summary>Open `SolutionCharacterReprogramming.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * ============================================================================
 * HACKERRANK QUESTION 1: Character Reprogramming
 * ============================================================================
 *
 * Problem Statement:
 * An automated rover on a Cartesian grid moves based on a string of instructions
 * s containing characters:
 *   - 'U': move (x, y + 1)
 *   - 'D': move (x, y - 1)
 *   - 'L': move (x - 1, y)
 *   - 'R': move (x + 1, y)
 *
 * Starting from coordinate (0, 0), the rover executes all moves in order to
 * reach its destination (destX, destY).
 *
 * You want to optimize the rover's memory by deleting as many instructions as
 * possible such that if the remaining instructions are executed in order, the
 * rover STILL terminates at the exact same final position (destX, destY).
 *
 * Find the maximum number of instructions that can be deleted.
 *
 * Input Format for Custom Testing:
 * - Line 1: String s, denoting the instructions.
 *
 * Constraints:
 * - 1 <= s.length() <= 10^5
 * - s contains only 'U', 'D', 'L', 'R'
 *
 * Example:
 * Input:
 *   URDR
 * Output:
 *   2
 * Explanation:
 * - Net displacement: U(+1 Y), R(+1 X), D(-1 Y), R(+1 X) -> Final (2, 0).
 * - Minimum moves to reach (2, 0) from (0, 0) is 2 moves ('R', 'R').
 * - Deletions allowed = total moves (4) - minimum required (2) = 2.
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Count occurrences of each direction: U, D, L, R.
 * 2. Calculate net coordinate displacement from (0, 0):
 *    - netX = |R - L|
 *    - netY = |U - D|
 * 3. Any pair of opposing moves ('U' and 'D', or 'L' and 'R') cancel each
 *    other's contribution to the net displacement.
 * 4. The minimum number of steps strictly required to reach (destX, destY)
 *    is Manhattan distance = netX + netY.
 * 5. Maximum instructions to remove = total length - (netX + netY).
 *
 * Complexity:
 * - Time: O(n) single pass
 * - Space: O(1) auxiliary space
 *
 * ============================================================================
 * DRY RUN (s = "URDR"):
 * ============================================================================
 * Characters:
 * - 'U' -> count U = 1
 * - 'R' -> count R = 1
 * - 'D' -> count D = 1
 * - 'R' -> count R = 2
 *
 * Net calculations:
 * - netY = |1 - 1| = 0
 * - netX = |2 - 0| = 2
 * - minMoves = 0 + 2 = 2
 * - maxDeletions = 4 - 2 = 2
 *
 * Output: 2
 * ============================================================================
 */
public class SolutionCharacterReprogramming {

    public static int getMaxDeletions(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int u = 0, d = 0, l = 0, r = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'U') u++;
            else if (ch == 'D') d++;
            else if (ch == 'L') l++;
            else if (ch == 'R') r++;
        }

        int netX = Math.abs(r - l);
        int netY = Math.abs(u - d);
        int minRequired = netX + netY;

        return s.length() - minRequired;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String s = bufferedReader.readLine();
        if (s != null) {
            System.out.println(getMaxDeletions(s.trim()));
        }
        bufferedReader.close();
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

## 5. Minimum Settlement Denominations

**Class:** `SolutionCoinChange`
**Source:** [`SolutionCoinChange.java`](SolutionCoinChange.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 14: Minimum Settlement Denominations

Problem Statement:
You are given an integer array coins representing cash settlement denominations
and an integer amount representing a target balance to settle.

Return the fewest number of coins that you need to make up that amount.
If that amount of money cannot be made up by any combination of the coins,
return -1.

You may assume that you have an infinite number of each kind of coin.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the number of coin denominations.
- Next n lines: Each line contains coins[i].
- Last line: An integer amount.

Constraints:
- 1 <= coins.length <= 12
- 1 <= coins[i] <= 2^31 - 1
- 0 <= amount <= 10^4

Example 1:
Input:
  3
  1
  2
  5
  11
Output:
  3
Explanation: 11 = 5 + 5 + 1 (3 coins total)

Example 2:
Input:
  1
  2
  3
Output:
  -1

Example 3:
Input:
  1
  1
  0
Output:
  0

LOGIC & APPROACH (Bottom-Up 1D DP):
1. State Definition:
   Let dp[x] = minimum number of coins needed to make amount x.

2. Base Cases:
   - dp[0] = 0 (0 coins required to form 0 amount).
   - dp[1...amount] = infinity (represented as amount + 1, since the maximum
     possible coins is amount using all 1-cent coins).

3. Transitions:
   For each amount x from 1 to target amount:
     For each coin in coins:
       if x - coin >= 0:
         dp[x] = min(dp[x], dp[x - coin] + 1)

4. Result:
   If dp[amount] > amount, the target is unreachable -> return -1.
   Otherwise -> return dp[amount].

Complexity:
- Time: O(amount * n)
- Space: O(amount)

DRY RUN (coins = [1, 2, 5], amount = 6):
Initialize dp array of size 7 with sentinel 7:
dp = [0, 7, 7, 7, 7, 7, 7]

x = 1: coin 1 -> dp[1] = min(7, dp[0] + 1) = 1
x = 2: coin 1 -> dp[2] = min(7, dp[1] + 1) = 2
       coin 2 -> dp[2] = min(2, dp[0] + 1) = 1
x = 3: coin 1 -> dp[3] = min(7, dp[2] + 1) = 2
       coin 2 -> dp[3] = min(2, dp[1] + 1) = 2
x = 4: coin 1 -> dp[4] = min(7, dp[3] + 1) = 3
       coin 2 -> dp[4] = min(3, dp[2] + 1) = 2
x = 5: coin 1 -> dp[5] = min(7, dp[4] + 1) = 3
       coin 2 -> dp[5] = min(3, dp[3] + 1) = 3
       coin 5 -> dp[5] = min(3, dp[0] + 1) = 1
x = 6: coin 1 -> dp[6] = min(7, dp[5] + 1) = 2
       coin 2 -> dp[6] = min(2, dp[4] + 1) = 3 -> 2
       coin 5 -> dp[6] = min(2, dp[1] + 1) = 2

Final dp[6] = 2 (coins: 5 + 1)
Output: 2
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (coins = [1, 2, 5], amount = 6):
Initialize dp array of size 7 with sentinel 7:
dp = [0, 7, 7, 7, 7, 7, 7]

x = 1: coin 1 -> dp[1] = min(7, dp[0] + 1) = 1
x = 2: coin 1 -> dp[2] = min(7, dp[1] + 1) = 2
       coin 2 -> dp[2] = min(2, dp[0] + 1) = 1
x = 3: coin 1 -> dp[3] = min(7, dp[2] + 1) = 2
       coin 2 -> dp[3] = min(2, dp[1] + 1) = 2
x = 4: coin 1 -> dp[4] = min(7, dp[3] + 1) = 3
       coin 2 -> dp[4] = min(3, dp[2] + 1) = 2
x = 5: coin 1 -> dp[5] = min(7, dp[4] + 1) = 3
       coin 2 -> dp[5] = min(3, dp[3] + 1) = 3
       coin 5 -> dp[5] = min(3, dp[0] + 1) = 1
x = 6: coin 1 -> dp[6] = min(7, dp[5] + 1) = 2
       coin 2 -> dp[6] = min(2, dp[4] + 1) = 3 -> 2
       coin 5 -> dp[6] = min(2, dp[1] + 1) = 2

Final dp[6] = 2 (coins: 5 + 1)
Output: 2
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(amount * n) |
| Space: O(amount) |

### Exact solution code

<details>
<summary>Open `SolutionCoinChange.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION 14: Minimum Settlement Denominations
 * ============================================================================
 *
 * Problem Statement:
 * You are given an integer array coins representing cash settlement denominations
 * and an integer amount representing a target balance to settle.
 *
 * Return the fewest number of coins that you need to make up that amount.
 * If that amount of money cannot be made up by any combination of the coins,
 * return -1.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the number of coin denominations.
 * - Next n lines: Each line contains coins[i].
 * - Last line: An integer amount.
 *
 * Constraints:
 * - 1 <= coins.length <= 12
 * - 1 <= coins[i] <= 2^31 - 1
 * - 0 <= amount <= 10^4
 *
 * Example 1:
 * Input:
 *   3
 *   1
 *   2
 *   5
 *   11
 * Output:
 *   3
 * Explanation: 11 = 5 + 5 + 1 (3 coins total)
 *
 * Example 2:
 * Input:
 *   1
 *   2
 *   3
 * Output:
 *   -1
 *
 * Example 3:
 * Input:
 *   1
 *   1
 *   0
 * Output:
 *   0
 *
 * ============================================================================
 * LOGIC & APPROACH (Bottom-Up 1D DP):
 * ============================================================================
 * 1. State Definition:
 *    Let dp[x] = minimum number of coins needed to make amount x.
 *
 * 2. Base Cases:
 *    - dp[0] = 0 (0 coins required to form 0 amount).
 *    - dp[1...amount] = infinity (represented as amount + 1, since the maximum
 *      possible coins is amount using all 1-cent coins).
 *
 * 3. Transitions:
 *    For each amount x from 1 to target amount:
 *      For each coin in coins:
 *        if x - coin >= 0:
 *          dp[x] = min(dp[x], dp[x - coin] + 1)
 *
 * 4. Result:
 *    If dp[amount] > amount, the target is unreachable -> return -1.
 *    Otherwise -> return dp[amount].
 *
 * Complexity:
 * - Time: O(amount * n)
 * - Space: O(amount)
 *
 * ============================================================================
 * DRY RUN (coins = [1, 2, 5], amount = 6):
 * ============================================================================
 * Initialize dp array of size 7 with sentinel 7:
 * dp = [0, 7, 7, 7, 7, 7, 7]
 *
 * x = 1: coin 1 -> dp[1] = min(7, dp[0] + 1) = 1
 * x = 2: coin 1 -> dp[2] = min(7, dp[1] + 1) = 2
 *        coin 2 -> dp[2] = min(2, dp[0] + 1) = 1
 * x = 3: coin 1 -> dp[3] = min(7, dp[2] + 1) = 2
 *        coin 2 -> dp[3] = min(2, dp[1] + 1) = 2
 * x = 4: coin 1 -> dp[4] = min(7, dp[3] + 1) = 3
 *        coin 2 -> dp[4] = min(3, dp[2] + 1) = 2
 * x = 5: coin 1 -> dp[5] = min(7, dp[4] + 1) = 3
 *        coin 2 -> dp[5] = min(3, dp[3] + 1) = 3
 *        coin 5 -> dp[5] = min(3, dp[0] + 1) = 1
 * x = 6: coin 1 -> dp[6] = min(7, dp[5] + 1) = 2
 *        coin 2 -> dp[6] = min(2, dp[4] + 1) = 3 -> 2
 *        coin 5 -> dp[6] = min(2, dp[1] + 1) = 2
 *
 * Final dp[6] = 2 (coins: 5 + 1)
 * Output: 2
 * ============================================================================
 */
public class SolutionCoinChange {

    public static int coinChange(List<Integer> coins, int amount) {
        if (amount < 0) {
            return -1;
        }
        if (amount == 0) {
            return 0;
        }

        int maxSentinel = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, maxSentinel);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i >= coin && dp[i - coin] != maxSentinel) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> coins = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            coins.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int amount = Integer.parseInt(bufferedReader.readLine().trim());

        int result = coinChange(coins, amount);
        System.out.println(result);

        bufferedReader.close();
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

## 6. Consecutive Character Replacement

**Class:** `SolutionConsecutiveReplacements`
**Source:** [`SolutionConsecutiveReplacements.java`](SolutionConsecutiveReplacements.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 3: Consecutive Character Replacement

Problem Statement:
Given a string s containing lowercase English letters, determine the minimum
number of character replacements required such that no two adjacent characters
in the string are identical.

You may replace any character with any lowercase English letter.

Input Format for Custom Testing:
- Line 1: String s

Constraints:
- 1 <= s.length() <= 10^5
- s contains only lowercase English letters.

Example:
Input:
  baaabbb
Output:
  2
Explanation:
- Streak of 'a's: "aaa" has length 3 -> floor(3 / 2) = 1 replacement (e.g. "aba").
- Streak of 'b's: "bbb" has length 3 -> floor(3 / 2) = 1 replacement (e.g. "bab").
- Total replacements = 1 + 1 = 2.

LOGIC & APPROACH (Run-Length Grouping):
1. Group consecutive identical characters into runs of length L.
2. To eliminate all adjacent duplicates within a block of identical characters
   of length L, the minimum replacements needed is Math.floor(L / 2).
   - Length 2 ("aa") -> 1 replacement ("ax")
   - Length 3 ("aaa") -> 1 replacement ("axa")
   - Length 4 ("aaaa") -> 2 replacements ("axax")
   - Length 5 ("aaaaa") -> 2 replacements ("axaxa")
3. Because the alphabet contains 26 characters, you can always pick an
   intermediate replacement character distinct from both left and right neighbors.
4. Sum L / 2 across all distinct runs.

Complexity:
- Time: O(n) single pass
- Space: O(1) auxiliary space

DRY RUN (s = "baaabbb"):
i=0: 'b' -> runLength=1. i advances to 1.
i=1: 'a' -> matches i=2 ('a'), i=3 ('a'). runLength=3.
     replacements += 3 / 2 = 1.
i=4: 'b' -> matches i=5 ('b'), i=6 ('b'). runLength=3.
     replacements += 3 / 2 = 1.
Total replacements = 2.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "baaabbb"

index : 0 1 2 3 4 5 6
value : b a a a b b b
```

#### Actual state trace from the source

```text
DRY RUN (s = "baaabbb"):
i=0: 'b' -> runLength=1. i advances to 1.
i=1: 'a' -> matches i=2 ('a'), i=3 ('a'). runLength=3.
     replacements += 3 / 2 = 1.
i=4: 'b' -> matches i=5 ('b'), i=6 ('b'). runLength=3.
     replacements += 3 / 2 = 1.
Total replacements = 2.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass |
| Space: O(1) auxiliary space |

### Exact solution code

<details>
<summary>Open `SolutionConsecutiveReplacements.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * ============================================================================
 * HACKERRANK QUESTION 3: Consecutive Character Replacement
 * ============================================================================
 *
 * Problem Statement:
 * Given a string s containing lowercase English letters, determine the minimum
 * number of character replacements required such that no two adjacent characters
 * in the string are identical.
 *
 * You may replace any character with any lowercase English letter.
 *
 * Input Format for Custom Testing:
 * - Line 1: String s
 *
 * Constraints:
 * - 1 <= s.length() <= 10^5
 * - s contains only lowercase English letters.
 *
 * Example:
 * Input:
 *   baaabbb
 * Output:
 *   2
 * Explanation:
 * - Streak of 'a's: "aaa" has length 3 -> floor(3 / 2) = 1 replacement (e.g. "aba").
 * - Streak of 'b's: "bbb" has length 3 -> floor(3 / 2) = 1 replacement (e.g. "bab").
 * - Total replacements = 1 + 1 = 2.
 *
 * ============================================================================
 * LOGIC & APPROACH (Run-Length Grouping):
 * ============================================================================
 * 1. Group consecutive identical characters into runs of length L.
 * 2. To eliminate all adjacent duplicates within a block of identical characters
 *    of length L, the minimum replacements needed is Math.floor(L / 2).
 *    - Length 2 ("aa") -> 1 replacement ("ax")
 *    - Length 3 ("aaa") -> 1 replacement ("axa")
 *    - Length 4 ("aaaa") -> 2 replacements ("axax")
 *    - Length 5 ("aaaaa") -> 2 replacements ("axaxa")
 * 3. Because the alphabet contains 26 characters, you can always pick an
 *    intermediate replacement character distinct from both left and right neighbors.
 * 4. Sum L / 2 across all distinct runs.
 *
 * Complexity:
 * - Time: O(n) single pass
 * - Space: O(1) auxiliary space
 *
 * ============================================================================
 * DRY RUN (s = "baaabbb"):
 * ============================================================================
 * i=0: 'b' -> runLength=1. i advances to 1.
 * i=1: 'a' -> matches i=2 ('a'), i=3 ('a'). runLength=3.
 *      replacements += 3 / 2 = 1.
 * i=4: 'b' -> matches i=5 ('b'), i=6 ('b'). runLength=3.
 *      replacements += 3 / 2 = 1.
 * Total replacements = 2.
 * ============================================================================
 */
public class SolutionConsecutiveReplacements {

    public static int minReplacements(String s) {
        if (s == null || s.length() <= 1) {
            return 0;
        }

        int replacements = 0;
        int i = 0;
        int n = s.length();

        while (i < n) {
            int runLength = 1;
            while (i + 1 < n && s.charAt(i) == s.charAt(i + 1)) {
                runLength++;
                i++;
            }
            replacements += (runLength / 2);
            i++;
        }

        return replacements;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String line = bufferedReader.readLine();
        if (line != null) {
            System.out.println(minReplacements(line.trim()));
        }
        bufferedReader.close();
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

## 7. Longest Unique Token Sequence

**Class:** `SolutionLongestUniqueSubstring`
**Source:** [`SolutionLongestUniqueSubstring.java`](SolutionLongestUniqueSubstring.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 13: Longest Unique Token Sequence

Problem Statement:
A security authorization gateway inspects incoming payload signatures encoded
as a string s. To prevent duplicate token injection, find the length of the
longest substring that contains no repeating characters.

Input Format for Custom Testing:
- Line 1: String s.

Constraints:
- 0 <= s.length() <= 10^5
- s consists of English letters, digits, symbols, and spaces (ASCII range 0 to 127).

Example 1:
Input:
  abcabcbb
Output:
  3
Explanation: The answer is "abc", with the length of 3.

Example 2:
Input:
  bbbbb
Output:
  1
Explanation: The answer is "b", with the length of 1.

Example 3:
Input:
  pwwkew
Output:
  3
Explanation: The answer is "wke", with the length of 3. Notice "pwke" is a subsequence, not a substring.

LOGIC & APPROACH (Optimized Sliding Window with Direct Address Array):
1. Data Structure:
   Since input characters fall within standard ASCII (0 to 127), use an
   integer array `lastSeen` of size 128 initialized to -1. This avoids
   HashMap hashing and boxing overhead.

2. Sliding Window:
   - Maintain a left pointer `left = 0`.
   - Expand the right pointer `right` from 0 to n - 1.
   - When encountering character c = s.charAt(right):
       If c was previously seen at index `lastSeen[c]` and `lastSeen[c] >= left`,
       a duplicate exists within the active window. Jump `left` forward to:
           left = lastSeen[c] + 1
   - Update `lastSeen[c] = right`.
   - Record the window size: `maxLength = max(maxLength, right - left + 1)`.

Complexity:
- Time: O(n) single pass, each character visited once.
- Space: O(1) auxiliary space (fixed array of size 128).

DRY RUN (s = "pwwkew"):
Initial: left = 0, maxLength = 0, lastSeen[*] = -1

right = 0, ch = 'p': lastSeen['p'] = -1 -> left remains 0.
                     lastSeen['p'] = 0, window = [0..0] ("p"), max = 1
right = 1, ch = 'w': lastSeen['w'] = -1 -> left remains 0.
                     lastSeen['w'] = 1, window = [0..1] ("pw"), max = 2
right = 2, ch = 'w': lastSeen['w'] = 1 >= left(0) -> Duplicate!
                     left = lastSeen['w'] + 1 = 2
                     lastSeen['w'] = 2, window = [2..2] ("w"), max = 2
right = 3, ch = 'k': lastSeen['k'] = -1 -> left remains 2.
                     lastSeen['k'] = 3, window = [2..3] ("wk"), max = 2
right = 4, ch = 'e': lastSeen['e'] = -1 -> left remains 2.
                     lastSeen['e'] = 4, window = [2..4] ("wke"), max = 3
right = 5, ch = 'w': lastSeen['w'] = 2 >= left(2) -> Duplicate!
                     left = lastSeen['w'] + 1 = 3
                     lastSeen['w'] = 5, window = [3..5] ("kew"), max = 3

Final Result: 3
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "pwwkew"

index : 0 1 2 3 4 5
value : p w w k e w
```

#### Actual state trace from the source

```text
DRY RUN (s = "pwwkew"):
Initial: left = 0, maxLength = 0, lastSeen[*] = -1

right = 0, ch = 'p': lastSeen['p'] = -1 -> left remains 0.
                     lastSeen['p'] = 0, window = [0..0] ("p"), max = 1
right = 1, ch = 'w': lastSeen['w'] = -1 -> left remains 0.
                     lastSeen['w'] = 1, window = [0..1] ("pw"), max = 2
right = 2, ch = 'w': lastSeen['w'] = 1 >= left(0) -> Duplicate!
                     left = lastSeen['w'] + 1 = 2
                     lastSeen['w'] = 2, window = [2..2] ("w"), max = 2
right = 3, ch = 'k': lastSeen['k'] = -1 -> left remains 2.
                     lastSeen['k'] = 3, window = [2..3] ("wk"), max = 2
right = 4, ch = 'e': lastSeen['e'] = -1 -> left remains 2.
                     lastSeen['e'] = 4, window = [2..4] ("wke"), max = 3
right = 5, ch = 'w': lastSeen['w'] = 2 >= left(2) -> Duplicate!
                     left = lastSeen['w'] + 1 = 3
                     lastSeen['w'] = 5, window = [3..5] ("kew"), max = 3

Final Result: 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass, each character visited once. |
| Space: O(1) auxiliary space (fixed array of size 128). |

### Exact solution code

<details>
<summary>Open `SolutionLongestUniqueSubstring.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Arrays;

/**
 * ============================================================================
 * HACKERRANK QUESTION 13: Longest Unique Token Sequence
 * ============================================================================
 *
 * Problem Statement:
 * A security authorization gateway inspects incoming payload signatures encoded
 * as a string s. To prevent duplicate token injection, find the length of the
 * longest substring that contains no repeating characters.
 *
 * Input Format for Custom Testing:
 * - Line 1: String s.
 *
 * Constraints:
 * - 0 <= s.length() <= 10^5
 * - s consists of English letters, digits, symbols, and spaces (ASCII range 0 to 127).
 *
 * Example 1:
 * Input:
 *   abcabcbb
 * Output:
 *   3
 * Explanation: The answer is "abc", with the length of 3.
 *
 * Example 2:
 * Input:
 *   bbbbb
 * Output:
 *   1
 * Explanation: The answer is "b", with the length of 1.
 *
 * Example 3:
 * Input:
 *   pwwkew
 * Output:
 *   3
 * Explanation: The answer is "wke", with the length of 3. Notice "pwke" is a subsequence, not a substring.
 *
 * ============================================================================
 * LOGIC & APPROACH (Optimized Sliding Window with Direct Address Array):
 * ============================================================================
 * 1. Data Structure:
 *    Since input characters fall within standard ASCII (0 to 127), use an
 *    integer array `lastSeen` of size 128 initialized to -1. This avoids
 *    HashMap hashing and boxing overhead.
 *
 * 2. Sliding Window:
 *    - Maintain a left pointer `left = 0`.
 *    - Expand the right pointer `right` from 0 to n - 1.
 *    - When encountering character c = s.charAt(right):
 *        If c was previously seen at index `lastSeen[c]` and `lastSeen[c] >= left`,
 *        a duplicate exists within the active window. Jump `left` forward to:
 *            left = lastSeen[c] + 1
 *    - Update `lastSeen[c] = right`.
 *    - Record the window size: `maxLength = max(maxLength, right - left + 1)`.
 *
 * Complexity:
 * - Time: O(n) single pass, each character visited once.
 * - Space: O(1) auxiliary space (fixed array of size 128).
 *
 * ============================================================================
 * DRY RUN (s = "pwwkew"):
 * ============================================================================
 * Initial: left = 0, maxLength = 0, lastSeen[*] = -1
 *
 * right = 0, ch = 'p': lastSeen['p'] = -1 -> left remains 0.
 *                      lastSeen['p'] = 0, window = [0..0] ("p"), max = 1
 * right = 1, ch = 'w': lastSeen['w'] = -1 -> left remains 0.
 *                      lastSeen['w'] = 1, window = [0..1] ("pw"), max = 2
 * right = 2, ch = 'w': lastSeen['w'] = 1 >= left(0) -> Duplicate!
 *                      left = lastSeen['w'] + 1 = 2
 *                      lastSeen['w'] = 2, window = [2..2] ("w"), max = 2
 * right = 3, ch = 'k': lastSeen['k'] = -1 -> left remains 2.
 *                      lastSeen['k'] = 3, window = [2..3] ("wk"), max = 2
 * right = 4, ch = 'e': lastSeen['e'] = -1 -> left remains 2.
 *                      lastSeen['e'] = 4, window = [2..4] ("wke"), max = 3
 * right = 5, ch = 'w': lastSeen['w'] = 2 >= left(2) -> Duplicate!
 *                      left = lastSeen['w'] + 1 = 3
 *                      lastSeen['w'] = 5, window = [3..5] ("kew"), max = 3
 *
 * Final Result: 3
 * ============================================================================
 */
public class SolutionLongestUniqueSubstring {

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int[] lastSeen = new int[128];
        Arrays.fill(lastSeen, -1);

        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (lastSeen[ch] >= left) {
                left = lastSeen[ch] + 1;
            }

            lastSeen[ch] = right;
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String line = bufferedReader.readLine();

        if (line == null) {
            System.out.println(0);
        } else {
            System.out.println(lengthOfLongestSubstring(line));
        }

        bufferedReader.close();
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

## 8. High-Throughput LRU Cache

**Class:** `SolutionLRUCache`
**Source:** [`SolutionLRUCache.java`](SolutionLRUCache.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 10: High-Throughput LRU Cache

Problem Statement:
Design a data structure that follows the constraints of a Least Recently
Used (LRU) cache for caching market quotation feeds.

Implement the LRUCache class:
- LRUCache(int capacity): Initialize the LRU cache with positive size capacity.
- int get(int key): Return the value of the key if the key exists, otherwise
  return -1.
- void put(int key, int value): Update the value of the key if the key exists.
  Otherwise, add the key-value pair to the cache. If the number of keys exceeds
  the capacity from this operation, evict the least recently used key.

The functions get and put must each run in O(1) average time complexity.

Input Format for Custom Testing:
- Line 1: An integer capacity.
- Line 2: An integer q, the number of queries.
- Next q lines: A query formatted as:
    - "GET key"
    - "PUT key value"

Constraints:
- 1 <= capacity <= 3000
- 0 <= key <= 10^4
- 0 <= value <= 10^5
- At most 2 * 10^5 calls will be made to get and put.

Example:
Input:
  2
  6
  PUT 1 1
  PUT 2 2
  GET 1
  PUT 3 3
  GET 2
  GET 3
Output:
  1
  -1
  3

LOGIC & APPROACH:
1. Data Structure Choice:
   - A standard HashMap provides O(1) key-to-node lookup.
   - A custom Doubly Linked List with dummy `head` and `tail` nodes provides
     O(1) insertion, deletion, and relocation without shifting elements.

2. Recency Invariant:
   - Most recently used node sits immediately after dummy `head`.
   - Least recently used node sits immediately before dummy `tail`.

3. Operations:
   - get(key):
       If key not found -> return -1.
       If found -> detach node, insert at head (mark active), return value.
   - put(key, value):
       If key exists -> update value, move to head.
       If new key:
         If size == capacity -> remove tail.prev from map and linked list.
         Create newNode, put in map, attach at head.

Complexity:
- Time: O(1) for both get and put operations.
- Space: O(capacity) to store nodes and hash entries.

DRY RUN (Capacity = 2):
PUT 1 1 -> Cache: [1:1]
PUT 2 2 -> Cache: [2:2, 1:1] (size = 2)
GET 1   -> Found! Move 1 to head -> Cache: [1:1, 2:2] -> Returns 1
PUT 3 3 -> Capacity full! Evict tail.prev (2:2).
           Insert 3:3 at head -> Cache: [3:3, 1:1]
GET 2   -> Not found in map -> Returns -1
GET 3   -> Found! Move 3 to head -> Cache: [3:3, 1:1] -> Returns 3
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "GET key"

index : 0 1 2 3 4 5 6
value : G E T _ k e y
```

#### Actual state trace from the source

```text
DRY RUN (Capacity = 2):
PUT 1 1 -> Cache: [1:1]
PUT 2 2 -> Cache: [2:2, 1:1] (size = 2)
GET 1   -> Found! Move 1 to head -> Cache: [1:1, 2:2] -> Returns 1
PUT 3 3 -> Capacity full! Evict tail.prev (2:2).
           Insert 3:3 at head -> Cache: [3:3, 1:1]
GET 2   -> Not found in map -> Returns -1
GET 3   -> Found! Move 3 to head -> Cache: [3:3, 1:1] -> Returns 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| The functions get and put must each run in O(1) average time complexity. |
| Complexity: |
| Time: O(1) for both get and put operations. |
| Space: O(capacity) to store nodes and hash entries. |

### Exact solution code

<details>
<summary>Open `SolutionLRUCache.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================================
 * HACKERRANK QUESTION 10: High-Throughput LRU Cache
 * ============================================================================
 *
 * Problem Statement:
 * Design a data structure that follows the constraints of a Least Recently
 * Used (LRU) cache for caching market quotation feeds.
 *
 * Implement the LRUCache class:
 * - LRUCache(int capacity): Initialize the LRU cache with positive size capacity.
 * - int get(int key): Return the value of the key if the key exists, otherwise
 *   return -1.
 * - void put(int key, int value): Update the value of the key if the key exists.
 *   Otherwise, add the key-value pair to the cache. If the number of keys exceeds
 *   the capacity from this operation, evict the least recently used key.
 *
 * The functions get and put must each run in O(1) average time complexity.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer capacity.
 * - Line 2: An integer q, the number of queries.
 * - Next q lines: A query formatted as:
 *     - "GET key"
 *     - "PUT key value"
 *
 * Constraints:
 * - 1 <= capacity <= 3000
 * - 0 <= key <= 10^4
 * - 0 <= value <= 10^5
 * - At most 2 * 10^5 calls will be made to get and put.
 *
 * Example:
 * Input:
 *   2
 *   6
 *   PUT 1 1
 *   PUT 2 2
 *   GET 1
 *   PUT 3 3
 *   GET 2
 *   GET 3
 * Output:
 *   1
 *   -1
 *   3
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Data Structure Choice:
 *    - A standard HashMap provides O(1) key-to-node lookup.
 *    - A custom Doubly Linked List with dummy `head` and `tail` nodes provides
 *      O(1) insertion, deletion, and relocation without shifting elements.
 *
 * 2. Recency Invariant:
 *    - Most recently used node sits immediately after dummy `head`.
 *    - Least recently used node sits immediately before dummy `tail`.
 *
 * 3. Operations:
 *    - get(key):
 *        If key not found -> return -1.
 *        If found -> detach node, insert at head (mark active), return value.
 *    - put(key, value):
 *        If key exists -> update value, move to head.
 *        If new key:
 *          If size == capacity -> remove tail.prev from map and linked list.
 *          Create newNode, put in map, attach at head.
 *
 * Complexity:
 * - Time: O(1) for both get and put operations.
 * - Space: O(capacity) to store nodes and hash entries.
 *
 * ============================================================================
 * DRY RUN (Capacity = 2):
 * ============================================================================
 * PUT 1 1 -> Cache: [1:1]
 * PUT 2 2 -> Cache: [2:2, 1:1] (size = 2)
 * GET 1   -> Found! Move 1 to head -> Cache: [1:1, 2:2] -> Returns 1
 * PUT 3 3 -> Capacity full! Evict tail.prev (2:2).
 *            Insert 3:3 at head -> Cache: [3:3, 1:1]
 * GET 2   -> Not found in map -> Returns -1
 * GET 3   -> Found! Move 3 to head -> Cache: [3:3, 1:1] -> Returns 3
 * ============================================================================
 */
public class SolutionLRUCache {

    static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head;
    private final Node tail;

    public SolutionLRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    private void addFirst(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void moveToHead(Node node) {
        removeNode(node);
        addFirst(node);
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            moveToHead(node);
            return;
        }

        if (map.size() >= capacity) {
            Node lru = tail.prev;
            removeNode(lru);
            map.remove(lru.key);
        }

        Node newNode = new Node(key, value);
        map.put(key, newNode);
        addFirst(newNode);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String capLine = bufferedReader.readLine();
        if (capLine == null || capLine.trim().isEmpty()) {
            return;
        }

        int capacity = Integer.parseInt(capLine.trim());
        SolutionLRUCache cache = new SolutionLRUCache(capacity);

        int q = Integer.parseInt(bufferedReader.readLine().trim());
        for (int i = 0; i < q; i++) {
            String[] tokens = bufferedReader.readLine().trim().split("\\s+");
            if (tokens[0].equalsIgnoreCase("GET")) {
                int key = Integer.parseInt(tokens[1]);
                System.out.println(cache.get(key));
            } else if (tokens[0].equalsIgnoreCase("PUT")) {
                int key = Integer.parseInt(tokens[1]);
                int val = Integer.parseInt(tokens[2]);
                cache.put(key, val);
            }
        }

        bufferedReader.close();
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

## 9. Maximize Array Value After Prefix Redistribution

**Class:** `SolutionMaximizeArrayValue`
**Source:** [`SolutionMaximizeArrayValue.java`](SolutionMaximizeArrayValue.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 7: Maximize Array Value After Prefix Redistribution

Problem Statement:
You are given a 0-indexed integer array nums of length n.

In one operation, you must:
1. Choose an integer i such that 1 <= i < n and nums[i] > 0.
2. Decrease nums[i] by 1.
3. Increase nums[i - 1] by 1.

You can perform this operation any number of times.

Return the minimum possible maximum integer in nums after performing any
number of operations.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the length of nums.
- Next n lines: Each line contains an integer nums[i].

Constraints:
- 2 <= n <= 10^5
- 0 <= nums[i] <= 10^9

Example:
Input:
  4
  3
  7
  1
  6
Output:
  5

Explanation:
- One optimal sequence of operations:
  1. Choose i = 1, decrease nums[1] and increase nums[0]: [4, 6, 1, 6]
  2. Choose i = 1, decrease nums[1] and increase nums[0]: [5, 5, 1, 6]
  3. Choose i = 3, decrease nums[3] and increase nums[2]: [5, 5, 2, 5]
- The maximum element is now 5. It cannot be reduced further.

LOGIC & APPROACH:
1. Monotonicity:
   Notice operations can only move values to the left (from i to i - 1), never
   to the right. If it is possible to achieve a maximum value M, it is also
   possible to achieve any target > M. This monotonic property enables
   Binary Search on the Answer.

2. Verification Function (canAchieve(target)):
   Iterate from right to left (index n - 1 down to 1):
   - If nums[i] + excess > target, the spillover must be pushed to index i - 1:
       excess = (nums[i] + excess) - target
   - Else, excess is absorbed, so excess = 0.
   - Finally, check if (nums[0] + excess) <= target.

3. Search Space:
   - low = 0
   - high = max(nums[i])

Complexity:
- Time: O(n * log(max_val))
- Space: O(1) auxiliary space

DRY RUN (nums = [3, 7, 1, 6], Target = 5):
i = 3: val = 6 | excess = 0 -> total = 6. 6 > 5 -> push excess = 1 to i = 2.
i = 2: val = 1 | excess = 1 -> total = 2. 2 <= 5 -> excess absorbed (excess = 0).
i = 1: val = 7 | excess = 0 -> total = 7. 7 > 5 -> push excess = 2 to i = 0.
i = 0: val = 3 | excess = 2 -> total = 5. 5 <= 5 -> Valid!

Result for target 5: feasible.
Binary search converges to 5.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [3, 7, 1, 6], Target = 5):
i = 3: val = 6 | excess = 0 -> total = 6. 6 > 5 -> push excess = 1 to i = 2.
i = 2: val = 1 | excess = 1 -> total = 2. 2 <= 5 -> excess absorbed (excess = 0).
i = 1: val = 7 | excess = 0 -> total = 7. 7 > 5 -> push excess = 2 to i = 0.
i = 0: val = 3 | excess = 2 -> total = 5. 5 <= 5 -> Valid!

Result for target 5: feasible.
Binary search converges to 5.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 3. Search Space: |
| Complexity: |
| Time: O(n * log(max_val)) |
| Space: O(1) auxiliary space |

### Exact solution code

<details>
<summary>Open `SolutionMaximizeArrayValue.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION 7: Maximize Array Value After Prefix Redistribution
 * ============================================================================
 *
 * Problem Statement:
 * You are given a 0-indexed integer array nums of length n.
 *
 * In one operation, you must:
 * 1. Choose an integer i such that 1 <= i < n and nums[i] > 0.
 * 2. Decrease nums[i] by 1.
 * 3. Increase nums[i - 1] by 1.
 *
 * You can perform this operation any number of times.
 *
 * Return the minimum possible maximum integer in nums after performing any
 * number of operations.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the length of nums.
 * - Next n lines: Each line contains an integer nums[i].
 *
 * Constraints:
 * - 2 <= n <= 10^5
 * - 0 <= nums[i] <= 10^9
 *
 * Example:
 * Input:
 *   4
 *   3
 *   7
 *   1
 *   6
 * Output:
 *   5
 *
 * Explanation:
 * - One optimal sequence of operations:
 *   1. Choose i = 1, decrease nums[1] and increase nums[0]: [4, 6, 1, 6]
 *   2. Choose i = 1, decrease nums[1] and increase nums[0]: [5, 5, 1, 6]
 *   3. Choose i = 3, decrease nums[3] and increase nums[2]: [5, 5, 2, 5]
 * - The maximum element is now 5. It cannot be reduced further.
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Monotonicity:
 *    Notice operations can only move values to the left (from i to i - 1), never
 *    to the right. If it is possible to achieve a maximum value M, it is also
 *    possible to achieve any target > M. This monotonic property enables
 *    Binary Search on the Answer.
 *
 * 2. Verification Function (canAchieve(target)):
 *    Iterate from right to left (index n - 1 down to 1):
 *    - If nums[i] + excess > target, the spillover must be pushed to index i - 1:
 *        excess = (nums[i] + excess) - target
 *    - Else, excess is absorbed, so excess = 0.
 *    - Finally, check if (nums[0] + excess) <= target.
 *
 * 3. Search Space:
 *    - low = 0
 *    - high = max(nums[i])
 *
 * Complexity:
 * - Time: O(n * log(max_val))
 * - Space: O(1) auxiliary space
 *
 * ============================================================================
 * DRY RUN (nums = [3, 7, 1, 6], Target = 5):
 * ============================================================================
 * i = 3: val = 6 | excess = 0 -> total = 6. 6 > 5 -> push excess = 1 to i = 2.
 * i = 2: val = 1 | excess = 1 -> total = 2. 2 <= 5 -> excess absorbed (excess = 0).
 * i = 1: val = 7 | excess = 0 -> total = 7. 7 > 5 -> push excess = 2 to i = 0.
 * i = 0: val = 3 | excess = 2 -> total = 5. 5 <= 5 -> Valid!
 *
 * Result for target 5: feasible.
 * Binary search converges to 5.
 * ============================================================================
 */
public class SolutionMaximizeArrayValue {

    public static int minimizeArrayValue(List<Integer> nums) {
        long low = 0;
        long high = 0;

        for (int num : nums) {
            high = Math.max(high, num);
        }

        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (isPossible(nums, mid)) {
                ans = mid;
                high = mid - 1; // Try to minimize further
            } else {
                low = mid + 1;  // Target mid is too small
            }
        }

        return (int) ans;
    }

    private static boolean isPossible(List<Integer> nums, long target) {
        long excess = 0;
        for (int i = nums.size() - 1; i > 0; i--) {
            long total = nums.get(i) + excess;
            if (total > target) {
                excess = total - target;
            } else {
                excess = 0;
            }
        }
        return (nums.get(0) + excess) <= target;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int result = minimizeArrayValue(nums);
        System.out.println(result);

        bufferedReader.close();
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

## 10. Continuous Median of Financial Trade Stream

**Class:** `SolutionMedianStream`
**Source:** [`SolutionMedianStream.java`](SolutionMedianStream.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 15: Continuous Median of Financial Trade Stream

Problem Statement:
The median is the middle value in an ordered integer list. If the size of the
list is even, there is no single middle value, and the median is the arithmetic
mean of the two middle values.

Design a streaming data structure that receives trade prices one by one and
dynamically computes the running median after each insertion.

Implement the MedianFinder class:
- void addNum(int num): Adds integer num from the data stream.
- double findMedian(): Returns the current median of all elements.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the number of incoming stream elements.
- Next n lines: Each line contains an integer num added to the stream.

Constraints:
- 1 <= n <= 10^5
- -10^5 <= num <= 10^5
- Output each median rounded to one decimal place.

Example:
Input:
  3
  1
  2
  3
Output:
  1.0
  1.5
  2.0
Explanation:
- Stream [1]       -> Median = 1.0
- Stream [1, 2]    -> Median = (1 + 2) / 2.0 = 1.5
- Stream [1, 2, 3] -> Median = 2.0

LOGIC & APPROACH (Dual Heap Balancing):
1. Concept:
   Divide the ordered stream into two halves:
   - Lower Half: stored in a Max-Heap (`maxHeapLower`).
   - Upper Half: stored in a Min-Heap (`minHeapUpper`).

2. Invariants:
   - Every element in maxHeapLower <= every element in minHeapUpper.
   - Size property: maxHeapLower.size() is either equal to minHeapUpper.size(),
     or exactly 1 greater than minHeapUpper.size().

3. Step-by-Step Insertion (addNum):
   - Always offer num into `maxHeapLower`.
   - Move maxHeapLower's largest element into `minHeapUpper` to preserve the
     order invariant.
   - If `minHeapUpper.size() > maxHeapLower.size()`, balance sizes by moving
     minHeapUpper's smallest element back into `maxHeapLower`.

4. Finding Median (findMedian):
   - If maxHeapLower has more elements -> return maxHeapLower.peek().
   - If sizes are equal -> return (maxHeapLower.peek() + minHeapUpper.peek()) / 2.0.

Complexity:
- addNum: O(log n) heap insertions
- findMedian: O(1) top-of-heap peek
- Space: O(n) auxiliary memory

DRY RUN (Stream = [1, 2, 3]):
1. addNum(1):
   - maxHeapLower.offer(1) -> [1]
   - minHeapUpper.offer(maxHeapLower.poll()) -> maxHeap=[], minHeap=[1]
   - minHeap.size() > maxHeap.size() -> balance: maxHeap.offer(minHeap.poll())
   - State: maxHeap=[1], minHeap=[]
   - findMedian() -> maxHeap has 1, minHeap has 0 -> returns 1.0

2. addNum(2):
   - maxHeap.offer(2) -> [2, 1]
   - minHeap.offer(maxHeap.poll()) -> maxHeap=[1], minHeap=[2]
   - Sizes equal -> balance not needed.
   - State: maxHeap=[1], minHeap=[2]
   - findMedian() -> (1 + 2) / 2.0 = 1.5

3. addNum(3):
   - maxHeap.offer(3) -> [3, 1]
   - minHeap.offer(maxHeap.poll()) -> maxHeap=[1], minHeap=[2, 3]
   - minHeap.size() (2) > maxHeap.size() (1) -> balance:
     maxHeap.offer(minHeap.poll()) -> maxHeap=[2, 1], minHeap=[3]
   - State: maxHeap=[2, 1], minHeap=[3]
   - findMedian() -> maxHeap has more elements -> returns 2.0
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (Stream = [1, 2, 3]):
1. addNum(1):
   - maxHeapLower.offer(1) -> [1]
   - minHeapUpper.offer(maxHeapLower.poll()) -> maxHeap=[], minHeap=[1]
   - minHeap.size() > maxHeap.size() -> balance: maxHeap.offer(minHeap.poll())
   - State: maxHeap=[1], minHeap=[]
   - findMedian() -> maxHeap has 1, minHeap has 0 -> returns 1.0

2. addNum(2):
   - maxHeap.offer(2) -> [2, 1]
   - minHeap.offer(maxHeap.poll()) -> maxHeap=[1], minHeap=[2]
   - Sizes equal -> balance not needed.
   - State: maxHeap=[1], minHeap=[2]
   - findMedian() -> (1 + 2) / 2.0 = 1.5

3. addNum(3):
   - maxHeap.offer(3) -> [3, 1]
   - minHeap.offer(maxHeap.poll()) -> maxHeap=[1], minHeap=[2, 3]
   - minHeap.size() (2) > maxHeap.size() (1) -> balance:
     maxHeap.offer(minHeap.poll()) -> maxHeap=[2, 1], minHeap=[3]
   - State: maxHeap=[2, 1], minHeap=[3]
   - findMedian() -> maxHeap has more elements -> returns 2.0
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Space: O(n) auxiliary memory |

### Exact solution code

<details>
<summary>Open `SolutionMedianStream.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/**
 * ============================================================================
 * HACKERRANK QUESTION 15: Continuous Median of Financial Trade Stream
 * ============================================================================
 *
 * Problem Statement:
 * The median is the middle value in an ordered integer list. If the size of the
 * list is even, there is no single middle value, and the median is the arithmetic
 * mean of the two middle values.
 *
 * Design a streaming data structure that receives trade prices one by one and
 * dynamically computes the running median after each insertion.
 *
 * Implement the MedianFinder class:
 * - void addNum(int num): Adds integer num from the data stream.
 * - double findMedian(): Returns the current median of all elements.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the number of incoming stream elements.
 * - Next n lines: Each line contains an integer num added to the stream.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -10^5 <= num <= 10^5
 * - Output each median rounded to one decimal place.
 *
 * Example:
 * Input:
 *   3
 *   1
 *   2
 *   3
 * Output:
 *   1.0
 *   1.5
 *   2.0
 * Explanation:
 * - Stream [1]       -> Median = 1.0
 * - Stream [1, 2]    -> Median = (1 + 2) / 2.0 = 1.5
 * - Stream [1, 2, 3] -> Median = 2.0
 *
 * ============================================================================
 * LOGIC & APPROACH (Dual Heap Balancing):
 * ============================================================================
 * 1. Concept:
 *    Divide the ordered stream into two halves:
 *    - Lower Half: stored in a Max-Heap (`maxHeapLower`).
 *    - Upper Half: stored in a Min-Heap (`minHeapUpper`).
 *
 * 2. Invariants:
 *    - Every element in maxHeapLower <= every element in minHeapUpper.
 *    - Size property: maxHeapLower.size() is either equal to minHeapUpper.size(),
 *      or exactly 1 greater than minHeapUpper.size().
 *
 * 3. Step-by-Step Insertion (addNum):
 *    - Always offer num into `maxHeapLower`.
 *    - Move maxHeapLower's largest element into `minHeapUpper` to preserve the
 *      order invariant.
 *    - If `minHeapUpper.size() > maxHeapLower.size()`, balance sizes by moving
 *      minHeapUpper's smallest element back into `maxHeapLower`.
 *
 * 4. Finding Median (findMedian):
 *    - If maxHeapLower has more elements -> return maxHeapLower.peek().
 *    - If sizes are equal -> return (maxHeapLower.peek() + minHeapUpper.peek()) / 2.0.
 *
 * Complexity:
 * - addNum: O(log n) heap insertions
 * - findMedian: O(1) top-of-heap peek
 * - Space: O(n) auxiliary memory
 *
 * ============================================================================
 * DRY RUN (Stream = [1, 2, 3]):
 * ============================================================================
 * 1. addNum(1):
 *    - maxHeapLower.offer(1) -> [1]
 *    - minHeapUpper.offer(maxHeapLower.poll()) -> maxHeap=[], minHeap=[1]
 *    - minHeap.size() > maxHeap.size() -> balance: maxHeap.offer(minHeap.poll())
 *    - State: maxHeap=[1], minHeap=[]
 *    - findMedian() -> maxHeap has 1, minHeap has 0 -> returns 1.0
 *
 * 2. addNum(2):
 *    - maxHeap.offer(2) -> [2, 1]
 *    - minHeap.offer(maxHeap.poll()) -> maxHeap=[1], minHeap=[2]
 *    - Sizes equal -> balance not needed.
 *    - State: maxHeap=[1], minHeap=[2]
 *    - findMedian() -> (1 + 2) / 2.0 = 1.5
 *
 * 3. addNum(3):
 *    - maxHeap.offer(3) -> [3, 1]
 *    - minHeap.offer(maxHeap.poll()) -> maxHeap=[1], minHeap=[2, 3]
 *    - minHeap.size() (2) > maxHeap.size() (1) -> balance:
 *      maxHeap.offer(minHeap.poll()) -> maxHeap=[2, 1], minHeap=[3]
 *    - State: maxHeap=[2, 1], minHeap=[3]
 *    - findMedian() -> maxHeap has more elements -> returns 2.0
 * ============================================================================
 */
public class SolutionMedianStream {

    private final PriorityQueue<Integer> maxHeapLower;
    private final PriorityQueue<Integer> minHeapUpper;

    public SolutionMedianStream() {
        this.maxHeapLower = new PriorityQueue<>(Collections.reverseOrder());
        this.minHeapUpper = new PriorityQueue<>();
    }

    public void addNum(int num) {
        maxHeapLower.offer(num);
        minHeapUpper.offer(maxHeapLower.poll());

        if (minHeapUpper.size() > maxHeapLower.size()) {
            maxHeapLower.offer(minHeapUpper.poll());
        }
    }

    public double findMedian() {
        if (maxHeapLower.size() > minHeapUpper.size()) {
            return (double) maxHeapLower.peek();
        } else {
            return ((long) maxHeapLower.peek() + (long) minHeapUpper.peek()) / 2.0;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        SolutionMedianStream medianFinder = new SolutionMedianStream();

        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(bufferedReader.readLine().trim());
            medianFinder.addNum(num);
            System.out.printf("%.1f%n", medianFinder.findMedian());
        }

        bufferedReader.close();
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

## 11. Merge Overlapping Intervals

**Class:** `SolutionMergeIntervals`
**Source:** [`SolutionMergeIntervals.java`](SolutionMergeIntervals.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 5: Merge Overlapping Intervals

Problem Statement:
Given a collection of trading intervals where intervals[i] = [start_i, end_i],
merge all overlapping intervals and return an array of non-overlapping intervals
that cover all intervals in the input.

Intervals touching at boundaries (e.g., [1, 4] and [4, 6]) are considered
overlapping and must be merged into [1, 6].

Input Format for Custom Testing:
- Line 1: An integer n, the number of intervals.
- Next n lines: Each line contains two space-separated integers representing
  start_i and end_i.

Constraints:
- 1 <= n <= 10^5
- 0 <= start_i <= end_i <= 10^9

Example:
Input:
  4
  1 3
  2 6
  8 10
  15 18
Output:
  1 6
  8 10
  15 18

LOGIC & APPROACH:
1. Sorting:
   Sort all intervals based on their start time in ascending order.
   If two intervals have the same start time, their end times do not affect
   correctness since we take Math.max(current.end, next.end).

2. Linear Scan & Merge:
   - Initialize the merged list with the first interval as `current`.
   - Iterate through the remaining intervals:
       a. If next.start <= current.end:
          Overlapping occurs. Extend current interval:
            current.end = Math.max(current.end, next.end)
       b. Else (next.start > current.end):
          No overlap. Push `next` into the merged list and set `current = next`.

Complexity:
- Time: O(n log n) dominated by sorting.
- Space: O(n) to store the merged intervals.

DRY RUN (intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]):
Sorted intervals: [[1, 3], [2, 6], [8, 10], [15, 18]]
Initial merged: [[1, 3]], current = [1, 3]

Iteration 1: next = [2, 6]
- next.start (2) <= current.end (3)? Yes (Overlap detected)
- current.end = max(3, 6) = 6
- State: [[1, 6]]

Iteration 2: next = [8, 10]
- next.start (8) <= current.end (6)? No (Disjoint interval)
- Append [8, 10] to merged
- current = [8, 10]
- State: [[1, 6], [8, 10]]

Iteration 3: next = [15, 18]
- next.start (15) <= current.end (10)? No (Disjoint interval)
- Append [15, 18] to merged
- current = [15, 18]
- State: [[1, 6], [8, 10], [15, 18]]

Output:
1 6
8 10
15 18
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]):
Sorted intervals: [[1, 3], [2, 6], [8, 10], [15, 18]]
Initial merged: [[1, 3]], current = [1, 3]

Iteration 1: next = [2, 6]
- next.start (2) <= current.end (3)? Yes (Overlap detected)
- current.end = max(3, 6) = 6
- State: [[1, 6]]

Iteration 2: next = [8, 10]
- next.start (8) <= current.end (6)? No (Disjoint interval)
- Append [8, 10] to merged
- current = [8, 10]
- State: [[1, 6], [8, 10]]

Iteration 3: next = [15, 18]
- next.start (15) <= current.end (10)? No (Disjoint interval)
- Append [15, 18] to merged
- current = [15, 18]
- State: [[1, 6], [8, 10], [15, 18]]

Output:
1 6
8 10
15 18
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n log n) dominated by sorting. |
| Space: O(n) to store the merged intervals. |

### Exact solution code

<details>
<summary>Open `SolutionMergeIntervals.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION 5: Merge Overlapping Intervals
 * ============================================================================
 *
 * Problem Statement:
 * Given a collection of trading intervals where intervals[i] = [start_i, end_i],
 * merge all overlapping intervals and return an array of non-overlapping intervals
 * that cover all intervals in the input.
 *
 * Intervals touching at boundaries (e.g., [1, 4] and [4, 6]) are considered
 * overlapping and must be merged into [1, 6].
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, the number of intervals.
 * - Next n lines: Each line contains two space-separated integers representing
 *   start_i and end_i.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 0 <= start_i <= end_i <= 10^9
 *
 * Example:
 * Input:
 *   4
 *   1 3
 *   2 6
 *   8 10
 *   15 18
 * Output:
 *   1 6
 *   8 10
 *   15 18
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Sorting:
 *    Sort all intervals based on their start time in ascending order.
 *    If two intervals have the same start time, their end times do not affect
 *    correctness since we take Math.max(current.end, next.end).
 *
 * 2. Linear Scan & Merge:
 *    - Initialize the merged list with the first interval as `current`.
 *    - Iterate through the remaining intervals:
 *        a. If next.start <= current.end:
 *           Overlapping occurs. Extend current interval:
 *             current.end = Math.max(current.end, next.end)
 *        b. Else (next.start > current.end):
 *           No overlap. Push `next` into the merged list and set `current = next`.
 *
 * Complexity:
 * - Time: O(n log n) dominated by sorting.
 * - Space: O(n) to store the merged intervals.
 *
 * ============================================================================
 * DRY RUN (intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]):
 * ============================================================================
 * Sorted intervals: [[1, 3], [2, 6], [8, 10], [15, 18]]
 * Initial merged: [[1, 3]], current = [1, 3]
 *
 * Iteration 1: next = [2, 6]
 * - next.start (2) <= current.end (3)? Yes (Overlap detected)
 * - current.end = max(3, 6) = 6
 * - State: [[1, 6]]
 *
 * Iteration 2: next = [8, 10]
 * - next.start (8) <= current.end (6)? No (Disjoint interval)
 * - Append [8, 10] to merged
 * - current = [8, 10]
 * - State: [[1, 6], [8, 10]]
 *
 * Iteration 3: next = [15, 18]
 * - next.start (15) <= current.end (10)? No (Disjoint interval)
 * - Append [15, 18] to merged
 * - current = [15, 18]
 * - State: [[1, 6], [8, 10], [15, 18]]
 *
 * Output:
 * 1 6
 * 8 10
 * 15 18
 * ============================================================================
 */
public class SolutionMergeIntervals {

    public static class Interval {
        int start;
        int end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public static List<Interval> merge(List<Interval> intervals) {
        if (intervals == null || intervals.size() <= 1) {
            return intervals;
        }

        Collections.sort(intervals, Comparator.comparingInt(a -> a.start));

        List<Interval> merged = new ArrayList<>();
        Interval current = intervals.get(0);
        merged.add(current);

        for (int i = 1; i < intervals.size(); i++) {
            Interval next = intervals.get(i);
            if (next.start <= current.end) {
                current.end = Math.max(current.end, next.end);
            } else {
                current = next;
                merged.add(current);
            }
        }

        return merged;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Interval> intervals = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            String[] parts = bufferedReader.readLine().trim().split("\\s+");
            intervals.add(new Interval(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
        }

        List<Interval> result = merge(intervals);
        for (Interval inv : result) {
            System.out.println(inv.start + " " + inv.end);
        }

        bufferedReader.close();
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

## 12. Minimum Start Value

**Class:** `SolutionMinimumStartValue`
**Source:** [`SolutionMinimumStartValue.java`](SolutionMinimumStartValue.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 6: Minimum Start Value

Problem Statement:
Given an array of integers nums, you start with an initial positive integer
startValue.

In each iteration, you calculate the step-by-step running sum of startValue
plus elements in nums (from left to right).

Return the minimum positive integer value of startValue such that the step-by-step
running sum is NEVER less than 1 at any point during traversal.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the size of nums.
- Next n lines: Each line contains an integer nums[i].

Constraints:
- 1 <= n <= 10^5
- -1000 <= nums[i] <= 1000

Example:
Input:
  5
  -3
  2
  -3
  4
  2
Output:
  5

Explanation:
If startValue = 4:
  (4 - 3) = 1
  (1 + 2) = 3
  (3 - 3) = 0  <-- Fails condition! Running sum dropped below 1.

If startValue = 5:
  (5 - 3) = 2
  (2 + 2) = 4
  (4 - 3) = 1
  (1 + 4) = 5
  (5 + 2) = 7
Running sum is strictly >= 1 at every step. Therefore, 5 is the minimum startValue.

LOGIC & APPROACH:
1. Mathematical Condition:
   Let P[t] = sum(nums[0...t]) be the prefix sum at step t.
   The running sum at step t is:
       runningSum[t] = startValue + P[t]

2. Bound Inequality:
   We require runningSum[t] >= 1 for all t:
       startValue + P[t] >= 1
       startValue >= 1 - P[t]

3. Minimal Integer Solution:
   To satisfy this for all t, startValue must satisfy:
       startValue >= 1 - min(P[t]) for all t
   Because startValue must also be positive (startValue >= 1),
   if min(P[t]) >= 0, the answer is 1.
   Otherwise, startValue = 1 - min(P[t]).

Complexity:
- Time: O(n) single pass
- Space: O(1) auxiliary space

DRY RUN (nums = [-3, 2, -3, 4, 2]):
Initial: currentSum = 0, minPrefixSum = 0

i = 0: num = -3 -> currentSum = -3 | minPrefixSum = min(0, -3) = -3
i = 1: num =  2 -> currentSum = -1 | minPrefixSum = min(-3, -1) = -3
i = 2: num = -3 -> currentSum = -4 | minPrefixSum = min(-3, -4) = -4
i = 3: num =  4 -> currentSum =  0 | minPrefixSum = min(-4, 0) = -4
i = 4: num =  2 -> currentSum =  2 | minPrefixSum = min(-4, 2) = -4

Result = 1 - minPrefixSum = 1 - (-4) = 5
Output: 5
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [-3, 2, -3, 4, 2]):
Initial: currentSum = 0, minPrefixSum = 0

i = 0: num = -3 -> currentSum = -3 | minPrefixSum = min(0, -3) = -3
i = 1: num =  2 -> currentSum = -1 | minPrefixSum = min(-3, -1) = -3
i = 2: num = -3 -> currentSum = -4 | minPrefixSum = min(-3, -4) = -4
i = 3: num =  4 -> currentSum =  0 | minPrefixSum = min(-4, 0) = -4
i = 4: num =  2 -> currentSum =  2 | minPrefixSum = min(-4, 2) = -4

Result = 1 - minPrefixSum = 1 - (-4) = 5
Output: 5
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass |
| Space: O(1) auxiliary space |

### Exact solution code

<details>
<summary>Open `SolutionMinimumStartValue.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION 6: Minimum Start Value
 * ============================================================================
 *
 * Problem Statement:
 * Given an array of integers nums, you start with an initial positive integer
 * startValue.
 *
 * In each iteration, you calculate the step-by-step running sum of startValue
 * plus elements in nums (from left to right).
 *
 * Return the minimum positive integer value of startValue such that the step-by-step
 * running sum is NEVER less than 1 at any point during traversal.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the size of nums.
 * - Next n lines: Each line contains an integer nums[i].
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -1000 <= nums[i] <= 1000
 *
 * Example:
 * Input:
 *   5
 *   -3
 *   2
 *   -3
 *   4
 *   2
 * Output:
 *   5
 *
 * Explanation:
 * If startValue = 4:
 *   (4 - 3) = 1
 *   (1 + 2) = 3
 *   (3 - 3) = 0  <-- Fails condition! Running sum dropped below 1.
 *
 * If startValue = 5:
 *   (5 - 3) = 2
 *   (2 + 2) = 4
 *   (4 - 3) = 1
 *   (1 + 4) = 5
 *   (5 + 2) = 7
 * Running sum is strictly >= 1 at every step. Therefore, 5 is the minimum startValue.
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Mathematical Condition:
 *    Let P[t] = sum(nums[0...t]) be the prefix sum at step t.
 *    The running sum at step t is:
 *        runningSum[t] = startValue + P[t]
 *
 * 2. Bound Inequality:
 *    We require runningSum[t] >= 1 for all t:
 *        startValue + P[t] >= 1
 *        startValue >= 1 - P[t]
 *
 * 3. Minimal Integer Solution:
 *    To satisfy this for all t, startValue must satisfy:
 *        startValue >= 1 - min(P[t]) for all t
 *    Because startValue must also be positive (startValue >= 1),
 *    if min(P[t]) >= 0, the answer is 1.
 *    Otherwise, startValue = 1 - min(P[t]).
 *
 * Complexity:
 * - Time: O(n) single pass
 * - Space: O(1) auxiliary space
 *
 * ============================================================================
 * DRY RUN (nums = [-3, 2, -3, 4, 2]):
 * ============================================================================
 * Initial: currentSum = 0, minPrefixSum = 0
 *
 * i = 0: num = -3 -> currentSum = -3 | minPrefixSum = min(0, -3) = -3
 * i = 1: num =  2 -> currentSum = -1 | minPrefixSum = min(-3, -1) = -3
 * i = 2: num = -3 -> currentSum = -4 | minPrefixSum = min(-3, -4) = -4
 * i = 3: num =  4 -> currentSum =  0 | minPrefixSum = min(-4, 0) = -4
 * i = 4: num =  2 -> currentSum =  2 | minPrefixSum = min(-4, 2) = -4
 *
 * Result = 1 - minPrefixSum = 1 - (-4) = 5
 * Output: 5
 * ============================================================================
 */
public class SolutionMinimumStartValue {

    public static int minStartValue(List<Integer> nums) {
        if (nums == null || nums.isEmpty()) {
            return 1;
        }

        int currentSum = 0;
        int minPrefixSum = 0;

        for (int num : nums) {
            currentSum += num;
            if (currentSum < minPrefixSum) {
                minPrefixSum = currentSum;
            }
        }

        return 1 - minPrefixSum;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int result = minStartValue(nums);
        System.out.println(result);

        bufferedReader.close();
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

## 13. Subarray Transaction Sum Target

**Class:** `SolutionSubarraySumTarget`
**Source:** [`SolutionSubarraySumTarget.java`](SolutionSubarraySumTarget.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 9: Subarray Transaction Sum Target

Problem Statement:
Given an array of integers transactionDeltas representing balance changes,
and an integer target, find the total number of continuous subarrays whose
elements sum up to target.

A subarray is a contiguous non-empty sequence of elements within an array.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the length of transactionDeltas.
- Next n lines: Each line contains transactionDeltas[i].
- Last line: An integer target.

Constraints:
- 1 <= n <= 10^5
- -1000 <= transactionDeltas[i] <= 1000
- -10^7 <= target <= 10^7

Example:
Input:
  3
  1
  1
  1
  2
Output:
  2
Explanation:
The subarrays summing to target 2 are:
- [1, 1] from index 0 to 1
- [1, 1] from index 1 to 2

LOGIC & APPROACH (Prefix Sum Hash Map):
1. Relation:
   Let prefixSum[i] = sum(arr[0...i]).
   The sum of any subarray from j to i is:
       sum(arr[j...i]) = prefixSum[i] - prefixSum[j - 1]
   To satisfy sum(arr[j...i]) == target:
       prefixSum[i] - prefixSum[j - 1] = target
       prefixSum[j - 1] = prefixSum[i] - target

2. Algorithm:
   - Maintain running `currentPrefixSum`.
   - Use a HashMap to store frequencies of prefix sums seen so far.
   - Seed map with `map.put(0L, 1)` to handle subarrays starting at index 0.
   - At each element:
       a. currentPrefixSum += num
       b. If map contains (currentPrefixSum - target), add its frequency to count.
       c. Put/update currentPrefixSum frequency in the map.

Complexity:
- Time: O(n) average time using HashMap lookup.
- Space: O(n) to store prefix sum occurrences.

DRY RUN (arr = [1, -1, 1, 1], target = 2):
map = {0: 1}, currentSum = 0, count = 0

i = 0: val = 1
  currentSum = 1
  needed = 1 - 2 = -1 (not in map)
  map -> {0: 1, 1: 1}

i = 1: val = -1
  currentSum = 0
  needed = 0 - 2 = -2 (not in map)
  map -> {0: 2, 1: 1}

i = 2: val = 1
  currentSum = 1
  needed = 1 - 2 = -1 (not in map)
  map -> {0: 2, 1: 2}

i = 3: val = 1
  currentSum = 2
  needed = 2 - 2 = 0
  0 is in map with count = 2 -> count += 2 (Subarrays: [-1, 1, 1] and [1, 1])
  map -> {0: 2, 1: 2, 2: 1}

Total Count = 2
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (arr = [1, -1, 1, 1], target = 2):
map = {0: 1}, currentSum = 0, count = 0

i = 0: val = 1
  currentSum = 1
  needed = 1 - 2 = -1 (not in map)
  map -> {0: 1, 1: 1}

i = 1: val = -1
  currentSum = 0
  needed = 0 - 2 = -2 (not in map)
  map -> {0: 2, 1: 1}

i = 2: val = 1
  currentSum = 1
  needed = 1 - 2 = -1 (not in map)
  map -> {0: 2, 1: 2}

i = 3: val = 1
  currentSum = 2
  needed = 2 - 2 = 0
  0 is in map with count = 2 -> count += 2 (Subarrays: [-1, 1, 1] and [1, 1])
  map -> {0: 2, 1: 2, 2: 1}

Total Count = 2
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) average time using HashMap lookup. |
| Space: O(n) to store prefix sum occurrences. |

### Exact solution code

<details>
<summary>Open `SolutionSubarraySumTarget.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * HACKERRANK QUESTION 9: Subarray Transaction Sum Target
 * ============================================================================
 *
 * Problem Statement:
 * Given an array of integers transactionDeltas representing balance changes,
 * and an integer target, find the total number of continuous subarrays whose
 * elements sum up to target.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the length of transactionDeltas.
 * - Next n lines: Each line contains transactionDeltas[i].
 * - Last line: An integer target.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -1000 <= transactionDeltas[i] <= 1000
 * - -10^7 <= target <= 10^7
 *
 * Example:
 * Input:
 *   3
 *   1
 *   1
 *   1
 *   2
 * Output:
 *   2
 * Explanation:
 * The subarrays summing to target 2 are:
 * - [1, 1] from index 0 to 1
 * - [1, 1] from index 1 to 2
 *
 * ============================================================================
 * LOGIC & APPROACH (Prefix Sum Hash Map):
 * ============================================================================
 * 1. Relation:
 *    Let prefixSum[i] = sum(arr[0...i]).
 *    The sum of any subarray from j to i is:
 *        sum(arr[j...i]) = prefixSum[i] - prefixSum[j - 1]
 *    To satisfy sum(arr[j...i]) == target:
 *        prefixSum[i] - prefixSum[j - 1] = target
 *        prefixSum[j - 1] = prefixSum[i] - target
 *
 * 2. Algorithm:
 *    - Maintain running `currentPrefixSum`.
 *    - Use a HashMap to store frequencies of prefix sums seen so far.
 *    - Seed map with `map.put(0L, 1)` to handle subarrays starting at index 0.
 *    - At each element:
 *        a. currentPrefixSum += num
 *        b. If map contains (currentPrefixSum - target), add its frequency to count.
 *        c. Put/update currentPrefixSum frequency in the map.
 *
 * Complexity:
 * - Time: O(n) average time using HashMap lookup.
 * - Space: O(n) to store prefix sum occurrences.
 *
 * ============================================================================
 * DRY RUN (arr = [1, -1, 1, 1], target = 2):
 * ============================================================================
 * map = {0: 1}, currentSum = 0, count = 0
 *
 * i = 0: val = 1
 *   currentSum = 1
 *   needed = 1 - 2 = -1 (not in map)
 *   map -> {0: 1, 1: 1}
 *
 * i = 1: val = -1
 *   currentSum = 0
 *   needed = 0 - 2 = -2 (not in map)
 *   map -> {0: 2, 1: 1}
 *
 * i = 2: val = 1
 *   currentSum = 1
 *   needed = 1 - 2 = -1 (not in map)
 *   map -> {0: 2, 1: 2}
 *
 * i = 3: val = 1
 *   currentSum = 2
 *   needed = 2 - 2 = 0
 *   0 is in map with count = 2 -> count += 2 (Subarrays: [-1, 1, 1] and [1, 1])
 *   map -> {0: 2, 1: 2, 2: 1}
 *
 * Total Count = 2
 * ============================================================================
 */
public class SolutionSubarraySumTarget {

    public static int subarraySum(List<Integer> nums, int target) {
        if (nums == null || nums.isEmpty()) {
            return 0;
        }

        Map<Long, Integer> prefixSumFreq = new HashMap<>();
        prefixSumFreq.put(0L, 1);

        long currentPrefixSum = 0;
        int totalSubarrays = 0;

        for (int num : nums) {
            currentPrefixSum += num;
            long complement = currentPrefixSum - target;

            if (prefixSumFreq.containsKey(complement)) {
                totalSubarrays += prefixSumFreq.get(complement);
            }

            prefixSumFreq.put(currentPrefixSum, prefixSumFreq.getOrDefault(currentPrefixSum, 0) + 1);
        }

        return totalSubarrays;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int target = Integer.parseInt(bufferedReader.readLine().trim());

        int result = subarraySum(nums, target);
        System.out.println(result);

        bufferedReader.close();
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

## 14. Top K Frequent Security Identifiers

**Class:** `SolutionTopKFrequent`
**Source:** [`SolutionTopKFrequent.java`](SolutionTopKFrequent.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 12: Top K Frequent Security Identifiers

Problem Statement:
Given an integer array idList representing transaction stock security IDs and
an integer k, return the k most frequent elements.

You may return the answer in any order. Solutions with time complexity better
than O(n log n) are expected.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the length of idList.
- Next n lines: Each line contains an integer idList[i].
- Last line: An integer k.

Constraints:
- 1 <= n <= 10^5
- -10^4 <= idList[i] <= 10^4
- k is in the range [1, the number of unique elements in the array].
- It is guaranteed that the answer is unique.

Example:
Input:
  6
  1
  1
  1
  2
  2
  3
  2
Output:
  1
  2
Explanation:
1 appears 3 times, 2 appears 2 times, 3 appears 1 time.
The 2 most frequent elements are 1 and 2.

LOGIC & APPROACH (Bucket Sort for O(n) Runtime):
1. Count Frequencies:
   Map each unique number to its occurrence frequency using a HashMap.

2. Bucket Formulation:
   Create an array of lists `buckets` of size n + 1, where index `f` stores
   all elements that appeared exactly `f` times.
   The maximum possible frequency of any element is n.

3. Extraction:
   Iterate backwards from bucket index n down to 1.
   Collect elements until exactly k elements have been accumulated.

Complexity:
- Time: O(n) linear time — O(n) for frequency count, O(n) for bucket population,
  and O(n) worst-case to harvest top k elements.
- Space: O(n) auxiliary space for the map and bucket lists.

DRY RUN (idList = [1, 1, 1, 2, 2, 3], k = 2):
Frequency Map: {1: 3, 2: 2, 3: 1}
n = 6
Buckets array of size 7:
- bucket[0] = []
- bucket[1] = [3]
- bucket[2] = [2]
- bucket[3] = [1]
- bucket[4..6] = []

Reverse Collection:
- Scan bucket[6] -> empty
- Scan bucket[5] -> empty
- Scan bucket[4] -> empty
- Scan bucket[3] -> contains [1] -> result.add(1), kRemaining = 1
- Scan bucket[2] -> contains [2] -> result.add(2), kRemaining = 0 -> STOP!

Result: [1, 2]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (idList = [1, 1, 1, 2, 2, 3], k = 2):
Frequency Map: {1: 3, 2: 2, 3: 1}
n = 6
Buckets array of size 7:
- bucket[0] = []
- bucket[1] = [3]
- bucket[2] = [2]
- bucket[3] = [1]
- bucket[4..6] = []

Reverse Collection:
- Scan bucket[6] -> empty
- Scan bucket[5] -> empty
- Scan bucket[4] -> empty
- Scan bucket[3] -> contains [1] -> result.add(1), kRemaining = 1
- Scan bucket[2] -> contains [2] -> result.add(2), kRemaining = 0 -> STOP!

Result: [1, 2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| You may return the answer in any order. Solutions with time complexity better |
| Complexity: |
| Time: O(n) linear time — O(n) for frequency count, O(n) for bucket population, |
| Space: O(n) auxiliary space for the map and bucket lists. |

### Exact solution code

<details>
<summary>Open `SolutionTopKFrequent.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * HACKERRANK QUESTION 12: Top K Frequent Security Identifiers
 * ============================================================================
 *
 * Problem Statement:
 * Given an integer array idList representing transaction stock security IDs and
 * an integer k, return the k most frequent elements.
 *
 * You may return the answer in any order. Solutions with time complexity better
 * than O(n log n) are expected.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the length of idList.
 * - Next n lines: Each line contains an integer idList[i].
 * - Last line: An integer k.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -10^4 <= idList[i] <= 10^4
 * - k is in the range [1, the number of unique elements in the array].
 * - It is guaranteed that the answer is unique.
 *
 * Example:
 * Input:
 *   6
 *   1
 *   1
 *   1
 *   2
 *   2
 *   3
 *   2
 * Output:
 *   1
 *   2
 * Explanation:
 * 1 appears 3 times, 2 appears 2 times, 3 appears 1 time.
 * The 2 most frequent elements are 1 and 2.
 *
 * ============================================================================
 * LOGIC & APPROACH (Bucket Sort for O(n) Runtime):
 * ============================================================================
 * 1. Count Frequencies:
 *    Map each unique number to its occurrence frequency using a HashMap.
 *
 * 2. Bucket Formulation:
 *    Create an array of lists `buckets` of size n + 1, where index `f` stores
 *    all elements that appeared exactly `f` times.
 *    The maximum possible frequency of any element is n.
 *
 * 3. Extraction:
 *    Iterate backwards from bucket index n down to 1.
 *    Collect elements until exactly k elements have been accumulated.
 *
 * Complexity:
 * - Time: O(n) linear time — O(n) for frequency count, O(n) for bucket population,
 *   and O(n) worst-case to harvest top k elements.
 * - Space: O(n) auxiliary space for the map and bucket lists.
 *
 * ============================================================================
 * DRY RUN (idList = [1, 1, 1, 2, 2, 3], k = 2):
 * ============================================================================
 * Frequency Map: {1: 3, 2: 2, 3: 1}
 * n = 6
 * Buckets array of size 7:
 * - bucket[0] = []
 * - bucket[1] = [3]
 * - bucket[2] = [2]
 * - bucket[3] = [1]
 * - bucket[4..6] = []
 *
 * Reverse Collection:
 * - Scan bucket[6] -> empty
 * - Scan bucket[5] -> empty
 * - Scan bucket[4] -> empty
 * - Scan bucket[3] -> contains [1] -> result.add(1), kRemaining = 1
 * - Scan bucket[2] -> contains [2] -> result.add(2), kRemaining = 0 -> STOP!
 *
 * Result: [1, 2]
 * ============================================================================
 */
public class SolutionTopKFrequent {

    public static List<Integer> topKFrequent(List<Integer> nums, int k) {
        if (nums == null || nums.isEmpty() || k <= 0) {
            return new ArrayList<>();
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new ArrayList[nums.size() + 1];

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int freq = entry.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(entry.getKey());
        }

        List<Integer> result = new ArrayList<>(k);

        for (int i = buckets.length - 1; i >= 0 && result.size() < k; i--) {
            if (buckets[i] != null) {
                for (int val : buckets[i]) {
                    result.add(val);
                    if (result.size() == k) {
                        break;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int k = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> result = topKFrequent(nums, k);
        for (int val : result) {
            System.out.println(val);
        }

        bufferedReader.close();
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

## 15. Trapping Rain Water

**Class:** `SolutionTrappingRainWater`
**Source:** [`SolutionTrappingRainWater.java`](SolutionTrappingRainWater.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION 11: Trapping Rain Water

Problem Statement:
Given n non-negative integers representing an elevation map where the width
of each bar is 1, compute how much water it can trap after raining.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the number of elevation bars.
- Next n lines: Each line contains an integer height[i].

Constraints:
- 1 <= n <= 10^5
- 0 <= height[i] <= 10^5

Example:
Input:
  12
  0
  1
  0
  2
  1
  0
  1
  3
  2
  1
  2
  1
Output:
  6

LOGIC & APPROACH:
1. Principle:
   Water trapped at any index i is:
       trapped[i] = max(0, min(maxLeft[i], maxRight[i]) - height[i])

2. Two-Pointer Optimization:
   - Place `left = 0` and `right = n - 1`.
   - Maintain `leftMax = 0` and `rightMax = 0`.
   - If `height[left] <= height[right]`:
       - The bottleneck is guaranteed to be on the left because leftMax is
         strictly less than or equal to whatever barrier exists on the right.
       - If height[left] >= leftMax: update leftMax = height[left].
       - Else: water trapped at left = leftMax - height[left].
       - left++
   - Else (`height[left] > height[right]`):
       - The bottleneck is bounded by rightMax.
       - If height[right] >= rightMax: update rightMax = height[right].
       - Else: water trapped at right = rightMax - height[right].
       - right--

Complexity:
- Time: O(n) single pass
- Space: O(1) auxiliary space

DRY RUN (height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]):
left=0, right=11, leftMax=0, rightMax=0, water=0
- h[0]=0 <= h[11]=1: leftMax=0, water+=0, left->1
- h[1]=1 <= h[11]=1: leftMax=1, water+=0, left->2
- h[2]=0 <= h[11]=1: h[2] < leftMax(1) -> water += (1 - 0) = 1, left->3
- h[3]=2 >  h[11]=1: right side bottleneck:
    - rightMax=1, water+=0, right->10
- h[3]=2 <= h[10]=2:
    - leftMax=max(1, 2)=2, water+=0, left->4
Traversal proceeds until left and right meet, accumulating:
index 2 (1) + index 4 (1) + index 5 (2) + index 6 (1) + index 9 (1) = 6 units.

Final Result: 6
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]):
left=0, right=11, leftMax=0, rightMax=0, water=0
- h[0]=0 <= h[11]=1: leftMax=0, water+=0, left->1
- h[1]=1 <= h[11]=1: leftMax=1, water+=0, left->2
- h[2]=0 <= h[11]=1: h[2] < leftMax(1) -> water += (1 - 0) = 1, left->3
- h[3]=2 >  h[11]=1: right side bottleneck:
    - rightMax=1, water+=0, right->10
- h[3]=2 <= h[10]=2:
    - leftMax=max(1, 2)=2, water+=0, left->4
Traversal proceeds until left and right meet, accumulating:
index 2 (1) + index 4 (1) + index 5 (2) + index 6 (1) + index 9 (1) = 6 units.

Final Result: 6
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass |
| Space: O(1) auxiliary space |

### Exact solution code

<details>
<summary>Open `SolutionTrappingRainWater.java`</summary>

```java
package DSA.JPMC.HR;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION 11: Trapping Rain Water
 * ============================================================================
 *
 * Problem Statement:
 * Given n non-negative integers representing an elevation map where the width
 * of each bar is 1, compute how much water it can trap after raining.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the number of elevation bars.
 * - Next n lines: Each line contains an integer height[i].
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 0 <= height[i] <= 10^5
 *
 * Example:
 * Input:
 *   12
 *   0
 *   1
 *   0
 *   2
 *   1
 *   0
 *   1
 *   3
 *   2
 *   1
 *   2
 *   1
 * Output:
 *   6
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Principle:
 *    Water trapped at any index i is:
 *        trapped[i] = max(0, min(maxLeft[i], maxRight[i]) - height[i])
 *
 * 2. Two-Pointer Optimization:
 *    - Place `left = 0` and `right = n - 1`.
 *    - Maintain `leftMax = 0` and `rightMax = 0`.
 *    - If `height[left] <= height[right]`:
 *        - The bottleneck is guaranteed to be on the left because leftMax is
 *          strictly less than or equal to whatever barrier exists on the right.
 *        - If height[left] >= leftMax: update leftMax = height[left].
 *        - Else: water trapped at left = leftMax - height[left].
 *        - left++
 *    - Else (`height[left] > height[right]`):
 *        - The bottleneck is bounded by rightMax.
 *        - If height[right] >= rightMax: update rightMax = height[right].
 *        - Else: water trapped at right = rightMax - height[right].
 *        - right--
 *
 * Complexity:
 * - Time: O(n) single pass
 * - Space: O(1) auxiliary space
 *
 * ============================================================================
 * DRY RUN (height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]):
 * ============================================================================
 * left=0, right=11, leftMax=0, rightMax=0, water=0
 * - h[0]=0 <= h[11]=1: leftMax=0, water+=0, left->1
 * - h[1]=1 <= h[11]=1: leftMax=1, water+=0, left->2
 * - h[2]=0 <= h[11]=1: h[2] < leftMax(1) -> water += (1 - 0) = 1, left->3
 * - h[3]=2 >  h[11]=1: right side bottleneck:
 *     - rightMax=1, water+=0, right->10
 * - h[3]=2 <= h[10]=2:
 *     - leftMax=max(1, 2)=2, water+=0, left->4
 * Traversal proceeds until left and right meet, accumulating:
 * index 2 (1) + index 4 (1) + index 5 (2) + index 6 (1) + index 9 (1) = 6 units.
 *
 * Final Result: 6
 * ============================================================================
 */
public class SolutionTrappingRainWater {

    public static long trap(List<Integer> height) {
        if (height == null || height.size() <= 2) {
            return 0L;
        }

        int left = 0;
        int right = height.size() - 1;
        long leftMax = 0;
        long rightMax = 0;
        long trappedWater = 0;

        while (left < right) {
            if (height.get(left) <= height.get(right)) {
                if (height.get(left) >= leftMax) {
                    leftMax = height.get(left);
                } else {
                    trappedWater += (leftMax - height.get(left));
                }
                left++;
            } else {
                if (height.get(right) >= rightMax) {
                    rightMax = height.get(right);
                } else {
                    trappedWater += (rightMax - height.get(right));
                }
                right--;
            }
        }

        return trappedWater;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> height = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            height.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        long result = trap(height);
        System.out.println(result);

        bufferedReader.close();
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
