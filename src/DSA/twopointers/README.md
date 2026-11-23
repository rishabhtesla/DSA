# Two Pointer Problems: Visual Problem Guide

This directory contains **6 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | FIND THE DUPLICATE NUMBER (LeetCode 287) | [`P29_FindDuplicateNumber.java`](P29_FindDuplicateNumber.java) | Two pointers |
| 2 | VALID PALINDROME (LeetCode 125) | [`P30_ValidPalindrome.java`](P30_ValidPalindrome.java) | Two pointers |
| 3 | IS SUBSEQUENCE (LeetCode 392) | [`P31_IsSubsequence.java`](P31_IsSubsequence.java) | Dynamic programming |
| 4 | TWO SUM II - INPUT ARRAY IS SORTED (LeetCode 167) | [`P32_TwoSumII.java`](P32_TwoSumII.java) | Two pointers |
| 5 | CONTAINER WITH MOST WATER (LeetCode 11) | [`P33_ContainerWithMostWater.java`](P33_ContainerWithMostWater.java) | Two pointers |
| 6 | 3SUM (LeetCode 15) | [`P34_ThreeSum.java`](P34_ThreeSum.java) | Two pointers |

---

## 1. FIND THE DUPLICATE NUMBER (LeetCode 287)

**Class:** `P29_FindDuplicateNumber`
**Source:** [`P29_FindDuplicateNumber.java`](P29_FindDuplicateNumber.java)
**Pattern:** Two pointers

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[29 / 34] - FIND THE DUPLICATE NUMBER (LeetCode 287)

PROBLEM STATEMENT:
Given an array of integers `nums` containing `n + 1` integers where each integer
is in the range `[1, n]` inclusive. There is only **one repeated number** in `nums`,
return this repeated number.
**Constraints:** You must not modify the array `nums` and must use only `O(1)` extra space.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Sorting or Hash Set Approach:
   - Sort the array and check adjacent elements, or use a HashSet to track visited numbers.
   - Valid, but either modifies the array (violating constraints) or uses $O(n)$ extra space (violating the $O(1)$ space rule).

