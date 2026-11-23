# Linked List Problems: Visual Problem Guide

This directory contains **13 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | LINKED LIST CYCLE (LeetCode 141) | [`P53_LinkedListCycle.java`](P53_LinkedListCycle.java) | Array, string, or simulation |
| 2 | ADD TWO NUMBERS (LeetCode 2) | [`P54_AddTwoNumbers.java`](P54_AddTwoNumbers.java) | Array, string, or simulation |
| 3 | MERGE TWO SORTED LISTS (LeetCode 21) | [`P55_MergeTwoSortedLists.java`](P55_MergeTwoSortedLists.java) | Array, string, or simulation |
| 4 | COPY LIST WITH RANDOM POINTER (LeetCode 138) | [`P56_CopyListWithRandomPointer.java`](P56_CopyListWithRandomPointer.java) | Array, string, or simulation |
| 5 | REVERSE LINKED LIST II (LeetCode 92) | [`P57_ReverseLinkedListII.java`](P57_ReverseLinkedListII.java) | Array, string, or simulation |
| 6 | REVERSE NODES IN K-GROUP (LeetCode 25) | [`P58_ReverseNodesInKGroup.java`](P58_ReverseNodesInKGroup.java) | Array, string, or simulation |
| 7 | REMOVE NTH NODE FROM END OF LIST (LeetCode 19) | [`P59_RemoveNthNodeFromEndOfList.java`](P59_RemoveNthNodeFromEndOfList.java) | Array, string, or simulation |
| 8 | DELETE NODE IN A LINKED LIST (LeetCode 237) | [`P60_DeleteNodeInLinkedList.java`](P60_DeleteNodeInLinkedList.java) | Array, string, or simulation |
| 9 | ROTATE LIST (LeetCode 61) | [`P61_RotateList.java`](P61_RotateList.java) | Array, string, or simulation |
| 10 | PARTITION LIST (LeetCode 86) | [`P62_PartitionList.java`](P62_PartitionList.java) | Dynamic programming |
| 11 | LRU CACHE (LeetCode 146) | [`P63_LRUCache.java`](P63_LRUCache.java) | Array, string, or simulation |
| 12 | PALINDROME LINKED LIST (LeetCode 234) | [`P64_PalindromeLinkedList.java`](P64_PalindromeLinkedList.java) | Array, string, or simulation |
| 13 | INTERSECTION OF TWO LINKED LISTS (LeetCode 160) | [`P65_IntersectionOfTwoLinkedLists.java`](P65_IntersectionOfTwoLinkedLists.java) | Array, string, or simulation |

---

## 1. LINKED LIST CYCLE (LeetCode 141)

**Class:** `P53_LinkedListCycle`
**Source:** [`P53_LinkedListCycle.java`](P53_LinkedListCycle.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[53 / 65] - LINKED LIST CYCLE (LeetCode 141)

PROBLEM STATEMENT:
Given `head`, the head of a linked list, determine if the linked list has a cycle in it.
Return `true` if there is a cycle, or `false` otherwise.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / HashSet Approach:
   - Use a `HashSet<ListNode>` to keep track of visited nodes. If we encounter a node
     already present in the set, a cycle exists.
   - Valid, but requires O(n) extra space.

2. Optimal Floyd's Tortoise and Hare Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** Use two pointers moving at different speeds: `slow` (advances by 1 step)
     and `fast` (advances by 2 steps).
   - If there is no cycle, `fast` or `fast.next` will naturally reach `null`.
   - If there is a cycle, the distance between `fast` and `slow` decreases by 1 node per iteration
     once inside the loop, mathematically guaranteeing that they will eventually meet without infinite looping.

COMPLEXITY:
- Time:  O(n) - Linear traversal. In the worst case, `fast` traverses the cycle at most once before meeting `slow`.
- Space: O(1) - Uses only two reference pointers (`slow` and `fast`), requiring constant auxiliary space.

EXAMPLE:
- List: `3 -> 2 -> 0 -> -4`, where `-4` points back to `2` -> `true`

VISUAL DRY RUN (for the cycle test case):
  - Initial: `slow = 3`, `fast = 3`
  - Iteration 1: `slow` moves to `2`, `fast` moves to `0`
  - Iteration 2: `slow` moves to `0`, `fast` moves to `2`
  - Iteration 3: `slow` moves to `-4`, `fast` moves to `-4`
  - Pointers meet (`slow == fast`), returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why does Floyd's algorithm guarantee a meeting point inside a cycle?
   (Because the fast pointer closes the gap by 1 node relative to the slow pointer during every single step inside the loop.)
2. What edge cases are handled upfront?
   (A `null` head or a list with only a single node (`head.next == null`) immediately returns `false` since a cycle cannot form.)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for the cycle test case):
  - Initial: `slow = 3`, `fast = 3`
  - Iteration 1: `slow` moves to `2`, `fast` moves to `0`
  - Iteration 2: `slow` moves to `0`, `fast` moves to `2`
  - Iteration 3: `slow` moves to `-4`, `fast` moves to `-4`
  - Pointers meet (`slow == fast`), returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why does Floyd's algorithm guarantee a meeting point inside a cycle?
   (Because the fast pointer closes the gap by 1 node relative to the slow pointer during every single step inside the loop.)
