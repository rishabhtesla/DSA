# JPMC Interview Problems: Visual Problem Guide

This directory contains **20 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Child directory guides

- [JPMC HR Interview Problems](HR/README.md)
- [JPMC Path Interview Problems](path/README.md)

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Add Two Numbers | [`AddTwoNumbers.java`](AddTwoNumbers.java) | Array, string, or simulation |
| 2 | Best Time to Buy and Sell Stock | [`BuySellStock.java`](BuySellStock.java) | Array, string, or simulation |
| 3 | Coin Change | [`CoinChange.java`](CoinChange.java) | Dynamic programming |
| 4 | Course Schedule | [`CourseSchedule.java`](CourseSchedule.java) | Array, string, or simulation |
| 5 | Group Anagrams | [`GroupAnagrams.java`](GroupAnagrams.java) | Array, string, or simulation |
| 6 | Kth Largest Element in an Array | [`KthLargestElement.java`](KthLargestElement.java) | Array, string, or simulation |
| 7 | Longest Substring Without Repeating Characters | [`LongestSubstring.java`](LongestSubstring.java) | Array, string, or simulation |
| 8 | Lowest Common Ancestor of a Binary Tree | [`LowestCommonAncestor.java`](LowestCommonAncestor.java) | Array, string, or simulation |
| 9 | LRU Cache (Least Recently Used) | [`LRUCache.java`](LRUCache.java) | Array, string, or simulation |
| 10 | Maximum Subarray | [`MaximumSubarray.java`](MaximumSubarray.java) | Dynamic programming |
| 11 | Maximum Subarray (Returning both Sum and Array) | [`MaximumSubarrayWithElements.java`](MaximumSubarrayWithElements.java) | Dynamic programming |
| 12 | Merge Intervals | [`MergeIntervals.java`](MergeIntervals.java) | Array, string, or simulation |
| 13 | Number of Islands | [`NumberOfIslands.java`](NumberOfIslands.java) | Array, string, or simulation |
| 14 | Product of Array Except Self | [`ProductExceptSelf.java`](ProductExceptSelf.java) | Array, string, or simulation |
| 15 | Insert Delete GetRandom O(1) | [`RandomizedSet.java`](RandomizedSet.java) | Array, string, or simulation |
| 16 | Search in Rotated Sorted Array | [`SearchRotatedArray.java`](SearchRotatedArray.java) | Binary search |
| 17 | 3Sum | [`ThreeSum.java`](ThreeSum.java) | Array, string, or simulation |
| 18 | Top K Frequent Elements | [`TopKFrequent.java`](TopKFrequent.java) | Array, string, or simulation |
| 19 | Trapping Rain Water | [`TrappingRainWater.java`](TrappingRainWater.java) | Array, string, or simulation |
| 20 | Valid Parentheses | [`ValidParentheses.java`](ValidParentheses.java) | Stack / monotonic stack |

---

## 1. Add Two Numbers