2. Optimal Linked List Cycle Detection (Floyd's Tortoise and Hare) Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** Since array values are within `[1, n]` and indices are within `[0, n]`,
     we can view the array as a functional graph (linked list) where `index -> nums[index]`.
   - Because a value appears multiple times, multiple indices point to the same next node,
     creating a **cycle**. The entrance to this cycle is precisely the duplicate number!
   - **Phase 1 (Detect Cycle):** Initialize `slow` and `fast` pointers at `nums[0]`. Move `slow` by 1 step (`slow = nums[slow]`)
     and `fast` by 2 steps (`fast = nums[nums[fast]]`) until they intersect.
   - **Phase 2 (Find Cycle Entrance):** Reset `slow` back to `nums[0]`, keeping `fast` at the intersection point.
     Advance both pointers 1 step at a time (`slow = nums[slow]`, `fast = nums[fast]`).
     The node where they meet is the start of the cycle—the duplicate number.

COMPLEXITY:
- Time:  O(n) - Both Phase 1 and Phase 2 traverse at most a linear number of steps.
- Space: O(1) - Constant auxiliary pointer space; the input array is left entirely unmodified.

EXAMPLE:
- Array: `[1, 3, 4, 2, 2]`
- Expected Duplicate: `2`

VISUAL DRY RUN (for `[1, 3, 4, 2, 2]`):
  - Treat values as pointers (`index -> nums[index]`): `0 -> 1`, `1 -> 3`, `3 -> 2`, `2 -> 4`, `4 -> 2`.
  - Phase 1: `slow` and `fast` traverse the sequence until they meet inside the cycle at value `2`.
  - Phase 2: Reset `slow` to `nums[0]` (value `1`). Advance both 1 step at a time. They meet at node `2`,
    which is the cycle entry and the duplicate number.

CRITICAL THINKING CHECKPOINTS:
1. Why does modeling the array as a linked list graph guarantee a cycle?
   (Because every element's value is between `1` and `n`, every index points to a valid index within bounds,
   and since there is a duplicate value, two different indices point to the same target node, forming a merge and a loop.)
2. Why does resetting `slow` to `nums[0]` and moving both at equal speeds pinpoint the cycle entrance?
   (Based on mathematical properties of cycle detection, the distance from the head of the list to the cycle entrance
   is equal to the distance from the intersection point to the cycle entrance within the loop.)

Phase 1: Detect the intersection point inside the cycle using Tortoise and Hare
Phase 2: Find the entrance to the cycle (the duplicate number)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[1, 3, 4, 2, 2]`):
  - Treat values as pointers (`index -> nums[index]`): `0 -> 1`, `1 -> 3`, `3 -> 2`, `2 -> 4`, `4 -> 2`.
  - Phase 1: `slow` and `fast` traverse the sequence until they meet inside the cycle at value `2`.
  - Phase 2: Reset `slow` to `nums[0]` (value `1`). Advance both 1 step at a time. They meet at node `2`,
    which is the cycle entry and the duplicate number.

CRITICAL THINKING CHECKPOINTS:
1. Why does modeling the array as a linked list graph guarantee a cycle?
   (Because every element's value is between `1` and `n`, every index points to a valid index within bounds,
   and since there is a duplicate value, two different indices point to the same target node, forming a merge and a loop.)
2. Why does resetting `slow` to `nums[0]` and moving both at equal speeds pinpoint the cycle entrance?
   (Based on mathematical properties of cycle detection, the distance from the head of the list to the cycle entrance
   is equal to the distance from the intersection point to the cycle entrance within the loop.)

Phase 1: Detect the intersection point inside the cycle using Tortoise and Hare
Phase 2: Find the entrance to the cycle (the duplicate number)
```

#### Pattern lens

`left -> ... <- right` shows the active range. Move one pointer only after explaining why every skipped position cannot be the answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Both Phase 1 and Phase 2 traverse at most a linear number of steps. |
| Space: O(1) - Constant auxiliary pointer space; the input array is left entirely unmodified. |

### Exact solution code

<details>
<summary>Open `P29_FindDuplicateNumber.java`</summary>

```java
package DSA.twopointers;

/**
 * ============================================================================
 * [29 / 34] - FIND THE DUPLICATE NUMBER (LeetCode 287)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an array of integers `nums` containing `n + 1` integers where each integer
 * is in the range `[1, n]` inclusive. There is only **one repeated number** in `nums`,
 * return this repeated number.
 * **Constraints:** You must not modify the array `nums` and must use only `O(1)` extra space.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Sorting or Hash Set Approach:
 *    - Sort the array and check adjacent elements, or use a HashSet to track visited numbers.
 *    - Valid, but either modifies the array (violating constraints) or uses $O(n)$ extra space (violating the $O(1)$ space rule).
 *
 * 2. Optimal Linked List Cycle Detection (Floyd's Tortoise and Hare) Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Since array values are within `[1, n]` and indices are within `[0, n]`,
 *      we can view the array as a functional graph (linked list) where `index -> nums[index]`.
 *    - Because a value appears multiple times, multiple indices point to the same next node,
 *      creating a **cycle**. The entrance to this cycle is precisely the duplicate number!
 *    - **Phase 1 (Detect Cycle):** Initialize `slow` and `fast` pointers at `nums[0]`. Move `slow` by 1 step (`slow = nums[slow]`)
 *      and `fast` by 2 steps (`fast = nums[nums[fast]]`) until they intersect.
 *    - **Phase 2 (Find Cycle Entrance):** Reset `slow` back to `nums[0]`, keeping `fast` at the intersection point.
 *      Advance both pointers 1 step at a time (`slow = nums[slow]`, `fast = nums[fast]`).
 *      The node where they meet is the start of the cycle—the duplicate number.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Both Phase 1 and Phase 2 traverse at most a linear number of steps.
 * - Space: O(1) - Constant auxiliary pointer space; the input array is left entirely unmodified.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Array: `[1, 3, 4, 2, 2]`
 * - Expected Duplicate: `2`
 *
 * VISUAL DRY RUN (for `[1, 3, 4, 2, 2]`):
 *   - Treat values as pointers (`index -> nums[index]`): `0 -> 1`, `1 -> 3`, `3 -> 2`, `2 -> 4`, `4 -> 2`.
 *   - Phase 1: `slow` and `fast` traverse the sequence until they meet inside the cycle at value `2`.
 *   - Phase 2: Reset `slow` to `nums[0]` (value `1`). Advance both 1 step at a time. They meet at node `2`,
 *     which is the cycle entry and the duplicate number.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does modeling the array as a linked list graph guarantee a cycle?
 *    (Because every element's value is between `1` and `n`, every index points to a valid index within bounds,
 *    and since there is a duplicate value, two different indices point to the same target node, forming a merge and a loop.)
 * 2. Why does resetting `slow` to `nums[0]` and moving both at equal speeds pinpoint the cycle entrance?
 *    (Based on mathematical properties of cycle detection, the distance from the head of the list to the cycle entrance
 *    is equal to the distance from the intersection point to the cycle entrance within the loop.)
 */
public class P29_FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {
        // Phase 1: Detect the intersection point inside the cycle using Tortoise and Hare
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: Find the entrance to the cycle (the duplicate number)
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3, 4, 2, 2};
        int[] nums2 = {3, 1, 3, 4, 2};
        System.out.println("P29 Output (Test 1): " + findDuplicate(nums1)); // Expected: 2
        System.out.println("P29 Output (Test 2): " + findDuplicate(nums2)); // Expected: 3
    }
}
```

</details>

### Debugging checkpoints

1. Log both pointers and the values they reference.
2. Explain why the selected pointer movement cannot skip a solution.
3. Check equal values, boundary pointers, and no-solution input.
4. Confirm whether the input is allowed to be modified.

---

## 2. VALID PALINDROME (LeetCode 125)

**Class:** `P30_ValidPalindrome`
**Source:** [`P30_ValidPalindrome.java`](P30_ValidPalindrome.java)
**Pattern:** Two pointers

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[30 / 34] - VALID PALINDROME (LeetCode 125)

PROBLEM STATEMENT:
A phrase is a palindrome if, after converting all uppercase letters into lowercase
letters and removing all non-alphanumeric characters, it reads the same forward
and backward. Alphanumeric characters include letters and numbers.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / String Filtering Approach:
   - Strip all non-alphanumeric characters into a new string, convert to lowercase, and check if it equals its reverse.
   - Valid, but allocates $O(n)$ extra memory for intermediate string copies and reversed arrays.

2. Optimal In-Place Two Pointers Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** We can evaluate palindromes directly on the original string without extra memory
     by using inward-moving `left` and `right` pointers that bypass non-alphanumeric characters on the fly.
   - **Step 1:** Initialize `left = 0` and `right = s.length() - 1`.
   - **Step 2:** Advance `left` forward until it points to a valid letter or digit (`Character.isLetterOrDigit()`).
   - **Step 3:** Decrement `right` backward until it points to a valid letter or digit.
   - **Step 4:** Compare both characters case-insensitively. If they mismatch, return `false` immediately.
   - **Step 5:** Continue until the pointers cross (`left >= right`).

COMPLEXITY:
- Time:  O(n) - Single pass moving inward from both ends of the string.
- Space: O(1) - Constant auxiliary pointer space with zero string or array allocations.

EXAMPLE:
- String: `"A man, a plan, a canal: Panama"`
- Expected Result: `true`

VISUAL DRY RUN (for `"race a car"`):
  - `left = 0` ('r'), `right = 9` ('r') -> match.
  - `left = 1` ('a'), `right = 8` ('a') -> match.
  - `left = 2` ('c'), `right = 7` ('r') -> mismatch ('c' != 'r'). Returns `false`.

CRITICAL THINKING CHECKPOINTS:
1. Why must the inner `while` loops include the `left < right` boundary check?
   (To prevent the pointers from crossing or going out of bounds when encountering sequences
   composed entirely of non-alphanumeric characters or punctuation marks.)
2. Why is this in-place two-pointer approach preferred in production systems?
   (It eliminates garbage collection overhead and memory allocation spikes for very large input strings.)

Skip non-alphanumeric characters from the left boundary
Skip non-alphanumeric characters from the right boundary
Perform case-insensitive character comparison
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `"race a car"`):
  - `left = 0` ('r'), `right = 9` ('r') -> match.
  - `left = 1` ('a'), `right = 8` ('a') -> match.
  - `left = 2` ('c'), `right = 7` ('r') -> mismatch ('c' != 'r'). Returns `false`.

