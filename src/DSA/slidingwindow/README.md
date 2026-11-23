# Sliding Window Problems: Visual Problem Guide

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
| 1 | MINIMUM SIZE SUBARRAY SUM (LeetCode 209) | [`P35_MinimumSizeSubarraySum.java`](P35_MinimumSizeSubarraySum.java) | Dynamic programming |
| 2 | LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS (LeetCode 3) | [`P36_LongestSubstringWithoutRepeatingCharacters.java`](P36_LongestSubstringWithoutRepeatingCharacters.java) | Array, string, or simulation |
| 3 | SUBSTRING WITH CONCATENATION OF ALL WORDS (LeetCode 30) | [`P37_SubstringWithConcatenationOfAllWords.java`](P37_SubstringWithConcatenationOfAllWords.java) | Array, string, or simulation |
| 4 | MINIMUM WINDOW SUBSTRING (LeetCode 76) | [`P38_MinimumWindowSubstring.java`](P38_MinimumWindowSubstring.java) | Array, string, or simulation |

---

## 1. MINIMUM SIZE SUBARRAY SUM (LeetCode 209)

**Class:** `P35_MinimumSizeSubarraySum`
**Source:** [`P35_MinimumSizeSubarraySum.java`](P35_MinimumSizeSubarraySum.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[35 / 38] - MINIMUM SIZE SUBARRAY SUM (LeetCode 209)

PROBLEM STATEMENT:
Given an array of positive integers `nums` and a positive integer `target`, return
the minimal length of a subarray whose sum is greater than or equal to `target`.
If there is no such subarray, return `0` instead.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Check all possible subarrays using nested loops to compute their sums.
   - Inefficient: takes $O(n^2)$ or $O(n^3)$ time, which will TLE (Time Limit Exceeded) for large inputs.

2. Optimal Variable-Size Sliding Window (Shrinkable Window) Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** Because all numbers in `nums` are **positive**, adding elements monotonically
     increases the window sum, and removing elements from the left monotonically decreases it.
   - **Step 1 (Expand):** Expand the window to the right by adding `nums[right]` to a running `currentSum`.
   - **Step 2 (Contract):** As long as `currentSum >= target`, update the minimum length found so far
     (`minLength = Math.min(minLength, right - left + 1)`), and then shrink the window from the left
     (`currentSum -= nums[left++]`) to find the tightest possible valid subarray.
   - **Step 3:** Because each element is added once and removed at most once, total operations are strictly linear.

COMPLEXITY:
- Time:  O(n) - Both the `right` and `left` pointers traverse the array at most once.
- Space: O(1) - Constant auxiliary tracking space.

EXAMPLE:
- `target = 7`, `nums = [2, 3, 1, 2, 4, 3]`
- Expected Minimum Length: `2` (corresponding to subarray `[4, 3]`)

VISUAL DRY RUN:
  - Expand `right` pointer, sums accumulate: `2`, `5`, `6`, `8`.
  - At `right = 3`, `currentSum >= target` (8 >= 7). Update length to 4. Shrink from left (`left` moves to 1), sum becomes 6.
  - Continue expanding and shrinking: when window hits `[4, 3]`, sum is 7, length is 2 (new minimum).
  - Final minimum length returned is `2`.

CRITICAL THINKING CHECKPOINTS:
1. Why does this sliding window approach require all numbers to be positive?
   (If negative numbers were allowed, adding an element could *decrease* the sum, meaning expanding the window
   would no longer guarantee a monotonic increase, breaking the shrinkable sliding window invariant.)
2. What edge cases are handled correctly?
   (If no subarray sums up to or exceeds the target, `minLength` remains `Integer.MAX_VALUE`,
   triggering the ternary operator to return `0` cleanly.)

Expand the window to the right
Contract the window from the left while the sum meets or exceeds the target
Return 0 if no valid subarray was found
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Expand `right` pointer, sums accumulate: `2`, `5`, `6`, `8`.
  - At `right = 3`, `currentSum >= target` (8 >= 7). Update length to 4. Shrink from left (`left` moves to 1), sum becomes 6.
  - Continue expanding and shrinking: when window hits `[4, 3]`, sum is 7, length is 2 (new minimum).
  - Final minimum length returned is `2`.

CRITICAL THINKING CHECKPOINTS:
1. Why does this sliding window approach require all numbers to be positive?
   (If negative numbers were allowed, adding an element could *decrease* the sum, meaning expanding the window
   would no longer guarantee a monotonic increase, breaking the shrinkable sliding window invariant.)
2. What edge cases are handled correctly?
   (If no subarray sums up to or exceeds the target, `minLength` remains `Integer.MAX_VALUE`,
   triggering the ternary operator to return `0` cleanly.)

Expand the window to the right
Contract the window from the left while the sum meets or exceeds the target
Return 0 if no valid subarray was found
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Both the `right` and `left` pointers traverse the array at most once. |
| Space: O(1) - Constant auxiliary tracking space. |

### Exact solution code

<details>
<summary>Open `P35_MinimumSizeSubarraySum.java`</summary>

```java
package DSA.slidingwindow;

/**
 * ============================================================================
 * [35 / 38] - MINIMUM SIZE SUBARRAY SUM (LeetCode 209)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an array of positive integers `nums` and a positive integer `target`, return
 * the minimal length of a subarray whose sum is greater than or equal to `target`.
 * If there is no such subarray, return `0` instead.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Check all possible subarrays using nested loops to compute their sums.
 *    - Inefficient: takes $O(n^2)$ or $O(n^3)$ time, which will TLE (Time Limit Exceeded) for large inputs.
 *
 * 2. Optimal Variable-Size Sliding Window (Shrinkable Window) Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Because all numbers in `nums` are **positive**, adding elements monotonically
 *      increases the window sum, and removing elements from the left monotonically decreases it.
 *    - **Step 1 (Expand):** Expand the window to the right by adding `nums[right]` to a running `currentSum`.
 *    - **Step 2 (Contract):** As long as `currentSum >= target`, update the minimum length found so far
 *      (`minLength = Math.min(minLength, right - left + 1)`), and then shrink the window from the left
 *      (`currentSum -= nums[left++]`) to find the tightest possible valid subarray.
 *    - **Step 3:** Because each element is added once and removed at most once, total operations are strictly linear.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Both the `right` and `left` pointers traverse the array at most once.
 * - Space: O(1) - Constant auxiliary tracking space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `target = 7`, `nums = [2, 3, 1, 2, 4, 3]`
 * - Expected Minimum Length: `2` (corresponding to subarray `[4, 3]`)
 *
 * VISUAL DRY RUN:
 *   - Expand `right` pointer, sums accumulate: `2`, `5`, `6`, `8`.
 *   - At `right = 3`, `currentSum >= target` (8 >= 7). Update length to 4. Shrink from left (`left` moves to 1), sum becomes 6.
 *   - Continue expanding and shrinking: when window hits `[4, 3]`, sum is 7, length is 2 (new minimum).
 *   - Final minimum length returned is `2`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does this sliding window approach require all numbers to be positive?
 *    (If negative numbers were allowed, adding an element could *decrease* the sum, meaning expanding the window
 *    would no longer guarantee a monotonic increase, breaking the shrinkable sliding window invariant.)
 * 2. What edge cases are handled correctly?
 *    (If no subarray sums up to or exceeds the target, `minLength` remains `Integer.MAX_VALUE`,
 *    triggering the ternary operator to return `0` cleanly.)
 */
public class P35_MinimumSizeSubarraySum {

    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int currentSum = 0;
        int minLength = Integer.MAX_VALUE;

        // Expand the window to the right
        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            // Contract the window from the left while the sum meets or exceeds the target
            while (currentSum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                currentSum -= nums[left];
                left++;
            }
        }

        // Return 0 if no valid subarray was found
        return (minLength == Integer.MAX_VALUE) ? 0 : minLength;
    }

    public static void main(String[] args) {
        int target1 = 7;
        int[] nums1 = {2, 3, 1, 2, 4, 3};
        System.out.println("P35 Output (Test 1): " + minSubArrayLen(target1, nums1)); // Expected: 2 ([4, 3])

        int target2 = 4;
        int[] nums2 = {1, 4, 4};
        System.out.println("P35 Output (Test 2): " + minSubArrayLen(target2, nums2)); // Expected: 1 ([4])

        int target3 = 11;
        int[] nums3 = {1, 1, 1, 1, 1, 1, 1, 1};
        System.out.println("P35 Output (Test 3): " + minSubArrayLen(target3, nums3)); // Expected: 0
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

## 2. LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS (LeetCode 3)

**Class:** `P36_LongestSubstringWithoutRepeatingCharacters`
**Source:** [`P36_LongestSubstringWithoutRepeatingCharacters.java`](P36_LongestSubstringWithoutRepeatingCharacters.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[36 / 38] - LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS (LeetCode 3)

PROBLEM STATEMENT:
Given a string `s`, find the length of the longest substring without duplicate characters.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / HashSet Approach:
   - Use a HashSet to track characters in the current window and shrink `left` one step at a time
     whenever a duplicate is encountered.
   - Valid, but can take up to $2n$ steps as `left` creeps forward incrementally.

2. Optimal Sliding Window with Last-Seen Index Lookup (O(n) Time | O(1) Space):
   - **The Core Insight:** Instead of advancing `left` incrementally, we can track the **last seen index**
     of each character directly using an integer lookup array (`lastSeen[128]` initialized to `-1`).
   - **Step 1:** When encountering character `c` at index `right`, check if it was seen *inside* our current window
     (`lastSeen[c] >= left`).
   - **Step 2:** If it is inside the window, jump `left` **directly** to `lastSeen[c] + 1` in O(1) time,
     effectively skipping all characters before the duplicate in one leap.
   - **Step 3:** Update `lastSeen[c] = right` and maximize the window length: `maxLength = Math.max(maxLength, right - left + 1)`.

COMPLEXITY:
- Time:  O(n) - Single linear pass over string `s`, with `left` pointer jumping forward monotonically.
- Space: O(1) - Fixed ASCII direct-address lookup table of size 128 requires constant auxiliary space.

EXAMPLE:
- String: `"abcabcbb"`
- Expected Longest Length: `3` (corresponding to substring `"abc"`)

VISUAL DRY RUN (for `"abcabcbb"`):
  - Window expands: `a`, `b`, `c` (length = 3).
  - At next `'a'` (`right = 3`), `lastSeen['a']` is `0`, which is `>= left` (`0`).
  - `left` jumps directly to `0 + 1 = 1`. Window becomes `"bca"`.
  - Process continues similarly; peak maximum length remains `3`.

CRITICAL THINKING CHECKPOINTS:
1. Why must we check `lastSeen[c] >= left` instead of just checking if `lastSeen[c] != -1`?
   (Because a character might have appeared earlier in the string *outside* our current active window
   (to the left of `left`). If we didn't check the boundary, an old character index would incorrectly pull
   `left` backwards, breaking the active window invariant.)
2. Why is an array of size 128 sufficient for this problem?
   (Standard ASCII characters span values from 0 to 127, making a fixed 128-element integer array
   faster and more memory-efficient than a generic HashMap wrapper.)

Direct-address table to store the last seen index of each ASCII character
If the character was seen inside the current window, jump left past its prior position
Update the last seen index for the character and record the max window length
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "abcabcbb"

index : 0 1 2 3 4 5 6 7
value : a b c a b c b b
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `"abcabcbb"`):
  - Window expands: `a`, `b`, `c` (length = 3).
  - At next `'a'` (`right = 3`), `lastSeen['a']` is `0`, which is `>= left` (`0`).
  - `left` jumps directly to `0 + 1 = 1`. Window becomes `"bca"`.
  - Process continues similarly; peak maximum length remains `3`.

CRITICAL THINKING CHECKPOINTS:
1. Why must we check `lastSeen[c] >= left` instead of just checking if `lastSeen[c] != -1`?
   (Because a character might have appeared earlier in the string *outside* our current active window
   (to the left of `left`). If we didn't check the boundary, an old character index would incorrectly pull
   `left` backwards, breaking the active window invariant.)
2. Why is an array of size 128 sufficient for this problem?
   (Standard ASCII characters span values from 0 to 127, making a fixed 128-element integer array
   faster and more memory-efficient than a generic HashMap wrapper.)

Direct-address table to store the last seen index of each ASCII character
If the character was seen inside the current window, jump left past its prior position
Update the last seen index for the character and record the max window length
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass over string `s`, with `left` pointer jumping forward monotonically. |
| Space: O(1) - Fixed ASCII direct-address lookup table of size 128 requires constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P36_LongestSubstringWithoutRepeatingCharacters.java`</summary>

```java
package DSA.slidingwindow;

import java.util.Arrays;

/**
 * ============================================================================
 * [36 / 38] - LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS (LeetCode 3)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a string `s`, find the length of the longest substring without duplicate characters.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / HashSet Approach:
 *    - Use a HashSet to track characters in the current window and shrink `left` one step at a time
 *      whenever a duplicate is encountered.
 *    - Valid, but can take up to $2n$ steps as `left` creeps forward incrementally.
 *
 * 2. Optimal Sliding Window with Last-Seen Index Lookup (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Instead of advancing `left` incrementally, we can track the **last seen index**
 *      of each character directly using an integer lookup array (`lastSeen[128]` initialized to `-1`).
 *    - **Step 1:** When encountering character `c` at index `right`, check if it was seen *inside* our current window
 *      (`lastSeen[c] >= left`).
 *    - **Step 2:** If it is inside the window, jump `left` **directly** to `lastSeen[c] + 1` in O(1) time,
 *      effectively skipping all characters before the duplicate in one leap.
 *    - **Step 3:** Update `lastSeen[c] = right` and maximize the window length: `maxLength = Math.max(maxLength, right - left + 1)`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass over string `s`, with `left` pointer jumping forward monotonically.
 * - Space: O(1) - Fixed ASCII direct-address lookup table of size 128 requires constant auxiliary space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - String: `"abcabcbb"`
 * - Expected Longest Length: `3` (corresponding to substring `"abc"`)
 *
 * VISUAL DRY RUN (for `"abcabcbb"`):
 *   - Window expands: `a`, `b`, `c` (length = 3).
 *   - At next `'a'` (`right = 3`), `lastSeen['a']` is `0`, which is `>= left` (`0`).
 *   - `left` jumps directly to `0 + 1 = 1`. Window becomes `"bca"`.
 *   - Process continues similarly; peak maximum length remains `3`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why must we check `lastSeen[c] >= left` instead of just checking if `lastSeen[c] != -1`?
 *    (Because a character might have appeared earlier in the string *outside* our current active window
 *    (to the left of `left`). If we didn't check the boundary, an old character index would incorrectly pull
 *    `left` backwards, breaking the active window invariant.)
 * 2. Why is an array of size 128 sufficient for this problem?
 *    (Standard ASCII characters span values from 0 to 127, making a fixed 128-element integer array
 *    faster and more memory-efficient than a generic HashMap wrapper.)
 */
public class P36_LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;

        // Direct-address table to store the last seen index of each ASCII character
        int[] lastSeen = new int[128];
        Arrays.fill(lastSeen, -1);

        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If the character was seen inside the current window, jump left past its prior position
            if (lastSeen[c] >= left) {
                left = lastSeen[c] + 1;
            }

            // Update the last seen index for the character and record the max window length
            lastSeen[c] = right;
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        System.out.println("P36 Output (abcabcbb): " + lengthOfLongestSubstring("abcabcbb")); // Expected: 3 ("abc")
        System.out.println("P36 Output (bbbbb):    " + lengthOfLongestSubstring("bbbbb"));    // Expected: 1 ("b")
        System.out.println("P36 Output (pwwkew):   " + lengthOfLongestSubstring("pwwkew"));   // Expected: 3 ("wke")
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

## 3. SUBSTRING WITH CONCATENATION OF ALL WORDS (LeetCode 30)

**Class:** `P37_SubstringWithConcatenationOfAllWords`
**Source:** [`P37_SubstringWithConcatenationOfAllWords.java`](P37_SubstringWithConcatenationOfAllWords.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[37 / 38] - SUBSTRING WITH CONCATENATION OF ALL WORDS (LeetCode 30)

PROBLEM STATEMENT:
You are given a string `s` and an array of strings `words`. All words are of the
**EXACT SAME LENGTH**. Return the starting indices of all substrings in `s` that are
a concatenation of each word in `words` exactly once and without any intervening characters.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Check every substring of length `totalLen` in `s`, slice it into word chunks,
     and verify frequency matches using hash maps.
   - Inefficient: re-parses and re-hashes overlapping windows repeatedly, leading to a high time complexity.

2. Optimal Grouped Sliding Window by Offset Approach (O(wordLen * (n / wordLen)) = O(n) Time | O(k) Space):
   - **The Core Insight:** Because all words have a fixed length (`wordLen`), any valid concatenated window
     must align with one of `wordLen` starting offsets (`offset = 0, 1, ..., wordLen - 1`).
   - **Step 1:** Build a target frequency map (`targetCount`) for the words array.
   - **Step 2:** For each fixed modular `offset`, sweep through the string using a chunked sliding window
     that jumps forward by `wordLen` increments.
   - **Step 3:** Maintain a `seenCount` frequency map. If a word is valid and within target counts, increment matches.
     If a word exceeds its allowed frequency, shrink the window from the left by `wordLen` chunks.
     If an invalid word is encountered, completely reset the window and restart after the invalid chunk.
   - **Step 4:** Record the `left` index whenever `matched == numWords`.

COMPLEXITY:
- Time:  O(wordLen * (n / wordLen)) = O(n) total linear string passes and hash map lookups.
- Space: O(k) where $k$ is the total number of unique words stored in the frequency maps.

EXAMPLE:
- `s = "barfoothefoobarman"`, `words = ["foo", "bar"]`
- Expected Starting Indices: `[0, 9]`

VISUAL DRY RUN (for `offset = 0`):
  - Target counts: `{"foo": 1, "bar": 1}`. `wordLen = 3`, `numWords = 2`.
  - Reads `"bar"`, then `"foo"`. Both match target counts. `matched == 2` -> records index `0`.
  - Next chunk is `"the"` (invalid word) -> clears window and resets `left` to follow it.
  - Later reads `"foo"`, then `"bar"` starting at index `9` -> records index `9`.
  - Returns `[0, 9]`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we need to loop over `offset` from `0` to `wordLen - 1`?
   (Because words can start at any character index from 0 up to `wordLen - 1`, iterating through each possible
   modular offset ensures we don't miss valid concatenated substrings that don't begin at index 0.)
2. Why is resetting the window upon encountering an invalid word safe and efficient?
   (An invalid word breaks any contiguous concatenation sequence entirely. Resetting the window past the invalid chunk
   prevents redundant scanning over blocks that can never form a valid combination.)

Build target frequency map for words
Run the chunked sliding window for each possible modular offset
If a word occurs more times than required, contract the window from the left
If all words match the target counts, record the starting left index
Invalid word encountered: reset window state completely
Expected: [0, 9]
Expected: []
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "barfoothefoobarman"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17
value : b a r f o o t h e f o o b a r m a n
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `offset = 0`):
  - Target counts: `{"foo": 1, "bar": 1}`. `wordLen = 3`, `numWords = 2`.
  - Reads `"bar"`, then `"foo"`. Both match target counts. `matched == 2` -> records index `0`.
  - Next chunk is `"the"` (invalid word) -> clears window and resets `left` to follow it.
  - Later reads `"foo"`, then `"bar"` starting at index `9` -> records index `9`.
  - Returns `[0, 9]`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we need to loop over `offset` from `0` to `wordLen - 1`?
   (Because words can start at any character index from 0 up to `wordLen - 1`, iterating through each possible
   modular offset ensures we don't miss valid concatenated substrings that don't begin at index 0.)
2. Why is resetting the window upon encountering an invalid word safe and efficient?
   (An invalid word breaks any contiguous concatenation sequence entirely. Resetting the window past the invalid chunk
   prevents redundant scanning over blocks that can never form a valid combination.)

Build target frequency map for words
Run the chunked sliding window for each possible modular offset
If a word occurs more times than required, contract the window from the left
If all words match the target counts, record the starting left index
Invalid word encountered: reset window state completely
Expected: [0, 9]
Expected: []
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Inefficient: re-parses and re-hashes overlapping windows repeatedly, leading to a high time complexity. |
| COMPLEXITY: |
| Time: O(wordLen * (n / wordLen)) = O(n) total linear string passes and hash map lookups. |
| Space: O(k) where $k$ is the total number of unique words stored in the frequency maps. |

### Exact solution code

<details>
<summary>Open `P37_SubstringWithConcatenationOfAllWords.java`</summary>

```java
package DSA.slidingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * [37 / 38] - SUBSTRING WITH CONCATENATION OF ALL WORDS (LeetCode 30)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * You are given a string `s` and an array of strings `words`. All words are of the
 * **EXACT SAME LENGTH**. Return the starting indices of all substrings in `s` that are
 * a concatenation of each word in `words` exactly once and without any intervening characters.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Check every substring of length `totalLen` in `s`, slice it into word chunks,
 *      and verify frequency matches using hash maps.
 *    - Inefficient: re-parses and re-hashes overlapping windows repeatedly, leading to a high time complexity.
 *
 * 2. Optimal Grouped Sliding Window by Offset Approach (O(wordLen * (n / wordLen)) = O(n) Time | O(k) Space):
 *    - **The Core Insight:** Because all words have a fixed length (`wordLen`), any valid concatenated window
 *      must align with one of `wordLen` starting offsets (`offset = 0, 1, ..., wordLen - 1`).
 *    - **Step 1:** Build a target frequency map (`targetCount`) for the words array.
 *    - **Step 2:** For each fixed modular `offset`, sweep through the string using a chunked sliding window
 *      that jumps forward by `wordLen` increments.
 *    - **Step 3:** Maintain a `seenCount` frequency map. If a word is valid and within target counts, increment matches.
 *      If a word exceeds its allowed frequency, shrink the window from the left by `wordLen` chunks.
 *      If an invalid word is encountered, completely reset the window and restart after the invalid chunk.
 *    - **Step 4:** Record the `left` index whenever `matched == numWords`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(wordLen * (n / wordLen)) = O(n) total linear string passes and hash map lookups.
 * - Space: O(k) where $k$ is the total number of unique words stored in the frequency maps.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `s = "barfoothefoobarman"`, `words = ["foo", "bar"]`
 * - Expected Starting Indices: `[0, 9]`
 *
 * VISUAL DRY RUN (for `offset = 0`):
 *   - Target counts: `{"foo": 1, "bar": 1}`. `wordLen = 3`, `numWords = 2`.
 *   - Reads `"bar"`, then `"foo"`. Both match target counts. `matched == 2` -> records index `0`.
 *   - Next chunk is `"the"` (invalid word) -> clears window and resets `left` to follow it.
 *   - Later reads `"foo"`, then `"bar"` starting at index `9` -> records index `9`.
 *   - Returns `[0, 9]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we need to loop over `offset` from `0` to `wordLen - 1`?
 *    (Because words can start at any character index from 0 up to `wordLen - 1`, iterating through each possible
 *    modular offset ensures we don't miss valid concatenated substrings that don't begin at index 0.)
 * 2. Why is resetting the window upon encountering an invalid word safe and efficient?
 *    (An invalid word breaks any contiguous concatenation sequence entirely. Resetting the window past the invalid chunk
 *    prevents redundant scanning over blocks that can never form a valid combination.)
 */
public class P37_SubstringWithConcatenationOfAllWords {

    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) return result;

        int wordLen = words[0].length();
        int numWords = words.length;
        int totalLen = wordLen * numWords;
        int sLen = s.length();

        if (sLen < totalLen) return result;

        // Build target frequency map for words
        Map<String, Integer> targetCount = new HashMap<>();
        for (String w : words) {
            targetCount.put(w, targetCount.getOrDefault(w, 0) + 1);
        }

        // Run the chunked sliding window for each possible modular offset
        for (int offset = 0; offset < wordLen; offset++) {
            int left = offset;
            int right = offset;
            Map<String, Integer> seenCount = new HashMap<>();
            int matched = 0;

            while (right + wordLen <= sLen) {
                String sub = s.substring(right, right + wordLen);
                right += wordLen;

                if (targetCount.containsKey(sub)) {
                    seenCount.put(sub, seenCount.getOrDefault(sub, 0) + 1);
                    matched++;

                    // If a word occurs more times than required, contract the window from the left
                    while (seenCount.get(sub) > targetCount.get(sub)) {
                        String leftWord = s.substring(left, left + wordLen);
                        seenCount.put(leftWord, seenCount.get(leftWord) - 1);
                        matched--;
                        left += wordLen;
                    }

                    // If all words match the target counts, record the starting left index
                    if (matched == numWords) {
                        result.add(left);
                    }
                } else {
                    // Invalid word encountered: reset window state completely
                    seenCount.clear();
                    matched = 0;
                    left = right;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String s1 = "barfoothefoobarman";
        String[] words1 = {"foo", "bar"};
        System.out.println("P37 Output (Test 1): " + findSubstring(s1, words1));
        // Expected: [0, 9]

        String s2 = "wordgoodgoodgoodbestword";
        String[] words2 = {"word", "good", "best", "word"};
        System.out.println("P37 Output (Test 2): " + findSubstring(s2, words2));
        // Expected: []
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

## 4. MINIMUM WINDOW SUBSTRING (LeetCode 76)

**Class:** `P38_MinimumWindowSubstring`
**Source:** [`P38_MinimumWindowSubstring.java`](P38_MinimumWindowSubstring.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[38 / 38] - MINIMUM WINDOW SUBSTRING (LeetCode 76)

PROBLEM STATEMENT:
Given two strings `s` and `t` of lengths `m` and `n` respectively, return the minimum
window substring of `s` such that every character in `t` (including duplicates)
is included in the window. If there is no such substring, return the empty string `""`.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Check all possible substrings of `s` and verify if each contains all required character frequencies of `t`.
   - Inefficient: takes $O(m^2)$ or $O(m^3)$ time, resulting in Time Limit Exceeded (TLE).

2. Optimal Two-Array Sliding Window with Match Counter (O(m + n) Time | O(1) Space):
   - **The Core Insight:** Instead of checking validity from scratch on every window, we can dynamically
     track character frequencies using ASCII tables and a `formedChars` match counter.
   - **Step 1:** Populate `target[128]` with the required character counts from `t` and count how many
     `requiredDistinct` characters exist.
   - **Step 2 (Expand):** Expand the `right` pointer, incrementing `window[rightChar]`. If the current character's
     frequency matches its target requirement, increment `formedChars`.
   - **Step 3 (Contract):** Whenever `formedChars == requiredDistinct`, the window is valid. Record the minimum length candidate,
     then shrink from the `left` pointer while decrementing counts until the window breaks validity.

COMPLEXITY:
- Time:  O(m + n) - Linear pass to build counts for `t`, followed by `s` where each character is visited at most twice
           (once by `right`, once by `left`).
- Space: O(1) - Fixed ASCII frequency tables of size 128 require constant auxiliary space.

EXAMPLE:
- `s = "ADOBECODEBANC"`, `t = "ABC"`
- Expected Minimum Window: `"BANC"`

VISUAL DRY RUN (for `s = "ADOBECODEBANC"`, `t = "ABC"`):
  - Expand `right` until substring `"ADOBEC"` contains all targets (`A`, `B`, `C`). `formedChars == requiredDistinct` (3).
  - Shrink `left` to remove redundant prefix elements (`A`, `D`, `O`), refining the window to `"DOBEC"`.
  - Continue expanding and contracting; later, window `"BANC"` satisfies all conditions with length 4,
    which is smaller than previous valid windows. Returns `"BANC"`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we track `requiredDistinct` instead of matching total string lengths?
   (Tracking the count of *distinct* characters whose frequencies have been completely fulfilled prevents
   premature or delayed contraction when dealing with duplicate characters in `t`.)
2. What edge cases are handled automatically?
   (If `s` is shorter than `t`, or if no valid window exists, `minLen` remains `Integer.MAX_VALUE`
   and the function correctly returns an empty string `""`.)

Build target frequency array for string t
Expand window to the right
Contract window from the left while it satisfies all criteria
Return empty string if no valid window was found, otherwise extract the substring
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "ADOBECODEBANC"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12
value : A D O B E C O D E B A N C
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `s = "ADOBECODEBANC"`, `t = "ABC"`):
  - Expand `right` until substring `"ADOBEC"` contains all targets (`A`, `B`, `C`). `formedChars == requiredDistinct` (3).
  - Shrink `left` to remove redundant prefix elements (`A`, `D`, `O`), refining the window to `"DOBEC"`.
  - Continue expanding and contracting; later, window `"BANC"` satisfies all conditions with length 4,
    which is smaller than previous valid windows. Returns `"BANC"`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we track `requiredDistinct` instead of matching total string lengths?
   (Tracking the count of *distinct* characters whose frequencies have been completely fulfilled prevents
   premature or delayed contraction when dealing with duplicate characters in `t`.)
2. What edge cases are handled automatically?
   (If `s` is shorter than `t`, or if no valid window exists, `minLen` remains `Integer.MAX_VALUE`
   and the function correctly returns an empty string `""`.)

Build target frequency array for string t
Expand window to the right
Contract window from the left while it satisfies all criteria
Return empty string if no valid window was found, otherwise extract the substring
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m + n) - Linear pass to build counts for `t`, followed by `s` where each character is visited at most twice |
| Space: O(1) - Fixed ASCII frequency tables of size 128 require constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P38_MinimumWindowSubstring.java`</summary>

```java
package DSA.slidingwindow;

/**
 * ============================================================================
 * [38 / 38] - MINIMUM WINDOW SUBSTRING (LeetCode 76)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given two strings `s` and `t` of lengths `m` and `n` respectively, return the minimum
 * window substring of `s` such that every character in `t` (including duplicates)
 * is included in the window. If there is no such substring, return the empty string `""`.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Check all possible substrings of `s` and verify if each contains all required character frequencies of `t`.
 *    - Inefficient: takes $O(m^2)$ or $O(m^3)$ time, resulting in Time Limit Exceeded (TLE).
 *
 * 2. Optimal Two-Array Sliding Window with Match Counter (O(m + n) Time | O(1) Space):
 *    - **The Core Insight:** Instead of checking validity from scratch on every window, we can dynamically
 *      track character frequencies using ASCII tables and a `formedChars` match counter.
 *    - **Step 1:** Populate `target[128]` with the required character counts from `t` and count how many
 *      `requiredDistinct` characters exist.
 *    - **Step 2 (Expand):** Expand the `right` pointer, incrementing `window[rightChar]`. If the current character's
 *      frequency matches its target requirement, increment `formedChars`.
 *    - **Step 3 (Contract):** Whenever `formedChars == requiredDistinct`, the window is valid. Record the minimum length candidate,
 *      then shrink from the `left` pointer while decrementing counts until the window breaks validity.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m + n) - Linear pass to build counts for `t`, followed by `s` where each character is visited at most twice
 *            (once by `right`, once by `left`).
 * - Space: O(1) - Fixed ASCII frequency tables of size 128 require constant auxiliary space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `s = "ADOBECODEBANC"`, `t = "ABC"`
 * - Expected Minimum Window: `"BANC"`
 *
 * VISUAL DRY RUN (for `s = "ADOBECODEBANC"`, `t = "ABC"`):
 *   - Expand `right` until substring `"ADOBEC"` contains all targets (`A`, `B`, `C`). `formedChars == requiredDistinct` (3).
 *   - Shrink `left` to remove redundant prefix elements (`A`, `D`, `O`), refining the window to `"DOBEC"`.
 *   - Continue expanding and contracting; later, window `"BANC"` satisfies all conditions with length 4,
 *     which is smaller than previous valid windows. Returns `"BANC"`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we track `requiredDistinct` instead of matching total string lengths?
 *    (Tracking the count of *distinct* characters whose frequencies have been completely fulfilled prevents
 *    premature or delayed contraction when dealing with duplicate characters in `t`.)
 * 2. What edge cases are handled automatically?
 *    (If `s` is shorter than `t`, or if no valid window exists, `minLen` remains `Integer.MAX_VALUE`
 *    and the function correctly returns an empty string `""`.)
 */
public class P38_MinimumWindowSubstring {

    public static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        // Build target frequency array for string t
        int[] target = new int[128];
        int requiredDistinct = 0;
        for (char c : t.toCharArray()) {
            if (target[c] == 0) {
                requiredDistinct++;
            }
            target[c]++;
        }

        int[] window = new int[128];
        int formedChars = 0;
        int left = 0;

        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        // Expand window to the right
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            window[rightChar]++;

            if (target[rightChar] > 0 && window[rightChar] == target[rightChar]) {
                formedChars++;
            }

            // Contract window from the left while it satisfies all criteria
            while (formedChars == requiredDistinct) {
                int currentLen = right - left + 1;
                if (currentLen < minLen) {
                    minLen = currentLen;
                    minStart = left;
                }

                char leftChar = s.charAt(left);
                window[leftChar]--;
                if (target[leftChar] > 0 && window[leftChar] < target[leftChar]) {
                    formedChars--;
                }
                left++;
            }
        }

        // Return empty string if no valid window was found, otherwise extract the substring
        return (minLen == Integer.MAX_VALUE) ? "" : s.substring(minStart, minStart + minLen);
    }

    public static void main(String[] args) {
        String s1 = "ADOBECODEBANC";
        String t1 = "ABC";
        System.out.println("P38 Output (Test 1): \"" + minWindow(s1, t1) + "\""); // Expected: "BANC"

        String s2 = "a";
        String t2 = "a";
        System.out.println("P38 Output (Test 2): \"" + minWindow(s2, t2) + "\""); // Expected: "a"

        String s3 = "a";
        String t3 = "aa";
        System.out.println("P38 Output (Test 3): \"" + minWindow(s3, t3) + "\""); // Expected: ""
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
