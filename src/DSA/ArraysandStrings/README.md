# Arrays and Strings: Visual Problem Guide

This directory contains **24 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | MERGE SORTED ARRAY (LeetCode 88) | [`P01_MergeSortedArray.java`](P01_MergeSortedArray.java) | Array, string, or simulation |
| 2 | REMOVE ELEMENT (LeetCode 27) | [`P02_RemoveElement.java`](P02_RemoveElement.java) | Array, string, or simulation |
| 3 | REMOVE DUPLICATES FROM SORTED ARRAY (LeetCode 26) | [`P03_RemoveDuplicatesSortedArray.java`](P03_RemoveDuplicatesSortedArray.java) | Array, string, or simulation |
| 4 | REMOVE DUPLICATES FROM SORTED ARRAY II (LeetCode 80) | [`P04_RemoveDuplicatesSortedArrayII.java`](P04_RemoveDuplicatesSortedArrayII.java) | Array, string, or simulation |
| 5 | MAJORITY ELEMENT (LeetCode 169) | [`P05_MajorityElement.java`](P05_MajorityElement.java) | Array, string, or simulation |
| 6 | ROTATE ARRAY BY K STEPS (LeetCode 189) | [`P06_RotateArray.java`](P06_RotateArray.java) | Array, string, or simulation |
| 7 | BEST TIME TO BUY AND SELL STOCK (LeetCode 121) | [`P07_BestTimeToBuyAndSellStock.java`](P07_BestTimeToBuyAndSellStock.java) | Array, string, or simulation |
| 8 | BEST TIME TO BUY AND SELL STOCK II (LeetCode 122) | [`P08_BestTimeToBuyAndSellStockII.java`](P08_BestTimeToBuyAndSellStockII.java) | Array, string, or simulation |
| 9 | JUMP GAME (LeetCode 55) | [`P09_JumpGame.java`](P09_JumpGame.java) | Array, string, or simulation |
| 10 | JUMP GAME II (LeetCode 45) | [`P10_JumpGameII.java`](P10_JumpGameII.java) | Array, string, or simulation |
| 11 | H-INDEX (LeetCode 274) | [`P11_HIndex.java`](P11_HIndex.java) | Array, string, or simulation |
| 12 | INSERT DELETE GETRANDOM O(1) (LeetCode 380) | [`P12_InsertDeleteGetRandomO1.java`](P12_InsertDeleteGetRandomO1.java) | Array, string, or simulation |
| 13 | PRODUCT OF ARRAY EXCEPT SELF (LeetCode 238) | [`P13_ProductOfArrayExceptSelf.java`](P13_ProductOfArrayExceptSelf.java) | Array, string, or simulation |
| 14 | GAS STATION (LeetCode 134) | [`P14_GasStation.java`](P14_GasStation.java) | Array, string, or simulation |
| 15 | CANDY (LeetCode 135) | [`P15_Candy.java`](P15_Candy.java) | Array, string, or simulation |
| 16 | TRAPPING RAIN WATER (LeetCode 42) | [`P16_TrappingRainWater.java`](P16_TrappingRainWater.java) | Array, string, or simulation |
| 17 | ROMAN TO INTEGER (LeetCode 13) | [`P17_RomanToInteger.java`](P17_RomanToInteger.java) | Array, string, or simulation |
| 18 | INTEGER TO ROMAN (LeetCode 12) | [`P18_IntegerToRoman.java`](P18_IntegerToRoman.java) | Array, string, or simulation |
| 19 | LENGTH OF LAST WORD (LeetCode 58) | [`P19_LengthOfLastWord.java`](P19_LengthOfLastWord.java) | Array, string, or simulation |
| 20 | LONGEST COMMON PREFIX (LeetCode 14) | [`P20_LongestCommonPrefix.java`](P20_LongestCommonPrefix.java) | Array, string, or simulation |
| 21 | REVERSE WORDS IN A STRING (LeetCode 151) | [`P21_ReverseWordsInString.java`](P21_ReverseWordsInString.java) | Array, string, or simulation |
| 22 | ZIGZAG CONVERSION (LeetCode 6) | [`P22_ZigzagConversion.java`](P22_ZigzagConversion.java) | Array, string, or simulation |
| 23 | FIND THE INDEX OF FIRST OCCURRENCE IN STRING (LeetCode 28 / KMP) | [`P23_FindIndexOfFirstOccurrence.java`](P23_FindIndexOfFirstOccurrence.java) | Array, string, or simulation |
| 24 | TEXT JUSTIFICATION (LeetCode 68) | [`P24_TextJustification.java`](P24_TextJustification.java) | Array, string, or simulation |

---

## 1. MERGE SORTED ARRAY (LeetCode 88)