CRITICAL THINKING CHECKPOINTS:
1. Why must the inner `while` loops include the `left < right` boundary check?
   (To prevent the pointers from crossing or going out of bounds when encountering sequences
   composed entirely of non-alphanumeric characters or punctuation marks.)
2. Why is this in-place two-pointer approach preferred in production systems?
   (It eliminates garbage collection overhead and memory allocation spikes for very large input strings.)

Skip non-alphanumeric characters from the left boundary
Skip non-alphanumeric characters from the right boundary
Perform case-insensitive character comparison
```

#### Pattern lens

`left -> ... <- right` shows the active range. Move one pointer only after explaining why every skipped position cannot be the answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass moving inward from both ends of the string. |
| Space: O(1) - Constant auxiliary pointer space with zero string or array allocations. |

### Exact solution code

<details>
<summary>Open `P30_ValidPalindrome.java`</summary>

```java
package DSA.twopointers;

/**
 * ============================================================================
 * [30 / 34] - VALID PALINDROME (LeetCode 125)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * A phrase is a palindrome if, after converting all uppercase letters into lowercase
 * letters and removing all non-alphanumeric characters, it reads the same forward
 * and backward. Alphanumeric characters include letters and numbers.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / String Filtering Approach:
 *    - Strip all non-alphanumeric characters into a new string, convert to lowercase, and check if it equals its reverse.
 *    - Valid, but allocates $O(n)$ extra memory for intermediate string copies and reversed arrays.
 *
 * 2. Optimal In-Place Two Pointers Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** We can evaluate palindromes directly on the original string without extra memory
 *      by using inward-moving `left` and `right` pointers that bypass non-alphanumeric characters on the fly.
 *    - **Step 1:** Initialize `left = 0` and `right = s.length() - 1`.
 *    - **Step 2:** Advance `left` forward until it points to a valid letter or digit (`Character.isLetterOrDigit()`).
 *    - **Step 3:** Decrement `right` backward until it points to a valid letter or digit.
 *    - **Step 4:** Compare both characters case-insensitively. If they mismatch, return `false` immediately.
 *    - **Step 5:** Continue until the pointers cross (`left >= right`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single pass moving inward from both ends of the string.
 * - Space: O(1) - Constant auxiliary pointer space with zero string or array allocations.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - String: `"A man, a plan, a canal: Panama"`
 * - Expected Result: `true`
 *
 * VISUAL DRY RUN (for `"race a car"`):
 *   - `left = 0` ('r'), `right = 9` ('r') -> match.
 *   - `left = 1` ('a'), `right = 8` ('a') -> match.
 *   - `left = 2` ('c'), `right = 7` ('r') -> mismatch ('c' != 'r'). Returns `false`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why must the inner `while` loops include the `left < right` boundary check?
 *    (To prevent the pointers from crossing or going out of bounds when encountering sequences
 *    composed entirely of non-alphanumeric characters or punctuation marks.)
 * 2. Why is this in-place two-pointer approach preferred in production systems?
 *    (It eliminates garbage collection overhead and memory allocation spikes for very large input strings.)
 */
public class P30_ValidPalindrome {