2. What edge cases are handled upfront?
   (A `null` head or a list with only a single node (`head.next == null`) immediately returns `false` since a cycle cannot form.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Linear traversal. In the worst case, `fast` traverses the cycle at most once before meeting `slow`. |
| Space: O(1) - Uses only two reference pointers (`slow` and `fast`), requiring constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P53_LinkedListCycle.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [53 / 65] - LINKED LIST CYCLE (LeetCode 141)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given `head`, the head of a linked list, determine if the linked list has a cycle in it.
 * Return `true` if there is a cycle, or `false` otherwise.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / HashSet Approach:
 *    - Use a `HashSet<ListNode>` to keep track of visited nodes. If we encounter a node
 *      already present in the set, a cycle exists.
 *    - Valid, but requires O(n) extra space.
 *
 * 2. Optimal Floyd's Tortoise and Hare Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Use two pointers moving at different speeds: `slow` (advances by 1 step)
 *      and `fast` (advances by 2 steps).
 *    - If there is no cycle, `fast` or `fast.next` will naturally reach `null`.
 *    - If there is a cycle, the distance between `fast` and `slow` decreases by 1 node per iteration
 *      once inside the loop, mathematically guaranteeing that they will eventually meet without infinite looping.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Linear traversal. In the worst case, `fast` traverses the cycle at most once before meeting `slow`.
 * - Space: O(1) - Uses only two reference pointers (`slow` and `fast`), requiring constant auxiliary space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `3 -> 2 -> 0 -> -4`, where `-4` points back to `2` -> `true`
 *
 * VISUAL DRY RUN (for the cycle test case):
 *   - Initial: `slow = 3`, `fast = 3`
 *   - Iteration 1: `slow` moves to `2`, `fast` moves to `0`
 *   - Iteration 2: `slow` moves to `0`, `fast` moves to `2`
 *   - Iteration 3: `slow` moves to `-4`, `fast` moves to `-4`
 *   - Pointers meet (`slow == fast`), returns `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does Floyd's algorithm guarantee a meeting point inside a cycle?
 *    (Because the fast pointer closes the gap by 1 node relative to the slow pointer during every single step inside the loop.)
 * 2. What edge cases are handled upfront?
 *    (A `null` head or a list with only a single node (`head.next == null`) immediately returns `false` since a cycle cannot form.)
 */
public class P53_LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) return false;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node0 = new ListNode(0);
        ListNode nodeNeg4 = new ListNode(-4);

        head.next = node2;
        node2.next = node0;
        node0.next = nodeNeg4;
        nodeNeg4.next = node2; // Creates cycle back to node2

        System.out.println("P53 Output: " + hasCycle(head)); // Expected: true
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

## 2. ADD TWO NUMBERS (LeetCode 2)

**Class:** `P54_AddTwoNumbers`
**Source:** [`P54_AddTwoNumbers.java`](P54_AddTwoNumbers.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[54 / 65] - ADD TWO NUMBERS (LeetCode 2)

PROBLEM STATEMENT:
You are given two non-empty linked lists representing two non-negative integers.
The digits are stored in reverse order, and each node contains a single digit.
Add the two numbers and return the sum as a linked list in reverse order.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Integer Conversion Approach:
   - Convert linked lists into numbers, add them, and convert back.
   - Fails for large inputs due to integer overflow (exceeding `long` limits).

2. Optimal Digit-by-Digit Column Addition Approach (O(max(m, n)) Time | O(max(m, n)) Space):
   - **The Core Insight:** Storing digits in *reverse order* actually simplifies addition because
     the heads represent the least significant digits (ones place), matching elementary school column addition.
   - **Step 1:** Use a `dummy` head node to cleanly handle the resulting linked list construction without special-case logic.
   - **Step 2:** Loop while `l1 != null || l2 != null || carry != 0`.
   - **Step 3:** At each step, compute `sum = carry + (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0)`.
   - **Step 4:** Extract the new node value as `sum % 10` and update the carry as `sum / 10`.

COMPLEXITY:
- Time:  O(max(m, n)) where `m` and `n` are the lengths of lists `l1` and `l2`, traversing the longer list.
- Space: O(max(m, n)) to store the newly generated output linked list nodes.

EXAMPLE:
- `l1 = 2 -> 4 -> 3` (represents 342)
- `l2 = 5 -> 6 -> 4` (represents 465)
- Result = `7 -> 0 -> 8` (represents 807)

VISUAL DRY RUN:
  - Head addition: `2 + 5 = 7`, carry = `0` -> creates node `7`.
  - Next addition: `4 + 6 = 10`, carry = `1` -> creates node `0`, carry becomes `1`.
  - Final addition: `3 + 4 + 1 = 8`, carry = `0` -> creates node `8`.
  - Returns result list starting at `dummy.next` (`7 -> 0 -> 8`).

CRITICAL THINKING CHECKPOINTS:
1. Why is storing digits in reverse order ideal for linked lists?
   (It allows us to process additions from the least significant digit to the most significant digit
   in a single linear pass from left to right, matching the natural traversal direction of singly linked lists.)
2. What edge cases are handled automatically by the loop condition `l1 != null || l2 != null || carry != 0`?
   (Lists of uneven lengths and a trailing carry after both lists have been fully traversed are seamlessly handled.)

342: (2 -> 4 -> 3)
465: (5 -> 6 -> 4)
Sum: 807 -> (7 -> 0 -> 8)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Head addition: `2 + 5 = 7`, carry = `0` -> creates node `7`.
  - Next addition: `4 + 6 = 10`, carry = `1` -> creates node `0`, carry becomes `1`.
  - Final addition: `3 + 4 + 1 = 8`, carry = `0` -> creates node `8`.
  - Returns result list starting at `dummy.next` (`7 -> 0 -> 8`).

CRITICAL THINKING CHECKPOINTS:
1. Why is storing digits in reverse order ideal for linked lists?
   (It allows us to process additions from the least significant digit to the most significant digit
   in a single linear pass from left to right, matching the natural traversal direction of singly linked lists.)
2. What edge cases are handled automatically by the loop condition `l1 != null || l2 != null || carry != 0`?
   (Lists of uneven lengths and a trailing carry after both lists have been fully traversed are seamlessly handled.)

342: (2 -> 4 -> 3)
465: (5 -> 6 -> 4)
Sum: 807 -> (7 -> 0 -> 8)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(max(m, n)) where `m` and `n` are the lengths of lists `l1` and `l2`, traversing the longer list. |
| Space: O(max(m, n)) to store the newly generated output linked list nodes. |

### Exact solution code

<details>
<summary>Open `P54_AddTwoNumbers.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [54 / 65] - ADD TWO NUMBERS (LeetCode 2)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * You are given two non-empty linked lists representing two non-negative integers.
 * The digits are stored in reverse order, and each node contains a single digit.
 * Add the two numbers and return the sum as a linked list in reverse order.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Integer Conversion Approach:
 *    - Convert linked lists into numbers, add them, and convert back.
 *    - Fails for large inputs due to integer overflow (exceeding `long` limits).
 *
 * 2. Optimal Digit-by-Digit Column Addition Approach (O(max(m, n)) Time | O(max(m, n)) Space):
 *    - **The Core Insight:** Storing digits in *reverse order* actually simplifies addition because
 *      the heads represent the least significant digits (ones place), matching elementary school column addition.
 *    - **Step 1:** Use a `dummy` head node to cleanly handle the resulting linked list construction without special-case logic.
 *    - **Step 2:** Loop while `l1 != null || l2 != null || carry != 0`.
 *    - **Step 3:** At each step, compute `sum = carry + (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0)`.
 *    - **Step 4:** Extract the new node value as `sum % 10` and update the carry as `sum / 10`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(max(m, n)) where `m` and `n` are the lengths of lists `l1` and `l2`, traversing the longer list.
 * - Space: O(max(m, n)) to store the newly generated output linked list nodes.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `l1 = 2 -> 4 -> 3` (represents 342)
 * - `l2 = 5 -> 6 -> 4` (represents 465)
 * - Result = `7 -> 0 -> 8` (represents 807)
 *
 * VISUAL DRY RUN:
 *   - Head addition: `2 + 5 = 7`, carry = `0` -> creates node `7`.
 *   - Next addition: `4 + 6 = 10`, carry = `1` -> creates node `0`, carry becomes `1`.
 *   - Final addition: `3 + 4 + 1 = 8`, carry = `0` -> creates node `8`.
 *   - Returns result list starting at `dummy.next` (`7 -> 0 -> 8`).
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is storing digits in reverse order ideal for linked lists?
 *    (It allows us to process additions from the least significant digit to the most significant digit
 *    in a single linear pass from left to right, matching the natural traversal direction of singly linked lists.)
 * 2. What edge cases are handled automatically by the loop condition `l1 != null || l2 != null || carry != 0`?
 *    (Lists of uneven lengths and a trailing carry after both lists have been fully traversed are seamlessly handled.)
 */
public class P54_AddTwoNumbers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        // 342: (2 -> 4 -> 3)
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // 465: (5 -> 6 -> 4)
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        // Sum: 807 -> (7 -> 0 -> 8)
        ListNode res = addTwoNumbers(l1, l2);
        System.out.print("P54 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 7 -> 0 -> 8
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

## 3. MERGE TWO SORTED LISTS (LeetCode 21)

**Class:** `P55_MergeTwoSortedLists`
**Source:** [`P55_MergeTwoSortedLists.java`](P55_MergeTwoSortedLists.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[55 / 65] - MERGE TWO SORTED LISTS (LeetCode 21)

PROBLEM STATEMENT:
Merge two sorted linked lists `list1` and `list2` into one sorted list by
splicing together the nodes of the first two lists. Return the head of the merged list.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Array Collection Approach:
   - Extract all values from both lists into an array or list, sort them, and rebuild a new linked list.
   - Inefficient: takes O((m+n) log(m+n)) time and O(m + n) extra space.

2. Optimal Dummy Head + Splicing Approach (O(m + n) Time | O(1) Space):
   - **The Core Insight:** We can merge the lists **in-place** by rewiring pointers without allocating new nodes.
   - **Step 1:** Use a `dummy` head pointer to eliminate special-casing and conditional logic when
     initializing the head of the new merged list.
   - **Step 2:** Compare `list1.val` and `list2.val`: attach the smaller node to `curr.next`,
     then advance that list's pointer and `curr`.
   - **Step 3:** Splice Remainder: Once one list runs out, attach the remaining non-null tail in O(1) time
     (`curr.next = (list1 != null) ? list1 : list2`).

COMPLEXITY:
- Time:  O(m + n) where `m` and `n` are the lengths of `list1` and `list2`, performing a linear traversal.
- Space: O(1) - In-place pointer manipulation modifies existing nodes without extra heap allocation.

EXAMPLE:
- `list1 = 1 -> 2 -> 4`
- `list2 = 1 -> 3 -> 4`
- Merged Result = `1 -> 1 -> 2 -> 3 -> 4 -> 4`

VISUAL DRY RUN:
  - Compare heads: `1 <= 1` -> attaches `list1`'s first node (1). `list1` advances.
  - Compare `list1` (2) and `list2` (1) -> `1 <= 2` is false -> attaches `list2`'s node (1). `list2` advances to 3.
  - Compare `list1` (2) and `list2` (3) -> attaches `list1`'s node (2). `list1` advances to 4.
  - Process continues until `list1` is exhausted; remaining tail of `list2` is spliced in instantly.

CRITICAL THINKING CHECKPOINTS:
1. Why is a dummy head node valuable in linked list construction problems?
   (It provides a stable anchor point, removing the need for `if (head == null)` checks when attaching the very first node.)
2. How does tail splicing optimize the end of the merge process?
   (Instead of stepping through the remaining list one node at a time, we attach the entire remaining sublist
   in a single pointer assignment statement (`curr.next = ...`), achieving O(1) tail attachment.)

Splice the remaining tail in O(1) time
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Compare heads: `1 <= 1` -> attaches `list1`'s first node (1). `list1` advances.
  - Compare `list1` (2) and `list2` (1) -> `1 <= 2` is false -> attaches `list2`'s node (1). `list2` advances to 3.
  - Compare `list1` (2) and `list2` (3) -> attaches `list1`'s node (2). `list1` advances to 4.
  - Process continues until `list1` is exhausted; remaining tail of `list2` is spliced in instantly.

CRITICAL THINKING CHECKPOINTS:
1. Why is a dummy head node valuable in linked list construction problems?
   (It provides a stable anchor point, removing the need for `if (head == null)` checks when attaching the very first node.)
2. How does tail splicing optimize the end of the merge process?
   (Instead of stepping through the remaining list one node at a time, we attach the entire remaining sublist
   in a single pointer assignment statement (`curr.next = ...`), achieving O(1) tail attachment.)

Splice the remaining tail in O(1) time
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m + n) where `m` and `n` are the lengths of `list1` and `list2`, performing a linear traversal. |
| Space: O(1) - In-place pointer manipulation modifies existing nodes without extra heap allocation. |

### Exact solution code

<details>
<summary>Open `P55_MergeTwoSortedLists.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [55 / 65] - MERGE TWO SORTED LISTS (LeetCode 21)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Merge two sorted linked lists `list1` and `list2` into one sorted list by
 * splicing together the nodes of the first two lists. Return the head of the merged list.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Array Collection Approach:
 *    - Extract all values from both lists into an array or list, sort them, and rebuild a new linked list.
 *    - Inefficient: takes O((m+n) log(m+n)) time and O(m + n) extra space.
 *
 * 2. Optimal Dummy Head + Splicing Approach (O(m + n) Time | O(1) Space):
 *    - **The Core Insight:** We can merge the lists **in-place** by rewiring pointers without allocating new nodes.
 *    - **Step 1:** Use a `dummy` head pointer to eliminate special-casing and conditional logic when
 *      initializing the head of the new merged list.
 *    - **Step 2:** Compare `list1.val` and `list2.val`: attach the smaller node to `curr.next`,
 *      then advance that list's pointer and `curr`.
 *    - **Step 3:** Splice Remainder: Once one list runs out, attach the remaining non-null tail in O(1) time
 *      (`curr.next = (list1 != null) ? list1 : list2`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m + n) where `m` and `n` are the lengths of `list1` and `list2`, performing a linear traversal.
 * - Space: O(1) - In-place pointer manipulation modifies existing nodes without extra heap allocation.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `list1 = 1 -> 2 -> 4`
 * - `list2 = 1 -> 3 -> 4`
 * - Merged Result = `1 -> 1 -> 2 -> 3 -> 4 -> 4`
 *
 * VISUAL DRY RUN:
 *   - Compare heads: `1 <= 1` -> attaches `list1`'s first node (1). `list1` advances.
 *   - Compare `list1` (2) and `list2` (1) -> `1 <= 2` is false -> attaches `list2`'s node (1). `list2` advances to 3.
 *   - Compare `list1` (2) and `list2` (3) -> attaches `list1`'s node (2). `list1` advances to 4.
 *   - Process continues until `list1` is exhausted; remaining tail of `list2` is spliced in instantly.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is a dummy head node valuable in linked list construction problems?
 *    (It provides a stable anchor point, removing the need for `if (head == null)` checks when attaching the very first node.)
 * 2. How does tail splicing optimize the end of the merge process?
 *    (Instead of stepping through the remaining list one node at a time, we attach the entire remaining sublist
 *    in a single pointer assignment statement (`curr.next = ...`), achieving O(1) tail attachment.)
 */
public class P55_MergeTwoSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }

        // Splice the remaining tail in O(1) time
        curr.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);

        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);

        ListNode res = mergeTwoLists(l1, l2);
        System.out.print("P55 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 1 -> 1 -> 2 -> 3 -> 4 -> 4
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

## 4. COPY LIST WITH RANDOM POINTER (LeetCode 138)

**Class:** `P56_CopyListWithRandomPointer`
**Source:** [`P56_CopyListWithRandomPointer.java`](P56_CopyListWithRandomPointer.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[56 / 65] - COPY LIST WITH RANDOM POINTER (LeetCode 138)

PROBLEM STATEMENT:
Construct a deep copy of a linked list where each node contains an additional
`random` pointer that could point to any node in the list or `null`.

INTERVIEW INTUITION & EVOLUTION:
1. Hash Map Approach (O(n) Time | O(n) Space):
   - Use a `HashMap<Node, Node>` to map each original node to its cloned counterpart.
   - Requires two passes and uses O(n) auxiliary heap space.

2. Optimal O(1) Auxiliary Space Approach via Interweaving Nodes (O(n) Time | O(1) Space):
   - **The Core Insight:** We can establish a direct spatial relationship between original nodes
     and their clones without a hash table by interweaving them together.
   - **Step 1 (Interleave):** Clone each node and insert it immediately after the original node:
     `A -> A' -> B -> B' -> C -> C'`.
   - **Step 2 (Assign Random):** Set random pointers for the cloned nodes. Because every clone is right
     after its original, the clone's random pointer can be set in O(1) via:
     `curr.next.random = (curr.random != null) ? curr.random.next : null`.
   - **Step 3 (Unweave):** Restore the original list and separate out the cloned list pointers.

COMPLEXITY:
- Time:  O(n) - Three linear passes through the linked list (interweave, assign random, unweave).
- Space: O(1) - Constant extra space as all pointer manipulations are done strictly in-place.

EXAMPLE:
- List: `7 -> 13 -> 11`, where `13.random = 7` and `11.random = 13`.
- Cloned Node 2's random value correctly evaluates to `7`.

VISUAL DRY RUN:
  - Step 1: Interleaves to `7 -> 7' -> 13 -> 13' -> 11 -> 11'`.
  - Step 2: `7'` gets `null`, `13'` gets `7'`, `11'` gets `13'`.
  - Step 3: Unweaves pointers to return independent clone list `7' -> 13' -> 11'` while restoring original list.

CRITICAL THINKING CHECKPOINTS:
1. Why does the interweaving technique eliminate the need for a Hash Map?
   (It embeds the mapping lookup directly into the linked list structure using the adjacent `.next` pointer,
   reducing space complexity from O(n) to O(1).)
2. What edge cases are handled automatically?
   (A `null` head check immediately short-circuits to return `null`, and nodes with `null` random pointers
   are safely skipped by the ternary check during Step 2.)

Step 1: Duplicate nodes and interleave them: A -> A' -> B -> B'
Step 2: Assign random pointers for cloned nodes
Step 3: Unweave the combined list back into original and copied lists
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Step 1: Interleaves to `7 -> 7' -> 13 -> 13' -> 11 -> 11'`.
  - Step 2: `7'` gets `null`, `13'` gets `7'`, `11'` gets `13'`.
  - Step 3: Unweaves pointers to return independent clone list `7' -> 13' -> 11'` while restoring original list.

CRITICAL THINKING CHECKPOINTS:
1. Why does the interweaving technique eliminate the need for a Hash Map?
   (It embeds the mapping lookup directly into the linked list structure using the adjacent `.next` pointer,
   reducing space complexity from O(n) to O(1).)
2. What edge cases are handled automatically?
   (A `null` head check immediately short-circuits to return `null`, and nodes with `null` random pointers
   are safely skipped by the ternary check during Step 2.)

Step 1: Duplicate nodes and interleave them: A -> A' -> B -> B'
Step 2: Assign random pointers for cloned nodes
Step 3: Unweave the combined list back into original and copied lists
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Three linear passes through the linked list (interweave, assign random, unweave). |
| Space: O(1) - Constant extra space as all pointer manipulations are done strictly in-place. |
| reducing space complexity from O(n) to O(1).) |

### Exact solution code

<details>
<summary>Open `P56_CopyListWithRandomPointer.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [56 / 65] - COPY LIST WITH RANDOM POINTER (LeetCode 138)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Construct a deep copy of a linked list where each node contains an additional
 * `random` pointer that could point to any node in the list or `null`.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Hash Map Approach (O(n) Time | O(n) Space):
 *    - Use a `HashMap<Node, Node>` to map each original node to its cloned counterpart.
 *    - Requires two passes and uses O(n) auxiliary heap space.
 *
 * 2. Optimal O(1) Auxiliary Space Approach via Interweaving Nodes (O(n) Time | O(1) Space):
 *    - **The Core Insight:** We can establish a direct spatial relationship between original nodes
 *      and their clones without a hash table by interweaving them together.
 *    - **Step 1 (Interleave):** Clone each node and insert it immediately after the original node:
 *      `A -> A' -> B -> B' -> C -> C'`.
 *    - **Step 2 (Assign Random):** Set random pointers for the cloned nodes. Because every clone is right
 *      after its original, the clone's random pointer can be set in O(1) via:
 *      `curr.next.random = (curr.random != null) ? curr.random.next : null`.
 *    - **Step 3 (Unweave):** Restore the original list and separate out the cloned list pointers.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Three linear passes through the linked list (interweave, assign random, unweave).
 * - Space: O(1) - Constant extra space as all pointer manipulations are done strictly in-place.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `7 -> 13 -> 11`, where `13.random = 7` and `11.random = 13`.
 * - Cloned Node 2's random value correctly evaluates to `7`.
 *
 * VISUAL DRY RUN:
 *   - Step 1: Interleaves to `7 -> 7' -> 13 -> 13' -> 11 -> 11'`.
 *   - Step 2: `7'` gets `null`, `13'` gets `7'`, `11'` gets `13'`.
 *   - Step 3: Unweaves pointers to return independent clone list `7' -> 13' -> 11'` while restoring original list.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does the interweaving technique eliminate the need for a Hash Map?
 *    (It embeds the mapping lookup directly into the linked list structure using the adjacent `.next` pointer,
 *    reducing space complexity from O(n) to O(1).)
 * 2. What edge cases are handled automatically?
 *    (A `null` head check immediately short-circuits to return `null`, and nodes with `null` random pointers
 *    are safely skipped by the ternary check during Step 2.)
 */
public class P56_CopyListWithRandomPointer {

    static class Node {
        int val;
        Node next;
        Node random;
        Node(int val) { this.val = val; }
    }

    public static Node copyRandomList(Node head) {
        if (head == null) return null;

        // Step 1: Duplicate nodes and interleave them: A -> A' -> B -> B'
        Node curr = head;
        while (curr != null) {
            Node copy = new Node(curr.val);
            copy.next = curr.next;
            curr.next = copy;
            curr = copy.next;
        }

        // Step 2: Assign random pointers for cloned nodes
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }

        // Step 3: Unweave the combined list back into original and copied lists
        curr = head;
        Node copyHead = head.next;
        Node copyCurr = copyHead;

        while (curr != null) {
            curr.next = curr.next.next;
            curr = curr.next;

            if (copyCurr.next != null) {
                copyCurr.next = copyCurr.next.next;
                copyCurr = copyCurr.next;
            }
        }

        return copyHead;
    }

    public static void main(String[] args) {
        Node n1 = new Node(7);
        Node n2 = new Node(13);
        Node n3 = new Node(11);
        n1.next = n2; n2.next = n3;
        n2.random = n1;
        n3.random = n2;

        Node cloned = copyRandomList(n1);
        System.out.println("P56 Cloned Node 1 Val: " + cloned.val);
        System.out.println("P56 Cloned Node 2 Random Val: " + cloned.next.random.val); // Expected: 7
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

## 5. REVERSE LINKED LIST II (LeetCode 92)

**Class:** `P57_ReverseLinkedListII`
**Source:** [`P57_ReverseLinkedListII.java`](P57_ReverseLinkedListII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[57 / 65] - REVERSE LINKED LIST II (LeetCode 92)

PROBLEM STATEMENT:
Given the `head` of a singly linked list and two integers `left` and `right` (1-indexed)
where `left <= right`, reverse the nodes of the list from position `left` to `right`,
and return the modified head.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Extra Storage Approach:
   - Extract elements between `left` and `right` into an array or list, reverse them in memory,
     and write them back. (Inefficient: uses O(k) extra space where `k = right - left + 1`).

2. Optimal Head Insertion within Sublist (One-Pass O(n) Time | O(1) Space):
   - **The Core Insight:** Instead of multi-pass pointer reversals or slicing, we can perform an
     in-place pointer rotation by repeatedly shifting nodes to the front of the sublist.
   - **Step 1:** Use a `dummy` node to safely handle edge cases where `left = 1`. Advance a `prev`
     pointer to the node right before position `left` (i.e., at index `left - 1`).
   - **Step 2:** Let `curr = prev.next`. This node will remain fixed at the tail of the reversed sublist.
   - **Step 3:** Perform head-insertion `right - left` times by taking `curr.next` and moving it
     directly to the front of the reversed section (right after `prev`).

COMPLEXITY:
- Time:  O(n) - Single linear pass to locate the sublist start and reverse elements in-place.
- Space: O(1) - Constant auxiliary pointer memory.

EXAMPLE:
- List: `1 -> 2 -> 3 -> 4 -> 5`, `left = 2`, `right = 4`
- Result: `1 -> 4 -> 3 -> 2 -> 5`

VISUAL DRY RUN (for `left = 2, right = 4`):
  - `prev` stops at node `1`. `curr` points to node `2`.
  - Iteration 1: Node `3` is plucked and inserted right after `prev` (`1`). Sublist becomes `1 -> 3 -> 2 -> 4 -> 5`.
  - Iteration 2: Node `4` is plucked and inserted right after `prev` (`1`). Sublist becomes `1 -> 4 -> 3 -> 2 -> 5`.
  - Reversal complete. Returns `dummy.next`.

CRITICAL THINKING CHECKPOINTS:
1. Why does head-insertion inside the sublist achieve reversal in a single pass?
   (By keeping `curr` stationary while successively pulling the next immediate node to the front of the sublist,
   we invert the sequence order on the fly without needing a second pointer pass.)
2. What edge cases are handled cleanly?
   (When `left == right`, the loops are bypassed instantly and the original list is returned unmodified.
   When `left = 1`, the dummy node allows `prev` to anchor correctly at the true beginning of the list.)

Reach the node right before 'left'
Repeatedly move curr.next to the front of the reversed sublist
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `left = 2, right = 4`):
  - `prev` stops at node `1`. `curr` points to node `2`.
  - Iteration 1: Node `3` is plucked and inserted right after `prev` (`1`). Sublist becomes `1 -> 3 -> 2 -> 4 -> 5`.
  - Iteration 2: Node `4` is plucked and inserted right after `prev` (`1`). Sublist becomes `1 -> 4 -> 3 -> 2 -> 5`.
  - Reversal complete. Returns `dummy.next`.

CRITICAL THINKING CHECKPOINTS:
1. Why does head-insertion inside the sublist achieve reversal in a single pass?
   (By keeping `curr` stationary while successively pulling the next immediate node to the front of the sublist,
   we invert the sequence order on the fly without needing a second pointer pass.)
2. What edge cases are handled cleanly?
   (When `left == right`, the loops are bypassed instantly and the original list is returned unmodified.
   When `left = 1`, the dummy node allows `prev` to anchor correctly at the true beginning of the list.)

Reach the node right before 'left'
Repeatedly move curr.next to the front of the reversed sublist
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass to locate the sublist start and reverse elements in-place. |
| Space: O(1) - Constant auxiliary pointer memory. |

### Exact solution code

<details>
<summary>Open `P57_ReverseLinkedListII.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [57 / 65] - REVERSE LINKED LIST II (LeetCode 92)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the `head` of a singly linked list and two integers `left` and `right` (1-indexed)
 * where `left <= right`, reverse the nodes of the list from position `left` to `right`,
 * and return the modified head.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Extra Storage Approach:
 *    - Extract elements between `left` and `right` into an array or list, reverse them in memory,
 *      and write them back. (Inefficient: uses O(k) extra space where `k = right - left + 1`).
 *
 * 2. Optimal Head Insertion within Sublist (One-Pass O(n) Time | O(1) Space):
 *    - **The Core Insight:** Instead of multi-pass pointer reversals or slicing, we can perform an
 *      in-place pointer rotation by repeatedly shifting nodes to the front of the sublist.
 *    - **Step 1:** Use a `dummy` node to safely handle edge cases where `left = 1`. Advance a `prev`
 *      pointer to the node right before position `left` (i.e., at index `left - 1`).
 *    - **Step 2:** Let `curr = prev.next`. This node will remain fixed at the tail of the reversed sublist.
 *    - **Step 3:** Perform head-insertion `right - left` times by taking `curr.next` and moving it
 *      directly to the front of the reversed section (right after `prev`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass to locate the sublist start and reverse elements in-place.
 * - Space: O(1) - Constant auxiliary pointer memory.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `1 -> 2 -> 3 -> 4 -> 5`, `left = 2`, `right = 4`
 * - Result: `1 -> 4 -> 3 -> 2 -> 5`
 *
 * VISUAL DRY RUN (for `left = 2, right = 4`):
 *   - `prev` stops at node `1`. `curr` points to node `2`.
 *   - Iteration 1: Node `3` is plucked and inserted right after `prev` (`1`). Sublist becomes `1 -> 3 -> 2 -> 4 -> 5`.
 *   - Iteration 2: Node `4` is plucked and inserted right after `prev` (`1`). Sublist becomes `1 -> 4 -> 3 -> 2 -> 5`.
 *   - Reversal complete. Returns `dummy.next`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does head-insertion inside the sublist achieve reversal in a single pass?
 *    (By keeping `curr` stationary while successively pulling the next immediate node to the front of the sublist,
 *    we invert the sequence order on the fly without needing a second pointer pass.)
 * 2. What edge cases are handled cleanly?
 *    (When `left == right`, the loops are bypassed instantly and the original list is returned unmodified.
 *    When `left = 1`, the dummy node allows `prev` to anchor correctly at the true beginning of the list.)
 */
public class P57_ReverseLinkedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // Reach the node right before 'left'
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode curr = prev.next;

        // Repeatedly move curr.next to the front of the reversed sublist
        for (int i = 0; i < right - left; i++) {
            ListNode next = curr.next;
            curr.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode res = reverseBetween(head, 2, 4);
        System.out.print("P57 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 1 -> 4 -> 3 -> 2 -> 5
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

## 6. REVERSE NODES IN K-GROUP (LeetCode 25)

**Class:** `P58_ReverseNodesInKGroup`
**Source:** [`P58_ReverseNodesInKGroup.java`](P58_ReverseNodesInKGroup.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[58 / 65] - REVERSE NODES IN K-GROUP (LeetCode 25)

PROBLEM STATEMENT:
Given the `head` of a linked list, reverse the nodes of the list `k` at a time,
and return the modified list. If the number of nodes is not a multiple of `k`,
leave the remaining nodes as-is.

INTERVIEW INTUITION & EVOLUTION:
1. Recursive Approach:
   - Recursively reverse the first `k` nodes, then link the result to the recursive call of the remaining list.
   - Valid, but uses O(n / k) call stack space.

2. Optimal Iterative Lookahead & Splicing Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** We can reverse groups iteratively without recursion by pre-checking if a full
     group of `k` nodes exists before performing any mutations.
   - **Step 1 (Lookahead):** Use a helper function `getKth()` to advance `k` steps. If fewer than `k` nodes
     remain (`kth == null`), stop and leave the remaining tail unchanged.
   - **Step 2 (In-Place Reversal):** Reverse the `k` nodes iteratively using standard pointer rotation
     while anchoring to the start of the next group (`groupNext`).
   - **Step 3 (Reconnection):** Splice the newly reversed sublist back between `groupPrev` and `groupNext`,
     then shift `groupPrev` forward to the end of the current reversed group for the next iteration.

COMPLEXITY:
- Time:  O(n) - Every node is checked once by the lookahead helper and reversed once.
- Space: O(1) - Iterative pointer adjustments require constant extra memory space.

EXAMPLE:
- List: `1 -> 2 -> 3 -> 4 -> 5`, `k = 2`
- Result: `2 -> 1 -> 4 -> 3 -> 5`

VISUAL DRY RUN (for `k = 2`):
  - Lookahead finds first group `[1, 2]`. Reverses to `[2, 1]`. `groupPrev` anchors at `1`.
  - Lookahead finds second group `[3, 4]`. Reverses to `[4, 3]`. `groupPrev` anchors at `3`.
  - Lookahead on remaining node `[5]` returns `null` (fewer than 2 nodes remain) -> stops and leaves node `5` as-is.
  - Final list: `2 -> 1 -> 4 -> 3 -> 5`.

CRITICAL THINKING CHECKPOINTS:
1. Why is the lookahead check (`getKth`) critical before reversing?
   (It ensures that we don't accidentally reverse a partial tail group when the total node count
   is not a multiple of `k`, satisfying the problem requirement to leave remaining nodes as-is.)
2. What edge cases are handled automatically?
   (A `null` head or `k = 1` short-circuits instantly and returns the original list unmodified.)

Check if there are at least k nodes remaining to reverse
Reverse the current k-group elements
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `k = 2`):
  - Lookahead finds first group `[1, 2]`. Reverses to `[2, 1]`. `groupPrev` anchors at `1`.
  - Lookahead finds second group `[3, 4]`. Reverses to `[4, 3]`. `groupPrev` anchors at `3`.
  - Lookahead on remaining node `[5]` returns `null` (fewer than 2 nodes remain) -> stops and leaves node `5` as-is.
  - Final list: `2 -> 1 -> 4 -> 3 -> 5`.

CRITICAL THINKING CHECKPOINTS:
1. Why is the lookahead check (`getKth`) critical before reversing?
   (It ensures that we don't accidentally reverse a partial tail group when the total node count
   is not a multiple of `k`, satisfying the problem requirement to leave remaining nodes as-is.)
2. What edge cases are handled automatically?
   (A `null` head or `k = 1` short-circuits instantly and returns the original list unmodified.)

Check if there are at least k nodes remaining to reverse
Reverse the current k-group elements
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Every node is checked once by the lookahead helper and reversed once. |
| Space: O(1) - Iterative pointer adjustments require constant extra memory space. |

### Exact solution code

<details>
<summary>Open `P58_ReverseNodesInKGroup.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [58 / 65] - REVERSE NODES IN K-GROUP (LeetCode 25)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the `head` of a linked list, reverse the nodes of the list `k` at a time,
 * and return the modified list. If the number of nodes is not a multiple of `k`,
 * leave the remaining nodes as-is.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Recursive Approach:
 *    - Recursively reverse the first `k` nodes, then link the result to the recursive call of the remaining list.
 *    - Valid, but uses O(n / k) call stack space.
 *
 * 2. Optimal Iterative Lookahead & Splicing Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** We can reverse groups iteratively without recursion by pre-checking if a full
 *      group of `k` nodes exists before performing any mutations.
 *    - **Step 1 (Lookahead):** Use a helper function `getKth()` to advance `k` steps. If fewer than `k` nodes
 *      remain (`kth == null`), stop and leave the remaining tail unchanged.
 *    - **Step 2 (In-Place Reversal):** Reverse the `k` nodes iteratively using standard pointer rotation
 *      while anchoring to the start of the next group (`groupNext`).
 *    - **Step 3 (Reconnection):** Splice the newly reversed sublist back between `groupPrev` and `groupNext`,
 *      then shift `groupPrev` forward to the end of the current reversed group for the next iteration.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Every node is checked once by the lookahead helper and reversed once.
 * - Space: O(1) - Iterative pointer adjustments require constant extra memory space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `1 -> 2 -> 3 -> 4 -> 5`, `k = 2`
 * - Result: `2 -> 1 -> 4 -> 3 -> 5`
 *
 * VISUAL DRY RUN (for `k = 2`):
 *   - Lookahead finds first group `[1, 2]`. Reverses to `[2, 1]`. `groupPrev` anchors at `1`.
 *   - Lookahead finds second group `[3, 4]`. Reverses to `[4, 3]`. `groupPrev` anchors at `3`.
 *   - Lookahead on remaining node `[5]` returns `null` (fewer than 2 nodes remain) -> stops and leaves node `5` as-is.
 *   - Final list: `2 -> 1 -> 4 -> 3 -> 5`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is the lookahead check (`getKth`) critical before reversing?
 *    (It ensures that we don't accidentally reverse a partial tail group when the total node count
 *    is not a multiple of `k`, satisfying the problem requirement to leave remaining nodes as-is.)
 * 2. What edge cases are handled automatically?
 *    (A `null` head or `k = 1` short-circuits instantly and returns the original list unmodified.)
 */
public class P58_ReverseNodesInKGroup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            // Check if there are at least k nodes remaining to reverse
            ListNode kth = getKth(groupPrev, k);
            if (kth == null) break;

            ListNode groupNext = kth.next;
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;

            // Reverse the current k-group elements
            while (curr != groupNext) {
                ListNode tmp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmp;
            }

            ListNode tmp = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = tmp;
        }

        return dummy.next;
    }

    private static ListNode getKth(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode res = reverseKGroup(head, 2);
        System.out.print("P58 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 2 -> 1 -> 4 -> 3 -> 5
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

## 7. REMOVE NTH NODE FROM END OF LIST (LeetCode 19)

**Class:** `P59_RemoveNthNodeFromEndOfList`
**Source:** [`P59_RemoveNthNodeFromEndOfList.java`](P59_RemoveNthNodeFromEndOfList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[59 / 65] - REMOVE NTH NODE FROM END OF LIST (LeetCode 19)

PROBLEM STATEMENT:
Given the `head` of a linked list, remove the $nth$ node from the end of the list
and return its modified head.

INTERVIEW INTUITION & EVOLUTION:
1. Two-Pass Length Calculation Approach:
   - Traverse the list once to calculate its total length $L$, then perform a second pass
     to reach the node at index $L - n$.
   - Valid, but requires two full iterations over the list.

2. Optimal Two-Pointer Gap Strategy (Single-Pass O(n) Time | O(1) Space):
   - **The Core Insight:** We can find the target node from the end in a **single pass** by maintaining
     a fixed gap of $n$ nodes between two pointers (`slow` and `fast`).
   - **Step 1:** Introduce a `dummy` node pointing to `head` to safely handle edge cases (e.g., removing the very first head node).
   - **Step 2:** Advance the `fast` pointer forward by $n + 1$ steps starting from `dummy`. This creates a precise gap
     of $n$ nodes between `slow` (still at `dummy`) and `fast`.
   - **Step 3:** Advance both `slow` and `fast` concurrently at the same speed until `fast` reaches `null`.
   - **Step 4:** When `fast` hits `null`, `slow` will be positioned **exactly at the node right before the target node**.
   - **Step 5:** Delete the target node by updating the pointer: `slow.next = slow.next.next`.

COMPLEXITY:
- Time:  O(n) - Single linear pass through the linked list.
- Space: O(1) - Constant auxiliary memory using only reference pointers.

EXAMPLE:
- List: `1 -> 2 -> 3 -> 4 -> 5`, `n = 2`
- Result: `1 -> 2 -> 3 -> 5`

VISUAL DRY RUN (for `n = 2`):
  - `dummy` points to `1`. `fast` advances $2 + 1 = 3$ steps ahead.
  - `slow` and `fast` move together until `fast` reaches `null`.
  - `slow` lands on node `3`.
  - `slow.next` (node `4`, which is 2nd from the end) is bypassed via `slow.next = slow.next.next`.
  - Returns `dummy.next` (`1 -> 2 -> 3 -> 5`).

CRITICAL THINKING CHECKPOINTS:
1. Why do we advance `fast` by $n + 1$ steps instead of $n$ steps?
   (Advancing by $n + 1$ ensures that `slow` stops at the node *preceding* the target node rather than
   the target node itself, making the deletion operation straightforward via pointer reassignment.)
2. How does the `dummy` node prevent null pointer exceptions?
   (It handles edge cases where we need to remove the head node of a list, allowing uniform logic
   without special-case `if` statements.)

Advance fast pointer by n + 1 steps to create the required gap
Move both pointers until fast reaches the end of the list
Bypass and delete the target node
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `n = 2`):
  - `dummy` points to `1`. `fast` advances $2 + 1 = 3$ steps ahead.
  - `slow` and `fast` move together until `fast` reaches `null`.
  - `slow` lands on node `3`.
  - `slow.next` (node `4`, which is 2nd from the end) is bypassed via `slow.next = slow.next.next`.
  - Returns `dummy.next` (`1 -> 2 -> 3 -> 5`).

CRITICAL THINKING CHECKPOINTS:
1. Why do we advance `fast` by $n + 1$ steps instead of $n$ steps?
   (Advancing by $n + 1$ ensures that `slow` stops at the node *preceding* the target node rather than
   the target node itself, making the deletion operation straightforward via pointer reassignment.)
2. How does the `dummy` node prevent null pointer exceptions?
   (It handles edge cases where we need to remove the head node of a list, allowing uniform logic
   without special-case `if` statements.)

Advance fast pointer by n + 1 steps to create the required gap
Move both pointers until fast reaches the end of the list
Bypass and delete the target node
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass through the linked list. |
| Space: O(1) - Constant auxiliary memory using only reference pointers. |

### Exact solution code

<details>
<summary>Open `P59_RemoveNthNodeFromEndOfList.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [59 / 65] - REMOVE NTH NODE FROM END OF LIST (LeetCode 19)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the `head` of a linked list, remove the $nth$ node from the end of the list
 * and return its modified head.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Two-Pass Length Calculation Approach:
 *    - Traverse the list once to calculate its total length $L$, then perform a second pass
 *      to reach the node at index $L - n$.
 *    - Valid, but requires two full iterations over the list.
 *
 * 2. Optimal Two-Pointer Gap Strategy (Single-Pass O(n) Time | O(1) Space):
 *    - **The Core Insight:** We can find the target node from the end in a **single pass** by maintaining
 *      a fixed gap of $n$ nodes between two pointers (`slow` and `fast`).
 *    - **Step 1:** Introduce a `dummy` node pointing to `head` to safely handle edge cases (e.g., removing the very first head node).
 *    - **Step 2:** Advance the `fast` pointer forward by $n + 1$ steps starting from `dummy`. This creates a precise gap
 *      of $n$ nodes between `slow` (still at `dummy`) and `fast`.
 *    - **Step 3:** Advance both `slow` and `fast` concurrently at the same speed until `fast` reaches `null`.
 *    - **Step 4:** When `fast` hits `null`, `slow` will be positioned **exactly at the node right before the target node**.
 *    - **Step 5:** Delete the target node by updating the pointer: `slow.next = slow.next.next`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass through the linked list.
 * - Space: O(1) - Constant auxiliary memory using only reference pointers.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `1 -> 2 -> 3 -> 4 -> 5`, `n = 2`
 * - Result: `1 -> 2 -> 3 -> 5`
 *
 * VISUAL DRY RUN (for `n = 2`):
 *   - `dummy` points to `1`. `fast` advances $2 + 1 = 3$ steps ahead.
 *   - `slow` and `fast` move together until `fast` reaches `null`.
 *   - `slow` lands on node `3`.
 *   - `slow.next` (node `4`, which is 2nd from the end) is bypassed via `slow.next = slow.next.next`.
 *   - Returns `dummy.next` (`1 -> 2 -> 3 -> 5`).
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we advance `fast` by $n + 1$ steps instead of $n$ steps?
 *    (Advancing by $n + 1$ ensures that `slow` stops at the node *preceding* the target node rather than
 *    the target node itself, making the deletion operation straightforward via pointer reassignment.)
 * 2. How does the `dummy` node prevent null pointer exceptions?
 *    (It handles edge cases where we need to remove the head node of a list, allowing uniform logic
 *    without special-case `if` statements.)
 */
public class P59_RemoveNthNodeFromEndOfList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy;
        ListNode slow = dummy;

        // Advance fast pointer by n + 1 steps to create the required gap
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Move both pointers until fast reaches the end of the list
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Bypass and delete the target node
        slow.next = slow.next.next;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode res = removeNthFromEnd(head, 2);
        System.out.print("P59 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 1 -> 2 -> 3 -> 5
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

## 8. DELETE NODE IN A LINKED LIST (LeetCode 237)

**Class:** `P60_DeleteNodeInLinkedList`
**Source:** [`P60_DeleteNodeInLinkedList.java`](P60_DeleteNodeInLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[60 / 65] - DELETE NODE IN A LINKED LIST (LeetCode 237)

PROBLEM STATEMENT:
Write a function to delete a node in a singly-linked list. You are given **only**
access to that node (you are NOT given the head pointer). The node to be deleted
is guaranteed **not to be the tail node**.

INTERVIEW INTUITION & EVOLUTION:
1. The Dilemma:
   - Normally, to delete a node in a singly-linked list, you need access to its predecessor
     to redirect the `.next` pointer around it. Without the head or previous node, how can we remove it?

2. Optimal In-Place Value Overwrite Approach (O(1) Time | O(1) Space):
   - **The Core Insight:** Since we cannot unlink the node from behind, we can make this node
     "become" the next node by copying its successor's value and bypassing the successor!
   - **Step 1:** Overwrite the target node's value with its successor's value: `node.val = node.next.val`.
   - **Step 2:** Delete the successor node by rewiring the pointer: `node.next = node.next.next`.

COMPLEXITY:
- Time:  O(1) - Constant time operation involving a direct value copy and pointer reassignment.
- Space: O(1) - Zero allocations or extra auxiliary memory.

EXAMPLE:
- List: `4 -> 5 -> 1 -> 9`, target node to delete is `5`.
- Result: `4 -> 1 -> 9`

VISUAL DRY RUN (for deleting node `5`):
  - Initial: `4 -> 5 -> 1 -> 9`
  - Copy successor value (`1`) into target node: `node.val = node.next.val` (List appears as `4 -> 1 -> 1 -> 9`).
  - Bypass successor node: `node.next = node.next.next`.
  - Final links: `4 -> 1 -> 9` (node `5` is effectively deleted).

CRITICAL THINKING CHECKPOINTS:
1. Why does this solution require the constraint that the node is *not* the tail?
   (If the node were the tail, `node.next` would be `null`, making it impossible to access a successor
   value or shift pointers. LeetCode guarantees this constraint for this problem.)
2. Does this approach genuinely delete the target node from memory?
   (Logically and structurally yes, the target node takes on the identity of its successor and the successor is bypassed.
   In languages like Java with garbage collection, the unlinked successor node is cleaned up automatically.)

Copy the value from the next node into the current node
Bypass the next node
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "become"

index : 0 1 2 3 4 5
value : b e c o m e
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for deleting node `5`):
  - Initial: `4 -> 5 -> 1 -> 9`
  - Copy successor value (`1`) into target node: `node.val = node.next.val` (List appears as `4 -> 1 -> 1 -> 9`).
  - Bypass successor node: `node.next = node.next.next`.
  - Final links: `4 -> 1 -> 9` (node `5` is effectively deleted).

CRITICAL THINKING CHECKPOINTS:
1. Why does this solution require the constraint that the node is *not* the tail?
   (If the node were the tail, `node.next` would be `null`, making it impossible to access a successor
   value or shift pointers. LeetCode guarantees this constraint for this problem.)
2. Does this approach genuinely delete the target node from memory?
   (Logically and structurally yes, the target node takes on the identity of its successor and the successor is bypassed.
   In languages like Java with garbage collection, the unlinked successor node is cleaned up automatically.)

Copy the value from the next node into the current node
Bypass the next node
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(1) - Constant time operation involving a direct value copy and pointer reassignment. |
| Space: O(1) - Zero allocations or extra auxiliary memory. |

### Exact solution code

<details>
<summary>Open `P60_DeleteNodeInLinkedList.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [60 / 65] - DELETE NODE IN A LINKED LIST (LeetCode 237)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Write a function to delete a node in a singly-linked list. You are given **only**
 * access to that node (you are NOT given the head pointer). The node to be deleted
 * is guaranteed **not to be the tail node**.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. The Dilemma:
 *    - Normally, to delete a node in a singly-linked list, you need access to its predecessor
 *      to redirect the `.next` pointer around it. Without the head or previous node, how can we remove it?
 *
 * 2. Optimal In-Place Value Overwrite Approach (O(1) Time | O(1) Space):
 *    - **The Core Insight:** Since we cannot unlink the node from behind, we can make this node
 *      "become" the next node by copying its successor's value and bypassing the successor!
 *    - **Step 1:** Overwrite the target node's value with its successor's value: `node.val = node.next.val`.
 *    - **Step 2:** Delete the successor node by rewiring the pointer: `node.next = node.next.next`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(1) - Constant time operation involving a direct value copy and pointer reassignment.
 * - Space: O(1) - Zero allocations or extra auxiliary memory.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `4 -> 5 -> 1 -> 9`, target node to delete is `5`.
 * - Result: `4 -> 1 -> 9`
 *
 * VISUAL DRY RUN (for deleting node `5`):
 *   - Initial: `4 -> 5 -> 1 -> 9`
 *   - Copy successor value (`1`) into target node: `node.val = node.next.val` (List appears as `4 -> 1 -> 1 -> 9`).
 *   - Bypass successor node: `node.next = node.next.next`.
 *   - Final links: `4 -> 1 -> 9` (node `5` is effectively deleted).
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does this solution require the constraint that the node is *not* the tail?
 *    (If the node were the tail, `node.next` would be `null`, making it impossible to access a successor
 *    value or shift pointers. LeetCode guarantees this constraint for this problem.)
 * 2. Does this approach genuinely delete the target node from memory?
 *    (Logically and structurally yes, the target node takes on the identity of its successor and the successor is bypassed.
 *    In languages like Java with garbage collection, the unlinked successor node is cleaned up automatically.)
 */
public class P60_DeleteNodeInLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void deleteNode(ListNode node) {
        // Copy the value from the next node into the current node
        node.val = node.next.val;
        // Bypass the next node
        node.next = node.next.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(4);
        ListNode n5 = new ListNode(5);
        ListNode n1 = new ListNode(1);
        ListNode n9 = new ListNode(9);
        head.next = n5;
        n5.next = n1;
        n1.next = n9;

        deleteNode(n5); // Delete node 5

        System.out.print("P60 Output: ");
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + (curr.next != null ? " -> " : ""));
            curr = curr.next;
        }
        System.out.println(); // Expected: 4 -> 1 -> 9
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

## 9. ROTATE LIST (LeetCode 61)

**Class:** `P61_RotateList`
**Source:** [`P61_RotateList.java`](P61_RotateList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[61 / 65] - ROTATE LIST (LeetCode 61)

PROBLEM STATEMENT:
Given the `head` of a linked list, rotate the list to the right by `k` places.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Repeated Single-Step Rotation Approach:
   - Detach the tail and move it to the front `k` times.
   - Inefficient: takes `O(n * k)` time, which TLEs (Time Limit Exceeded) if `k` is very large.

2. Optimal Ring Closure & Modular Shift Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** Rotating a linked list is equivalent to closing it into a ring,
     finding the new break point, and opening it.
   - **Step 1:** Traverse the list once to count its total length `n` and capture the reference to the `tail` node.
   - **Step 2:** Form a circular ring by connecting the tail back to the head: `tail.next = head`.
   - **Step 3:** Optimize rotations using modulo arithmetic: `k = k % n`. If `k == 0`, no rotation is needed.
   - **Step 4:** The new tail will be located exactly at step `n - k` starting from the old head.
     Walk `newTail` to that position, extract `newHead = newTail.next`, and break the ring (`newTail.next = null`).

COMPLEXITY:
- Time:  O(n) - One pass to find the tail/length, and a second partial pass to locate the new tail.
- Space: O(1) - In-place pointer updates require constant auxiliary space.

EXAMPLE:
- List: `1 -> 2 -> 3 -> 4 -> 5`, `k = 2`
- Result: `4 -> 5 -> 1 -> 2 -> 3`

VISUAL DRY RUN (for `k = 2`):
  - Length `n = 5`, tail is at `5`.
  - Tail connects to head: forms a circle `1 -> 2 -> 3 -> 4 -> 5 -> (back to 1)`.
  - `k %= 5` remains `2`. Steps to new tail = `5 - 2 = 3`.
  - Walk `newTail` 3 steps from the tail (ends up at node `3`).
  - `newHead` becomes `newTail.next` (node `4`). Ring is broken at node `3` (`newTail.next = null`).
  - Returns `4 -> 5 -> 1 -> 2 -> 3`.

CRITICAL THINKING CHECKPOINTS:
1. Why is computing `k = k % n` crucial?
   (If `k` is larger than the length of the list, rotating by `k` is identical to rotating by `k % n`.
   It prevents redundant full-circle traversals when `k` is extremely large.)
2. What edge cases are handled upfront?
   (A `null` head, a single-node list (`head.next == null`), or `k = 0` instantly short-circuits
   and returns the original list unmodified.)

Step 1: Find the length of the list and locate the tail node
Step 2: Form a circular ring by connecting tail to head
Step 3: Compute effective rotations and find the new tail position
Step 4: Break the circle to form the rotated list
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `k = 2`):
  - Length `n = 5`, tail is at `5`.
  - Tail connects to head: forms a circle `1 -> 2 -> 3 -> 4 -> 5 -> (back to 1)`.
  - `k %= 5` remains `2`. Steps to new tail = `5 - 2 = 3`.
  - Walk `newTail` 3 steps from the tail (ends up at node `3`).
  - `newHead` becomes `newTail.next` (node `4`). Ring is broken at node `3` (`newTail.next = null`).
  - Returns `4 -> 5 -> 1 -> 2 -> 3`.

CRITICAL THINKING CHECKPOINTS:
1. Why is computing `k = k % n` crucial?
   (If `k` is larger than the length of the list, rotating by `k` is identical to rotating by `k % n`.
   It prevents redundant full-circle traversals when `k` is extremely large.)
2. What edge cases are handled upfront?
   (A `null` head, a single-node list (`head.next == null`), or `k = 0` instantly short-circuits
   and returns the original list unmodified.)

Step 1: Find the length of the list and locate the tail node
Step 2: Form a circular ring by connecting tail to head
Step 3: Compute effective rotations and find the new tail position
Step 4: Break the circle to form the rotated list
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - One pass to find the tail/length, and a second partial pass to locate the new tail. |
| Space: O(1) - In-place pointer updates require constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P61_RotateList.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [61 / 65] - ROTATE LIST (LeetCode 61)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the `head` of a linked list, rotate the list to the right by `k` places.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Repeated Single-Step Rotation Approach:
 *    - Detach the tail and move it to the front `k` times.
 *    - Inefficient: takes `O(n * k)` time, which TLEs (Time Limit Exceeded) if `k` is very large.
 *
 * 2. Optimal Ring Closure & Modular Shift Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Rotating a linked list is equivalent to closing it into a ring,
 *      finding the new break point, and opening it.
 *    - **Step 1:** Traverse the list once to count its total length `n` and capture the reference to the `tail` node.
 *    - **Step 2:** Form a circular ring by connecting the tail back to the head: `tail.next = head`.
 *    - **Step 3:** Optimize rotations using modulo arithmetic: `k = k % n`. If `k == 0`, no rotation is needed.
 *    - **Step 4:** The new tail will be located exactly at step `n - k` starting from the old head.
 *      Walk `newTail` to that position, extract `newHead = newTail.next`, and break the ring (`newTail.next = null`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - One pass to find the tail/length, and a second partial pass to locate the new tail.
 * - Space: O(1) - In-place pointer updates require constant auxiliary space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `1 -> 2 -> 3 -> 4 -> 5`, `k = 2`
 * - Result: `4 -> 5 -> 1 -> 2 -> 3`
 *
 * VISUAL DRY RUN (for `k = 2`):
 *   - Length `n = 5`, tail is at `5`.
 *   - Tail connects to head: forms a circle `1 -> 2 -> 3 -> 4 -> 5 -> (back to 1)`.
 *   - `k %= 5` remains `2`. Steps to new tail = `5 - 2 = 3`.
 *   - Walk `newTail` 3 steps from the tail (ends up at node `3`).
 *   - `newHead` becomes `newTail.next` (node `4`). Ring is broken at node `3` (`newTail.next = null`).
 *   - Returns `4 -> 5 -> 1 -> 2 -> 3`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is computing `k = k % n` crucial?
 *    (If `k` is larger than the length of the list, rotating by `k` is identical to rotating by `k % n`.
 *    It prevents redundant full-circle traversals when `k` is extremely large.)
 * 2. What edge cases are handled upfront?
 *    (A `null` head, a single-node list (`head.next == null`), or `k = 0` instantly short-circuits
 *    and returns the original list unmodified.)
 */
public class P61_RotateList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;

        // Step 1: Find the length of the list and locate the tail node
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        // Step 2: Form a circular ring by connecting tail to head
        tail.next = head;

        // Step 3: Compute effective rotations and find the new tail position
        k %= n;
        int stepsToNewTail = n - k;
        ListNode newTail = tail;
        while (stepsToNewTail > 0) {
            newTail = newTail.next;
            stepsToNewTail--;
        }

        // Step 4: Break the circle to form the rotated list
        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode res = rotateRight(head, 2);
        System.out.print("P61 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 4 -> 5 -> 1 -> 2 -> 3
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

## 10. PARTITION LIST (LeetCode 86)

**Class:** `P62_PartitionList`
**Source:** [`P62_PartitionList.java`](P62_PartitionList.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[62 / 65] - PARTITION LIST (LeetCode 86)

PROBLEM STATEMENT:
Given the `head` of a linked list and a value `x`, partition it such that all nodes
less than `x` come before nodes greater than or equal to `x`, while preserving
the original relative order of the nodes in each of the two partitions.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Array Partitioning Approach:
   - Collect all node values into an array or two separate lists, partition them by sorting or
     bucket separation, and reconstruct a new linked list.
   - Valid, but requires extra space allocation.

2. Optimal Two-Chain Dummy Splice Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** Instead of rearranging nodes in-place within a single list (which is prone to pointer corruption),
     split the input list into **two separate chains**: one for elements `< x` and one for elements `>= x`.
   - **Step 1:** Use two dummy nodes, `lessDummy` and `greaterDummy`, acting as anchors for the two chains.
   - **Step 2:** Iterate through the original list. If `head.val < x`, append the node to the `less` chain;
     otherwise, append it to the `greater` chain.
   - **Step 3:** Terminate the `greater` chain (`greater.next = null`) to **prevent cyclic pointer bugs**,
     then connect the tail of the `less` chain to the head of the `greater` chain (`less.next = greaterDummy.next`).

COMPLEXITY:
- Time:  O(n) - Single linear pass through the input linked list.
- Space: O(1) - Constant auxiliary memory by re-linking existing nodes in-place.

EXAMPLE:
- List: `1 -> 4 -> 3 -> 2 -> 5 -> 2`, `x = 3`
- Result: `1 -> 2 -> 2 -> 4 -> 3 -> 5`

VISUAL DRY RUN (for `x = 3`):
  - Appends nodes `< 3` to `less` chain: `1 -> 2 -> 2`.
  - Appends nodes `>= 3` to `greater` chain: `4 -> 3 -> 5`.
  - Sets `greater.next = null` to terminate.
  - Links `less` tail to `greater` head: `1 -> 2 -> 2 -> 4 -> 3 -> 5`. Returns `lessDummy.next`.

CRITICAL THINKING CHECKPOINTS:
1. Why is setting `greater.next = null` mandatory at the end of the algorithm?
   (Because the original last node of the greater chain might still point to a node from the less chain
   or a later node, which would introduce a cycle and cause an infinite loop during printing or traversal.)
2. Does this approach preserve the original relative order of elements?
   (Yes! By appending nodes sequentially as they appear in the original list into the respective chains,
   the stable relative order within both partitions is strictly maintained.)

Prevent infinite cycles by terminating the greater chain
Splice the two chains together
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `x = 3`):
  - Appends nodes `< 3` to `less` chain: `1 -> 2 -> 2`.
  - Appends nodes `>= 3` to `greater` chain: `4 -> 3 -> 5`.
  - Sets `greater.next = null` to terminate.
  - Links `less` tail to `greater` head: `1 -> 2 -> 2 -> 4 -> 3 -> 5`. Returns `lessDummy.next`.

CRITICAL THINKING CHECKPOINTS:
1. Why is setting `greater.next = null` mandatory at the end of the algorithm?
   (Because the original last node of the greater chain might still point to a node from the less chain
   or a later node, which would introduce a cycle and cause an infinite loop during printing or traversal.)
2. Does this approach preserve the original relative order of elements?
   (Yes! By appending nodes sequentially as they appear in the original list into the respective chains,
   the stable relative order within both partitions is strictly maintained.)

Prevent infinite cycles by terminating the greater chain
Splice the two chains together
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass through the input linked list. |
| Space: O(1) - Constant auxiliary memory by re-linking existing nodes in-place. |

### Exact solution code

<details>
<summary>Open `P62_PartitionList.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [62 / 65] - PARTITION LIST (LeetCode 86)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the `head` of a linked list and a value `x`, partition it such that all nodes
 * less than `x` come before nodes greater than or equal to `x`, while preserving
 * the original relative order of the nodes in each of the two partitions.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Array Partitioning Approach:
 *    - Collect all node values into an array or two separate lists, partition them by sorting or
 *      bucket separation, and reconstruct a new linked list.
 *    - Valid, but requires extra space allocation.
 *
 * 2. Optimal Two-Chain Dummy Splice Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** Instead of rearranging nodes in-place within a single list (which is prone to pointer corruption),
 *      split the input list into **two separate chains**: one for elements `< x` and one for elements `>= x`.
 *    - **Step 1:** Use two dummy nodes, `lessDummy` and `greaterDummy`, acting as anchors for the two chains.
 *    - **Step 2:** Iterate through the original list. If `head.val < x`, append the node to the `less` chain;
 *      otherwise, append it to the `greater` chain.
 *    - **Step 3:** Terminate the `greater` chain (`greater.next = null`) to **prevent cyclic pointer bugs**,
 *      then connect the tail of the `less` chain to the head of the `greater` chain (`less.next = greaterDummy.next`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass through the input linked list.
 * - Space: O(1) - Constant auxiliary memory by re-linking existing nodes in-place.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `1 -> 4 -> 3 -> 2 -> 5 -> 2`, `x = 3`
 * - Result: `1 -> 2 -> 2 -> 4 -> 3 -> 5`
 *
 * VISUAL DRY RUN (for `x = 3`):
 *   - Appends nodes `< 3` to `less` chain: `1 -> 2 -> 2`.
 *   - Appends nodes `>= 3` to `greater` chain: `4 -> 3 -> 5`.
 *   - Sets `greater.next = null` to terminate.
 *   - Links `less` tail to `greater` head: `1 -> 2 -> 2 -> 4 -> 3 -> 5`. Returns `lessDummy.next`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is setting `greater.next = null` mandatory at the end of the algorithm?
 *    (Because the original last node of the greater chain might still point to a node from the less chain
 *    or a later node, which would introduce a cycle and cause an infinite loop during printing or traversal.)
 * 2. Does this approach preserve the original relative order of elements?
 *    (Yes! By appending nodes sequentially as they appear in the original list into the respective chains,
 *    the stable relative order within both partitions is strictly maintained.)
 */
public class P62_PartitionList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode partition(ListNode head, int x) {
        ListNode lessDummy = new ListNode(0);
        ListNode greaterDummy = new ListNode(0);
        ListNode less = lessDummy;
        ListNode greater = greaterDummy;

        while (head != null) {
            if (head.val < x) {
                less.next = head;
                less = less.next;
            } else {
                greater.next = head;
                greater = greater.next;
            }
            head = head.next;
        }

        // Prevent infinite cycles by terminating the greater chain
        greater.next = null;
        // Splice the two chains together
        less.next = greaterDummy.next;

        return lessDummy.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(2);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(2);

        ListNode res = partition(head, 3);
        System.out.print("P62 Output: ");
        while (res != null) {
            System.out.print(res.val + (res.next != null ? " -> " : ""));
            res = res.next;
        }
        System.out.println(); // Expected: 1 -> 2 -> 2 -> 4 -> 3 -> 5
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

## 11. LRU CACHE (LeetCode 146)

**Class:** `P63_LRUCache`
**Source:** [`P63_LRUCache.java`](P63_LRUCache.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[63 / 65] - LRU CACHE (LeetCode 146)

PROBLEM STATEMENT:
Design a data structure that follows the constraints of a Least Recently Used (LRU) cache
supporting `get` and `put` operations in **average O(1) time complexity**.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Array or Queue Approach:
   - Use an array, list, or queue to maintain usage order.
   - Inefficient: searches or deletions take O(n) time, violating the strict O(1) requirement.

2. Optimal Hash Map + Doubly Linked List Approach (O(1) Time | O(capacity) Space):
   - **The Core Insight:** We need O(1) random access (provided by a Hash Map) combined with
     O(1) insertion, deletion, and relocation (provided by a Doubly Linked List).
   - **Map Structure:** Maps each `key` directly to its corresponding `Node` reference.
   - **List Structure:** Maintain dummy `head` (most recently used marker) and dummy `tail` (least recently used marker).
   - `get(key)`: If present, extract the node, detach it, and re-insert it right after `head`.
   - `put(key, val)`: If the key exists, update its value and move it to the head. If new, insert it right after `head`.
     If capacity is exceeded, evict the node right before `tail` (`tail.prev`) from both the list and the map.

COMPLEXITY:
- Time:  O(1) average time complexity for both `get` and `put` operations.
- Space: O(capacity) to store the mapping entries and doubly linked list nodes up to the specified limit.

EXAMPLE:
- Capacity = 2
- `put(1, 1)`, `put(2, 2)`, `get(1)` -> returns 1
- `put(3, 3)` -> evicts key `2`
- `get(2)` -> returns `-1` (not found)
- `put(4, 4)` -> evicts key `1`
- `get(1)` -> `-1`, `get(3)` -> `3`, `get(4)` -> `4`

VISUAL DRY RUN:
  - Order after puts: `[1, 2]`. `get(1)` relocates 1 to the front -> `[2, 1]`.
  - `put(3, 3)` exceeds capacity: evicts LRU node (`2`) -> list becomes `[1, 3]`.
  - `put(4, 4)` exceeds capacity: evicts LRU node (`1`) -> list becomes `[3, 4]`.

CRITICAL THINKING CHECKPOINTS:
1. Why use a *doubly* linked list instead of a singly linked list?
   (A doubly linked list allows O(1) removal of any node since each node has direct access to its predecessor (`prev`),
   whereas a singly linked list would require an O(n) traversal to find the previous node before unlinking.)
2. What purpose do the dummy `head` and `tail` nodes serve?
   (They act as boundary anchors that eliminate edge cases when inserting or removing nodes at the very ends of the list,
   ensuring that `prev` and `next` pointer assignments never encounter unexpected `null` references.)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Order after puts: `[1, 2]`. `get(1)` relocates 1 to the front -> `[2, 1]`.
  - `put(3, 3)` exceeds capacity: evicts LRU node (`2`) -> list becomes `[1, 3]`.
  - `put(4, 4)` exceeds capacity: evicts LRU node (`1`) -> list becomes `[3, 4]`.

CRITICAL THINKING CHECKPOINTS:
1. Why use a *doubly* linked list instead of a singly linked list?
   (A doubly linked list allows O(1) removal of any node since each node has direct access to its predecessor (`prev`),
   whereas a singly linked list would require an O(n) traversal to find the previous node before unlinking.)
2. What purpose do the dummy `head` and `tail` nodes serve?
   (They act as boundary anchors that eliminate edge cases when inserting or removing nodes at the very ends of the list,
   ensuring that `prev` and `next` pointer assignments never encounter unexpected `null` references.)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| supporting `get` and `put` operations in **average O(1) time complexity**. |
| COMPLEXITY: |
| Time: O(1) average time complexity for both `get` and `put` operations. |
| Space: O(capacity) to store the mapping entries and doubly linked list nodes up to the specified limit. |

### Exact solution code

<details>
<summary>Open `P63_LRUCache.java`</summary>

```java
package DSA.LinkedList;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================================
 * [63 / 65] - LRU CACHE (LeetCode 146)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Design a data structure that follows the constraints of a Least Recently Used (LRU) cache
 * supporting `get` and `put` operations in **average O(1) time complexity**.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Array or Queue Approach:
 *    - Use an array, list, or queue to maintain usage order.
 *    - Inefficient: searches or deletions take O(n) time, violating the strict O(1) requirement.
 *
 * 2. Optimal Hash Map + Doubly Linked List Approach (O(1) Time | O(capacity) Space):
 *    - **The Core Insight:** We need O(1) random access (provided by a Hash Map) combined with
 *      O(1) insertion, deletion, and relocation (provided by a Doubly Linked List).
 *    - **Map Structure:** Maps each `key` directly to its corresponding `Node` reference.
 *    - **List Structure:** Maintain dummy `head` (most recently used marker) and dummy `tail` (least recently used marker).
 *    - `get(key)`: If present, extract the node, detach it, and re-insert it right after `head`.
 *    - `put(key, val)`: If the key exists, update its value and move it to the head. If new, insert it right after `head`.
 *      If capacity is exceeded, evict the node right before `tail` (`tail.prev`) from both the list and the map.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(1) average time complexity for both `get` and `put` operations.
 * - Space: O(capacity) to store the mapping entries and doubly linked list nodes up to the specified limit.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Capacity = 2
 * - `put(1, 1)`, `put(2, 2)`, `get(1)` -> returns 1
 * - `put(3, 3)` -> evicts key `2`
 * - `get(2)` -> returns `-1` (not found)
 * - `put(4, 4)` -> evicts key `1`
 * - `get(1)` -> `-1`, `get(3)` -> `3`, `get(4)` -> `4`
 *
 * VISUAL DRY RUN:
 *   - Order after puts: `[1, 2]`. `get(1)` relocates 1 to the front -> `[2, 1]`.
 *   - `put(3, 3)` exceeds capacity: evicts LRU node (`2`) -> list becomes `[1, 3]`.
 *   - `put(4, 4)` exceeds capacity: evicts LRU node (`1`) -> list becomes `[3, 4]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why use a *doubly* linked list instead of a singly linked list?
 *    (A doubly linked list allows O(1) removal of any node since each node has direct access to its predecessor (`prev`),
 *    whereas a singly linked list would require an O(n) traversal to find the previous node before unlinking.)
 * 2. What purpose do the dummy `head` and `tail` nodes serve?
 *    (They act as boundary anchors that eliminate edge cases when inserting or removing nodes at the very ends of the list,
 *    ensuring that `prev` and `next` pointer assignments never encounter unexpected `null` references.)
 */
public class P63_LRUCache {

    static class LRUCache {
        static class Node {
            int key, val;
            Node prev, next;
            Node(int k, int v) { key = k; val = v; }
        }

        private final int capacity;
        private final Map<Integer, Node> map;
        private final Node head;
        private final Node tail;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
            this.head = new Node(0, 0);
            this.tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            if (!map.containsKey(key)) return -1;
            Node node = map.get(key);
            remove(node);
            insertAtHead(node);
            return node.val;
        }

        public void put(int key, int value) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                node.val = value;
                remove(node);
                insertAtHead(node);
            } else {
                if (map.size() == capacity) {
                    Node lru = tail.prev;
                    remove(lru);
                    map.remove(lru.key);
                }
                Node newNode = new Node(key, value);
                insertAtHead(newNode);
                map.put(key, newNode);
            }
        }

        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void insertAtHead(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }

    public static void main(String[] args) {
        LRUCache lru = new LRUCache(2);
        lru.put(1, 1);
        lru.put(2, 2);
        System.out.println("Get 1: " + lru.get(1)); // Expected: 1
        lru.put(3, 3);                             // Evicts key 2
        System.out.println("Get 2: " + lru.get(2)); // Expected: -1
        lru.put(4, 4);                             // Evicts key 1
        System.out.println("Get 1: " + lru.get(1)); // Expected: -1
        System.out.println("Get 3: " + lru.get(3)); // Expected: 3
        System.out.println("Get 4: " + lru.get(4)); // Expected: 4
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

## 12. PALINDROME LINKED LIST (LeetCode 234)

**Class:** `P64_PalindromeLinkedList`
**Source:** [`P64_PalindromeLinkedList.java`](P64_PalindromeLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[64 / 65] - PALINDROME LINKED LIST (LeetCode 234)

PROBLEM STATEMENT:
Given the `head` of a singly linked list, return `true` if it is a palindrome
or `false` otherwise.
**Constraint:** Solve in `O(n)` time and `O(1)` extra space.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Array or Stack Approach:
   - Copy all node values into an ArrayList or push them onto a Stack, then check for symmetry.
   - Valid, but requires `O(n)` auxiliary space.

2. Optimal Fast & Slow Pointer + Half-List Reversal Approach (O(n) Time | O(1) Space):
   - **The Core Insight:** We can check symmetry in-place without extra storage by splitting the list
     in half, reversing the second half, and comparing corresponding elements.
   - **Step 1:** Find the midpoint of the linked list using `slow` (advances by 1 step) and `fast` (advances by 2 steps).
   - **Step 2:** Reverse the second half of the list starting from `slow`.
   - **Step 3:** Initialize two pointers (`p1` at `head` and `p2` at `secondHalfHead`) to compare values pairwise.
   - **Step 4 (Best Practice):** Restore the list structure by reversing the second half back before returning the final result.

COMPLEXITY:
- Time:  O(n) - Linear traversal to find the middle, reverse the second half, compare elements, and restore the list.
- Space: O(1) - In-place pointer modifications require constant auxiliary space.

EXAMPLE:
- List: `1 -> 2 -> 2 -> 1`
- Result: `true`

VISUAL DRY RUN (for `1 -> 2 -> 2 -> 1`):
  - Fast and slow pointers find the midpoint.
  - Reverses the second half (`2 -> 1` becomes `1 -> 2`).
  - Compares first half (`1, 2`) with reversed second half (`1, 2`). Both pairs match (`1 == 1`, `2 == 2`).
  - Restores the list structure and returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is restoring the list structure considered a professional best practice?
   (If the data structure is shared or expected to remain unmodified by client code,
   leaving the list mutated/reversed can introduce subtle side-effects elsewhere in the application.)
2. How does the midpoint detection handle both odd and even length lists?
   (The fast/slow pointer setup naturally anchors `slow` at the start of the second half for both cases,
   making the reversal and comparison logic uniform.)

Step 1: Find the middle node using slow and fast pointers
Step 2: Reverse the second half of the list
Step 3: Compare both halves for symmetry
Step 4: Restore the list structure (cleanup)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `1 -> 2 -> 2 -> 1`):
  - Fast and slow pointers find the midpoint.
  - Reverses the second half (`2 -> 1` becomes `1 -> 2`).
  - Compares first half (`1, 2`) with reversed second half (`1, 2`). Both pairs match (`1 == 1`, `2 == 2`).
  - Restores the list structure and returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is restoring the list structure considered a professional best practice?
   (If the data structure is shared or expected to remain unmodified by client code,
   leaving the list mutated/reversed can introduce subtle side-effects elsewhere in the application.)
2. How does the midpoint detection handle both odd and even length lists?
   (The fast/slow pointer setup naturally anchors `slow` at the start of the second half for both cases,
   making the reversal and comparison logic uniform.)

Step 1: Find the middle node using slow and fast pointers
Step 2: Reverse the second half of the list
Step 3: Compare both halves for symmetry
Step 4: Restore the list structure (cleanup)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Linear traversal to find the middle, reverse the second half, compare elements, and restore the list. |
| Space: O(1) - In-place pointer modifications require constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P64_PalindromeLinkedList.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [64 / 65] - PALINDROME LINKED LIST (LeetCode 234)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the `head` of a singly linked list, return `true` if it is a palindrome
 * or `false` otherwise.
 * **Constraint:** Solve in `O(n)` time and `O(1)` extra space.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Array or Stack Approach:
 *    - Copy all node values into an ArrayList or push them onto a Stack, then check for symmetry.
 *    - Valid, but requires `O(n)` auxiliary space.
 *
 * 2. Optimal Fast & Slow Pointer + Half-List Reversal Approach (O(n) Time | O(1) Space):
 *    - **The Core Insight:** We can check symmetry in-place without extra storage by splitting the list
 *      in half, reversing the second half, and comparing corresponding elements.
 *    - **Step 1:** Find the midpoint of the linked list using `slow` (advances by 1 step) and `fast` (advances by 2 steps).
 *    - **Step 2:** Reverse the second half of the list starting from `slow`.
 *    - **Step 3:** Initialize two pointers (`p1` at `head` and `p2` at `secondHalfHead`) to compare values pairwise.
 *    - **Step 4 (Best Practice):** Restore the list structure by reversing the second half back before returning the final result.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Linear traversal to find the middle, reverse the second half, compare elements, and restore the list.
 * - Space: O(1) - In-place pointer modifications require constant auxiliary space.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List: `1 -> 2 -> 2 -> 1`
 * - Result: `true`
 *
 * VISUAL DRY RUN (for `1 -> 2 -> 2 -> 1`):
 *   - Fast and slow pointers find the midpoint.
 *   - Reverses the second half (`2 -> 1` becomes `1 -> 2`).
 *   - Compares first half (`1, 2`) with reversed second half (`1, 2`). Both pairs match (`1 == 1`, `2 == 2`).
 *   - Restores the list structure and returns `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is restoring the list structure considered a professional best practice?
 *    (If the data structure is shared or expected to remain unmodified by client code,
 *    leaving the list mutated/reversed can introduce subtle side-effects elsewhere in the application.)
 * 2. How does the midpoint detection handle both odd and even length lists?
 *    (The fast/slow pointer setup naturally anchors `slow` at the start of the second half for both cases,
 *    making the reversal and comparison logic uniform.)
 */
public class P64_PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // Step 1: Find the middle node using slow and fast pointers
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half of the list
        ListNode secondHalfHead = reverse(slow);
        ListNode p1 = head;
        ListNode p2 = secondHalfHead;

        // Step 3: Compare both halves for symmetry
        boolean isPal = true;
        while (p2 != null) {
            if (p1.val != p2.val) {
                isPal = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // Step 4: Restore the list structure (cleanup)
        reverse(secondHalfHead);

        return isPal;
    }

    private static ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);

        System.out.println("P64 Output: " + isPalindrome(head)); // Expected: true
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

## 13. INTERSECTION OF TWO LINKED LISTS (LeetCode 160)

**Class:** `P65_IntersectionOfTwoLinkedLists`
**Source:** [`P65_IntersectionOfTwoLinkedLists.java`](P65_IntersectionOfTwoLinkedLists.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[65 / 65] - INTERSECTION OF TWO LINKED LISTS (LeetCode 160)

PROBLEM STATEMENT:
Given the heads of two singly linked-lists `headA` and `headB`, return the node
at which the two lists intersect. If the two linked lists have no intersection, return `null`.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Hash Set Approach:
   - Traverse `headA` and store all node references in a `HashSet`. Then traverse `headB`
     and check if any node is already in the set.
   - Valid, but requires `O(m + n)` auxiliary space.

2. Optimal Two-Runner Path Equalizer Approach (O(m + n) Time | O(1) Space):
   - **The Core Insight:** Let list A have a unique prefix length `a` and list B have `b`,
     followed by a shared intersecting tail of length `c`.
   - Total length of path A is `a + c`, and path B is `b + c`.
   - If pointer `pA` traverses list A and then switches to `headB`, while pointer `pB` traverses
     list B and then switches to `headA`, both pointers will travel exactly `a + c + b` steps!
   - By equalizing the path lengths, both runners are guaranteed to land on the exact intersection node
     (or both hit `null` simultaneously if no intersection exists) at the end of their second pass.

COMPLEXITY:
- Time:  O(m + n) - At most two passes per pointer before meeting or concluding non-intersection.
- Space: O(1) - Constant auxiliary space using only two reference pointers.

EXAMPLE:
- List A: `4 -> 1 -> 8 -> 4 -> 5`
- List B: `5 -> 6 -> 1 -> 8 -> 4 -> 5`
- Intersection Node Value: `8`

VISUAL DRY RUN:
  - `pA` traverses list A, hits `null`, and redirects to `headB`.
  - `pB` traverses list B, hits `null`, and redirects to `headA`.
  - Because they switch paths, the length discrepancy between the two independent heads
    is perfectly cancelled out. They meet at node `8` simultaneously.

CRITICAL THINKING CHECKPOINTS:
1. Why does switching heads guarantee that `pA` and `pB` will eventually meet?
   (Mathematically, `(lengthA + lengthB)` equals `(lengthB + lengthA)`.
   Thus, both pointers travel the exact same cumulative distance before aligning at the intersection node.)
2. What happens if the two lists do not intersect at all?
   (Both pointers will reach the end of their second traversal (`null`) at the exact same iteration,
   terminating the loop and returning `null` safely.)

Traverse both lists; when a pointer reaches the end, switch to the other list's head
Returns either the intersecting node or null if no intersection exists
Expected: 8
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - `pA` traverses list A, hits `null`, and redirects to `headB`.
  - `pB` traverses list B, hits `null`, and redirects to `headA`.
  - Because they switch paths, the length discrepancy between the two independent heads
    is perfectly cancelled out. They meet at node `8` simultaneously.

CRITICAL THINKING CHECKPOINTS:
1. Why does switching heads guarantee that `pA` and `pB` will eventually meet?
   (Mathematically, `(lengthA + lengthB)` equals `(lengthB + lengthA)`.
   Thus, both pointers travel the exact same cumulative distance before aligning at the intersection node.)
2. What happens if the two lists do not intersect at all?
   (Both pointers will reach the end of their second traversal (`null`) at the exact same iteration,
   terminating the loop and returning `null` safely.)

Traverse both lists; when a pointer reaches the end, switch to the other list's head
Returns either the intersecting node or null if no intersection exists
Expected: 8
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m + n) - At most two passes per pointer before meeting or concluding non-intersection. |
| Space: O(1) - Constant auxiliary space using only two reference pointers. |

### Exact solution code

<details>
<summary>Open `P65_IntersectionOfTwoLinkedLists.java`</summary>

```java
package DSA.LinkedList;

/**
 * ============================================================================
 * [65 / 65] - INTERSECTION OF TWO LINKED LISTS (LeetCode 160)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given the heads of two singly linked-lists `headA` and `headB`, return the node
 * at which the two lists intersect. If the two linked lists have no intersection, return `null`.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Hash Set Approach:
 *    - Traverse `headA` and store all node references in a `HashSet`. Then traverse `headB`
 *      and check if any node is already in the set.
 *    - Valid, but requires `O(m + n)` auxiliary space.
 *
 * 2. Optimal Two-Runner Path Equalizer Approach (O(m + n) Time | O(1) Space):
 *    - **The Core Insight:** Let list A have a unique prefix length `a` and list B have `b`,
 *      followed by a shared intersecting tail of length `c`.
 *    - Total length of path A is `a + c`, and path B is `b + c`.
 *    - If pointer `pA` traverses list A and then switches to `headB`, while pointer `pB` traverses
 *      list B and then switches to `headA`, both pointers will travel exactly `a + c + b` steps!
 *    - By equalizing the path lengths, both runners are guaranteed to land on the exact intersection node
 *      (or both hit `null` simultaneously if no intersection exists) at the end of their second pass.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m + n) - At most two passes per pointer before meeting or concluding non-intersection.
 * - Space: O(1) - Constant auxiliary space using only two reference pointers.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - List A: `4 -> 1 -> 8 -> 4 -> 5`
 * - List B: `5 -> 6 -> 1 -> 8 -> 4 -> 5`
 * - Intersection Node Value: `8`
 *
 * VISUAL DRY RUN:
 *   - `pA` traverses list A, hits `null`, and redirects to `headB`.
 *   - `pB` traverses list B, hits `null`, and redirects to `headA`.
 *   - Because they switch paths, the length discrepancy between the two independent heads
 *     is perfectly cancelled out. They meet at node `8` simultaneously.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does switching heads guarantee that `pA` and `pB` will eventually meet?
 *    (Mathematically, `(lengthA + lengthB)` equals `(lengthB + lengthA)`.
 *    Thus, both pointers travel the exact same cumulative distance before aligning at the intersection node.)
 * 2. What happens if the two lists do not intersect at all?
 *    (Both pointers will reach the end of their second traversal (`null`) at the exact same iteration,
 *    terminating the loop and returning `null` safely.)
 */
public class P65_IntersectionOfTwoLinkedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode pA = headA;
        ListNode pB = headB;

        // Traverse both lists; when a pointer reaches the end, switch to the other list's head
        while (pA != pB) {
            pA = (pA == null) ? headB : pA.next;
            pB = (pB == null) ? headA : pB.next;
        }

        // Returns either the intersecting node or null if no intersection exists
        return pA;
    }

    public static void main(String[] args) {
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);

        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common;

        ListNode headB = new ListNode(5);
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common;

        ListNode intersection = getIntersectionNode(headA, headB);
        System.out.println("P65 Output: " + (intersection != null ? intersection.val : "null"));
        // Expected: 8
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
