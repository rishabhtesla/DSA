# Coding Practice: Visual Problem Guide

This directory contains **17 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Child directory guides

- [Agoda API / OA Problems](Agoda/README.md)
- [DSA Practice](DSA/README.md)
- [DSA Basic: LeetCode Practice](DSABasic/README.md)
- [HackerRank Problems](Hackerrank/README.md)
- [Java Streams Practice](streams/README.md)
- [Java Concurrency Practice](thread/README.md)

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Given a list of strings, write a Java 8 Stream program to sort the elements in | [`AlphabeticalSort.java`](AlphabeticalSort.java) | Array, string, or simulation |
| 2 | Given an integer array 'nums' sorted in non-decreasing order, remove the | [`ArrayDuplicateRemover.java`](ArrayDuplicateRemover.java) | Array, string, or simulation |
| 3 | for an input sequence, report the frequency of every value. | [`DuplicateCount.java`](DuplicateCount.java) | Array, string, or simulation |
| 4 | Element Remover | [`ElementRemover.java`](ElementRemover.java) | Array, string, or simulation |
| 5 | Even Odd Threads | [`EvenOddThreads.java`](EvenOddThreads.java) | Array, string, or simulation |
| 6 | return the distinct repeated values. Examples | [`FindDuplicates.java`](FindDuplicates.java) | Array, string, or simulation |
| 7 | identify each distinct name that appears at least twice. | [`FindDuplicatesEfficient.java`](FindDuplicatesEfficient.java) | Array, string, or simulation |
| 8 | find the earliest repeated character. Examples | [`FirstRepeatedCharacter.java`](FirstRepeatedCharacter.java) | Array, string, or simulation |
| 9 | MAJORITY ELEMENT (n/2) | [`MajorityElementFinder.java`](MajorityElementFinder.java) | Array, string, or simulation |
| 10 | Move Negatives | [`MoveNegatives.java`](MoveNegatives.java) | Array, string, or simulation |
| 11 | Move Negatives Functional | [`MoveNegativesFunctional.scala`](MoveNegativesFunctional.scala) | Array, string, or simulation |
| 12 | Move Negatives Imperative | [`MoveNegativesImperative.scala`](MoveNegativesImperative.scala) | Array, string, or simulation |
| 13 | does the algorithm need to preserve the order of equal | [`SegregateZerosAndOnes.java`](SegregateZerosAndOnes.java) | Array, string, or simulation |
| 14 | Separate Even Odd | [`SeparateEvenOdd.java`](SeparateEvenOdd.java) | Array, string, or simulation |
| 15 | Separate Even Odd Scala | [`SeparateEvenOddScala.scala`](SeparateEvenOddScala.scala) | Array, string, or simulation |
| 16 | Sort Map Values | [`SortMapValues.java`](SortMapValues.java) | Array, string, or simulation |
| 17 | Ultimate Array Merger | [`UltimateArrayMerger.java`](UltimateArrayMerger.java) | Array, string, or simulation |

---

## 1. Given a list of strings, write a Java 8 Stream program to sort the elements in