    public static boolean isPalindrome(String s) {
        if (s == null) return false;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric characters from the left boundary
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Skip non-alphanumeric characters from the right boundary
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Perform case-insensitive character comparison
            char cl = Character.toLowerCase(s.charAt(left));
            char cr = Character.toLowerCase(s.charAt(right));

            if (cl != cr) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "A man, a plan, a canal: Panama";
        String s2 = "race a car";
        System.out.println("P30 Output (Test 1): " + isPalindrome(s1)); // Expected: true
        System.out.println("P30 Output (Test 2): " + isPalindrome(s2)); // Expected: false
    }
}
```

</details>

### Debugging checkpoints

1. Log both pointers and the values they reference.
2. Explain why the selected pointer movement cannot skip a solution.
3. Check equal values, boundary pointers, and no-solution input.
4. Confirm whether the input is allowed to be modified.

---

## 3. IS SUBSEQUENCE (LeetCode 392)

**Class:** `P31_IsSubsequence`
**Source:** [`P31_IsSubsequence.java`](P31_IsSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[31 / 34] - IS SUBSEQUENCE (LeetCode 392)

PROBLEM STATEMENT:
Given two strings `s` and `t`, return `true` if `s` is a subsequence of `t`, or `false` otherwise.
A subsequence of a string is a new string formed from the original string by deleting
some (or none) characters without disturbing the relative positions of the remaining characters.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Combinatorial Approach:
   - Generate all possible subsequences of `t` and check if any match `s`.
   - Extremely inefficient ($O(2^n)$ time), leading to immediate Time Limit Exceeded (TLE).

2. Optimal Greedy Two-Pointer Scanning Approach (O(|t|) Time | O(1) Space):
   - **The Core Insight:** We can match characters greedily from left to right using two independent pointers:
     `i` for string `s` and `j` for string `t`.
   - **Step 1:** Iterate through string `t` using pointer `j`.
   - **Step 2:** If `s.charAt(i) == t.charAt(j)`, we have found the current required character of `s`,
     so advance pointer `i++`.
   - **Step 3:** Always increment `j++` to continue scanning through `t`.
   - **Step 4:** If pointer `i` reaches `s.length()`, it proves that all characters of `s` were found in their correct relative order.

COMPLEXITY:
- Time:  O(|t|) - At most a single linear pass through string `t` (where `|t|` is the length of `t`).
- Space: O(1) - Constant auxiliary space using only two integer pointers.

EXAMPLE:
- `s = "abc"`, `t = "ahbgdc"`
- Expected Result: `true`

VISUAL DRY RUN (for `s = "abc"`, `t = "ahbgdc"`):
  - `i = 0` ('a'), `j` scans `t`: matches `'a'` at index 0 -> `i` becomes 1, `j` advances.
  - Skips `'h'`, `'b'`. Matches `'b'` at index 2 -> `i` becomes 2, `j` advances.
  - Skips `'g'`. Matches `'c'` at index 4 -> `i` becomes 3, loop terminates because `i == s.length()`.
  - Returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is a greedy approach optimal here?
   (Because order matters and no backtracking is required, matching each character as early as possible in `t`
   leaves the maximum remaining space for subsequent characters in `s`.)
2. What happens if `s` is an empty string?
   (The loop terminates immediately with `i = 0 == s.length()`, correctly returning `true` since an empty string
   is always a valid subsequence of any string.)

Greedily match characters of s in t while maintaining relative order
If pointer i reaches the end of s, all characters were successfully found in order
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "abc"

index : 0 1 2
value : a b c
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `s = "abc"`, `t = "ahbgdc"`):
  - `i = 0` ('a'), `j` scans `t`: matches `'a'` at index 0 -> `i` becomes 1, `j` advances.
  - Skips `'h'`, `'b'`. Matches `'b'` at index 2 -> `i` becomes 2, `j` advances.
  - Skips `'g'`. Matches `'c'` at index 4 -> `i` becomes 3, loop terminates because `i == s.length()`.
  - Returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is a greedy approach optimal here?
   (Because order matters and no backtracking is required, matching each character as early as possible in `t`
   leaves the maximum remaining space for subsequent characters in `s`.)
2. What happens if `s` is an empty string?
   (The loop terminates immediately with `i = 0 == s.length()`, correctly returning `true` since an empty string
   is always a valid subsequence of any string.)

Greedily match characters of s in t while maintaining relative order
If pointer i reaches the end of s, all characters were successfully found in order
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(\|t\|) - At most a single linear pass through string `t` (where `\|t\|` is the length of `t`). |
| Space: O(1) - Constant auxiliary space using only two integer pointers. |

### Exact solution code

<details>
<summary>Open `P31_IsSubsequence.java`</summary>

```java
package DSA.twopointers;

/**
 * ============================================================================
 * [31 / 34] - IS SUBSEQUENCE (LeetCode 392)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given two strings `s` and `t`, return `true` if `s` is a subsequence of `t`, or `false` otherwise.
 * A subsequence of a string is a new string formed from the original string by deleting
 * some (or none) characters without disturbing the relative positions of the remaining characters.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Combinatorial Approach:
 *    - Generate all possible subsequences of `t` and check if any match `s`.
 *    - Extremely inefficient ($O(2^n)$ time), leading to immediate Time Limit Exceeded (TLE).
 *
 * 2. Optimal Greedy Two-Pointer Scanning Approach (O(|t|) Time | O(1) Space):
 *    - **The Core Insight:** We can match characters greedily from left to right using two independent pointers:
 *      `i` for string `s` and `j` for string `t`.
 *    - **Step 1:** Iterate through string `t` using pointer `j`.
 *    - **Step 2:** If `s.charAt(i) == t.charAt(j)`, we have found the current required character of `s`,
 *      so advance pointer `i++`.
 *    - **Step 3:** Always increment `j++` to continue scanning through `t`.
 *    - **Step 4:** If pointer `i` reaches `s.length()`, it proves that all characters of `s` were found in their correct relative order.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(|t|) - At most a single linear pass through string `t` (where `|t|` is the length of `t`).
 * - Space: O(1) - Constant auxiliary space using only two integer pointers.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `s = "abc"`, `t = "ahbgdc"`
 * - Expected Result: `true`
 *
 * VISUAL DRY RUN (for `s = "abc"`, `t = "ahbgdc"`):
 *   - `i = 0` ('a'), `j` scans `t`: matches `'a'` at index 0 -> `i` becomes 1, `j` advances.
 *   - Skips `'h'`, `'b'`. Matches `'b'` at index 2 -> `i` becomes 2, `j` advances.
 *   - Skips `'g'`. Matches `'c'` at index 4 -> `i` becomes 3, loop terminates because `i == s.length()`.
 *   - Returns `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is a greedy approach optimal here?
 *    (Because order matters and no backtracking is required, matching each character as early as possible in `t`
 *    leaves the maximum remaining space for subsequent characters in `s`.)
 * 2. What happens if `s` is an empty string?
 *    (The loop terminates immediately with `i = 0 == s.length()`, correctly returning `true` since an empty string
 *    is always a valid subsequence of any string.)
 */
public class P31_IsSubsequence {

    public static boolean isSubsequence(String s, String t) {
        int i = 0; // Pointer for string s
        int j = 0; // Pointer for string t

        // Greedily match characters of s in t while maintaining relative order
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        // If pointer i reaches the end of s, all characters were successfully found in order
        return i == s.length();
    }

