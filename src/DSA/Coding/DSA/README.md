# DSA Practice: Visual Problem Guide

This directory contains **3 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Remove Duplicates from Sorted Array (At most 1 occurrence) | [`ArrayDuplicatesRevision.java`](ArrayDuplicatesRevision.java) | Array, string, or simulation |
| 2 | Merge Sorted Array) | [`MergeSortedArray.java`](MergeSortedArray.java) | Array, string, or simulation |
| 3 | Remove Element) | [`RemoveElement.java`](RemoveElement.java) | Array, string, or simulation |

---

## 1. Remove Duplicates from Sorted Array (At most 1 occurrence)

**Class:** `ArrayDuplicatesRevision`
**Source:** [`ArrayDuplicatesRevision.java`](ArrayDuplicatesRevision.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
    PROBLEM 1: Remove Duplicates from Sorted Array (At most 1 occurrence)

    APPROACH (Two Pointers):
    - Index 0 is always unique, so we start the placement pointer `j = 1`.
    - Loop pointer `i` starts from 1. If `nums[i] != nums[j - 1]`, it's a new unique element.
    - Place it at `nums[j]` and increment `j`.

    VISUAL DRY RUN EXAMPLES:
    Example 1: nums = [1, 1, 2]
    - Start: j = 1, i = 1
    - i = 1: nums[1] (1) == nums[j-1] (nums[0] = 1) -> Duplicate! Skip.
    - i = 2: nums[2] (2) != nums[j-1] (nums[0] = 1) -> Unique!
             Assign nums[j] = nums[2] -> nums[1] = 2. Advance j to 2.
    - End of loop. Returns j = 2. Array state: [1, 2, 2] (Valid prefix: [1, 2])

    Example 2: nums = [0, 0, 1, 2]
    - Start: j = 1
    - i = 1: 0 == nums[0] (0) -> Skip
    - i = 2: 1 != nums[0] (0) -> nums[1] = 1, j becomes 2 -> Array: [0, 1, 1, 2]
    - i = 3: 2 != nums[1] (1) -> nums[2] = 2, j becomes 3 -> Array: [0, 1, 2, 2]
    - End of loop. Returns j = 3. Valid prefix: [0, 1, 2]

    PROBLEM 2: Remove Duplicates from Sorted Array II (At most 2 occurrences)

    APPROACH (Two Pointers):
    - The first two elements (indices 0 and 1) are always safe, so `j = 2`.
    - Loop pointer `i` starts from 2. We compare `nums[i]` with the element placed
      two slots back: `nums[j - 2]`. If they don't match, it's safe to add.
    - Place it at `nums[j]` and increment `j`.

    VISUAL DRY RUN EXAMPLES:
    Example 1: nums = [1, 1, 1, 2, 2, 3]
    - Start: j = 2, i = 2
    - i = 2: nums[2] (1) == nums[j-2] (nums[0] = 1) -> 3rd duplicate! Skip.
    - i = 3: nums[3] (2) != nums[j-2] (nums[0] = 1) -> Safe!
             Assign nums[j] = nums[3] -> nums[2] = 2. Advance j to 3. Array: [1, 1, 2, 2, 2, 3]
    - i = 4: nums[4] (2) != nums[j-2] (nums[1] = 1) -> Safe! (Only 2nd copy of '2' in target area)
             Assign nums[j] = nums[4] -> nums[3] = 2. Advance j to 4. Array: [1, 1, 2, 2, 2, 3]
    - i = 5: nums[5] (3) != nums[j-2] (nums[2] = 2) -> Safe!
             Assign nums[j] = nums[5] -> nums[4] = 3. Advance j to 5. Array: [1, 1, 2, 2, 3, 3]
    - End of loop. Returns j = 5. Valid prefix: [1, 1, 2, 2, 3]

Helper method to visually print the results based on returned valid length 'k'
Extract the valid part of the modified array up to length k
Case 1: Simple array
Case 2: Standard array with multiple duplicates
Case 3: Edge Case - Empty array
Case 4: Edge Case - Single element
Case 5: Standard array with triple duplicates
Case 6: Highly duplicated array
Case 7: Edge Case - Array size <= 2
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN EXAMPLES:
    Example 1: nums = [1, 1, 2]
    - Start: j = 1, i = 1
    - i = 1: nums[1] (1) == nums[j-1] (nums[0] = 1) -> Duplicate! Skip.
    - i = 2: nums[2] (2) != nums[j-1] (nums[0] = 1) -> Unique!
             Assign nums[j] = nums[2] -> nums[1] = 2. Advance j to 2.
    - End of loop. Returns j = 2. Array state: [1, 2, 2] (Valid prefix: [1, 2])

    Example 2: nums = [0, 0, 1, 2]
    - Start: j = 1
    - i = 1: 0 == nums[0] (0) -> Skip
    - i = 2: 1 != nums[0] (0) -> nums[1] = 1, j becomes 2 -> Array: [0, 1, 1, 2]
    - i = 3: 2 != nums[1] (1) -> nums[2] = 2, j becomes 3 -> Array: [0, 1, 2, 2]
    - End of loop. Returns j = 3. Valid prefix: [0, 1, 2]

    PROBLEM 2: Remove Duplicates from Sorted Array II (At most 2 occurrences)

    APPROACH (Two Pointers):
    - The first two elements (indices 0 and 1) are always safe, so `j = 2`.
    - Loop pointer `i` starts from 2. We compare `nums[i]` with the element placed
      two slots back: `nums[j - 2]`. If they don't match, it's safe to add.
    - Place it at `nums[j]` and increment `j`.

    VISUAL DRY RUN EXAMPLES:
    Example 1: nums = [1, 1, 1, 2, 2, 3]
    - Start: j = 2, i = 2
    - i = 2: nums[2] (1) == nums[j-2] (nums[0] = 1) -> 3rd duplicate! Skip.
    - i = 3: nums[3] (2) != nums[j-2] (nums[0] = 1) -> Safe!
             Assign nums[j] = nums[3] -> nums[2] = 2. Advance j to 3. Array: [1, 1, 2, 2, 2, 3]
    - i = 4: nums[4] (2) != nums[j-2] (nums[1] = 1) -> Safe! (Only 2nd copy of '2' in target area)
             Assign nums[j] = nums[4] -> nums[3] = 2. Advance j to 4. Array: [1, 1, 2, 2, 2, 3]
    - i = 5: nums[5] (3) != nums[j-2] (nums[2] = 2) -> Safe!
             Assign nums[j] = nums[5] -> nums[4] = 3. Advance j to 5. Array: [1, 1, 2, 2, 3, 3]
    - End of loop. Returns j = 5. Valid prefix: [1, 1, 2, 2, 3]

Helper method to visually print the results based on returned valid length 'k'
Extract the valid part of the modified array up to length k
Case 1: Simple array
Case 2: Standard array with multiple duplicates
Case 3: Edge Case - Empty array
Case 4: Edge Case - Single element
Case 5: Standard array with triple duplicates
Case 6: Highly duplicated array
Case 7: Edge Case - Array size <= 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ArrayDuplicatesRevision.java`</summary>

```java
package DSA.Coding.DSA;

import java.util.Arrays;

public class ArrayDuplicatesRevision {

    /*
    ================================================================================
    PROBLEM 1: Remove Duplicates from Sorted Array (At most 1 occurrence)

    APPROACH (Two Pointers):
    - Index 0 is always unique, so we start the placement pointer `j = 1`.
    - Loop pointer `i` starts from 1. If `nums[i] != nums[j - 1]`, it's a new unique element.
    - Place it at `nums[j]` and increment `j`.

    VISUAL DRY RUN EXAMPLES:
    ----------------------------------------------------------------------------
    Example 1: nums = [1, 1, 2]
    - Start: j = 1, i = 1
    - i = 1: nums[1] (1) == nums[j-1] (nums[0] = 1) -> Duplicate! Skip.
    - i = 2: nums[2] (2) != nums[j-1] (nums[0] = 1) -> Unique!
             Assign nums[j] = nums[2] -> nums[1] = 2. Advance j to 2.
    - End of loop. Returns j = 2. Array state: [1, 2, 2] (Valid prefix: [1, 2])

    Example 2: nums = [0, 0, 1, 2]
    - Start: j = 1
    - i = 1: 0 == nums[0] (0) -> Skip
    - i = 2: 1 != nums[0] (0) -> nums[1] = 1, j becomes 2 -> Array: [0, 1, 1, 2]
    - i = 3: 2 != nums[1] (1) -> nums[2] = 2, j becomes 3 -> Array: [0, 1, 2, 2]
    - End of loop. Returns j = 3. Valid prefix: [0, 1, 2]
    ================================================================================
    */
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int j = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[j - 1]) {
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    /*
    ================================================================================
    PROBLEM 2: Remove Duplicates from Sorted Array II (At most 2 occurrences)

    APPROACH (Two Pointers):
    - The first two elements (indices 0 and 1) are always safe, so `j = 2`.
    - Loop pointer `i` starts from 2. We compare `nums[i]` with the element placed
      two slots back: `nums[j - 2]`. If they don't match, it's safe to add.
    - Place it at `nums[j]` and increment `j`.

    VISUAL DRY RUN EXAMPLES:
    ----------------------------------------------------------------------------
    Example 1: nums = [1, 1, 1, 2, 2, 3]
    - Start: j = 2, i = 2
    - i = 2: nums[2] (1) == nums[j-2] (nums[0] = 1) -> 3rd duplicate! Skip.
    - i = 3: nums[3] (2) != nums[j-2] (nums[0] = 1) -> Safe!
             Assign nums[j] = nums[3] -> nums[2] = 2. Advance j to 3. Array: [1, 1, 2, 2, 2, 3]
    - i = 4: nums[4] (2) != nums[j-2] (nums[1] = 1) -> Safe! (Only 2nd copy of '2' in target area)
             Assign nums[j] = nums[4] -> nums[3] = 2. Advance j to 4. Array: [1, 1, 2, 2, 2, 3]
    - i = 5: nums[5] (3) != nums[j-2] (nums[2] = 2) -> Safe!
             Assign nums[j] = nums[5] -> nums[4] = 3. Advance j to 5. Array: [1, 1, 2, 2, 3, 3]
    - End of loop. Returns j = 5. Valid prefix: [1, 1, 2, 2, 3]
    ================================================================================
    */
    public static int removeDuplicatesAtMostTwice(int[] nums) {
        if (nums == null) return 0;
        if (nums.length <= 2) return nums.length;

        int j = 2;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] !=  nums[j - 2]) {
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    // Helper method to visually print the results based on returned valid length 'k'
    private static void printResult(int[] original, int[] modified, int k) {
        System.out.println("Input Array   : " + Arrays.toString(original));
        System.out.println("Returned count: k = " + k);

        // Extract the valid part of the modified array up to length k
        int[] validPart = Arrays.copyOf(modified, k);
        System.out.println("Modified Array: " + Arrays.toString(modified));
        System.out.println("Valid Prefix  : " + Arrays.toString(validPart));
        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== PART 1: REMOVE DUPLICATES (AT MOST 1 OCCURRENCE) ===\n");

        // Case 1: Simple array
        int[] case1 = {1, 1, 2};
        int[] orig1 = case1.clone();
        int k1 = removeDuplicates(case1);
        printResult(orig1, case1, k1);

        // Case 2: Standard array with multiple duplicates
        int[] case2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int[] orig2 = case2.clone();
        int k2 = removeDuplicates(case2);
        printResult(orig2, case2, k2);

        // Case 3: Edge Case - Empty array
        int[] case3 = {};
        int[] orig3 = case3.clone();
        int k3 = removeDuplicates(case3);
        printResult(orig3, case3, k3);

        // Case 4: Edge Case - Single element
        int[] case4 = {5};
        int[] orig4 = case4.clone();
        int k4 = removeDuplicates(case4);
        printResult(orig4, case4, k4);


        System.out.println("\n=== PART 2: REMOVE DUPLICATES II (AT MOST 2 OCCURRENCES) ===\n");

        // Case 5: Standard array with triple duplicates
        int[] case5 = {1, 1, 1, 2, 2, 3};
        int[] orig5 = case5.clone();
        int k5 = removeDuplicatesAtMostTwice(case5);
        printResult(orig5, case5, k5);

        // Case 6: Highly duplicated array
        int[] case6 = {0, 0, 1, 1, 1, 1, 2, 3, 3, 3};
        int[] orig6 = case6.clone();
        int k6 = removeDuplicatesAtMostTwice(case6);
        printResult(orig6, case6, k6);

        // Case 7: Edge Case - Array size <= 2
        int[] case7 = {1, 1};
        int[] orig7 = case7.clone();
        int k7 = removeDuplicatesAtMostTwice(case7);
        printResult(orig7, case7, k7);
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

## 2. Merge Sorted Array)

**Class:** `MergeSortedArray`
**Source:** [`MergeSortedArray.java`](MergeSortedArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUICK SUMMARY
Merge two pre-sorted arrays (nums1 and nums2) into one single sorted array.
The catch: You must do it in-place inside nums1 without using extra array memory.
nums1 has extra empty trailing spaces (zeros) at the end to accommodate nums2.

FULL PROBLEM STATEMENT (LeetCode 88: Merge Sorted Array)
You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers
m and n, representing the number of elements in nums1 and nums2 respectively.

Merge nums1 and nums2 into a single array sorted in non-decreasing order.

The final sorted array should not be returned by the function, but instead be stored inside the
array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements
denote the elements that should be merged, and the last n elements are set to 0 and should be ignored.
nums2 has a length of n.

OFFICIAL LEETCODE EXAMPLES:
Example 1:
Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.

Example 2:
Input: nums1 = [1], m = 1, nums2 = [], n = 0
Output: [1]

Example 3:
Input: nums1 = [0], m = 0, nums2 = [1], n = 1
Output: [1]

APPROACH OVERVIEW & COGNITIVE LOGIC
1. Data Structure Used:
   - In-place Array manipulation (Two-pointer technique). O(1) auxiliary space complexity.
   - O(m + n) Time Complexity because we iterate through both arrays exactly once.

2. The Logic Behind the Approach:
   - Standard merging from index 0 requires shifting elements down, which is highly inefficient
     and risks destroying elements we haven't checked yet.
   - Because the tail end of `nums1` is padded with dummy 0 values, we can safely build our array
     from **Right to Left** (Back to Front) without overwriting active data.
   - We compare the largest available elements at the end of both valid boundaries (`m-1` and `n-1`)
     and drop the largest element directly into the absolute end of `nums1` (`m+n-1`).

EDGE CASE SAFETY CHECK (i >= 0):
We must make sure nums1 hasn't run out of elements.
If nums1 is out of elements (i < 0) but nums2 still has elements (j >= 0),
it means all remaining elements in nums2 are smaller than everything else.
We skip the 'if' block and directly copy over nums2 elements via the 'else' block.

--- POINTER INITIALIZATION ---
--- CORE MERGING LOGIC ---
We only loop as long as there are elements left in nums2 to merge.
If nums2 runs out first, whatever remains in nums1 is already sorted and in place!
If nums1's current element is larger, place it at the back position 'k'
If nums2's current element is larger OR nums1 is exhausted, place nums2's element at 'k'
EDGE CASE A: nums1 has zero active elements (m = 0)
Explanation: Pointer 'i' starts at -1. Loop instantly skips the 'if' statement and copies nums2 directly.
EDGE CASE B: nums2 is completely empty (n = 0)
Explanation: Pointer 'j' starts at -1. The while loop condition 'j >= 0' evaluates to false immediately.
EDGE CASE C: All elements of nums2 are strictly smaller than all elements of nums1
Explanation: Pointers track backwards. nums1 elements will constantly win, causing 'i' to drain to -1.
Once 'i' becomes -1, the code defaults to the 'else' block, safely wiping out remaining slots using nums2.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete reverse-merge trace:

nums1 = [1,2,3,0,0,0], nums2 = [2,5,6]
start: i=2 (3), j=2 (6), k=5
write 6 at k=5 -> [1,2,3,0,0,6]; j=1, k=4
write 5 at k=4 -> [1,2,3,0,5,6]; j=0, k=3
write 3 at k=3 -> [1,2,3,3,5,6]; i=1, k=2
write 2 from nums2 at k=2 -> [1,2,2,3,5,6]; j=-1, stop

Writing from right to left protects the unread prefix of nums1.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| In-place Array manipulation (Two-pointer technique). O(1) auxiliary space complexity. |
| O(m + n) Time Complexity because we iterate through both arrays exactly once. |

### Exact solution code

<details>
<summary>Open `MergeSortedArray.java`</summary>

```java
package DSA.Coding.DSA; /**
 * =================================================================================================
 * QUICK SUMMARY
 * =================================================================================================
 * Merge two pre-sorted arrays (nums1 and nums2) into one single sorted array.
 * The catch: You must do it in-place inside nums1 without using extra array memory.
 * nums1 has extra empty trailing spaces (zeros) at the end to accommodate nums2.
 *
 * =================================================================================================
 * FULL PROBLEM STATEMENT (LeetCode 88: Merge Sorted Array)
 * =================================================================================================
 * You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers
 * m and n, representing the number of elements in nums1 and nums2 respectively.
 *
 * Merge nums1 and nums2 into a single array sorted in non-decreasing order.
 *
 * The final sorted array should not be returned by the function, but instead be stored inside the
 * array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements
 * denote the elements that should be merged, and the last n elements are set to 0 and should be ignored.
 * nums2 has a length of n.
 *
 * -------------------------------------------------------------------------------------------------
 * OFFICIAL LEETCODE EXAMPLES:
 * -------------------------------------------------------------------------------------------------
 * Example 1:
 * Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
 * Output: [1,2,2,3,5,6]
 * Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
 * The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.
 *
 * Example 2:
 * Input: nums1 = [1], m = 1, nums2 = [], n = 0
 * Output: [1]
 *
 * Example 3:
 * Input: nums1 = [0], m = 0, nums2 = [1], n = 1
 * Output: [1]
 * =================================================================================================
 *
 * =================================================================================================
 * APPROACH OVERVIEW & COGNITIVE LOGIC
 * =================================================================================================
 * 1. Data Structure Used:
 *    - In-place Array manipulation (Two-pointer technique). O(1) auxiliary space complexity.
 *    - O(m + n) Time Complexity because we iterate through both arrays exactly once.
 *
 * 2. The Logic Behind the Approach:
 *    - Standard merging from index 0 requires shifting elements down, which is highly inefficient
 *      and risks destroying elements we haven't checked yet.
 *    - Because the tail end of `nums1` is padded with dummy 0 values, we can safely build our array
 *      from **Right to Left** (Back to Front) without overwriting active data.
 *    - We compare the largest available elements at the end of both valid boundaries (`m-1` and `n-1`)
 *      and drop the largest element directly into the absolute end of `nums1` (`m+n-1`).
 * =================================================================================================
 */

import java.util.Arrays;

public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // --- POINTER INITIALIZATION ---
        int i = m - 1;       // Pointer tracking the last valid active element in nums1
        int j = n - 1;       // Pointer tracking the last element in nums2
        int k = m + n - 1;   // Pointer tracking where to write the next largest element at the back of nums1

        // --- CORE MERGING LOGIC ---
        // We only loop as long as there are elements left in nums2 to merge.
        // If nums2 runs out first, whatever remains in nums1 is already sorted and in place!
        while (j >= 0) {

            /*
             * EDGE CASE SAFETY CHECK (i >= 0):
             * We must make sure nums1 hasn't run out of elements.
             * If nums1 is out of elements (i < 0) but nums2 still has elements (j >= 0),
             * it means all remaining elements in nums2 are smaller than everything else.
             * We skip the 'if' block and directly copy over nums2 elements via the 'else' block.
             */
            if (i >= 0 && nums1[i] > nums2[j]) {
                // If nums1's current element is larger, place it at the back position 'k'
                nums1[k] = nums1[i];
                i--; // Move the nums1 pointer to the left
            } else {
                // If nums2's current element is larger OR nums1 is exhausted, place nums2's element at 'k'
                nums1[k] = nums2[j];
                j--; // Move the nums2 pointer to the left
            }

            k--; // Move the writing placement index one step to the left
        }
    }

    public static void main(String[] args) {
        MergeSortedArray solver = new MergeSortedArray();

        System.out.println("--- 1. MERGE SORTED ARRAY EDGE CASES ---\n");

        // EDGE CASE A: nums1 has zero active elements (m = 0)
        // Explanation: Pointer 'i' starts at -1. Loop instantly skips the 'if' statement and copies nums2 directly.
        int[] nums1_A = {0, 0, 0};
        int m_A = 0;
        int[] nums2_A = {2, 5, 6};
        int n_A = 3;

        System.out.println("Edge Case A (m=0): nums1 has only padding, nums2 has all elements.");
        System.out.println("  INPUT  -> nums1: " + Arrays.toString(nums1_A) + ", m: " + m_A + ", nums2: " + Arrays.toString(nums2_A) + ", n: " + n_A);
        solver.merge(nums1_A, m_A, nums2_A, n_A);
        System.out.println("  OUTPUT -> nums1: " + Arrays.toString(nums1_A) + "\n");

        // EDGE CASE B: nums2 is completely empty (n = 0)
        // Explanation: Pointer 'j' starts at -1. The while loop condition 'j >= 0' evaluates to false immediately.
        int[] nums1_B = {1, 3, 5};
        int m_B = 3;
        int[] nums2_B = {};
        int n_B = 0;

        System.out.println("Edge Case B (n=0): nums2 is completely empty.");
        System.out.println("  INPUT  -> nums1: " + Arrays.toString(nums1_B) + ", m: " + m_B + ", nums2: " + Arrays.toString(nums2_B) + ", n: " + n_B);
        solver.merge(nums1_B, m_B, nums2_B, n_B);
        System.out.println("  OUTPUT -> nums1: " + Arrays.toString(nums1_B) + "\n");

        // EDGE CASE C: All elements of nums2 are strictly smaller than all elements of nums1
        // Explanation: Pointers track backwards. nums1 elements will constantly win, causing 'i' to drain to -1.
        // Once 'i' becomes -1, the code defaults to the 'else' block, safely wiping out remaining slots using nums2.
        int[] nums1_C = {4, 5, 6, 0, 0, 0};
        int m_C = 3;
        int[] nums2_C = {1, 2, 3};
        int n_C = 3;

        System.out.println("Edge Case C: All elements in nums2 are smaller than elements in nums1.");
        System.out.println("  INPUT  -> nums1: " + Arrays.toString(nums1_C) + ", m: " + m_C + ", nums2: " + Arrays.toString(nums2_C) + ", n: " + n_C);
        solver.merge(nums1_C, m_C, nums2_C, n_C);
        System.out.println("Result C: " + Arrays.toString(nums1_C) + "\n");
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

## 3. Remove Element)

**Class:** `RemoveElement`
**Source:** [`RemoveElement.java`](RemoveElement.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUICK SUMMARY
Given an array and a target value 'val', remove all instances of 'val' from the array in-place.
Shift all the valid remaining elements to the front of the array and return the count of
these valid elements. The elements beyond this count do not matter.

FULL PROBLEM STATEMENT (LeetCode 27: Remove Element)
Given an integer array nums and an integer val, remove all occurrences of val in nums in-place.
The order of the elements may be changed. Then return the number of elements in nums which are
not equal to val.

Consider the number of elements in nums which are not equal to val be k, to get accepted,
you need to do the following things:
1. Change the array nums such that the first k elements of nums contain the elements which are
   not equal to val. The remaining elements of nums are not important as well as the size of nums.
2. Return k.

OFFICIAL LEETCODE EXAMPLES:
Example 1:
Input: nums = [3,2,2,3], val = 3
Output: 2, nums = [2,2,_,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 2.

Example 2:
Input: nums = [0,1,2,2,3,0,4,2], val = 2
Output: 5, nums = [0,1,4,0,3,_,_,_]

APPROACH OVERVIEW & COGNITIVE LOGIC
1. Data Structure Used:
   - Two-pointer approach on a single Array. O(1) space complexity, O(N) time complexity.

2. The Logic Behind the Approach:
   - We keep a slow-moving tracking pointer (`index`) initialized at 0. This pointer acts as the
     "write head". It explicitly points to the slot where the next valid element belongs.
   - We use a fast pointer (`i`) inside a loop to inspect every element from index 0 to the end.
   - If the fast pointer `nums[i]` finds an element that matches `val`, we ignore it completely.
   - If it finds a valid element (`nums[i] != val`), we copy it forward into `nums[index]` and
     increment `index` so it's ready for the next valid item.

--- POINTER INITIALIZATION ---
'index' acts as the write-pointer. It stores the position where the next valid element
should go. At the end of the loop, it perfectly represents the total count of valid elements.
--- CORE SCANNING LOGIC ---
Fast pointer 'i' sweeps across the entire physical array layout.
CRITICAL CHECK: We only take action if the element is NOT the target value we want to destroy.
Copy the valid element forward to the current available write index slot.
Advance the write pointer forward by one slot.
Note: If nums[i] == val, the code skips the block, effectively dropping/ignoring the element.
Return the final value of index, which acts as the logical length 'k' of the cleaned array.
EDGE CASE A: The array is entirely empty
Explanation: The for-loop boundary evaluation `i < nums.length` returns false right away.
The algorithm skips the loop execution completely and returns the original index value: 0.
EDGE CASE B: Every single element in the array matches 'val'
Explanation: The statement `nums[i] != val` evaluates to false on every cycle.
The code block inside the condition never runs; index stays fixed at 0.
EDGE CASE C: No elements in the array match 'val'
Explanation: The statement `nums[i] != val` evaluates to true on every single item.
Elements are rewritten to their own original locations, and the returned k matches the full length.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "write head"

index : 0 1 2 3 4 5 6 7 8 9
value : w r i t e _ h e a d
```

#### Actual state trace from the source

```text
Concrete read/write trace:

nums = [3,2,2,3], val = 3
| read i | value | action | write prefix |
|---:|---:|---|---|
| 0 | 3 | skip target | [] |
| 1 | 2 | write nums[0]=2 | [2] |
| 2 | 2 | write nums[1]=2 | [2,2] |
| 3 | 3 | skip target | [2,2] |

Return k=2; only the first two positions are meaningful.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Two-pointer approach on a single Array. O(1) space complexity, O(N) time complexity. |

### Exact solution code

<details>
<summary>Open `RemoveElement.java`</summary>

```java
package DSA.Coding.DSA; /**
 * =================================================================================================
 * QUICK SUMMARY
 * =================================================================================================
 * Given an array and a target value 'val', remove all instances of 'val' from the array in-place.
 * Shift all the valid remaining elements to the front of the array and return the count of
 * these valid elements. The elements beyond this count do not matter.
 *
 * =================================================================================================
 * FULL PROBLEM STATEMENT (LeetCode 27: Remove Element)
 * =================================================================================================
 * Given an integer array nums and an integer val, remove all occurrences of val in nums in-place.
 * The order of the elements may be changed. Then return the number of elements in nums which are
 * not equal to val.
 *
 * Consider the number of elements in nums which are not equal to val be k, to get accepted,
 * you need to do the following things:
 * 1. Change the array nums such that the first k elements of nums contain the elements which are
 *    not equal to val. The remaining elements of nums are not important as well as the size of nums.
 * 2. Return k.
 *
 * -------------------------------------------------------------------------------------------------
 * OFFICIAL LEETCODE EXAMPLES:
 * -------------------------------------------------------------------------------------------------
 * Example 1:
 * Input: nums = [3,2,2,3], val = 3
 * Output: 2, nums = [2,2,_,_]
 * Explanation: Your function should return k = 2, with the first two elements of nums being 2.
 *
 * Example 2:
 * Input: nums = [0,1,2,2,3,0,4,2], val = 2
 * Output: 5, nums = [0,1,4,0,3,_,_,_]
 * =================================================================================================
 *
 * =================================================================================================
 * APPROACH OVERVIEW & COGNITIVE LOGIC
 * =================================================================================================
 * 1. Data Structure Used:
 *    - Two-pointer approach on a single Array. O(1) space complexity, O(N) time complexity.
 *
 * 2. The Logic Behind the Approach:
 *    - We keep a slow-moving tracking pointer (`index`) initialized at 0. This pointer acts as the
 *      "write head". It explicitly points to the slot where the next valid element belongs.
 *    - We use a fast pointer (`i`) inside a loop to inspect every element from index 0 to the end.
 *    - If the fast pointer `nums[i]` finds an element that matches `val`, we ignore it completely.
 *    - If it finds a valid element (`nums[i] != val`), we copy it forward into `nums[index]` and
 *      increment `index` so it's ready for the next valid item.
 * =================================================================================================
 */

import java.util.Arrays;

public class RemoveElement {

    public int removeElement(int[] nums, int val) {
        // --- POINTER INITIALIZATION ---
        // 'index' acts as the write-pointer. It stores the position where the next valid element
        // should go. At the end of the loop, it perfectly represents the total count of valid elements.
        int index = 0;

        // --- CORE SCANNING LOGIC ---
        // Fast pointer 'i' sweeps across the entire physical array layout.
        for (int i = 0; i < nums.length; i++) {

            // CRITICAL CHECK: We only take action if the element is NOT the target value we want to destroy.
            if (nums[i] != val) {

                // Copy the valid element forward to the current available write index slot.
                nums[index] = nums[i];

                // Advance the write pointer forward by one slot.
                index++;
            }
            // Note: If nums[i] == val, the code skips the block, effectively dropping/ignoring the element.
        }

        // Return the final value of index, which acts as the logical length 'k' of the cleaned array.
        return index;
    }

    public static void main(String[] args) {
        RemoveElement solver = new RemoveElement();

        System.out.println("--- 2. REMOVE ELEMENT EDGE CASES ---\n");

        // EDGE CASE A: The array is entirely empty
        // Explanation: The for-loop boundary evaluation `i < nums.length` returns false right away.
        // The algorithm skips the loop execution completely and returns the original index value: 0.
        int[] nums_A = {};
        int val_A = 5;

        System.out.println("Edge Case A: Array is completely empty.");
        System.out.println("  INPUT  -> nums: " + Arrays.toString(nums_A) + ", val: " + val_A);
        int k_A = solver.removeElement(nums_A, val_A);
        System.out.println("  OUTPUT -> k: " + k_A + ", Array state: " + Arrays.toString(nums_A) + "\n");

        // EDGE CASE B: Every single element in the array matches 'val'
        // Explanation: The statement `nums[i] != val` evaluates to false on every cycle.
        // The code block inside the condition never runs; index stays fixed at 0.
        int[] nums_B = {2, 2, 2, 2};
        int val_B = 2;

        System.out.println("Edge Case B: Array contains ONLY the target value.");
        System.out.println("  INPUT  -> nums: " + Arrays.toString(nums_B) + ", val: " + val_B);
        int k_B = solver.removeElement(nums_B, val_B);
        System.out.println("  OUTPUT -> k: " + k_B + ", Array state: " + Arrays.toString(nums_B) + "\n");

        // EDGE CASE C: No elements in the array match 'val'
        // Explanation: The statement `nums[i] != val` evaluates to true on every single item.
        // Elements are rewritten to their own original locations, and the returned k matches the full length.
        int[] nums_C = {1, 2, 3, 4};
        int val_C = 9;

        System.out.println("Edge Case C: The target value does not exist in the array.");
        System.out.println("  INPUT  -> nums: " + Arrays.toString(nums_C) + ", val: " + val_C);
        int k_C = solver.removeElement(nums_C, val_C);
        System.out.println("  OUTPUT -> k: " + k_C + ", Array state: " + Arrays.toString(nums_C) + "\n");
        System.out.println("  \n");


        int[] nums_D = {0,1,2,2,3,0,4,2};
        int val_D = 2;
        int k_D = solver.removeElement(nums_D, val_D);
        System.out.println("  OUTPUT -> k: " + k_D+ ", Array state: " + Arrays.toString(nums_D) + "\n");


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