**Class:** `P01_MergeSortedArray`
**Source:** [`P01_MergeSortedArray.java`](P01_MergeSortedArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[01 / 24] - MERGE SORTED ARRAY (LeetCode 88)

PROBLEM:
Given sorted integer arrays `nums1` and `nums2`, merge `nums2` into `nums1`
in non-decreasing order. `nums1` has length `m + n`; its first `m` values
are valid and its final `n` positions are empty buffer space. Modify nums1
in-place and return nothing.

CONSTRAINTS:
- 0 <= m, n <= 200
- 1 <= m + n <= 200
- nums1 and nums2 are sorted in non-decreasing order.

EXAMPLES:
- nums1=[1,2,3,0,0,0], m=3, nums2=[2,5,6], n=3 -> [1,2,2,3,5,6]
- nums1=[1], m=1, nums2=[], n=0 -> [1]
- nums1=[0], m=0, nums2=[1], n=1 -> [1]

BRUTE FORCE:
Copy nums2 into the empty part of nums1, then sort all m+n values.
Time: O((m+n) log(m+n)); extra space depends on the sorting implementation.

MAIN LOGIC:
Compare the largest unread values from the ends of both arrays. Write the
larger value at `write = m+n-1`, then move that source pointer backwards.
Filling from right to left protects unread nums1 values from being overwritten.
Invariant: every position after `write` is already final and sorted.
Time: O(m+n); extra space: O(1).

VISUAL DRY RUN:
nums1=[1,2,3,0,0,0], nums2=[2,5,6]; p1=2, p2=2, write=5
- 3 vs 6 -> write 6 at index 5; p2=1, write=4
  nums1=[1,2,3,0,0,6]
- 3 vs 5 -> write 5 at index 4; p2=0, write=3
  nums1=[1,2,3,0,5,6]
- 3 vs 2 -> write 3 at index 3; p1=1, write=2
  nums1=[1,2,3,3,5,6]
- 2 vs 2 -> write nums2's 2 at index 2; p2=-1, write=1
  nums1=[1,2,2,3,5,6]
nums2 is exhausted; nums1's remaining [1,2] is already correctly placed.

CRITICAL THINKING CHECKPOINTS:
1. Why is writing from the back safer than writing from the front?
2. What exactly is finalized after each iteration?
3. Why can the algorithm stop when nums2 is exhausted?

The suffix after write is finalized after every iteration.
Compare the largest unread values and place the larger one at write.
Expected: [1, 2, 2, 3, 5, 6]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
nums1=[1,2,3,0,0,0], nums2=[2,5,6]; p1=2, p2=2, write=5
- 3 vs 6 -> write 6 at index 5; p2=1, write=4
  nums1=[1,2,3,0,0,6]
- 3 vs 5 -> write 5 at index 4; p2=0, write=3
  nums1=[1,2,3,0,5,6]
- 3 vs 2 -> write 3 at index 3; p1=1, write=2
  nums1=[1,2,3,3,5,6]
- 2 vs 2 -> write nums2's 2 at index 2; p2=-1, write=1
  nums1=[1,2,2,3,5,6]
nums2 is exhausted; nums1's remaining [1,2] is already correctly placed.

CRITICAL THINKING CHECKPOINTS:
1. Why is writing from the back safer than writing from the front?
2. What exactly is finalized after each iteration?
3. Why can the algorithm stop when nums2 is exhausted?

The suffix after write is finalized after every iteration.
Compare the largest unread values and place the larger one at write.
Expected: [1, 2, 2, 3, 5, 6]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time: O((m+n) log(m+n)); extra space depends on the sorting implementation. |
| Time: O(m+n); extra space: O(1). |

### Exact solution code

<details>
<summary>Open `P01_MergeSortedArray.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * [01 / 24] - MERGE SORTED ARRAY (LeetCode 88)
 *
 * PROBLEM:
 * Given sorted integer arrays `nums1` and `nums2`, merge `nums2` into `nums1`
 * in non-decreasing order. `nums1` has length `m + n`; its first `m` values
 * are valid and its final `n` positions are empty buffer space. Modify nums1
 * in-place and return nothing.
 *
 * CONSTRAINTS:
 * - 0 <= m, n <= 200
 * - 1 <= m + n <= 200
 * - nums1 and nums2 are sorted in non-decreasing order.
 *
 * EXAMPLES:
 * - nums1=[1,2,3,0,0,0], m=3, nums2=[2,5,6], n=3 -> [1,2,2,3,5,6]
 * - nums1=[1], m=1, nums2=[], n=0 -> [1]
 * - nums1=[0], m=0, nums2=[1], n=1 -> [1]
 *
 * BRUTE FORCE:
 * Copy nums2 into the empty part of nums1, then sort all m+n values.
 * Time: O((m+n) log(m+n)); extra space depends on the sorting implementation.
 *
 * MAIN LOGIC:
 * Compare the largest unread values from the ends of both arrays. Write the
 * larger value at `write = m+n-1`, then move that source pointer backwards.
 * Filling from right to left protects unread nums1 values from being overwritten.
 * Invariant: every position after `write` is already final and sorted.
 * Time: O(m+n); extra space: O(1).
 *
 * VISUAL DRY RUN:
 * nums1=[1,2,3,0,0,0], nums2=[2,5,6]; p1=2, p2=2, write=5
 * - 3 vs 6 -> write 6 at index 5; p2=1, write=4
 *   nums1=[1,2,3,0,0,6]
 * - 3 vs 5 -> write 5 at index 4; p2=0, write=3
 *   nums1=[1,2,3,0,5,6]
 * - 3 vs 2 -> write 3 at index 3; p1=1, write=2
 *   nums1=[1,2,3,3,5,6]
 * - 2 vs 2 -> write nums2's 2 at index 2; p2=-1, write=1
 *   nums1=[1,2,2,3,5,6]
 * nums2 is exhausted; nums1's remaining [1,2] is already correctly placed.
 *
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is writing from the back safer than writing from the front?
 * 2. What exactly is finalized after each iteration?
 * 3. Why can the algorithm stop when nums2 is exhausted?
 */
public class P01_MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;          // Pointer to last active item in nums1
        int p2 = n - 1;          // Pointer to last item in nums2
        int write = m + n - 1;   // Pointer to back of nums1

        // The suffix after write is finalized after every iteration.
        while (p2 >= 0) {
            // Compare the largest unread values and place the larger one at write.
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[write] = nums1[p1];
                p1--;
            } else {
                nums1[write] = nums2[p2];
                p2--;
            }
            write--;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        merge(nums1, 3, nums2, 3);
        System.out.println("P01 Output: " + Arrays.toString(nums1));
        // Expected: [1, 2, 2, 3, 5, 6]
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

## 2. REMOVE ELEMENT (LeetCode 27)

**Class:** `P02_RemoveElement`
**Source:** [`P02_RemoveElement.java`](P02_RemoveElement.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[02 / 24] - REMOVE ELEMENT (LeetCode 27)

PROBLEM:
Given an integer array `nums` and integer `val`, remove every occurrence of
val in-place. Return `k`, the number of remaining values. The first k
positions of nums must contain values different from val; their order may
be preserved, but the remaining positions do not matter.

CONSTRAINTS:
- 0 <= nums.length <= 100
- 0 <= nums[i], val <= 50

EXAMPLES:
- nums=[3,2,2,3], val=3 -> k=2, prefix=[2,2]
- nums=[0,1,2,2,3,0,4,2], val=2 -> k=5, prefix=[0,1,3,0,4]
- nums=[], val=1 -> k=0, prefix=[]

BRUTE FORCE:
For each matching value, shift every later value one position left. Repeated
shifting can take O(n^2) time and uses O(1) extra space.

MAIN LOGIC:
Scan with `read`. When nums[read] is valid, copy it to the next free
position `write`; when it equals val, skip it. Invariant: nums[0..write-1]
contains exactly the valid values seen so far, in their original order.
Time: O(n); extra space: O(1).

VISUAL DRY RUN:
nums=[3,2,2,3], val=3; read=0, write=0
- read=0: 3 equals val -> skip; write=0; nums=[3,2,2,3]
- read=1: 2 is valid -> nums[0]=2; write=1; nums=[2,2,2,3]
- read=2: 2 is valid -> nums[1]=2; write=2; nums=[2,2,2,3]
- read=3: 3 equals val -> skip; write=2
Return k=2; only prefix [2,2] is relevant.

CRITICAL THINKING CHECKPOINTS:
1. Why is it safe to overwrite an earlier position while read moves forward?
2. What does write represent before and after copying a valid value?
3. Why are values after index k-1 allowed to remain unchanged?

Preserve this valid value in the next position of the prefix.
Expected: k = 2, prefix = [2, 2]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
nums=[3,2,2,3], val=3; read=0, write=0
- read=0: 3 equals val -> skip; write=0; nums=[3,2,2,3]
- read=1: 2 is valid -> nums[0]=2; write=1; nums=[2,2,2,3]
- read=2: 2 is valid -> nums[1]=2; write=2; nums=[2,2,2,3]
- read=3: 3 equals val -> skip; write=2
Return k=2; only prefix [2,2] is relevant.

CRITICAL THINKING CHECKPOINTS:
1. Why is it safe to overwrite an earlier position while read moves forward?
2. What does write represent before and after copying a valid value?
3. Why are values after index k-1 allowed to remain unchanged?

Preserve this valid value in the next position of the prefix.
Expected: k = 2, prefix = [2, 2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time: O(n); extra space: O(1). |

### Exact solution code

<details>
<summary>Open `P02_RemoveElement.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * [02 / 24] - REMOVE ELEMENT (LeetCode 27)
 *
 * PROBLEM:
 * Given an integer array `nums` and integer `val`, remove every occurrence of
 * val in-place. Return `k`, the number of remaining values. The first k
 * positions of nums must contain values different from val; their order may
 * be preserved, but the remaining positions do not matter.
 *
 * CONSTRAINTS:
 * - 0 <= nums.length <= 100
 * - 0 <= nums[i], val <= 50
 *
 * EXAMPLES:
 * - nums=[3,2,2,3], val=3 -> k=2, prefix=[2,2]
 * - nums=[0,1,2,2,3,0,4,2], val=2 -> k=5, prefix=[0,1,3,0,4]
 * - nums=[], val=1 -> k=0, prefix=[]
 *
 * BRUTE FORCE:
 * For each matching value, shift every later value one position left. Repeated
 * shifting can take O(n^2) time and uses O(1) extra space.
 *
 * MAIN LOGIC:
 * Scan with `read`. When nums[read] is valid, copy it to the next free
 * position `write`; when it equals val, skip it. Invariant: nums[0..write-1]
 * contains exactly the valid values seen so far, in their original order.
 * Time: O(n); extra space: O(1).
 *
 * VISUAL DRY RUN:
 * nums=[3,2,2,3], val=3; read=0, write=0
 * - read=0: 3 equals val -> skip; write=0; nums=[3,2,2,3]
 * - read=1: 2 is valid -> nums[0]=2; write=1; nums=[2,2,2,3]
 * - read=2: 2 is valid -> nums[1]=2; write=2; nums=[2,2,2,3]
 * - read=3: 3 equals val -> skip; write=2
 * Return k=2; only prefix [2,2] is relevant.
 *
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is it safe to overwrite an earlier position while read moves forward?
 * 2. What does write represent before and after copying a valid value?
 * 3. Why are values after index k-1 allowed to remain unchanged?
 */
public class P02_RemoveElement {

    public static int removeElement(int[] nums, int val) {
        int write = 0;

        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != val) {
                // Preserve this valid value in the next position of the prefix.
                nums[write] = nums[read];
                write++;
            }
        }

        return write; // write is the count of valid elements k
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        int k = removeElement(nums, 3);
        System.out.println("P02 Output: k = " + k + ", prefix = " + Arrays.toString(Arrays.copyOf(nums, k)));
        // Expected: k = 2, prefix = [2, 2]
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

## 3. REMOVE DUPLICATES FROM SORTED ARRAY (LeetCode 26)

**Class:** `P03_RemoveDuplicatesSortedArray`
**Source:** [`P03_RemoveDuplicatesSortedArray.java`](P03_RemoveDuplicatesSortedArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[03 / 24] - REMOVE DUPLICATES FROM SORTED ARRAY (LeetCode 26)

PROBLEM:
Given a sorted integer array nums, remove duplicates in-place so every
distinct value appears exactly once. Return k; the first k positions must
contain the unique values in sorted order.

CONSTRAINTS:
- 0 <= nums.length <= 3 * 10^4
- -100 <= nums[i] <= 100
- nums is sorted in non-decreasing order.

EXAMPLES:
- [1,1,2] -> k=2, prefix=[1,2]
- [0,0,1,1,1,2,2,3,3,4] -> k=5, prefix=[0,1,2,3,4]
- [] -> k=0, prefix=[]

BRUTE FORCE:
Build a separate set/list of values not already seen. This is easy to
reason about but requires O(n) extra space; repeatedly removing from an
array can also take O(n^2) time because of shifting.

MAIN LOGIC:
Sorted order makes duplicates adjacent. Keep `write` at the next position
for a new value. If nums[read] differs from nums[read-1], copy it to
nums[write]. Invariant: nums[0..write-1] contains exactly the unique values
encountered so far. Time: O(n); extra space: O(1).

VISUAL DRY RUN:
nums=[0,0,1,1,1,2,2,3,3,4]; write=1; prefix starts [0]
- read=1: 0 equals previous 0 -> duplicate; write=1
- read=2: 1 differs -> nums[1]=1; write=2; prefix=[0,1]
- read=3: 1 equals previous -> skip; write=2
- read=4: 1 equals previous -> skip; write=2
- read=5: 2 differs -> nums[2]=2; write=3; prefix=[0,1,2]
- read=6: 2 equals previous -> skip
- read=7: 3 differs -> nums[3]=3; write=4; prefix=[0,1,2,3]
- read=8: 3 equals previous -> skip
- read=9: 4 differs -> nums[4]=4; write=5
Return k=5; valid prefix=[0,1,2,3,4].

CRITICAL THINKING CHECKPOINTS:
1. Why does comparing with the previous sorted value detect every duplicate?
2. Why can write never pass read?
3. What changes if the input is not sorted?

Expected: k = 5, prefix = [0, 1, 2, 3, 4]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
nums=[0,0,1,1,1,2,2,3,3,4]; write=1; prefix starts [0]
- read=1: 0 equals previous 0 -> duplicate; write=1
- read=2: 1 differs -> nums[1]=1; write=2; prefix=[0,1]
- read=3: 1 equals previous -> skip; write=2
- read=4: 1 equals previous -> skip; write=2
- read=5: 2 differs -> nums[2]=2; write=3; prefix=[0,1,2]
- read=6: 2 equals previous -> skip
- read=7: 3 differs -> nums[3]=3; write=4; prefix=[0,1,2,3]
- read=8: 3 equals previous -> skip
- read=9: 4 differs -> nums[4]=4; write=5
Return k=5; valid prefix=[0,1,2,3,4].

CRITICAL THINKING CHECKPOINTS:
1. Why does comparing with the previous sorted value detect every duplicate?
2. Why can write never pass read?
3. What changes if the input is not sorted?

Expected: k = 5, prefix = [0, 1, 2, 3, 4]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| encountered so far. Time: O(n); extra space: O(1). |

### Exact solution code

<details>
<summary>Open `P03_RemoveDuplicatesSortedArray.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * [03 / 24] - REMOVE DUPLICATES FROM SORTED ARRAY (LeetCode 26)
 *
 * PROBLEM:
 * Given a sorted integer array nums, remove duplicates in-place so every
 * distinct value appears exactly once. Return k; the first k positions must
 * contain the unique values in sorted order.
 *
 * CONSTRAINTS:
 * - 0 <= nums.length <= 3 * 10^4
 * - -100 <= nums[i] <= 100
 * - nums is sorted in non-decreasing order.
 *
 * EXAMPLES:
 * - [1,1,2] -> k=2, prefix=[1,2]
 * - [0,0,1,1,1,2,2,3,3,4] -> k=5, prefix=[0,1,2,3,4]
 * - [] -> k=0, prefix=[]
 *
 * BRUTE FORCE:
 * Build a separate set/list of values not already seen. This is easy to
 * reason about but requires O(n) extra space; repeatedly removing from an
 * array can also take O(n^2) time because of shifting.
 *
 * MAIN LOGIC:
 * Sorted order makes duplicates adjacent. Keep `write` at the next position
 * for a new value. If nums[read] differs from nums[read-1], copy it to
 * nums[write]. Invariant: nums[0..write-1] contains exactly the unique values
 * encountered so far. Time: O(n); extra space: O(1).
 *
 * VISUAL DRY RUN:
 * nums=[0,0,1,1,1,2,2,3,3,4]; write=1; prefix starts [0]
 * - read=1: 0 equals previous 0 -> duplicate; write=1
 * - read=2: 1 differs -> nums[1]=1; write=2; prefix=[0,1]
 * - read=3: 1 equals previous -> skip; write=2
 * - read=4: 1 equals previous -> skip; write=2
 * - read=5: 2 differs -> nums[2]=2; write=3; prefix=[0,1,2]
 * - read=6: 2 equals previous -> skip
 * - read=7: 3 differs -> nums[3]=3; write=4; prefix=[0,1,2,3]
 * - read=8: 3 equals previous -> skip
 * - read=9: 4 differs -> nums[4]=4; write=5
 * Return k=5; valid prefix=[0,1,2,3,4].
 *
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does comparing with the previous sorted value detect every duplicate?
 * 2. Why can write never pass read?
 * 3. What changes if the input is not sorted?
 */
public class P03_RemoveDuplicatesSortedArray {

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[read - 1]) {
                nums[write] = nums[read];
                write++;
            }
        }

        return write;
    }

    public static void main(String[] args) {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = removeDuplicates(nums);
        System.out.println("P03 Output: k = " + k + ", prefix = " + Arrays.toString(Arrays.copyOf(nums, k)));
        // Expected: k = 5, prefix = [0, 1, 2, 3, 4]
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

## 4. REMOVE DUPLICATES FROM SORTED ARRAY II (LeetCode 80)

**Class:** `P04_RemoveDuplicatesSortedArrayII`
**Source:** [`P04_RemoveDuplicatesSortedArrayII.java`](P04_RemoveDuplicatesSortedArrayII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[04 / 24] - REMOVE DUPLICATES FROM SORTED ARRAY II (LeetCode 80)

PROBLEM:
  Given a sorted integer array, remove duplicates in-place such that each
  unique element appears at most TWICE. Return k.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Universal pattern for "at most K duplicates":
    When deciding whether `nums[read]` can be accepted, compare it against the
    element placed `k` positions behind the write pointer: `nums[write - 2]`.
  - If `nums[read] == nums[write - 2]`, accepting it would make it the 3rd duplicate.
  - If `nums[read] != nums[write - 2]`, it is safe to keep.
  - Works cleanly without tracking explicit frequencies or edge cases.

COMPLEXITY:
  - Time:  O(n) - Single pass starting from index 2.
  - Space: O(1) - Constant auxiliary space.


EXAMPLE:
  Input:  nums = [1, 1, 1, 2, 2, 3]
  Output: k = 5, prefix = [1, 1, 2, 2, 3]

VISUAL DRY RUN:
  The first two values are always allowed, so write = 2.
  From read = 2 onward, compare the candidate with nums[write - 2].
  If they are equal, the candidate would be a third copy.

  - read=2, candidate=1, nums[write-2]=nums[0]=1
    Third 1 -> skip. write=2, valid prefix=[1,1].
  - read=3, candidate=2, nums[write-2]=nums[0]=1
    Safe -> nums[2]=2. write=3, prefix=[1,1,2].
  - read=4, candidate=2, nums[write-2]=nums[1]=1
    Safe -> nums[3]=2. write=4, prefix=[1,1,2,2].
  - read=5, candidate=3, nums[write-2]=nums[2]=2
    Safe -> nums[4]=3. write=5, prefix=[1,1,2,2,3].

  Return write = 5. Only the first five positions are part of the answer.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Compare candidate against the element 2 slots back in our valid window
Expected: k = 5, prefix = [1, 1, 2, 2, 3]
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
  The first two values are always allowed, so write = 2.
  From read = 2 onward, compare the candidate with nums[write - 2].
  If they are equal, the candidate would be a third copy.

  - read=2, candidate=1, nums[write-2]=nums[0]=1
    Third 1 -> skip. write=2, valid prefix=[1,1].
  - read=3, candidate=2, nums[write-2]=nums[0]=1
    Safe -> nums[2]=2. write=3, prefix=[1,1,2].
  - read=4, candidate=2, nums[write-2]=nums[1]=1
    Safe -> nums[3]=2. write=4, prefix=[1,1,2,2].
  - read=5, candidate=3, nums[write-2]=nums[2]=2
    Safe -> nums[4]=3. write=5, prefix=[1,1,2,2,3].

  Return write = 5. Only the first five positions are part of the answer.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Compare candidate against the element 2 slots back in our valid window
Expected: k = 5, prefix = [1, 1, 2, 2, 3]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass starting from index 2. |
| Space: O(1) - Constant auxiliary space. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P04_RemoveDuplicatesSortedArrayII.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * ============================================================================
 * [04 / 24] - REMOVE DUPLICATES FROM SORTED ARRAY II (LeetCode 80)
 * ============================================================================
 *
 * PROBLEM:
 *   Given a sorted integer array, remove duplicates in-place such that each
 *   unique element appears at most TWICE. Return k.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Universal pattern for "at most K duplicates":
 *     When deciding whether `nums[read]` can be accepted, compare it against the
 *     element placed `k` positions behind the write pointer: `nums[write - 2]`.
 *   - If `nums[read] == nums[write - 2]`, accepting it would make it the 3rd duplicate.
 *   - If `nums[read] != nums[write - 2]`, it is safe to keep.
 *   - Works cleanly without tracking explicit frequencies or edge cases.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Single pass starting from index 2.
 *   - Space: O(1) - Constant auxiliary space.
 *
 *
 * EXAMPLE:
 *   Input:  nums = [1, 1, 1, 2, 2, 3]
 *   Output: k = 5, prefix = [1, 1, 2, 2, 3]
 *
 * VISUAL DRY RUN:
 *   The first two values are always allowed, so write = 2.
 *   From read = 2 onward, compare the candidate with nums[write - 2].
 *   If they are equal, the candidate would be a third copy.
 *
 *   - read=2, candidate=1, nums[write-2]=nums[0]=1
 *     Third 1 -> skip. write=2, valid prefix=[1,1].
 *   - read=3, candidate=2, nums[write-2]=nums[0]=1
 *     Safe -> nums[2]=2. write=3, prefix=[1,1,2].
 *   - read=4, candidate=2, nums[write-2]=nums[1]=1
 *     Safe -> nums[3]=2. write=4, prefix=[1,1,2,2].
 *   - read=5, candidate=3, nums[write-2]=nums[2]=2
 *     Safe -> nums[4]=3. write=5, prefix=[1,1,2,2,3].
 *
 *   Return write = 5. Only the first five positions are part of the answer.
 *
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P04_RemoveDuplicatesSortedArrayII {

    public static int removeDuplicates(int[] nums) {
        if (nums.length <= 2) return nums.length;

        int write = 2;
        for (int read = 2; read < nums.length; read++) {
            // Compare candidate against the element 2 slots back in our valid window
            if (nums[read] != nums[write - 2]) {
                nums[write] = nums[read];
                write++;
            }
        }

        return write;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = removeDuplicates(nums);
        System.out.println("P04 Output: k = " + k + ", prefix = " + Arrays.toString(Arrays.copyOf(nums, k)));
        // Expected: k = 5, prefix = [1, 1, 2, 2, 3]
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

## 5. MAJORITY ELEMENT (LeetCode 169)

**Class:** `P05_MajorityElement`
**Source:** [`P05_MajorityElement.java`](P05_MajorityElement.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[05 / 24] - MAJORITY ELEMENT (LeetCode 169)

PROBLEM:
  Given an array of size n, return the element that appears > floor(n / 2) times.
  The majority element is guaranteed to exist.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Hash Map approach: O(n) time, O(n) space.
  - Sorting: O(n log n) time, return nums[n / 2].
  - Boyer-Moore Voting Algorithm: O(n) time, O(1) space:
    Think of elements voting against one another. If an element appears more
    than half the time, even if every other element cancels out one vote of this
    candidate, the true majority element will still have a positive count at the end.
    1. If count drops to 0, pick the current element as new candidate.
    2. If num == candidate, increment count; otherwise decrement count.

COMPLEXITY:
  - Time:  O(n) - One pass.
  - Space: O(1) - Two primitive variables.


EXAMPLE:
  Input: nums = [2, 2, 1, 1, 1, 2, 2]
  Output: 2

VISUAL DRY RUN:
  candidate = -, count = 0
  - num=2: count=0, choose candidate=2; same -> count=1
  - num=2: same as candidate; count=2
  - num=1: different; count=1
  - num=1: different; count=0
  - num=1: count=0, choose candidate=1; same -> count=1
  - num=2: different; count=0
  - num=2: count=0, choose candidate=2; same -> count=1
  Final candidate = 2. The majority guarantee makes this candidate correct.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: 2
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
  candidate = -, count = 0
  - num=2: count=0, choose candidate=2; same -> count=1
  - num=2: same as candidate; count=2
  - num=1: different; count=1
  - num=1: different; count=0
  - num=1: count=0, choose candidate=1; same -> count=1
  - num=2: different; count=0
  - num=2: count=0, choose candidate=2; same -> count=1
  Final candidate = 2. The majority guarantee makes this candidate correct.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Boyer-Moore Voting Algorithm: O(n) time, O(1) space: |
| COMPLEXITY: |
| Time: O(n) - One pass. |
| Space: O(1) - Two primitive variables. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P05_MajorityElement.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [05 / 24] - MAJORITY ELEMENT (LeetCode 169)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an array of size n, return the element that appears > floor(n / 2) times.
 *   The majority element is guaranteed to exist.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Hash Map approach: O(n) time, O(n) space.
 *   - Sorting: O(n log n) time, return nums[n / 2].
 *   - Boyer-Moore Voting Algorithm: O(n) time, O(1) space:
 *     Think of elements voting against one another. If an element appears more
 *     than half the time, even if every other element cancels out one vote of this
 *     candidate, the true majority element will still have a positive count at the end.
 *     1. If count drops to 0, pick the current element as new candidate.
 *     2. If num == candidate, increment count; otherwise decrement count.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - One pass.
 *   - Space: O(1) - Two primitive variables.
 *
 *
 * EXAMPLE:
 *   Input: nums = [2, 2, 1, 1, 1, 2, 2]
 *   Output: 2
 *
 * VISUAL DRY RUN:
 *   candidate = -, count = 0
 *   - num=2: count=0, choose candidate=2; same -> count=1
 *   - num=2: same as candidate; count=2
 *   - num=1: different; count=1
 *   - num=1: different; count=0
 *   - num=1: count=0, choose candidate=1; same -> count=1
 *   - num=2: different; count=0
 *   - num=2: count=0, choose candidate=2; same -> count=1
 *   Final candidate = 2. The majority guarantee makes this candidate correct.
 *
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P05_MajorityElement {

    public static int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2};
        System.out.println("P05 Output: " + majorityElement(nums));
        // Expected: 2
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

## 6. ROTATE ARRAY BY K STEPS (LeetCode 189)

**Class:** `P06_RotateArray`
**Source:** [`P06_RotateArray.java`](P06_RotateArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[06 / 24] - ROTATE ARRAY BY K STEPS (LeetCode 189)

PROBLEM:
  Given an integer array nums, rotate the array to the right by k steps in-place.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Normalize k: k = k % n (rotating by n steps yields the original array).
  - Reversal Algorithm:
    Rotating right by k means the last k elements move to the front, and the
    first (n - k) elements shift to the back.
    Example: [1, 2, 3, 4, 5, 6, 7], k = 3
    1. Reverse entire array:             [7, 6, 5, 4, 3, 2, 1]
    2. Reverse first k elements (0..k-1): [5, 6, 7, 4, 3, 2, 1]
    3. Reverse remaining (k..n-1):        [5, 6, 7, 1, 2, 3, 4]  -> Result!

COMPLEXITY:
  - Time:  O(n) - Reversing takes linear time total across 3 passes.
  - Space: O(1) - In-place element swaps.


EXAMPLE:
  Input: nums = [1, 2, 3, 4, 5, 6, 7], k = 3
  Output: [5, 6, 7, 1, 2, 3, 4]

VISUAL DRY RUN:
  - Reverse the whole array:
    [1,2,3,4,5,6,7] -> [7,6,5,4,3,2,1]
  - Reverse the first k=3 values:
    [7,6,5,4,3,2,1] -> [5,6,7,4,3,2,1]
  - Reverse the remaining values from index 3:
    [5,6,7,4,3,2,1] -> [5,6,7,1,2,3,4]
  The last three original values are now at the front, which is a right
  rotation by three positions.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Step 1: Reverse the whole array
Step 2: Reverse first k elements
Step 3: Reverse remaining n - k elements
Expected: [5, 6, 7, 1, 2, 3, 4]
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
  - Reverse the whole array:
    [1,2,3,4,5,6,7] -> [7,6,5,4,3,2,1]
  - Reverse the first k=3 values:
    [7,6,5,4,3,2,1] -> [5,6,7,4,3,2,1]
  - Reverse the remaining values from index 3:
    [5,6,7,4,3,2,1] -> [5,6,7,1,2,3,4]
  The last three original values are now at the front, which is a right
  rotation by three positions.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Step 1: Reverse the whole array
Step 2: Reverse first k elements
Step 3: Reverse remaining n - k elements
Expected: [5, 6, 7, 1, 2, 3, 4]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Reversing takes linear time total across 3 passes. |
| Space: O(1) - In-place element swaps. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P06_RotateArray.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * ============================================================================
 * [06 / 24] - ROTATE ARRAY BY K STEPS (LeetCode 189)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an integer array nums, rotate the array to the right by k steps in-place.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Normalize k: k = k % n (rotating by n steps yields the original array).
 *   - Reversal Algorithm:
 *     Rotating right by k means the last k elements move to the front, and the
 *     first (n - k) elements shift to the back.
 *     Example: [1, 2, 3, 4, 5, 6, 7], k = 3
 *     1. Reverse entire array:             [7, 6, 5, 4, 3, 2, 1]
 *     2. Reverse first k elements (0..k-1): [5, 6, 7, 4, 3, 2, 1]
 *     3. Reverse remaining (k..n-1):        [5, 6, 7, 1, 2, 3, 4]  -> Result!
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Reversing takes linear time total across 3 passes.
 *   - Space: O(1) - In-place element swaps.
 *
 *
 * EXAMPLE:
 *   Input: nums = [1, 2, 3, 4, 5, 6, 7], k = 3
 *   Output: [5, 6, 7, 1, 2, 3, 4]
 *
 * VISUAL DRY RUN:
 *   - Reverse the whole array:
 *     [1,2,3,4,5,6,7] -> [7,6,5,4,3,2,1]
 *   - Reverse the first k=3 values:
 *     [7,6,5,4,3,2,1] -> [5,6,7,4,3,2,1]
 *   - Reverse the remaining values from index 3:
 *     [5,6,7,4,3,2,1] -> [5,6,7,1,2,3,4]
 *   The last three original values are now at the front, which is a right
 *   rotation by three positions.
 *
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P06_RotateArray {

    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;

        // Step 1: Reverse the whole array
        reverse(nums, 0, n - 1);
        // Step 2: Reverse first k elements
        reverse(nums, 0, k - 1);
        // Step 3: Reverse remaining n - k elements
        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        rotate(nums, 3);
        System.out.println("P06 Output: " + Arrays.toString(nums));
        // Expected: [5, 6, 7, 1, 2, 3, 4]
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

## 7. BEST TIME TO BUY AND SELL STOCK (LeetCode 121)

**Class:** `P07_BestTimeToBuyAndSellStock`
**Source:** [`P07_BestTimeToBuyAndSellStock.java`](P07_BestTimeToBuyAndSellStock.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[07 / 24] - BEST TIME TO BUY AND SELL STOCK (LeetCode 121)

PROBLEM:
  Given an array prices[] where prices[i] is the price on the ith day,
  find the maximum profit from buying on one day and selling on a future day.
  If no profit is possible, return 0.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Naive: Check all pairs (i, j) with j > i -> O(n^2).
  - Optimal (One Pass): As you scan each day, ask:
    "If I sell today, what is the best past day I could have bought on?"
  - Track the minimum price seen so far (`minPrice`).
  - Profit if sold today is `price - minPrice`. Track the maximum profit encountered.

COMPLEXITY:
  - Time:  O(n) - Single pass through the prices array.
  - Space: O(1) - Only two scalar tracking variables.


EXAMPLE:
  Input: prices = [7, 1, 5, 3, 6, 4]
  Output: 5

VISUAL DRY RUN:
  price | minPrice | profit if sold today | maxProfit
  ------+----------+----------------------+----------
    7   |    7     |          -           |    0
    1   |    1     |          -           |    0
    5   |    1     |          4           |    4
    3   |    1     |          2           |    4
    6   |    1     |          5           |    5
    4   |    1     |          3           |    5
  The best decision is buy at 1 and sell at 6, giving profit 5.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: 5 (Buy at 1, Sell at 6)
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
  price | minPrice | profit if sold today | maxProfit
  ------+----------+----------------------+----------
    7   |    7     |          -           |    0
    1   |    1     |          -           |    0
    5   |    1     |          4           |    4
    3   |    1     |          2           |    4
    6   |    1     |          5           |    5
    4   |    1     |          3           |    5
  The best decision is buy at 1 and sell at 6, giving profit 5.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: 5 (Buy at 1, Sell at 6)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass through the prices array. |
| Space: O(1) - Only two scalar tracking variables. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P07_BestTimeToBuyAndSellStock.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [07 / 24] - BEST TIME TO BUY AND SELL STOCK (LeetCode 121)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an array prices[] where prices[i] is the price on the ith day,
 *   find the maximum profit from buying on one day and selling on a future day.
 *   If no profit is possible, return 0.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Naive: Check all pairs (i, j) with j > i -> O(n^2).
 *   - Optimal (One Pass): As you scan each day, ask:
 *     "If I sell today, what is the best past day I could have bought on?"
 *   - Track the minimum price seen so far (`minPrice`).
 *   - Profit if sold today is `price - minPrice`. Track the maximum profit encountered.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Single pass through the prices array.
 *   - Space: O(1) - Only two scalar tracking variables.
 *
 *
 * EXAMPLE:
 *   Input: prices = [7, 1, 5, 3, 6, 4]
 *   Output: 5
 *
 * VISUAL DRY RUN:
 *   price | minPrice | profit if sold today | maxProfit
 *   ------+----------+----------------------+----------
 *     7   |    7     |          -           |    0
 *     1   |    1     |          -           |    0
 *     5   |    1     |          4           |    4
 *     3   |    1     |          2           |    4
 *     6   |    1     |          5           |    5
 *     4   |    1     |          3           |    5
 *   The best decision is buy at 1 and sell at 6, giving profit 5.
 *
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P07_BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price; // Record new historical low buy price
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("P07 Output: " + maxProfit(prices));
        // Expected: 5 (Buy at 1, Sell at 6)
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

## 8. BEST TIME TO BUY AND SELL STOCK II (LeetCode 122)

**Class:** `P08_BestTimeToBuyAndSellStockII`
**Source:** [`P08_BestTimeToBuyAndSellStockII.java`](P08_BestTimeToBuyAndSellStockII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[08 / 24] - BEST TIME TO BUY AND SELL STOCK II (LeetCode 122)

PROBLEM:
  You may complete as many transactions as you like (buy one and sell one
  multiple times). You cannot hold multiple shares at once. Find max profit.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Greedy Peak-Valley Strategy:
    Any continuous price climb from Day A to Day C can be broken into daily gains:
    (prices[C] - prices[A]) = (prices[C] - prices[B]) + (prices[B] - prices[A]).
  - Therefore, simply capture every positive daily slope:
    If prices[i] > prices[i - 1], accumulate (prices[i] - prices[i - 1]).

COMPLEXITY:
  - Time:  O(n) - Single linear iteration.
  - Space: O(1) - Constant auxiliary memory.


EXAMPLE:
  Input: prices = [7, 1, 5, 3, 6, 4]
  Output: 7

VISUAL DRY RUN:
  - 7 -> 1: price decreases; add 0. totalProfit=0
  - 1 -> 5: price increases; add 5-1=4. totalProfit=4
  - 5 -> 3: price decreases; add 0. totalProfit=4
  - 3 -> 6: price increases; add 6-3=3. totalProfit=7
  - 6 -> 4: price decreases; add 0. totalProfit=7
  The two profitable rises represent buy at 1/sell at 5 and buy at 3/sell
  at 6, for the maximum total profit of 7.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: 7 ((5 - 1) + (6 - 3))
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
  - 7 -> 1: price decreases; add 0. totalProfit=0
  - 1 -> 5: price increases; add 5-1=4. totalProfit=4
  - 5 -> 3: price decreases; add 0. totalProfit=4
  - 3 -> 6: price increases; add 6-3=3. totalProfit=7
  - 6 -> 4: price decreases; add 0. totalProfit=7
  The two profitable rises represent buy at 1/sell at 5 and buy at 3/sell
  at 6, for the maximum total profit of 7.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Expected: 7 ((5 - 1) + (6 - 3))
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear iteration. |
| Space: O(1) - Constant auxiliary memory. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P08_BestTimeToBuyAndSellStockII.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [08 / 24] - BEST TIME TO BUY AND SELL STOCK II (LeetCode 122)
 * ============================================================================
 *
 * PROBLEM:
 *   You may complete as many transactions as you like (buy one and sell one
 *   multiple times). You cannot hold multiple shares at once. Find max profit.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Greedy Peak-Valley Strategy:
 *     Any continuous price climb from Day A to Day C can be broken into daily gains:
 *     (prices[C] - prices[A]) = (prices[C] - prices[B]) + (prices[B] - prices[A]).
 *   - Therefore, simply capture every positive daily slope:
 *     If prices[i] > prices[i - 1], accumulate (prices[i] - prices[i - 1]).
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Single linear iteration.
 *   - Space: O(1) - Constant auxiliary memory.
 *
 *
 * EXAMPLE:
 *   Input: prices = [7, 1, 5, 3, 6, 4]
 *   Output: 7
 *
 * VISUAL DRY RUN:
 *   - 7 -> 1: price decreases; add 0. totalProfit=0
 *   - 1 -> 5: price increases; add 5-1=4. totalProfit=4
 *   - 5 -> 3: price decreases; add 0. totalProfit=4
 *   - 3 -> 6: price increases; add 6-3=3. totalProfit=7
 *   - 6 -> 4: price decreases; add 0. totalProfit=7
 *   The two profitable rises represent buy at 1/sell at 5 and buy at 3/sell
 *   at 6, for the maximum total profit of 7.
 *
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P08_BestTimeToBuyAndSellStockII {

    public static int maxProfit(int[] prices) {
        int totalProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                totalProfit += prices[i] - prices[i - 1];
            }
        }

        return totalProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("P08 Output: " + maxProfit(prices));
        // Expected: 7 ((5 - 1) + (6 - 3))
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

## 9. JUMP GAME (LeetCode 55)

**Class:** `P09_JumpGame`
**Source:** [`P09_JumpGame.java`](P09_JumpGame.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[09 / 24] - JUMP GAME (LeetCode 55)

PROBLEM:
  Given an array nums where nums[i] represents your maximum jump length from index i,
  determine if you are able to reach the last index starting at index 0.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - DP approach: Index i is reachable if any reachable j < i can jump to i -> O(n^2).
  - Greedy Optimal (Furthest Reachable Index):
    Maintain `maxReach`, the furthest index currently accessible.
    At index i:
      1. If i > maxReach, index i is unreachable -> return false immediately.
      2. Update `maxReach = Math.max(maxReach, i + nums[i])`.
      3. If `maxReach >= n - 1`, target reached -> return true early.

COMPLEXITY:
  - Time:  O(n) - Single scan.
  - Space: O(1) - Single tracker variable.


EXAMPLE:
  Input 1: nums = [2, 3, 1, 1, 4] -> true
  Input 2: nums = [3, 2, 1, 0, 4] -> false

VISUAL DRY RUN (Input 1):
  - i=0, nums[0]=2: maxReach=max(0,0+2)=2
  - i=1, nums[1]=3: maxReach=max(2,1+3)=4
    maxReach >= last index 4 -> return true.

VISUAL DRY RUN (Input 2):
  - i=0, nums[0]=3: maxReach=3
  - i=1, nums[1]=2: maxReach=3
  - i=2, nums[2]=1: maxReach=3
  - i=3, nums[3]=0: maxReach=3
  - i=4 is beyond maxReach=3 -> return false.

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
VISUAL DRY RUN (Input 1):
  - i=0, nums[0]=2: maxReach=max(0,0+2)=2
  - i=1, nums[1]=3: maxReach=max(2,1+3)=4
    maxReach >= last index 4 -> return true.

VISUAL DRY RUN (Input 2):
  - i=0, nums[0]=3: maxReach=3
  - i=1, nums[1]=2: maxReach=3
  - i=2, nums[2]=1: maxReach=3
  - i=3, nums[3]=0: maxReach=3
  - i=4 is beyond maxReach=3 -> return false.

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
| Time: O(n) - Single scan. |
| Space: O(1) - Single tracker variable. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P09_JumpGame.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [09 / 24] - JUMP GAME (LeetCode 55)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an array nums where nums[i] represents your maximum jump length from index i,
 *   determine if you are able to reach the last index starting at index 0.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - DP approach: Index i is reachable if any reachable j < i can jump to i -> O(n^2).
 *   - Greedy Optimal (Furthest Reachable Index):
 *     Maintain `maxReach`, the furthest index currently accessible.
 *     At index i:
 *       1. If i > maxReach, index i is unreachable -> return false immediately.
 *       2. Update `maxReach = Math.max(maxReach, i + nums[i])`.
 *       3. If `maxReach >= n - 1`, target reached -> return true early.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Single scan.
 *   - Space: O(1) - Single tracker variable.
 *
 *
 * EXAMPLE:
 *   Input 1: nums = [2, 3, 1, 1, 4] -> true
 *   Input 2: nums = [3, 2, 1, 0, 4] -> false
 *
 * VISUAL DRY RUN (Input 1):
 *   - i=0, nums[0]=2: maxReach=max(0,0+2)=2
 *   - i=1, nums[1]=3: maxReach=max(2,1+3)=4
 *     maxReach >= last index 4 -> return true.
 *
 * VISUAL DRY RUN (Input 2):
 *   - i=0, nums[0]=3: maxReach=3
 *   - i=1, nums[1]=2: maxReach=3
 *   - i=2, nums[2]=1: maxReach=3
 *   - i=3, nums[3]=0: maxReach=3
 *   - i=4 is beyond maxReach=3 -> return false.
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P09_JumpGame {

    public static boolean canJump(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) {
                return false; // Current index is beyond what was previously reachable
            }
            maxReach = Math.max(maxReach, i + nums[i]);
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 3, 1, 1, 4};
        int[] nums2 = {3, 2, 1, 0, 4};
        System.out.println("P09 Output (Test 1): " + canJump(nums1)); // Expected: true
        System.out.println("P09 Output (Test 2): " + canJump(nums2)); // Expected: false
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

## 10. JUMP GAME II (LeetCode 45)

**Class:** `P10_JumpGameII`
**Source:** [`P10_JumpGameII.java`](P10_JumpGameII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[10 / 24] - JUMP GAME II (LeetCode 45)

PROBLEM:
  Return the minimum number of jumps to reach index n - 1.
  You are guaranteed that you can reach the end.

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Think of this as an implicit BFS on 1D intervals (jump frontiers):
    - `currentEnd`: The right boundary of the current jump level.
    - `farthest`: The furthest index reachable with one extra jump from this level.
  - Iterate from index 0 up to n - 2 (we do not jump once we reach or pass n - 1):
    - Update `farthest = Math.max(farthest, i + nums[i])`.
    - When `i == currentEnd`, we've exhausted our current jump -> increment `jumps`,
      set `currentEnd = farthest`.

COMPLEXITY:
  - Time:  O(n) - Linear pass through the array.
  - Space: O(1) - Constant variables.


EXAMPLE: nums = [2, 3, 1, 1, 4] -> minimum jumps = 2

VISUAL DRY RUN:
  Start: jumps=0, currentEnd=0, farthest=0.
  - i=0: farthest=max(0, 0+2)=2. i reached currentEnd, so finish jump 1
    and set currentEnd=2.
  - i=1: farthest=max(2, 1+3)=4.
  - i=2: farthest=max(4, 2+1)=4. i reached currentEnd, so finish jump 2
    and set currentEnd=4 (the last index).
  Return jumps=2: path can be 0 -> 1 -> 4.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Exhausted the range of the current jump level
Expected: 2 (0 -> 1 -> 4)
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
  Start: jumps=0, currentEnd=0, farthest=0.
  - i=0: farthest=max(0, 0+2)=2. i reached currentEnd, so finish jump 1
    and set currentEnd=2.
  - i=1: farthest=max(2, 1+3)=4.
  - i=2: farthest=max(4, 2+1)=4. i reached currentEnd, so finish jump 2
    and set currentEnd=4 (the last index).
  Return jumps=2: path can be 0 -> 1 -> 4.


CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Exhausted the range of the current jump level
Expected: 2 (0 -> 1 -> 4)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Linear pass through the array. |
| Space: O(1) - Constant variables. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P10_JumpGameII.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [10 / 24] - JUMP GAME II (LeetCode 45)
 * ============================================================================
 *
 * PROBLEM:
 *   Return the minimum number of jumps to reach index n - 1.
 *   You are guaranteed that you can reach the end.
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Think of this as an implicit BFS on 1D intervals (jump frontiers):
 *     - `currentEnd`: The right boundary of the current jump level.
 *     - `farthest`: The furthest index reachable with one extra jump from this level.
 *   - Iterate from index 0 up to n - 2 (we do not jump once we reach or pass n - 1):
 *     - Update `farthest = Math.max(farthest, i + nums[i])`.
 *     - When `i == currentEnd`, we've exhausted our current jump -> increment `jumps`,
 *       set `currentEnd = farthest`.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Linear pass through the array.
 *   - Space: O(1) - Constant variables.
 *
 *
 * EXAMPLE: nums = [2, 3, 1, 1, 4] -> minimum jumps = 2
 *
 * VISUAL DRY RUN:
 *   Start: jumps=0, currentEnd=0, farthest=0.
 *   - i=0: farthest=max(0, 0+2)=2. i reached currentEnd, so finish jump 1
 *     and set currentEnd=2.
 *   - i=1: farthest=max(2, 1+3)=4.
 *   - i=2: farthest=max(4, 2+1)=4. i reached currentEnd, so finish jump 2
 *     and set currentEnd=4 (the last index).
 *   Return jumps=2: path can be 0 -> 1 -> 4.
 *
 *
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P10_JumpGameII {

    public static int jump(int[] nums) {
        if (nums.length <= 1) return 0;

        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            // Exhausted the range of the current jump level
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;

                if (currentEnd >= nums.length - 1) {
                    break;
                }
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println("P10 Output: " + jump(nums));
        // Expected: 2 (0 -> 1 -> 4)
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

## 11. H-INDEX (LeetCode 274)

**Class:** `P11_HIndex`
**Source:** [`P11_HIndex.java`](P11_HIndex.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[11 / 24] - H-INDEX (LeetCode 274)

1. PROBLEM EXPLANATION:
You are given an array of integers `citations`, where `citations[i]` represents
the number of times the i-th research paper has been cited.

Your goal is to compute the researcher's "h-index".

In simple terms, an h-index of `h` means:
  "The researcher has published at least `h` papers that have EACH been
   cited at least `h` times."

We want the LARGEST possible value for `h`.


2. CRUCIAL OBSERVATION ("THE AHA! MOMENT"):
If a researcher published `n` papers in total:
- Can their h-index ever be n + 1? NO. Because they only wrote n papers.
- Therefore, 0 <= h <= n.
- Any paper with citations >= n can just be treated as having "n or more citations".
  Whether a paper has 5 citations or 5,000,000 citations, it counts toward the
  exact same threshold if n = 5.

This allows us to use an array of size `n + 1` (a Bucket/Counting Sort)
instead of sorting the whole array in O(n log n).


3. WALKTHROUGH CASES & EXAMPLES:

[Case 1: Standard Mixed Values]
Input: citations = [3, 0, 6, 1, 5] (Total papers n = 5)
Let's test possible values of h from highest (5) down to 0:
- Can h = 5? Need 5 papers with >= 5 citations. Papers: [6, 5] (only 2 papers) -> No.
- Can h = 4? Need 4 papers with >= 4 citations. Papers: [6, 5] (only 2 papers) -> No.
- Can h = 3? Need 3 papers with >= 3 citations. Papers: [3, 6, 5] (exactly 3 papers) -> YES!
Output: 3

[Case 2: All Zero Citations (Researcher with no impact yet)]
Input: citations = [0, 0, 0] (Total papers n = 3)
- Can h = 3? Need 3 papers with >= 3 citations. (0 papers) -> No.
- Can h = 2? Need 2 papers with >= 2 citations. (0 papers) -> No.
- Can h = 1? Need 1 paper with >= 1 citation.   (0 papers) -> No.
- Can h = 0? Need 0 papers with >= 0 citations. -> YES.
Output: 0

[Case 3: All Citations Extremely High]
Input: citations = [100, 200] (Total papers n = 2)
- Can h = 2? Need 2 papers with >= 2 citations. Both [100, 200] qualify! -> YES.
Output: 2
Note: Even though citations are 100+, h cannot exceed n (which is 2).

[Case 4: Single Paper]
Input: citations = [10] (n = 1)
- Can h = 1? Need 1 paper with >= 1 citation. [10] qualifies! -> YES.
Output: 1


4. ALGORITHM (Bucket Sort - O(n) Time, O(n) Space):
1. Create `buckets` of size `n + 1`.
   - `buckets[k]` stores the number of papers with EXACTLY `k` citations (for 0 <= k < n).
   - `buckets[n]` stores the number of papers with `n` OR MORE citations.
2. Traverse backwards from `h = n` down to `0`, keeping a running sum of papers.
3. The first `h` where `paperCount >= h` is guaranteed to be our answer.

Step 1: Count how many papers fall into each citation bucket
Step 2: Accumulate papers from highest possible citation count down to 0
Test Case 1: Standard mixed
Test Case 2: All zeros
Test Case 3: Values exceeding length
Test Case 4: Single element
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "h-index"

index : 0 1 2 3 4 5 6
value : h - i n d e x
```

#### Actual state trace from the source

```text
3. WALKTHROUGH CASES & EXAMPLES:

[Case 1: Standard Mixed Values]
Input: citations = [3, 0, 6, 1, 5] (Total papers n = 5)
Let's test possible values of h from highest (5) down to 0:
- Can h = 5? Need 5 papers with >= 5 citations. Papers: [6, 5] (only 2 papers) -> No.
- Can h = 4? Need 4 papers with >= 4 citations. Papers: [6, 5] (only 2 papers) -> No.
- Can h = 3? Need 3 papers with >= 3 citations. Papers: [3, 6, 5] (exactly 3 papers) -> YES!
Output: 3

[Case 2: All Zero Citations (Researcher with no impact yet)]
Input: citations = [0, 0, 0] (Total papers n = 3)
- Can h = 3? Need 3 papers with >= 3 citations. (0 papers) -> No.
- Can h = 2? Need 2 papers with >= 2 citations. (0 papers) -> No.
- Can h = 1? Need 1 paper with >= 1 citation.   (0 papers) -> No.
- Can h = 0? Need 0 papers with >= 0 citations. -> YES.
Output: 0

[Case 3: All Citations Extremely High]
Input: citations = [100, 200] (Total papers n = 2)
- Can h = 2? Need 2 papers with >= 2 citations. Both [100, 200] qualify! -> YES.
Output: 2
Note: Even though citations are 100+, h cannot exceed n (which is 2).

[Case 4: Single Paper]
Input: citations = [10] (n = 1)
- Can h = 1? Need 1 paper with >= 1 citation. [10] qualifies! -> YES.
Output: 1


4. ALGORITHM (Bucket Sort - O(n) Time, O(n) Space):
1. Create `buckets` of size `n + 1`.
   - `buckets[k]` stores the number of papers with EXACTLY `k` citations (for 0 <= k < n).
   - `buckets[n]` stores the number of papers with `n` OR MORE citations.
2. Traverse backwards from `h = n` down to `0`, keeping a running sum of papers.
3. The first `h` where `paperCount >= h` is guaranteed to be our answer.

Step 1: Count how many papers fall into each citation bucket
Step 2: Accumulate papers from highest possible citation count down to 0
Test Case 1: Standard mixed
Test Case 2: All zeros
Test Case 3: Values exceeding length
Test Case 4: Single element
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P11_HIndex.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [11 / 24] - H-INDEX (LeetCode 274)
 * ============================================================================
 *
 * 1. PROBLEM EXPLANATION:
 * ----------------------------------------------------------------------------
 * You are given an array of integers `citations`, where `citations[i]` represents
 * the number of times the i-th research paper has been cited.
 *
 * Your goal is to compute the researcher's "h-index".
 *
 * In simple terms, an h-index of `h` means:
 *   "The researcher has published at least `h` papers that have EACH been
 *    cited at least `h` times."
 *
 * We want the LARGEST possible value for `h`.
 *
 *
 * 2. CRUCIAL OBSERVATION ("THE AHA! MOMENT"):
 * ----------------------------------------------------------------------------
 * If a researcher published `n` papers in total:
 * - Can their h-index ever be n + 1? NO. Because they only wrote n papers.
 * - Therefore, 0 <= h <= n.
 * - Any paper with citations >= n can just be treated as having "n or more citations".
 *   Whether a paper has 5 citations or 5,000,000 citations, it counts toward the
 *   exact same threshold if n = 5.
 *
 * This allows us to use an array of size `n + 1` (a Bucket/Counting Sort)
 * instead of sorting the whole array in O(n log n).
 *
 *
 * 3. WALKTHROUGH CASES & EXAMPLES:
 * ----------------------------------------------------------------------------
 *
 * [Case 1: Standard Mixed Values]
 * Input: citations = [3, 0, 6, 1, 5] (Total papers n = 5)
 * Let's test possible values of h from highest (5) down to 0:
 * - Can h = 5? Need 5 papers with >= 5 citations. Papers: [6, 5] (only 2 papers) -> No.
 * - Can h = 4? Need 4 papers with >= 4 citations. Papers: [6, 5] (only 2 papers) -> No.
 * - Can h = 3? Need 3 papers with >= 3 citations. Papers: [3, 6, 5] (exactly 3 papers) -> YES!
 * Output: 3
 *
 * [Case 2: All Zero Citations (Researcher with no impact yet)]
 * Input: citations = [0, 0, 0] (Total papers n = 3)
 * - Can h = 3? Need 3 papers with >= 3 citations. (0 papers) -> No.
 * - Can h = 2? Need 2 papers with >= 2 citations. (0 papers) -> No.
 * - Can h = 1? Need 1 paper with >= 1 citation.   (0 papers) -> No.
 * - Can h = 0? Need 0 papers with >= 0 citations. -> YES.
 * Output: 0
 *
 * [Case 3: All Citations Extremely High]
 * Input: citations = [100, 200] (Total papers n = 2)
 * - Can h = 2? Need 2 papers with >= 2 citations. Both [100, 200] qualify! -> YES.
 * Output: 2
 * Note: Even though citations are 100+, h cannot exceed n (which is 2).
 *
 * [Case 4: Single Paper]
 * Input: citations = [10] (n = 1)
 * - Can h = 1? Need 1 paper with >= 1 citation. [10] qualifies! -> YES.
 * Output: 1
 *
 *
 * 4. ALGORITHM (Bucket Sort - O(n) Time, O(n) Space):
 * ----------------------------------------------------------------------------
 * 1. Create `buckets` of size `n + 1`.
 *    - `buckets[k]` stores the number of papers with EXACTLY `k` citations (for 0 <= k < n).
 *    - `buckets[n]` stores the number of papers with `n` OR MORE citations.
 * 2. Traverse backwards from `h = n` down to `0`, keeping a running sum of papers.
 * 3. The first `h` where `paperCount >= h` is guaranteed to be our answer.
 * ============================================================================
 */
public class P11_HIndex {

    public static int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];

        // Step 1: Count how many papers fall into each citation bucket
        for (int c : citations) {
            if (c >= n) {
                buckets[n]++;
            } else {
                buckets[c]++;
            }
        }

        // Step 2: Accumulate papers from highest possible citation count down to 0
        int paperCount = 0;
        for (int h = n; h >= 0; h--) {
            paperCount += buckets[h];
            if (paperCount >= h) {
                return h;
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        // Test Case 1: Standard mixed
        int[] case1 = {3, 0, 6, 1, 5};
        System.out.println("Case 1 Output: " + hIndex(case1)); // Expected: 3

        // Test Case 2: All zeros
        int[] case2 = {0, 0, 0};
        System.out.println("Case 2 Output: " + hIndex(case2)); // Expected: 0

        // Test Case 3: Values exceeding length
        int[] case3 = {100, 200};
        System.out.println("Case 3 Output: " + hIndex(case3)); // Expected: 2

        // Test Case 4: Single element
        int[] case4 = {10};
        System.out.println("Case 4 Output: " + hIndex(case4)); // Expected: 1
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

## 12. INSERT DELETE GETRANDOM O(1) (LeetCode 380)

**Class:** `P12_InsertDeleteGetRandomO1`
**Source:** [`P12_InsertDeleteGetRandomO1.java`](P12_InsertDeleteGetRandomO1.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[12 / 24] - INSERT DELETE GETRANDOM O(1) (LeetCode 380)

1. PROBLEM STATEMENT:
Design a data structure `RandomizedSet` supporting three operations:
  - insert(val):    Inserts `val` if not present. Returns true if added, false if already exists.
  - remove(val):    Removes `val` if present. Returns true if removed, false if not found.
  - getRandom():    Returns a random element from the current set.
                    Each element MUST have the exact same probability of being chosen: 1 / N.

CONSTRAINT:
  All three operations must execute in AVERAGE O(1) time complexity.


2. THE ARCHITECTURAL DILEMMA ("WHY A SINGLE STRUCTURE FAILS"):
Attempt A: HashSet / HashMap alone
  - insert(val): O(1) average.
  - remove(val): O(1) average.
  - getRandom(): FAILS O(1). Hash buckets have gaps/collisions and no contiguous
    0-based index. To pick uniformly, you must traverse or convert to an array -> O(N).

Attempt B: Dynamic Array (ArrayList) alone
  - getRandom(): O(1) via random index `rand.nextInt(list.size())`.
  - insert(val): O(1) amortized append.
  - remove(val): FAILS O(1). Deleting an element from the middle of an array
    requires shifting all subsequent elements to the left -> O(N).


3. THE "AHA!" MOMENT: DUAL STRUCTURE + SWAP-AND-POP
Combine both structures:
  1. `ArrayList<Integer> list`:
     Stores all distinct values contiguously so `getRandom()` is a trivial O(1) index lookup.
  2. `HashMap<Integer, Integer> valToIndex`:
     Maps `value -> its index in list`, giving O(1) lookup to check existence and position.

THE "SWAP-AND-POP" TRICK FOR O(1) DELETION:
  Removing the last element of an ArrayList takes O(1) because zero elements need to shift!
  Therefore, to delete any arbitrary element at `index`:
    Step a: Grab the very last element in the list: `lastVal = list.get(list.size() - 1)`.
    Step b: Overwrite slot `index` with `lastVal`.
    Step c: Update `valToIndex` so `lastVal` points to its new home (`index`).
    Step d: Pop the duplicate trailing slot off the list: `list.remove(list.size() - 1)`.
    Step e: Delete the original target `val` from the map.


4. DETAILED TRACE & EDGE CASES:
Case 1: Standard Deletion (Element in the middle)
  State: list = [10, 20, 30, 40], map = {10:0, 20:1, 30:2, 40:3}
  Call:  remove(20)  (target index = 1, lastElement = 40)
    1. Move 40 to index 1: list becomes [10, 40, 30, 40]
    2. Update map: map.put(40, 1)
    3. Pop tail: list becomes [10, 40, 30]
    4. Remove 20 from map: map.remove(20)
  Result: list = [10, 40, 30], map = {10:0, 40:1, 30:2} in O(1) time.

Case 2: Removing the Last Element (No actual swap needed)
  State: list = [10, 20, 30], map = {10:0, 20:1, 30:2}
  Call:  remove(30)  (target index = 2, lastElement = 30)
    1. list.set(2, 30) -> list stays [10, 20, 30]
    2. map.put(30, 2)
    3. list.remove(2)  -> list becomes [10, 20]
    4. map.remove(30)  -> 30 removed from map
  *Note: Because Step 1 and 2 write before Step 3 and 4 remove,
         removing the tail works naturally without extra if/else checks!*

Case 3: Removing the Only Element (Size = 1)
  State: list = [5], map = {5:0}
  Call:  remove(5)
    - list.set(0, 5), map.put(5, 0)
    - list.remove(0) -> list becomes empty []
    - map.remove(5)  -> map becomes empty {}


5. COMPLEXITY:
- Time:
    - insert(val):  O(1) average (HashMap put + ArrayList append).
    - remove(val):  O(1) average (HashMap get/remove + ArrayList set/remove last).
    - getRandom():  O(1) (random integer generation + ArrayList index access).
- Space:
    - O(N) where N is the number of distinct elements stored across the list and map.

Already present: cannot insert duplicates
New element goes to the end of the list (index = current size)
Not present: nothing to remove
Step 1: Overwrite target slot with the last element
Step 2: Delete the trailing element and clear target from the map
Pick a uniform random index from [0, list.size() - 1]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
4. DETAILED TRACE & EDGE CASES:
Case 1: Standard Deletion (Element in the middle)
  State: list = [10, 20, 30, 40], map = {10:0, 20:1, 30:2, 40:3}
  Call:  remove(20)  (target index = 1, lastElement = 40)
    1. Move 40 to index 1: list becomes [10, 40, 30, 40]
    2. Update map: map.put(40, 1)
    3. Pop tail: list becomes [10, 40, 30]
    4. Remove 20 from map: map.remove(20)
  Result: list = [10, 40, 30], map = {10:0, 40:1, 30:2} in O(1) time.

Case 2: Removing the Last Element (No actual swap needed)
  State: list = [10, 20, 30], map = {10:0, 20:1, 30:2}
  Call:  remove(30)  (target index = 2, lastElement = 30)
    1. list.set(2, 30) -> list stays [10, 20, 30]
    2. map.put(30, 2)
    3. list.remove(2)  -> list becomes [10, 20]
    4. map.remove(30)  -> 30 removed from map
  *Note: Because Step 1 and 2 write before Step 3 and 4 remove,
         removing the tail works naturally without extra if/else checks!*

Case 3: Removing the Only Element (Size = 1)
  State: list = [5], map = {5:0}
  Call:  remove(5)
    - list.set(0, 5), map.put(5, 0)
    - list.remove(0) -> list becomes empty []
    - map.remove(5)  -> map becomes empty {}


5. COMPLEXITY:
- Time:
    - insert(val):  O(1) average (HashMap put + ArrayList append).
    - remove(val):  O(1) average (HashMap get/remove + ArrayList set/remove last).
    - getRandom():  O(1) (random integer generation + ArrayList index access).
- Space:
    - O(N) where N is the number of distinct elements stored across the list and map.

Already present: cannot insert duplicates
New element goes to the end of the list (index = current size)
Not present: nothing to remove
Step 1: Overwrite target slot with the last element
Step 2: Delete the trailing element and clear target from the map
Pick a uniform random index from [0, list.size() - 1]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| All three operations must execute in AVERAGE O(1) time complexity. |
| 5. COMPLEXITY: |
| Time: |
| Space: |

### Exact solution code

<details>
<summary>Open `P12_InsertDeleteGetRandomO1.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * ============================================================================
 * [12 / 24] - INSERT DELETE GETRANDOM O(1) (LeetCode 380)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Design a data structure `RandomizedSet` supporting three operations:
 *   - insert(val):    Inserts `val` if not present. Returns true if added, false if already exists.
 *   - remove(val):    Removes `val` if present. Returns true if removed, false if not found.
 *   - getRandom():    Returns a random element from the current set.
 *                     Each element MUST have the exact same probability of being chosen: 1 / N.
 *
 * CONSTRAINT:
 *   All three operations must execute in AVERAGE O(1) time complexity.
 *
 *
 * 2. THE ARCHITECTURAL DILEMMA ("WHY A SINGLE STRUCTURE FAILS"):
 * ----------------------------------------------------------------------------
 * Attempt A: HashSet / HashMap alone
 *   - insert(val): O(1) average.
 *   - remove(val): O(1) average.
 *   - getRandom(): FAILS O(1). Hash buckets have gaps/collisions and no contiguous
 *     0-based index. To pick uniformly, you must traverse or convert to an array -> O(N).
 *
 * Attempt B: Dynamic Array (ArrayList) alone
 *   - getRandom(): O(1) via random index `rand.nextInt(list.size())`.
 *   - insert(val): O(1) amortized append.
 *   - remove(val): FAILS O(1). Deleting an element from the middle of an array
 *     requires shifting all subsequent elements to the left -> O(N).
 *
 *
 * 3. THE "AHA!" MOMENT: DUAL STRUCTURE + SWAP-AND-POP
 * ----------------------------------------------------------------------------
 * Combine both structures:
 *   1. `ArrayList<Integer> list`:
 *      Stores all distinct values contiguously so `getRandom()` is a trivial O(1) index lookup.
 *   2. `HashMap<Integer, Integer> valToIndex`:
 *      Maps `value -> its index in list`, giving O(1) lookup to check existence and position.
 *
 * THE "SWAP-AND-POP" TRICK FOR O(1) DELETION:
 *   Removing the last element of an ArrayList takes O(1) because zero elements need to shift!
 *   Therefore, to delete any arbitrary element at `index`:
 *     Step a: Grab the very last element in the list: `lastVal = list.get(list.size() - 1)`.
 *     Step b: Overwrite slot `index` with `lastVal`.
 *     Step c: Update `valToIndex` so `lastVal` points to its new home (`index`).
 *     Step d: Pop the duplicate trailing slot off the list: `list.remove(list.size() - 1)`.
 *     Step e: Delete the original target `val` from the map.
 *
 *
 * 4. DETAILED TRACE & EDGE CASES:
 * ----------------------------------------------------------------------------
 * Case 1: Standard Deletion (Element in the middle)
 *   State: list = [10, 20, 30, 40], map = {10:0, 20:1, 30:2, 40:3}
 *   Call:  remove(20)  (target index = 1, lastElement = 40)
 *     1. Move 40 to index 1: list becomes [10, 40, 30, 40]
 *     2. Update map: map.put(40, 1)
 *     3. Pop tail: list becomes [10, 40, 30]
 *     4. Remove 20 from map: map.remove(20)
 *   Result: list = [10, 40, 30], map = {10:0, 40:1, 30:2} in O(1) time.
 *
 * Case 2: Removing the Last Element (No actual swap needed)
 *   State: list = [10, 20, 30], map = {10:0, 20:1, 30:2}
 *   Call:  remove(30)  (target index = 2, lastElement = 30)
 *     1. list.set(2, 30) -> list stays [10, 20, 30]
 *     2. map.put(30, 2)
 *     3. list.remove(2)  -> list becomes [10, 20]
 *     4. map.remove(30)  -> 30 removed from map
 *   *Note: Because Step 1 and 2 write before Step 3 and 4 remove,
 *          removing the tail works naturally without extra if/else checks!*
 *
 * Case 3: Removing the Only Element (Size = 1)
 *   State: list = [5], map = {5:0}
 *   Call:  remove(5)
 *     - list.set(0, 5), map.put(5, 0)
 *     - list.remove(0) -> list becomes empty []
 *     - map.remove(5)  -> map becomes empty {}
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time:
 *     - insert(val):  O(1) average (HashMap put + ArrayList append).
 *     - remove(val):  O(1) average (HashMap get/remove + ArrayList set/remove last).
 *     - getRandom():  O(1) (random integer generation + ArrayList index access).
 * - Space:
 *     - O(N) where N is the number of distinct elements stored across the list and map.
 */
public class P12_InsertDeleteGetRandomO1 {

    static class RandomizedSet {
        private final Map<Integer, Integer> valToIndex;
        private final List<Integer> list;
        private final Random rand;

        public RandomizedSet() {
            this.valToIndex = new HashMap<>();
            this.list = new ArrayList<>();
            this.rand = new Random();
        }

        public boolean insert(int val) {
            // Already present: cannot insert duplicates
            if (valToIndex.containsKey(val)) {
                return false;
            }

            // New element goes to the end of the list (index = current size)
            valToIndex.put(val, list.size());
            list.add(val);
            return true;
        }

        public boolean remove(int val) {
            // Not present: nothing to remove
            if (!valToIndex.containsKey(val)) {
                return false;
            }

            int index = valToIndex.get(val);
            int lastElement = list.get(list.size() - 1);

            // Step 1: Overwrite target slot with the last element
            list.set(index, lastElement);
            valToIndex.put(lastElement, index);

            // Step 2: Delete the trailing element and clear target from the map
            list.remove(list.size() - 1);
            valToIndex.remove(val);

            return true;
        }

        public int getRandom() {
            // Pick a uniform random index from [0, list.size() - 1]
            return list.get(rand.nextInt(list.size()));
        }
    }

    public static void main(String[] args) {
        RandomizedSet set = new RandomizedSet();
        System.out.println("Insert 1: " + set.insert(1));  // Expected: true
        System.out.println("Remove 2: " + set.remove(2));  // Expected: false
        System.out.println("Insert 2: " + set.insert(2));  // Expected: true
        System.out.println("Random:   " + set.getRandom()); // Expected: 1 or 2
        System.out.println("Remove 1: " + set.remove(1));  // Expected: true
        System.out.println("Random:   " + set.getRandom()); // Expected: 2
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

## 13. PRODUCT OF ARRAY EXCEPT SELF (LeetCode 238)

**Class:** `P13_ProductOfArrayExceptSelf`
**Source:** [`P13_ProductOfArrayExceptSelf.java`](P13_ProductOfArrayExceptSelf.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[13 / 24] - PRODUCT OF ARRAY EXCEPT SELF (LeetCode 238)

PROBLEM STATEMENT:
Given an integer array nums, return an array answer such that answer[i] is
equal to the product of all elements of nums except nums[i].
You must solve it in O(n) time complexity and WITHOUT using the division operation.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force O(n^2):
   Nested loops to calculate the product for every index. Too slow.

2. Division Approach O(n):
   Find the total product of all elements and divide by nums[i].
   -> FAILS completely if the array contains zeros (division by zero / loss of zero counts).

3. Two-Array Prefix & Suffix Products O(n) Time | O(n) Space:
   - Left array: stores running products from left to right.
   - Right array: stores running products from right to left.
   - answer[i] = left[i - 1] * right[i + 1].
   -> Meets time requirement, but uses extra space.

4. THE "AHA!" MOMENT (Optimal O(n) Time | O(1) Extra Space):
   - We can reuse the output array (`res`) to store the prefix products directly.
   - Instead of a full right array, use a single running scalar variable
     (`suffixProduct`) traversing backwards from right to left, multiplying
     into `res[i]` on the fly.

COMPLEXITY:
- Time:  O(n) - Exactly two linear passes over the array.
- Space: O(1) - Auxiliary space (the output array does not count toward space complexity).

EXAMPLE: nums = [1, 2, 3, 4] -> [24, 12, 8, 6]

VISUAL DRY RUN:
  Initial Array: [1, 2, 3, 4]

  Step 1: Prefix Pass (Left-to-Right)
  - Builds `res` to hold products of elements strictly to the left.
  - res[0] = 1 (nothing to the left)
  - res[1] = res[0] * nums[0] = 1 * 1 = 1
  - res[2] = res[1] * nums[1] = 1 * 2 = 2
  - res[3] = res[2] * nums[2] = 2 * 3 = 6
  - Result after Pass 1: res = [1, 1, 2, 6]

  Step 2: Suffix Pass (Right-to-Left with `suffixProduct = 1`)
  - i = 3: res[3] *= 1 -> 6 * 1 = 6  | suffixProduct updates to: 1 * 4 = 4
  - i = 2: res[2] *= 4 -> 2 * 4 = 8  | suffixProduct updates to: 4 * 3 = 12
  - i = 1: res[1] *= 12 -> 1 * 12 = 12 | suffixProduct updates to: 12 * 2 = 24
  - i = 0: res[0] *= 24 -> 1 * 24 = 24 | suffixProduct updates to: 24 * 1 = 24
  - Final Result: [24, 12, 8, 6]

CRITICAL THINKING CHECKPOINTS:
1. Why does the prefix pass start at index 1 instead of 0?
   (Because element at index 0 has no elements to its left, so its left product is default 1.)
2. Why does the suffix pass update `res[i]` *before* updating `suffixProduct`?
   (Because `suffixProduct` must represent the product of elements strictly *to the right* of index i, excluding nums[i] itself.)
3. How does this algorithm handle arrays with zeros? (e.g., [1, 0, 3])
   (Naturally handles zeros without division errors because it relies strictly on multiplication.)

Pass 1: res[i] stores product of all elements to the left of index i
Pass 2: Multiply by product of all elements to the right of index i
Expected: [24, 12, 8, 6]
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
  Initial Array: [1, 2, 3, 4]

  Step 1: Prefix Pass (Left-to-Right)
  - Builds `res` to hold products of elements strictly to the left.
  - res[0] = 1 (nothing to the left)
  - res[1] = res[0] * nums[0] = 1 * 1 = 1
  - res[2] = res[1] * nums[1] = 1 * 2 = 2
  - res[3] = res[2] * nums[2] = 2 * 3 = 6
  - Result after Pass 1: res = [1, 1, 2, 6]

  Step 2: Suffix Pass (Right-to-Left with `suffixProduct = 1`)
  - i = 3: res[3] *= 1 -> 6 * 1 = 6  | suffixProduct updates to: 1 * 4 = 4
  - i = 2: res[2] *= 4 -> 2 * 4 = 8  | suffixProduct updates to: 4 * 3 = 12
  - i = 1: res[1] *= 12 -> 1 * 12 = 12 | suffixProduct updates to: 12 * 2 = 24
  - i = 0: res[0] *= 24 -> 1 * 24 = 24 | suffixProduct updates to: 24 * 1 = 24
  - Final Result: [24, 12, 8, 6]

CRITICAL THINKING CHECKPOINTS:
1. Why does the prefix pass start at index 1 instead of 0?
   (Because element at index 0 has no elements to its left, so its left product is default 1.)
2. Why does the suffix pass update `res[i]` *before* updating `suffixProduct`?
   (Because `suffixProduct` must represent the product of elements strictly *to the right* of index i, excluding nums[i] itself.)
3. How does this algorithm handle arrays with zeros? (e.g., [1, 0, 3])
   (Naturally handles zeros without division errors because it relies strictly on multiplication.)

Pass 1: res[i] stores product of all elements to the left of index i
Pass 2: Multiply by product of all elements to the right of index i
Expected: [24, 12, 8, 6]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| You must solve it in O(n) time complexity and WITHOUT using the division operation. |
| 3. Two-Array Prefix & Suffix Products O(n) Time \| O(n) Space: |
| COMPLEXITY: |
| Time: O(n) - Exactly two linear passes over the array. |
| Space: O(1) - Auxiliary space (the output array does not count toward space complexity). |

### Exact solution code

<details>
<summary>Open `P13_ProductOfArrayExceptSelf.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * ============================================================================
 * [13 / 24] - PRODUCT OF ARRAY EXCEPT SELF (LeetCode 238)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an integer array nums, return an array answer such that answer[i] is
 * equal to the product of all elements of nums except nums[i].
 * You must solve it in O(n) time complexity and WITHOUT using the division operation.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force O(n^2):
 *    Nested loops to calculate the product for every index. Too slow.
 *
 * 2. Division Approach O(n):
 *    Find the total product of all elements and divide by nums[i].
 *    -> FAILS completely if the array contains zeros (division by zero / loss of zero counts).
 *
 * 3. Two-Array Prefix & Suffix Products O(n) Time | O(n) Space:
 *    - Left array: stores running products from left to right.
 *    - Right array: stores running products from right to left.
 *    - answer[i] = left[i - 1] * right[i + 1].
 *    -> Meets time requirement, but uses extra space.
 *
 * 4. THE "AHA!" MOMENT (Optimal O(n) Time | O(1) Extra Space):
 *    - We can reuse the output array (`res`) to store the prefix products directly.
 *    - Instead of a full right array, use a single running scalar variable
 *      (`suffixProduct`) traversing backwards from right to left, multiplying
 *      into `res[i]` on the fly.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Exactly two linear passes over the array.
 * - Space: O(1) - Auxiliary space (the output array does not count toward space complexity).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE: nums = [1, 2, 3, 4] -> [24, 12, 8, 6]
 *
 * VISUAL DRY RUN:
 *   Initial Array: [1, 2, 3, 4]
 *
 *   Step 1: Prefix Pass (Left-to-Right)
 *   - Builds `res` to hold products of elements strictly to the left.
 *   - res[0] = 1 (nothing to the left)
 *   - res[1] = res[0] * nums[0] = 1 * 1 = 1
 *   - res[2] = res[1] * nums[1] = 1 * 2 = 2
 *   - res[3] = res[2] * nums[2] = 2 * 3 = 6
 *   - Result after Pass 1: res = [1, 1, 2, 6]
 *
 *   Step 2: Suffix Pass (Right-to-Left with `suffixProduct = 1`)
 *   - i = 3: res[3] *= 1 -> 6 * 1 = 6  | suffixProduct updates to: 1 * 4 = 4
 *   - i = 2: res[2] *= 4 -> 2 * 4 = 8  | suffixProduct updates to: 4 * 3 = 12
 *   - i = 1: res[1] *= 12 -> 1 * 12 = 12 | suffixProduct updates to: 12 * 2 = 24
 *   - i = 0: res[0] *= 24 -> 1 * 24 = 24 | suffixProduct updates to: 24 * 1 = 24
 *   - Final Result: [24, 12, 8, 6]
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does the prefix pass start at index 1 instead of 0?
 *    (Because element at index 0 has no elements to its left, so its left product is default 1.)
 * 2. Why does the suffix pass update `res[i]` *before* updating `suffixProduct`?
 *    (Because `suffixProduct` must represent the product of elements strictly *to the right* of index i, excluding nums[i] itself.)
 * 3. How does this algorithm handle arrays with zeros? (e.g., [1, 0, 3])
 *    (Naturally handles zeros without division errors because it relies strictly on multiplication.)
 */
public class P13_ProductOfArrayExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        // Pass 1: res[i] stores product of all elements to the left of index i
        res[0] = 1;
        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] * nums[i - 1];
        }

        // Pass 2: Multiply by product of all elements to the right of index i
        int suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }

        return res;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        System.out.println("P13 Output: " + Arrays.toString(productExceptSelf(nums)));
        // Expected: [24, 12, 8, 6]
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

## 14. GAS STATION (LeetCode 134)

**Class:** `P14_GasStation`
**Source:** [`P14_GasStation.java`](P14_GasStation.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[14 / 24] - GAS STATION (LeetCode 134)

PROBLEM STATEMENT:
There are n gas stations along a circular route, where the amount of gas at
station `i` is `gas[i]`. You have a car with an unlimited gas tank and it costs
`cost[i]` of gas to travel from station `i` to its next station `(i + 1)`.
You begin the journey with an empty tank at one of the gas stations.

Return the starting gas station's index if you can travel around the circuit
once in the clockwise direction, otherwise return -1.
Note: If there exists a solution, it is guaranteed to be unique.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force O(n^2):
   - Try starting from every single station and simulate the full loop.
   - Too slow and redundant.

2. Global Feasibility Condition:
   - If the total sum of gas is less than the total sum of cost (`sum(gas) < sum(cost)`),
     it is mathematically impossible to complete a circuit -> return -1 immediately.

3. The Greedy "Aha!" Insight (O(n) Single Pass):
   - Suppose we start at station `A` and run out of gas before reaching station `B` (i.e., `currentTank < 0`).
   - Can *any* station between `A` and `B` be a valid starting point?
   - **NO!** Any station between `A` and `B` already contributed a non-negative or neutral
     amount of gas to reach that failure point. If starting with accumulated surplus from `A`
     still failed, starting with zero gas from an intermediate station will fail even earlier.
   - Therefore, whenever `currentTank < 0`, we can safely discard all stations up to `i`,
     reset our `startStation` to `i + 1`, and reset `currentTank = 0`.

COMPLEXITY:
- Time:  O(n) - Single linear scan through the arrays.
- Space: O(1) - Constant tracking variables (`totalTank`, `currentTank`, `startStation`).

EXAMPLE: gas = [1, 2, 3, 4, 5], cost = [3, 4, 5, 1, 2] -> Output: 3

VISUAL DRY RUN:
  Net gain array (`gas[i] - cost[i]`): `[-2, -2, -2, 3, 3]`

  - i = 0: net = -2 | totalTank = -2, currentTank = -2
    -> currentTank < 0! Reset: startStation = 1, currentTank = 0.
  - i = 1: net = -2 | totalTank = -4, currentTank = -2
    -> currentTank < 0! Reset: startStation = 2, currentTank = 0.
  - i = 2: net = -2 | totalTank = -6, currentTank = -2
    -> currentTank < 0! Reset: startStation = 3, currentTank = 0.
  - i = 3: net =  3 | totalTank = -3, currentTank = 3  (Valid start so far)
  - i = 4: net =  3 | totalTank =  0, currentTank = 6  (Maintains surplus)

  Final Check: totalTank (0) >= 0, so return startStation (3).

CRITICAL THINKING CHECKPOINTS:
1. Why is checking `totalTank >= 0` at the end sufficient to guarantee a valid start exists?
   (Because if total gas >= total cost, a solution is guaranteed to exist. By resetting `startStation`
   whenever the tank drops below zero, the greedy choice guarantees we find that unique starting point.)
2. What happens if `gas` and `cost` arrays are of length 1?
   (Handled seamlessly: if `gas[0] >= cost[0]`, net >= 0, returns index 0; else returns -1.)

If we run out of fuel, no station from startStation to i can be the start
Expected: 3 (Station index 3)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Aha!"

index : 0 1 2 3
value : A h a !
```

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  Net gain array (`gas[i] - cost[i]`): `[-2, -2, -2, 3, 3]`

  - i = 0: net = -2 | totalTank = -2, currentTank = -2
    -> currentTank < 0! Reset: startStation = 1, currentTank = 0.
  - i = 1: net = -2 | totalTank = -4, currentTank = -2
    -> currentTank < 0! Reset: startStation = 2, currentTank = 0.
  - i = 2: net = -2 | totalTank = -6, currentTank = -2
    -> currentTank < 0! Reset: startStation = 3, currentTank = 0.
  - i = 3: net =  3 | totalTank = -3, currentTank = 3  (Valid start so far)
  - i = 4: net =  3 | totalTank =  0, currentTank = 6  (Maintains surplus)

  Final Check: totalTank (0) >= 0, so return startStation (3).

CRITICAL THINKING CHECKPOINTS:
1. Why is checking `totalTank >= 0` at the end sufficient to guarantee a valid start exists?
   (Because if total gas >= total cost, a solution is guaranteed to exist. By resetting `startStation`
   whenever the tank drops below zero, the greedy choice guarantees we find that unique starting point.)
2. What happens if `gas` and `cost` arrays are of length 1?
   (Handled seamlessly: if `gas[0] >= cost[0]`, net >= 0, returns index 0; else returns -1.)

If we run out of fuel, no station from startStation to i can be the start
Expected: 3 (Station index 3)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear scan through the arrays. |
| Space: O(1) - Constant tracking variables (`totalTank`, `currentTank`, `startStation`). |

### Exact solution code

<details>
<summary>Open `P14_GasStation.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [14 / 24] - GAS STATION (LeetCode 134)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * There are n gas stations along a circular route, where the amount of gas at
 * station `i` is `gas[i]`. You have a car with an unlimited gas tank and it costs
 * `cost[i]` of gas to travel from station `i` to its next station `(i + 1)`.
 * You begin the journey with an empty tank at one of the gas stations.
 *
 * Return the starting gas station's index if you can travel around the circuit
 * once in the clockwise direction, otherwise return -1.
 * Note: If there exists a solution, it is guaranteed to be unique.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force O(n^2):
 *    - Try starting from every single station and simulate the full loop.
 *    - Too slow and redundant.
 *
 * 2. Global Feasibility Condition:
 *    - If the total sum of gas is less than the total sum of cost (`sum(gas) < sum(cost)`),
 *      it is mathematically impossible to complete a circuit -> return -1 immediately.
 *
 * 3. The Greedy "Aha!" Insight (O(n) Single Pass):
 *    - Suppose we start at station `A` and run out of gas before reaching station `B` (i.e., `currentTank < 0`).
 *    - Can *any* station between `A` and `B` be a valid starting point?
 *    - **NO!** Any station between `A` and `B` already contributed a non-negative or neutral
 *      amount of gas to reach that failure point. If starting with accumulated surplus from `A`
 *      still failed, starting with zero gas from an intermediate station will fail even earlier.
 *    - Therefore, whenever `currentTank < 0`, we can safely discard all stations up to `i`,
 *      reset our `startStation` to `i + 1`, and reset `currentTank = 0`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear scan through the arrays.
 * - Space: O(1) - Constant tracking variables (`totalTank`, `currentTank`, `startStation`).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE: gas = [1, 2, 3, 4, 5], cost = [3, 4, 5, 1, 2] -> Output: 3
 *
 * VISUAL DRY RUN:
 *   Net gain array (`gas[i] - cost[i]`): `[-2, -2, -2, 3, 3]`
 *
 *   - i = 0: net = -2 | totalTank = -2, currentTank = -2
 *     -> currentTank < 0! Reset: startStation = 1, currentTank = 0.
 *   - i = 1: net = -2 | totalTank = -4, currentTank = -2
 *     -> currentTank < 0! Reset: startStation = 2, currentTank = 0.
 *   - i = 2: net = -2 | totalTank = -6, currentTank = -2
 *     -> currentTank < 0! Reset: startStation = 3, currentTank = 0.
 *   - i = 3: net =  3 | totalTank = -3, currentTank = 3  (Valid start so far)
 *   - i = 4: net =  3 | totalTank =  0, currentTank = 6  (Maintains surplus)
 *
 *   Final Check: totalTank (0) >= 0, so return startStation (3).
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is checking `totalTank >= 0` at the end sufficient to guarantee a valid start exists?
 *    (Because if total gas >= total cost, a solution is guaranteed to exist. By resetting `startStation`
 *    whenever the tank drops below zero, the greedy choice guarantees we find that unique starting point.)
 * 2. What happens if `gas` and `cost` arrays are of length 1?
 *    (Handled seamlessly: if `gas[0] >= cost[0]`, net >= 0, returns index 0; else returns -1.)
 */
public class P14_GasStation {

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalTank = 0;
        int currentTank = 0;
        int startStation = 0;

        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalTank += net;
            currentTank += net;

            // If we run out of fuel, no station from startStation to i can be the start
            if (currentTank < 0) {
                startStation = i + 1;
                currentTank = 0;
            }
        }

        return (totalTank >= 0) ? startStation : -1;
    }

    public static void main(String[] args) {
        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};
        System.out.println("P14 Output: " + canCompleteCircuit(gas, cost));
        // Expected: 3 (Station index 3)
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

## 15. CANDY (LeetCode 135)

**Class:** `P15_Candy`
**Source:** [`P15_Candy.java`](P15_Candy.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[15 / 24] - CANDY (LeetCode 135)

PROBLEM STATEMENT:
There are `n` children standing in a line with given ratings in an array `ratings`.
You are giving candies to these children subjected to the following requirements:
1. Each child must have at least one candy.
2. Children with a higher rating than their immediate neighbors get more candies than those neighbors.

Return the minimum number of candies you need to distribute to have all the children fulfill these requirements.

INTERVIEW INTUITION & EVOLUTION:
1. The Core Conflict:
   - Each child's candy count depends on *both* their left neighbor and their right neighbor simultaneously.
   - Trying to satisfy both directions in a single forward pass is impossible because changing a child's
     candy count can invalidate the constraint for their neighbor.

2. Two-Pass Greedy Strategy (Decoupled Constraints):
   - Instead of solving both at once, we break it into two independent directional passes:
     - **Left-to-Right Pass:** Enforces the left neighbor constraint. If `ratings[i] > ratings[i - 1]`,
       make sure child `i` has more than child `i - 1`.
     - **Right-to-Left Pass:** Enforces the right neighbor constraint. If `ratings[i] > ratings[i + 1]`,
       make sure child `i` has more than child `i + 1`.

3. The "Aha!" Math Insight:
   - During the right-to-left pass, we use `Math.max(candies[i], candies[i + 1] + 1)`.
   - This ensures we **never overwrite or violate** the progress made by the left-to-right pass, while still
     satisfying the right-hand constraint.

COMPLEXITY:
- Time:  O(n) - Exactly two linear passes over the array plus one final pass to sum up.
- Space: O(n) - Extra `candies` array of size `n` to store each child's allocation.

EXAMPLE: ratings = [1, 0, 2] -> Minimum candies = 5

VISUAL DRY RUN:
  Initial Array: `ratings = [1, 0, 2]`
  Initial Candies (all given 1): `[1, 1, 1]`

  Step 1: Left-to-Right Pass (i from 1 to 2)
  - i = 1: ratings[1] (0) is NOT > ratings[0] (1) -> `candies[1]` remains 1.
  - i = 2: ratings[2] (2) > ratings[1] (0) -> `candies[2] = candies[1] + 1 = 1 + 1 = 2`.
  - State after Pass 1: `[1, 1, 2]`

  Step 2: Right-to-Left Pass (i from n-2 down to 0)
  - i = 1: ratings[1] (0) is NOT > ratings[2] (2) -> `candies[1]` remains 1.
  - i = 0: ratings[0] (1) > ratings[1] (0) ->
    `candies[0] = Math.max(candies[0], candies[1] + 1) = Math.max(1, 1 + 1) = 2`.
  - Final State after Pass 2: `[2, 1, 2]`

  Summing up: `2 + 1 + 2 = 5`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we need `Math.max()` in the second pass instead of a simple assignment?
   (Because assigning directly would erase the valid candy count established by the left pass,
   potentially violating the left neighbor constraint.)
2. What happens if all ratings are identical (e.g., [2, 2, 2])?
   (Both loops find no elements greater than their neighbors, leaving the array as [1, 1, 1],
   which correctly assigns 1 candy to each child.)

Pass 1: Enforce left neighbor constraint
Pass 2: Enforce right neighbor constraint
Expected: 5 (candies: [2, 1, 2])
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Aha!"

index : 0 1 2 3
value : A h a !
```

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  Initial Array: `ratings = [1, 0, 2]`
  Initial Candies (all given 1): `[1, 1, 1]`

  Step 1: Left-to-Right Pass (i from 1 to 2)
  - i = 1: ratings[1] (0) is NOT > ratings[0] (1) -> `candies[1]` remains 1.
  - i = 2: ratings[2] (2) > ratings[1] (0) -> `candies[2] = candies[1] + 1 = 1 + 1 = 2`.
  - State after Pass 1: `[1, 1, 2]`

  Step 2: Right-to-Left Pass (i from n-2 down to 0)
  - i = 1: ratings[1] (0) is NOT > ratings[2] (2) -> `candies[1]` remains 1.
  - i = 0: ratings[0] (1) > ratings[1] (0) ->
    `candies[0] = Math.max(candies[0], candies[1] + 1) = Math.max(1, 1 + 1) = 2`.
  - Final State after Pass 2: `[2, 1, 2]`

  Summing up: `2 + 1 + 2 = 5`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we need `Math.max()` in the second pass instead of a simple assignment?
   (Because assigning directly would erase the valid candy count established by the left pass,
   potentially violating the left neighbor constraint.)
2. What happens if all ratings are identical (e.g., [2, 2, 2])?
   (Both loops find no elements greater than their neighbors, leaving the array as [1, 1, 1],
   which correctly assigns 1 candy to each child.)

Pass 1: Enforce left neighbor constraint
Pass 2: Enforce right neighbor constraint
Expected: 5 (candies: [2, 1, 2])
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Exactly two linear passes over the array plus one final pass to sum up. |
| Space: O(n) - Extra `candies` array of size `n` to store each child's allocation. |

### Exact solution code

<details>
<summary>Open `P15_Candy.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.Arrays;

/**
 * ============================================================================
 * [15 / 24] - CANDY (LeetCode 135)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * There are `n` children standing in a line with given ratings in an array `ratings`.
 * You are giving candies to these children subjected to the following requirements:
 * 1. Each child must have at least one candy.
 * 2. Children with a higher rating than their immediate neighbors get more candies than those neighbors.
 *
 * Return the minimum number of candies you need to distribute to have all the children fulfill these requirements.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. The Core Conflict:
 *    - Each child's candy count depends on *both* their left neighbor and their right neighbor simultaneously.
 *    - Trying to satisfy both directions in a single forward pass is impossible because changing a child's
 *      candy count can invalidate the constraint for their neighbor.
 *
 * 2. Two-Pass Greedy Strategy (Decoupled Constraints):
 *    - Instead of solving both at once, we break it into two independent directional passes:
 *      - **Left-to-Right Pass:** Enforces the left neighbor constraint. If `ratings[i] > ratings[i - 1]`,
 *        make sure child `i` has more than child `i - 1`.
 *      - **Right-to-Left Pass:** Enforces the right neighbor constraint. If `ratings[i] > ratings[i + 1]`,
 *        make sure child `i` has more than child `i + 1`.
 *
 * 3. The "Aha!" Math Insight:
 *    - During the right-to-left pass, we use `Math.max(candies[i], candies[i + 1] + 1)`.
 *    - This ensures we **never overwrite or violate** the progress made by the left-to-right pass, while still
 *      satisfying the right-hand constraint.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Exactly two linear passes over the array plus one final pass to sum up.
 * - Space: O(n) - Extra `candies` array of size `n` to store each child's allocation.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE: ratings = [1, 0, 2] -> Minimum candies = 5
 *
 * VISUAL DRY RUN:
 *   Initial Array: `ratings = [1, 0, 2]`
 *   Initial Candies (all given 1): `[1, 1, 1]`
 *
 *   Step 1: Left-to-Right Pass (i from 1 to 2)
 *   - i = 1: ratings[1] (0) is NOT > ratings[0] (1) -> `candies[1]` remains 1.
 *   - i = 2: ratings[2] (2) > ratings[1] (0) -> `candies[2] = candies[1] + 1 = 1 + 1 = 2`.
 *   - State after Pass 1: `[1, 1, 2]`
 *
 *   Step 2: Right-to-Left Pass (i from n-2 down to 0)
 *   - i = 1: ratings[1] (0) is NOT > ratings[2] (2) -> `candies[1]` remains 1.
 *   - i = 0: ratings[0] (1) > ratings[1] (0) ->
 *     `candies[0] = Math.max(candies[0], candies[1] + 1) = Math.max(1, 1 + 1) = 2`.
 *   - Final State after Pass 2: `[2, 1, 2]`
 *
 *   Summing up: `2 + 1 + 2 = 5`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we need `Math.max()` in the second pass instead of a simple assignment?
 *    (Because assigning directly would erase the valid candy count established by the left pass,
 *    potentially violating the left neighbor constraint.)
 * 2. What happens if all ratings are identical (e.g., [2, 2, 2])?
 *    (Both loops find no elements greater than their neighbors, leaving the array as [1, 1, 1],
 *    which correctly assigns 1 candy to each child.)
 */
public class P15_Candy {

    public static int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        // Pass 1: Enforce left neighbor constraint
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        // Pass 2: Enforce right neighbor constraint
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        int totalCandies = 0;
        for (int count : candies) {
            totalCandies += count;
        }

        return totalCandies;
    }

    public static void main(String[] args) {
        int[] ratings = {1, 0, 2};
        System.out.println("P15 Output: " + candy(ratings));
        // Expected: 5 (candies: [2, 1, 2])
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

## 16. TRAPPING RAIN WATER (LeetCode 42)

**Class:** `P16_TrappingRainWater`
**Source:** [`P16_TrappingRainWater.java`](P16_TrappingRainWater.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[16 / 24] - TRAPPING RAIN WATER (LeetCode 42)

PROBLEM STATEMENT:
Given `n` non-negative integers representing an elevation map where the width
of each bar is 1, compute how much water it can trap after raining.

INTERVIEW INTUITION & EVOLUTION:
1. Brute Force O(n^2):
   - For every element, scan all the way to the left to find `maxLeft` and
     all the way to the right to find `maxRight`.
   - Water at index `i` = `min(maxLeft, maxRight) - height[i]`. Too slow.

2. Prefix & Suffix Arrays O(n) Time | O(n) Space:
   - Precompute two arrays: one storing left maximums, one storing right maximums.
   - Solves the problem in a single linear pass after precomputation, but requires extra space.

3. Optimal Two-Pointer Approach (O(n) Time | O(1) Extra Space):
   - The amount of water trapped at any bar is strictly limited by the **shorter** of the
     tallest bars to its left and right (`min(leftMax, rightMax)`).
   - We use two pointers (`left` and `right`) starting at both ends, along with `leftMax` and `rightMax`.
   - **The Core Rule:** If `height[left] < height[right]`, we are guaranteed that the water level at
     `left` is bounded by `leftMax` (because `rightMax` is at least `height[right]`, which is taller).
     Therefore, we can safely calculate water for `left` using `leftMax`, update `leftMax`, and increment `left`.
     Otherwise, we symmetrically process the `right` side.

COMPLEXITY:
- Time:  O(n) - Single pass where left and right pointers converge toward the center.
- Space: O(1) - Only a few tracking variables (`left`, `right`, `leftMax`, `rightMax`).

EXAMPLE: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1] -> Expected Water: 6

VISUAL DRY RUN:
  - Start: `left = 0, right = 11, leftMax = 0, rightMax = 0, totalWater = 0`
  - `height[0] (0) < height[11] (1)` -> Process left:
    - `height[0] >= leftMax` (0 >= 0) -> `leftMax = 0`
    - `left` advances to 1.
  - As pointers converge, whenever the active side's height is less than its counterpart,
    we check against its respective running max. If the bar is lower than `max`, it traps
    `max - height[bar]` water.
  - Running accumulations add up step-by-step: `1 + 1 + 1 + 2 + 1 = 6`.

CRITICAL THINKING CHECKPOINTS:
1. Why is it safe to process the side with the smaller height, ignoring the other side's full depth?
   (Because water containment is bottlenecked by the *shorter* boundary. If `leftMax < rightMax`,
   even if there's an infinitely tall wall far to the right, the left wall (`leftMax`) is guaranteed
   to be the strict limiting factor for the current left pointer.)
2. What happens if the input array has fewer than 3 elements?
   (The `while` loop won't accumulate water because pointers will cross or meet immediately, correctly returning 0.)

Expected: 6
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Start: `left = 0, right = 11, leftMax = 0, rightMax = 0, totalWater = 0`
  - `height[0] (0) < height[11] (1)` -> Process left:
    - `height[0] >= leftMax` (0 >= 0) -> `leftMax = 0`
    - `left` advances to 1.
  - As pointers converge, whenever the active side's height is less than its counterpart,
    we check against its respective running max. If the bar is lower than `max`, it traps
    `max - height[bar]` water.
  - Running accumulations add up step-by-step: `1 + 1 + 1 + 2 + 1 = 6`.

CRITICAL THINKING CHECKPOINTS:
1. Why is it safe to process the side with the smaller height, ignoring the other side's full depth?
   (Because water containment is bottlenecked by the *shorter* boundary. If `leftMax < rightMax`,
   even if there's an infinitely tall wall far to the right, the left wall (`leftMax`) is guaranteed
   to be the strict limiting factor for the current left pointer.)
2. What happens if the input array has fewer than 3 elements?
   (The `while` loop won't accumulate water because pointers will cross or meet immediately, correctly returning 0.)

Expected: 6
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 2. Prefix & Suffix Arrays O(n) Time \| O(n) Space: |
| COMPLEXITY: |
| Time: O(n) - Single pass where left and right pointers converge toward the center. |
| Space: O(1) - Only a few tracking variables (`left`, `right`, `leftMax`, `rightMax`). |

### Exact solution code

<details>
<summary>Open `P16_TrappingRainWater.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [16 / 24] - TRAPPING RAIN WATER (LeetCode 42)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given `n` non-negative integers representing an elevation map where the width
 * of each bar is 1, compute how much water it can trap after raining.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Brute Force O(n^2):
 *    - For every element, scan all the way to the left to find `maxLeft` and
 *      all the way to the right to find `maxRight`.
 *    - Water at index `i` = `min(maxLeft, maxRight) - height[i]`. Too slow.
 *
 * 2. Prefix & Suffix Arrays O(n) Time | O(n) Space:
 *    - Precompute two arrays: one storing left maximums, one storing right maximums.
 *    - Solves the problem in a single linear pass after precomputation, but requires extra space.
 *
 * 3. Optimal Two-Pointer Approach (O(n) Time | O(1) Extra Space):
 *    - The amount of water trapped at any bar is strictly limited by the **shorter** of the
 *      tallest bars to its left and right (`min(leftMax, rightMax)`).
 *    - We use two pointers (`left` and `right`) starting at both ends, along with `leftMax` and `rightMax`.
 *    - **The Core Rule:** If `height[left] < height[right]`, we are guaranteed that the water level at
 *      `left` is bounded by `leftMax` (because `rightMax` is at least `height[right]`, which is taller).
 *      Therefore, we can safely calculate water for `left` using `leftMax`, update `leftMax`, and increment `left`.
 *      Otherwise, we symmetrically process the `right` side.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single pass where left and right pointers converge toward the center.
 * - Space: O(1) - Only a few tracking variables (`left`, `right`, `leftMax`, `rightMax`).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1] -> Expected Water: 6
 *
 * VISUAL DRY RUN:
 *   - Start: `left = 0, right = 11, leftMax = 0, rightMax = 0, totalWater = 0`
 *   - `height[0] (0) < height[11] (1)` -> Process left:
 *     - `height[0] >= leftMax` (0 >= 0) -> `leftMax = 0`
 *     - `left` advances to 1.
 *   - As pointers converge, whenever the active side's height is less than its counterpart,
 *     we check against its respective running max. If the bar is lower than `max`, it traps
 *     `max - height[bar]` water.
 *   - Running accumulations add up step-by-step: `1 + 1 + 1 + 2 + 1 = 6`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is it safe to process the side with the smaller height, ignoring the other side's full depth?
 *    (Because water containment is bottlenecked by the *shorter* boundary. If `leftMax < rightMax`,
 *    even if there's an infinitely tall wall far to the right, the left wall (`leftMax`) is guaranteed
 *    to be the strict limiting factor for the current left pointer.)
 * 2. What happens if the input array has fewer than 3 elements?
 *    (The `while` loop won't accumulate water because pointers will cross or meet immediately, correctly returning 0.)
 */
public class P16_TrappingRainWater {

    public static int trap(int[] height) {
        if (height == null || height.length == 0) return 0;

        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int totalWater = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    totalWater += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    totalWater += rightMax - height[right];
                }
                right--;
            }
        }

        return totalWater;
    }

    public static void main(String[] args) {
        int[] heights = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("P16 Output: " + trap(heights));
        // Expected: 6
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

## 17. ROMAN TO INTEGER (LeetCode 13)

**Class:** `P17_RomanToInteger`
**Source:** [`P17_RomanToInteger.java`](P17_RomanToInteger.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[17 / 24] - ROMAN TO INTEGER (LeetCode 13)

PROBLEM STATEMENT:
Given a Roman numeral string `s`, convert it to an integer.
Roman numerals are represented by seven different symbols:
I=1, V=5, X=10, L=50, C=100, D=500, M=1000.

Subtractive Rule: Usually, Roman numerals are written largest to smallest from left to right.
However, the numeral for subtraction uses specific pairs where a smaller value appears before
a larger value (e.g., IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900).
In these cases, the smaller value is subtracted from the larger value rather than added.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / String Replacement Approach:
   - Search and replace subtractive pairs ("IV" -> "IIII", etc.) then sum up.
   - Inefficient due to multiple string scanning passes.

2. Optimal Left-to-Right Single Pass (O(n) Time | O(1) Space):
   - Instead of looking ahead to group pairs, we can evaluate character by character from left to right.
   - **The Rule:** Compare the value of the current symbol `s[i]` with the next symbol `s[i + 1]`.
     - If `current < next`, it is a subtractive combination -> **subtract** `current`.
     - Otherwise, it is an additive combination -> **add** `current`.
   - **Optimization:** Using a `switch-case` helper method instead of a `HashMap` avoids
     object allocation and hash lookup overhead, maximizing runtime performance.

COMPLEXITY:
- Time:  O(n) - Single pass over the string length (`n <= 15` per constraints).
- Space: O(1) - Constant auxiliary space for variables.

EXAMPLES:
- "III" -> 3
- "LVIII" -> 58 (L = 50, V = 5, III = 3)
- "MCMXCIV" -> 1994 (M = 1000, CM = 900, XC = 90, IV = 4)

VISUAL DRY RUN (for "III"):
  - Start: `total = 0`, `n = 3`
  - i = 0: 'I' (1). Next is 'I' (1). 1 < 1 is false -> `total += 1` (total = 1)
  - i = 1: 'I' (1). Next is 'I' (1). 1 < 1 is false -> `total += 1` (total = 2)
  - i = 2: 'I' (1). No next character (`i < n - 1` is false) -> `total += 1` (total = 3)
  - Returns: 3.

CRITICAL THINKING CHECKPOINTS:
1. Why does the left-to-right subtractive rule work correctly without breaking the math?
   (Because if a smaller value precedes a larger one, subtracting it now correctly cancels out
   the contribution when we eventually add the larger value in the next iteration.)
2. What edge cases are handled automatically?
   (Single-character strings like "I" skip the lookahead bounds check (`i < n - 1`) and add correctly.)

If current is less than the next symbol, subtract it
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "IIII"

index : 0 1 2 3
value : I I I I
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for "III"):
  - Start: `total = 0`, `n = 3`
  - i = 0: 'I' (1). Next is 'I' (1). 1 < 1 is false -> `total += 1` (total = 1)
  - i = 1: 'I' (1). Next is 'I' (1). 1 < 1 is false -> `total += 1` (total = 2)
  - i = 2: 'I' (1). No next character (`i < n - 1` is false) -> `total += 1` (total = 3)
  - Returns: 3.

CRITICAL THINKING CHECKPOINTS:
1. Why does the left-to-right subtractive rule work correctly without breaking the math?
   (Because if a smaller value precedes a larger one, subtracting it now correctly cancels out
   the contribution when we eventually add the larger value in the next iteration.)
2. What edge cases are handled automatically?
   (Single-character strings like "I" skip the lookahead bounds check (`i < n - 1`) and add correctly.)

If current is less than the next symbol, subtract it
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass over the string length (`n <= 15` per constraints). |
| Space: O(1) - Constant auxiliary space for variables. |

### Exact solution code

<details>
<summary>Open `P17_RomanToInteger.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [17 / 24] - ROMAN TO INTEGER (LeetCode 13)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a Roman numeral string `s`, convert it to an integer.
 * Roman numerals are represented by seven different symbols:
 * I=1, V=5, X=10, L=50, C=100, D=500, M=1000.
 *
 * Subtractive Rule: Usually, Roman numerals are written largest to smallest from left to right.
 * However, the numeral for subtraction uses specific pairs where a smaller value appears before
 * a larger value (e.g., IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900).
 * In these cases, the smaller value is subtracted from the larger value rather than added.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / String Replacement Approach:
 *    - Search and replace subtractive pairs ("IV" -> "IIII", etc.) then sum up.
 *    - Inefficient due to multiple string scanning passes.
 *
 * 2. Optimal Left-to-Right Single Pass (O(n) Time | O(1) Space):
 *    - Instead of looking ahead to group pairs, we can evaluate character by character from left to right.
 *    - **The Rule:** Compare the value of the current symbol `s[i]` with the next symbol `s[i + 1]`.
 *      - If `current < next`, it is a subtractive combination -> **subtract** `current`.
 *      - Otherwise, it is an additive combination -> **add** `current`.
 *    - **Optimization:** Using a `switch-case` helper method instead of a `HashMap` avoids
 *      object allocation and hash lookup overhead, maximizing runtime performance.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single pass over the string length (`n <= 15` per constraints).
 * - Space: O(1) - Constant auxiliary space for variables.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - "III" -> 3
 * - "LVIII" -> 58 (L = 50, V = 5, III = 3)
 * - "MCMXCIV" -> 1994 (M = 1000, CM = 900, XC = 90, IV = 4)
 *
 * VISUAL DRY RUN (for "III"):
 *   - Start: `total = 0`, `n = 3`
 *   - i = 0: 'I' (1). Next is 'I' (1). 1 < 1 is false -> `total += 1` (total = 1)
 *   - i = 1: 'I' (1). Next is 'I' (1). 1 < 1 is false -> `total += 1` (total = 2)
 *   - i = 2: 'I' (1). No next character (`i < n - 1` is false) -> `total += 1` (total = 3)
 *   - Returns: 3.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does the left-to-right subtractive rule work correctly without breaking the math?
 *    (Because if a smaller value precedes a larger one, subtracting it now correctly cancels out
 *    the contribution when we eventually add the larger value in the next iteration.)
 * 2. What edge cases are handled automatically?
 *    (Single-character strings like "I" skip the lookahead bounds check (`i < n - 1`) and add correctly.)
 */
public class P17_RomanToInteger {

    private static int getValue(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public static int romanToInt(String s) {
        int total = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int current = getValue(s.charAt(i));

            // If current is less than the next symbol, subtract it
            if (i < n - 1 && current < getValue(s.charAt(i + 1))) {
                total -= current;
            } else {
                total += current;
            }
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println("P17 Output (III):     " + romanToInt("III"));     // Expected: 3
        System.out.println("P17 Output (LVIII):   " + romanToInt("LVIII"));   // Expected: 58
        System.out.println("P17 Output (MCMXCIV): " + romanToInt("MCMXCIV")); // Expected: 1994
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

## 18. INTEGER TO ROMAN (LeetCode 12)

**Class:** `P18_IntegerToRoman`
**Source:** [`P18_IntegerToRoman.java`](P18_IntegerToRoman.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[18 / 24] - INTEGER TO ROMAN (LeetCode 12)

PROBLEM STATEMENT:
Given an integer `num` (where 1 <= num <= 3999), convert it to a Roman numeral string.

INTERVIEW INTUITION & EVOLUTION:
1. Greedy Value Subtraction Approach (O(1) Time | O(1) Space):
   - Roman numerals are fundamentally additive, with special tokens introduced for
     subtractive pairs (like 4 = IV, 9 = IX, 40 = XL, 90 = XC, 400 = CD, 900 = CM).
   - If we pre-define all standard values and their corresponding Roman string symbols
     in **descending order** (from 1000 down to 1), we can apply a greedy strategy.
   - **The Rule:** For each value-symbol pair, keep subtracting the value from `num`
     and appending the symbol as long as `num >= value`.
   - Because values are checked largest-first, this naturally yields the shortest valid
     Roman numeral representation without needing complex state tracking.

COMPLEXITY:
- Time:  O(1) - The maximum input is 3999, so the outer and inner loops have a strictly
          bounded maximum number of iterations (at most ~15 appends total).
- Space: O(1) - Fixed lookup arrays and a StringBuilder output of bounded length (at most 15 chars).

EXAMPLES:
- 3749 -> "MMMDCCXLIX" (3000 = MMM, 700 = DCC, 40 = XL, 9 = IX)
- 58   -> "LVIII"      (50 = L, 8 = VIII)
- 1994 -> "MCMXCIV"    (1000 = M, 900 = CM, 90 = XC, 4 = IV)

VISUAL DRY RUN (for `num = 58`):
  - i = 0 (1000): 58 >= 1000 (false)
  - ... skips down ...
  - i = 6 (50): 58 >= 50 (true) -> `num` becomes 8, appends "L" (`sb = "L"`)
  - i = 7 (40): 8 >= 40 (false)
  - ... skips down ...
  - i = 10 (5): 8 >= 5 (true) -> `num` becomes 3, appends "V" (`sb = "LV"`)
  - i = 11 (4): 3 >= 4 (false)
  - i = 12 (1): 3 >= 1 (true) -> `num` becomes 2, appends "I" (`sb = "LVI"`)
                3 >= 1 (true) -> `num` becomes 1, appends "I" (`sb = "LVII"`)
                3 >= 1 (true) -> `num` becomes 0, appends "I" (`sb = "LVIII"`)
  - Loop terminates (`num == 0`), returns "LVIII".

CRITICAL THINKING CHECKPOINTS:
1. Why must the `VALUES` and `SYMBOLS` arrays include subtraction pairs (like 900, 400, etc.)?
   (Without them, a greedy algorithm would try to build 900 using 500 + 100 + 100 + 100 (DCCC),
   which violates standard Roman numeral notation where 900 must be written as CM.)
2. Why is the time complexity considered O(1) rather than O(n)?
   (Because the input space is strictly capped at 3999. The number of loops executed
   does not scale infinitely with an arbitrary input size `n`.)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "MMMDCCXLIX"

index : 0 1 2 3 4 5 6 7 8 9
value : M M M D C C X L I X
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `num = 58`):
  - i = 0 (1000): 58 >= 1000 (false)
  - ... skips down ...
  - i = 6 (50): 58 >= 50 (true) -> `num` becomes 8, appends "L" (`sb = "L"`)
  - i = 7 (40): 8 >= 40 (false)
  - ... skips down ...
  - i = 10 (5): 8 >= 5 (true) -> `num` becomes 3, appends "V" (`sb = "LV"`)
  - i = 11 (4): 3 >= 4 (false)
  - i = 12 (1): 3 >= 1 (true) -> `num` becomes 2, appends "I" (`sb = "LVI"`)
                3 >= 1 (true) -> `num` becomes 1, appends "I" (`sb = "LVII"`)
                3 >= 1 (true) -> `num` becomes 0, appends "I" (`sb = "LVIII"`)
  - Loop terminates (`num == 0`), returns "LVIII".

CRITICAL THINKING CHECKPOINTS:
1. Why must the `VALUES` and `SYMBOLS` arrays include subtraction pairs (like 900, 400, etc.)?
   (Without them, a greedy algorithm would try to build 900 using 500 + 100 + 100 + 100 (DCCC),
   which violates standard Roman numeral notation where 900 must be written as CM.)
2. Why is the time complexity considered O(1) rather than O(n)?
   (Because the input space is strictly capped at 3999. The number of loops executed
   does not scale infinitely with an arbitrary input size `n`.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(1) - The maximum input is 3999, so the outer and inner loops have a strictly |
| Space: O(1) - Fixed lookup arrays and a StringBuilder output of bounded length (at most 15 chars). |
| 2. Why is the time complexity considered O(1) rather than O(n)? |

### Exact solution code

<details>
<summary>Open `P18_IntegerToRoman.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [18 / 24] - INTEGER TO ROMAN (LeetCode 12)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an integer `num` (where 1 <= num <= 3999), convert it to a Roman numeral string.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Greedy Value Subtraction Approach (O(1) Time | O(1) Space):
 *    - Roman numerals are fundamentally additive, with special tokens introduced for
 *      subtractive pairs (like 4 = IV, 9 = IX, 40 = XL, 90 = XC, 400 = CD, 900 = CM).
 *    - If we pre-define all standard values and their corresponding Roman string symbols
 *      in **descending order** (from 1000 down to 1), we can apply a greedy strategy.
 *    - **The Rule:** For each value-symbol pair, keep subtracting the value from `num`
 *      and appending the symbol as long as `num >= value`.
 *    - Because values are checked largest-first, this naturally yields the shortest valid
 *      Roman numeral representation without needing complex state tracking.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(1) - The maximum input is 3999, so the outer and inner loops have a strictly
 *           bounded maximum number of iterations (at most ~15 appends total).
 * - Space: O(1) - Fixed lookup arrays and a StringBuilder output of bounded length (at most 15 chars).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - 3749 -> "MMMDCCXLIX" (3000 = MMM, 700 = DCC, 40 = XL, 9 = IX)
 * - 58   -> "LVIII"      (50 = L, 8 = VIII)
 * - 1994 -> "MCMXCIV"    (1000 = M, 900 = CM, 90 = XC, 4 = IV)
 *
 * VISUAL DRY RUN (for `num = 58`):
 *   - i = 0 (1000): 58 >= 1000 (false)
 *   - ... skips down ...
 *   - i = 6 (50): 58 >= 50 (true) -> `num` becomes 8, appends "L" (`sb = "L"`)
 *   - i = 7 (40): 8 >= 40 (false)
 *   - ... skips down ...
 *   - i = 10 (5): 8 >= 5 (true) -> `num` becomes 3, appends "V" (`sb = "LV"`)
 *   - i = 11 (4): 3 >= 4 (false)
 *   - i = 12 (1): 3 >= 1 (true) -> `num` becomes 2, appends "I" (`sb = "LVI"`)
 *                 3 >= 1 (true) -> `num` becomes 1, appends "I" (`sb = "LVII"`)
 *                 3 >= 1 (true) -> `num` becomes 0, appends "I" (`sb = "LVIII"`)
 *   - Loop terminates (`num == 0`), returns "LVIII".
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why must the `VALUES` and `SYMBOLS` arrays include subtraction pairs (like 900, 400, etc.)?
 *    (Without them, a greedy algorithm would try to build 900 using 500 + 100 + 100 + 100 (DCCC),
 *    which violates standard Roman numeral notation where 900 must be written as CM.)
 * 2. Why is the time complexity considered O(1) rather than O(n)?
 *    (Because the input space is strictly capped at 3999. The number of loops executed
 *    does not scale infinitely with an arbitrary input size `n`.)
 */
public class P18_IntegerToRoman {

    private static final int[] VALUES = {
            1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1
    };

    private static final String[] SYMBOLS = {
            "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"
    };

    public static String intToRoman(int num) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < VALUES.length && num > 0; i++) {
            while (num >= VALUES[i]) {
                num -= VALUES[i];
                sb.append(SYMBOLS[i]);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("P18 Output (3749): " + intToRoman(3749)); // Expected: "MMMDCCXLIX"
        System.out.println("P18 Output (58):   " + intToRoman(58));   // Expected: "LVIII"
        System.out.println("P18 Output (1994): " + intToRoman(1994)); // Expected: "MCMXCIV"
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

## 19. LENGTH OF LAST WORD (LeetCode 58)

**Class:** `P19_LengthOfLastWord`
**Source:** [`P19_LengthOfLastWord.java`](P19_LengthOfLastWord.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[19 / 24] - LENGTH OF LAST WORD (LeetCode 58)

PROBLEM STATEMENT:
Given a string `s` consisting of words and spaces, return the length of the
last word in the string.
A word is defined as a maximal substring consisting of non-space characters only.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Built-in Approach:
   - `s.trim().split(" ")` or regex-based splitting.
   - Inefficient because it scans the entire string, creates multiple intermediate string/array allocations,
     and handles unnecessary memory overhead.

2. Optimal Backward Scan Approach (O(n) Time | O(1) Space):
   - Since we only care about the *last* word, scanning from the right end of the string backwards
     is far more efficient than processing from the left.
   - **Step 1:** Start a pointer `p` at `s.length() - 1` and skip any trailing spaces backwards.
   - **Step 2:** Once we hit the first letter of the last word, continue scanning backwards and
     increment a `length` counter until we hit another space or reach the beginning of the string (`p < 0`).

COMPLEXITY:
- Time:  O(n) worst-case (e.g., a single long word with no spaces), but effectively O(k)
          where `k` is the length of the last word plus trailing spaces.
- Space: O(1) - Only uses two integer trackers (`p` and `length`), requiring zero extra memory allocations.

EXAMPLES:
- "Hello World"           -> 5 ("World")
- "   fly me   to the moon  " -> 4 ("moon")

VISUAL DRY RUN (for "Hello World"):
  - Start: `p = 10` (pointing at 'd'), `length = 0`
  - Backward Scan for Word:
    - p = 10 ('d'): non-space -> `length = 1`, `p = 9`
    - p = 9 ('l'): non-space  -> `length = 2`, `p = 8`
    - p = 8 ('r'): non-space  -> `length = 3`, `p = 7`
    - p = 7 ('o'): non-space  -> `length = 4`, `p = 6`
    - p = 6 ('W'): non-space  -> `length = 5`, `p = 5`
    - p = 5 (' '): space      -> Loop terminates.
  - Returns: 5.

CRITICAL THINKING CHECKPOINTS:
1. Why is scanning backwards superior to using built-in string functions in an interview setting?
   (It demonstrates an understanding of optimal memory usage and avoids unnecessary array/string allocations.)
2. What edge cases are handled automatically?
   (Strings with excessive trailing spaces, single-word strings, or strings consisting entirely of spaces.)

Skip trailing spaces
Count length of last word
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Hello World"

index :  0  1  2  3  4  5  6  7  8  9 10
value : H e l l o _ W o r l d

Right-to-left scan:
  index 10: d -> count = 1
  index  9: l -> count = 2
  index  8: r -> count = 3
  index  7: o -> count = 4
  index  6: W -> count = 5
  index  5: _ -> stop at separator
  result: 5
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for "Hello World"):
  - Start: `p = 10` (pointing at 'd'), `length = 0`
  - Backward Scan for Word:
    - p = 10 ('d'): non-space -> `length = 1`, `p = 9`
    - p = 9 ('l'): non-space  -> `length = 2`, `p = 8`
    - p = 8 ('r'): non-space  -> `length = 3`, `p = 7`
    - p = 7 ('o'): non-space  -> `length = 4`, `p = 6`
    - p = 6 ('W'): non-space  -> `length = 5`, `p = 5`
    - p = 5 (' '): space      -> Loop terminates.
  - Returns: 5.

CRITICAL THINKING CHECKPOINTS:
1. Why is scanning backwards superior to using built-in string functions in an interview setting?
   (It demonstrates an understanding of optimal memory usage and avoids unnecessary array/string allocations.)
2. What edge cases are handled automatically?
   (Strings with excessive trailing spaces, single-word strings, or strings consisting entirely of spaces.)

Skip trailing spaces
Count length of last word
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) worst-case (e.g., a single long word with no spaces), but effectively O(k) |
| Space: O(1) - Only uses two integer trackers (`p` and `length`), requiring zero extra memory allocations. |

### Exact solution code

<details>
<summary>Open `P19_LengthOfLastWord.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [19 / 24] - LENGTH OF LAST WORD (LeetCode 58)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a string `s` consisting of words and spaces, return the length of the
 * last word in the string.
 * A word is defined as a maximal substring consisting of non-space characters only.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Built-in Approach:
 *    - `s.trim().split(" ")` or regex-based splitting.
 *    - Inefficient because it scans the entire string, creates multiple intermediate string/array allocations,
 *      and handles unnecessary memory overhead.
 *
 * 2. Optimal Backward Scan Approach (O(n) Time | O(1) Space):
 *    - Since we only care about the *last* word, scanning from the right end of the string backwards
 *      is far more efficient than processing from the left.
 *    - **Step 1:** Start a pointer `p` at `s.length() - 1` and skip any trailing spaces backwards.
 *    - **Step 2:** Once we hit the first letter of the last word, continue scanning backwards and
 *      increment a `length` counter until we hit another space or reach the beginning of the string (`p < 0`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) worst-case (e.g., a single long word with no spaces), but effectively O(k)
 *           where `k` is the length of the last word plus trailing spaces.
 * - Space: O(1) - Only uses two integer trackers (`p` and `length`), requiring zero extra memory allocations.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - "Hello World"           -> 5 ("World")
 * - "   fly me   to the moon  " -> 4 ("moon")
 *
 * VISUAL DRY RUN (for "Hello World"):
 *   - Start: `p = 10` (pointing at 'd'), `length = 0`
 *   - Backward Scan for Word:
 *     - p = 10 ('d'): non-space -> `length = 1`, `p = 9`
 *     - p = 9 ('l'): non-space  -> `length = 2`, `p = 8`
 *     - p = 8 ('r'): non-space  -> `length = 3`, `p = 7`
 *     - p = 7 ('o'): non-space  -> `length = 4`, `p = 6`
 *     - p = 6 ('W'): non-space  -> `length = 5`, `p = 5`
 *     - p = 5 (' '): space      -> Loop terminates.
 *   - Returns: 5.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is scanning backwards superior to using built-in string functions in an interview setting?
 *    (It demonstrates an understanding of optimal memory usage and avoids unnecessary array/string allocations.)
 * 2. What edge cases are handled automatically?
 *    (Strings with excessive trailing spaces, single-word strings, or strings consisting entirely of spaces.)
 */
public class P19_LengthOfLastWord {

    public static int lengthOfLastWord(String s) {
        int p = s.length() - 1;

        // Skip trailing spaces
        while (p >= 0 && s.charAt(p) == ' ') {
            p--;
        }

        // Count length of last word
        int length = 0;
        while (p >= 0 && s.charAt(p) != ' ') {
            length++;
            p--;
        }

        return length;
    }

    public static void main(String[] args) {
        System.out.println("P19 Output (Hello World):         " + lengthOfLastWord("Hello World"));                 // Expected: 5
        System.out.println("P19 Output (   fly me to moon):  " + lengthOfLastWord("   fly me   to the moon  ")); // Expected: 4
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

## 20. LONGEST COMMON PREFIX (LeetCode 14)

**Class:** `P20_LongestCommonPrefix`
**Source:** [`P20_LongestCommonPrefix.java`](P20_LongestCommonPrefix.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[20 / 24] - LONGEST COMMON PREFIX (LeetCode 14)

PROBLEM STATEMENT:
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string `""`.

INTERVIEW INTUITION & EVOLUTION:
1. Horizontal Scanning Approach:
   - Find the common prefix of `strs[0]` and `strs[1]`, then take that result and
     find the common prefix with `strs[2]`, and so on.

2. Optimal Vertical Scanning Approach (O(S) Time | O(1) Space):
   - Instead of reducing pairwise strings horizontally, compare characters **column by column**
     across all strings simultaneously.
   - **The Rule:** Pick the first string (`strs[0]`) as our base. For each character column `col`,
     check if every other string `strs[i]` matches `strs[0].charAt(col)` at that exact index.
   - **Early Exit:** The moment we find a string shorter than `col` or a character mismatch,
     we stop immediately and return the substring from index `0` up to `col`.

COMPLEXITY:
- Time:  O(S) in the worst case, where `S` is the sum of all characters across all strings in the array.
          In practice, it has an optimal best-case running time of O(minLen * n) when a mismatch occurs early.
- Space: O(1) - Constant auxiliary space.

EXAMPLES:
- ["flower", "flow", "flight"] -> "fl"
- ["dog", "racecar", "car"]    -> ""

VISUAL DRY RUN (for Test 1: `["flower", "flow", "flight"]`):
  - Base string: `"flower"`
  - `col = 0`: character is `'f'`
    - `strs[1]` ('flow') at col 0 is `'f'` (Match)
    - `strs[2]` ('flight') at col 0 is `'f'` (Match)
  - `col = 1`: character is `'l'`
    - `strs[1]` at col 1 is `'l'` (Match)
    - `strs[2]` at col 1 is `'l'` (Match)
  - `col = 2`: character is `'o'`
    - `strs[1]` at col 2 is `'o'` (Match)
    - `strs[2]` at col 2 is `'i'` -> **Mismatch!**
  - Loop terminates immediately, returns `base.substring(0, 2)` -> `"fl"`.

CRITICAL THINKING CHECKPOINTS:
1. Why is vertical scanning often preferred over horizontal scanning in interviews?
   (It allows for immediate early-exit on the very first mismatch without processing redundant characters further down the array.)
2. What edge cases are handled automatically?
   (Empty array inputs, arrays with a single string, or strings with an empty string `""` element.)

Out of bounds on strs[i] or character mismatch found
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "flower"

index : 0 1 2 3 4 5
value : f l o w e r
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for Test 1: `["flower", "flow", "flight"]`):
  - Base string: `"flower"`
  - `col = 0`: character is `'f'`
    - `strs[1]` ('flow') at col 0 is `'f'` (Match)
    - `strs[2]` ('flight') at col 0 is `'f'` (Match)
  - `col = 1`: character is `'l'`
    - `strs[1]` at col 1 is `'l'` (Match)
    - `strs[2]` at col 1 is `'l'` (Match)
  - `col = 2`: character is `'o'`
    - `strs[1]` at col 2 is `'o'` (Match)
    - `strs[2]` at col 2 is `'i'` -> **Mismatch!**
  - Loop terminates immediately, returns `base.substring(0, 2)` -> `"fl"`.

CRITICAL THINKING CHECKPOINTS:
1. Why is vertical scanning often preferred over horizontal scanning in interviews?
   (It allows for immediate early-exit on the very first mismatch without processing redundant characters further down the array.)
2. What edge cases are handled automatically?
   (Empty array inputs, arrays with a single string, or strings with an empty string `""` element.)

Out of bounds on strs[i] or character mismatch found
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(S) in the worst case, where `S` is the sum of all characters across all strings in the array. |
| Space: O(1) - Constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P20_LongestCommonPrefix.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [20 / 24] - LONGEST COMMON PREFIX (LeetCode 14)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Write a function to find the longest common prefix string amongst an array of strings.
 * If there is no common prefix, return an empty string `""`.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Horizontal Scanning Approach:
 *    - Find the common prefix of `strs[0]` and `strs[1]`, then take that result and
 *      find the common prefix with `strs[2]`, and so on.
 *
 * 2. Optimal Vertical Scanning Approach (O(S) Time | O(1) Space):
 *    - Instead of reducing pairwise strings horizontally, compare characters **column by column**
 *      across all strings simultaneously.
 *    - **The Rule:** Pick the first string (`strs[0]`) as our base. For each character column `col`,
 *      check if every other string `strs[i]` matches `strs[0].charAt(col)` at that exact index.
 *    - **Early Exit:** The moment we find a string shorter than `col` or a character mismatch,
 *      we stop immediately and return the substring from index `0` up to `col`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(S) in the worst case, where `S` is the sum of all characters across all strings in the array.
 *           In practice, it has an optimal best-case running time of O(minLen * n) when a mismatch occurs early.
 * - Space: O(1) - Constant auxiliary space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - ["flower", "flow", "flight"] -> "fl"
 * - ["dog", "racecar", "car"]    -> ""
 *
 * VISUAL DRY RUN (for Test 1: `["flower", "flow", "flight"]`):
 *   - Base string: `"flower"`
 *   - `col = 0`: character is `'f'`
 *     - `strs[1]` ('flow') at col 0 is `'f'` (Match)
 *     - `strs[2]` ('flight') at col 0 is `'f'` (Match)
 *   - `col = 1`: character is `'l'`
 *     - `strs[1]` at col 1 is `'l'` (Match)
 *     - `strs[2]` at col 1 is `'l'` (Match)
 *   - `col = 2`: character is `'o'`
 *     - `strs[1]` at col 2 is `'o'` (Match)
 *     - `strs[2]` at col 2 is `'i'` -> **Mismatch!**
 *   - Loop terminates immediately, returns `base.substring(0, 2)` -> `"fl"`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is vertical scanning often preferred over horizontal scanning in interviews?
 *    (It allows for immediate early-exit on the very first mismatch without processing redundant characters further down the array.)
 * 2. What edge cases are handled automatically?
 *    (Empty array inputs, arrays with a single string, or strings with an empty string `""` element.)
 */
public class P20_LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String base = strs[0];
        for (int col = 0; col < base.length(); col++) {
            char c = base.charAt(col);
            for (int i = 1; i < strs.length; i++) {
                // Out of bounds on strs[i] or character mismatch found
                if (col == strs[i].length() || strs[i].charAt(col) != c) {
                    return base.substring(0, col);
                }
            }
        }

        return base;
    }

    public static void main(String[] args) {
        String[] strs1 = {"flower", "flow", "flight"};
        String[] strs2 = {"dog", "racecar", "car"};
        System.out.println("P20 Output (Test 1): \"" + longestCommonPrefix(strs1) + "\""); // Expected: "fl"
        System.out.println("P20 Output (Test 2): \"" + longestCommonPrefix(strs2) + "\""); // Expected: ""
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

## 21. REVERSE WORDS IN A STRING (LeetCode 151)

**Class:** `P21_ReverseWordsInString`
**Source:** [`P21_ReverseWordsInString.java`](P21_ReverseWordsInString.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[21 / 24] - REVERSE WORDS IN A STRING (LeetCode 151)

PROBLEM STATEMENT:
Given an input string `s`, reverse the order of the words.
Words are defined as sequences of non-space characters separated by at least one space.
Return a string of the words in reverse order concatenated by a single space,
with no leading, trailing, or multiple spaces between them.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Regex-Based Approach:
   - `s.trim().split("\\s+")` followed by a reverse loop and joining.
   - Inefficient because it triggers heavy regex parsing, multiple temporary array
     allocations, and creates unnecessary string objects.

2. Optimal Backward Word Extraction Approach (O(n) Time | O(n) Space):
   - Since we want the words in reverse order, scanning the string **backwards** from right to left
     allows us to extract and append words directly in the correct final order.
   - **Step 1:** Start a pointer `i` at `s.length() - 1` and skip any trailing or intervening spaces backwards.
   - **Step 2:** Mark the end of a word at `end = i`.
   - **Step 3:** Continue scanning backwards until hitting a space or the beginning of the string to find `start = i + 1`.
   - **Step 4:** Extract the substring `s.substring(start, end + 1)` and append it to a `StringBuilder`,
     ensuring a single space separates words.

COMPLEXITY:
- Time:  O(n) - Single linear backward pass over the characters of the string.
- Space: O(n) - `StringBuilder` required to store and return the final reordered string.

EXAMPLES:
- "the sky is blue"     -> "blue is sky the"
- "  hello world  "     -> "world hello"
- "a good   example"    -> "example good a"

VISUAL DRY RUN (for `"the sky is blue"`):
  - Start: `i = 14` (pointing at the last character 'e' of "blue")
  - Word 1: `end = 14`, backward scan stops at space before "blue" (`i = 9`, `start = 10`).
    - Substring extracted: `"blue"` -> Appended to `sb`.
  - Spaces skipped (`i` moves back past spaces to 's' of "is").
  - Word 2: `end = 8`, backward scan finds start at `i = 6` (`start = 7`).
    - Substring extracted: `"is"` -> Appended with space: `"blue is"`.
  - Word 3: extracts `"sky"` -> `"blue is sky"`
  - Word 4: extracts `"the"` -> `"blue is sky the"`
  - Returns: `"blue is sky the"`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we append a space *before* appending a word (when `sb.length() > 0`) instead of after?
   (Doing it before ensures we never leave a trailing space at the very end of our final result string.)
2. How are multiple consecutive spaces (like `"a good   example"`) naturally handled?
   (The inner space-skipping loop effortlessly devours any number of consecutive spaces in O(1) time per batch.)

Skip spaces backwards
Move to start of the word
Expected: "blue is sky the"
Expected: "world hello"
Expected: "example good a"
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "blue"

index : 0 1 2 3
value : b l u e

Right-to-left scan:
  index  3: e -> count = 1
  index  2: u -> count = 2
  index  1: l -> count = 3
  index  0: b -> count = 4
  result: 4
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `"the sky is blue"`):
  - Start: `i = 14` (pointing at the last character 'e' of "blue")
  - Word 1: `end = 14`, backward scan stops at space before "blue" (`i = 9`, `start = 10`).
    - Substring extracted: `"blue"` -> Appended to `sb`.
  - Spaces skipped (`i` moves back past spaces to 's' of "is").
  - Word 2: `end = 8`, backward scan finds start at `i = 6` (`start = 7`).
    - Substring extracted: `"is"` -> Appended with space: `"blue is"`.
  - Word 3: extracts `"sky"` -> `"blue is sky"`
  - Word 4: extracts `"the"` -> `"blue is sky the"`
  - Returns: `"blue is sky the"`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we append a space *before* appending a word (when `sb.length() > 0`) instead of after?
   (Doing it before ensures we never leave a trailing space at the very end of our final result string.)
2. How are multiple consecutive spaces (like `"a good   example"`) naturally handled?
   (The inner space-skipping loop effortlessly devours any number of consecutive spaces in O(1) time per batch.)

Skip spaces backwards
Move to start of the word
Expected: "blue is sky the"
Expected: "world hello"
Expected: "example good a"
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear backward pass over the characters of the string. |
| Space: O(n) - `StringBuilder` required to store and return the final reordered string. |
| Substring extracted: `"is"` -> Appended with space: `"blue is"`. |

### Exact solution code

<details>
<summary>Open `P21_ReverseWordsInString.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [21 / 24] - REVERSE WORDS IN A STRING (LeetCode 151)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an input string `s`, reverse the order of the words.
 * Words are defined as sequences of non-space characters separated by at least one space.
 * Return a string of the words in reverse order concatenated by a single space,
 * with no leading, trailing, or multiple spaces between them.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Regex-Based Approach:
 *    - `s.trim().split("\\s+")` followed by a reverse loop and joining.
 *    - Inefficient because it triggers heavy regex parsing, multiple temporary array
 *      allocations, and creates unnecessary string objects.
 *
 * 2. Optimal Backward Word Extraction Approach (O(n) Time | O(n) Space):
 *    - Since we want the words in reverse order, scanning the string **backwards** from right to left
 *      allows us to extract and append words directly in the correct final order.
 *    - **Step 1:** Start a pointer `i` at `s.length() - 1` and skip any trailing or intervening spaces backwards.
 *    - **Step 2:** Mark the end of a word at `end = i`.
 *    - **Step 3:** Continue scanning backwards until hitting a space or the beginning of the string to find `start = i + 1`.
 *    - **Step 4:** Extract the substring `s.substring(start, end + 1)` and append it to a `StringBuilder`,
 *      ensuring a single space separates words.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear backward pass over the characters of the string.
 * - Space: O(n) - `StringBuilder` required to store and return the final reordered string.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - "the sky is blue"     -> "blue is sky the"
 * - "  hello world  "     -> "world hello"
 * - "a good   example"    -> "example good a"
 *
 * VISUAL DRY RUN (for `"the sky is blue"`):
 *   - Start: `i = 14` (pointing at the last character 'e' of "blue")
 *   - Word 1: `end = 14`, backward scan stops at space before "blue" (`i = 9`, `start = 10`).
 *     - Substring extracted: `"blue"` -> Appended to `sb`.
 *   - Spaces skipped (`i` moves back past spaces to 's' of "is").
 *   - Word 2: `end = 8`, backward scan finds start at `i = 6` (`start = 7`).
 *     - Substring extracted: `"is"` -> Appended with space: `"blue is"`.
 *   - Word 3: extracts `"sky"` -> `"blue is sky"`
 *   - Word 4: extracts `"the"` -> `"blue is sky the"`
 *   - Returns: `"blue is sky the"`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we append a space *before* appending a word (when `sb.length() > 0`) instead of after?
 *    (Doing it before ensures we never leave a trailing space at the very end of our final result string.)
 * 2. How are multiple consecutive spaces (like `"a good   example"`) naturally handled?
 *    (The inner space-skipping loop effortlessly devours any number of consecutive spaces in O(1) time per batch.)
 */
public class P21_ReverseWordsInString {

    public static String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {
            // Skip spaces backwards
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) break;

            int end = i;

            // Move to start of the word
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            int start = i + 1;

            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(s, start, end + 1);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("P21 Output: \"" + reverseWords("the sky is blue") + "\"");
        // Expected: "blue is sky the"
        System.out.println("P21 Output: \"" + reverseWords("  hello world  ") + "\"");
        // Expected: "world hello"
        System.out.println("P21 Output: \"" + reverseWords("a good   example") + "\"");
        // Expected: "example good a"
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

## 22. ZIGZAG CONVERSION (LeetCode 6)

**Class:** `P22_ZigzagConversion`
**Source:** [`P22_ZigzagConversion.java`](P22_ZigzagConversion.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[22 / 24] - ZIGZAG CONVERSION (LeetCode 6)

PROBLEM STATEMENT:
The string `"PAYPALISHIRING"` is written in a zigzag pattern on a given number
of rows like this (example with numRows = 3):

P   A   H   N
A P L S I I G
Y   I   R

And then read line by line: `"PAHNAPLSIIGYIR"`.
Write a function that takes a string and returns this converted string.

INTERVIEW INTUITION & EVOLUTION:
1. Mathematical Index Calculation Approach:
   - Calculate character positions based on cycle lengths (`2 * numRows - 2`).
   - Fast, but prone to boundary off-by-one errors and harder to write cleanly.

2. Optimal Simulation with Direction Bounce (O(n) Time | O(n) Space):
   - Instead of complex math formulas, we can **simulate** the visual writing process.
   - Maintain an array of `StringBuilder` objects—one for each row (`numRows`).
   - Keep track of `currentRow` and a direction step `dir` (`+1` going down, `-1` going up).
   - **The Rule:** As we iterate through each character of the string, append it to `rows[currentRow]`.
     When we hit the top (`currentRow == 0`) or bottom (`currentRow == numRows - 1`) row,
     we flip the direction `dir = -dir`.

COMPLEXITY:
- Time:  O(n) - Single pass visiting each character in string `s` exactly once.
- Space: O(n) - Array of `StringBuilder` objects storing the characters for each row (totaling `n` characters).

EXAMPLES:
- `"PAYPALISHIRING"`, numRows = 3 -> `"PAHNAPLSIIGYIR"`
- `"PAYPALISHIRING"`, numRows = 4 -> `"PINALSIGYAHRPI"`

VISUAL DRY RUN (for `numRows = 3`):
  - Start: `currentRow = 0`, `dir = -1` (flips to +1 on first step)
  - Character 'P': added to row 0. Direction flips to +1. `currentRow` becomes 1.
  - Character 'A': added to row 1. `currentRow` becomes 2.
  - Character 'Y': added to row 2. Hits bottom (`numRows - 1`). Direction flips to -1. `currentRow` becomes 1.
  - Character 'P': added to row 1. `currentRow` becomes 0.
  - Character 'A': added to row 0. Hits top (`0`). Direction flips to +1. `currentRow` becomes 1.
  - ... continues until all characters are distributed across rows.
  - Concatenating row 0, row 1, and row 2 yields `"PAHNAPLSIIGYIR"`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we include an early check for `numRows == 1` or `numRows >= s.length()`?
   (Because with 1 row or more rows than characters, the zigzag pattern degenerates into a flat line,
   so returning `s` immediately prevents unnecessary computation and array overhead.)
2. How does the direction flip work seamlessly at boundaries?
   (Checking `currentRow == 0 || currentRow == numRows - 1` right after appending ensures
   the bounce happens precisely at the outer boundary rows before the row pointer updates.)

Bounce direction when hitting top or bottom row
Combine all rows
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "PAYPALISHIRING"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13
value : P A Y P A L I S H I R I N G
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `numRows = 3`):
  - Start: `currentRow = 0`, `dir = -1` (flips to +1 on first step)
  - Character 'P': added to row 0. Direction flips to +1. `currentRow` becomes 1.
  - Character 'A': added to row 1. `currentRow` becomes 2.
  - Character 'Y': added to row 2. Hits bottom (`numRows - 1`). Direction flips to -1. `currentRow` becomes 1.
  - Character 'P': added to row 1. `currentRow` becomes 0.
  - Character 'A': added to row 0. Hits top (`0`). Direction flips to +1. `currentRow` becomes 1.
  - ... continues until all characters are distributed across rows.
  - Concatenating row 0, row 1, and row 2 yields `"PAHNAPLSIIGYIR"`.

CRITICAL THINKING CHECKPOINTS:
1. Why do we include an early check for `numRows == 1` or `numRows >= s.length()`?
   (Because with 1 row or more rows than characters, the zigzag pattern degenerates into a flat line,
   so returning `s` immediately prevents unnecessary computation and array overhead.)
2. How does the direction flip work seamlessly at boundaries?
   (Checking `currentRow == 0 || currentRow == numRows - 1` right after appending ensures
   the bounce happens precisely at the outer boundary rows before the row pointer updates.)

Bounce direction when hitting top or bottom row
Combine all rows
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single pass visiting each character in string `s` exactly once. |
| Space: O(n) - Array of `StringBuilder` objects storing the characters for each row (totaling `n` characters). |

### Exact solution code

<details>
<summary>Open `P22_ZigzagConversion.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [22 / 24] - ZIGZAG CONVERSION (LeetCode 6)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * The string `"PAYPALISHIRING"` is written in a zigzag pattern on a given number
 * of rows like this (example with numRows = 3):
 *
 * P   A   H   N
 * A P L S I I G
 * Y   I   R
 *
 * And then read line by line: `"PAHNAPLSIIGYIR"`.
 * Write a function that takes a string and returns this converted string.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Mathematical Index Calculation Approach:
 *    - Calculate character positions based on cycle lengths (`2 * numRows - 2`).
 *    - Fast, but prone to boundary off-by-one errors and harder to write cleanly.
 *
 * 2. Optimal Simulation with Direction Bounce (O(n) Time | O(n) Space):
 *    - Instead of complex math formulas, we can **simulate** the visual writing process.
 *    - Maintain an array of `StringBuilder` objects—one for each row (`numRows`).
 *    - Keep track of `currentRow` and a direction step `dir` (`+1` going down, `-1` going up).
 *    - **The Rule:** As we iterate through each character of the string, append it to `rows[currentRow]`.
 *      When we hit the top (`currentRow == 0`) or bottom (`currentRow == numRows - 1`) row,
 *      we flip the direction `dir = -dir`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single pass visiting each character in string `s` exactly once.
 * - Space: O(n) - Array of `StringBuilder` objects storing the characters for each row (totaling `n` characters).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `"PAYPALISHIRING"`, numRows = 3 -> `"PAHNAPLSIIGYIR"`
 * - `"PAYPALISHIRING"`, numRows = 4 -> `"PINALSIGYAHRPI"`
 *
 * VISUAL DRY RUN (for `numRows = 3`):
 *   - Start: `currentRow = 0`, `dir = -1` (flips to +1 on first step)
 *   - Character 'P': added to row 0. Direction flips to +1. `currentRow` becomes 1.
 *   - Character 'A': added to row 1. `currentRow` becomes 2.
 *   - Character 'Y': added to row 2. Hits bottom (`numRows - 1`). Direction flips to -1. `currentRow` becomes 1.
 *   - Character 'P': added to row 1. `currentRow` becomes 0.
 *   - Character 'A': added to row 0. Hits top (`0`). Direction flips to +1. `currentRow` becomes 1.
 *   - ... continues until all characters are distributed across rows.
 *   - Concatenating row 0, row 1, and row 2 yields `"PAHNAPLSIIGYIR"`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we include an early check for `numRows == 1` or `numRows >= s.length()`?
 *    (Because with 1 row or more rows than characters, the zigzag pattern degenerates into a flat line,
 *    so returning `s` immediately prevents unnecessary computation and array overhead.)
 * 2. How does the direction flip work seamlessly at boundaries?
 *    (Checking `currentRow == 0 || currentRow == numRows - 1` right after appending ensures
 *    the bounce happens precisely at the outer boundary rows before the row pointer updates.)
 */
public class P22_ZigzagConversion {

    public static String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        int dir = -1; // Will flip to +1 on first step

        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);

            // Bounce direction when hitting top or bottom row
            if (currentRow == 0 || currentRow == numRows - 1) {
                dir = -dir;
            }
            currentRow += dir;
        }

        // Combine all rows
        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("P22 Output (numRows=3): " + convert("PAYPALISHIRING", 3)); // Expected: "PAHNAPLSIIGYIR"
        System.out.println("P22 Output (numRows=4): " + convert("PAYPALISHIRING", 4)); // Expected: "PINALSIGYAHRPI"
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

## 23. FIND THE INDEX OF FIRST OCCURRENCE IN STRING (LeetCode 28 / KMP)

**Class:** `P23_FindIndexOfFirstOccurrence`
**Source:** [`P23_FindIndexOfFirstOccurrence.java`](P23_FindIndexOfFirstOccurrence.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[23 / 24] - FIND THE INDEX OF FIRST OCCURRENCE IN STRING (LeetCode 28 / KMP)

PROBLEM STATEMENT:
Given two strings `needle` and `haystack`, return the index of the first
occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach (O(N * M) Time):
   - Slide `needle` along `haystack` one character at a time, checking matching sequences.
   - Inefficient because it repeatedly rescans characters in `haystack` upon a mismatch.

2. Optimal Knuth-Morris-Pratt (KMP) Algorithm (O(N + M) Time | O(M) Space):
   - **The Core Insight:** When a mismatch occurs at `needle[j]`, we already know that
     the preceding segment `needle[0..j-1]` successfully matched `haystack`.
   - Instead of rewinding the haystack pointer `i` back and repeating work, we use a
     precomputed **LPS (Longest Proper Prefix which is also Suffix)** table.
   - `lps[k]` tells us the length of the longest matching prefix of the pattern that is
     also a suffix up to index `k`. On a mismatch, we can shift our pattern safely by
     jumping `j = lps[j - 1]` without ever moving `i` backward!

COMPLEXITY:
- Time:  O(N + M) where `N` is haystack length and `M` is needle length.
          (Building LPS takes O(M); searching takes O(N) with zero backtracking of `i`).
- Space: O(M) - Auxiliary storage for the `lps` integer array of size `M`.

EXAMPLES:
- `haystack = "sadbutsad"`, `needle = "sad"` -> 0
- `haystack = "leetcode"`, `needle = "leeto"`     -> -1

VISUAL DRY RUN (for `"sadbutsad"` / `"sad"`):
  - `lps` table for `"sad"` is `[0, 0, 0]` (no proper prefixes match suffixes).
  - `i` scans haystack while `j` tracks needle.
  - At `i = 0, 1, 2`, characters 's', 'a', 'd' match seamlessly (`j` reaches 3).
  - `j == needle.length()` is triggered -> returns `i - j` = `3 - 3 = 0` immediately,
    bypassing the second occurrence of "sad".

CRITICAL THINKING CHECKPOINTS:
1. Why is the haystack pointer `i` never decremented during a mismatch in KMP?
   (Because the LPS table mathematically guarantees that the skipped characters already match
   a valid prefix of the needle, making re-checking them redundant.)
2. What edge cases are handled upfront?
   (An empty `needle` returns 0 instantly per problem constraints, and a `haystack` shorter
   than `needle` returns -1 immediately.)

Precomputes the Longest Prefix Suffix (LPS) table
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "sadbutsad"

index : 0 1 2 3 4 5 6 7 8
value : s a d b u t s a d
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `"sadbutsad"` / `"sad"`):
  - `lps` table for `"sad"` is `[0, 0, 0]` (no proper prefixes match suffixes).
  - `i` scans haystack while `j` tracks needle.
  - At `i = 0, 1, 2`, characters 's', 'a', 'd' match seamlessly (`j` reaches 3).
  - `j == needle.length()` is triggered -> returns `i - j` = `3 - 3 = 0` immediately,
    bypassing the second occurrence of "sad".

CRITICAL THINKING CHECKPOINTS:
1. Why is the haystack pointer `i` never decremented during a mismatch in KMP?
   (Because the LPS table mathematically guarantees that the skipped characters already match
   a valid prefix of the needle, making re-checking them redundant.)
2. What edge cases are handled upfront?
   (An empty `needle` returns 0 instantly per problem constraints, and a `haystack` shorter
   than `needle` returns -1 immediately.)

Precomputes the Longest Prefix Suffix (LPS) table
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(N + M) where `N` is haystack length and `M` is needle length. |
| Space: O(M) - Auxiliary storage for the `lps` integer array of size `M`. |

### Exact solution code

<details>
<summary>Open `P23_FindIndexOfFirstOccurrence.java`</summary>

```java
package DSA.ArraysandStrings;

/**
 * ============================================================================
 * [23 / 24] - FIND THE INDEX OF FIRST OCCURRENCE IN STRING (LeetCode 28 / KMP)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given two strings `needle` and `haystack`, return the index of the first
 * occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach (O(N * M) Time):
 *    - Slide `needle` along `haystack` one character at a time, checking matching sequences.
 *    - Inefficient because it repeatedly rescans characters in `haystack` upon a mismatch.
 *
 * 2. Optimal Knuth-Morris-Pratt (KMP) Algorithm (O(N + M) Time | O(M) Space):
 *    - **The Core Insight:** When a mismatch occurs at `needle[j]`, we already know that
 *      the preceding segment `needle[0..j-1]` successfully matched `haystack`.
 *    - Instead of rewinding the haystack pointer `i` back and repeating work, we use a
 *      precomputed **LPS (Longest Proper Prefix which is also Suffix)** table.
 *    - `lps[k]` tells us the length of the longest matching prefix of the pattern that is
 *      also a suffix up to index `k`. On a mismatch, we can shift our pattern safely by
 *      jumping `j = lps[j - 1]` without ever moving `i` backward!
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(N + M) where `N` is haystack length and `M` is needle length.
 *           (Building LPS takes O(M); searching takes O(N) with zero backtracking of `i`).
 * - Space: O(M) - Auxiliary storage for the `lps` integer array of size `M`.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLES:
 * - `haystack = "sadbutsad"`, `needle = "sad"` -> 0
 * - `haystack = "leetcode"`, `needle = "leeto"`     -> -1
 *
 * VISUAL DRY RUN (for `"sadbutsad"` / `"sad"`):
 *   - `lps` table for `"sad"` is `[0, 0, 0]` (no proper prefixes match suffixes).
 *   - `i` scans haystack while `j` tracks needle.
 *   - At `i = 0, 1, 2`, characters 's', 'a', 'd' match seamlessly (`j` reaches 3).
 *   - `j == needle.length()` is triggered -> returns `i - j` = `3 - 3 = 0` immediately,
 *     bypassing the second occurrence of "sad".
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is the haystack pointer `i` never decremented during a mismatch in KMP?
 *    (Because the LPS table mathematically guarantees that the skipped characters already match
 *    a valid prefix of the needle, making re-checking them redundant.)
 * 2. What edge cases are handled upfront?
 *    (An empty `needle` returns 0 instantly per problem constraints, and a `haystack` shorter
 *    than `needle` returns -1 immediately.)
 */
public class P23_FindIndexOfFirstOccurrence {

    public static int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        if (haystack.length() < needle.length()) return -1;

        int[] lps = buildLPS(needle);
        int i = 0; // Pointer in haystack
        int j = 0; // Pointer in needle

        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) {
                    return i - j; // Match found at starting index i - j
                }
            } else {
                if (j > 0) {
                    j = lps[j - 1]; // Fallback in needle using LPS
                } else {
                    i++;
                }
            }
        }

        return -1;
    }

    // Precomputes the Longest Prefix Suffix (LPS) table
    private static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int length = 0;
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length > 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    public static void main(String[] args) {
        System.out.println("P23 Output (sadbutsad, sad): " + strStr("sadbutsad", "sad")); // Expected: 0
        System.out.println("P23 Output (leetcode, leeto):  " + strStr("leetcode", "leeto")); // Expected: -1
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

## 24. TEXT JUSTIFICATION (LeetCode 68)

**Class:** `P24_TextJustification`
**Source:** [`P24_TextJustification.java`](P24_TextJustification.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[24 / 24] - TEXT JUSTIFICATION (LeetCode 68)

PROBLEM STATEMENT:
Given an array of strings `words` and a width `maxWidth`, format the text such
that each line has exactly `maxWidth` characters and is fully (left and right) justified.

Rules:
1. Pack as many words as possible per line (greedy approach).
2. Pad extra spaces between words as evenly as possible. If the number of spaces
   does not divide evenly, distribute extra spaces starting from the left gaps.
3. The last line and lines with only 1 word must be left-justified (no extra spaces
   between words, with padding spaces added at the very end).

INTERVIEW INTUITION & EVOLUTION:
1. Greedy Line Grouping Approach (O(N) Time | O(N) Space):
   - **Step 1:** Pack words into the current line as long as the cumulative length satisfies:
     `currentWordsLength + wordCount - 1 + nextWord.length() <= maxWidth`.
   - **Step 2:** Handle formatting based on two distinct control flows:
     - **Case 1 (Last Line or Single Word):** Join words with a single space, then pad right with spaces
       until length equals `maxWidth`.
     - **Case 2 (Fully Justified Line):**
       - Calculate `totalSpaces = maxWidth - lineLetters`.
       - Calculate `gaps = wordCount - 1`.
       - Determine `baseSpaces = totalSpaces / gaps` and `extraSpaces = totalSpaces % gaps`.
       - Distribute `baseSpaces + 1` to the first `extraSpaces` gaps, and `baseSpaces` to the remaining gaps.

COMPLEXITY:
- Time:  O(N) - Processes every character across all words linearly.
- Space: O(N) - Storage for the resulting list of justified strings and line builders.

EXAMPLE: `words = ["This", "is", "an", "example", "of", "text", "justification."]`, `maxWidth = 16`

VISUAL DRY RUN:
  - Line 1: `["This", "is", "an"]` (10 letters, 2 gaps). Total spaces = 6. Split as 3 and 3 -> `"This    is    an"`
  - Line 2: `["example", "of", "text"]` (14 letters, 2 gaps). Total spaces = 2. Split as 1 and 1 -> `"example  of text"`
  - Line 3: `["justification."]`: Left-justified and padded right -> `"justification.  "`

CRITICAL THINKING CHECKPOINTS:
1. Why do we check `j == n` alongside `wordCount == 1` for left justification?
   (Because per the problem description, the final line of text must always be left-justified,
   regardless of how many words it contains.)
2. How does the modulo operation (`extraSpaces = totalSpaces % gaps`) handle uneven space distribution?
   (It ensures that any remainder spaces are assigned progressively to the leftmost gaps first.)

Expected:
"This    is    an"
"example  of text"
"justification.  "

Greedily find how many words fit in current line with at least 1 space between them
Case 1: Last line OR line with only 1 word -> Left justified
Case 2: Fully justified line
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "This"

index : 0 1 2 3
value : T h i s
```

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Line 1: `["This", "is", "an"]` (10 letters, 2 gaps). Total spaces = 6. Split as 3 and 3 -> `"This    is    an"`
  - Line 2: `["example", "of", "text"]` (14 letters, 2 gaps). Total spaces = 2. Split as 1 and 1 -> `"example  of text"`
  - Line 3: `["justification."]`: Left-justified and padded right -> `"justification.  "`

CRITICAL THINKING CHECKPOINTS:
1. Why do we check `j == n` alongside `wordCount == 1` for left justification?
   (Because per the problem description, the final line of text must always be left-justified,
   regardless of how many words it contains.)
2. How does the modulo operation (`extraSpaces = totalSpaces % gaps`) handle uneven space distribution?
   (It ensures that any remainder spaces are assigned progressively to the leftmost gaps first.)

Expected:
"This    is    an"
"example  of text"
"justification.  "

Greedily find how many words fit in current line with at least 1 space between them
Case 1: Last line OR line with only 1 word -> Left justified
Case 2: Fully justified line
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(N) - Processes every character across all words linearly. |
| Space: O(N) - Storage for the resulting list of justified strings and line builders. |

### Exact solution code

<details>
<summary>Open `P24_TextJustification.java`</summary>

```java
package DSA.ArraysandStrings;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * [24 / 24] - TEXT JUSTIFICATION (LeetCode 68)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an array of strings `words` and a width `maxWidth`, format the text such
 * that each line has exactly `maxWidth` characters and is fully (left and right) justified.
 *
 * Rules:
 * 1. Pack as many words as possible per line (greedy approach).
 * 2. Pad extra spaces between words as evenly as possible. If the number of spaces
 *    does not divide evenly, distribute extra spaces starting from the left gaps.
 * 3. The last line and lines with only 1 word must be left-justified (no extra spaces
 *    between words, with padding spaces added at the very end).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Greedy Line Grouping Approach (O(N) Time | O(N) Space):
 *    - **Step 1:** Pack words into the current line as long as the cumulative length satisfies:
 *      `currentWordsLength + wordCount - 1 + nextWord.length() <= maxWidth`.
 *    - **Step 2:** Handle formatting based on two distinct control flows:
 *      - **Case 1 (Last Line or Single Word):** Join words with a single space, then pad right with spaces
 *        until length equals `maxWidth`.
 *      - **Case 2 (Fully Justified Line):**
 *        - Calculate `totalSpaces = maxWidth - lineLetters`.
 *        - Calculate `gaps = wordCount - 1`.
 *        - Determine `baseSpaces = totalSpaces / gaps` and `extraSpaces = totalSpaces % gaps`.
 *        - Distribute `baseSpaces + 1` to the first `extraSpaces` gaps, and `baseSpaces` to the remaining gaps.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(N) - Processes every character across all words linearly.
 * - Space: O(N) - Storage for the resulting list of justified strings and line builders.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE: `words = ["This", "is", "an", "example", "of", "text", "justification."]`, `maxWidth = 16`
 *
 * VISUAL DRY RUN:
 *   - Line 1: `["This", "is", "an"]` (10 letters, 2 gaps). Total spaces = 6. Split as 3 and 3 -> `"This    is    an"`
 *   - Line 2: `["example", "of", "text"]` (14 letters, 2 gaps). Total spaces = 2. Split as 1 and 1 -> `"example  of text"`
 *   - Line 3: `["justification."]`: Left-justified and padded right -> `"justification.  "`
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we check `j == n` alongside `wordCount == 1` for left justification?
 *    (Because per the problem description, the final line of text must always be left-justified,
 *    regardless of how many words it contains.)
 * 2. How does the modulo operation (`extraSpaces = totalSpaces % gaps`) handle uneven space distribution?
 *    (It ensures that any remainder spaces are assigned progressively to the leftmost gaps first.)
 */
public class P24_TextJustification {

    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = words.length;

        while (i < n) {
            int j = i;
            int lineLetters = 0;

            // Greedily find how many words fit in current line with at least 1 space between them
            while (j < n && lineLetters + words[j].length() + (j - i) <= maxWidth) {
                lineLetters += words[j].length();
                j++;
            }

            int wordCount = j - i;
            StringBuilder line = new StringBuilder();

            // Case 1: Last line OR line with only 1 word -> Left justified
            if (j == n || wordCount == 1) {
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) line.append(' ');
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            }
            // Case 2: Fully justified line
            else {
                int totalSpaces = maxWidth - lineLetters;
                int gaps = wordCount - 1;
                int baseSpaces = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int spacesToApply = baseSpaces + (k - i < extraSpaces ? 1 : 0);
                        for (int s = 0; s < spacesToApply; s++) {
                            line.append(' ');
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j; // Move to next line
        }

        return result;
    }

    public static void main(String[] args) {
        String[] words = {"This", "is", "an", "example", "of", "text", "justification."};
        List<String> justified = fullJustify(words, 16);
        System.out.println("P24 Output:");
        for (String line : justified) {
            System.out.println("\"" + line + "\"");
        }
        /* Expected:
         * "This    is    an"
         * "example  of text"
         * "justification.  "
         */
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