    public static void main(String[] args) {
        System.out.println("P31 Output (abc in ahbgdc): " + isSubsequence("abc", "ahbgdc")); // Expected: true
        System.out.println("P31 Output (axc in ahbgdc): " + isSubsequence("axc", "ahbgdc")); // Expected: false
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

## 4. TWO SUM II - INPUT ARRAY IS SORTED (LeetCode 167)

**Class:** `P32_TwoSumII`
**Source:** [`P32_TwoSumII.java`](P32_TwoSumII.java)
**Pattern:** Two pointers

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[32 / 34] - TWO SUM II - INPUT ARRAY IS SORTED (LeetCode 167)

PROBLEM STATEMENT:
Given a 1-indexed array of integers `numbers` that is already sorted in non-decreasing
order, find two numbers such that they add up to a specific target number.
Return the 1-based indices `[index1, index2]` of the two numbers.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Use nested loops to check all possible pairs of numbers.
   - Inefficient: takes $O(n^2)$ time, ignoring the critical sorted property of the array.

2. Optimal Opposite-Ends Two Pointers Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** Because the array is **sorted**, we can place two pointers at opposite ends
     (`left = 0`, `right = numbers.length - 1`) and adjust them monotonically based on the current sum:
     - If `sum == target`: Return the 1-based indices `[left + 1, right + 1]`.
     - If `sum < target`: The sum is too small. The only way to increase it is to advance the `left` pointer (`left++`).
     - If `sum > target`: The sum is too large. The only way to decrease it is to decrement the `right` pointer (`right--`).
   - This guarantees that no potential candidate pairs are missed, running in a single linear pass.

COMPLEXITY:
- Time:  O(n) - Each step moves either `left` or `right` inward; at most $n$ total iterations.
- Space: O(1) - Constant auxiliary pointer space.

EXAMPLE:
- `numbers = [2, 7, 11, 15]`, `target = 9`
- Expected 1-Indexed Result: `[1, 2]`

VISUAL DRY RUN (for `[2, 7, 11, 15]`, `target = 9`):
  - `left = 0` (2), `right = 3` (15) -> sum = 17 > 9. Decrement `right` to 2.
  - `left = 0` (2), `right = 2` (11) -> sum = 13 > 9. Decrement `right` to 1.
  - `left = 0` (2), `right = 1` (7) -> sum = 9 == target. Returns `[1, 2]`.

CRITICAL THINKING CHECKPOINTS:
1. Why does moving `left` increase the sum and moving `right` decrease it?
   (Because the array is sorted in non-decreasing order, moving indices inward accesses larger values
   from the left and smaller values from the right respectively.)
2. Are there any edge cases with duplicate values in the array?
   (No, the problem guarantees a unique solution exists, and the monotonic nature of the two pointers
   will always land directly on the correct pair.)

Expected: [1, 2]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[2, 7, 11, 15]`, `target = 9`):
  - `left = 0` (2), `right = 3` (15) -> sum = 17 > 9. Decrement `right` to 2.
  - `left = 0` (2), `right = 2` (11) -> sum = 13 > 9. Decrement `right` to 1.
  - `left = 0` (2), `right = 1` (7) -> sum = 9 == target. Returns `[1, 2]`.

CRITICAL THINKING CHECKPOINTS:
1. Why does moving `left` increase the sum and moving `right` decrease it?
   (Because the array is sorted in non-decreasing order, moving indices inward accesses larger values
   from the left and smaller values from the right respectively.)
2. Are there any edge cases with duplicate values in the array?
   (No, the problem guarantees a unique solution exists, and the monotonic nature of the two pointers
   will always land directly on the correct pair.)

Expected: [1, 2]
```

#### Pattern lens

`left -> ... <- right` shows the active range. Move one pointer only after explaining why every skipped position cannot be the answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Each step moves either `left` or `right` inward; at most $n$ total iterations. |
| Space: O(1) - Constant auxiliary pointer space. |

### Exact solution code

<details>
<summary>Open `P32_TwoSumII.java`</summary>

```java
package DSA.twopointers;

import java.util.Arrays;

/**
 * ============================================================================
 * [32 / 34] - TWO SUM II - INPUT ARRAY IS SORTED (LeetCode 167)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a 1-indexed array of integers `numbers` that is already sorted in non-decreasing
 * order, find two numbers such that they add up to a specific target number.
 * Return the 1-based indices `[index1, index2]` of the two numbers.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Use nested loops to check all possible pairs of numbers.
 *    - Inefficient: takes $O(n^2)$ time, ignoring the critical sorted property of the array.
 *
 * 2. Optimal Opposite-Ends Two Pointers Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Because the array is **sorted**, we can place two pointers at opposite ends
 *      (`left = 0`, `right = numbers.length - 1`) and adjust them monotonically based on the current sum:
 *      - If `sum == target`: Return the 1-based indices `[left + 1, right + 1]`.
 *      - If `sum < target`: The sum is too small. The only way to increase it is to advance the `left` pointer (`left++`).
 *      - If `sum > target`: The sum is too large. The only way to decrease it is to decrement the `right` pointer (`right--`).
 *    - This guarantees that no potential candidate pairs are missed, running in a single linear pass.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Each step moves either `left` or `right` inward; at most $n$ total iterations.
 * - Space: O(1) - Constant auxiliary pointer space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `numbers = [2, 7, 11, 15]`, `target = 9`
 * - Expected 1-Indexed Result: `[1, 2]`
 *
 * VISUAL DRY RUN (for `[2, 7, 11, 15]`, `target = 9`):
 *   - `left = 0` (2), `right = 3` (15) -> sum = 17 > 9. Decrement `right` to 2.
 *   - `left = 0` (2), `right = 2` (11) -> sum = 13 > 9. Decrement `right` to 1.
 *   - `left = 0` (2), `right = 1` (7) -> sum = 9 == target. Returns `[1, 2]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does moving `left` increase the sum and moving `right` decrease it?
 *    (Because the array is sorted in non-decreasing order, moving indices inward accesses larger values
 *    from the left and smaller values from the right respectively.)
 * 2. Are there any edge cases with duplicate values in the array?
 *    (No, the problem guarantees a unique solution exists, and the monotonic nature of the two pointers
 *    will always land directly on the correct pair.)
 */
public class P32_TwoSumII {

    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[]{left + 1, right + 1}; // Return 1-indexed positions as required
            } else if (sum < target) {
                left++; // Sum is too small; increase left pointer
            } else {
                right--; // Sum is too large; decrease right pointer
            }
        }

