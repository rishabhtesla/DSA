# Hash Map Problems: Visual Problem Guide

This directory contains **9 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | RANSOM NOTE (LeetCode 383) | [`P44_RansomNote.java`](P44_RansomNote.java) | Array, string, or simulation |
| 2 | ISOMORPHIC STRINGS (LeetCode 205) | [`P45_IsomorphicStrings.java`](P45_IsomorphicStrings.java) | Array, string, or simulation |
| 3 | WORD PATTERN (LeetCode 290) | [`P46_WordPattern.java`](P46_WordPattern.java) | Array, string, or simulation |
| 4 | VALID ANAGRAM (LeetCode 242) | [`P47_ValidAnagram.java`](P47_ValidAnagram.java) | Array, string, or simulation |
| 5 | GROUP ANAGRAMS (LeetCode 49) | [`P48_GroupAnagrams.java`](P48_GroupAnagrams.java) | Array, string, or simulation |
| 6 | TWO SUM (LeetCode 1) | [`P49_TwoSum.java`](P49_TwoSum.java) | Array, string, or simulation |
| 7 | HAPPY NUMBER (LeetCode 202) | [`P50_HappyNumber.java`](P50_HappyNumber.java) | Array, string, or simulation |
| 8 | CONTAINS DUPLICATE II (LeetCode 219) | [`P51_ContainsDuplicateII.java`](P51_ContainsDuplicateII.java) | Array, string, or simulation |
| 9 | LONGEST CONSECUTIVE SEQUENCE (LeetCode 128) | [`P52_LongestConsecutiveSequence.java`](P52_LongestConsecutiveSequence.java) | Array, string, or simulation |

---

## 1. RANSOM NOTE (LeetCode 383)