**Class:** `AddTwoNumbers`
**Source:** [`AddTwoNumbers.java`](AddTwoNumbers.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Add Two Numbers
You are given two non-empty linked lists representing two non-negative integers.
The digits are stored in reverse order, and each of their nodes contains a single digit.
Add the two numbers and return the sum as a linked list.

EXAMPLE:
Input: l1 = [2,4,3], l2 = [5,6,4]  (Represents 342 + 465)
Output: [7,0,8]                    (Represents 807)

LOGIC:
Traverse both linked lists simultaneously from left to right.
At each node, calculate the sum of the two digits plus any 'carry' from the previous step.
- The new node's value will be: sum % 10.
- The new carry will be: sum / 10.
Continue until both lists are exhausted AND the carry is 0.
Use a dummy head node to simplify list construction.

DRY RUN: l1 = [2,4,3], l2 = [5,6,4]
- Nodes: 2 + 5, carry=0. Sum = 7. Node=7, carry=0.
- Nodes: 4 + 6, carry=0. Sum = 10. Node=0, carry=1.
- Nodes: 3 + 4, carry=1. Sum = 8. Node=8, carry=0.
Result list: 7 -> 0 -> 8

COMPLEXITY: Time: O(max(N, M)) where N and M are the lengths of the lists. Space: O(max(N, M)) for output.

ADDITIONAL LEARNING NOTES:
A brute-force alternative converts both lists to numbers, which risks
overflow and still requires O(N+M) work; digit-by-digit addition is safer.
Examples: [0]+[0] -> [0], and [9,9]+[1] -> [0,0,1].
Invariant: every output node is the correct digit for the processed
position, and carry is the value passed to the next position. For the
main input, 2+5=7, then 4+6=10 writes 0/carry 1, and 3+4+1=8.
Questions: why must the final carry be processed, and what happens when
one list ends first?

Definition for singly-linked list.
Dummy head simplifies edge cases where the head changes
Output: Sum List: 7 0 8
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: l1 = [2,4,3], l2 = [5,6,4]
- Nodes: 2 + 5, carry=0. Sum = 7. Node=7, carry=0.
- Nodes: 4 + 6, carry=0. Sum = 10. Node=0, carry=1.
- Nodes: 3 + 4, carry=1. Sum = 8. Node=8, carry=0.
Result list: 7 -> 0 -> 8

COMPLEXITY: Time: O(max(N, M)) where N and M are the lengths of the lists. Space: O(max(N, M)) for output.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(max(N, M)) where N and M are the lengths of the lists. Space: O(max(N, M)) for output. |

### Exact solution code

<details>
<summary>Open `AddTwoNumbers.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Add Two Numbers
 * You are given two non-empty linked lists representing two non-negative integers.
 * The digits are stored in reverse order, and each of their nodes contains a single digit.
 * Add the two numbers and return the sum as a linked list.
 *
 * EXAMPLE:
 * Input: l1 = [2,4,3], l2 = [5,6,4]  (Represents 342 + 465)
 * Output: [7,0,8]                    (Represents 807)
 *
 * LOGIC:
 * Traverse both linked lists simultaneously from left to right.
 * At each node, calculate the sum of the two digits plus any 'carry' from the previous step.
 * - The new node's value will be: sum % 10.
 * - The new carry will be: sum / 10.
 * Continue until both lists are exhausted AND the carry is 0.
 * Use a dummy head node to simplify list construction.
 *
 * DRY RUN: l1 = [2,4,3], l2 = [5,6,4]
 * - Nodes: 2 + 5, carry=0. Sum = 7. Node=7, carry=0.
 * - Nodes: 4 + 6, carry=0. Sum = 10. Node=0, carry=1.
 * - Nodes: 3 + 4, carry=1. Sum = 8. Node=8, carry=0.
 * Result list: 7 -> 0 -> 8
 *
 * COMPLEXITY: Time: O(max(N, M)) where N and M are the lengths of the lists. Space: O(max(N, M)) for output.
 *
 * ADDITIONAL LEARNING NOTES:
 * A brute-force alternative converts both lists to numbers, which risks
 * overflow and still requires O(N+M) work; digit-by-digit addition is safer.
 * Examples: [0]+[0] -> [0], and [9,9]+[1] -> [0,0,1].
 * Invariant: every output node is the correct digit for the processed
 * position, and carry is the value passed to the next position. For the
 * main input, 2+5=7, then 4+6=10 writes 0/carry 1, and 3+4+1=8.
 * Questions: why must the final carry be processed, and what happens when
 * one list ends first?
 */
public class AddTwoNumbers {

    // Definition for singly-linked list.
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy head simplifies edge cases where the head changes
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;

            int sum = x + y + carry;
            carry = sum / 10;

            current.next = new ListNode(sum % 10);
            current = current.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummyHead.next;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        ListNode result = addTwoNumbers(l1, l2);
        System.out.print("Sum List: ");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
        // Output: Sum List: 7 0 8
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

## 2. Best Time to Buy and Sell Stock

**Class:** `BuySellStock`
**Source:** [`BuySellStock.java`](BuySellStock.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Best Time to Buy and Sell Stock
You are given an array prices where prices[i] is the price of a given stock on the ith day.
You want to maximize your profit by choosing a single day to buy one stock and choosing
a different day in the future to sell that stock.

EXAMPLE:
Input: prices = [7, 1, 5, 3, 6, 4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.

LOGIC:
We want to find the maximum difference between two numbers (prices[sell] - prices[buy])
where the sell day is AFTER the buy day.
As we iterate through the array, we keep track of the lowest price seen so far.
If we find a higher price, we calculate the profit and update the max profit.

DRY RUN: prices = [7, 1, 5, 3, 6, 4]
- Day 1 (7): minPrice = 7, maxProfit = 0
- Day 2 (1): minPrice = 1, maxProfit = 0 (1-7 is negative)
- Day 3 (5): minPrice = 1, profit = 5-1 = 4. maxProfit = 4
- Day 4 (3): minPrice = 1, profit = 3-1 = 2. maxProfit = 4
- Day 5 (6): minPrice = 1, profit = 6-1 = 5. maxProfit = 5
- Day 6 (4): minPrice = 1, profit = 4-1 = 3. maxProfit = 5
Result = 5.

COMPLEXITY: Time: O(N), Space: O(1)

ADDITIONAL LEARNING NOTES:
Buying and selling every pair is O(n^2); tracking the lowest price so far
gives O(n) time and O(1) space. Examples: [7,1,5,3,6,4] -> 5 and
[7,6,4,3,1] -> 0. Invariant: after day i, minPrice is the smallest
earlier price and bestProfit is the best completed trade. On the main
sequence, minPrice becomes 1, then selling at 5/6 updates best to 5.
Questions: why can the sell day never precede the buy day, and why is a
negative profit replaced by zero?

Update the minimum price encountered so far
If the current price yields a better profit, update maxProfit
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: prices = [7, 1, 5, 3, 6, 4]
- Day 1 (7): minPrice = 7, maxProfit = 0
- Day 2 (1): minPrice = 1, maxProfit = 0 (1-7 is negative)
- Day 3 (5): minPrice = 1, profit = 5-1 = 4. maxProfit = 4
- Day 4 (3): minPrice = 1, profit = 3-1 = 2. maxProfit = 4
- Day 5 (6): minPrice = 1, profit = 6-1 = 5. maxProfit = 5
- Day 6 (4): minPrice = 1, profit = 4-1 = 3. maxProfit = 5
Result = 5.

COMPLEXITY: Time: O(N), Space: O(1)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N), Space: O(1) |

### Exact solution code

<details>
<summary>Open `BuySellStock.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Best Time to Buy and Sell Stock
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * You want to maximize your profit by choosing a single day to buy one stock and choosing
 * a different day in the future to sell that stock.
 *
 * EXAMPLE:
 * Input: prices = [7, 1, 5, 3, 6, 4]
 * Output: 5
 * Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
 *
 * LOGIC:
 * We want to find the maximum difference between two numbers (prices[sell] - prices[buy])
 * where the sell day is AFTER the buy day.
 * As we iterate through the array, we keep track of the lowest price seen so far.
 * If we find a higher price, we calculate the profit and update the max profit.
 *
 * DRY RUN: prices = [7, 1, 5, 3, 6, 4]
 * - Day 1 (7): minPrice = 7, maxProfit = 0
 * - Day 2 (1): minPrice = 1, maxProfit = 0 (1-7 is negative)
 * - Day 3 (5): minPrice = 1, profit = 5-1 = 4. maxProfit = 4
 * - Day 4 (3): minPrice = 1, profit = 3-1 = 2. maxProfit = 4
 * - Day 5 (6): minPrice = 1, profit = 6-1 = 5. maxProfit = 5
 * - Day 6 (4): minPrice = 1, profit = 4-1 = 3. maxProfit = 5
 * Result = 5.
 *
 * COMPLEXITY: Time: O(N), Space: O(1)
 *
 * ADDITIONAL LEARNING NOTES:
 * Buying and selling every pair is O(n^2); tracking the lowest price so far
 * gives O(n) time and O(1) space. Examples: [7,1,5,3,6,4] -> 5 and
 * [7,6,4,3,1] -> 0. Invariant: after day i, minPrice is the smallest
 * earlier price and bestProfit is the best completed trade. On the main
 * sequence, minPrice becomes 1, then selling at 5/6 updates best to 5.
 * Questions: why can the sell day never precede the buy day, and why is a
 * negative profit replaced by zero?
 */
public class BuySellStock {
    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) return 0;

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            // Update the minimum price encountered so far
            if (price < minPrice) {
                minPrice = price;
            }
            // If the current price yields a better profit, update maxProfit
            else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum Profit: " + maxProfit(prices)); // Output: 5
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

## 3. Coin Change

**Class:** `CoinChange`
**Source:** [`CoinChange.java`](CoinChange.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Coin Change
You are given an integer array coins representing coins of different denominations
and an integer amount representing a total amount of money.
Return the fewest number of coins that you need to make up that amount.
If that amount of money cannot be made up, return -1.

EXAMPLE:
Input: coins = [1,2,5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1

LOGIC:
We use an array `dp` where dp[i] represents the minimum coins needed to make amount `i`.
We initialize the array with a dummy max value (amount + 1).
Base case: dp[0] = 0 (0 coins needed to make amount 0).
For each coin, and for every amount from the coin's value up to the target amount,
we check if using this coin results in fewer total coins than we previously calculated.
Formula: dp[i] = min(dp[i], dp[i - coin] + 1)

DRY RUN: coins = [1, 2], amount = 3
dp array initialized to: [0, 4, 4, 4] (size is amount + 1, max is 4)
- Coin = 1:
  dp[1] = min(dp[1], dp[1-1] + 1) -> min(4, 0+1) = 1
  dp[2] = min(dp[2], dp[2-1] + 1) -> min(4, 1+1) = 2
  dp[3] = min(dp[3], dp[3-1] + 1) -> min(4, 2+1) = 3
- Coin = 2:
  dp[2] = min(dp[2], dp[2-2] + 1) -> min(2, 0+1) = 1
  dp[3] = min(dp[3], dp[3-2] + 1) -> min(3, 1+1) = 2
Final dp array: [0, 1, 1, 2]. dp[3] is 2 (which is 2+1).

COMPLEXITY: Time: O(amount * N) where N is number of coins. Space: O(amount).

Initialize with a value strictly greater than any possible answer (amount + 1)
If the target amount is still amount + 1, it means it's unreachable
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: coins = [1, 2], amount = 3
dp array initialized to: [0, 4, 4, 4] (size is amount + 1, max is 4)
- Coin = 1:
  dp[1] = min(dp[1], dp[1-1] + 1) -> min(4, 0+1) = 1
  dp[2] = min(dp[2], dp[2-1] + 1) -> min(4, 1+1) = 2
  dp[3] = min(dp[3], dp[3-1] + 1) -> min(4, 2+1) = 3
- Coin = 2:
  dp[2] = min(dp[2], dp[2-2] + 1) -> min(2, 0+1) = 1
  dp[3] = min(dp[3], dp[3-2] + 1) -> min(3, 1+1) = 2
Final dp array: [0, 1, 1, 2]. dp[3] is 2 (which is 2+1).

COMPLEXITY: Time: O(amount * N) where N is number of coins. Space: O(amount).

Initialize with a value strictly greater than any possible answer (amount + 1)
If the target amount is still amount + 1, it means it's unreachable
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(amount * N) where N is number of coins. Space: O(amount). |

### Exact solution code

<details>
<summary>Open `CoinChange.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Coin Change
 * You are given an integer array coins representing coins of different denominations
 * and an integer amount representing a total amount of money.
 * Return the fewest number of coins that you need to make up that amount.
 * If that amount of money cannot be made up, return -1.
 *
 * EXAMPLE:
 * Input: coins = [1,2,5], amount = 11
 * Output: 3
 * Explanation: 11 = 5 + 5 + 1
 *
 * LOGIC:
 * We use an array `dp` where dp[i] represents the minimum coins needed to make amount `i`.
 * We initialize the array with a dummy max value (amount + 1).
 * Base case: dp[0] = 0 (0 coins needed to make amount 0).
 * For each coin, and for every amount from the coin's value up to the target amount,
 * we check if using this coin results in fewer total coins than we previously calculated.
 * Formula: dp[i] = min(dp[i], dp[i - coin] + 1)
 *
 * DRY RUN: coins = [1, 2], amount = 3
 * dp array initialized to: [0, 4, 4, 4] (size is amount + 1, max is 4)
 * - Coin = 1:
 *   dp[1] = min(dp[1], dp[1-1] + 1) -> min(4, 0+1) = 1
 *   dp[2] = min(dp[2], dp[2-1] + 1) -> min(4, 1+1) = 2
 *   dp[3] = min(dp[3], dp[3-1] + 1) -> min(4, 2+1) = 3
 * - Coin = 2:
 *   dp[2] = min(dp[2], dp[2-2] + 1) -> min(2, 0+1) = 1
 *   dp[3] = min(dp[3], dp[3-2] + 1) -> min(3, 1+1) = 2
 * Final dp array: [0, 1, 1, 2]. dp[3] is 2 (which is 2+1).
 *
 * COMPLEXITY: Time: O(amount * N) where N is number of coins. Space: O(amount).
 */
import java.util.Arrays;

public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];

        // Initialize with a value strictly greater than any possible answer (amount + 1)
        Arrays.fill(dp, amount + 1);
        dp[0] = 0; // 0 coins needed for amount 0

        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }

        // If the target amount is still amount + 1, it means it's unreachable
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println("Minimum coins required: " + coinChange(coins, amount)); // Output: 3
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

## 4. Course Schedule

**Class:** `CourseSchedule`
**Source:** [`CourseSchedule.java`](CourseSchedule.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Course Schedule
There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1.
You are given an array prerequisites where prerequisites[i] = [a, b] indicates that you
must take course b first if you want to take course a.
Return true if you can finish all courses. Otherwise, return false.

EXAMPLE:
Input: numCourses = 2, prerequisites = [[1,0]]
Output: true (Take 0, then 1).
Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
Output: false (Cycle detected. 1 requires 0, 0 requires 1).

LOGIC (Kahn's Algorithm / BFS):
1. Build a directed graph (Adjacency List) and an 'In-Degree' array (count of incoming edges).
2. Any node with an In-Degree of 0 has NO prerequisites. Add these to a Queue.
3. Process the queue: Remove a node, increment 'coursesTaken', and reduce the in-degree of its neighbors.
4. If a neighbor's in-degree hits 0, add it to the queue.
5. If 'coursesTaken' equals 'numCourses', there are no cycles. Return true.

DRY RUN: courses = 2, pre = [[1,0]] (0 -> 1)
- In-degrees: [0: 0, 1: 1]. AdjList: {0: [1]}
- Queue initialized with [0] (since in-degree is 0).
- Pop 0. coursesTaken = 1. Neighbor is 1. Reduce 1's in-degree to 0.
- Since 1's in-degree is 0, add to Queue.
- Pop 1. coursesTaken = 2. No neighbors.
- Queue empty. coursesTaken (2) == numCourses (2). Return true.

COMPLEXITY: Time: O(V + E) (Vertices + Edges). Space: O(V + E) for Graph and Arrays.

Learning supplement: brute-force permutations are exponential, whereas
Kahn's topological sort is O(V+E) time and O(V+E) space. Examples:
{@code [[1,0]] -> true} and {@code [[1,0],[0,1]] -> false}. Invariant:
every removed queue node has no remaining prerequisite. In the main trace,
0 leaves the queue first, lowers course 1's indegree to zero, and both
courses are processed. Ask why processedCount must equal numCourses.

Build Graph and In-Degree array
Add all courses with 0 prerequisites to the queue
Unlock neighbors
If the neighbor now has 0 prerequisites, it is ready to be taken
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: courses = 2, pre = [[1,0]] (0 -> 1)
- In-degrees: [0: 0, 1: 1]. AdjList: {0: [1]}
- Queue initialized with [0] (since in-degree is 0).
- Pop 0. coursesTaken = 1. Neighbor is 1. Reduce 1's in-degree to 0.
- Since 1's in-degree is 0, add to Queue.
- Pop 1. coursesTaken = 2. No neighbors.
- Queue empty. coursesTaken (2) == numCourses (2). Return true.

COMPLEXITY: Time: O(V + E) (Vertices + Edges). Space: O(V + E) for Graph and Arrays.

Learning supplement: brute-force permutations are exponential, whereas
Kahn's topological sort is O(V+E) time and O(V+E) space. Examples:
{@code [[1,0]] -> true} and {@code [[1,0],[0,1]] -> false}. Invariant:
every removed queue node has no remaining prerequisite. In the main trace,
0 leaves the queue first, lowers course 1's indegree to zero, and both
courses are processed. Ask why processedCount must equal numCourses.

Build Graph and In-Degree array
Add all courses with 0 prerequisites to the queue
Unlock neighbors
If the neighbor now has 0 prerequisites, it is ready to be taken
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(V + E) (Vertices + Edges). Space: O(V + E) for Graph and Arrays. |

### Exact solution code

<details>
<summary>Open `CourseSchedule.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Course Schedule
 * There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1.
 * You are given an array prerequisites where prerequisites[i] = [a, b] indicates that you
 * must take course b first if you want to take course a.
 * Return true if you can finish all courses. Otherwise, return false.
 *
 * EXAMPLE:
 * Input: numCourses = 2, prerequisites = [[1,0]]
 * Output: true (Take 0, then 1).
 * Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
 * Output: false (Cycle detected. 1 requires 0, 0 requires 1).
 *
 * LOGIC (Kahn's Algorithm / BFS):
 * 1. Build a directed graph (Adjacency List) and an 'In-Degree' array (count of incoming edges).
 * 2. Any node with an In-Degree of 0 has NO prerequisites. Add these to a Queue.
 * 3. Process the queue: Remove a node, increment 'coursesTaken', and reduce the in-degree of its neighbors.
 * 4. If a neighbor's in-degree hits 0, add it to the queue.
 * 5. If 'coursesTaken' equals 'numCourses', there are no cycles. Return true.
 *
 * DRY RUN: courses = 2, pre = [[1,0]] (0 -> 1)
 * - In-degrees: [0: 0, 1: 1]. AdjList: {0: [1]}
 * - Queue initialized with [0] (since in-degree is 0).
 * - Pop 0. coursesTaken = 1. Neighbor is 1. Reduce 1's in-degree to 0.
 * - Since 1's in-degree is 0, add to Queue.
 * - Pop 1. coursesTaken = 2. No neighbors.
 * - Queue empty. coursesTaken (2) == numCourses (2). Return true.
 *
 * COMPLEXITY: Time: O(V + E) (Vertices + Edges). Space: O(V + E) for Graph and Arrays.
 */
import java.util.*;

/**
 * Learning supplement: brute-force permutations are exponential, whereas
 * Kahn's topological sort is O(V+E) time and O(V+E) space. Examples:
 * {@code [[1,0]] -> true} and {@code [[1,0],[0,1]] -> false}. Invariant:
 * every removed queue node has no remaining prerequisite. In the main trace,
 * 0 leaves the queue first, lowers course 1's indegree to zero, and both
 * courses are processed. Ask why processedCount must equal numCourses.
 */
public class CourseSchedule {
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            adjList.add(new ArrayList<>());
        }

        // Build Graph and In-Degree array
        for (int[] pre : prerequisites) {
            int course = pre[0];
            int prerequisite = pre[1];
            adjList.get(prerequisite).add(course);
            inDegree[course]++;
        }

        // Add all courses with 0 prerequisites to the queue
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int coursesTaken = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            coursesTaken++;

            // Unlock neighbors
            for (int neighbor : adjList.get(current)) {
                inDegree[neighbor]--;
                // If the neighbor now has 0 prerequisites, it is ready to be taken
                if (inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return coursesTaken == numCourses;
    }

    public static void main(String[] args) {
        int[][] prerequisites = {{1, 0}, {0, 1}};
        System.out.println("Can finish courses? " + canFinish(2, prerequisites)); // Output: false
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

## 5. Group Anagrams

**Class:** `GroupAnagrams`
**Source:** [`GroupAnagrams.java`](GroupAnagrams.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Group Anagrams
Given an array of strings strs, group the anagrams together.
An Anagram is a word formed by rearranging the letters of a different word.

EXAMPLE:
Input: strs = ["eat","tea","tan","ate","nat","bat"]
Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

LOGIC:
Two words are anagrams if and only if their sorted character arrays are strictly equal.
"eat", "tea", "ate" all sort to exactly -> "aet".
We can use this sorted string as a Key in a HashMap.
The Value will be a List of original strings that map to that key.

DRY RUN: ["eat", "tea", "tan"]
- "eat" -> Sorts to "aet". Map: {"aet": ["eat"]}
- "tea" -> Sorts to "aet". Key exists! Add to list. Map: {"aet": ["eat", "tea"]}
- "tan" -> Sorts to "ant". Map: {"aet": ["eat", "tea"], "ant": ["tan"]}
Return the values of the map as a list of lists.

COMPLEXITY: Time: O(N * K log K) where N is the number of strings and K is max string length
(due to sorting each string). Space: O(N * K) to store the Map.

Learning supplement: pairwise comparison costs O(n^2 * L); canonical sorted
keys group words in O(n * L log L) time and O(nL) space. Examples:
{@code ["eat","tea","ate"] -> one group} and {@code ["a","b"] -> two}.
Invariant: equal keys are exactly the words in one anagram bucket. Dry run
for eat/tea/tan creates keys aet, aet, ant. Ask when a frequency key beats
sorting each word.

Convert to char array and sort it
Rebuild sorted string to use as a HashMap key
If the key doesn't exist, create an empty list for it
Add the ORIGINAL word to the appropriate group
Return a list containing all the grouped lists
Output: [[eat, tea, ate], [bat], [tan, nat]] (Order of inner lists may vary)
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
DRY RUN: ["eat", "tea", "tan"]
- "eat" -> Sorts to "aet". Map: {"aet": ["eat"]}
- "tea" -> Sorts to "aet". Key exists! Add to list. Map: {"aet": ["eat", "tea"]}
- "tan" -> Sorts to "ant". Map: {"aet": ["eat", "tea"], "ant": ["tan"]}
Return the values of the map as a list of lists.

COMPLEXITY: Time: O(N * K log K) where N is the number of strings and K is max string length
(due to sorting each string). Space: O(N * K) to store the Map.

Learning supplement: pairwise comparison costs O(n^2 * L); canonical sorted
keys group words in O(n * L log L) time and O(nL) space. Examples:
{@code ["eat","tea","ate"] -> one group} and {@code ["a","b"] -> two}.
Invariant: equal keys are exactly the words in one anagram bucket. Dry run
for eat/tea/tan creates keys aet, aet, ant. Ask when a frequency key beats
sorting each word.

Convert to char array and sort it
Rebuild sorted string to use as a HashMap key
If the key doesn't exist, create an empty list for it
Add the ORIGINAL word to the appropriate group
Return a list containing all the grouped lists
Output: [[eat, tea, ate], [bat], [tan, nat]] (Order of inner lists may vary)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N * K log K) where N is the number of strings and K is max string length |
| (due to sorting each string). Space: O(N * K) to store the Map. |

### Exact solution code

<details>
<summary>Open `GroupAnagrams.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Group Anagrams
 * Given an array of strings strs, group the anagrams together.
 * An Anagram is a word formed by rearranging the letters of a different word.
 *
 * EXAMPLE:
 * Input: strs = ["eat","tea","tan","ate","nat","bat"]
 * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 *
 * LOGIC:
 * Two words are anagrams if and only if their sorted character arrays are strictly equal.
 * "eat", "tea", "ate" all sort to exactly -> "aet".
 * We can use this sorted string as a Key in a HashMap.
 * The Value will be a List of original strings that map to that key.
 *
 * DRY RUN: ["eat", "tea", "tan"]
 * - "eat" -> Sorts to "aet". Map: {"aet": ["eat"]}
 * - "tea" -> Sorts to "aet". Key exists! Add to list. Map: {"aet": ["eat", "tea"]}
 * - "tan" -> Sorts to "ant". Map: {"aet": ["eat", "tea"], "ant": ["tan"]}
 * Return the values of the map as a list of lists.
 *
 * COMPLEXITY: Time: O(N * K log K) where N is the number of strings and K is max string length
 * (due to sorting each string). Space: O(N * K) to store the Map.
 */
import java.util.*;

/**
 * Learning supplement: pairwise comparison costs O(n^2 * L); canonical sorted
 * keys group words in O(n * L log L) time and O(nL) space. Examples:
 * {@code ["eat","tea","ate"] -> one group} and {@code ["a","b"] -> two}.
 * Invariant: equal keys are exactly the words in one anagram bucket. Dry run
 * for eat/tea/tan creates keys aet, aet, ant. Ask when a frequency key beats
 * sorting each word.
 */
public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) {
            // Convert to char array and sort it
            char[] characters = word.toCharArray();
            Arrays.sort(characters);

            // Rebuild sorted string to use as a HashMap key
            String sortedWord = new String(characters);

            // If the key doesn't exist, create an empty list for it
            if (!map.containsKey(sortedWord)) {
                map.put(sortedWord, new ArrayList<>());
            }

            // Add the ORIGINAL word to the appropriate group
            map.get(sortedWord).add(word);
        }

        // Return a list containing all the grouped lists
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Grouped Anagrams: " + groupAnagrams(strs));
        // Output: [[eat, tea, ate], [bat], [tan, nat]] (Order of inner lists may vary)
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

## 6. Kth Largest Element in an Array

**Class:** `KthLargestElement`
**Source:** [`KthLargestElement.java`](KthLargestElement.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Kth Largest Element in an Array
Given an integer array nums and an integer k, return the kth largest element in the array.
Note that it is the kth largest element in the sorted order, not the kth distinct element.

EXAMPLE:
Input: nums = [3,2,1,5,6,4], k = 2
Output: 5

LOGIC:
We use a Min-Heap (PriorityQueue in Java) of size K.
As we iterate through the array, we add elements to the heap.
If the heap size exceeds K, we remove the top element (which is the MINIMUM element in the heap).
By constantly removing the smallest elements, what remains in the heap are the K largest elements.
The top of the heap will be exactly the Kth largest element.

DRY RUN: nums = [3,2,1,5,6,4], k = 2
- Add 3: Heap = [3]
- Add 2: Heap = [2, 3]
- Add 1: Heap = [1, 2, 3] -> Size > 2, poll(). Heap = [2, 3]
- Add 5: Heap = [2, 3, 5] -> Size > 2, poll(). Heap = [3, 5]
- Add 6: Heap = [3, 5, 6] -> Size > 2, poll(). Heap = [5, 6]
- Add 4: Heap = [4, 5, 6] -> Size > 2, poll(). Heap = [5, 6]
End of loop. The top of the heap is 5.

COMPLEXITY: Time: O(N log K) (Much faster than O(N log N) sorting for small K). Space: O(K)

Learning supplement: sorting costs O(n log n); a size-k min-heap costs
O(n log k) and O(k) auxiliary space. Examples:
{@code [3,2,1,5,6,4], k=2 -> 5} and {@code [3,2,3,1,2,4,5], k=4 -> 4}.
Invariant: the heap contains the k largest values seen, so its root is the
kth largest. During the scan a larger candidate replaces that root. Ask
how duplicate values affect rank.

By default, PriorityQueue is a Min-Heap in Java
If the heap grows larger than k, evict the smallest element
The root of the min-heap is the kth largest element overall
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [3,2,1,5,6,4], k = 2
- Add 3: Heap = [3]
- Add 2: Heap = [2, 3]
- Add 1: Heap = [1, 2, 3] -> Size > 2, poll(). Heap = [2, 3]
- Add 5: Heap = [2, 3, 5] -> Size > 2, poll(). Heap = [3, 5]
- Add 6: Heap = [3, 5, 6] -> Size > 2, poll(). Heap = [5, 6]
- Add 4: Heap = [4, 5, 6] -> Size > 2, poll(). Heap = [5, 6]
End of loop. The top of the heap is 5.

COMPLEXITY: Time: O(N log K) (Much faster than O(N log N) sorting for small K). Space: O(K)

Learning supplement: sorting costs O(n log n); a size-k min-heap costs
O(n log k) and O(k) auxiliary space. Examples:
{@code [3,2,1,5,6,4], k=2 -> 5} and {@code [3,2,3,1,2,4,5], k=4 -> 4}.
Invariant: the heap contains the k largest values seen, so its root is the
kth largest. During the scan a larger candidate replaces that root. Ask
how duplicate values affect rank.

By default, PriorityQueue is a Min-Heap in Java
If the heap grows larger than k, evict the smallest element
The root of the min-heap is the kth largest element overall
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N log K) (Much faster than O(N log N) sorting for small K). Space: O(K) |

### Exact solution code

<details>
<summary>Open `KthLargestElement.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Kth Largest Element in an Array
 * Given an integer array nums and an integer k, return the kth largest element in the array.
 * Note that it is the kth largest element in the sorted order, not the kth distinct element.
 *
 * EXAMPLE:
 * Input: nums = [3,2,1,5,6,4], k = 2
 * Output: 5
 *
 * LOGIC:
 * We use a Min-Heap (PriorityQueue in Java) of size K.
 * As we iterate through the array, we add elements to the heap.
 * If the heap size exceeds K, we remove the top element (which is the MINIMUM element in the heap).
 * By constantly removing the smallest elements, what remains in the heap are the K largest elements.
 * The top of the heap will be exactly the Kth largest element.
 *
 * DRY RUN: nums = [3,2,1,5,6,4], k = 2
 * - Add 3: Heap = [3]
 * - Add 2: Heap = [2, 3]
 * - Add 1: Heap = [1, 2, 3] -> Size > 2, poll(). Heap = [2, 3]
 * - Add 5: Heap = [2, 3, 5] -> Size > 2, poll(). Heap = [3, 5]
 * - Add 6: Heap = [3, 5, 6] -> Size > 2, poll(). Heap = [5, 6]
 * - Add 4: Heap = [4, 5, 6] -> Size > 2, poll(). Heap = [5, 6]
 * End of loop. The top of the heap is 5.
 *
 * COMPLEXITY: Time: O(N log K) (Much faster than O(N log N) sorting for small K). Space: O(K)
 */
import java.util.PriorityQueue;

/**
 * Learning supplement: sorting costs O(n log n); a size-k min-heap costs
 * O(n log k) and O(k) auxiliary space. Examples:
 * {@code [3,2,1,5,6,4], k=2 -> 5} and {@code [3,2,3,1,2,4,5], k=4 -> 4}.
 * Invariant: the heap contains the k largest values seen, so its root is the
 * kth largest. During the scan a larger candidate replaces that root. Ask
 * how duplicate values affect rank.
 */
public class KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        // By default, PriorityQueue is a Min-Heap in Java
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.add(num);

            // If the heap grows larger than k, evict the smallest element
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // The root of the min-heap is the kth largest element overall
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println("Kth largest element: " + findKthLargest(nums, k)); // Output: 5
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

## 7. Longest Substring Without Repeating Characters

**Class:** `LongestSubstring`
**Source:** [`LongestSubstring.java`](LongestSubstring.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Longest Substring Without Repeating Characters
Given a string s, find the length of the longest substring without repeating characters.

EXAMPLE:
Input: s = "abcabcbb"
Output: 3 (The answer is "abc")

LOGIC:
Use a Sliding Window approach with a HashSet (or boolean array).
Maintain two pointers, 'left' and 'right', both starting at 0.
Expand the window by moving 'right' and adding characters to the Set.
If the character at 'right' is ALREADY in the Set, we have a duplicate.
We must shrink the window by removing the character at 'left', moving 'left' forward
until the duplicate is removed from the Set.
Update the max length at each valid step.

DRY RUN: s = "abca"
- right = 0 ('a'): Add 'a' to set. Set = [a]. Max = 1.
- right = 1 ('b'): Add 'b' to set. Set = [a,b]. Max = 2.
- right = 2 ('c'): Add 'c' to set. Set = [a,b,c]. Max = 3.
- right = 3 ('a'): 'a' is already in set!
    -> Remove s.charAt(left) ('a') from set, left++. Set = [b,c].
    -> Now add new 'a'. Set = [b,c,a]. Max = max(3, 3) = 3.

COMPLEXITY: Time: O(N) (Each char visited at most twice). Space: O(min(M, N)) for the Set.

Learning supplement: enumerating all substrings is O(n^2); the last-seen
index window is O(n) time and O(n) space. Examples:
{@code "abcabcbb" -> 3} and {@code "bbbbb" -> 1}. Invariant: the active
window has no duplicate character. For the main scan, a repeated character
moves left just beyond its previous index. Ask why left never moves back.

If duplicate found, shrink window from the left
Add current character and calculate length
Output: 3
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
DRY RUN: s = "abca"
- right = 0 ('a'): Add 'a' to set. Set = [a]. Max = 1.
- right = 1 ('b'): Add 'b' to set. Set = [a,b]. Max = 2.
- right = 2 ('c'): Add 'c' to set. Set = [a,b,c]. Max = 3.
- right = 3 ('a'): 'a' is already in set!
    -> Remove s.charAt(left) ('a') from set, left++. Set = [b,c].
    -> Now add new 'a'. Set = [b,c,a]. Max = max(3, 3) = 3.

COMPLEXITY: Time: O(N) (Each char visited at most twice). Space: O(min(M, N)) for the Set.

Learning supplement: enumerating all substrings is O(n^2); the last-seen
index window is O(n) time and O(n) space. Examples:
{@code "abcabcbb" -> 3} and {@code "bbbbb" -> 1}. Invariant: the active
window has no duplicate character. For the main scan, a repeated character
moves left just beyond its previous index. Ask why left never moves back.

If duplicate found, shrink window from the left
Add current character and calculate length
Output: 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N) (Each char visited at most twice). Space: O(min(M, N)) for the Set. |

### Exact solution code

<details>
<summary>Open `LongestSubstring.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Longest Substring Without Repeating Characters
 * Given a string s, find the length of the longest substring without repeating characters.
 *
 * EXAMPLE:
 * Input: s = "abcabcbb"
 * Output: 3 (The answer is "abc")
 *
 * LOGIC:
 * Use a Sliding Window approach with a HashSet (or boolean array).
 * Maintain two pointers, 'left' and 'right', both starting at 0.
 * Expand the window by moving 'right' and adding characters to the Set.
 * If the character at 'right' is ALREADY in the Set, we have a duplicate.
 * We must shrink the window by removing the character at 'left', moving 'left' forward
 * until the duplicate is removed from the Set.
 * Update the max length at each valid step.
 *
 * DRY RUN: s = "abca"
 * - right = 0 ('a'): Add 'a' to set. Set = [a]. Max = 1.
 * - right = 1 ('b'): Add 'b' to set. Set = [a,b]. Max = 2.
 * - right = 2 ('c'): Add 'c' to set. Set = [a,b,c]. Max = 3.
 * - right = 3 ('a'): 'a' is already in set!
 *     -> Remove s.charAt(left) ('a') from set, left++. Set = [b,c].
 *     -> Now add new 'a'. Set = [b,c,a]. Max = max(3, 3) = 3.
 *
 * COMPLEXITY: Time: O(N) (Each char visited at most twice). Space: O(min(M, N)) for the Set.
 */
import java.util.HashSet;
import java.util.Set;

/**
 * Learning supplement: enumerating all substrings is O(n^2); the last-seen
 * index window is O(n) time and O(n) space. Examples:
 * {@code "abcabcbb" -> 3} and {@code "bbbbb" -> 1}. Invariant: the active
 * window has no duplicate character. For the main scan, a repeated character
 * moves left just beyond its previous index. Ask why left never moves back.
 */
public class LongestSubstring {
    public static int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxLength = 0;
        Set<Character> window = new HashSet<>();

        while (right < s.length()) {
            char currentChar = s.charAt(right);

            // If duplicate found, shrink window from the left
            while (window.contains(currentChar)) {
                window.remove(s.charAt(left));
                left++;
            }

            // Add current character and calculate length
            window.add(currentChar);
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("Longest substring length: " + lengthOfLongestSubstring(s));
        // Output: 3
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

## 8. Lowest Common Ancestor of a Binary Tree

**Class:** `LowestCommonAncestor`
**Source:** [`LowestCommonAncestor.java`](LowestCommonAncestor.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Lowest Common Ancestor of a Binary Tree
Given a binary tree, find the lowest common ancestor (LCA) of two given nodes p and q.
The LCA is the lowest node in T that has both p and q as descendants
(where we allow a node to be a descendant of itself).

EXAMPLE:
Input: root = [3,5,1,6,2,0,8], p = 5, q = 1
Output: 3 (Node 3 is the lowest node containing both 5 and 1)

LOGIC:
We traverse the tree using DFS.
1. Base case: If the current root is null, or it matches p or q, return the root.
   (This means we found one of the targets).
2. Recursively search the left subtree and right subtree.
3. If BOTH left and right recursive calls return a non-null value, it means p is in one
   subtree and q is in the other. Thus, the current root IS the lowest common ancestor!
4. If only one side returns a non-null value, it means both nodes are on that side.
   Return that non-null value up the stack.

COMPLEXITY: Time: O(N) to visit all nodes. Space: O(H) where H is the height of the tree (Call stack).

Learning supplement: a parent-map solution uses O(N) space; DFS uses O(H)
stack space and O(N) time. Examples: root [3,5,1], p=5,q=1 -> 3 and
p=5,q=6 -> 5. Invariant: each recursive result is null or the target/LCA
found in that subtree. The main left/right calls return 5 and 1, so 3 is
selected. Ask what the method assumes when one target is absent.

Definition for a binary tree node.
Base case: root is null, or we found p, or we found q.
Search left and right subtrees
If both left and right are NOT null, p and q are on different sides.
This root is the lowest common ancestor.
Otherwise, return the non-null result (meaning both nodes are in the same subtree)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete recursion trace:

Tree:
        3
       / \
      5   1
     / \
    6   2

call(root=3):
  left subtree returns 5 because it contains p=5
  right subtree returns 1 because it contains q=1
  both results are non-null -> return node 3

result: LCA(5, 1) = 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N) to visit all nodes. Space: O(H) where H is the height of the tree (Call stack). |

### Exact solution code

<details>
<summary>Open `LowestCommonAncestor.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Lowest Common Ancestor of a Binary Tree
 * Given a binary tree, find the lowest common ancestor (LCA) of two given nodes p and q.
 * The LCA is the lowest node in T that has both p and q as descendants
 * (where we allow a node to be a descendant of itself).
 *
 * EXAMPLE:
 * Input: root = [3,5,1,6,2,0,8], p = 5, q = 1
 * Output: 3 (Node 3 is the lowest node containing both 5 and 1)
 *
 * LOGIC:
 * We traverse the tree using DFS.
 * 1. Base case: If the current root is null, or it matches p or q, return the root.
 *    (This means we found one of the targets).
 * 2. Recursively search the left subtree and right subtree.
 * 3. If BOTH left and right recursive calls return a non-null value, it means p is in one
 *    subtree and q is in the other. Thus, the current root IS the lowest common ancestor!
 * 4. If only one side returns a non-null value, it means both nodes are on that side.
 *    Return that non-null value up the stack.
 *
 * COMPLEXITY: Time: O(N) to visit all nodes. Space: O(H) where H is the height of the tree (Call stack).
 */
/**
 * Learning supplement: a parent-map solution uses O(N) space; DFS uses O(H)
 * stack space and O(N) time. Examples: root [3,5,1], p=5,q=1 -> 3 and
 * p=5,q=6 -> 5. Invariant: each recursive result is null or the target/LCA
 * found in that subtree. The main left/right calls return 5 and 1, so 3 is
 * selected. Ask what the method assumes when one target is absent.
 */
public class LowestCommonAncestor {

    // Definition for a binary tree node.
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case: root is null, or we found p, or we found q.
        if (root == null || root == p || root == q) {
            return root;
        }

        // Search left and right subtrees
        TreeNode leftResult = lowestCommonAncestor(root.left, p, q);
        TreeNode rightResult = lowestCommonAncestor(root.right, p, q);

        // If both left and right are NOT null, p and q are on different sides.
        // This root is the lowest common ancestor.
        if (leftResult != null && rightResult != null) {
            return root;
        }

        // Otherwise, return the non-null result (meaning both nodes are in the same subtree)
        return leftResult != null ? leftResult : rightResult;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        TreeNode p = new TreeNode(5);
        TreeNode q = new TreeNode(1);
        root.left = p;
        root.right = q;
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        TreeNode lca = lowestCommonAncestor(root, p, q);
        System.out.println("Lowest Common Ancestor: " + lca.val); // Output: 3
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

## 9. LRU Cache (Least Recently Used)

**Class:** `LRUCache`
**Source:** [`LRUCache.java`](LRUCache.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: LRU Cache (Least Recently Used)
Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
Implement the LRUCache class:
- LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
- int get(int key) Return the value of the key if the key exists, otherwise return -1.
- void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair.
  If the number of keys exceeds the capacity, evict the least recently used key.
Both operations must be O(1) time complexity.

LOGIC:
We need O(1) access (HashMap) and O(1) deletion/insertion at ends (Doubly Linked List).
- HashMap maps Key -> Node in the Linked List.
- The Doubly Linked List keeps track of usage.
  - Most Recently Used (MRU) goes right after a dummy HEAD.
  - Least Recently Used (LRU) goes right before a dummy TAIL.
Every time a node is read or written, we remove it from its current position and move it to HEAD.
If capacity is exceeded, we remove the node right before TAIL and delete it from the Map.

COMPLEXITY: Time: O(1) for get and put, Space: O(capacity)

Learning supplement: a map alone cannot track recency and a list alone
cannot locate keys in O(1); combining a map with a doubly linked list gives
O(1) get/put and O(capacity) space. Examples: capacity 2, put(1,10),
put(2,20), get(1)->10, put(3,30), get(2)->-1; capacity 1, put(1,1),
put(2,2) evicts 1. Invariant: list order is MRU to LRU and every map entry
points to its list node. Ask why both get and update move a node to the
front.

Internal class for Doubly Linked List nodes
Dummy head and tail to avoid null checks during insertion/deletion
Move a node to the front (right after head) -> marks it as MRU
Remove a node from the linked list
It was accessed, so it becomes the Most Recently Used.
Cache is full, remove the LRU node (node just before tail)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete cache/list trace (capacity = 2):

| operation | MRU -> LRU list | map keys | result |
|---|---|---|---|
| put(1,10) | 1:10 | {1} | insert |
| put(2,20) | 2:20 -> 1:10 | {1,2} | insert |
| get(1) | 1:10 -> 2:20 | {1,2} | 10; move 1 to front |
| put(3,30) | 3:30 -> 1:10 | {1,3} | evict 2 from tail |
| get(2) | 3:30 -> 1:10 | {1,3} | -1 |

The map finds a node in O(1); the doubly linked list changes its position in O(1).
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Both operations must be O(1) time complexity. |
| COMPLEXITY: Time: O(1) for get and put, Space: O(capacity) |

### Exact solution code

<details>
<summary>Open `LRUCache.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: LRU Cache (Least Recently Used)
 * Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
 * Implement the LRUCache class:
 * - LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
 * - int get(int key) Return the value of the key if the key exists, otherwise return -1.
 * - void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair.
 *   If the number of keys exceeds the capacity, evict the least recently used key.
 * Both operations must be O(1) time complexity.
 *
 * LOGIC:
 * We need O(1) access (HashMap) and O(1) deletion/insertion at ends (Doubly Linked List).
 * - HashMap maps Key -> Node in the Linked List.
 * - The Doubly Linked List keeps track of usage.
 *   - Most Recently Used (MRU) goes right after a dummy HEAD.
 *   - Least Recently Used (LRU) goes right before a dummy TAIL.
 * Every time a node is read or written, we remove it from its current position and move it to HEAD.
 * If capacity is exceeded, we remove the node right before TAIL and delete it from the Map.
 *
 * COMPLEXITY: Time: O(1) for get and put, Space: O(capacity)
 */
import java.util.HashMap;
import java.util.Map;

/**
 * Learning supplement: a map alone cannot track recency and a list alone
 * cannot locate keys in O(1); combining a map with a doubly linked list gives
 * O(1) get/put and O(capacity) space. Examples: capacity 2, put(1,10),
 * put(2,20), get(1)->10, put(3,30), get(2)->-1; capacity 1, put(1,1),
 * put(2,2) evicts 1. Invariant: list order is MRU to LRU and every map entry
 * points to its list node. Ask why both get and update move a node to the
 * front.
 */
public class LRUCache {

    // Internal class for Doubly Linked List nodes
    class Node {
        int key;
        int value;
        Node prev;
        Node next;
        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();

        // Dummy head and tail to avoid null checks during insertion/deletion
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    // Move a node to the front (right after head) -> marks it as MRU
    private void addNodeToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // Remove a node from the linked list
    private void removeNode(Node node) {
        Node prevNode = node.prev;
        Node nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) return -1;

        Node node = cache.get(key);
        // It was accessed, so it becomes the Most Recently Used.
        removeNode(node);
        addNodeToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            Node existingNode = cache.get(key);
            existingNode.value = value;
            removeNode(existingNode);
            addNodeToFront(existingNode);
        } else {
            if (cache.size() >= capacity) {
                // Cache is full, remove the LRU node (node just before tail)
                Node lruNode = tail.prev;
                removeNode(lruNode);
                cache.remove(lruNode.key);
            }
            Node newNode = new Node(key, value);
            cache.put(key, newNode);
            addNodeToFront(newNode);
        }
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2); // Capacity is 2
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println("Get 1: " + cache.get(1)); // Returns 10 (1 is now MRU)
        cache.put(3, 30); // Evicts key 2 (LRU)
        System.out.println("Get 2: " + cache.get(2)); // Returns -1 (not found)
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

## 10. Maximum Subarray

**Class:** `MaximumSubarray`
**Source:** [`MaximumSubarray.java`](MaximumSubarray.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Maximum Subarray
Given an integer array nums, find the contiguous subarray (containing at least one number)
which has the largest sum and return its sum.

EXAMPLE:
Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum = 6.

LOGIC (Kadane's Algorithm):
Keep a running sum of the current subarray.
If the current running sum drops below 0, it is actively dragging down any future numbers,
so we discard it and reset the running sum to the current number.
At every step, we update our global maximum sum.

DRY RUN: nums = [-2, 1, -3, 4, -1, 2]
- i=0 (-2): currentSum = max(-2, -2) = -2. globalMax = -2
- i=1 (1):  currentSum = max(1, -2+1) = 1. globalMax = max(-2, 1) = 1
- i=2 (-3): currentSum = max(-3, 1-3) = -2. globalMax = max(1, -2) = 1
- i=3 (4):  currentSum = max(4, -2+4) = 4. globalMax = max(1, 4) = 4
- i=4 (-1): currentSum = max(-1, 4-1) = 3. globalMax = max(4, 3) = 4
- i=5 (2):  currentSum = max(2, 3+2) = 5. globalMax = max(4, 5) = 5
Result = 5.

COMPLEXITY: Time: O(N), Space: O(1)

Learning supplement: all subarrays cost O(n^2); Kadane's state is O(n) time
and O(1) space. Examples: {@code [-2,1,-3,4,-1,2,1,-5,4] -> 6} and
{@code [-3,-2,-1] -> -1}. Invariant: currentSum is the best subarray ending
here and bestSum is the global best. The main streak [4,-1,2,1] reaches 6.
Ask why all-negative input cannot return zero.

Should we start a new subarray at current element,
or add the current element to the existing subarray?
Update the maximum sum seen so far
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [-2, 1, -3, 4, -1, 2]
- i=0 (-2): currentSum = max(-2, -2) = -2. globalMax = -2
- i=1 (1):  currentSum = max(1, -2+1) = 1. globalMax = max(-2, 1) = 1
- i=2 (-3): currentSum = max(-3, 1-3) = -2. globalMax = max(1, -2) = 1
- i=3 (4):  currentSum = max(4, -2+4) = 4. globalMax = max(1, 4) = 4
- i=4 (-1): currentSum = max(-1, 4-1) = 3. globalMax = max(4, 3) = 4
- i=5 (2):  currentSum = max(2, 3+2) = 5. globalMax = max(4, 5) = 5
Result = 5.

COMPLEXITY: Time: O(N), Space: O(1)

Learning supplement: all subarrays cost O(n^2); Kadane's state is O(n) time
and O(1) space. Examples: {@code [-2,1,-3,4,-1,2,1,-5,4] -> 6} and
{@code [-3,-2,-1] -> -1}. Invariant: currentSum is the best subarray ending
here and bestSum is the global best. The main streak [4,-1,2,1] reaches 6.
Ask why all-negative input cannot return zero.

Should we start a new subarray at current element,
or add the current element to the existing subarray?
Update the maximum sum seen so far
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N), Space: O(1) |

### Exact solution code

<details>
<summary>Open `MaximumSubarray.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Maximum Subarray
 * Given an integer array nums, find the contiguous subarray (containing at least one number)
 * which has the largest sum and return its sum.
 *
 * EXAMPLE:
 * Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
 * Output: 6
 * Explanation: The subarray [4,-1,2,1] has the largest sum = 6.
 *
 * LOGIC (Kadane's Algorithm):
 * Keep a running sum of the current subarray.
 * If the current running sum drops below 0, it is actively dragging down any future numbers,
 * so we discard it and reset the running sum to the current number.
 * At every step, we update our global maximum sum.
 *
 * DRY RUN: nums = [-2, 1, -3, 4, -1, 2]
 * - i=0 (-2): currentSum = max(-2, -2) = -2. globalMax = -2
 * - i=1 (1):  currentSum = max(1, -2+1) = 1. globalMax = max(-2, 1) = 1
 * - i=2 (-3): currentSum = max(-3, 1-3) = -2. globalMax = max(1, -2) = 1
 * - i=3 (4):  currentSum = max(4, -2+4) = 4. globalMax = max(1, 4) = 4
 * - i=4 (-1): currentSum = max(-1, 4-1) = 3. globalMax = max(4, 3) = 4
 * - i=5 (2):  currentSum = max(2, 3+2) = 5. globalMax = max(4, 5) = 5
 * Result = 5.
 *
 * COMPLEXITY: Time: O(N), Space: O(1)
 */
/**
 * Learning supplement: all subarrays cost O(n^2); Kadane's state is O(n) time
 * and O(1) space. Examples: {@code [-2,1,-3,4,-1,2,1,-5,4] -> 6} and
 * {@code [-3,-2,-1] -> -1}. Invariant: currentSum is the best subarray ending
 * here and bestSum is the global best. The main streak [4,-1,2,1] reaches 6.
 * Ask why all-negative input cannot return zero.
 */
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int currentSum = nums[0];
        int globalMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Should we start a new subarray at current element,
            // or add the current element to the existing subarray?
            currentSum = Math.max(nums[i], currentSum + nums[i]);

            // Update the maximum sum seen so far
            globalMax = Math.max(globalMax, currentSum);
        }

        return globalMax;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum Subarray Sum: " + maxSubArray(nums)); // Output: 6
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

## 11. Maximum Subarray (Returning both Sum and Array)

**Class:** `MaximumSubarrayWithElements`
**Source:** [`MaximumSubarrayWithElements.java`](MaximumSubarrayWithElements.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Maximum Subarray (Returning both Sum and Array)
Given an integer array nums, find the contiguous subarray which has the
largest sum, and return BOTH its sum and the actual subarray.

EXAMPLE:
Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: Sum = 6, Subarray = [4, -1, 2, 1]

LOGIC (Modified Kadane's Algorithm):
1. Track indices: `tempStart` (start of the currently evaluated subarray),
   `bestStart` (start of the historical best subarray), and `bestEnd` (end of historical best).
2. If adding the current number to the `currentSum` results in a value LESS than the current
   number itself, it means the old `currentSum` was negative. We discard the old subarray,
   start fresh at the current index, and update `tempStart`.
3. Whenever `currentSum` exceeds `globalMax`, we update `globalMax` AND lock in our
   `bestStart` (which takes the value of `tempStart`) and `bestEnd` (current index `i`).
4. Finally, use Arrays.copyOfRange() to extract the subarray using bestStart and bestEnd.

DRY RUN: nums = [-2, 1, -3, 4]
Init: currentSum=-2, globalMax=-2, tempStart=0, bestStart=0, bestEnd=0
- i=1 (val 1): 1 > -2+1. (Old sum dragged us down).
               currentSum = 1, tempStart = 1.
               currentSum(1) > globalMax(-2) -> globalMax=1, bestStart=1, bestEnd=1
- i=2 (val-3): -3 < 1-3. (Old sum is helping).
               currentSum = -2.
               No new globalMax.
- i=3 (val 4): 4 > -2+4. (Old sum dragged us down).
               currentSum = 4, tempStart = 3.
               currentSum(4) > globalMax(1) -> globalMax=4, bestStart=3, bestEnd=3
Result: Max=4, Array from index 3 to 3 -> [4]

COMPLEXITY: Time: O(N), Space: O(N) (To store the returned subarray slice)

Learning supplement: enumerate boundaries for O(n^2), or track Kadane
boundaries in O(n) time and O(1) auxiliary space. Examples:
{@code [4,-1,2,1] -> sum 6, values [4,-1,2,1]} and
{@code [-2,-1] -> sum -1, values [-1]}. Invariant: current start/sum is
the best suffix and best start/end is the best global range. Ask how ties
should be resolved.

Custom wrapper class to return multiple values cleanly
Edge case handling
Pointers for tracking the subarray boundaries
If the current element ALONE is strictly greater than the accumulated sum + current element,
it means the accumulated sum was negative. Throw it away and start a new streak.
If this current streak is the best we've seen so far, lock in the boundaries
Extract the actual elements from the original array
Note: Arrays.copyOfRange's third parameter is EXCLUSIVE, so we do bestEnd + 1
Output: Maximum Subarray Sum: 6
Output: Actual Subarray: [4, -1, 2, 1]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [-2, 1, -3, 4]
Init: currentSum=-2, globalMax=-2, tempStart=0, bestStart=0, bestEnd=0
- i=1 (val 1): 1 > -2+1. (Old sum dragged us down).
               currentSum = 1, tempStart = 1.
               currentSum(1) > globalMax(-2) -> globalMax=1, bestStart=1, bestEnd=1
- i=2 (val-3): -3 < 1-3. (Old sum is helping).
               currentSum = -2.
               No new globalMax.
- i=3 (val 4): 4 > -2+4. (Old sum dragged us down).
               currentSum = 4, tempStart = 3.
               currentSum(4) > globalMax(1) -> globalMax=4, bestStart=3, bestEnd=3
Result: Max=4, Array from index 3 to 3 -> [4]

COMPLEXITY: Time: O(N), Space: O(N) (To store the returned subarray slice)

Learning supplement: enumerate boundaries for O(n^2), or track Kadane
boundaries in O(n) time and O(1) auxiliary space. Examples:
{@code [4,-1,2,1] -> sum 6, values [4,-1,2,1]} and
{@code [-2,-1] -> sum -1, values [-1]}. Invariant: current start/sum is
the best suffix and best start/end is the best global range. Ask how ties
should be resolved.

Custom wrapper class to return multiple values cleanly
Edge case handling
Pointers for tracking the subarray boundaries
If the current element ALONE is strictly greater than the accumulated sum + current element,
it means the accumulated sum was negative. Throw it away and start a new streak.
If this current streak is the best we've seen so far, lock in the boundaries
Extract the actual elements from the original array
Note: Arrays.copyOfRange's third parameter is EXCLUSIVE, so we do bestEnd + 1
Output: Maximum Subarray Sum: 6
Output: Actual Subarray: [4, -1, 2, 1]
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N), Space: O(N) (To store the returned subarray slice) |

### Exact solution code

<details>
<summary>Open `MaximumSubarrayWithElements.java`</summary>

```java
package DSA.JPMC;

import java.util.Arrays;

/**
 * PROBLEM: Maximum Subarray (Returning both Sum and Array)
 * Given an integer array nums, find the contiguous subarray which has the
 * largest sum, and return BOTH its sum and the actual subarray.
 *
 * EXAMPLE:
 * Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
 * Output: Sum = 6, Subarray = [4, -1, 2, 1]
 *
 * LOGIC (Modified Kadane's Algorithm):
 * 1. Track indices: `tempStart` (start of the currently evaluated subarray),
 *    `bestStart` (start of the historical best subarray), and `bestEnd` (end of historical best).
 * 2. If adding the current number to the `currentSum` results in a value LESS than the current
 *    number itself, it means the old `currentSum` was negative. We discard the old subarray,
 *    start fresh at the current index, and update `tempStart`.
 * 3. Whenever `currentSum` exceeds `globalMax`, we update `globalMax` AND lock in our
 *    `bestStart` (which takes the value of `tempStart`) and `bestEnd` (current index `i`).
 * 4. Finally, use Arrays.copyOfRange() to extract the subarray using bestStart and bestEnd.
 *
 * DRY RUN: nums = [-2, 1, -3, 4]
 * Init: currentSum=-2, globalMax=-2, tempStart=0, bestStart=0, bestEnd=0
 * - i=1 (val 1): 1 > -2+1. (Old sum dragged us down).
 *                currentSum = 1, tempStart = 1.
 *                currentSum(1) > globalMax(-2) -> globalMax=1, bestStart=1, bestEnd=1
 * - i=2 (val-3): -3 < 1-3. (Old sum is helping).
 *                currentSum = -2.
 *                No new globalMax.
 * - i=3 (val 4): 4 > -2+4. (Old sum dragged us down).
 *                currentSum = 4, tempStart = 3.
 *                currentSum(4) > globalMax(1) -> globalMax=4, bestStart=3, bestEnd=3
 * Result: Max=4, Array from index 3 to 3 -> [4]
 *
 * COMPLEXITY: Time: O(N), Space: O(N) (To store the returned subarray slice)
 */
/**
 * Learning supplement: enumerate boundaries for O(n^2), or track Kadane
 * boundaries in O(n) time and O(1) auxiliary space. Examples:
 * {@code [4,-1,2,1] -> sum 6, values [4,-1,2,1]} and
 * {@code [-2,-1] -> sum -1, values [-1]}. Invariant: current start/sum is
 * the best suffix and best start/end is the best global range. Ask how ties
 * should be resolved.
 */
public class MaximumSubarrayWithElements {

    // Custom wrapper class to return multiple values cleanly
    public static class SubarrayResult {
        public int maxSum;
        public int[] subarray;

        public SubarrayResult(int maxSum, int[] subarray) {
            this.maxSum = maxSum;
            this.subarray = subarray;
        }
    }

    public static SubarrayResult maxSubArrayAndElements(int[] nums) {
        // Edge case handling
        if (nums == null || nums.length == 0) {
            return new SubarrayResult(0, new int[0]);
        }

        int currentSum = nums[0];
        int globalMax = nums[0];

        // Pointers for tracking the subarray boundaries
        int tempStart = 0; // Where the current positive streak started
        int bestStart = 0; // Where the global best streak started
        int bestEnd = 0;   // Where the global best streak ended

        for (int i = 1; i < nums.length; i++) {

            // If the current element ALONE is strictly greater than the accumulated sum + current element,
            // it means the accumulated sum was negative. Throw it away and start a new streak.
            if (nums[i] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStart = i; // Reset the starting pointer for the new streak
            } else {
                currentSum += nums[i]; // Extend the current streak
            }

            // If this current streak is the best we've seen so far, lock in the boundaries
            if (currentSum > globalMax) {
                globalMax = currentSum;
                bestStart = tempStart;
                bestEnd = i;
            }
        }

        // Extract the actual elements from the original array
        // Note: Arrays.copyOfRange's third parameter is EXCLUSIVE, so we do bestEnd + 1
        int[] optimalSubarray = Arrays.copyOfRange(nums, bestStart, bestEnd + 1);

        return new SubarrayResult(globalMax, optimalSubarray);
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        SubarrayResult result = maxSubArrayAndElements(nums);

        System.out.println("Maximum Subarray Sum: " + result.maxSum);
        System.out.println("Actual Subarray: " + Arrays.toString(result.subarray));
        // Output: Maximum Subarray Sum: 6
        // Output: Actual Subarray: [4, -1, 2, 1]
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

## 12. Merge Intervals

**Class:** `MergeIntervals`
**Source:** [`MergeIntervals.java`](MergeIntervals.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Merge Intervals
Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals,
and return an array of the non-overlapping intervals that cover all the intervals in the input.

EXAMPLE:
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].

LOGIC:
1. Sort the intervals based on their starting times.
2. Create a 'current' interval and add it to a result list.
3. Iterate through the remaining intervals.
4. If the next interval's start time is <= the 'current' interval's end time, they overlap.
   Merge them by updating the 'current' interval's end time to the max of both end times.
5. If they don't overlap, update the 'current' interval to this new interval and add to result.

DRY RUN: [[1,3], [2,6], [8,10], [15,18]]
- cur = [1,3]. Next is [2,6]. Since 2 <= 3, they overlap. cur end becomes max(3, 6) = 6. cur = [1,6].
- Next is [8,10]. Since 8 > 6, no overlap. Add cur [1,6] to result, new cur = [8,10].
- Next is [15,18]. Since 15 > 10, no overlap. Add cur [8,10] to result, new cur = [15,18].
- Loop ends. Add final cur [15,18] to result.

COMPLEXITY: Time: O(N log N) for sorting. Space: O(N) to store the result.

Learning supplement: repeated pairwise merging can be O(n^2); sorting by
start then scanning is O(n log n) plus output space. Examples:
{@code [[1,3],[2,6],[8,10]] -> [[1,6],[8,10]]} and
{@code [[1,4],[4,5]] -> [[1,5]]}. Invariant: the result prefix is sorted
and fully merged. In the main scan [2,6] extends [1,3], then [8,10] starts
a new range. Ask whether touching endpoints overlap.

Sort by ascending starting point
Overlapping intervals, update the end if needed
Disjoint intervals, add the new interval to the list
Convert List back to 2D array
Output: Merged Intervals: [1, 6] [8, 10] [15, 18]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: [[1,3], [2,6], [8,10], [15,18]]
- cur = [1,3]. Next is [2,6]. Since 2 <= 3, they overlap. cur end becomes max(3, 6) = 6. cur = [1,6].
- Next is [8,10]. Since 8 > 6, no overlap. Add cur [1,6] to result, new cur = [8,10].
- Next is [15,18]. Since 15 > 10, no overlap. Add cur [8,10] to result, new cur = [15,18].
- Loop ends. Add final cur [15,18] to result.

COMPLEXITY: Time: O(N log N) for sorting. Space: O(N) to store the result.

Learning supplement: repeated pairwise merging can be O(n^2); sorting by
start then scanning is O(n log n) plus output space. Examples:
{@code [[1,3],[2,6],[8,10]] -> [[1,6],[8,10]]} and
{@code [[1,4],[4,5]] -> [[1,5]]}. Invariant: the result prefix is sorted
and fully merged. In the main scan [2,6] extends [1,3], then [8,10] starts
a new range. Ask whether touching endpoints overlap.

Sort by ascending starting point
Overlapping intervals, update the end if needed
Disjoint intervals, add the new interval to the list
Convert List back to 2D array
Output: Merged Intervals: [1, 6] [8, 10] [15, 18]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N log N) for sorting. Space: O(N) to store the result. |

### Exact solution code

<details>
<summary>Open `MergeIntervals.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Merge Intervals
 * Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals,
 * and return an array of the non-overlapping intervals that cover all the intervals in the input.
 *
 * EXAMPLE:
 * Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
 * Output: [[1,6],[8,10],[15,18]]
 * Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
 *
 * LOGIC:
 * 1. Sort the intervals based on their starting times.
 * 2. Create a 'current' interval and add it to a result list.
 * 3. Iterate through the remaining intervals.
 * 4. If the next interval's start time is <= the 'current' interval's end time, they overlap.
 *    Merge them by updating the 'current' interval's end time to the max of both end times.
 * 5. If they don't overlap, update the 'current' interval to this new interval and add to result.
 *
 * DRY RUN: [[1,3], [2,6], [8,10], [15,18]]
 * - cur = [1,3]. Next is [2,6]. Since 2 <= 3, they overlap. cur end becomes max(3, 6) = 6. cur = [1,6].
 * - Next is [8,10]. Since 8 > 6, no overlap. Add cur [1,6] to result, new cur = [8,10].
 * - Next is [15,18]. Since 15 > 10, no overlap. Add cur [8,10] to result, new cur = [15,18].
 * - Loop ends. Add final cur [15,18] to result.
 *
 * COMPLEXITY: Time: O(N log N) for sorting. Space: O(N) to store the result.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Learning supplement: repeated pairwise merging can be O(n^2); sorting by
 * start then scanning is O(n log n) plus output space. Examples:
 * {@code [[1,3],[2,6],[8,10]] -> [[1,6],[8,10]]} and
 * {@code [[1,4],[4,5]] -> [[1,5]]}. Invariant: the result prefix is sorted
 * and fully merged. In the main scan [2,6] extends [1,3], then [8,10] starts
 * a new range. Ask whether touching endpoints overlap.
 */
public class MergeIntervals {
    public static int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) return intervals;

        // Sort by ascending starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();
        int[] currentInterval = intervals[0];
        result.add(currentInterval);

        for (int[] interval : intervals) {
            int currentEnd = currentInterval[1];
            int nextBegin = interval[0];
            int nextEnd = interval[1];

            if (currentEnd >= nextBegin) {
                // Overlapping intervals, update the end if needed
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                // Disjoint intervals, add the new interval to the list
                currentInterval = interval;
                result.add(currentInterval);
            }
        }

        // Convert List back to 2D array
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] merged = merge(intervals);

        System.out.print("Merged Intervals: ");
        for (int[] interval : merged) {
            System.out.print(Arrays.toString(interval) + " ");
        }
        // Output: Merged Intervals: [1, 6] [8, 10] [15, 18]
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

## 13. Number of Islands

**Class:** `NumberOfIslands`
**Source:** [`NumberOfIslands.java`](NumberOfIslands.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Number of Islands
Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water),
return the number of islands. An island is surrounded by water and is formed by connecting
adjacent lands horizontally or vertically.

EXAMPLE:
Input: grid = [
  ["1","1","0","0","0"],
  ["1","1","0","0","0"],
  ["0","0","1","0","0"],
  ["0","0","0","1","1"]
]
Output: 3

LOGIC:
Iterate through every cell in the grid. When you find a '1' (land), you've found a new island.
Increment the island count. Then, trigger a DFS (or BFS) from that cell to find all connected
'1's that belong to this island. To avoid recounting, mark the visited '1's as '0' (sink them).

DRY RUN:
- Scan hits (0,0) which is '1'. Island count = 1.
- DFS sinks (0,0), (0,1), (1,0), (1,1).
- Scan continues until it hits (2,2) which is '1'. Island count = 2.
- DFS sinks (2,2).
- Scan hits (3,3) which is '1'. Island count = 3.
- DFS sinks (3,3) and (3,4).
Result = 3.

COMPLEXITY: Time: O(M * N) where M is rows, N is cols. Space: O(M * N) worst case call stack.

Learning supplement: flood-fill visits each cell at most once, O(R*C) time
and O(R*C) worst-case stack/queue space. Examples:
{@code [["1","1","0"],["0","1","0"]] -> 1} and
{@code [["1","0"],["0","1"]] -> 2}. Invariant: marked land belongs to one
discovered island and is never revisited. The main DFS consumes each
connected neighbor before counting another island. Ask whether diagonals
connect and whether input mutation is acceptable.

Bounds check and water check
Mark as visited by mutating the grid directly (sinking it)
Traverse all 4 adjacent directions
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN:
- Scan hits (0,0) which is '1'. Island count = 1.
- DFS sinks (0,0), (0,1), (1,0), (1,1).
- Scan continues until it hits (2,2) which is '1'. Island count = 2.
- DFS sinks (2,2).
- Scan hits (3,3) which is '1'. Island count = 3.
- DFS sinks (3,3) and (3,4).
Result = 3.

COMPLEXITY: Time: O(M * N) where M is rows, N is cols. Space: O(M * N) worst case call stack.

Learning supplement: flood-fill visits each cell at most once, O(R*C) time
and O(R*C) worst-case stack/queue space. Examples:
{@code [["1","1","0"],["0","1","0"]] -> 1} and
{@code [["1","0"],["0","1"]] -> 2}. Invariant: marked land belongs to one
discovered island and is never revisited. The main DFS consumes each
connected neighbor before counting another island. Ask whether diagonals
connect and whether input mutation is acceptable.

Bounds check and water check
Mark as visited by mutating the grid directly (sinking it)
Traverse all 4 adjacent directions
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(M * N) where M is rows, N is cols. Space: O(M * N) worst case call stack. |

### Exact solution code

<details>
<summary>Open `NumberOfIslands.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Number of Islands
 * Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water),
 * return the number of islands. An island is surrounded by water and is formed by connecting
 * adjacent lands horizontally or vertically.
 *
 * EXAMPLE:
 * Input: grid = [
 *   ["1","1","0","0","0"],
 *   ["1","1","0","0","0"],
 *   ["0","0","1","0","0"],
 *   ["0","0","0","1","1"]
 * ]
 * Output: 3
 *
 * LOGIC:
 * Iterate through every cell in the grid. When you find a '1' (land), you've found a new island.
 * Increment the island count. Then, trigger a DFS (or BFS) from that cell to find all connected
 * '1's that belong to this island. To avoid recounting, mark the visited '1's as '0' (sink them).
 *
 * DRY RUN:
 * - Scan hits (0,0) which is '1'. Island count = 1.
 * - DFS sinks (0,0), (0,1), (1,0), (1,1).
 * - Scan continues until it hits (2,2) which is '1'. Island count = 2.
 * - DFS sinks (2,2).
 * - Scan hits (3,3) which is '1'. Island count = 3.
 * - DFS sinks (3,3) and (3,4).
 * Result = 3.
 *
 * COMPLEXITY: Time: O(M * N) where M is rows, N is cols. Space: O(M * N) worst case call stack.
 */
/**
 * Learning supplement: flood-fill visits each cell at most once, O(R*C) time
 * and O(R*C) worst-case stack/queue space. Examples:
 * {@code [["1","1","0"],["0","1","0"]] -> 1} and
 * {@code [["1","0"],["0","1"]] -> 2}. Invariant: marked land belongs to one
 * discovered island and is never revisited. The main DFS consumes each
 * connected neighbor before counting another island. Ask whether diagonals
 * connect and whether input mutation is acceptable.
 */
public class NumberOfIslands {

    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;

        int numIslands = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    numIslands++;
                    dfs(grid, i, j); // Sink the island
                }
            }
        }
        return numIslands;
    }

    private static void dfs(char[][] grid, int r, int c) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Bounds check and water check
        if (r < 0 || c < 0 || r >= rows || c >= cols || grid[r][c] == '0') {
            return;
        }

        // Mark as visited by mutating the grid directly (sinking it)
        grid[r][c] = '0';

        // Traverse all 4 adjacent directions
        dfs(grid, r + 1, c); // down
        dfs(grid, r - 1, c); // up
        dfs(grid, r, c + 1); // right
        dfs(grid, r, c - 1); // left
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        System.out.println("Number of Islands: " + numIslands(grid)); // Output: 3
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

## 14. Product of Array Except Self

**Class:** `ProductExceptSelf`
**Source:** [`ProductExceptSelf.java`](ProductExceptSelf.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Product of Array Except Self
Given an integer array nums, return an array answer such that answer[i] is equal
to the product of all the elements of nums except nums[i].
YOU MUST WRITE AN ALGORITHM THAT RUNS IN O(N) TIME AND WITHOUT USING THE DIVISION OPERATION.

EXAMPLE:
Input: nums = [1, 2, 3, 4]
Output: [24, 12, 8, 6]

LOGIC:
Since we can't use division, the product except self at index 'i' is exactly:
(Product of all elements to the LEFT of i) * (Product of all elements to the RIGHT of i).
We can do this in two passes:
1. Calculate left products and store them in the answer array.
2. Calculate right products on the fly and multiply them with the left products.

DRY RUN: nums = [1, 2, 3, 4]
Pass 1 (Left Products):
- ans[0] = 1 (nothing to the left)
- ans[1] = ans[0] * nums[0] = 1 * 1 = 1
- ans[2] = ans[1] * nums[1] = 1 * 2 = 2
- ans[3] = ans[2] * nums[2] = 2 * 3 = 6
ans = [1, 1, 2, 6]

Pass 2 (Right Products): (rightMultiplier starts at 1)
- i=3: ans[3] = ans[3] * right (6*1=6). right = right * nums[3] (1*4=4)
- i=2: ans[2] = ans[2] * right (2*4=8). right = right * nums[2] (4*3=12)
- i=1: ans[1] = ans[1] * right (1*12=12). right = right * nums[1] (12*2=24)
- i=0: ans[0] = ans[0] * right (1*24=24). right = right * nums[0] (24*1=24)
Final ans = [24, 12, 8, 6]

COMPLEXITY: Time: O(N), Space: O(1) (excluding output array)

Learning supplement: division is unsafe with zeroes; prefix/suffix products
run in O(n) time and O(1) extra space beyond output. Examples:
{@code [1,2,3,4] -> [24,12,8,6]} and
{@code [-1,1,0,-3,3] -> [0,0,9,0,0]}. Invariant: after the first pass each
slot contains its left product; the reverse pass multiplies its right
product. Ask why two zeroes make every result zero.

Step 1: Calculate left products
Step 2: Calculate right products and multiply
Output: [24, 12, 8, 6]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [1, 2, 3, 4]
Pass 1 (Left Products):
- ans[0] = 1 (nothing to the left)
- ans[1] = ans[0] * nums[0] = 1 * 1 = 1
- ans[2] = ans[1] * nums[1] = 1 * 2 = 2
- ans[3] = ans[2] * nums[2] = 2 * 3 = 6
ans = [1, 1, 2, 6]

Pass 2 (Right Products): (rightMultiplier starts at 1)
- i=3: ans[3] = ans[3] * right (6*1=6). right = right * nums[3] (1*4=4)
- i=2: ans[2] = ans[2] * right (2*4=8). right = right * nums[2] (4*3=12)
- i=1: ans[1] = ans[1] * right (1*12=12). right = right * nums[1] (12*2=24)
- i=0: ans[0] = ans[0] * right (1*24=24). right = right * nums[0] (24*1=24)
Final ans = [24, 12, 8, 6]

COMPLEXITY: Time: O(N), Space: O(1) (excluding output array)

Learning supplement: division is unsafe with zeroes; prefix/suffix products
run in O(n) time and O(1) extra space beyond output. Examples:
{@code [1,2,3,4] -> [24,12,8,6]} and
{@code [-1,1,0,-3,3] -> [0,0,9,0,0]}. Invariant: after the first pass each
slot contains its left product; the reverse pass multiplies its right
product. Ask why two zeroes make every result zero.

Step 1: Calculate left products
Step 2: Calculate right products and multiply
Output: [24, 12, 8, 6]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N), Space: O(1) (excluding output array) |

### Exact solution code

<details>
<summary>Open `ProductExceptSelf.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Product of Array Except Self
 * Given an integer array nums, return an array answer such that answer[i] is equal
 * to the product of all the elements of nums except nums[i].
 * YOU MUST WRITE AN ALGORITHM THAT RUNS IN O(N) TIME AND WITHOUT USING THE DIVISION OPERATION.
 *
 * EXAMPLE:
 * Input: nums = [1, 2, 3, 4]
 * Output: [24, 12, 8, 6]
 *
 * LOGIC:
 * Since we can't use division, the product except self at index 'i' is exactly:
 * (Product of all elements to the LEFT of i) * (Product of all elements to the RIGHT of i).
 * We can do this in two passes:
 * 1. Calculate left products and store them in the answer array.
 * 2. Calculate right products on the fly and multiply them with the left products.
 *
 * DRY RUN: nums = [1, 2, 3, 4]
 * Pass 1 (Left Products):
 * - ans[0] = 1 (nothing to the left)
 * - ans[1] = ans[0] * nums[0] = 1 * 1 = 1
 * - ans[2] = ans[1] * nums[1] = 1 * 2 = 2
 * - ans[3] = ans[2] * nums[2] = 2 * 3 = 6
 * ans = [1, 1, 2, 6]
 *
 * Pass 2 (Right Products): (rightMultiplier starts at 1)
 * - i=3: ans[3] = ans[3] * right (6*1=6). right = right * nums[3] (1*4=4)
 * - i=2: ans[2] = ans[2] * right (2*4=8). right = right * nums[2] (4*3=12)
 * - i=1: ans[1] = ans[1] * right (1*12=12). right = right * nums[1] (12*2=24)
 * - i=0: ans[0] = ans[0] * right (1*24=24). right = right * nums[0] (24*1=24)
 * Final ans = [24, 12, 8, 6]
 *
 * COMPLEXITY: Time: O(N), Space: O(1) (excluding output array)
 */
import java.util.Arrays;

/**
 * Learning supplement: division is unsafe with zeroes; prefix/suffix products
 * run in O(n) time and O(1) extra space beyond output. Examples:
 * {@code [1,2,3,4] -> [24,12,8,6]} and
 * {@code [-1,1,0,-3,3] -> [0,0,9,0,0]}. Invariant: after the first pass each
 * slot contains its left product; the reverse pass multiplies its right
 * product. Ask why two zeroes make every result zero.
 */
public class ProductExceptSelf {
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Step 1: Calculate left products
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Step 2: Calculate right products and multiply
        int rightMultiplier = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * rightMultiplier;
            rightMultiplier *= nums[i]; // Update for the next iteration
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        System.out.println("Product array: " + Arrays.toString(productExceptSelf(nums)));
        // Output: [24, 12, 8, 6]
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

## 15. Insert Delete GetRandom O(1)

**Class:** `RandomizedSet`
**Source:** [`RandomizedSet.java`](RandomizedSet.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Insert Delete GetRandom O(1)
Implement the RandomizedSet class:
- insert(val): Inserts an item val into the set if not present. O(1) time.
- remove(val): Removes an item val from the set if present. O(1) time.
- getRandom(): Returns a random element from the current set. Each element must
  have the same probability of being returned. O(1) time.

LOGIC:
1. For getRandom() to be O(1), we must use an ArrayList (so we can access by index).
2. For insert() and remove() to be O(1), we need a HashMap to track the values and their indexes.
3. The trick to O(1) remove in an ArrayList:
   If we delete an element in the middle, the list shifts (which is O(N)).
   To fix this, when removing, we take the LAST element in the ArrayList and overwrite
   the element we want to delete. Then we just delete the last element (which is O(1)).

DRY RUN: Insert 1, Insert 2. ArrayList: [1, 2]. Map: {1:0, 2:1}.
- Remove 1:
  Find index of 1 in Map -> 0.
  Find last element in ArrayList -> 2.
  Swap 2 into index 0. ArrayList becomes [2, 2].
  Update Map for 2: Map: {1:0, 2:0}.
  Remove last element from ArrayList: [2].
  Remove 1 from Map: {2:0}.

COMPLEXITY: Time: O(1) average for all operations. Space: O(N).

Learning supplement: list plus value-to-index map gives expected O(1)
insert/remove/random and O(n) space. Examples: insert(1)->true,
remove(2)->false, insert(2)->true; after remove(1), random can only return
2. Invariant: each list index agrees with its map entry. Middle deletion
swaps the last value into the removed slot and updates its index. Ask why
one random call cannot statistically prove uniformity.

Add to list and record its index in the map
Trick: Move the last element to the place of the element to delete
Remove the last element
Pick a random index from 0 to list.size() - 1
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: Insert 1, Insert 2. ArrayList: [1, 2]. Map: {1:0, 2:1}.
- Remove 1:
  Find index of 1 in Map -> 0.
  Find last element in ArrayList -> 2.
  Swap 2 into index 0. ArrayList becomes [2, 2].
  Update Map for 2: Map: {1:0, 2:0}.
  Remove last element from ArrayList: [2].
  Remove 1 from Map: {2:0}.

COMPLEXITY: Time: O(1) average for all operations. Space: O(N).

Learning supplement: list plus value-to-index map gives expected O(1)
insert/remove/random and O(n) space. Examples: insert(1)->true,
remove(2)->false, insert(2)->true; after remove(1), random can only return
2. Invariant: each list index agrees with its map entry. Middle deletion
swaps the last value into the removed slot and updates its index. Ask why
one random call cannot statistically prove uniformity.

Add to list and record its index in the map
Trick: Move the last element to the place of the element to delete
Remove the last element
Pick a random index from 0 to list.size() - 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(1) average for all operations. Space: O(N). |

### Exact solution code

<details>
<summary>Open `RandomizedSet.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Insert Delete GetRandom O(1)
 * Implement the RandomizedSet class:
 * - insert(val): Inserts an item val into the set if not present. O(1) time.
 * - remove(val): Removes an item val from the set if present. O(1) time.
 * - getRandom(): Returns a random element from the current set. Each element must
 *   have the same probability of being returned. O(1) time.
 *
 * LOGIC:
 * 1. For getRandom() to be O(1), we must use an ArrayList (so we can access by index).
 * 2. For insert() and remove() to be O(1), we need a HashMap to track the values and their indexes.
 * 3. The trick to O(1) remove in an ArrayList:
 *    If we delete an element in the middle, the list shifts (which is O(N)).
 *    To fix this, when removing, we take the LAST element in the ArrayList and overwrite
 *    the element we want to delete. Then we just delete the last element (which is O(1)).
 *
 * DRY RUN: Insert 1, Insert 2. ArrayList: [1, 2]. Map: {1:0, 2:1}.
 * - Remove 1:
 *   Find index of 1 in Map -> 0.
 *   Find last element in ArrayList -> 2.
 *   Swap 2 into index 0. ArrayList becomes [2, 2].
 *   Update Map for 2: Map: {1:0, 2:0}.
 *   Remove last element from ArrayList: [2].
 *   Remove 1 from Map: {2:0}.
 *
 * COMPLEXITY: Time: O(1) average for all operations. Space: O(N).
 */
import java.util.*;

/**
 * Learning supplement: list plus value-to-index map gives expected O(1)
 * insert/remove/random and O(n) space. Examples: insert(1)->true,
 * remove(2)->false, insert(2)->true; after remove(1), random can only return
 * 2. Invariant: each list index agrees with its map entry. Middle deletion
 * swaps the last value into the removed slot and updates its index. Ask why
 * one random call cannot statistically prove uniformity.
 */
public class RandomizedSet {
    private List<Integer> list;
    private Map<Integer, Integer> map;
    private Random random;

    public RandomizedSet() {
        list = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {
        if (map.containsKey(val)) {
            return false;
        }
        // Add to list and record its index in the map
        map.put(val, list.size());
        list.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) {
            return false;
        }
        // Trick: Move the last element to the place of the element to delete
        int indexToDelete = map.get(val);
        int lastElement = list.get(list.size() - 1);

        list.set(indexToDelete, lastElement); // Overwrite deleted element
        map.put(lastElement, indexToDelete);  // Update the map for the moved element

        // Remove the last element
        list.remove(list.size() - 1);
        map.remove(val);

        return true;
    }

    public int getRandom() {
        // Pick a random index from 0 to list.size() - 1
        int randomIndex = random.nextInt(list.size());
        return list.get(randomIndex);
    }

    public static void main(String[] args) {
        RandomizedSet randomSet = new RandomizedSet();
        System.out.println("Insert 1: " + randomSet.insert(1)); // true
        System.out.println("Insert 2: " + randomSet.insert(2)); // true
        System.out.println("Remove 1: " + randomSet.remove(1)); // true
        System.out.println("Insert 2 again: " + randomSet.insert(2)); // false
        System.out.println("Get Random: " + randomSet.getRandom()); // 2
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

## 16. Search in Rotated Sorted Array

**Class:** `SearchRotatedArray`
**Source:** [`SearchRotatedArray.java`](SearchRotatedArray.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Search in Rotated Sorted Array
There is an integer array nums sorted in ascending order (with distinct values).
Prior to being passed to your function, nums is possibly rotated at an unknown pivot index k.
Given the array nums after the possible rotation and an integer target, return the index of target
if it is in nums, or -1 if it is not in nums. Must run in O(log n) time.

EXAMPLE:
Input: nums = [4,5,6,7,0,1,2], target = 0
Output: 4

LOGIC:
Since it's O(log n), we must use Binary Search.
Even if an array is rotated, dividing it in half guarantees that at least one half is perfectly sorted.
1. Find the mid point.
2. Check if the Left half is strictly sorted (nums[left] <= nums[mid]).
   - If it is, check if the target falls within the bounds of this sorted half.
   - If yes, eliminate the right half (right = mid - 1). Else, eliminate the left half.
3. If the Left half isn't sorted, the Right half MUST be strictly sorted.
   - Check if target falls within the bounds of the Right half.
   - Eliminate accordingly.

COMPLEXITY: Time: O(log N), Space: O(1)

Learning supplement: linear search is O(n); binary search discards a half
because at least one half remains sorted, giving O(log n) time and O(1)
space. Examples: {@code [4,5,6,7,0,1,2],0 -> 4} and target 3 -> -1.
Invariant: a present target stays inside [left,right]. The main middle 6
identifies a sorted right half, so left advances until 0 is found. Ask how
duplicate values would weaken the sorted-half test.

Left portion is sorted
Target is in the left sorted portion
Right portion is sorted
Target is in the right sorted portion
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete rotated-binary-search trace:

nums = [4,5,6,7,0,1,2], target = 0
| left | mid | right | sorted half | decision |
|---:|---:|---:|---|---|
| 0 | 3 | 6 | [4..7] is sorted | 0 is not in [4,7] -> left = 4 |
| 4 | 5 | 6 | [0..1] is sorted | 0 is in [0,1] -> right = 4 |
| 4 | 4 | 4 | nums[4] = 0 | found -> return 4 |

The target remains inside [left, right] after every discard.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(log N), Space: O(1) |

### Exact solution code

<details>
<summary>Open `SearchRotatedArray.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Search in Rotated Sorted Array
 * There is an integer array nums sorted in ascending order (with distinct values).
 * Prior to being passed to your function, nums is possibly rotated at an unknown pivot index k.
 * Given the array nums after the possible rotation and an integer target, return the index of target
 * if it is in nums, or -1 if it is not in nums. Must run in O(log n) time.
 *
 * EXAMPLE:
 * Input: nums = [4,5,6,7,0,1,2], target = 0
 * Output: 4
 *
 * LOGIC:
 * Since it's O(log n), we must use Binary Search.
 * Even if an array is rotated, dividing it in half guarantees that at least one half is perfectly sorted.
 * 1. Find the mid point.
 * 2. Check if the Left half is strictly sorted (nums[left] <= nums[mid]).
 *    - If it is, check if the target falls within the bounds of this sorted half.
 *    - If yes, eliminate the right half (right = mid - 1). Else, eliminate the left half.
 * 3. If the Left half isn't sorted, the Right half MUST be strictly sorted.
 *    - Check if target falls within the bounds of the Right half.
 *    - Eliminate accordingly.
 *
 * COMPLEXITY: Time: O(log N), Space: O(1)
 */
/**
 * Learning supplement: linear search is O(n); binary search discards a half
 * because at least one half remains sorted, giving O(log n) time and O(1)
 * space. Examples: {@code [4,5,6,7,0,1,2],0 -> 4} and target 3 -> -1.
 * Invariant: a present target stays inside [left,right]. The main middle 6
 * identifies a sorted right half, so left advances until 0 is found. Ask how
 * duplicate values would weaken the sorted-half test.
 */
public class SearchRotatedArray {

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) return mid;

            // Left portion is sorted
            if (nums[left] <= nums[mid]) {
                // Target is in the left sorted portion
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1; // target is on the right side
                }
            }
            // Right portion is sorted
            else {
                // Target is in the right sorted portion
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1; // target is on the left side
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.println("Index of target: " + search(nums, target)); // Output: 4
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

## 17. 3Sum

**Class:** `ThreeSum`
**Source:** [`ThreeSum.java`](ThreeSum.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: 3Sum
Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]]
such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
Notice that the solution set must not contain duplicate triplets.

EXAMPLE:
Input: nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]

LOGIC:
1. Sort the array first. Sorting helps us use the Two Pointer technique and easily skip duplicates.
2. Iterate through the array with a pointer 'i' (fixing one number).
3. Use two pointers 'left' (i + 1) and 'right' (end of array) to find the other two numbers.
4. If sum == 0, add to result. Move both pointers, skipping over duplicate values to ensure unique triplets.
5. If sum < 0, we need a larger number, so move 'left' rightwards.
6. If sum > 0, we need a smaller number, so move 'right' leftwards.

DRY RUN: nums = [-1, 0, 1, 2, -1, -4] -> Sorted: [-4, -1, -1, 0, 1, 2]
- i = 0 (val = -4): left at 1 (-1), right at 5 (2). Sum = -4 - 1 + 2 = -3 (< 0, left++)
- ... eventually i moves to 1 (val = -1): left at 2 (-1), right at 5 (2). Sum = -1 - 1 + 2 = 0. Found [-1,-1,2].
- skip duplicates, left moves to 3 (0), right to 4 (1). Sum = -1 + 0 + 1 = 0. Found [-1,0,1].

COMPLEXITY: Time: O(N^2) (Sorting is O(N log N), loops take O(N^2)). Space: O(1) or O(N) depending on sort algorithm.

Learning supplement: triple enumeration is O(n^3); sorting plus a fixed
index and two pointers is O(n^2) time. Examples:
{@code [-1,0,1,2,-1,-4] -> [[-1,-1,2],[-1,0,1]]} and
{@code [0,1,1] -> []}. Invariant: for fixed i, the pointers search every
pair for the required complement; duplicate skips make each triplet unique.
Ask why sorting makes pointer movement safe.

Step 1: Sort the array
Skip duplicate values for 'i' to avoid duplicate triplets
Skip duplicate values for 'left'
Skip duplicate values for 'right'
Output: [[-1, -1, 2], [-1, 0, 1]]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [-1, 0, 1, 2, -1, -4] -> Sorted: [-4, -1, -1, 0, 1, 2]
- i = 0 (val = -4): left at 1 (-1), right at 5 (2). Sum = -4 - 1 + 2 = -3 (< 0, left++)
- ... eventually i moves to 1 (val = -1): left at 2 (-1), right at 5 (2). Sum = -1 - 1 + 2 = 0. Found [-1,-1,2].
- skip duplicates, left moves to 3 (0), right to 4 (1). Sum = -1 + 0 + 1 = 0. Found [-1,0,1].

COMPLEXITY: Time: O(N^2) (Sorting is O(N log N), loops take O(N^2)). Space: O(1) or O(N) depending on sort algorithm.

Learning supplement: triple enumeration is O(n^3); sorting plus a fixed
index and two pointers is O(n^2) time. Examples:
{@code [-1,0,1,2,-1,-4] -> [[-1,-1,2],[-1,0,1]]} and
{@code [0,1,1] -> []}. Invariant: for fixed i, the pointers search every
pair for the required complement; duplicate skips make each triplet unique.
Ask why sorting makes pointer movement safe.

Step 1: Sort the array
Skip duplicate values for 'i' to avoid duplicate triplets
Skip duplicate values for 'left'
Skip duplicate values for 'right'
Output: [[-1, -1, 2], [-1, 0, 1]]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N^2) (Sorting is O(N log N), loops take O(N^2)). Space: O(1) or O(N) depending on sort algorithm. |

### Exact solution code

<details>
<summary>Open `ThreeSum.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: 3Sum
 * Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]]
 * such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
 * Notice that the solution set must not contain duplicate triplets.
 *
 * EXAMPLE:
 * Input: nums = [-1,0,1,2,-1,-4]
 * Output: [[-1,-1,2],[-1,0,1]]
 *
 * LOGIC:
 * 1. Sort the array first. Sorting helps us use the Two Pointer technique and easily skip duplicates.
 * 2. Iterate through the array with a pointer 'i' (fixing one number).
 * 3. Use two pointers 'left' (i + 1) and 'right' (end of array) to find the other two numbers.
 * 4. If sum == 0, add to result. Move both pointers, skipping over duplicate values to ensure unique triplets.
 * 5. If sum < 0, we need a larger number, so move 'left' rightwards.
 * 6. If sum > 0, we need a smaller number, so move 'right' leftwards.
 *
 * DRY RUN: nums = [-1, 0, 1, 2, -1, -4] -> Sorted: [-4, -1, -1, 0, 1, 2]
 * - i = 0 (val = -4): left at 1 (-1), right at 5 (2). Sum = -4 - 1 + 2 = -3 (< 0, left++)
 * - ... eventually i moves to 1 (val = -1): left at 2 (-1), right at 5 (2). Sum = -1 - 1 + 2 = 0. Found [-1,-1,2].
 * - skip duplicates, left moves to 3 (0), right to 4 (1). Sum = -1 + 0 + 1 = 0. Found [-1,0,1].
 *
 * COMPLEXITY: Time: O(N^2) (Sorting is O(N log N), loops take O(N^2)). Space: O(1) or O(N) depending on sort algorithm.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Learning supplement: triple enumeration is O(n^3); sorting plus a fixed
 * index and two pointers is O(n^2) time. Examples:
 * {@code [-1,0,1,2,-1,-4] -> [[-1,-1,2],[-1,0,1]]} and
 * {@code [0,1,1] -> []}. Invariant: for fixed i, the pointers search every
 * pair for the required complement; duplicate skips make each triplet unique.
 * Ask why sorting makes pointer movement safe.
 */
public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // Step 1: Sort the array
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate values for 'i' to avoid duplicate triplets
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    // Skip duplicate values for 'left'
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    // Skip duplicate values for 'right'
                    while (left < right && nums[right] == nums[right + 1]) right--;

                } else if (sum < 0) {
                    left++; // Need a larger sum
                } else {
                    right--; // Need a smaller sum
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        System.out.println("Triplets: " + threeSum(nums));
        // Output: [[-1, -1, 2], [-1, 0, 1]]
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

## 18. Top K Frequent Elements

**Class:** `TopKFrequent`
**Source:** [`TopKFrequent.java`](TopKFrequent.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Top K Frequent Elements
Given an integer array nums and an integer k, return the k most frequent elements.
You may return the answer in any order. The algorithm must be strictly better than O(N log N).

EXAMPLE:
Input: nums = [1,1,1,2,2,3], k = 2
Output: [1,2]

LOGIC:
1. Build a frequency map using a HashMap. (Number -> Count).
2. Create a Min-Heap (PriorityQueue in Java) configured to order elements by their frequency.
3. Add numbers to the heap. If the heap size exceeds 'k', remove the top element
   (which is the one with the LEAST frequency in the current heap).
4. At the end, the heap will contain exactly the 'k' elements with the HIGHEST frequencies.

DRY RUN: nums = [1,1,1,2,2,3], k = 2
Frequencies: {1:3, 2:2, 3:1}
- Add 1: Heap = [1]
- Add 2: Heap = [2, 1] (Ordered by frequency ascending)
- Add 3: Heap = [3, 2, 1]. Size > 2, so poll(). '3' (lowest freq) is removed. Heap = [2, 1].
Result array: [1, 2]

COMPLEXITY: Time: O(N log K) (Inserting into heap of size K takes log K). Space: O(N) for Map and Heap.

Learning supplement: frequency sorting costs O(n log n); a frequency map
and size-k min-heap cost O(n log k) and O(n) space. Examples:
{@code [1,1,1,2,2,3], k=2 -> [1,2]} and {@code [1], k=1 -> [1]}.
Invariant: the heap stores the k most frequent processed values, with the
smallest frequency at its root. Ask how ties should be ordered.

Step 1: Build the frequency map
Step 2: Build a Min-Heap based on the frequencies
n1 and n2 are keys. We compare their values (frequencies).
Step 3: Keep the heap size exactly equal to K
Step 4: Extract the results
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [1,1,1,2,2,3], k = 2
Frequencies: {1:3, 2:2, 3:1}
- Add 1: Heap = [1]
- Add 2: Heap = [2, 1] (Ordered by frequency ascending)
- Add 3: Heap = [3, 2, 1]. Size > 2, so poll(). '3' (lowest freq) is removed. Heap = [2, 1].
Result array: [1, 2]

COMPLEXITY: Time: O(N log K) (Inserting into heap of size K takes log K). Space: O(N) for Map and Heap.

Learning supplement: frequency sorting costs O(n log n); a frequency map
and size-k min-heap cost O(n log k) and O(n) space. Examples:
{@code [1,1,1,2,2,3], k=2 -> [1,2]} and {@code [1], k=1 -> [1]}.
Invariant: the heap stores the k most frequent processed values, with the
smallest frequency at its root. Ask how ties should be ordered.

Step 1: Build the frequency map
Step 2: Build a Min-Heap based on the frequencies
n1 and n2 are keys. We compare their values (frequencies).
Step 3: Keep the heap size exactly equal to K
Step 4: Extract the results
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N log K) (Inserting into heap of size K takes log K). Space: O(N) for Map and Heap. |

### Exact solution code

<details>
<summary>Open `TopKFrequent.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Top K Frequent Elements
 * Given an integer array nums and an integer k, return the k most frequent elements.
 * You may return the answer in any order. The algorithm must be strictly better than O(N log N).
 *
 * EXAMPLE:
 * Input: nums = [1,1,1,2,2,3], k = 2
 * Output: [1,2]
 *
 * LOGIC:
 * 1. Build a frequency map using a HashMap. (Number -> Count).
 * 2. Create a Min-Heap (PriorityQueue in Java) configured to order elements by their frequency.
 * 3. Add numbers to the heap. If the heap size exceeds 'k', remove the top element
 *    (which is the one with the LEAST frequency in the current heap).
 * 4. At the end, the heap will contain exactly the 'k' elements with the HIGHEST frequencies.
 *
 * DRY RUN: nums = [1,1,1,2,2,3], k = 2
 * Frequencies: {1:3, 2:2, 3:1}
 * - Add 1: Heap = [1]
 * - Add 2: Heap = [2, 1] (Ordered by frequency ascending)
 * - Add 3: Heap = [3, 2, 1]. Size > 2, so poll(). '3' (lowest freq) is removed. Heap = [2, 1].
 * Result array: [1, 2]
 *
 * COMPLEXITY: Time: O(N log K) (Inserting into heap of size K takes log K). Space: O(N) for Map and Heap.
 */
import java.util.*;

/**
 * Learning supplement: frequency sorting costs O(n log n); a frequency map
 * and size-k min-heap cost O(n log k) and O(n) space. Examples:
 * {@code [1,1,1,2,2,3], k=2 -> [1,2]} and {@code [1], k=1 -> [1]}.
 * Invariant: the heap stores the k most frequent processed values, with the
 * smallest frequency at its root. Ask how ties should be ordered.
 */
public class TopKFrequent {
    public static int[] topKFrequent(int[] nums, int k) {
        // Step 1: Build the frequency map
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int n : nums) {
            frequencyMap.put(n, frequencyMap.getOrDefault(n, 0) + 1);
        }

        // Step 2: Build a Min-Heap based on the frequencies
        // n1 and n2 are keys. We compare their values (frequencies).
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (n1, n2) -> frequencyMap.get(n1) - frequencyMap.get(n2)
        );

        // Step 3: Keep the heap size exactly equal to K
        for (int num : frequencyMap.keySet()) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // Evict the least frequent element
            }
        }

        // Step 4: Extract the results
        int[] topK = new int[k];
        for (int i = 0; i < k; i++) {
            topK[i] = minHeap.poll();
        }

        return topK;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        System.out.println("Top K Frequent: " + Arrays.toString(topKFrequent(nums, k))); // Output: [2, 1]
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

## 19. Trapping Rain Water

**Class:** `TrappingRainWater`
**Source:** [`TrappingRainWater.java`](TrappingRainWater.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Trapping Rain Water
Given n non-negative integers representing an elevation map where the width of each bar is 1,
compute how much water it can trap after raining.

EXAMPLE:
Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6

LOGIC:
Water trapped above any bar 'i' depends on: min(maxLeftHeight, maxRightHeight) - height[i].
Instead of pre-calculating left and right maxes in O(N) space, use Two Pointers.
Pointers 'left' and 'right' start at opposite ends.
We track 'leftMax' and 'rightMax'.
If leftMax < rightMax, the bottleneck is on the left. We can confidently calculate trapped water
at 'left' based strictly on 'leftMax'. We add it to the total and increment 'left'.
Vice versa for the right side.

DRY RUN (Simplified): [0, 1, 0, 2]
- L=0, R=3. leftMax=0, rightMax=2.
- leftMax (0) < rightMax (2). Calculate L: max(0,0) - 0 = 0 water. L++.
- L=1 (val=1), R=3. leftMax=1, rightMax=2. L < R. Calculate L: max(1,1) - 1 = 0 water. L++.
- L=2 (val=0), R=3. leftMax=1, rightMax=2. L < R. Calculate L: 1 - 0 = +1 water. L++.
Result = 1.

COMPLEXITY: Time: O(N) (One pass). Space: O(1)

Learning supplement: per-index boundary scans are O(n^2); two pointers use
the lower known wall to compute water in O(n) time and O(1) space.
Examples: {@code [0,1,0,2,1,0,1,3,2,1,2,1] -> 6} and
{@code [4,2,0,3,2,5] -> 9}. Invariant: processed sides have their maximum
wall known, so the lower side's water is final. Ask why the lower wall is
sufficient.

Update maximums seen so far
The side with the lower max is the bottleneck, so we calculate water there
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (Simplified): [0, 1, 0, 2]
- L=0, R=3. leftMax=0, rightMax=2.
- leftMax (0) < rightMax (2). Calculate L: max(0,0) - 0 = 0 water. L++.
- L=1 (val=1), R=3. leftMax=1, rightMax=2. L < R. Calculate L: max(1,1) - 1 = 0 water. L++.
- L=2 (val=0), R=3. leftMax=1, rightMax=2. L < R. Calculate L: 1 - 0 = +1 water. L++.
Result = 1.

COMPLEXITY: Time: O(N) (One pass). Space: O(1)

Learning supplement: per-index boundary scans are O(n^2); two pointers use
the lower known wall to compute water in O(n) time and O(1) space.
Examples: {@code [0,1,0,2,1,0,1,3,2,1,2,1] -> 6} and
{@code [4,2,0,3,2,5] -> 9}. Invariant: processed sides have their maximum
wall known, so the lower side's water is final. Ask why the lower wall is
sufficient.

Update maximums seen so far
The side with the lower max is the bottleneck, so we calculate water there
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N) (One pass). Space: O(1) |

### Exact solution code

<details>
<summary>Open `TrappingRainWater.java`</summary>

```java
package DSA.JPMC;

/**
 * PROBLEM: Trapping Rain Water
 * Given n non-negative integers representing an elevation map where the width of each bar is 1,
 * compute how much water it can trap after raining.
 *
 * EXAMPLE:
 * Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * Output: 6
 *
 * LOGIC:
 * Water trapped above any bar 'i' depends on: min(maxLeftHeight, maxRightHeight) - height[i].
 * Instead of pre-calculating left and right maxes in O(N) space, use Two Pointers.
 * Pointers 'left' and 'right' start at opposite ends.
 * We track 'leftMax' and 'rightMax'.
 * If leftMax < rightMax, the bottleneck is on the left. We can confidently calculate trapped water
 * at 'left' based strictly on 'leftMax'. We add it to the total and increment 'left'.
 * Vice versa for the right side.
 *
 * DRY RUN (Simplified): [0, 1, 0, 2]
 * - L=0, R=3. leftMax=0, rightMax=2.
 * - leftMax (0) < rightMax (2). Calculate L: max(0,0) - 0 = 0 water. L++.
 * - L=1 (val=1), R=3. leftMax=1, rightMax=2. L < R. Calculate L: max(1,1) - 1 = 0 water. L++.
 * - L=2 (val=0), R=3. leftMax=1, rightMax=2. L < R. Calculate L: 1 - 0 = +1 water. L++.
 * Result = 1.
 *
 * COMPLEXITY: Time: O(N) (One pass). Space: O(1)
 */
/**
 * Learning supplement: per-index boundary scans are O(n^2); two pointers use
 * the lower known wall to compute water in O(n) time and O(1) space.
 * Examples: {@code [0,1,0,2,1,0,1,3,2,1,2,1] -> 6} and
 * {@code [4,2,0,3,2,5] -> 9}. Invariant: processed sides have their maximum
 * wall known, so the lower side's water is final. Ask why the lower wall is
 * sufficient.
 */
public class TrappingRainWater {
    public static int trap(int[] height) {
        if (height == null || height.length == 0) return 0;

        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int waterTrapped = 0;

        while (left < right) {
            // Update maximums seen so far
            if (height[left] > leftMax) leftMax = height[left];
            if (height[right] > rightMax) rightMax = height[right];

            // The side with the lower max is the bottleneck, so we calculate water there
            if (leftMax < rightMax) {
                waterTrapped += Math.max(0, leftMax - height[left]);
                left++;
            } else {
                waterTrapped += Math.max(0, rightMax - height[right]);
                right--;
            }
        }
        return waterTrapped;
    }

    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Water trapped: " + trap(height)); // Output: 6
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

## 20. Valid Parentheses

**Class:** `ValidParentheses`
**Source:** [`ValidParentheses.java`](ValidParentheses.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Valid Parentheses
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
determine if the input string is valid.
Valid rules: Open brackets must be closed by the same type of brackets in the correct order.

EXAMPLE:
Input: s = "()[]{}" -> Output: true
Input: s = "([)]"   -> Output: false

LOGIC:
1. Initialize an empty Stack.
2. Loop through every character in the string.
3. If it's an opening bracket, PUSH its corresponding closing bracket onto the stack.
4. If it's a closing bracket, POP from the stack and check if it matches the current character.
   If the stack is empty (meaning no opening bracket existed) or the characters don't match, return false.
5. At the end, if the stack is completely empty, it's valid.

DRY RUN: s = "{[]}"
- Char '{': push '}' to stack. Stack: ['}']
- Char '[': push ']' to stack. Stack: ['}', ']']
- Char ']': pop from stack (is ']'). Matches current char! Stack: ['}']
- Char '}': pop from stack (is '}'). Matches current char! Stack: empty.
- End of string, stack is empty -> true.

COMPLEXITY: Time: O(N) to traverse string. Space: O(N) worst case if all characters are opening brackets.

Learning supplement: repeatedly deleting pairs may be O(n^2); a stack scan
is O(n) time and O(n) space. Examples: {@code "()[]{}" -> true} and
{@code "(]" -> false}. Invariant: the stack contains unmatched opening
brackets for the processed prefix. A closer must match the top; leftovers
make the final result false. Ask what an empty stack means on a closer.

If it's a closing bracket, the stack shouldn't be empty
and the top element should match the current character
If stack is empty, all brackets were successfully closed
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "()[]{}"

index : 0 1 2 3 4 5
value : ( ) [ ] { }
```

#### Actual state trace from the source

```text
DRY RUN: s = "{[]}"
- Char '{': push '}' to stack. Stack: ['}']
- Char '[': push ']' to stack. Stack: ['}', ']']
- Char ']': pop from stack (is ']'). Matches current char! Stack: ['}']
- Char '}': pop from stack (is '}'). Matches current char! Stack: empty.
- End of string, stack is empty -> true.

COMPLEXITY: Time: O(N) to traverse string. Space: O(N) worst case if all characters are opening brackets.

Learning supplement: repeatedly deleting pairs may be O(n^2); a stack scan
is O(n) time and O(n) space. Examples: {@code "()[]{}" -> true} and
{@code "(]" -> false}. Invariant: the stack contains unmatched opening
brackets for the processed prefix. A closer must match the top; leftovers
make the final result false. Ask what an empty stack means on a closer.

If it's a closing bracket, the stack shouldn't be empty
and the top element should match the current character
If stack is empty, all brackets were successfully closed
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N) to traverse string. Space: O(N) worst case if all characters are opening brackets. |

### Exact solution code

<details>
<summary>Open `ValidParentheses.java`</summary>

```java
package DSA.JPMC; /**
 * PROBLEM: Valid Parentheses
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
 * determine if the input string is valid.
 * Valid rules: Open brackets must be closed by the same type of brackets in the correct order.
 *
 * EXAMPLE:
 * Input: s = "()[]{}" -> Output: true
 * Input: s = "([)]"   -> Output: false
 *
 * LOGIC:
 * 1. Initialize an empty Stack.
 * 2. Loop through every character in the string.
 * 3. If it's an opening bracket, PUSH its corresponding closing bracket onto the stack.
 * 4. If it's a closing bracket, POP from the stack and check if it matches the current character.
 *    If the stack is empty (meaning no opening bracket existed) or the characters don't match, return false.
 * 5. At the end, if the stack is completely empty, it's valid.
 *
 * DRY RUN: s = "{[]}"
 * - Char '{': push '}' to stack. Stack: ['}']
 * - Char '[': push ']' to stack. Stack: ['}', ']']
 * - Char ']': pop from stack (is ']'). Matches current char! Stack: ['}']
 * - Char '}': pop from stack (is '}'). Matches current char! Stack: empty.
 * - End of string, stack is empty -> true.
 *
 * COMPLEXITY: Time: O(N) to traverse string. Space: O(N) worst case if all characters are opening brackets.
 */
import java.util.Stack;

/**
 * Learning supplement: repeatedly deleting pairs may be O(n^2); a stack scan
 * is O(n) time and O(n) space. Examples: {@code "()[]{}" -> true} and
 * {@code "(]" -> false}. Invariant: the stack contains unmatched opening
 * brackets for the processed prefix. A closer must match the top; leftovers
 * make the final result false. Ask what an empty stack means on a closer.
 */
public class ValidParentheses {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                // If it's a closing bracket, the stack shouldn't be empty
                // and the top element should match the current character
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }
        // If stack is empty, all brackets were successfully closed
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("Is '()[]{}' valid? " + isValid("()[]{}")); // Output: true
        System.out.println("Is '([)]' valid? " + isValid("([)]"));     // Output: false
    }
}
```

</details>

### Debugging checkpoints

1. Print the stack before and after each push or pop.
2. State what unresolved item each stack entry represents.
3. Check empty-stack behavior before peeking or popping.
4. Test duplicates and a monotonic increasing/decreasing input.

---