        return new int[]{-1, -1}; // Fallback (though a valid solution is guaranteed by constraints)
    }

    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        System.out.println("P32 Output: " + Arrays.toString(twoSum(numbers, target)));
        // Expected: [1, 2]
    }
}
```

</details>

### Debugging checkpoints

1. Log both pointers and the values they reference.
2. Explain why the selected pointer movement cannot skip a solution.
3. Check equal values, boundary pointers, and no-solution input.
4. Confirm whether the input is allowed to be modified.

---

## 5. CONTAINER WITH MOST WATER (LeetCode 11)

**Class:** `P33_ContainerWithMostWater`
**Source:** [`P33_ContainerWithMostWater.java`](P33_ContainerWithMostWater.java)
**Pattern:** Two pointers

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[33 / 34] - CONTAINER WITH MOST WATER (LeetCode 11)

PROBLEM STATEMENT:
Given an integer array `height` of length `n`, find two lines that together with
the x-axis form a container, such that the container contains the most water.
Return the maximum amount of water a container can store.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Check all possible pairs of lines to calculate every potential container area.
   - Inefficient: takes $O(n^2)$ time, resulting in TLE for large arrays.

2. Optimal Opposite-Ends Greedy Two Pointers Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** The area of any container is defined by `width * min(height[left], height[right])`.
     If we start with maximum width (`left = 0`, `right = n - 1`), moving either pointer inward reduces the width by 1.
   - If we move the *taller* line, the new area can **never** exceed the current maximum because the bottleneck
     (the `min` height) was already constrained by the shorter line, and the width has now shrunk.
   - Therefore, the **only** way to potentially find a larger area is to discard the shorter line in hopes of finding
     a taller one. Thus, we always move whichever pointer is strictly shorter inward.

COMPLEXITY:
- Time:  O(n) - Left and right pointers converge inward in a single linear scan.
- Space: O(1) - Constant auxiliary pointer space.

EXAMPLE:
- `height = [1, 8, 6, 2, 5, 4, 8, 3, 7]`
- Expected Maximum Area: `49` (formed between height 8 at index 1 and height 7 at index 8)

VISUAL DRY RUN (for `[1, 8, 6, 2, 5, 4, 8, 3, 7]`):
  - Start with `left = 0` (1) and `right = 8` (7) -> area = `min(1, 7) * 8 = 8`. Move `left++` (shorter side).
  - `left = 1` (8) and `right = 8` (7) -> area = `min(8, 7) * 7 = 49`. Max updates to 49. Move `right--` (shorter side).
  - Continue shrinking the shorter side; no subsequent combination exceeds 49. Returns `49`.

CRITICAL THINKING CHECKPOINTS:
1. Why does moving the taller pointer inward guarantee we won't miss a better solution?
   (Because the container's height is strictly limited by the shorter of the two lines. Moving the taller line
   keeps or worsens the bottleneck while strictly decreasing the width, meaning the area can only shrink.)
2. What happens if both lines have equal heights?
   (Moving either pointer is safe because neither can improve the bottleneck alone, though moving either
   maintains forward progress through the array.)

Greedily shift the shorter line inward to search for a taller bottleneck
Expected: 49 (between height 8 at idx 1 and height 7 at idx 8)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[1, 8, 6, 2, 5, 4, 8, 3, 7]`):
  - Start with `left = 0` (1) and `right = 8` (7) -> area = `min(1, 7) * 8 = 8`. Move `left++` (shorter side).
  - `left = 1` (8) and `right = 8` (7) -> area = `min(8, 7) * 7 = 49`. Max updates to 49. Move `right--` (shorter side).
  - Continue shrinking the shorter side; no subsequent combination exceeds 49. Returns `49`.

CRITICAL THINKING CHECKPOINTS:
1. Why does moving the taller pointer inward guarantee we won't miss a better solution?
   (Because the container's height is strictly limited by the shorter of the two lines. Moving the taller line
   keeps or worsens the bottleneck while strictly decreasing the width, meaning the area can only shrink.)
2. What happens if both lines have equal heights?
   (Moving either pointer is safe because neither can improve the bottleneck alone, though moving either
   maintains forward progress through the array.)

Greedily shift the shorter line inward to search for a taller bottleneck
Expected: 49 (between height 8 at idx 1 and height 7 at idx 8)
```

#### Pattern lens

`left -> ... <- right` shows the active range. Move one pointer only after explaining why every skipped position cannot be the answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Left and right pointers converge inward in a single linear scan. |
| Space: O(1) - Constant auxiliary pointer space. |

### Exact solution code

<details>
<summary>Open `P33_ContainerWithMostWater.java`</summary>

```java
package DSA.twopointers;