**Class:** `AlphabeticalSort`
**Source:** [`AlphabeticalSort.java`](AlphabeticalSort.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Input list of string elements from the video [00:00:10]
====================================================================================
APPROACH 1: Using Standard .sorted() Natural Order (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, write a Java 8 Stream program to sort the elements in
natural alphabetical order [00:00:10].

STRATEGY:
By invoking the standard parameterless `.sorted()` method, the stream sorts the strings
in their natural case-sensitive Lexicographical/ASCII order [00:00:53].
====================================================================================
Output: [Addidas, H&M, MAC, Puma, Zudio] [00:00:10]
====================================================================================
APPROACH 2: Case-Insensitive Alphabetical Sorting (Robust Alternative)

PROBLEM STATEMENT:
Same as above, but robust against variations in upper/lowercase mixes. If names like
"adidas" started with a lowercase 'a', case-sensitive natural sort would push it to the
end because lowercase ASCII values are higher than uppercase values.

STRATEGY:
Inject a custom case-insensitive comparator (`String.CASE_INSENSITIVE_ORDER`) into the
`.sorted(...)` step to achieve a pure user-friendly alphabetical sort.
====================================================================================
Output: [Addidas, H&M, mac, Puma, zudio]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "adidas"

index : 0 1 2 3 4 5
value : a d i d a s
```

#### Actual state trace from the source

```text
Concrete sort trace:

input = [Zudio, Puma, Addidas, MAC, H&M]
case-sensitive sorted comparison -> [Addidas, H&M, MAC, Puma, Zudio]

mixed-case input = [zudio, Puma, Addidas, mac, H&M]
case-insensitive comparison -> [Addidas, H&M, mac, Puma, zudio]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `AlphabeticalSort.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AlphabeticalSort {
    public static void main(String[] args) {
        // Input list of string elements from the video [00:00:10]
        List<String> str = Arrays.asList("Zudio", "Puma", "Addidas", "MAC", "H&M");

        // ====================================================================================
        // APPROACH 1: Using Standard .sorted() Natural Order (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, write a Java 8 Stream program to sort the elements in
        // natural alphabetical order [00:00:10].
        //
        // STRATEGY:
        // By invoking the standard parameterless `.sorted()` method, the stream sorts the strings
        // in their natural case-sensitive Lexicographical/ASCII order [00:00:53].
        // ====================================================================================

        List<String> approach1Result = str.stream()
                .sorted() // Default natural sorting arrangement pattern [00:00:53]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Natural Sorted Order):");
        System.out.println(approach1Result);
        // Output: [Addidas, H&M, MAC, Puma, Zudio] [00:00:10]


        // ====================================================================================
        // APPROACH 2: Case-Insensitive Alphabetical Sorting (Robust Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but robust against variations in upper/lowercase mixes. If names like
        // "adidas" started with a lowercase 'a', case-sensitive natural sort would push it to the
        // end because lowercase ASCII values are higher than uppercase values.
        //
        // STRATEGY:
        // Inject a custom case-insensitive comparator (`String.CASE_INSENSITIVE_ORDER`) into the
        // `.sorted(...)` step to achieve a pure user-friendly alphabetical sort.
        // ====================================================================================

        List<String> mixedCaseList = Arrays.asList("zudio", "Puma", "Addidas", "mac", "H&M");

        List<String> approach2Result = mixedCaseList.stream()
                .sorted(String.CASE_INSENSITIVE_ORDER) // Custom case-insensitive comparison
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Case-Insensitive Sort):");
        System.out.println(approach2Result);
        // Output: [Addidas, H&M, mac, Puma, zudio]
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

## 2. Given an integer array 'nums' sorted in non-decreasing order, remove the

**Class:** `ArrayDuplicateRemover`
**Source:** [`ArrayDuplicateRemover.java`](ArrayDuplicateRemover.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
FILE NAME: ArrayDuplicateRemover.java
* ============================================================================
PART 1: REMOVE DUPLICATES FROM SORTED ARRAY (MAX 1 OCCURRENCE)
PROBLEM STATEMENT:
Given an integer array 'nums' sorted in non-decreasing order, remove the
duplicates IN-PLACE such that each unique element appears only ONCE.
Return the number of unique elements (k).
* LOGIC EXPLANATION (Two-Pointer):
Since the array is sorted, duplicates are always next to each other.
- 'i' (Scanner Pointer) travels across the array.
- 'index' (Write Pointer) marks where the next unique element should be placed.
- Action: If nums[i] is different from the last unique element we saved
(nums[index - 1]), it means we found a new unique number. We write it down.

PART 2: REMOVE DUPLICATES FROM SORTED ARRAY II (MAX 2 OCCURRENCES)
PROBLEM STATEMENT:
Given an integer array 'nums' sorted in non-decreasing order, remove some
duplicates IN-PLACE such that each unique element appears AT MOST TWICE.
Return the number of valid elements (k).
* LOGIC EXPLANATION (Generalized Two-Pointer):
We can allow an element to be copied if it doesn't match the element
TWO positions behind our write pointer (nums[index - 2]).
- The first two elements (indices 0 and 1) are always allowed to stay because
an element cannot appear more than twice if we haven't even filled two slots.
- For any element beyond that, we check: Is nums[i] != nums[index - 2]?
If it's different, it's safe to keep.

Compare the current scanned element (nums[i]) with the
last unique element we locked in (nums[index - 1]).

Look back two positions from where we are about to write (nums[index - 2]).
If the scanned element (nums[i]) is different, it means we haven't
exceeded our quota of 2 allowed duplicates for this number yet.

DETAILED STEP-BY-STEP EXAMPLE TRACING (PART 1)
Array: [1, 1, 2]
* [Initialization]: index = 1 (Since index 0 is already unique)
* - i = 1 (nums[1] = 1): nums[1] == nums[index - 1] (nums[0] which is 1).
It's a duplicate! Skip it. index remains 1.
* - i = 2 (nums[2] = 2): nums[2] != nums[index - 1] (nums[0] which is 1).
New unique found! Copy nums[2] to nums[index] -> nums[1] becomes 2.
Increment index to 2. Array is now: [1, 2, 2]
* [End of Loop]: index is 2. Unique section is [1, 2].
* ====================================================================
DETAILED STEP-BY-STEP EXAMPLE TRACING (PART 2)
Array: [1, 1, 1, 2]
* [Initialization]: index = 2 (First two positions are granted unconditionally)
* - i = 2 (nums[2] = 1): Check if nums[2] != nums[index - 2] (nums[0] which is 1).
Since 1 == 1, it means we already have 2 copies of '1' locked in. Skip it!
index remains 2.
* - i = 3 (nums[3] = 2): Check if nums[3] != nums[index - 2] (nums[0] which is 1).
Since 2 != 1, this is valid to write!
Copy nums[3] to nums[index] -> nums[2] becomes 2.
Increment index to 3. Array is now: [1, 1, 2, 2]
* [End of Loop]: index is 3. Valid modified section is [1, 1, 2].

--- PART 1: Max 1 Occurrence Allowed ---
The first element is always unique, so we start writing at index 1
--- PART 2: Max 2 Occurrences Allowed ---
The first two slots can be filled unconditionally
==========================================
TEST CASE FOR PART 1 (Unique Elements)
==========================================
==========================================
TEST CASE FOR PART 2 (Max 2 of Each Allowed)
==========================================
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DETAILED STEP-BY-STEP EXAMPLE TRACING (PART 1)
Array: [1, 1, 2]
* [Initialization]: index = 1 (Since index 0 is already unique)
* - i = 1 (nums[1] = 1): nums[1] == nums[index - 1] (nums[0] which is 1).
It's a duplicate! Skip it. index remains 1.
* - i = 2 (nums[2] = 2): nums[2] != nums[index - 1] (nums[0] which is 1).
New unique found! Copy nums[2] to nums[index] -> nums[1] becomes 2.
Increment index to 2. Array is now: [1, 2, 2]
* [End of Loop]: index is 2. Unique section is [1, 2].
* ====================================================================
DETAILED STEP-BY-STEP EXAMPLE TRACING (PART 2)
Array: [1, 1, 1, 2]
* [Initialization]: index = 2 (First two positions are granted unconditionally)
* - i = 2 (nums[2] = 1): Check if nums[2] != nums[index - 2] (nums[0] which is 1).
Since 1 == 1, it means we already have 2 copies of '1' locked in. Skip it!
index remains 2.
* - i = 3 (nums[3] = 2): Check if nums[3] != nums[index - 2] (nums[0] which is 1).
Since 2 != 1, this is valid to write!
Copy nums[3] to nums[index] -> nums[2] becomes 2.
Increment index to 3. Array is now: [1, 1, 2, 2]
* [End of Loop]: index is 3. Valid modified section is [1, 1, 2].

--- PART 1: Max 1 Occurrence Allowed ---
The first element is always unique, so we start writing at index 1
--- PART 2: Max 2 Occurrences Allowed ---
The first two slots can be filled unconditionally
TEST CASE FOR PART 1 (Unique Elements)
TEST CASE FOR PART 2 (Max 2 of Each Allowed)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ArrayDuplicateRemover.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;

/**
 * ============================================================================
 * FILE NAME: ArrayDuplicateRemover.java
 * ============================================================================
 * * ============================================================================
 * PART 1: REMOVE DUPLICATES FROM SORTED ARRAY (MAX 1 OCCURRENCE)
 * ============================================================================
 * PROBLEM STATEMENT:
 * Given an integer array 'nums' sorted in non-decreasing order, remove the
 * duplicates IN-PLACE such that each unique element appears only ONCE.
 * Return the number of unique elements (k).
 * * LOGIC EXPLANATION (Two-Pointer):
 * Since the array is sorted, duplicates are always next to each other.
 * - 'i' (Scanner Pointer) travels across the array.
 * - 'index' (Write Pointer) marks where the next unique element should be placed.
 * - Action: If nums[i] is different from the last unique element we saved
 * (nums[index - 1]), it means we found a new unique number. We write it down.
 */

/**
 * ============================================================================
 * PART 2: REMOVE DUPLICATES FROM SORTED ARRAY II (MAX 2 OCCURRENCES)
 * ============================================================================
 * PROBLEM STATEMENT:
 * Given an integer array 'nums' sorted in non-decreasing order, remove some
 * duplicates IN-PLACE such that each unique element appears AT MOST TWICE.
 * Return the number of valid elements (k).
 * * LOGIC EXPLANATION (Generalized Two-Pointer):
 * We can allow an element to be copied if it doesn't match the element
 * TWO positions behind our write pointer (nums[index - 2]).
 * - The first two elements (indices 0 and 1) are always allowed to stay because
 * an element cannot appear more than twice if we haven't even filled two slots.
 * - For any element beyond that, we check: Is nums[i] != nums[index - 2]?
 * If it's different, it's safe to keep.
 */
public class ArrayDuplicateRemover {

    // --- PART 1: Max 1 Occurrence Allowed ---
    public int removeDuplicatesPart1(int[] nums) {
        if (nums.length == 0) return 0;

        // The first element is always unique, so we start writing at index 1
        int index = 1;

        for (int i = 1; i < nums.length; i++) {
            /* * Compare the current scanned element (nums[i]) with the
             * last unique element we locked in (nums[index - 1]).
             */
            if (nums[i] != nums[index - 1]) {
                nums[index] = nums[i]; // Store the new unique element
                index++;               // Move write pointer forward
            }
        }
        return index; // Return total unique elements
    }

    // --- PART 2: Max 2 Occurrences Allowed ---
    public int removeDuplicatesPart2(int[] nums) {
        if (nums.length <= 2) return nums.length;

        // The first two slots can be filled unconditionally
        int index = 2;

        for (int i = 2; i < nums.length; i++) {
            /* * Look back two positions from where we are about to write (nums[index - 2]).
             * If the scanned element (nums[i]) is different, it means we haven't
             * exceeded our quota of 2 allowed duplicates for this number yet.
             */
            if (nums[i] != nums[index - 2]) {
                nums[index] = nums[i]; // Store the valid element
                index++;               // Move write pointer forward
            }
        }
        return index; // Return total valid elements
    }

    public static void main(String[] args) {
        ArrayDuplicateRemover remover = new ArrayDuplicateRemover();

        /*
         * ====================================================================
         * DETAILED STEP-BY-STEP EXAMPLE TRACING (PART 1)
         * ====================================================================
         * Array: [1, 1, 2]
         * * [Initialization]: index = 1 (Since index 0 is already unique)
         * * - i = 1 (nums[1] = 1): nums[1] == nums[index - 1] (nums[0] which is 1).
         * It's a duplicate! Skip it. index remains 1.
         * * - i = 2 (nums[2] = 2): nums[2] != nums[index - 1] (nums[0] which is 1).
         * New unique found! Copy nums[2] to nums[index] -> nums[1] becomes 2.
         * Increment index to 2. Array is now: [1, 2, 2]
         * * [End of Loop]: index is 2. Unique section is [1, 2].
         * ====================================================================
         * * ====================================================================
         * DETAILED STEP-BY-STEP EXAMPLE TRACING (PART 2)
         * ====================================================================
         * Array: [1, 1, 1, 2]
         * * [Initialization]: index = 2 (First two positions are granted unconditionally)
         * * - i = 2 (nums[2] = 1): Check if nums[2] != nums[index - 2] (nums[0] which is 1).
         * Since 1 == 1, it means we already have 2 copies of '1' locked in. Skip it!
         * index remains 2.
         * * - i = 3 (nums[3] = 2): Check if nums[3] != nums[index - 2] (nums[0] which is 1).
         * Since 2 != 1, this is valid to write!
         * Copy nums[3] to nums[index] -> nums[2] becomes 2.
         * Increment index to 3. Array is now: [1, 1, 2, 2]
         * * [End of Loop]: index is 3. Valid modified section is [1, 1, 2].
         * ====================================================================
         */

        // ==========================================
        // TEST CASE FOR PART 1 (Unique Elements)
        // ==========================================
        int[] nums1 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        System.out.println("--- PART 1: Max 1 Duplicate Allowed ---");
        System.out.println("Original Array: " + Arrays.toString(nums1));

        int k1 = remover.removeDuplicatesPart1(nums1);

        System.out.println("Returned Length (k): " + k1);
        System.out.println("Modified Section: " + Arrays.toString(Arrays.copyOfRange(nums1, 0, k1)));
        System.out.println("Full Memory State: " + Arrays.toString(nums1));

        System.out.println("\n--------------------------------------------------\n");

        // ==========================================
        // TEST CASE FOR PART 2 (Max 2 of Each Allowed)
        // ==========================================
        int[] nums2 = {1, 1, 1, 2, 2, 3};
        System.out.println("--- PART 2: Max 2 Duplicates Allowed ---");
        System.out.println("Original Array: " + Arrays.toString(nums2));

        int k2 = remover.removeDuplicatesPart2(nums2);

        System.out.println("Returned Length (k): " + k2);
        System.out.println("Modified Section: " + Arrays.toString(Arrays.copyOfRange(nums2, 0, k2)));
        System.out.println("Full Memory State: " + Arrays.toString(nums2));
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

## 3. for an input sequence, report the frequency of every value.

**Class:** `DuplicateCount`
**Source:** [`DuplicateCount.java`](DuplicateCount.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Counts occurrences of each value in a list.

<p>Problem: for an input sequence, report the frequency of every value.
Examples: {@code [1,2,1,3,2] -> {1=2,2=2,3=1}} and
{@code [7,7,7] -> {7=3}}. Comparing every pair is O(n^2); a frequency map
performs one pass in expected O(n) time and O(n) space.</p>

<p>The map is exact for the processed prefix: each value increments its
existing count or creates a count of one. In the main data, the second 20
changes its count from one to two and the third changes it to three.
Critical questions: should zero-frequency values appear, and does output
ordering matter?</p>

Group by element and count occurrences
Output: {10=2, 20=3}
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete frequency-map trace:

input = [10, 20, 30, 20, 40, 10, 20, 50]
| item | count map after item | duplicate output |
|---:|---|---|
| 10 | {10=1} | {} |
| 20 | {10=1,20=1} | {} |
| 30 | {10=1,20=1,30=1} | {} |
| 20 | {10=1,20=2,30=1} | {20=2} |
| 40 | {10=1,20=2,30=1,40=1} | {20=2} |
| 10 | {10=2,20=2,30=1,40=1} | {10=2,20=2} |
| 20 | {10=2,20=3,30=1,40=1} | {10=2,20=3} |

The final filter keeps only entries whose count is greater than one.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `DuplicateCount.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Counts occurrences of each value in a list.
 *
 * <p>Problem: for an input sequence, report the frequency of every value.
 * Examples: {@code [1,2,1,3,2] -> {1=2,2=2,3=1}} and
 * {@code [7,7,7] -> {7=3}}. Comparing every pair is O(n^2); a frequency map
 * performs one pass in expected O(n) time and O(n) space.</p>
 *
 * <p>The map is exact for the processed prefix: each value increments its
 * existing count or creates a count of one. In the main data, the second 20
 * changes its count from one to two and the third changes it to three.
 * Critical questions: should zero-frequency values appear, and does output
 * ordering matter?</p>
 */
public class DuplicateCount {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 20, 40, 10, 20, 50);

        // Group by element and count occurrences
        Map<Integer, Long> duplicateCountMap = numbers.stream()
                .collect(Collectors.groupingBy(num -> num, Collectors.counting())) // Returns Map<Integer, Long>
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1) // Keep only elements that appear > 1 time
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println("Duplicates and their counts: " + duplicateCountMap);
        // Output: {10=2, 20=3}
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

## 4. Element Remover

**Class:** `ElementRemover`
**Source:** [`ElementRemover.java`](ElementRemover.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
FILE NAME: ElementRemover.java
1. PROBLEM STATEMENT
Given an integer array 'nums' and an integer 'val', remove all occurrences
of 'val' in 'nums' IN-PLACE. The order of the elements may be changed.
Then, return the number of elements in 'nums' which are not equal to 'val'.
* Requirements:
- O(1) Extra Space: Do not allocate extra memory for another array.
- Return Value (k): The first 'k' elements of the modified array must hold
the correct numbers. Whatever is left beyond index 'k' does not matter.
* ============================================================================
2. LOGIC & APPROACH EXPLANATION
We use a "Two-Pointer" approach to shift valid elements forward:
* Pointer 1: 'i' (The Scanner) -> Iterates through every element from 0 to N.
Pointer 2: 'index' (The Writer) -> Keeps track of where the next kept element goes.
* Action:
- If nums[i] matches 'val': It's a target element. Skip it.
- If nums[i] does NOT match 'val': Copy it down to nums[index] and increment 'index'.

IF-ELSE EXPLANATION:
Is the current element (nums[i]) a keeper?
* YES (nums[i] != val):
Copy the element from the scanner pointer 'i' over to the
writer pointer 'index'. Then increment 'index' to point
to the next empty slot.
* NO (nums[i] == val):
Do nothing. 'index' stands still. This bad element will
eventually get overwritten when 'i' finds the next valid number.

DETAILED STEP-BY-STEP EXAMPLE TRACING
Array: [3, 2, 2, 3], val = 3
* [Initialization]: index = 0
* - i = 0 (nums[0] = 3): nums[0] == val (3). Match found! Skip it.
index remains 0.
* - i = 1 (nums[1] = 2): nums[1] != val (3). Keeper found!
Copy nums[1] to nums[index] -> nums[0] becomes 2.
increment index to 1. Array is now: [2, 2, 2, 3]
* - i = 2 (nums[2] = 2): nums[2] != val (3). Keeper found!
Copy nums[2] to nums[index] -> nums[1] becomes 2.
increment index to 2. Array is now: [2, 2, 2, 3]
* - i = 3 (nums[3] = 3): nums[3] == val (3). Match found! Skip it.
index remains 2.
* [End of Loop]: index is 2. Valid block is nums[0] to nums[1] -> [2, 2]

'index' tracks where to write the next valid element.
It also keeps an active count of the valid elements found.
Loop 'i' scans the array from left to right
'index' now naturally represents the total count of valid elements.
Execute the solution
Slice the array to view only the validated section up to length 'k'
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Two-Pointer"

index :  0  1  2  3  4  5  6  7  8  9 10
value : T w o - P o i n t e r
```

#### Actual state trace from the source

```text
DETAILED STEP-BY-STEP EXAMPLE TRACING
Array: [3, 2, 2, 3], val = 3
* [Initialization]: index = 0
* - i = 0 (nums[0] = 3): nums[0] == val (3). Match found! Skip it.
index remains 0.
* - i = 1 (nums[1] = 2): nums[1] != val (3). Keeper found!
Copy nums[1] to nums[index] -> nums[0] becomes 2.
increment index to 1. Array is now: [2, 2, 2, 3]
* - i = 2 (nums[2] = 2): nums[2] != val (3). Keeper found!
Copy nums[2] to nums[index] -> nums[1] becomes 2.
increment index to 2. Array is now: [2, 2, 2, 3]
* - i = 3 (nums[3] = 3): nums[3] == val (3). Match found! Skip it.
index remains 2.
* [End of Loop]: index is 2. Valid block is nums[0] to nums[1] -> [2, 2]

'index' tracks where to write the next valid element.
It also keeps an active count of the valid elements found.
Loop 'i' scans the array from left to right
'index' now naturally represents the total count of valid elements.
Execute the solution
Slice the array to view only the validated section up to length 'k'
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| O(1) Extra Space: Do not allocate extra memory for another array. |

### Exact solution code

<details>
<summary>Open `ElementRemover.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;

/**
 * ============================================================================
 * FILE NAME: ElementRemover.java
 * ============================================================================
 * 1. PROBLEM STATEMENT
 * ============================================================================
 * Given an integer array 'nums' and an integer 'val', remove all occurrences
 * of 'val' in 'nums' IN-PLACE. The order of the elements may be changed.
 * Then, return the number of elements in 'nums' which are not equal to 'val'.
 * * Requirements:
 * - O(1) Extra Space: Do not allocate extra memory for another array.
 * - Return Value (k): The first 'k' elements of the modified array must hold
 * the correct numbers. Whatever is left beyond index 'k' does not matter.
 * * ============================================================================
 * 2. LOGIC & APPROACH EXPLANATION
 * ============================================================================
 * We use a "Two-Pointer" approach to shift valid elements forward:
 * * Pointer 1: 'i' (The Scanner) -> Iterates through every element from 0 to N.
 * Pointer 2: 'index' (The Writer) -> Keeps track of where the next kept element goes.
 * * Action:
 * - If nums[i] matches 'val': It's a target element. Skip it.
 * - If nums[i] does NOT match 'val': Copy it down to nums[index] and increment 'index'.
 */
public class ElementRemover {

    public int removeElement(int[] nums, int val) {
        // 'index' tracks where to write the next valid element.
        // It also keeps an active count of the valid elements found.
        int index = 0;

        // Loop 'i' scans the array from left to right
        for (int i = 0; i < nums.length; i++) {

            /*
             * IF-ELSE EXPLANATION:
             * Is the current element (nums[i]) a keeper?
             * * YES (nums[i] != val):
             * Copy the element from the scanner pointer 'i' over to the
             * writer pointer 'index'. Then increment 'index' to point
             * to the next empty slot.
             * * NO (nums[i] == val):
             * Do nothing. 'index' stands still. This bad element will
             * eventually get overwritten when 'i' finds the next valid number.
             */
            if (nums[i] != val) {
                nums[index] = nums[i];
                index++;
            }
        }

        // 'index' now naturally represents the total count of valid elements.
        return index;
    }

    public static void main(String[] args) {
        ElementRemover solution = new ElementRemover();

        /*
         * ====================================================================
         * DETAILED STEP-BY-STEP EXAMPLE TRACING
         * ====================================================================
         * Array: [3, 2, 2, 3], val = 3
         * * [Initialization]: index = 0
         * * - i = 0 (nums[0] = 3): nums[0] == val (3). Match found! Skip it.
         * index remains 0.
         * * - i = 1 (nums[1] = 2): nums[1] != val (3). Keeper found!
         * Copy nums[1] to nums[index] -> nums[0] becomes 2.
         * increment index to 1. Array is now: [2, 2, 2, 3]
         * * - i = 2 (nums[2] = 2): nums[2] != val (3). Keeper found!
         * Copy nums[2] to nums[index] -> nums[1] becomes 2.
         * increment index to 2. Array is now: [2, 2, 2, 3]
         * * - i = 3 (nums[3] = 3): nums[3] == val (3). Match found! Skip it.
         * index remains 2.
         * * [End of Loop]: index is 2. Valid block is nums[0] to nums[1] -> [2, 2]
         * ====================================================================
         */
        int[] nums = {3, 2, 2, 3};
        int val = 3;

        System.out.println("Original Array: " + Arrays.toString(nums));
        System.out.println("Value to remove: " + val);

        // Execute the solution
        int k = solution.removeElement(nums, val);

        System.out.println("\n--- Execution Results ---");
        System.out.println("Returned Length (k): " + k);

        // Slice the array to view only the validated section up to length 'k'
        System.out.println("Valid Elements (First " + k + " slots): "
                           + Arrays.toString(Arrays.copyOfRange(nums, 0, k)));

        System.out.println("Full Array State in Memory: " + Arrays.toString(nums));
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

## 5. Even Odd Threads

**Class:** `EvenOddThreads`
**Source:** [`EvenOddThreads.java`](EvenOddThreads.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
The maximum number up to which we want to print
Starting counter
Shared lock object used for synchronization between the two threads
Thread 1: Responsible for printing ODD numbers
Synchronize on the shared lock object to ensure exclusive access
If the counter is currently EVEN, this thread must wait
because it is the turn of the even thread.
Releases the lock and suspends this thread until notified
Double-check condition to prevent printing past MAX_NUMBER
if the counter was incremented right before waking up
Notify the Even thread that it can now wake up and check the condition
Thread 2: Responsible for printing EVEN numbers
Synchronize on the same shared lock object
If the counter is currently ODD, this thread must wait
because it is the turn of the odd thread.
Releases the lock and suspends this thread until notified
Double-check condition before printing
Notify the Odd thread that it can now wake up and check the condition
Start both threads execution
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete synchronized-turn trace:

| counter | owner | action | next counter |
|---:|---|---|---:|
| 1 | Odd-Thread | print 1, notify even | 2 |
| 2 | Even-Thread | print 2, notify odd | 3 |
| 3 | Odd-Thread | print 3, notify even | 4 |
| 4 | Even-Thread | print 4, notify odd | 5 |
| 5 | Odd-Thread | print 5, notify even | 6 |
| ... | ... | alternate while counter <= 10 | ... |
| 10 | Even-Thread | print 10, loop ends | 11 |

When a thread sees the other parity, it waits and releases the shared lock. notify() wakes the other turn.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `EvenOddThreads.java`</summary>

```java
package DSA.Coding;

public class EvenOddThreads {

    // The maximum number up to which we want to print
    private static final int MAX_NUMBER = 10;

    // Starting counter
    private static int counter = 1;

    // Shared lock object used for synchronization between the two threads
    private static final Object lock = new Object();

    public static void main(String[] args) {

        // Thread 1: Responsible for printing ODD numbers
        Thread oddThread = new Thread(() -> {
            while (counter <= MAX_NUMBER) {
                // Synchronize on the shared lock object to ensure exclusive access
                synchronized (lock) {

                    // If the counter is currently EVEN, this thread must wait
                    // because it is the turn of the even thread.
                    while (counter % 2 == 0) {
                        try {
                            // Releases the lock and suspends this thread until notified
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }

                    // Double-check condition to prevent printing past MAX_NUMBER
                    // if the counter was incremented right before waking up
                    if (counter <= MAX_NUMBER) {
                        System.out.println(Thread.currentThread().getName() + ": " + counter);
                        counter++; // Move to the next number (which will be Even)
                    }

                    // Notify the Even thread that it can now wake up and check the condition
                    lock.notify();
                }
            }
        }, "Odd-Thread");

        // Thread 2: Responsible for printing EVEN numbers
        Thread evenThread = new Thread(() -> {
            while (counter <= MAX_NUMBER) {
                // Synchronize on the same shared lock object
                synchronized (lock) {

                    // If the counter is currently ODD, this thread must wait
                    // because it is the turn of the odd thread.
                    while (counter % 2 != 0) {
                        try {
                            // Releases the lock and suspends this thread until notified
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }

                    // Double-check condition before printing
                    if (counter <= MAX_NUMBER) {
                        System.out.println(Thread.currentThread().getName() + ": " + counter);
                        counter++; // Move to the next number (which will be Odd)
                    }

                    // Notify the Odd thread that it can now wake up and check the condition
                    lock.notify();
                }
            }
        }, "Even-Thread");

        // Start both threads execution
        oddThread.start();
        evenThread.start();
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

## 6. return the distinct repeated values. Examples

**Class:** `FindDuplicates`
**Source:** [`FindDuplicates.java`](FindDuplicates.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Finds values that occur more than once in a list.

<p>Problem: return the distinct repeated values. Examples:
{@code [1,2,3,2] -> [2]}; {@code [4,4,5,4] -> [4]}.
Rechecking the entire list for every element is O(n^2); the existing
frequency-based stream is straightforward but also repeats work, while a
single map/set scan is expected O(n) time and O(n) space.</p>

<p>Dry run for the main list: 1, 2, and 3 are eventually seen again, while
4, 5, 6, and 7 are seen once. The invariant is that membership/frequency
checks describe the entire processed prefix. Ask whether duplicates should
be emitted once and whether their first-seen order must be retained.</p>

Filter elements that appear more than once
Output: [2, 3]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
<p>Dry run for the main list: 1, 2, and 3 are eventually seen again, while
4, 5, 6, and 7 are seen once. The invariant is that membership/frequency
checks describe the entire processed prefix. Ask whether duplicates should
be emitted once and whether their first-seen order must be retained.</p>

Filter elements that appear more than once
Output: [2, 3]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FindDuplicates.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Finds values that occur more than once in a list.
 *
 * <p>Problem: return the distinct repeated values. Examples:
 * {@code [1,2,3,2] -> [2]}; {@code [4,4,5,4] -> [4]}.
 * Rechecking the entire list for every element is O(n^2); the existing
 * frequency-based stream is straightforward but also repeats work, while a
 * single map/set scan is expected O(n) time and O(n) space.</p>
 *
 * <p>Dry run for the main list: 1, 2, and 3 are eventually seen again, while
 * 4, 5, 6, and 7 are seen once. The invariant is that membership/frequency
 * checks describe the entire processed prefix. Ask whether duplicates should
 * be emitted once and whether their first-seen order must be retained.</p>
 */
public class FindDuplicates {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 2, 3, 6, 7, 3);

        // Filter elements that appear more than once
        Set<Integer> duplicates = numbers.stream()
                .filter(num -> Collections.frequency(numbers, num) > 1)
                .collect(Collectors.toSet());

        System.out.println("Duplicate elements: " + duplicates);
        // Output: [2, 3]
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

## 7. identify each distinct name that appears at least twice.

**Class:** `FindDuplicatesEfficient`
**Source:** [`FindDuplicatesEfficient.java`](FindDuplicatesEfficient.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Finds repeated strings with a set of already-seen values.

<p>Problem: identify each distinct name that appears at least twice.
Examples: {@code [Java,Scala,Java] -> [Java]} and
{@code [A,B,C] -> []}. A nested comparison is O(n^2); inserting into a
hash set is expected O(n) time and O(n) space.</p>

<p>When {@code seen.add(value)} is false, the value has appeared earlier and
is a duplicate. For the main input, Java and Scala are each inserted once
and then recognized on their second occurrence. The invariant is that
{@code seen} contains every distinct processed value. Consider whether the
input order or duplicate output order is part of the contract.</p>

If seen.add(name) returns false, it means it's a duplicate.
!seen.add(name) turns that false into true, letting it pass through the filter.
Output: [Java, Scala]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete seen-set trace:

| item | seen before | seen.add(item) | duplicate output |
|---|---|---|---|
| Java | {} | true | {} |
| Scala | {Java} | true | {} |
| Python | {Java,Scala} | true | {} |
| Java | {Java,Scala,Python} | false | {Java} |
| C++ | ... | true | {Java} |
| Scala | ... | false | {Java,Scala} |

The set stores exactly the distinct prefix already processed.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FindDuplicatesEfficient.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Finds repeated strings with a set of already-seen values.
 *
 * <p>Problem: identify each distinct name that appears at least twice.
 * Examples: {@code [Java,Scala,Java] -> [Java]} and
 * {@code [A,B,C] -> []}. A nested comparison is O(n^2); inserting into a
 * hash set is expected O(n) time and O(n) space.</p>
 *
 * <p>When {@code seen.add(value)} is false, the value has appeared earlier and
 * is a duplicate. For the main input, Java and Scala are each inserted once
 * and then recognized on their second occurrence. The invariant is that
 * {@code seen} contains every distinct processed value. Consider whether the
 * input order or duplicate output order is part of the contract.</p>
 */
public class FindDuplicatesEfficient {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", "Scala", "Python", "Java", "C++", "Scala");

        Set<String> seen = new HashSet<>();

        // If seen.add(name) returns false, it means it's a duplicate.
        // !seen.add(name) turns that false into true, letting it pass through the filter.
        Set<String> duplicates = names.stream()
                .filter(name -> !seen.add(name))
                .collect(Collectors.toSet());

        System.out.println("Duplicate names: " + duplicates);
        // Output: [Java, Scala]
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

## 8. find the earliest repeated character. Examples

**Class:** `FirstRepeatedCharacter`
**Source:** [`FirstRepeatedCharacter.java`](FirstRepeatedCharacter.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Reports the first character that repeats while scanning a string.

<p>Problem: find the earliest repeated character. Examples:
{@code "swiss" -> 's'} and {@code "abcd" -> no repeated character}.
Comparing every pair costs O(n^2); a set scan uses expected O(n) time and
O(n) extra space.</p>

<p>The set contains exactly the characters in the prefix already scanned.
The first failed insertion is therefore the earliest repeat. Dry run for
{@code "swiss"}: s, w, and i are new; the second s is already present, so
it is reported. Critical questions: are case and whitespace significant,
and what sentinel represents “not found”?</p>

Java 8 Approach 1: Stream + LinkedHashMap
Maps characters to their frequency count while preserving string order.

Java 8 Approach 2: Stream + Filter via HashSet
Highly efficient Java 8 pipeline that exits early as soon as a duplicate is hit.

Pre-Java 8 Approach 3: Classic HashSet Lookup
Time Complexity: O(n) | Space Complexity: O(n)
Traverses the string linearly. If a character is already in the set, it's our first duplicate.

Pre-Java 8 Approach 4: Nested Loops (Brute Force)
Time Complexity: O(n²) | Space Complexity: O(1)
Scans forward from every character to check if it appears again.

Approach 1: Using IntStream and LinkedHashMap (Keeps entry order)
Approach 2: Using Stream and a Set filter (More efficient Stream approach)
Approach 3: Classic HashSet (Fastest & most intuitive)
Approach 4: Nested Loops (No extra memory, but slower O(n²) time)
=========================================================================
SECTION 1: JAVA 8 APPROACHES
=========================================================================
=========================================================================
SECTION 2: PRE-JAVA 8 APPROACHES
=========================================================================
If the character cannot be added, it means it already exists in the set
Outer loop tracks the candidate character
Inner loop scans ahead to see if 'current' appears again
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "swiss"

index : 0 1 2 3 4
value : s w i s s
```

#### Actual state trace from the source

```text
The first failed insertion is therefore the earliest repeat. Dry run for
{@code "swiss"}: s, w, and i are new; the second s is already present, so
it is reported. Critical questions: are case and whitespace significant,
and what sentinel represents “not found”?</p>

Java 8 Approach 1: Stream + LinkedHashMap
Maps characters to their frequency count while preserving string order.

Java 8 Approach 2: Stream + Filter via HashSet
Highly efficient Java 8 pipeline that exits early as soon as a duplicate is hit.

Pre-Java 8 Approach 3: Classic HashSet Lookup
Time Complexity: O(n) | Space Complexity: O(n)
Traverses the string linearly. If a character is already in the set, it's our first duplicate.

Pre-Java 8 Approach 4: Nested Loops (Brute Force)
Time Complexity: O(n²) | Space Complexity: O(1)
Scans forward from every character to check if it appears again.

Approach 1: Using IntStream and LinkedHashMap (Keeps entry order)
Approach 2: Using Stream and a Set filter (More efficient Stream approach)
Approach 3: Classic HashSet (Fastest & most intuitive)
Approach 4: Nested Loops (No extra memory, but slower O(n²) time)
SECTION 1: JAVA 8 APPROACHES
SECTION 2: PRE-JAVA 8 APPROACHES
If the character cannot be added, it means it already exists in the set
Outer loop tracks the candidate character
Inner loop scans ahead to see if 'current' appears again
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(n) \| Space Complexity: O(n) |
| Time Complexity: O(n²) \| Space Complexity: O(1) |

### Exact solution code

<details>
<summary>Open `FirstRepeatedCharacter.java`</summary>

```java
package DSA.Coding;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Reports the first character that repeats while scanning a string.
 *
 * <p>Problem: find the earliest repeated character. Examples:
 * {@code "swiss" -> 's'} and {@code "abcd" -> no repeated character}.
 * Comparing every pair costs O(n^2); a set scan uses expected O(n) time and
 * O(n) extra space.</p>
 *
 * <p>The set contains exactly the characters in the prefix already scanned.
 * The first failed insertion is therefore the earliest repeat. Dry run for
 * {@code "swiss"}: s, w, and i are new; the second s is already present, so
 * it is reported. Critical questions: are case and whitespace significant,
 * and what sentinel represents “not found”?</p>
 */
public class FirstRepeatedCharacter {

    public static void main(String[] args) {
        String input = "swiss";
        System.out.println("Input String: \"" + input + "\"\n");

        System.out.println("====== JAVA 8 APPROACHES ======");
        // Approach 1: Using IntStream and LinkedHashMap (Keeps entry order)
        Character j8Result = findFirstRepeatedJava8(input);
        System.out.println("1. Stream + Frequency Map: " + (j8Result != null ? "'" + j8Result + "'" : "None"));

        // Approach 2: Using Stream and a Set filter (More efficient Stream approach)
        Character j8SetResult = findFirstRepeatedJava8Set(input);
        System.out.println("2. Stream + HashSet Filter: " + (j8SetResult != null ? "'" + j8SetResult + "'" : "None"));


        System.out.println("\n====== PRE-JAVA 8 APPROACHES ======");
        // Approach 3: Classic HashSet (Fastest & most intuitive)
        Character classicResult = findFirstRepeatedClassic(input);
        System.out.println("3. Classic HashSet Lookup: " + (classicResult != null ? "'" + classicResult + "'" : "None"));

        // Approach 4: Nested Loops (No extra memory, but slower O(n²) time)
        Character loopResult = findFirstRepeatedLoops(input);
        System.out.println("4. Classic Nested Loops  : " + (loopResult != null ? "'" + loopResult + "'" : "None"));
    }

    // =========================================================================
    // SECTION 1: JAVA 8 APPROACHES
    // =========================================================================

    /**
     * Java 8 Approach 1: Stream + LinkedHashMap
     * Maps characters to their frequency count while preserving string order.
     */
    public static Character findFirstRepeatedJava8(String str) {
        if (str == null || str.isEmpty()) return null;

        return str.chars() // Returns an IntStream of character codes
                .mapToObj(c -> (char) c) // Converts int to Character object
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new, // Crucial: Keeps the characters in their original sequence
                        Collectors.counting()
                )) // Resulting Map: {s=3, w=1, i=1}
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1) // Keeps only repeated items
                .map(Map.Entry::getKey)
                .findFirst() // Returns the very first one that matched the filter
                .orElse(null);
    }

    /**
     * Java 8 Approach 2: Stream + Filter via HashSet
     * Highly efficient Java 8 pipeline that exits early as soon as a duplicate is hit.
     */
    public static Character findFirstRepeatedJava8Set(String str) {
        if (str == null || str.isEmpty()) return null;

        Set<Character> seen = new HashSet<>();

        return str.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !seen.add(c)) // If seen.add returns false, ! makes it true (found duplicate)
                .findFirst() // Short-circuits immediately on the first match
                .orElse(null);
    }

    // =========================================================================
    // SECTION 2: PRE-JAVA 8 APPROACHES
    // =========================================================================

    /**
     * Pre-Java 8 Approach 3: Classic HashSet Lookup
     * Time Complexity: O(n) | Space Complexity: O(n)
     * Traverses the string linearly. If a character is already in the set, it's our first duplicate.
     */
    public static Character findFirstRepeatedClassic(String str) {
        if (str == null || str.isEmpty()) return null;

        Set<Character> seen = new HashSet<Character>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // If the character cannot be added, it means it already exists in the set
            if (!seen.add(ch)) {
                return ch; // Found our first duplicate! Exit early.
            }
        }
        return null; // No repeated characters found
    }

    /**
     * Pre-Java 8 Approach 4: Nested Loops (Brute Force)
     * Time Complexity: O(n²) | Space Complexity: O(1)
     * Scans forward from every character to check if it appears again.
     */
    public static Character findFirstRepeatedLoops(String str) {
        if (str == null || str.isEmpty()) return null;

        // Outer loop tracks the candidate character
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);

            // Inner loop scans ahead to see if 'current' appears again
            for (int j = i + 1; j < str.length(); j++) {
                if (current == str.charAt(j)) {
                    return current; // Found it
                }
            }
        }
        return null;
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

## 9. MAJORITY ELEMENT (n/2)

**Class:** `MajorityElementFinder`
**Source:** [`MajorityElementFinder.java`](MajorityElementFinder.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
FILE NAME: MajorityElementFinder.java
* ============================================================================
PROBLEM STATEMENT: MAJORITY ELEMENT (n/2)
Given an array 'nums' of size 'n', return the majority element.
The majority element is the element that appears MORE THAN ⌊n / 2⌋ times.
* You may assume that the majority element always exists in the array.
* Constraints & Requirements:
- Time Complexity: O(n) -> Must run in linear time.
- Space Complexity: O(1) -> Must use constant extra space.
* ============================================================================
LOGIC & APPROACH: BOYER-MOORE VOTING ALGORITHM
The algorithm works on a "battle of elements" or "democratic voting" logic:
1. We maintain a 'candidate' for the majority element and a 'count' of votes.
2. As we iterate through the array:
- If 'count' drops to 0, we select the current element as our new 'candidate'.
- If the current element matches our 'candidate', we increment 'count' (+1).
- If it does not match, we decrement 'count' (-1).
* Why this works:
Since the true majority element appears more than half the time, even if all
other elements band together to "vote it down", they won't have enough votes
to cancel it out completely by the time we reach the end of the array.

DETAILED STEP-BY-STEP EXAMPLE TRACING
Array: [2, 2, 1, 1, 1, 2, 2]
Size (n): 7, Majority needs to appear > 7/2 (which means >= 4 times)
* [Initialization]: candidate = 0, count = 0
* - i = 0 (val = 2): count is 0 -> candidate becomes 2.
val (2) == candidate (2) -> count becomes 1.
* - i = 1 (val = 2): val (2) == candidate (2) -> count becomes 2.
* - i = 2 (val = 1): val (1) != candidate (2) -> count drops to 1.
* - i = 3 (val = 1): val (1) != candidate (2) -> count drops to 0.
* - i = 4 (val = 1): count is 0 -> candidate switches to 1.
val (1) == candidate (1) -> count becomes 1.
* - i = 5 (val = 2): val (2) != candidate (1) -> count drops to 0.
* - i = 6 (val = 2): count is 0 -> candidate switches to 2.
val (2) == candidate (2) -> count becomes 1.
* [End of Loop]: candidate is 2. Final Output = 2.

'candidate' stores our current guess for the majority element
'count' tracks the net votes the current candidate holds
Iterate through the array to find the dominant element
If count becomes 0, the previous candidate's votes were completely
canceled out. We must pick the current element as the new candidate.
If the current element matches the candidate, it supports it (+1 vote).
Otherwise, it opposes it (-1 vote).
The problem guarantees a majority element always exists, so the
surviving candidate at the end is guaranteed to be the correct answer.
Execute the algorithm
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "battle of elements"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17
value : b a t t l e _ o f _ e l e m e n t s
```

#### Actual state trace from the source

```text
DETAILED STEP-BY-STEP EXAMPLE TRACING
Array: [2, 2, 1, 1, 1, 2, 2]
Size (n): 7, Majority needs to appear > 7/2 (which means >= 4 times)
* [Initialization]: candidate = 0, count = 0
* - i = 0 (val = 2): count is 0 -> candidate becomes 2.
val (2) == candidate (2) -> count becomes 1.
* - i = 1 (val = 2): val (2) == candidate (2) -> count becomes 2.
* - i = 2 (val = 1): val (1) != candidate (2) -> count drops to 1.
* - i = 3 (val = 1): val (1) != candidate (2) -> count drops to 0.
* - i = 4 (val = 1): count is 0 -> candidate switches to 1.
val (1) == candidate (1) -> count becomes 1.
* - i = 5 (val = 2): val (2) != candidate (1) -> count drops to 0.
* - i = 6 (val = 2): count is 0 -> candidate switches to 2.
val (2) == candidate (2) -> count becomes 1.
* [End of Loop]: candidate is 2. Final Output = 2.

'candidate' stores our current guess for the majority element
'count' tracks the net votes the current candidate holds
Iterate through the array to find the dominant element
If count becomes 0, the previous candidate's votes were completely
canceled out. We must pick the current element as the new candidate.
If the current element matches the candidate, it supports it (+1 vote).
Otherwise, it opposes it (-1 vote).
The problem guarantees a majority element always exists, so the
surviving candidate at the end is guaranteed to be the correct answer.
Execute the algorithm
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(n) -> Must run in linear time. |
| Space Complexity: O(1) -> Must use constant extra space. |

### Exact solution code

<details>
<summary>Open `MajorityElementFinder.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;

/**
 * ============================================================================
 * FILE NAME: MajorityElementFinder.java
 * ============================================================================
 * * ============================================================================
 * PROBLEM STATEMENT: MAJORITY ELEMENT (n/2)
 * ============================================================================
 * Given an array 'nums' of size 'n', return the majority element.
 * The majority element is the element that appears MORE THAN ⌊n / 2⌋ times.
 * * You may assume that the majority element always exists in the array.
 * * Constraints & Requirements:
 * - Time Complexity: O(n) -> Must run in linear time.
 * - Space Complexity: O(1) -> Must use constant extra space.
 * * ============================================================================
 * LOGIC & APPROACH: BOYER-MOORE VOTING ALGORITHM
 * ============================================================================
 * The algorithm works on a "battle of elements" or "democratic voting" logic:
 * 1. We maintain a 'candidate' for the majority element and a 'count' of votes.
 * 2. As we iterate through the array:
 * - If 'count' drops to 0, we select the current element as our new 'candidate'.
 * - If the current element matches our 'candidate', we increment 'count' (+1).
 * - If it does not match, we decrement 'count' (-1).
 * * Why this works:
 * Since the true majority element appears more than half the time, even if all
 * other elements band together to "vote it down", they won't have enough votes
 * to cancel it out completely by the time we reach the end of the array.
 */
public class MajorityElementFinder {

    public int majorityElement(int[] nums) {
        // 'candidate' stores our current guess for the majority element
        int candidate = 0;

        // 'count' tracks the net votes the current candidate holds
        int count = 0;

        // Iterate through the array to find the dominant element
        for (int i = 0; i < nums.length; i++) {

            // If count becomes 0, the previous candidate's votes were completely
            // canceled out. We must pick the current element as the new candidate.
            if (count == 0) {
                candidate = nums[i];
            }

            // If the current element matches the candidate, it supports it (+1 vote).
            // Otherwise, it opposes it (-1 vote).
            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // The problem guarantees a majority element always exists, so the
        // surviving candidate at the end is guaranteed to be the correct answer.
        return candidate;
    }

    public static void main(String[] args) {
        MajorityElementFinder finder = new MajorityElementFinder();

        /*
         * ====================================================================
         * DETAILED STEP-BY-STEP EXAMPLE TRACING
         * ====================================================================
         * Array: [2, 2, 1, 1, 1, 2, 2]
         * Size (n): 7, Majority needs to appear > 7/2 (which means >= 4 times)
         * * [Initialization]: candidate = 0, count = 0
         * * - i = 0 (val = 2): count is 0 -> candidate becomes 2.
         * val (2) == candidate (2) -> count becomes 1.
         * * - i = 1 (val = 2): val (2) == candidate (2) -> count becomes 2.
         * * - i = 2 (val = 1): val (1) != candidate (2) -> count drops to 1.
         * * - i = 3 (val = 1): val (1) != candidate (2) -> count drops to 0.
         * * - i = 4 (val = 1): count is 0 -> candidate switches to 1.
         * val (1) == candidate (1) -> count becomes 1.
         * * - i = 5 (val = 2): val (2) != candidate (1) -> count drops to 0.
         * * - i = 6 (val = 2): count is 0 -> candidate switches to 2.
         * val (2) == candidate (2) -> count becomes 1.
         * * [End of Loop]: candidate is 2. Final Output = 2.
         * ====================================================================
         */
        int[] nums = {2, 2, 1, 1, 1, 2, 2};

        System.out.println("--- Boyer-Moore Voting Algorithm ---");
        System.out.println("Input Array: " + Arrays.toString(nums));

        // Execute the algorithm
        int result = finder.majorityElement(nums);

        System.out.println("Calculated Majority Element: " + result);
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

## 10. Move Negatives

**Class:** `MoveNegatives`
**Source:** [`MoveNegatives.java`](MoveNegatives.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Partitions an integer array so negative values precede non-negative values.

<p>Examples: {@code [-1,2,-3,4] -> [-1,-3,2,4]} (order within partitions
is not guaranteed) and {@code [1,3] -> [1,3]}. A stable copy/filter needs
O(n) extra space; scanning from both ends partitions in O(n) time and O(1)
extra space.</p>

<p>The left/right invariant is that values already outside the active range
are in their required partition. When the left value is non-negative and
the right value is negative, swap them; otherwise advance the pointer whose
side is already correct. In the main input, the first positive is swapped
with a later negative, then the active range shrinks. Ask whether stability
is required.</p>

Condition 1: Left and Right both negative
Condition 2: Left positive and Right negative (Swap needed)
Condition 3: Left and Right both positive
Condition 4: Left negative and Right positive (Already correct)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete two-pointer trace:

| step | left value | right value | action | array after action |
|---:|---:|---:|---|---|
| 0 | -12 | -6 | both negative -> left++ | [-12,11,-13,-5,6,-7,5,-3,-6] |
| 1 | 11 | -6 | swap; move both | [-12,-6,-13,-5,6,-7,5,-3,11] |
| 2 | -13 | -3 | both negative -> left++ | unchanged |
| 3 | -5 | -3 | both negative -> left++ | unchanged |
| 4 | 6 | -3 | swap; move both | [-12,-6,-13,-5,-3,-7,5,6,11] |
| 5 | -7 | 5 | left side already correct -> cross | stop |

All positions outside the active range are already in the required partition.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MoveNegatives.java`</summary>

```java
package DSA.Coding;

/**
 * Partitions an integer array so negative values precede non-negative values.
 *
 * <p>Examples: {@code [-1,2,-3,4] -> [-1,-3,2,4]} (order within partitions
 * is not guaranteed) and {@code [1,3] -> [1,3]}. A stable copy/filter needs
 * O(n) extra space; scanning from both ends partitions in O(n) time and O(1)
 * extra space.</p>
 *
 * <p>The left/right invariant is that values already outside the active range
 * are in their required partition. When the left value is non-negative and
 * the right value is negative, swap them; otherwise advance the pointer whose
 * side is already correct. In the main input, the first positive is swapped
 * with a later negative, then the active range shrinks. Ask whether stability
 * is required.</p>
 */
public class MoveNegatives {
    public static void separateNegativeAndPositive(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            // Condition 1: Left and Right both negative
            if (arr[left] < 0 && arr[right] < 0) {
                left++;
            }
            // Condition 2: Left positive and Right negative (Swap needed)
            else if (arr[left] >= 0 && arr[right] < 0) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            // Condition 3: Left and Right both positive
            else if (arr[left] >= 0 && arr[right] >= 0) {
                right--;
            }
            // Condition 4: Left negative and Right positive (Already correct)
            else {
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {-12, 11, -13, -5, 6, -7, 5, -3, -6};
        separateNegativeAndPositive(arr);

        System.out.println("Rearranged Array (Negatives first):");
        for (int val : arr) {
            System.out.print(val + " ");
        }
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

## 11. Move Negatives Functional

**Class:** `MoveNegativesFunctional`
**Source:** [`MoveNegativesFunctional.scala`](MoveNegativesFunctional.scala)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
partition takes a lambda function (condition).
It returns a pair of lists: (those that match the condition, those that don't)
Here, '_' represents each element in the list.
We combine the two lists using the ':::' operator, which concatenates two lists
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete partition trace:

input     = [-12, 11, -13, -5, 6, -7, 5, -3, -6]
partition = negatives [-12, -13, -5, -7, -3, -6]
            positives [11, 6, 5]
combine   = negatives ::: positives
output    = [-12, -13, -5, -7, -3, -6, 11, 6, 5]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MoveNegativesFunctional.scala`</summary>

```scala
package DSA.Coding

object MoveNegativesFunctional {
  def main(args: Array[String]): Unit = {
    val list = List(-12, 11, -13, -5, 6, -7, 5, -3, -6)

    // partition takes a lambda function (condition).
    // It returns a pair of lists: (those that match the condition, those that don't)
    // Here, '_' represents each element in the list.
    val (negatives, positives) = list.partition(_ < 0)

    // We combine the two lists using the ':::' operator, which concatenates two lists
    val rearrangedList = negatives ::: positives

    println("Functional Approach Result:")
    println(rearrangedList)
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

## 12. Move Negatives Imperative

**Class:** `MoveNegativesImperative`
**Source:** [`MoveNegativesImperative.scala`](MoveNegativesImperative.scala)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
A while loop works identically to Java
arr(index) is how Scala accesses array elements (using parentheses, not square brackets)
Swapping elements manually
mkString converts the array into a readable string separated by a space
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete two-pointer trace:

| step | left value | right value | action | array after action |
|---:|---:|---:|---|---|
| 0 | -12 | -6 | both negative -> left++ | [-12, 11, -13, -5, 6, -7, 5, -3, -6] |
| 1 | 11 | -6 | swap; left++, right-- | [-12, -6, -13, -5, 6, -7, 5, -3, 11] |
| 2 | -13 | -3 | both negative -> left++ | unchanged |
| 3 | -5 | -3 | both negative -> left++ | unchanged |
| 4 | 6 | -3 | swap; left++, right-- | [-12, -6, -13, -5, -3, -7, 5, 6, 11] |
| 5 | -7 | 5 | left already negative -> cross pointers | stop |

Final layout: negative values occupy the left side and non-negative values occupy the right side.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MoveNegativesImperative.scala`</summary>

```scala
package DSA.Coding

object MoveNegativesImperative {
  def separateNegativeAndPositive(arr: Array[Int]): Unit = {
    var left = 0
    var right = arr.length - 1

    // A while loop works identically to Java
    while (left <= right) {

      // arr(index) is how Scala accesses array elements (using parentheses, not square brackets)
      if (arr(left) < 0 && arr(right) < 0) {
        left += 1 // Scala does not support left++
      }
      else if (arr(left) >= 0 && arr(right) < 0) {
        // Swapping elements manually
        val temp = arr(left)
        arr(left) = arr(right)
        arr(right) = temp
        left += 1
        right -= 1
      }
      else if (arr(left) >= 0 && arr(right) >= 0) {
        right -= 1
      }
      else {
        left += 1
        right -= 1
      }
    }
  }

  def main(args: Array[String]): Unit = {
    val arr = Array(-12, 11, -13, -5, 6, -7, 5, -3, -6)
    separateNegativeAndPositive(arr)

    println("Imperative Approach Result:")
    // mkString converts the array into a readable string separated by a space
    println(arr.mkString(" "))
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

## 13. does the algorithm need to preserve the order of equal

**Class:** `SegregateZerosAndOnes`
**Source:** [`SegregateZerosAndOnes.java`](SegregateZerosAndOnes.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Rearranges a binary array so all zeroes occur before all ones.

<p>Examples: {@code [0,1,0,1] -> [0,0,1,1]} and
{@code [1,1,0] -> [0,1,1]}. Counting and rewriting is O(n) time and O(1)
extra space; the two-pointer partition used here is also O(n) time and
O(1) space.</p>

<p>Invariant: indices before {@code left} contain zeroes and indices after
{@code right} contain ones. For the main input, left skips existing zeroes,
right skips existing ones, and each remaining 1/0 pair is exchanged.
Critical question: does the algorithm need to preserve the order of equal
values (it does not)?</p>

Move left pointer forward if it points to 0
Move right pointer backward if it points to 1
Swap if left points to 1 and right points to 0
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete zero/one partition trace:

input = [0,1,0,1,1,1,0,0,1,0]
left skips zeros -> left = 1; right skips trailing zero? stop at right = 8
swap arr[1]=1 with arr[8]=0 -> [0,0,0,1,1,1,0,0,1,1]
left skips positions 1 and 2; right skips positions 9 and 8
swap arr[3]=1 with arr[7]=0 -> [0,0,0,0,1,1,0,1,1,1]
left skips index 3; right moves to index 6
swap arr[4]=1 with arr[6]=0 -> [0,0,0,0,0,1,1,1,1,1]

Result: every index before left is 0 and every index after right is 1.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SegregateZerosAndOnes.java`</summary>

```java
package DSA.Coding;

/**
 * Rearranges a binary array so all zeroes occur before all ones.
 *
 * <p>Examples: {@code [0,1,0,1] -> [0,0,1,1]} and
 * {@code [1,1,0] -> [0,1,1]}. Counting and rewriting is O(n) time and O(1)
 * extra space; the two-pointer partition used here is also O(n) time and
 * O(1) space.</p>
 *
 * <p>Invariant: indices before {@code left} contain zeroes and indices after
 * {@code right} contain ones. For the main input, left skips existing zeroes,
 * right skips existing ones, and each remaining 1/0 pair is exchanged.
 * Critical question: does the algorithm need to preserve the order of equal
 * values (it does not)?</p>
 */
public class SegregateZerosAndOnes {
    public static void segregate(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Move left pointer forward if it points to 0
            while (arr[left] == 0 && left < right) {
                left++;
            }
            // Move right pointer backward if it points to 1
            while (arr[right] == 1 && left < right) {
                right--;
            }
            // Swap if left points to 1 and right points to 0
            if (left < right) {
                arr[left] = 0;
                arr[right] = 1;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 1, 0, 0, 1, 0};
        segregate(arr);

        System.out.println("Rearranged Binary Array:");
        for (int val : arr) {
            System.out.print(val + " ");
        }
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

## 14. Separate Even Odd

**Class:** `SeparateEvenOdd`
**Source:** [`SeparateEvenOdd.java`](SeparateEvenOdd.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Partitions an integer array with even values first and odd values second.

<p>Examples: {@code [1,2,3,4] -> [4,2,3,1]} (partition order is not
guaranteed) and {@code [2,4] -> [2,4]}. A straightforward filter/copy is
O(n) time and O(n) space; the two-pointer version runs in O(n) time and
O(1) extra space.</p>

<p>At every iteration, the prefix before {@code left} is even and the
suffix after {@code right} is odd. Already-correct endpoints advance;
otherwise an odd left value and even right value are swapped. In the main
example, 45 and 8 are exchanged before the pointers continue. Ask whether
the relative order of even or odd values must be stable.</p>

Increment left index if it is even
Decrement right index if it is odd
Swap if left is odd and right is even
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete even/odd partition trace:

input = [12,34,45,9,8,90,3]
left skips 12 and 34; right skips 3 and 90
swap left=2 (45) with right=4 (8)
array = [12,34,8,9,45,90,3]
left skips 8; right skips 3; pointers cross

Result: [12,34,8,9,45,90,3] (all evens before all odds; order is not stable).
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SeparateEvenOdd.java`</summary>

```java
package DSA.Coding;

/**
 * Partitions an integer array with even values first and odd values second.
 *
 * <p>Examples: {@code [1,2,3,4] -> [4,2,3,1]} (partition order is not
 * guaranteed) and {@code [2,4] -> [2,4]}. A straightforward filter/copy is
 * O(n) time and O(n) space; the two-pointer version runs in O(n) time and
 * O(1) extra space.</p>
 *
 * <p>At every iteration, the prefix before {@code left} is even and the
 * suffix after {@code right} is odd. Already-correct endpoints advance;
 * otherwise an odd left value and even right value are swapped. In the main
 * example, 45 and 8 are exchanged before the pointers continue. Ask whether
 * the relative order of even or odd values must be stable.</p>
 */
public class SeparateEvenOdd {
    public static void segregateEvenOdd(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Increment left index if it is even
            while (arr[left] % 2 == 0 && left < right) {
                left++;
            }
            // Decrement right index if it is odd
            while (arr[right] % 2 != 0 && left < right) {
                right--;
            }
            // Swap if left is odd and right is even
            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 34, 45, 9, 8, 90, 3};
        segregateEvenOdd(arr);

        System.out.println("Rearranged Array (Evens first):");
        for (int val : arr) {
            System.out.print(val + " ");
        }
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

## 15. Separate Even Odd Scala

**Class:** `SeparateEvenOddScala`
**Source:** [`SeparateEvenOddScala.scala`](SeparateEvenOddScala.scala)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
partition splits the list:
Left side gets elements where element % 2 == 0 (Evens)
Right side gets the rest (Odds)
Concatenate evens and odds together
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete partition trace:

input  = [12, 34, 45, 9, 8, 90, 3]
evens  = [12, 34, 8, 90]
odds   = [45, 9, 3]
output = evens ::: odds = [12, 34, 8, 90, 45, 9, 3]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SeparateEvenOddScala.scala`</summary>

```scala
package DSA.Coding

object SeparateEvenOddScala {
  def main(args: Array[String]): Unit = {
    val list = List(12, 34, 45, 9, 8, 90, 3)

    // partition splits the list:
    // Left side gets elements where element % 2 == 0 (Evens)
    // Right side gets the rest (Odds)
    val (evens, odds) = list.partition(num => num % 2 == 0)

    // Concatenate evens and odds together
    val result = evens ::: odds

    println("Evens and Odds Separated:")
    println(result)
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

## 16. Sort Map Values

**Class:** `SortMapValues`
**Source:** [`SortMapValues.java`](SortMapValues.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Sample unsorted map
Java 8 Stream approach to sort by value
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete map-order trace:

input map = {clothes=120, grocery=150, transportation=70, rent=1150, miscellaneous=45}

ascending value order:
  45 miscellaneous -> 70 transportation -> 120 clothes -> 150 grocery -> 1150 rent
  {miscellaneous=45, transportation=70, clothes=120, grocery=150, rent=1150}

descending value order:
  1150 rent -> 150 grocery -> 120 clothes -> 70 transportation -> 45 miscellaneous
  {rent=1150, grocery=150, clothes=120, transportation=70, miscellaneous=45}
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SortMapValues.java`</summary>

```java
package DSA.Coding;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortMapValues {
    public static void main(String[] args) {
        // Sample unsorted map
        Map<String, Integer> budget = new HashMap<>();
        budget.put("clothes", 120);
        budget.put("grocery", 150);
        budget.put("transportation", 70);
        budget.put("rent", 1150);
        budget.put("miscellaneous", 45);

        System.out.println("Original Map: " + budget);

        // Java 8 Stream approach to sort by value
        Map<String, Integer> sortedByValue = budget.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue()) // Sorts by value ascending
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue, // Merge function (not needed here but required by syntax)
                        LinkedHashMap::new // Maintains insertion order
                ));
        Map<String, Integer> sortedByValueDesc = budget.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Collections.reverseOrder())) // Reverse order
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));

        System.out.println("Sorted Map (Descending): " + sortedByValueDesc);
        System.out.println("Sorted Map (Ascending): " + sortedByValue);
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

## 17. Ultimate Array Merger

**Class:** `UltimateArrayMerger`
**Source:** [`UltimateArrayMerger.java`](UltimateArrayMerger.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Java 8: Merges primitive int arrays using IntStream.concat.
Fast and readable, automatically optimized for primitives.

Java 8: Merges non-primitive Object arrays using Stream.concat.
Requires passing a generator function (String[]::new) to establish the output type.

Java 8 Bonus: Merges two arrays and filters out any duplicate items.
Interjects the .distinct() operator mid-stream pipeline.

Pre-Java 8: Native Memory Copy.
Fastest standard Java approach because it triggers a native hardware-level memory block copy.

Pre-Java 8: Basic Loop-based Logic.
Iterates manually through arrays, using a tracking pointer to insert values.

Pre-Java 8: Native copy implementation scaling directly to an Object array.

--- Test Data Inputs ---
1. Java 8: Primitive Merge
2. Java 8: Object Array Merge
3. Java 8: Merge and Remove Duplicates
4. Pre-Java 8: Native System.arraycopy() [Most Efficient]
5. Pre-Java 8: Manual For Loops
6. Pre-Java 8: Classic Object Array Merge
=========================================================================
SECTION 1: JAVA 8 APPROACHES
=========================================================================
=========================================================================
SECTION 2: PRE-JAVA 8 APPROACHES
=========================================================================
Copy first array to beginning of destination
Copy second array starting right where the first array ended
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete stream/copy trace:

| input | operation | output |
|---|---|---|
| [1,2,3] + [4,5,6] | concatenate | [1,2,3,4,5,6] |
| [1,2,3,4] + [3,4,5,6] | concatenate, distinct | [1,2,3,4,5,6] |
| [Java, Scala] + [Python, Go] | object-stream concatenate | [Java, Scala, Python, Go] |

The classic loop uses targetPos = 0, writes the first source, then continues writing the second source at the next free position.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `UltimateArrayMerger.java`</summary>

```java
package DSA.Coding;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class UltimateArrayMerger {

    public static void main(String[] args) {
        // --- Test Data Inputs ---
        int[] primitiveArr1 = {1, 2, 3,0,0,0};
        int[] primitiveArr2 = {4, 5, 6};
        int[] primitiveWithDupes1 = {1, 2, 3, 4};
        int[] primitiveWithDupes2 = {3, 4, 5, 6};

        String[] objectArr1 = {"Java", "Scala"};
        String[] objectArr2 = {"Python", "Go"};

        System.out.println("====== PART 1: JAVA 8 FEATURES (STREAMS API) ======");

        // 1. Java 8: Primitive Merge
        int[] j8PrimitiveResult = mergeJava8Primitive(primitiveArr1, primitiveArr2);
        System.out.println("1. Java 8 Primitive (int[]):    " + Arrays.toString(j8PrimitiveResult));

        // 2. Java 8: Object Array Merge
        String[] j8ObjectResult = mergeJava8Object(objectArr1, objectArr2);
        System.out.println("2. Java 8 Object (String[]):    " + Arrays.toString(j8ObjectResult));

        // 3. Java 8: Merge and Remove Duplicates
        int[] j8DistinctResult = mergeJava8Distinct(primitiveWithDupes1, primitiveWithDupes2);
        System.out.println("3. Java 8 Distinct (Unique):    " + Arrays.toString(j8DistinctResult));


        System.out.println("\n====== PART 2: TRADITIONAL APPROACHES (PRE-JAVA 8) ======");

        // 4. Pre-Java 8: Native System.arraycopy() [Most Efficient]
        int[] classicCopyResult = mergeClassicArrayCopy(primitiveArr1, primitiveArr2);
        System.out.println("4. Classic System.arraycopy():  " + Arrays.toString(classicCopyResult));

        // 5. Pre-Java 8: Manual For Loops
        int[] classicLoopResult = mergeClassicLoops(primitiveArr1, primitiveArr2);
        System.out.println("5. Classic Manual For Loops:    " + Arrays.toString(classicLoopResult));

        // 6. Pre-Java 8: Classic Object Array Merge
        String[] classicObjectResult = mergeClassicObject(objectArr1, objectArr2);
        System.out.println("6. Classic Object (String[]):   " + Arrays.toString(classicObjectResult));
    }

    // =========================================================================
    // SECTION 1: JAVA 8 APPROACHES
    // =========================================================================

    /**
     * Java 8: Merges primitive int arrays using IntStream.concat.
     * Fast and readable, automatically optimized for primitives.
     */
    public static int[] mergeJava8Primitive(int[] arr1, int[] arr2) {
        return IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .toArray();
    }

    /**
     * Java 8: Merges non-primitive Object arrays using Stream.concat.
     * Requires passing a generator function (String[]::new) to establish the output type.
     */
    public static String[] mergeJava8Object(String[] arr1, String[] arr2) {
        return Stream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .toArray(String[]::new);
    }

    /**
     * Java 8 Bonus: Merges two arrays and filters out any duplicate items.
     * Interjects the .distinct() operator mid-stream pipeline.
     */
    public static int[] mergeJava8Distinct(int[] arr1, int[] arr2) {
        return IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .distinct()
                .toArray();
    }

    // =========================================================================
    // SECTION 2: PRE-JAVA 8 APPROACHES
    // =========================================================================

    /**
     * Pre-Java 8: Native Memory Copy.
     * Fastest standard Java approach because it triggers a native hardware-level memory block copy.
     */
    public static int[] mergeClassicArrayCopy(int[] src1, int[] src2) {
        int[] dest = new int[src1.length + src2.length];

        // Copy first array to beginning of destination
        System.arraycopy(src1, 0, dest, 0, src1.length);
        // Copy second array starting right where the first array ended
        System.arraycopy(src2, 0, dest, src1.length, src2.length);

        return dest;
    }

    /**
     * Pre-Java 8: Basic Loop-based Logic.
     * Iterates manually through arrays, using a tracking pointer to insert values.
     */
    public static int[] mergeClassicLoops(int[] src1, int[] src2) {
        int[] dest = new int[src1.length + src2.length];
        int targetPos = 0;

        for (int i = 0; i < src1.length; i++) {
            dest[targetPos] = src1[i];
            targetPos++;
        }
        for (int i = 0; i < src2.length; i++) {
            dest[targetPos] = src2[i];
            targetPos++;
        }

        return dest;
    }

    /**
     * Pre-Java 8: Native copy implementation scaling directly to an Object array.
     */
    public static String[] mergeClassicObject(String[] src1, String[] src2) {
        String[] dest = new String[src1.length + src2.length];

        System.arraycopy(src1, 0, dest, 0, src1.length);
        System.arraycopy(src2, 0, dest, src1.length, src2.length);

        return dest;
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