**Class:** `P44_RansomNote`
**Source:** [`P44_RansomNote.java`](P44_RansomNote.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[44 / 52] - RANSOM NOTE (LeetCode 383)

PROBLEM STATEMENT:
Given two strings `ransomNote` and `magazine`, return `true` if `ransomNote` can be
constructed by using the letters from `magazine`, and `false` otherwise.
Each letter in `magazine` can only be used once in `ransomNote`.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / HashMap Approach:
   - Using `HashMap<Character, Integer>` to count frequencies.
   - Valid, but incurs object allocation overhead and hash computation costs.

2. Optimal Array Frequency Table (O(m + n) Time | O(1) Space):
   - Since the inputs consist solely of lowercase English letters (`'a'` through `'z'`),
     a primitive integer array of size 26 vastly outperforms a `HashMap`.
   - **Step 1:** Early exit if `ransomNote.length() > magazine.length()` (it's physically impossible to construct).
   - **Step 2:** Count the character frequencies of `magazine` in the frequency array.
   - **Step 3:** Iterate through `ransomNote`, decrementing the respective character counts.
     If any count drops below zero, `magazine` lacks sufficient letters, so return `false` immediately.

COMPLEXITY:
- Time:  O(m + n) where `m` is the length of `ransomNote` and `n` is the length of `magazine`.
- Space: O(1) - Fixed integer array of size 26 requires constant auxiliary memory.

EXAMPLES:
- `ransomNote = "a"`, `magazine = "b"`   -> `false`
- `ransomNote = "aa"`, `magazine = "ab"`  -> `false`
- `ransomNote = "aa"`, `magazine = "aab"` -> `true`

VISUAL DRY RUN (for `ransomNote = "a"`, `magazine = "b"`):
  - Length check: `1 > 1` (false).
  - Count frequency of magazine (`"b"`): `counts['b' - 'a']` becomes 1.
  - Scan ransomNote (`"a"`):
    - index for `'a'` (`counts[0]`) is decremented from 0 to -1.
    - `counts[0] < 0` triggers an immediate return of `false`.

CRITICAL THINKING CHECKPOINTS:
1. Why is an integer array of size 26 preferred over a `HashMap` in this context?
   (It eliminates object wrapping overhead, hash collision handling, and memory allocations,
   yielding maximum execution speed.)
2. What edge cases are handled upfront?
   (When the ransom note is longer than the magazine, the length check short-circuits instantly.)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "aab"

index : 0 1 2
value : a a b
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `ransomNote = "a"`, `magazine = "b"`):
  - Length check: `1 > 1` (false).
  - Count frequency of magazine (`"b"`): `counts['b' - 'a']` becomes 1.
  - Scan ransomNote (`"a"`):
    - index for `'a'` (`counts[0]`) is decremented from 0 to -1.
    - `counts[0] < 0` triggers an immediate return of `false`.

CRITICAL THINKING CHECKPOINTS:
1. Why is an integer array of size 26 preferred over a `HashMap` in this context?
   (It eliminates object wrapping overhead, hash collision handling, and memory allocations,
   yielding maximum execution speed.)
2. What edge cases are handled upfront?
   (When the ransom note is longer than the magazine, the length check short-circuits instantly.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m + n) where `m` is the length of `ransomNote` and `n` is the length of `magazine`. |
| Space: O(1) - Fixed integer array of size 26 requires constant auxiliary memory. |

### Exact solution code

<details>
<summary>Open `P44_RansomNote.java`</summary>

```java
package DSA.Hashmap;

/**
 * ============================================================================
 * [44 / 52] - RANSOM NOTE (LeetCode 383)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given two strings `ransomNote` and `magazine`, return `true` if `ransomNote` can be
 * constructed by using the letters from `magazine`, and `false` otherwise.
 * Each letter in `magazine` can only be used once in `ransomNote`.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / HashMap Approach:
 *    - Using `HashMap<Character, Integer>` to count frequencies.
 *    - Valid, but incurs object allocation overhead and hash computation costs.
 *
 * 2. Optimal Array Frequency Table (O(m + n) Time | O(1) Space):
 *    - Since the inputs consist solely of lowercase English letters (`'a'` through `'z'`),
 *      a primitive integer array of size 26 vastly outperforms a `HashMap`.
 *    - **Step 1:** Early exit if `ransomNote.length() > magazine.length()` (it's physically impossible to construct).
 *    - **Step 2:** Count the character frequencies of `magazine` in the frequency array.
 *    - **Step 3:** Iterate through `ransomNote`, decrementing the respective character counts.
 *      If any count drops below zero, `magazine` lacks sufficient letters, so return `false` immediately.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m + n) where `m` is the length of `ransomNote` and `n` is the length of `magazine`.
 * - Space: O(1) - Fixed integer array of size 26 requires constant auxiliary memory.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `ransomNote = "a"`, `magazine = "b"`   -> `false`
 * - `ransomNote = "aa"`, `magazine = "ab"`  -> `false`
 * - `ransomNote = "aa"`, `magazine = "aab"` -> `true`
 *
 * VISUAL DRY RUN (for `ransomNote = "a"`, `magazine = "b"`):
 *   - Length check: `1 > 1` (false).
 *   - Count frequency of magazine (`"b"`): `counts['b' - 'a']` becomes 1.
 *   - Scan ransomNote (`"a"`):
 *     - index for `'a'` (`counts[0]`) is decremented from 0 to -1.
 *     - `counts[0] < 0` triggers an immediate return of `false`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is an integer array of size 26 preferred over a `HashMap` in this context?
 *    (It eliminates object wrapping overhead, hash collision handling, and memory allocations,
 *    yielding maximum execution speed.)
 * 2. What edge cases are handled upfront?
 *    (When the ransom note is longer than the magazine, the length check short-circuits instantly.)
 */
public class P44_RansomNote {

    public static boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

        int[] counts = new int[26];

        for (int i = 0; i < magazine.length(); i++) {
            counts[magazine.charAt(i) - 'a']++;
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            int idx = ransomNote.charAt(i) - 'a';
            counts[idx]--;
            if (counts[idx] < 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("P44 Output (a, b):   " + canConstruct("a", "b"));     // Expected: false
        System.out.println("P44 Output (aa, ab):  " + canConstruct("aa", "ab"));   // Expected: false
        System.out.println("P44 Output (aa, aab): " + canConstruct("aa", "aab"));  // Expected: true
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

## 2. ISOMORPHIC STRINGS (LeetCode 205)

**Class:** `P45_IsomorphicStrings`
**Source:** [`P45_IsomorphicStrings.java`](P45_IsomorphicStrings.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[45 / 52] - ISOMORPHIC STRINGS (LeetCode 205)

PROBLEM STATEMENT:
Given two strings `s` and `t`, determine if they are isomorphic.
Two strings are isomorphic if the characters in `s` can be replaced to get `t`,
preserving character order with a strict bijection (no two characters in `s`
may map to the same character in `t`, and vice versa).

INTERVIEW INTUITION & EVOLUTION:
1. Dual HashMaps / Arrays Approach:
   - Maintain two separate maps to ensure a two-way 1-to-1 mapping relationship.

2. Optimal "Last Seen Position" Mapping (O(n) Time | O(1) Space):
   - **The Core Insight:** Instead of tracking character strings or object mappings,
     we can compare the **last seen index** of characters in both strings.
   - If two characters correspond to each other under a valid bijection, they must have
     appeared at the exact same relative positions previously.
   - **Implementation trick:** Use 1-based indexing (`i + 1`) in two arrays of size 256
     (to cover all ASCII characters). Since uninitialized array elements default to `0`,
     using `i + 1` correctly distinguishes between "unseen" characters and a character
     last seen at index `0`.

COMPLEXITY:
- Time:  O(n) - Single pass over the characters of strings `s` and `t`.
- Space: O(1) - Two fixed ASCII frequency/position lookup tables of size 256.

EXAMPLES:
- `s = "egg"`, `t = "add"`     -> `true`
- `s = "foo"`, `t = "bar"`     -> `false`
- `s = "paper"`, `t = "title"` -> `true`

VISUAL DRY RUN (for `s = "egg"`, `t = "add"`):
  - i = 0: cs = 'e', ct = 'a'. Both mapS['e'] and mapT['a'] are 0. Equal!
    -> Updates `mapS['e'] = 1`, `mapT['a'] = 1`.
  - i = 1: cs = 'g', ct = 'd'. Both mapS['g'] and mapT['d'] are 0. Equal!
    -> Updates `mapS['g'] = 2`, `mapT['d'] = 2`.
  - i = 2: cs = 'g', ct = 'd'. `mapS['g']` is 2, `mapT['d']` is 2. Equal!
    -> Updates `mapS['g'] = 3`, `mapT['d'] = 3`.
  - Returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we use `i + 1` instead of `i` for tracking last-seen positions?
   (Because integer arrays default to 0. If we used `i`, a character first seen at index 0
   would look indistinguishable from an uninitialized character slot, breaking the check.)
2. What edge cases are handled upfront?
   (Strings of differing lengths are short-circuited instantly by the length check.)

Compare last seen positions
Update to current index + 1
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "egg"

index : 0 1 2
value : e g g
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `s = "egg"`, `t = "add"`):
  - i = 0: cs = 'e', ct = 'a'. Both mapS['e'] and mapT['a'] are 0. Equal!
    -> Updates `mapS['e'] = 1`, `mapT['a'] = 1`.
  - i = 1: cs = 'g', ct = 'd'. Both mapS['g'] and mapT['d'] are 0. Equal!
    -> Updates `mapS['g'] = 2`, `mapT['d'] = 2`.
  - i = 2: cs = 'g', ct = 'd'. `mapS['g']` is 2, `mapT['d']` is 2. Equal!
    -> Updates `mapS['g'] = 3`, `mapT['d'] = 3`.
  - Returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we use `i + 1` instead of `i` for tracking last-seen positions?
   (Because integer arrays default to 0. If we used `i`, a character first seen at index 0
   would look indistinguishable from an uninitialized character slot, breaking the check.)
2. What edge cases are handled upfront?
   (Strings of differing lengths are short-circuited instantly by the length check.)

Compare last seen positions
Update to current index + 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass over the characters of strings `s` and `t`. |
| Space: O(1) - Two fixed ASCII frequency/position lookup tables of size 256. |

### Exact solution code

<details>
<summary>Open `P45_IsomorphicStrings.java`</summary>

```java
package DSA.Hashmap;

/**
 * ============================================================================
 * [45 / 52] - ISOMORPHIC STRINGS (LeetCode 205)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given two strings `s` and `t`, determine if they are isomorphic.
 * Two strings are isomorphic if the characters in `s` can be replaced to get `t`,
 * preserving character order with a strict bijection (no two characters in `s`
 * may map to the same character in `t`, and vice versa).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Dual HashMaps / Arrays Approach:
 *    - Maintain two separate maps to ensure a two-way 1-to-1 mapping relationship.
 *
 * 2. Optimal "Last Seen Position" Mapping (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Instead of tracking character strings or object mappings,
 *      we can compare the **last seen index** of characters in both strings.
 *    - If two characters correspond to each other under a valid bijection, they must have
 *      appeared at the exact same relative positions previously.
 *    - **Implementation trick:** Use 1-based indexing (`i + 1`) in two arrays of size 256
 *      (to cover all ASCII characters). Since uninitialized array elements default to `0`,
 *      using `i + 1` correctly distinguishes between "unseen" characters and a character
 *      last seen at index `0`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single pass over the characters of strings `s` and `t`.
 * - Space: O(1) - Two fixed ASCII frequency/position lookup tables of size 256.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `s = "egg"`, `t = "add"`     -> `true`
 * - `s = "foo"`, `t = "bar"`     -> `false`
 * - `s = "paper"`, `t = "title"` -> `true`
 *
 * VISUAL DRY RUN (for `s = "egg"`, `t = "add"`):
 *   - i = 0: cs = 'e', ct = 'a'. Both mapS['e'] and mapT['a'] are 0. Equal!
 *     -> Updates `mapS['e'] = 1`, `mapT['a'] = 1`.
 *   - i = 1: cs = 'g', ct = 'd'. Both mapS['g'] and mapT['d'] are 0. Equal!
 *     -> Updates `mapS['g'] = 2`, `mapT['d'] = 2`.
 *   - i = 2: cs = 'g', ct = 'd'. `mapS['g']` is 2, `mapT['d']` is 2. Equal!
 *     -> Updates `mapS['g'] = 3`, `mapT['d'] = 3`.
 *   - Returns `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we use `i + 1` instead of `i` for tracking last-seen positions?
 *    (Because integer arrays default to 0. If we used `i`, a character first seen at index 0
 *    would look indistinguishable from an uninitialized character slot, breaking the check.)
 * 2. What edge cases are handled upfront?
 *    (Strings of differing lengths are short-circuited instantly by the length check.)
 */
public class P45_IsomorphicStrings {

    public static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char cs = s.charAt(i);
            char ct = t.charAt(i);

            // Compare last seen positions
            if (mapS[cs] != mapT[ct]) {
                return false;
            }

            // Update to current index + 1
            mapS[cs] = i + 1;
            mapT[ct] = i + 1;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("P45 Output (egg, add):     " + isIsomorphic("egg", "add"));     // Expected: true
        System.out.println("P45 Output (foo, bar):     " + isIsomorphic("foo", "bar"));     // Expected: false
        System.out.println("P45 Output (paper, title): " + isIsomorphic("paper", "title")); // Expected: true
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

## 3. WORD PATTERN (LeetCode 290)

**Class:** `P46_WordPattern`
**Source:** [`P46_WordPattern.java`](P46_WordPattern.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[46 / 52] - WORD PATTERN (LeetCode 290)

PROBLEM STATEMENT:
Given a `pattern` and a string `s`, find if `s` follows the same pattern.
Here "follow" means a full match, such that there is a strict bijection (1-to-1 mapping)
between a letter in `pattern` and a non-empty word in `s` (i.e., no two letters map
to the same word, and no two words map to the same letter).

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Single-Map Approach:
   - Mapping `char -> word` without tracking reverse mappings. Fails because two different
     characters could erroneously map to the same word (e.g., pattern="abba", s="dog dog dog dog").

2. Optimal Dual-Map Approach (O(n) Time | O(w) Space):
   - **Step 1:** Split string `s` by spaces into a `words` array. If `pattern.length() != words.length`,
     return `false` immediately.
   - **Step 2:** Maintain two hash maps (`charToWord` and `wordToChar`) to enforce a **mutual bijection**.
   - **Step 3:** For each index, check if character `c` maps to a different word, or if word `w`
     maps to a different character. If either violation occurs, return `false`. Otherwise, record both mappings.

COMPLEXITY:
- Time:  O(n) where `n` is the total length of characters processed during splitting and hashing words.
- Space: O(w) where `w` is the number of unique words/characters stored in the lookup maps.

EXAMPLES:
- `pattern = "abba"`, `s = "dog cat cat dog"`  -> `true`
- `pattern = "abba"`, `s = "dog cat cat fish"` -> `false`
- `pattern = "aaaa"`, `s = "dog cat cat dog"`  -> `false`

VISUAL DRY RUN (for `pattern = "abba"`, `s = "dog cat cat dog"`):
  - Length check: 4 == 4 (passes).
  - i = 0: c = 'a', w = "dog". Both maps are empty -> puts 'a'-> "dog" and "dog"->'a'.
  - i = 1: c = 'b', w = "cat". Both maps are empty -> puts 'b'-> "cat" and "cat"->'b'.
  - i = 2: c = 'b', w = "cat". Matches existing mappings ('b'-> "cat" and "cat"->'b').
  - i = 3: c = 'a', w = "dog". Matches existing mappings ('a'-> "dog" and "dog"->'a').
  - Returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why are two hash maps required instead of just one?
   (Two maps are strictly necessary to enforce a bidirectional bijection. A single map from character to word
   prevents a character from pointing to multiple words, but doesn't prevent multiple distinct characters
   from pointing to the exact same word.)
2. What edge cases are handled automatically?
   (Length mismatches between the pattern string length and the split word array length are caught upfront.)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "dog dog dog dog"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14
value : d o g _ d o g _ d o g _ d o g
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `pattern = "abba"`, `s = "dog cat cat dog"`):
  - Length check: 4 == 4 (passes).
  - i = 0: c = 'a', w = "dog". Both maps are empty -> puts 'a'-> "dog" and "dog"->'a'.
  - i = 1: c = 'b', w = "cat". Both maps are empty -> puts 'b'-> "cat" and "cat"->'b'.
  - i = 2: c = 'b', w = "cat". Matches existing mappings ('b'-> "cat" and "cat"->'b').
  - i = 3: c = 'a', w = "dog". Matches existing mappings ('a'-> "dog" and "dog"->'a').
  - Returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why are two hash maps required instead of just one?
   (Two maps are strictly necessary to enforce a bidirectional bijection. A single map from character to word
   prevents a character from pointing to multiple words, but doesn't prevent multiple distinct characters
   from pointing to the exact same word.)
2. What edge cases are handled automatically?
   (Length mismatches between the pattern string length and the split word array length are caught upfront.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) where `n` is the total length of characters processed during splitting and hashing words. |
| Space: O(w) where `w` is the number of unique words/characters stored in the lookup maps. |

### Exact solution code

<details>
<summary>Open `P46_WordPattern.java`</summary>

```java
package DSA.Hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================================
 * [46 / 52] - WORD PATTERN (LeetCode 290)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a `pattern` and a string `s`, find if `s` follows the same pattern.
 * Here "follow" means a full match, such that there is a strict bijection (1-to-1 mapping)
 * between a letter in `pattern` and a non-empty word in `s` (i.e., no two letters map
 * to the same word, and no two words map to the same letter).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Single-Map Approach:
 *    - Mapping `char -> word` without tracking reverse mappings. Fails because two different
 *      characters could erroneously map to the same word (e.g., pattern="abba", s="dog dog dog dog").
 *
 * 2. Optimal Dual-Map Approach (O(n) Time | O(w) Space):
 *    - **Step 1:** Split string `s` by spaces into a `words` array. If `pattern.length() != words.length`,
 *      return `false` immediately.
 *    - **Step 2:** Maintain two hash maps (`charToWord` and `wordToChar`) to enforce a **mutual bijection**.
 *    - **Step 3:** For each index, check if character `c` maps to a different word, or if word `w`
 *      maps to a different character. If either violation occurs, return `false`. Otherwise, record both mappings.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) where `n` is the total length of characters processed during splitting and hashing words.
 * - Space: O(w) where `w` is the number of unique words/characters stored in the lookup maps.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `pattern = "abba"`, `s = "dog cat cat dog"`  -> `true`
 * - `pattern = "abba"`, `s = "dog cat cat fish"` -> `false`
 * - `pattern = "aaaa"`, `s = "dog cat cat dog"`  -> `false`
 *
 * VISUAL DRY RUN (for `pattern = "abba"`, `s = "dog cat cat dog"`):
 *   - Length check: 4 == 4 (passes).
 *   - i = 0: c = 'a', w = "dog". Both maps are empty -> puts 'a'-> "dog" and "dog"->'a'.
 *   - i = 1: c = 'b', w = "cat". Both maps are empty -> puts 'b'-> "cat" and "cat"->'b'.
 *   - i = 2: c = 'b', w = "cat". Matches existing mappings ('b'-> "cat" and "cat"->'b').
 *   - i = 3: c = 'a', w = "dog". Matches existing mappings ('a'-> "dog" and "dog"->'a').
 *   - Returns `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why are two hash maps required instead of just one?
 *    (Two maps are strictly necessary to enforce a bidirectional bijection. A single map from character to word
 *    prevents a character from pointing to multiple words, but doesn't prevent multiple distinct characters
 *    from pointing to the exact same word.)
 * 2. What edge cases are handled automatically?
 *    (Length mismatches between the pattern string length and the split word array length are caught upfront.)
 */
public class P46_WordPattern {

    public static boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if (charToWord.containsKey(c) && !charToWord.get(c).equals(w)) {
                return false;
            }
            if (wordToChar.containsKey(w) && wordToChar.get(w) != c) {
                return false;
            }

            charToWord.put(c, w);
            wordToChar.put(w, c);
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("P46 Output (abba, dog cat cat dog):  " + wordPattern("abba", "dog cat cat dog"));  // Expected: true
        System.out.println("P46 Output (abba, dog cat cat fish): " + wordPattern("abba", "dog cat cat fish")); // Expected: false
        System.out.println("P46 Output (aaaa, dog cat cat dog):  " + wordPattern("aaaa", "dog cat cat dog"));  // Expected: false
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

## 4. VALID ANAGRAM (LeetCode 242)

**Class:** `P47_ValidAnagram`
**Source:** [`P47_ValidAnagram.java`](P47_ValidAnagram.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[47 / 52] - VALID ANAGRAM (LeetCode 242)

PROBLEM STATEMENT:
Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.
An anagram is a word or phrase formed by rearranging the letters of a different word or phrase,
typically using all the original letters exactly once.

INTERVIEW INTUITION & EVOLUTION:
1. Sorting Approach (O(n log n) Time | O(n) Space):
   - Convert both strings to char arrays, sort them, and check for equality.
   - Inefficient due to sorting overhead (`O(n log n)`).

2. Optimal Single-Pass Frequency Array (O(n) Time | O(1) Space):
   - **Step 1:** Early exit if lengths differ (`s.length() != t.length()`).
   - **Step 2:** Use a fixed integer array of size 26 (since inputs contain only lowercase English letters).
     Instead of two separate loops, we **increment** counts for characters in `s` and **decrement**
     counts for characters in `t` within a single unified loop.
   - **Step 3:** Verify that every bucket in the frequency array ends at exactly `0`.
     If any bucket is non-zero, the strings are not anagrams.

COMPLEXITY:
- Time:  O(n) - Single linear scan of length `n` through both strings.
- Space: O(1) - Fixed integer array of size 26 requires constant auxiliary memory.

EXAMPLES:
- `s = "anagram"`, `t = "nagaram"` -> `true`
- `s = "rat"`, `t = "car"`         -> `false`

VISUAL DRY RUN (for `s = "rat"`, `t = "car"`):
  - Length check: 3 == 3 (passes).
  - i = 0: counts['r' - 'a']++ (1), counts['c' - 'a']-- (-1)
  - i = 1: counts['a' - 'a']++ (1), counts['a' - 'a']-- (0)
  - i = 2: counts['t' - 'a']++ (1), counts['r' - 'a']-- (0)
  - Final array check: bucket for 't' has value 1 (non-zero) -> returns `false`.

CRITICAL THINKING CHECKPOINTS:
1. Why is a single-pass loop that increments and decrements simultaneously better than two separate frequency loops?
   (It halves the number of loop iterations and allows us to use a single array to track net balance.)
2. What edge cases are handled automatically?
   (Strings with different lengths are short-circuited immediately before any counting begins.)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "anagram"

index : 0 1 2 3 4 5 6
value : a n a g r a m
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `s = "rat"`, `t = "car"`):
  - Length check: 3 == 3 (passes).
  - i = 0: counts['r' - 'a']++ (1), counts['c' - 'a']-- (-1)
  - i = 1: counts['a' - 'a']++ (1), counts['a' - 'a']-- (0)
  - i = 2: counts['t' - 'a']++ (1), counts['r' - 'a']-- (0)
  - Final array check: bucket for 't' has value 1 (non-zero) -> returns `false`.

CRITICAL THINKING CHECKPOINTS:
1. Why is a single-pass loop that increments and decrements simultaneously better than two separate frequency loops?
   (It halves the number of loop iterations and allows us to use a single array to track net balance.)
2. What edge cases are handled automatically?
   (Strings with different lengths are short-circuited immediately before any counting begins.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear scan of length `n` through both strings. |
| Space: O(1) - Fixed integer array of size 26 requires constant auxiliary memory. |

### Exact solution code

<details>
<summary>Open `P47_ValidAnagram.java`</summary>

```java
package DSA.Hashmap;

/**
 * ============================================================================
 * [47 / 52] - VALID ANAGRAM (LeetCode 242)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.
 * An anagram is a word or phrase formed by rearranging the letters of a different word or phrase,
 * typically using all the original letters exactly once.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Sorting Approach (O(n log n) Time | O(n) Space):
 *    - Convert both strings to char arrays, sort them, and check for equality.
 *    - Inefficient due to sorting overhead (`O(n log n)`).
 *
 * 2. Optimal Single-Pass Frequency Array (O(n) Time | O(1) Space):
 *    - **Step 1:** Early exit if lengths differ (`s.length() != t.length()`).
 *    - **Step 2:** Use a fixed integer array of size 26 (since inputs contain only lowercase English letters).
 *      Instead of two separate loops, we **increment** counts for characters in `s` and **decrement**
 *      counts for characters in `t` within a single unified loop.
 *    - **Step 3:** Verify that every bucket in the frequency array ends at exactly `0`.
 *      If any bucket is non-zero, the strings are not anagrams.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear scan of length `n` through both strings.
 * - Space: O(1) - Fixed integer array of size 26 requires constant auxiliary memory.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `s = "anagram"`, `t = "nagaram"` -> `true`
 * - `s = "rat"`, `t = "car"`         -> `false`
 *
 * VISUAL DRY RUN (for `s = "rat"`, `t = "car"`):
 *   - Length check: 3 == 3 (passes).
 *   - i = 0: counts['r' - 'a']++ (1), counts['c' - 'a']-- (-1)
 *   - i = 1: counts['a' - 'a']++ (1), counts['a' - 'a']-- (0)
 *   - i = 2: counts['t' - 'a']++ (1), counts['r' - 'a']-- (0)
 *   - Final array check: bucket for 't' has value 1 (non-zero) -> returns `false`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is a single-pass loop that increments and decrements simultaneously better than two separate frequency loops?
 *    (It halves the number of loop iterations and allows us to use a single array to track net balance.)
 * 2. What edge cases are handled automatically?
 *    (Strings with different lengths are short-circuited immediately before any counting begins.)
 */
public class P47_ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] counts = new int[26];

        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }

        for (int c : counts) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("P47 Output (anagram, nagaram): " + isAnagram("anagram", "nagaram")); // Expected: true
        System.out.println("P47 Output (rat, car):         " + isAnagram("rat", "car"));         // Expected: false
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

## 5. GROUP ANAGRAMS (LeetCode 49)

**Class:** `P48_GroupAnagrams`
**Source:** [`P48_GroupAnagrams.java`](P48_GroupAnagrams.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[48 / 52] - GROUP ANAGRAMS (LeetCode 49)

PROBLEM STATEMENT:
Given an array of strings `strs`, group the anagrams together.
You can return the answer in any order.
An anagram is a word or phrase formed by rearranging the letters of a different word,
typically using all the original letters exactly once.

INTERVIEW INTUITION & EVOLUTION:
1. Canonical Key Hashing Approach:
   - Two strings are anagrams if and only if they share the exact same canonical representation.
   - **Option A (Sorting):** Convert each string to a character array, sort it, and convert it back
     to a string to serve as the map key. (Takes O(K log K) per string, where K is length).
   - **Option B (Frequency Signature):** Count character frequencies into a delimited string signature
     (e.g., `#1#0#2...`), taking O(K) time.
   - *Interview Best Practice:* For typical interview constraints where word lengths are short (`K <= 100`),
     the sorting approach (`char[] -> Arrays.sort() -> String.valueOf()`) is clean, concise,
     and extremely fast.

COMPLEXITY:
- Time:  O(N * K log K) where `N` is `strs.length` and `K` is the maximum length of a string in `strs`.
- Space: O(N * K) to store all grouped lists and hash map key-value entries.

EXAMPLES:
- `strs = ["eat", "tea", "tan", "ate", "nat", "bat"]`
  -> `[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]` (in any order)

VISUAL DRY RUN (for `["eat", "tea", "tan"]`):
  - "eat": sorted chars are `['a', 'e', 't']` -> key: `"aet"`. Map: `{"aet" -> ["eat"]}`
  - "tea": sorted chars are `['a', 'e', 't']` -> key: `"aet"`. Map: `{"aet" -> ["eat", "tea"]}`
  - "tan": sorted chars are `['a', 'n', 't']` -> key: `"ant"`. Map: `{"aet" -> [...], "ant" -> ["tan"]}`
  - Returning `map.values()` aggregates the grouped lists.

CRITICAL THINKING CHECKPOINTS:
1. Why do we use `computeIfAbsent()` in Java instead of manual `containsKey()` checks?
   (It provides a concise, idiomatic way to initialize a new `ArrayList` only if the canonical key
   does not already exist in the map.)
2. What edge cases are handled upfront?
   (Null or empty arrays return an empty list instantly, avoiding runtime exceptions.)

Expected: [[eat, tea, ate], [bat], [tan, nat]] (groups in any order)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "eat"

index : 0 1 2
value : e a t
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `["eat", "tea", "tan"]`):
  - "eat": sorted chars are `['a', 'e', 't']` -> key: `"aet"`. Map: `{"aet" -> ["eat"]}`
  - "tea": sorted chars are `['a', 'e', 't']` -> key: `"aet"`. Map: `{"aet" -> ["eat", "tea"]}`
  - "tan": sorted chars are `['a', 'n', 't']` -> key: `"ant"`. Map: `{"aet" -> [...], "ant" -> ["tan"]}`
  - Returning `map.values()` aggregates the grouped lists.

CRITICAL THINKING CHECKPOINTS:
1. Why do we use `computeIfAbsent()` in Java instead of manual `containsKey()` checks?
   (It provides a concise, idiomatic way to initialize a new `ArrayList` only if the canonical key
   does not already exist in the map.)
2. What edge cases are handled upfront?
   (Null or empty arrays return an empty list instantly, avoiding runtime exceptions.)

Expected: [[eat, tea, ate], [bat], [tan, nat]] (groups in any order)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(N * K log K) where `N` is `strs.length` and `K` is the maximum length of a string in `strs`. |
| Space: O(N * K) to store all grouped lists and hash map key-value entries. |

### Exact solution code

<details>
<summary>Open `P48_GroupAnagrams.java`</summary>

```java
package DSA.Hashmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * [48 / 52] - GROUP ANAGRAMS (LeetCode 49)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an array of strings `strs`, group the anagrams together.
 * You can return the answer in any order.
 * An anagram is a word or phrase formed by rearranging the letters of a different word,
 * typically using all the original letters exactly once.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Canonical Key Hashing Approach:
 *    - Two strings are anagrams if and only if they share the exact same canonical representation.
 *    - **Option A (Sorting):** Convert each string to a character array, sort it, and convert it back
 *      to a string to serve as the map key. (Takes O(K log K) per string, where K is length).
 *    - **Option B (Frequency Signature):** Count character frequencies into a delimited string signature
 *      (e.g., `#1#0#2...`), taking O(K) time.
 *    - *Interview Best Practice:* For typical interview constraints where word lengths are short (`K <= 100`),
 *      the sorting approach (`char[] -> Arrays.sort() -> String.valueOf()`) is clean, concise,
 *      and extremely fast.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(N * K log K) where `N` is `strs.length` and `K` is the maximum length of a string in `strs`.
 * - Space: O(N * K) to store all grouped lists and hash map key-value entries.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `strs = ["eat", "tea", "tan", "ate", "nat", "bat"]`
 *   -> `[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]` (in any order)
 *
 * VISUAL DRY RUN (for `["eat", "tea", "tan"]`):
 *   - "eat": sorted chars are `['a', 'e', 't']` -> key: `"aet"`. Map: `{"aet" -> ["eat"]}`
 *   - "tea": sorted chars are `['a', 'e', 't']` -> key: `"aet"`. Map: `{"aet" -> ["eat", "tea"]}`
 *   - "tan": sorted chars are `['a', 'n', 't']` -> key: `"ant"`. Map: `{"aet" -> [...], "ant" -> ["tan"]}`
 *   - Returning `map.values()` aggregates the grouped lists.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we use `computeIfAbsent()` in Java instead of manual `containsKey()` checks?
 *    (It provides a concise, idiomatic way to initialize a new `ArrayList` only if the canonical key
 *    does not already exist in the map.)
 * 2. What edge cases are handled upfront?
 *    (Null or empty arrays return an empty list instantly, avoiding runtime exceptions.)
 */
public class P48_GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }

        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = String.valueOf(chars);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("P48 Output: " + groupAnagrams(strs));
        // Expected: [[eat, tea, ate], [bat], [tan, nat]] (groups in any order)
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

## 6. TWO SUM (LeetCode 1)

**Class:** `P49_TwoSum`
**Source:** [`P49_TwoSum.java`](P49_TwoSum.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[49 / 52] - TWO SUM (LeetCode 1)

PROBLEM:
  Given an array of integers nums and an integer target, return indices of the
  two numbers such that they add up to target. Each input has exactly one solution,
  and you may not use the same element twice.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Naive: Nested loops -> O(n^2).
  - One-Pass Hash Map (Complement Lookup):
    As you iterate across index `i` with value `nums[i]`:
    - Compute required complement: `complement = target - nums[i]`.
    - If `map.containsKey(complement)`, you found the pair -> return `[map.get(complement), i]`.
    - Otherwise, store `map.put(nums[i], i)`.

COMPLEXITY:
  - Time:  O(n) - Single pass with O(1) average lookup per item.
  - Space: O(n) - Hash map storing up to n elements.


EXAMPLE:
  The first main nums=[2,7,11,15], target=9; expected zero-based indices are [0,1].

VISUAL DRY RUN:
  i=0 value 2, complement 7 absent -> map={2:0}; i=1 value 7, complement 2 found
  at index 0 -> return [0,1].
CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: [0, 1]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "AHA!"

index : 0 1 2 3
value : A H A !
```

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  i=0 value 2, complement 7 absent -> map={2:0}; i=1 value 7, complement 2 found
  at index 0 -> return [0,1].
CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: [0, 1]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass with O(1) average lookup per item. |
| Space: O(n) - Hash map storing up to n elements. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P49_TwoSum.java`</summary>

```java
package DSA.Hashmap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================================
 * [49 / 52] - TWO SUM (LeetCode 1)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an array of integers nums and an integer target, return indices of the
 *   two numbers such that they add up to target. Each input has exactly one solution,
 *   and you may not use the same element twice.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Naive: Nested loops -> O(n^2).
 *   - One-Pass Hash Map (Complement Lookup):
 *     As you iterate across index `i` with value `nums[i]`:
 *     - Compute required complement: `complement = target - nums[i]`.
 *     - If `map.containsKey(complement)`, you found the pair -> return `[map.get(complement), i]`.
 *     - Otherwise, store `map.put(nums[i], i)`.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Single pass with O(1) average lookup per item.
 *   - Space: O(n) - Hash map storing up to n elements.
 *
 *
 * EXAMPLE:
 *   The first main nums=[2,7,11,15], target=9; expected zero-based indices are [0,1].
 *
 * VISUAL DRY RUN:
 *   i=0 value 2, complement 7 absent -> map={2:0}; i=1 value 7, complement 2 found
 *   at index 0 -> return [0,1].
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P49_TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        System.out.println("P49 Output: " + Arrays.toString(twoSum(nums, target)));
        // Expected: [0, 1]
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

## 7. HAPPY NUMBER (LeetCode 202)

**Class:** `P50_HappyNumber`
**Source:** [`P50_HappyNumber.java`](P50_HappyNumber.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[50 / 52] - HAPPY NUMBER (LeetCode 202)

PROBLEM STATEMENT:
A happy number is a number defined by the following process:
Starting with any positive integer, replace the number by the sum of the squares of its digits.
Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle
that does not include 1.
Return `true` if `n` is a happy number, and `false` if not.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / HashSet Approach:
   - Use a `HashSet<Integer>` to track numbers we've already seen to detect cycles.
   - Valid, but takes O(log n) extra space for storing visited elements in memory.

2. Optimal Cycle Detection via Floyd's Tortoise and Hare (O(log n) Time | O(1) Space):
   - **The Core Insight:** This sequence behaves mathematically like a linked list with a
     `next` pointer defined by `getNext(n)` (sum of squared digits).
   - Any non-happy number will eventually enter a fixed cycle (the well-known cycle includes 4).
   - Instead of a `HashSet`, we use two pointers: `slow` (advances by 1 step: `getNext(slow)`)
     and `fast` (advances by 2 steps: `getNext(getNext(fast))`).
   - **Termination:**
     - If `fast == 1`, we reached 1, so the number is happy!
     - If `slow == fast` (and not 1), they have met inside an infinite cycle, meaning it is not a happy number.

COMPLEXITY:
- Time:  O(log n) - The number of digits drops rapidly, and cycle detection resolves within a few steps.
- Space: O(1) - Uses only two integer pointers (`slow` and `fast`), avoiding extra heap memory for a set.

EXAMPLES:
- 19 -> `true`  (19 -> 82 -> 68 -> 100 -> 1)
- 2  -> `false` (Enters an endless cycle)

VISUAL DRY RUN (for `n = 19`):
  - `slow = 19`, `fast = getNext(19) = 82`
  - Loop iteration 1:
    - `slow` becomes `getNext(19) = 82`
    - `fast` becomes `getNext(getNext(82)) = getNext(68) = 100`
  - Loop iteration 2:
    - `slow` becomes `getNext(82) = 68`
    - `fast` becomes `getNext(getNext(100)) = getNext(1) = 1`
  - Loop condition check (`fast != 1 && slow != fast`) evaluates to false because `fast == 1`.
  - Returns `fast == 1` -> `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is Floyd's Cycle-Finding Algorithm superior to a `HashSet` solution here?
   (It drops auxiliary space complexity from O(log n) down to O(1) constant space.)
2. What guarantees that non-happy numbers will always result in a cycle rather than growing infinitely?
   (Mathematical bounding proves that numbers above a certain threshold will always have their sum of squared digits shrink.)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `n = 19`):
  - `slow = 19`, `fast = getNext(19) = 82`
  - Loop iteration 1:
    - `slow` becomes `getNext(19) = 82`
    - `fast` becomes `getNext(getNext(82)) = getNext(68) = 100`
  - Loop iteration 2:
    - `slow` becomes `getNext(82) = 68`
    - `fast` becomes `getNext(getNext(100)) = getNext(1) = 1`
  - Loop condition check (`fast != 1 && slow != fast`) evaluates to false because `fast == 1`.
  - Returns `fast == 1` -> `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is Floyd's Cycle-Finding Algorithm superior to a `HashSet` solution here?
   (It drops auxiliary space complexity from O(log n) down to O(1) constant space.)
2. What guarantees that non-happy numbers will always result in a cycle rather than growing infinitely?
   (Mathematical bounding proves that numbers above a certain threshold will always have their sum of squared digits shrink.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(log n) - The number of digits drops rapidly, and cycle detection resolves within a few steps. |
| Space: O(1) - Uses only two integer pointers (`slow` and `fast`), avoiding extra heap memory for a set. |
| (It drops auxiliary space complexity from O(log n) down to O(1) constant space.) |

### Exact solution code

<details>
<summary>Open `P50_HappyNumber.java`</summary>

```java
package DSA.Hashmap;

/**
 * ============================================================================
 * [50 / 52] - HAPPY NUMBER (LeetCode 202)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * A happy number is a number defined by the following process:
 * Starting with any positive integer, replace the number by the sum of the squares of its digits.
 * Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle
 * that does not include 1.
 * Return `true` if `n` is a happy number, and `false` if not.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / HashSet Approach:
 *    - Use a `HashSet<Integer>` to track numbers we've already seen to detect cycles.
 *    - Valid, but takes O(log n) extra space for storing visited elements in memory.
 *
 * 2. Optimal Cycle Detection via Floyd's Tortoise and Hare (O(log n) Time | O(1) Space):
 *    - **The Core Insight:** This sequence behaves mathematically like a linked list with a
 *      `next` pointer defined by `getNext(n)` (sum of squared digits).
 *    - Any non-happy number will eventually enter a fixed cycle (the well-known cycle includes 4).
 *    - Instead of a `HashSet`, we use two pointers: `slow` (advances by 1 step: `getNext(slow)`)
 *      and `fast` (advances by 2 steps: `getNext(getNext(fast))`).
 *    - **Termination:**
 *      - If `fast == 1`, we reached 1, so the number is happy!
 *      - If `slow == fast` (and not 1), they have met inside an infinite cycle, meaning it is not a happy number.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(log n) - The number of digits drops rapidly, and cycle detection resolves within a few steps.
 * - Space: O(1) - Uses only two integer pointers (`slow` and `fast`), avoiding extra heap memory for a set.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - 19 -> `true`  (19 -> 82 -> 68 -> 100 -> 1)
 * - 2  -> `false` (Enters an endless cycle)
 *
 * VISUAL DRY RUN (for `n = 19`):
 *   - `slow = 19`, `fast = getNext(19) = 82`
 *   - Loop iteration 1:
 *     - `slow` becomes `getNext(19) = 82`
 *     - `fast` becomes `getNext(getNext(82)) = getNext(68) = 100`
 *   - Loop iteration 2:
 *     - `slow` becomes `getNext(82) = 68`
 *     - `fast` becomes `getNext(getNext(100)) = getNext(1) = 1`
 *   - Loop condition check (`fast != 1 && slow != fast`) evaluates to false because `fast == 1`.
 *   - Returns `fast == 1` -> `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is Floyd's Cycle-Finding Algorithm superior to a `HashSet` solution here?
 *    (It drops auxiliary space complexity from O(log n) down to O(1) constant space.)
 * 2. What guarantees that non-happy numbers will always result in a cycle rather than growing infinitely?
 *    (Mathematical bounding proves that numbers above a certain threshold will always have their sum of squared digits shrink.)
 */
public class P50_HappyNumber {

    private static int getNext(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }

    public static boolean isHappy(int n) {
        int slow = n;
        int fast = getNext(n);

        while (fast != 1 && slow != fast) {
            slow = getNext(slow);
            fast = getNext(getNext(fast));
        }

        return fast == 1;
    }

    public static void main(String[] args) {
        System.out.println("P50 Output (19): " + isHappy(19)); // Expected: true
        System.out.println("P50 Output (2):  " + isHappy(2));  // Expected: false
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

## 8. CONTAINS DUPLICATE II (LeetCode 219)

**Class:** `P51_ContainsDuplicateII`
**Source:** [`P51_ContainsDuplicateII.java`](P51_ContainsDuplicateII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[51 / 52] - CONTAINS DUPLICATE II (LeetCode 219)

PROBLEM:
  Given an integer array nums and an integer k, return true if there are two
  distinct indices i and j in the array such that nums[i] == nums[j] and
  abs(i - j) <= k.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Track Last Seen Index:
    Map each number to its most recent index `map.put(nums[i], i)`.
    When encountering `nums[i]` again:
    Check if `i - map.get(nums[i]) <= k`. If true, return true immediately!
    Always update `map.put(nums[i], i)` with the freshest index to maximize
    future proximity chances.

COMPLEXITY:
  - Time:  O(n) - Single linear pass.
  - Space: O(min(n, k)) - Map stores unique values.


EXAMPLE:
  The first main nums=[1,2,3,1] and k=3; expected result is true.

VISUAL DRY RUN:
  Store last indices: i=0 map 1->0, i=1 2->1, i=2 3->2; at i=3 value 1 was at
  index 0, distance 3<=k, so return true.
CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "AHA!"

index : 0 1 2 3
value : A H A !
```

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  Store last indices: i=0 map 1->0, i=1 2->1, i=2 3->2; at i=3 value 1 was at
  index 0, distance 3<=k, so return true.
CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass. |
| Space: O(min(n, k)) - Map stores unique values. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P51_ContainsDuplicateII.java`</summary>

```java
package DSA.Hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================================
 * [51 / 52] - CONTAINS DUPLICATE II (LeetCode 219)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an integer array nums and an integer k, return true if there are two
 *   distinct indices i and j in the array such that nums[i] == nums[j] and
 *   abs(i - j) <= k.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Track Last Seen Index:
 *     Map each number to its most recent index `map.put(nums[i], i)`.
 *     When encountering `nums[i]` again:
 *     Check if `i - map.get(nums[i]) <= k`. If true, return true immediately!
 *     Always update `map.put(nums[i], i)` with the freshest index to maximize
 *     future proximity chances.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Single linear pass.
 *   - Space: O(min(n, k)) - Map stores unique values.
 *
 *
 * EXAMPLE:
 *   The first main nums=[1,2,3,1] and k=3; expected result is true.
 *
 * VISUAL DRY RUN:
 *   Store last indices: i=0 map 1->0, i=1 2->1, i=2 3->2; at i=3 value 1 was at
 *   index 0, distance 3<=k, so return true.
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P51_ContainsDuplicateII {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                if (i - map.get(nums[i]) <= k) {
                    return true;
                }
            }
            map.put(nums[i], i);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 1};
        int[] nums2 = {1, 0, 1, 1};
        int[] nums3 = {1, 2, 3, 1, 2, 3};

        System.out.println("P51 Output (Test 1): " + containsNearbyDuplicate(nums1, 3)); // Expected: true
        System.out.println("P51 Output (Test 2): " + containsNearbyDuplicate(nums2, 1)); // Expected: true
        System.out.println("P51 Output (Test 3): " + containsNearbyDuplicate(nums3, 2)); // Expected: false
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

## 9. LONGEST CONSECUTIVE SEQUENCE (LeetCode 128)

**Class:** `P52_LongestConsecutiveSequence`
**Source:** [`P52_LongestConsecutiveSequence.java`](P52_LongestConsecutiveSequence.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[52 / 52] - LONGEST CONSECUTIVE SEQUENCE (LeetCode 128)

PROBLEM STATEMENT:
Given an unsorted array of integers `nums`, return the length of the longest
consecutive elements sequence. You must write an algorithm that runs in `O(n)` time.

INTERVIEW INTUITION & EVOLUTION:
1. Sorting Approach (O(n log n) Time | O(1) or O(n) Space):
   - Sort the array and scan for consecutive runs.
   - Fails the strict interview requirement for an `O(n)` time complexity due to the sorting step.

2. Optimal Hash Set Sequence Root Check (O(n) Time | O(n) Space):
   - **The Core Insight:** To achieve `O(n)`, we cannot afford to search for sequence continuations blindly.
     Instead, we must only initiate a count when we are looking at the **start** of a sequence.
   - **Step 1:** Insert all elements into a `HashSet<Integer>` for `O(1)` average-time lookups.
   - **Step 2:** Iterate through each unique number `num` in the set. Ask: *"Can `num` be the start of a sequence?"*
     It can **only** be the start if `!set.contains(num - 1)` is true. If `num - 1` exists, skip it—it will
     be counted as part of a longer sequence originating earlier.
   - **Step 3:** When a true start is found, count consecutive numbers (`num + 1, num + 2, ...`)
     while they exist in the set, and track the maximum length (`longestStreak`).

COMPLEXITY:
- Time:  O(n) - Although there is a `while` loop inside a `for` loop, each number is visited and processed
          in the inner loop at most once, leading to a linear overall time complexity.
- Space: O(n) - Hash set storing unique integer values from the array.

EXAMPLES:
- `nums = [100, 4, 200, 1, 3, 2]` -> 4 (`[1, 2, 3, 4]`)
- `nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]` -> 9 (`[0, 1, 2, 3, 4, 5, 6, 7, 8]`)

VISUAL DRY RUN (for `[100, 4, 200, 1, 3, 2]`):
  - Set contains: `{100, 4, 200, 1, 3, 2}`
  - Check 100: `99` is absent -> Start found! Extends to `100` (streak = 1). `longestStreak = 1`.
  - Check 4: `3` exists in set -> Skip (not a sequence root).
  - Check 1: `0` is absent -> Start found! Extends: 1 -> 2 -> 3 -> 4 (streak = 4). `longestStreak = 4`.
  - Returns `4`.

CRITICAL THINKING CHECKPOINTS:
1. Why does checking `!set.contains(num - 1)` guarantee an overall `O(n)` time complexity?
   (It ensures that the inner `while` loop only runs when we are at the absolute beginning of a sequence.
   Numbers in the middle of a sequence are skipped instantly, preventing redundant nested iterations.)
2. What edge cases are handled automatically?
   (Null or empty arrays return `0` instantly, and arrays with duplicate values or single elements evaluate cleanly.)

Only initiate a count if 'num' is the start of a sequence
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[100, 4, 200, 1, 3, 2]`):
  - Set contains: `{100, 4, 200, 1, 3, 2}`
  - Check 100: `99` is absent -> Start found! Extends to `100` (streak = 1). `longestStreak = 1`.
  - Check 4: `3` exists in set -> Skip (not a sequence root).
  - Check 1: `0` is absent -> Start found! Extends: 1 -> 2 -> 3 -> 4 (streak = 4). `longestStreak = 4`.
  - Returns `4`.

CRITICAL THINKING CHECKPOINTS:
1. Why does checking `!set.contains(num - 1)` guarantee an overall `O(n)` time complexity?
   (It ensures that the inner `while` loop only runs when we are at the absolute beginning of a sequence.
   Numbers in the middle of a sequence are skipped instantly, preventing redundant nested iterations.)
2. What edge cases are handled automatically?
   (Null or empty arrays return `0` instantly, and arrays with duplicate values or single elements evaluate cleanly.)

Only initiate a count if 'num' is the start of a sequence
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Fails the strict interview requirement for an `O(n)` time complexity due to the sorting step. |
| COMPLEXITY: |
| Time: O(n) - Although there is a `while` loop inside a `for` loop, each number is visited and processed |
| in the inner loop at most once, leading to a linear overall time complexity. |
| Space: O(n) - Hash set storing unique integer values from the array. |
| 1. Why does checking `!set.contains(num - 1)` guarantee an overall `O(n)` time complexity? |

### Exact solution code

<details>
<summary>Open `P52_LongestConsecutiveSequence.java`</summary>

```java
package DSA.Hashmap;

import java.util.HashSet;
import java.util.Set;

/**
 * ============================================================================
 * [52 / 52] - LONGEST CONSECUTIVE SEQUENCE (LeetCode 128)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an unsorted array of integers `nums`, return the length of the longest
 * consecutive elements sequence. You must write an algorithm that runs in `O(n)` time.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Sorting Approach (O(n log n) Time | O(1) or O(n) Space):
 *    - Sort the array and scan for consecutive runs.
 *    - Fails the strict interview requirement for an `O(n)` time complexity due to the sorting step.
 *
 * 2. Optimal Hash Set Sequence Root Check (O(n) Time | O(n) Space):
 *    - **The Core Insight:** To achieve `O(n)`, we cannot afford to search for sequence continuations blindly.
 *      Instead, we must only initiate a count when we are looking at the **start** of a sequence.
 *    - **Step 1:** Insert all elements into a `HashSet<Integer>` for `O(1)` average-time lookups.
 *    - **Step 2:** Iterate through each unique number `num` in the set. Ask: *"Can `num` be the start of a sequence?"*
 *      It can **only** be the start if `!set.contains(num - 1)` is true. If `num - 1` exists, skip it—it will
 *      be counted as part of a longer sequence originating earlier.
 *    - **Step 3:** When a true start is found, count consecutive numbers (`num + 1, num + 2, ...`)
 *      while they exist in the set, and track the maximum length (`longestStreak`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Although there is a `while` loop inside a `for` loop, each number is visited and processed
 *           in the inner loop at most once, leading to a linear overall time complexity.
 * - Space: O(n) - Hash set storing unique integer values from the array.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `nums = [100, 4, 200, 1, 3, 2]` -> 4 (`[1, 2, 3, 4]`)
 * - `nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]` -> 9 (`[0, 1, 2, 3, 4, 5, 6, 7, 8]`)
 *
 * VISUAL DRY RUN (for `[100, 4, 200, 1, 3, 2]`):
 *   - Set contains: `{100, 4, 200, 1, 3, 2}`
 *   - Check 100: `99` is absent -> Start found! Extends to `100` (streak = 1). `longestStreak = 1`.
 *   - Check 4: `3` exists in set -> Skip (not a sequence root).
 *   - Check 1: `0` is absent -> Start found! Extends: 1 -> 2 -> 3 -> 4 (streak = 4). `longestStreak = 4`.
 *   - Returns `4`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does checking `!set.contains(num - 1)` guarantee an overall `O(n)` time complexity?
 *    (It ensures that the inner `while` loop only runs when we are at the absolute beginning of a sequence.
 *    Numbers in the middle of a sequence are skipped instantly, preventing redundant nested iterations.)
 * 2. What edge cases are handled automatically?
 *    (Null or empty arrays return `0` instantly, and arrays with duplicate values or single elements evaluate cleanly.)
 */
public class P52_LongestConsecutiveSequence {

    public static int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int longestStreak = 0;

        for (int num : set) {
            // Only initiate a count if 'num' is the start of a sequence
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                longestStreak = Math.max(longestStreak, currentStreak);
            }
        }

        return longestStreak;
    }

    public static void main(String[] args) {
        int[] nums1 = {100, 4, 200, 1, 3, 2};
        int[] nums2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};

        System.out.println("P52 Output (Test 1): " + longestConsecutive(nums1)); // Expected: 4 ([1, 2, 3, 4])
        System.out.println("P52 Output (Test 2): " + longestConsecutive(nums2)); // Expected: 9 ([0, 1, 2, 3, 4, 5, 6, 7, 8])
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