/**
 * ============================================================================
 * [33 / 34] - CONTAINER WITH MOST WATER (LeetCode 11)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an integer array `height` of length `n`, find two lines that together with
 * the x-axis form a container, such that the container contains the most water.
 * Return the maximum amount of water a container can store.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Check all possible pairs of lines to calculate every potential container area.
 *    - Inefficient: takes $O(n^2)$ time, resulting in TLE for large arrays.
 *
 * 2. Optimal Opposite-Ends Greedy Two Pointers Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** The area of any container is defined by `width * min(height[left], height[right])`.
 *      If we start with maximum width (`left = 0`, `right = n - 1`), moving either pointer inward reduces the width by 1.
 *    - If we move the *taller* line, the new area can **never** exceed the current maximum because the bottleneck
 *      (the `min` height) was already constrained by the shorter line, and the width has now shrunk.
 *    - Therefore, the **only** way to potentially find a larger area is to discard the shorter line in hopes of finding
 *      a taller one. Thus, we always move whichever pointer is strictly shorter inward.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Left and right pointers converge inward in a single linear scan.
 * - Space: O(1) - Constant auxiliary pointer space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `height = [1, 8, 6, 2, 5, 4, 8, 3, 7]`
 * - Expected Maximum Area: `49` (formed between height 8 at index 1 and height 7 at index 8)
 *
 * VISUAL DRY RUN (for `[1, 8, 6, 2, 5, 4, 8, 3, 7]`):
 *   - Start with `left = 0` (1) and `right = 8` (7) -> area = `min(1, 7) * 8 = 8`. Move `left++` (shorter side).
 *   - `left = 1` (8) and `right = 8` (7) -> area = `min(8, 7) * 7 = 49`. Max updates to 49. Move `right--` (shorter side).
 *   - Continue shrinking the shorter side; no subsequent combination exceeds 49. Returns `49`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does moving the taller pointer inward guarantee we won't miss a better solution?
 *    (Because the container's height is strictly limited by the shorter of the two lines. Moving the taller line
 *    keeps or worsens the bottleneck while strictly decreasing the width, meaning the area can only shrink.)
 * 2. What happens if both lines have equal heights?
 *    (Moving either pointer is safe because neither can improve the bottleneck alone, though moving either
 *    maintains forward progress through the array.)
 */
public class P33_ContainerWithMostWater {

    public static int maxArea(int[] height) {
        if (height == null || height.length < 2) return 0;

        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int currentArea = width * Math.min(height[left], height[right]);
            maxWater = Math.max(maxWater, currentArea);

            // Greedily shift the shorter line inward to search for a taller bottleneck
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("P33 Output: " + maxArea(heights));
        // Expected: 49 (between height 8 at idx 1 and height 7 at idx 8)
    }
}
```

</details>

### Debugging checkpoints

1. Log both pointers and the values they reference.
2. Explain why the selected pointer movement cannot skip a solution.
3. Check equal values, boundary pointers, and no-solution input.
4. Confirm whether the input is allowed to be modified.

---

## 6. 3SUM (LeetCode 15)

**Class:** `P34_ThreeSum`
**Source:** [`P34_ThreeSum.java`](P34_ThreeSum.java)
**Pattern:** Two pointers

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[34 / 34] - 3SUM (LeetCode 15)

PROBLEM STATEMENT:
Given an integer array `nums`, return all the triplets `[nums[i], nums[j], nums[k]]`
such that `i != j`, `i != k`, and `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.
Notice that the solution set must not contain duplicate triplets.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Use three nested loops to check all possible triplets, then use a HashSet to filter out duplicate configurations.
   - Inefficient: takes $O(n^3)$ time and leads to Time Limit Exceeded (TLE).

2. Optimal Sorting + Two-Pointer Convergence Approach (O(n^2) Time | O(log n) to O(n) Space):
   - **The Core Insight:** By sorting the array in ascending order, we can fix the first element `nums[i]`
     and reduce the problem into a classic **Two Sum II** search for the remaining two elements using inward-moving pointers.
   - **Step 1:** Sort `nums` ascending (`Arrays.sort(nums)`).
   - **Step 2:** Iterate through the array with index `i` up to `n - 3`:
     - **Pruning Check:** If `nums[i] > 0`, we can break early because three positive numbers can never sum to zero.
     - **Duplicate Skip:** If `i > 0 && nums[i] == nums[i - 1]`, skip the current iteration to avoid duplicate triplet sets.
   - **Step 3:** Run Two Sum II on the remaining subarray with `left = i + 1` and `right = n - 1` targeting `-nums[i]`.
     - If sum equals zero, record the triplet and advance both `left` and `right` while skipping duplicate values.

COMPLEXITY:
- Time:  O(n^2) - Sorting takes $O(n \log n)$, and the nested two-pointer scan takes $O(n^2)$ total work.
- Space: O(\log n) to O(n) - Auxiliary space required for the sorting recursion stack.

EXAMPLE:
- `nums = [-1, 0, 1, 2, -1, -4]`
- Expected Triplets: `[[-1, -1, 2], [-1, 0, 1]]`

VISUAL DRY RUN (for `[-1, 0, 1, 2, -1, -4]`):
  - Sorted array: `[-4, -1, -1, 0, 1, 2]`.
  - Fix `-4`: remaining sum targets cannot be met.
  - Fix first `-1` (at index 1): `left = 2` (`-1`), `right = 5` (`2`) -> sum = 0. Records `[-1, -1, 2]`.
    Advances pointers past duplicates. Next finds `[-1, 0, 1]`.
  - Skips the duplicate second `-1` at index 2. Returns final unique result list.

CRITICAL THINKING CHECKPOINTS:
1. Why is sorting a prerequisite for this two-pointer approach?
   (Sorting ensures that elements are arranged monotonically, allowing us to safely increment `left`
   to increase the sum or decrement `right` to decrease it in linear time.)
2. Why must we skip duplicate values for both the fixed outer element and the inner pointers?
   (To strictly satisfy the problem constraint that the solution set must not contain duplicate triplets
   (e.g., preventing the exact same combination from being appended multiple times).)

Step 1: Sort array ascending to enable two-pointer convergence and duplicate skipping
Step 2: Fix the first element nums[i] one by one
Pruning: if the smallest fixed number is positive, sum can never equal zero
Skip duplicate values for the first element to avoid duplicate triplets
Step 3: Run Two Sum II on the remainder of the array
Skip duplicate values for the second and third elements
Expected: [[-1, -1, 2], [-1, 0, 1]]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[-1, 0, 1, 2, -1, -4]`):
  - Sorted array: `[-4, -1, -1, 0, 1, 2]`.
  - Fix `-4`: remaining sum targets cannot be met.
  - Fix first `-1` (at index 1): `left = 2` (`-1`), `right = 5` (`2`) -> sum = 0. Records `[-1, -1, 2]`.
    Advances pointers past duplicates. Next finds `[-1, 0, 1]`.
  - Skips the duplicate second `-1` at index 2. Returns final unique result list.

CRITICAL THINKING CHECKPOINTS:
1. Why is sorting a prerequisite for this two-pointer approach?
   (Sorting ensures that elements are arranged monotonically, allowing us to safely increment `left`
   to increase the sum or decrement `right` to decrease it in linear time.)
2. Why must we skip duplicate values for both the fixed outer element and the inner pointers?
   (To strictly satisfy the problem constraint that the solution set must not contain duplicate triplets
   (e.g., preventing the exact same combination from being appended multiple times).)

Step 1: Sort array ascending to enable two-pointer convergence and duplicate skipping
Step 2: Fix the first element nums[i] one by one
Pruning: if the smallest fixed number is positive, sum can never equal zero
Skip duplicate values for the first element to avoid duplicate triplets
Step 3: Run Two Sum II on the remainder of the array
Skip duplicate values for the second and third elements
Expected: [[-1, -1, 2], [-1, 0, 1]]
```

#### Pattern lens

`left -> ... <- right` shows the active range. Move one pointer only after explaining why every skipped position cannot be the answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n^2) - Sorting takes $O(n \log n)$, and the nested two-pointer scan takes $O(n^2)$ total work. |
| Space: O(\log n) to O(n) - Auxiliary space required for the sorting recursion stack. |

### Exact solution code

<details>
<summary>Open `P34_ThreeSum.java`</summary>

```java
package DSA.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================================
 * [34 / 34] - 3SUM (LeetCode 15)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an integer array `nums`, return all the triplets `[nums[i], nums[j], nums[k]]`
 * such that `i != j`, `i != k`, and `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.
 * Notice that the solution set must not contain duplicate triplets.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Use three nested loops to check all possible triplets, then use a HashSet to filter out duplicate configurations.
 *    - Inefficient: takes $O(n^3)$ time and leads to Time Limit Exceeded (TLE).
 *
 * 2. Optimal Sorting + Two-Pointer Convergence Approach (O(n^2) Time | O(log n) to O(n) Space):
 *    - **The Core Insight:** By sorting the array in ascending order, we can fix the first element `nums[i]`
 *      and reduce the problem into a classic **Two Sum II** search for the remaining two elements using inward-moving pointers.
 *    - **Step 1:** Sort `nums` ascending (`Arrays.sort(nums)`).
 *    - **Step 2:** Iterate through the array with index `i` up to `n - 3`:
 *      - **Pruning Check:** If `nums[i] > 0`, we can break early because three positive numbers can never sum to zero.
 *      - **Duplicate Skip:** If `i > 0 && nums[i] == nums[i - 1]`, skip the current iteration to avoid duplicate triplet sets.
 *    - **Step 3:** Run Two Sum II on the remaining subarray with `left = i + 1` and `right = n - 1` targeting `-nums[i]`.
 *      - If sum equals zero, record the triplet and advance both `left` and `right` while skipping duplicate values.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n^2) - Sorting takes $O(n \log n)$, and the nested two-pointer scan takes $O(n^2)$ total work.
 * - Space: O(\log n) to O(n) - Auxiliary space required for the sorting recursion stack.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `nums = [-1, 0, 1, 2, -1, -4]`
 * - Expected Triplets: `[[-1, -1, 2], [-1, 0, 1]]`
 *
 * VISUAL DRY RUN (for `[-1, 0, 1, 2, -1, -4]`):
 *   - Sorted array: `[-4, -1, -1, 0, 1, 2]`.
 *   - Fix `-4`: remaining sum targets cannot be met.
 *   - Fix first `-1` (at index 1): `left = 2` (`-1`), `right = 5` (`2`) -> sum = 0. Records `[-1, -1, 2]`.
 *     Advances pointers past duplicates. Next finds `[-1, 0, 1]`.
 *   - Skips the duplicate second `-1` at index 2. Returns final unique result list.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is sorting a prerequisite for this two-pointer approach?
 *    (Sorting ensures that elements are arranged monotonically, allowing us to safely increment `left`
 *    to increase the sum or decrement `right` to decrease it in linear time.)
 * 2. Why must we skip duplicate values for both the fixed outer element and the inner pointers?
 *    (To strictly satisfy the problem constraint that the solution set must not contain duplicate triplets
 *    (e.g., preventing the exact same combination from being appended multiple times).)
 */
public class P34_ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3) return result;

        // Step 1: Sort array ascending to enable two-pointer convergence and duplicate skipping
        Arrays.sort(nums);

        // Step 2: Fix the first element nums[i] one by one
        for (int i = 0; i < nums.length - 2; i++) {
            // Pruning: if the smallest fixed number is positive, sum can never equal zero
            if (nums[i] > 0) break;

            // Skip duplicate values for the first element to avoid duplicate triplets
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Step 3: Run Two Sum II on the remainder of the array
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicate values for the second and third elements
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++; // Sum is too small; advance left pointer
                } else {
                    right--; // Sum is too large; decrement right pointer
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        System.out.println("P34 Output: " + threeSum(nums));
        // Expected: [[-1, -1, 2], [-1, 0, 1]]
    }
}
```

</details>

### Debugging checkpoints

1. Log both pointers and the values they reference.
2. Explain why the selected pointer movement cannot skip a solution.
3. Check equal values, boundary pointers, and no-solution input.
4. Confirm whether the input is allowed to be modified.

---
