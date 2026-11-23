# JPMC Path Interview Problems: Visual Problem Guide

This directory contains **12 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Child directory guides

- [JPMC Java Theory and Design](theory/README.md)

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Combination Sum II (LeetCode 40 / HackerRank Variant) | [`CombinationSum2.java`](CombinationSum2.java) | Array, string, or simulation |
| 2 | Coin Change | [`CoinChange.java`](CoinChange.java) | Dynamic programming |
| 3 | Dijkstra's Algorithm | [`DijkstraAlgorithm.java`](DijkstraAlgorithm.java) | Array, string, or simulation |
| 4 | How to find duplicate strings in a list of strings? | [`FindDuplicates.java`](FindDuplicates.java) | Array, string, or simulation |
| 5 | Longest Common Prefix | [`LongestCommonPrefix.java`](LongestCommonPrefix.java) | Array, string, or simulation |
| 6 | Longest Increasing Subsequence (LIS) | [`LongestIncreasingSubsequence.java`](LongestIncreasingSubsequence.java) | Dynamic programming |
| 7 | Missing Number | [`MissingNumber.java`](MissingNumber.java) | Array, string, or simulation |
| 8 | Move all zeroes to the end of an array. | [`MoveZeroes.java`](MoveZeroes.java) | Array, string, or simulation |
| 9 | Reverse-add Palindrome | [`ReverseAddPalindrome.java`](ReverseAddPalindrome.java) | Array, string, or simulation |
| 10 | Given an array, remove all odd numbers, multiply each remaining number | [`StreamOperations.java`](StreamOperations.java) | Array, string, or simulation |
| 11 | Valid Anagram | [`ValidAnagram.java`](ValidAnagram.java) | Array, string, or simulation |
| 12 | Check if a string is a palindrome. | [`ValidPalindrome.java`](ValidPalindrome.java) | Array, string, or simulation |

---

## 1. Combination Sum II (LeetCode 40 / HackerRank Variant)

**Class:** `CombinationSum2`
**Source:** [`CombinationSum2.java`](CombinationSum2.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Combination Sum II (LeetCode 40 / HackerRank Variant)

Given a collection of candidate numbers (candidates) and a target number (target),
find all unique combinations in candidates where the candidate numbers sum to target.

Constraints & Rules:
1. Each number in candidates may only be used ONCE per combination.
2. The solution set must NOT contain duplicate combinations.
3. All numbers (including target) are positive integers.

Example:
  Input:  candidates = [10, 1, 2, 7, 6, 1, 5], target = 8
  Output: [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]

CORE MECHANICS & WHY THIS LOGIC WORKS:
1. Sorting Step (Crucial):
   Sorting brings identical elements next to each other:
     Raw:    [10, 1, 2, 7, 6, 1, 5]
     Sorted: [1, 1, 2, 5, 6, 7, 10]

2. The Duplicate-Skipping Condition: `if (i > start && arr[i] == arr[i - 1]) continue;`
   - `start` is the index where this recursion frame began picking elements.
   - When `i == start`: We are picking the first copy of a duplicate value at
     this branch level. This is VALID because duplicate values can appear in
     different positions of the same combination (e.g., [1, 1, 6]).
   - When `i > start` and `arr[i] == arr[i - 1]`: We are picking a sibling
     alternative at the SAME tree level. Since `arr[i - 1]` already explored
     all combinations starting with this value at this position, picking `arr[i]`
     would produce exact clone combinations. We skip it!

3. Early Pruning: `if (arr[i] > remain) break;`
   Because `arr` is sorted, if the current element exceeds `remain`, every
   subsequent element `arr[i+1 ... n-1]` is guaranteed to exceed `remain` as well.
   We can immediately break the loop instead of making useless recursive calls.

STEP-BY-STEP DRY RUN:
Candidates (Sorted) = [1, 1, 2, 5, 6, 7, 10], Target = 8

Call 1: start=0, remain=8, current=[]
- i = 0 (val = 1):
    current = [1], recurse(start=1, remain=7)
    - i = 1 (val = 1, i == start -> allowed):
        current = [1, 1], recurse(start=2, remain=6)
        - i = 2 (val = 2): current = [1, 1, 2], recurse(start=3, remain=4)
            - i = 3 (val = 5 > 4) -> break!
        - i = 3 (val = 5): current = [1, 1, 5], recurse(start=4, remain=1)
            - i = 4 (val = 6 > 1) -> break!
        - i = 4 (val = 6): current = [1, 1, 6], recurse(start=5, remain=0)
            -> MATCH FOUND! Save [1, 1, 6] to results.
        - i = 5 (val = 7 > 6) -> break!
    - i = 2 (val = 2):
        current = [1, 2], recurse(start=3, remain=5)
        - i = 3 (val = 5): current = [1, 2, 5], recurse(start=4, remain=0)
            -> MATCH FOUND! Save [1, 2, 5] to results.
        - i = 4 (val = 6 > 5) -> break!
    - i = 3 (val = 5): current = [1, 5], recurse(start=4, remain=2) -> i=4 (6>2) break!
    - i = 4 (val = 6): current = [1, 6], recurse(start=5, remain=1) -> i=5 (7>1) break!
    - i = 5 (val = 7): current = [1, 7], recurse(start=6, remain=0)
        -> MATCH FOUND! Save [1, 7] to results.
    - i = 6 (val = 10 > 7) -> break!

- i = 1 (val = 1, i > start && arr[1] == arr[0] -> DUPLICATE AT LEVEL 0):
    -> SKIPPED! (Prevents duplicate [1, 2, 5], [1, 7], etc.)

- i = 2 (val = 2):
    current = [2], recurse(start=3, remain=6)
    - i = 3 (val = 5): current = [2, 5], recurse(start=4, remain=1) -> break!
    - i = 4 (val = 6): current = [2, 6], recurse(start=5, remain=0)
        -> MATCH FOUND! Save [2, 6] to results.
    - i = 5 (val = 7 > 6) -> break!

- i = 3 (val = 5):
    current = [5], recurse(start=4, remain=3)
    - i = 4 (val = 6 > 3) -> break!

- i = 4 (val = 6):
    current = [6], recurse(start=5, remain=2)
    - i = 5 (val = 7 > 2) -> break!

- i = 5 (val = 7):
    current = [7], recurse(start=6, remain=1)
    - i = 6 (val = 10 > 1) -> break!

- i = 6 (val = 10 > 8):
    -> break!

Final Result: [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]

COMPLEXITY:
- Time Complexity:  O(2^N) in worst case (every element either included or excluded).
                    Sorting takes O(N log N). Early pruning makes practical runtime
                    far lower than theoretical upper bound.
- Space Complexity: O(N) auxiliary space for recursion stack and current list.

Step 1: Sort candidates to bring duplicates together and allow break optimization
Step 2: Trigger recursive backtracking
Base Case: Remaining balance resolved to 0 -> combination discovered
Rule 1: Skip duplicate values at the same recursive decision level
Rule 2: Prune exploration - since arr is sorted, future elements are all > remain
Standard Backtracking template: Choose -> Explore -> Un-choose
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
STEP-BY-STEP DRY RUN:
Candidates (Sorted) = [1, 1, 2, 5, 6, 7, 10], Target = 8

Call 1: start=0, remain=8, current=[]
- i = 0 (val = 1):
    current = [1], recurse(start=1, remain=7)
    - i = 1 (val = 1, i == start -> allowed):
        current = [1, 1], recurse(start=2, remain=6)
        - i = 2 (val = 2): current = [1, 1, 2], recurse(start=3, remain=4)
            - i = 3 (val = 5 > 4) -> break!
        - i = 3 (val = 5): current = [1, 1, 5], recurse(start=4, remain=1)
            - i = 4 (val = 6 > 1) -> break!
        - i = 4 (val = 6): current = [1, 1, 6], recurse(start=5, remain=0)
            -> MATCH FOUND! Save [1, 1, 6] to results.
        - i = 5 (val = 7 > 6) -> break!
    - i = 2 (val = 2):
        current = [1, 2], recurse(start=3, remain=5)
        - i = 3 (val = 5): current = [1, 2, 5], recurse(start=4, remain=0)
            -> MATCH FOUND! Save [1, 2, 5] to results.
        - i = 4 (val = 6 > 5) -> break!
    - i = 3 (val = 5): current = [1, 5], recurse(start=4, remain=2) -> i=4 (6>2) break!
    - i = 4 (val = 6): current = [1, 6], recurse(start=5, remain=1) -> i=5 (7>1) break!
    - i = 5 (val = 7): current = [1, 7], recurse(start=6, remain=0)
        -> MATCH FOUND! Save [1, 7] to results.
    - i = 6 (val = 10 > 7) -> break!

- i = 1 (val = 1, i > start && arr[1] == arr[0] -> DUPLICATE AT LEVEL 0):
    -> SKIPPED! (Prevents duplicate [1, 2, 5], [1, 7], etc.)

- i = 2 (val = 2):
    current = [2], recurse(start=3, remain=6)
    - i = 3 (val = 5): current = [2, 5], recurse(start=4, remain=1) -> break!
    - i = 4 (val = 6): current = [2, 6], recurse(start=5, remain=0)
        -> MATCH FOUND! Save [2, 6] to results.
    - i = 5 (val = 7 > 6) -> break!

- i = 3 (val = 5):
    current = [5], recurse(start=4, remain=3)
    - i = 4 (val = 6 > 3) -> break!

- i = 4 (val = 6):
    current = [6], recurse(start=5, remain=2)
    - i = 5 (val = 7 > 2) -> break!

- i = 5 (val = 7):
    current = [7], recurse(start=6, remain=1)
    - i = 6 (val = 10 > 1) -> break!

- i = 6 (val = 10 > 8):
    -> break!

Final Result: [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time Complexity: O(2^N) in worst case (every element either included or excluded). |
| Space Complexity: O(N) auxiliary space for recursion stack and current list. |

### Exact solution code

<details>
<summary>Open `CombinationSum2.java`</summary>

```java
package DSA.JPMC.path;

import java.util.*;

/**
 * ============================================================================
 * PROBLEM: Combination Sum II (LeetCode 40 / HackerRank Variant)
 * ============================================================================
 *
 * Given a collection of candidate numbers (candidates) and a target number (target),
 * find all unique combinations in candidates where the candidate numbers sum to target.
 *
 * Constraints & Rules:
 * 1. Each number in candidates may only be used ONCE per combination.
 * 2. The solution set must NOT contain duplicate combinations.
 * 3. All numbers (including target) are positive integers.
 *
 * Example:
 *   Input:  candidates = [10, 1, 2, 7, 6, 1, 5], target = 8
 *   Output: [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]
 *
 * ============================================================================
 * CORE MECHANICS & WHY THIS LOGIC WORKS:
 * ============================================================================
 * 1. Sorting Step (Crucial):
 *    Sorting brings identical elements next to each other:
 *      Raw:    [10, 1, 2, 7, 6, 1, 5]
 *      Sorted: [1, 1, 2, 5, 6, 7, 10]
 *
 * 2. The Duplicate-Skipping Condition: `if (i > start && arr[i] == arr[i - 1]) continue;`
 *    - `start` is the index where this recursion frame began picking elements.
 *    - When `i == start`: We are picking the first copy of a duplicate value at
 *      this branch level. This is VALID because duplicate values can appear in
 *      different positions of the same combination (e.g., [1, 1, 6]).
 *    - When `i > start` and `arr[i] == arr[i - 1]`: We are picking a sibling
 *      alternative at the SAME tree level. Since `arr[i - 1]` already explored
 *      all combinations starting with this value at this position, picking `arr[i]`
 *      would produce exact clone combinations. We skip it!
 *
 * 3. Early Pruning: `if (arr[i] > remain) break;`
 *    Because `arr` is sorted, if the current element exceeds `remain`, every
 *    subsequent element `arr[i+1 ... n-1]` is guaranteed to exceed `remain` as well.
 *    We can immediately break the loop instead of making useless recursive calls.
 *
 * ============================================================================
 * STEP-BY-STEP DRY RUN:
 * Candidates (Sorted) = [1, 1, 2, 5, 6, 7, 10], Target = 8
 * ============================================================================
 *
 * Call 1: start=0, remain=8, current=[]
 * ----------------------------------------------------------------------------
 * - i = 0 (val = 1):
 *     current = [1], recurse(start=1, remain=7)
 *     - i = 1 (val = 1, i == start -> allowed):
 *         current = [1, 1], recurse(start=2, remain=6)
 *         - i = 2 (val = 2): current = [1, 1, 2], recurse(start=3, remain=4)
 *             - i = 3 (val = 5 > 4) -> break!
 *         - i = 3 (val = 5): current = [1, 1, 5], recurse(start=4, remain=1)
 *             - i = 4 (val = 6 > 1) -> break!
 *         - i = 4 (val = 6): current = [1, 1, 6], recurse(start=5, remain=0)
 *             -> MATCH FOUND! Save [1, 1, 6] to results.
 *         - i = 5 (val = 7 > 6) -> break!
 *     - i = 2 (val = 2):
 *         current = [1, 2], recurse(start=3, remain=5)
 *         - i = 3 (val = 5): current = [1, 2, 5], recurse(start=4, remain=0)
 *             -> MATCH FOUND! Save [1, 2, 5] to results.
 *         - i = 4 (val = 6 > 5) -> break!
 *     - i = 3 (val = 5): current = [1, 5], recurse(start=4, remain=2) -> i=4 (6>2) break!
 *     - i = 4 (val = 6): current = [1, 6], recurse(start=5, remain=1) -> i=5 (7>1) break!
 *     - i = 5 (val = 7): current = [1, 7], recurse(start=6, remain=0)
 *         -> MATCH FOUND! Save [1, 7] to results.
 *     - i = 6 (val = 10 > 7) -> break!
 *
 * - i = 1 (val = 1, i > start && arr[1] == arr[0] -> DUPLICATE AT LEVEL 0):
 *     -> SKIPPED! (Prevents duplicate [1, 2, 5], [1, 7], etc.)
 *
 * - i = 2 (val = 2):
 *     current = [2], recurse(start=3, remain=6)
 *     - i = 3 (val = 5): current = [2, 5], recurse(start=4, remain=1) -> break!
 *     - i = 4 (val = 6): current = [2, 6], recurse(start=5, remain=0)
 *         -> MATCH FOUND! Save [2, 6] to results.
 *     - i = 5 (val = 7 > 6) -> break!
 *
 * - i = 3 (val = 5):
 *     current = [5], recurse(start=4, remain=3)
 *     - i = 4 (val = 6 > 3) -> break!
 *
 * - i = 4 (val = 6):
 *     current = [6], recurse(start=5, remain=2)
 *     - i = 5 (val = 7 > 2) -> break!
 *
 * - i = 5 (val = 7):
 *     current = [7], recurse(start=6, remain=1)
 *     - i = 6 (val = 10 > 1) -> break!
 *
 * - i = 6 (val = 10 > 8):
 *     -> break!
 *
 * Final Result: [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]
 *
 * ============================================================================
 * COMPLEXITY:
 * ============================================================================
 * - Time Complexity:  O(2^N) in worst case (every element either included or excluded).
 *                     Sorting takes O(N log N). Early pruning makes practical runtime
 *                     far lower than theoretical upper bound.
 * - Space Complexity: O(N) auxiliary space for recursion stack and current list.
 * ============================================================================
 */
public class CombinationSum2 {

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> results = new ArrayList<>();
        if (candidates == null || candidates.length == 0) {
            return results;
        }

        // Step 1: Sort candidates to bring duplicates together and allow break optimization
        Arrays.sort(candidates);

        // Step 2: Trigger recursive backtracking
        backtrack(candidates, target, 0, new ArrayList<>(), results);

        return results;
    }

    private static void backtrack(int[] arr, int remain, int start, List<Integer> current, List<List<Integer>> results) {
        // Base Case: Remaining balance resolved to 0 -> combination discovered
        if (remain == 0) {
            results.add(new ArrayList<>(current)); // Deep copy current path
            return;
        }

        for (int i = start; i < arr.length; i++) {
            // Rule 1: Skip duplicate values at the same recursive decision level
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            // Rule 2: Prune exploration - since arr is sorted, future elements are all > remain
            if (arr[i] > remain) {
                break;
            }

            // Standard Backtracking template: Choose -> Explore -> Un-choose
            current.add(arr[i]);
            backtrack(arr, remain - arr[i], i + 1, current, results); // i + 1 ensures elements are used at most once
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] candidates = {10, 1, 2, 7, 6, 1, 5};
        int target = 8;

        List<List<Integer>> combinations = combinationSum2(candidates, target);

        System.out.println("Input Candidates: " + Arrays.toString(candidates));
        System.out.println("Target: " + target);
        System.out.println("Unique Combinations: " + combinations);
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

## 2. Coin Change

**Class:** `CoinChange`
**Source:** [`CoinChange.java`](CoinChange.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Coin Change
You are given an integer array coins and an integer amount. Return the fewest number
of coins that you need to make up that amount. If it cannot be made up, return -1.

EXAMPLE: Input: coins = [1,2,5], amount = 11 -> Output: 3 (5 + 5 + 1)

LOGIC:
Use a DP array where dp[i] stores the minimum coins needed to make amount 'i'.
Initialize the array with an impossibly high number (amount + 1).
Base case: dp[0] = 0 (0 coins for amount 0).
For each coin, iterate through all amounts from the coin's value up to the target amount,
checking if using this coin yields a smaller total coin count.

COMPLEXITY: Time: O(amount * N), Space: O(amount)

Learning supplement: brute-force coin-choice recursion is exponential;
bottom-up DP is O(amount * numberOfCoins) time and O(amount) space.
Examples: {@code [1,2,5],11 -> 3} and {@code [2],3 -> -1}. Invariant:
dp[a] is the fewest coins currently known for amount a. For amount 3 with
coins 1 and 2, dp becomes [0,1,1,2]. Ask why the loop allows repeated use
of a denomination and what sentinel means unreachable.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete one-dimensional DP trace:

coins = [1,2,5], amount = 11
initial dp = [0, inf, inf, inf, inf, inf, inf, inf, inf, inf, inf, inf]
after coin 1: dp[0..5] = [0,1,2,3,4,5]
after coin 2: dp[0..5] = [0,1,1,2,2,3]
after coin 5: dp[0..11] = [0,1,1,2,2,1,2,2,3,3,2,3]

dp[11] = 3, formed by 5 + 5 + 1. Each update compares dp[amount] with dp[amount-coin] + 1.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(amount * N), Space: O(amount) |

### Exact solution code

<details>
<summary>Open `CoinChange.java`</summary>

```java
package DSA.JPMC.path; /**
 * PROBLEM: Coin Change
 * You are given an integer array coins and an integer amount. Return the fewest number
 * of coins that you need to make up that amount. If it cannot be made up, return -1.
 *
 * EXAMPLE: Input: coins = [1,2,5], amount = 11 -> Output: 3 (5 + 5 + 1)
 *
 * LOGIC:
 * Use a DP array where dp[i] stores the minimum coins needed to make amount 'i'.
 * Initialize the array with an impossibly high number (amount + 1).
 * Base case: dp[0] = 0 (0 coins for amount 0).
 * For each coin, iterate through all amounts from the coin's value up to the target amount,
 * checking if using this coin yields a smaller total coin count.
 *
 * COMPLEXITY: Time: O(amount * N), Space: O(amount)
 */
import java.util.Arrays;

/**
 * Learning supplement: brute-force coin-choice recursion is exponential;
 * bottom-up DP is O(amount * numberOfCoins) time and O(amount) space.
 * Examples: {@code [1,2,5],11 -> 3} and {@code [2],3 -> -1}. Invariant:
 * dp[a] is the fewest coins currently known for amount a. For amount 3 with
 * coins 1 and 2, dp becomes [0,1,1,2]. Ask why the loop allows repeated use
 * of a denomination and what sentinel means unreachable.
 */
public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // Use amount + 1 as "infinity"
        dp[0] = 0;

        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println("Min coins: " + coinChange(new int[]{1, 2, 5}, 11)); // 3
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

## 3. Dijkstra's Algorithm

**Class:** `DijkstraAlgorithm`
**Source:** [`DijkstraAlgorithm.java`](DijkstraAlgorithm.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Dijkstra's Algorithm
Find the shortest path from a starting node to all other nodes in a weighted graph.

LOGIC:
1. Maintain an array `distances` tracking the shortest known distance to every node.
   Initialize the start node's distance to 0, and all others to Infinity (Integer.MAX_VALUE).
2. Use a Min-Heap (PriorityQueue) to constantly fetch the node with the smallest known distance.
3. Pop a node from the heap. Iterate through all its neighboring edges.
4. Relaxation Step: If (Distance to current node + weight of edge to neighbor) is LESS
   than the currently known distance to the neighbor, update the neighbor's distance and
   push the neighbor into the PriorityQueue.
5. Repeat until the PriorityQueue is empty.

COMPLEXITY: Time: O(E log V) where E is edges, V is vertices. Space: O(V).

Learning supplement: trying every path can be exponential; with
non-negative edge weights, a min-heap relaxation algorithm costs
O((V+E) log V) time and O(V+E) space. Examples: edges 0->1 (4),
0->2 (1), 2->1 (2) give dist(1)=3; an unreachable node remains infinity.
Invariant: when the smallest queued distance is removed (and stale entries
are ignored), it is final. Dry run: start 0, discover 1=4 and 2=1, then
relax 2->1 to 3. Ask why negative edges invalidate the greedy choice.

Expected Output:
           To Node 0 -> Distance: 0
           To Node 1 -> Distance: 3  (0 -> 2 -> 1)
           To Node 2 -> Distance: 1  (0 -> 2)
           To Node 3 -> Distance: 4  (0 -> 2 -> 1 -> 3)
           To Node 4 -> Distance: 7  (0 -> 2 -> 1 -> 3 -> 4)

Class representing an edge connecting a node to a neighbor with a specific weight
Class representing a node in the PriorityQueue
This ensures the PriorityQueue is a Min-Heap sorted by shortest distance
Fetch the node with the shortest known path so far
Minor optimization: if we pulled an outdated (longer) path from the heap, skip it
Iterate over all neighbors of the current node
RELAXATION: If we found a strictly shorter path to the neighbor
Print final shortest distances
Building the graph (Adjacency List)
0 -> (1, weight 4), (2, weight 1)
1 -> (3, weight 1)
2 -> (1, weight 2), (3, weight 5)
3 -> (4, weight 3)
Run Dijkstra starting from node 0
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
are ignored), it is final. Dry run: start 0, discover 1=4 and 2=1, then
relax 2->1 to 3. Ask why negative edges invalidate the greedy choice.

Expected Output:
           To Node 0 -> Distance: 0
           To Node 1 -> Distance: 3  (0 -> 2 -> 1)
           To Node 2 -> Distance: 1  (0 -> 2)
           To Node 3 -> Distance: 4  (0 -> 2 -> 1 -> 3)
           To Node 4 -> Distance: 7  (0 -> 2 -> 1 -> 3 -> 4)

Class representing an edge connecting a node to a neighbor with a specific weight
Class representing a node in the PriorityQueue
This ensures the PriorityQueue is a Min-Heap sorted by shortest distance
Fetch the node with the shortest known path so far
Minor optimization: if we pulled an outdated (longer) path from the heap, skip it
Iterate over all neighbors of the current node
RELAXATION: If we found a strictly shorter path to the neighbor
Print final shortest distances
Building the graph (Adjacency List)
0 -> (1, weight 4), (2, weight 1)
1 -> (3, weight 1)
2 -> (1, weight 2), (3, weight 5)
3 -> (4, weight 3)
Run Dijkstra starting from node 0
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(E log V) where E is edges, V is vertices. Space: O(V). |

### Exact solution code

<details>
<summary>Open `DijkstraAlgorithm.java`</summary>

```java
package DSA.JPMC.path; /**
 * PROBLEM: Dijkstra's Algorithm
 * Find the shortest path from a starting node to all other nodes in a weighted graph.
 *
 * LOGIC:
 * 1. Maintain an array `distances` tracking the shortest known distance to every node.
 *    Initialize the start node's distance to 0, and all others to Infinity (Integer.MAX_VALUE).
 * 2. Use a Min-Heap (PriorityQueue) to constantly fetch the node with the smallest known distance.
 * 3. Pop a node from the heap. Iterate through all its neighboring edges.
 * 4. Relaxation Step: If (Distance to current node + weight of edge to neighbor) is LESS
 *    than the currently known distance to the neighbor, update the neighbor's distance and
 *    push the neighbor into the PriorityQueue.
 * 5. Repeat until the PriorityQueue is empty.
 *
 * COMPLEXITY: Time: O(E log V) where E is edges, V is vertices. Space: O(V).
 */
import java.util.*;

/**
 * Learning supplement: trying every path can be exponential; with
 * non-negative edge weights, a min-heap relaxation algorithm costs
 * O((V+E) log V) time and O(V+E) space. Examples: edges 0->1 (4),
 * 0->2 (1), 2->1 (2) give dist(1)=3; an unreachable node remains infinity.
 * Invariant: when the smallest queued distance is removed (and stale entries
 * are ignored), it is final. Dry run: start 0, discover 1=4 and 2=1, then
 * relax 2->1 to 3. Ask why negative edges invalidate the greedy choice.
 */
public class DijkstraAlgorithm {

    // Class representing an edge connecting a node to a neighbor with a specific weight
    static class Edge {
        int targetNode;
        int weight;
        public Edge(int targetNode, int weight) {
            this.targetNode = targetNode;
            this.weight = weight;
        }
    }

    // Class representing a node in the PriorityQueue
    static class Node implements Comparable<Node> {
        int id;
        int distance;
        public Node(int id, int distance) {
            this.id = id;
            this.distance = distance;
        }

        // This ensures the PriorityQueue is a Min-Heap sorted by shortest distance
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    public static void dijkstra(Map<Integer, List<Edge>> graph, int startNode, int numNodes) {
        int[] distances = new int[numNodes];
        Arrays.fill(distances, Integer.MAX_VALUE); // Initialize to Infinity
        distances[startNode] = 0;

        PriorityQueue<Node> minHeap = new PriorityQueue<>();
        minHeap.add(new Node(startNode, 0));

        while (!minHeap.isEmpty()) {
            // Fetch the node with the shortest known path so far
            Node currentNode = minHeap.poll();
            int currentId = currentNode.id;

            // Minor optimization: if we pulled an outdated (longer) path from the heap, skip it
            if (currentNode.distance > distances[currentId]) {
                continue;
            }

            // Iterate over all neighbors of the current node
            List<Edge> neighbors = graph.getOrDefault(currentId, new ArrayList<>());
            for (Edge edge : neighbors) {
                int neighborId = edge.targetNode;
                int newDistance = distances[currentId] + edge.weight;

                // RELAXATION: If we found a strictly shorter path to the neighbor
                if (newDistance < distances[neighborId]) {
                    distances[neighborId] = newDistance; // Update shortest distance
                    minHeap.add(new Node(neighborId, newDistance)); // Push to heap for processing
                }
            }
        }

        // Print final shortest distances
        System.out.println("Shortest distances from Node " + startNode + ":");
        for (int i = 0; i < numNodes; i++) {
            System.out.println("To Node " + i + " -> Distance: " + distances[i]);
        }
    }

    public static void main(String[] args) {
        int numNodes = 5;
        Map<Integer, List<Edge>> graph = new HashMap<>();

        // Building the graph (Adjacency List)
        // 0 -> (1, weight 4), (2, weight 1)
        graph.put(0, Arrays.asList(new Edge(1, 4), new Edge(2, 1)));
        // 1 -> (3, weight 1)
        graph.put(1, Arrays.asList(new Edge(3, 1)));
        // 2 -> (1, weight 2), (3, weight 5)
        graph.put(2, Arrays.asList(new Edge(1, 2), new Edge(3, 5)));
        // 3 -> (4, weight 3)
        graph.put(3, Arrays.asList(new Edge(4, 3)));
        graph.put(4, new ArrayList<>());

        // Run Dijkstra starting from node 0
        dijkstra(graph, 0, numNodes);

        /* Expected Output:
           To Node 0 -> Distance: 0
           To Node 1 -> Distance: 3  (0 -> 2 -> 1)
           To Node 2 -> Distance: 1  (0 -> 2)
           To Node 3 -> Distance: 4  (0 -> 2 -> 1 -> 3)
           To Node 4 -> Distance: 7  (0 -> 2 -> 1 -> 3 -> 4)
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

## 4. How to find duplicate strings in a list of strings?

**Class:** `FindDuplicates`
**Source:** [`FindDuplicates.java`](FindDuplicates.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: How to find duplicate strings in a list of strings?

EXAMPLE:
Input: ["apple", "banana", "apple", "orange", "banana", "grape"]
Output: ["apple", "banana"]

LOGIC:
A HashSet's `add()` method returns 'true' if the element is successfully added (it was new).
It returns 'false' if the element was ALREADY in the set.
We can use this property inside a Java 8 Stream `filter` operation:
If `set.add(item)` is false, we know it's a duplicate, so we let it pass through the filter
and collect it into our results.

COMPLEXITY: Time: O(N), Space: O(N) for the Set.

Learning supplement: pairwise duplicate checks are O(n^2); a set/frequency
scan is expected O(n) time and O(n) space. Examples:
{@code [apple,pear,apple] -> [apple]} and {@code [a,b,c] -> []}.
Invariant: the tracking set/map represents the processed prefix. The main
list recognizes 2 and 3 when their later copies are visited. Ask whether
duplicate results should be unique and ordered.

Set to track elements we have already seen
Use Java 8 Streams to filter and collect duplicates
.add() returns false if the element is already present
The '!' operator flips it to true, so duplicates pass the filter
Output: [apple, banana]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "apple"

index : 0 1 2 3 4
value : a p p l e
```

#### Actual state trace from the source

```text
Concrete set trace:

input = [apple, banana, apple, orange, banana, grape]
| item | set before | add result | duplicate result |
|---|---|---|---|
| apple | {} | true | {} |
| banana | {apple} | true | {} |
| apple | {apple,banana} | false | {apple} |
| orange | {apple,banana} | true | {apple} |
| banana | {apple,banana,orange} | false | {apple,banana} |
| grape | ... | true | {apple,banana} |

false from set.add is the signal that the item was already present.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N), Space: O(N) for the Set. |

### Exact solution code

<details>
<summary>Open `FindDuplicates.java`</summary>

```java
package DSA.JPMC.path; /**
 * PROBLEM: How to find duplicate strings in a list of strings?
 *
 * EXAMPLE:
 * Input: ["apple", "banana", "apple", "orange", "banana", "grape"]
 * Output: ["apple", "banana"]
 *
 * LOGIC:
 * A HashSet's `add()` method returns 'true' if the element is successfully added (it was new).
 * It returns 'false' if the element was ALREADY in the set.
 * We can use this property inside a Java 8 Stream `filter` operation:
 * If `set.add(item)` is false, we know it's a duplicate, so we let it pass through the filter
 * and collect it into our results.
 *
 * COMPLEXITY: Time: O(N), Space: O(N) for the Set.
 */
import java.util.*;
import java.util.stream.Collectors;

/**
 * Learning supplement: pairwise duplicate checks are O(n^2); a set/frequency
 * scan is expected O(n) time and O(n) space. Examples:
 * {@code [apple,pear,apple] -> [apple]} and {@code [a,b,c] -> []}.
 * Invariant: the tracking set/map represents the processed prefix. The main
 * list recognizes 2 and 3 when their later copies are visited. Ask whether
 * duplicate results should be unique and ordered.
 */
public class FindDuplicates {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList(
            "apple", "banana", "apple", "orange", "banana", "grape"
        );

        // Set to track elements we have already seen
        Set<String> seenElements = new HashSet<>();

        // Use Java 8 Streams to filter and collect duplicates
        Set<String> duplicates = fruits.stream()
            // .add() returns false if the element is already present
            // The '!' operator flips it to true, so duplicates pass the filter
            .filter(fruit -> !seenElements.add(fruit))
            .collect(Collectors.toSet());

        System.out.println("Original List: " + fruits);
        System.out.println("Duplicate Items: " + duplicates);
        // Output: [apple, banana]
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

## 5. Longest Common Prefix

**Class:** `LongestCommonPrefix`
**Source:** [`LongestCommonPrefix.java`](LongestCommonPrefix.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Longest Common Prefix
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".

EXAMPLE:
Input: strs = ["flower", "flow", "flight"]
Output: "fl"

LOGIC (Horizontal Scanning):
1. Take the first string as the initial "prefix" (e.g., "flower").
2. Compare it with the next string ("flow").
3. Does "flow" start with "flower"? No.
   Trim the prefix by 1 character from the end (becomes "flowe").
   Keep trimming until the string starts with the prefix (prefix becomes "flow").
4. Move to the next string ("flight"). Keep trimming "flow" until it matches ("fl").

DRY RUN: ["flower", "flow", "flight"]
- prefix = "flower"
- Check "flow". Does "flow".startsWith("flower")? No.
  - Trim prefix -> "flowe" -> "flow". Now it matches!
- Check "flight". Does "flight".startsWith("flow")? No.
  - Trim prefix -> "flo" -> "fl". Now it matches!
- Loop ends. Result = "fl".

COMPLEXITY: Time: O(S) where S is the sum of all characters in all strings. Space: O(1).

Learning supplement: comparing every character of every pair is wasteful;
shrinking a candidate prefix across the strings is O(total input length)
time and O(1) extra space. Examples: {@code ["flower","flow","flight"] ->
"fl"} and {@code ["dog","racecar"] -> ""}. Invariant: prefix is common to
every processed string. Dry run shrinks "flower" to "flow", then "fl".
Ask what the empty array and an empty string should return.

Start by assuming the first word is the complete prefix
While the current string DOES NOT start with the prefix
String.indexOf() returns 0 if it is a prefix
Chop off the last character of the prefix
If we chopped it down to nothing, there is no common prefix at all
Output: "fl"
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
DRY RUN: ["flower", "flow", "flight"]
- prefix = "flower"
- Check "flow". Does "flow".startsWith("flower")? No.
  - Trim prefix -> "flowe" -> "flow". Now it matches!
- Check "flight". Does "flight".startsWith("flow")? No.
  - Trim prefix -> "flo" -> "fl". Now it matches!
- Loop ends. Result = "fl".

COMPLEXITY: Time: O(S) where S is the sum of all characters in all strings. Space: O(1).

Learning supplement: comparing every character of every pair is wasteful;
shrinking a candidate prefix across the strings is O(total input length)
time and O(1) extra space. Examples: {@code ["flower","flow","flight"] ->
"fl"} and {@code ["dog","racecar"] -> ""}. Invariant: prefix is common to
every processed string. Dry run shrinks "flower" to "flow", then "fl".
Ask what the empty array and an empty string should return.

Start by assuming the first word is the complete prefix
While the current string DOES NOT start with the prefix
String.indexOf() returns 0 if it is a prefix
Chop off the last character of the prefix
If we chopped it down to nothing, there is no common prefix at all
Output: "fl"
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(S) where S is the sum of all characters in all strings. Space: O(1). |

### Exact solution code

<details>
<summary>Open `LongestCommonPrefix.java`</summary>

```java
package DSA.JPMC.path;

/**
 * PROBLEM: Longest Common Prefix
 * Write a function to find the longest common prefix string amongst an array of strings.
 * If there is no common prefix, return an empty string "".
 *
 * EXAMPLE:
 * Input: strs = ["flower", "flow", "flight"]
 * Output: "fl"
 *
 * LOGIC (Horizontal Scanning):
 * 1. Take the first string as the initial "prefix" (e.g., "flower").
 * 2. Compare it with the next string ("flow").
 * 3. Does "flow" start with "flower"? No.
 *    Trim the prefix by 1 character from the end (becomes "flowe").
 *    Keep trimming until the string starts with the prefix (prefix becomes "flow").
 * 4. Move to the next string ("flight"). Keep trimming "flow" until it matches ("fl").
 *
 * DRY RUN: ["flower", "flow", "flight"]
 * - prefix = "flower"
 * - Check "flow". Does "flow".startsWith("flower")? No.
 *   - Trim prefix -> "flowe" -> "flow". Now it matches!
 * - Check "flight". Does "flight".startsWith("flow")? No.
 *   - Trim prefix -> "flo" -> "fl". Now it matches!
 * - Loop ends. Result = "fl".
 *
 * COMPLEXITY: Time: O(S) where S is the sum of all characters in all strings. Space: O(1).
 */
/**
 * Learning supplement: comparing every character of every pair is wasteful;
 * shrinking a candidate prefix across the strings is O(total input length)
 * time and O(1) extra space. Examples: {@code ["flower","flow","flight"] ->
 * "fl"} and {@code ["dog","racecar"] -> ""}. Invariant: prefix is common to
 * every processed string. Dry run shrinks "flower" to "flow", then "fl".
 * Ask what the empty array and an empty string should return.
 */
public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        // Start by assuming the first word is the complete prefix
        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            // While the current string DOES NOT start with the prefix
            // String.indexOf() returns 0 if it is a prefix
            while (strs[i].indexOf(prefix) != 0) {

                // Chop off the last character of the prefix
                prefix = prefix.substring(0, prefix.length() - 1);

                // If we chopped it down to nothing, there is no common prefix at all
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        String[] strs = {"flower", "flow", "flight"};
        System.out.println("Longest Common Prefix: " + longestCommonPrefix(strs));
        // Output: "fl"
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

## 6. Longest Increasing Subsequence (LIS)

**Class:** `LongestIncreasingSubsequence`
**Source:** [`LongestIncreasingSubsequence.java`](LongestIncreasingSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Longest Increasing Subsequence (LIS)
Given an integer array nums, return the length of the longest strictly increasing subsequence.

EXAMPLE: Input: nums = [10,9,2,5,3,7,101,18] -> Output: 4 ([2,3,7,101])

LOGIC (DP Approach):
Create a DP array where dp[i] represents the length of the LIS ending at index 'i'.
Initialize all dp values to 1 (every number is a subsequence of length 1 by itself).
For every number 'i', look back at all previous numbers 'j'.
If nums[i] > nums[j], it means nums[i] can extend the subsequence ending at 'j'.
So, dp[i] = max(dp[i], dp[j] + 1).
The answer is the maximum value in the DP array.

COMPLEXITY: Time: O(N^2), Space: O(N)
(Note: An O(N log N) solution exists using Binary Search, but DP is the standard expected answer).

Learning supplement: enumerating subsequences is exponential; O(n^2) DP
stores the best sequence ending at each index (the implementation's
approach). Examples: {@code [10,9,2,5,3,7,101,18] -> 4} and
{@code [7,7,7] -> 1}. Invariant: dp[i] is the longest increasing
subsequence ending at i. For the main input, [2,3,7,101] reaches length 4.
Ask how the O(n log n) tails method changes the invariant.

If current number is greater than previous, we can extend the sequence
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete LIS DP trace:

nums = [10,9,2,5,3,7,101,18]
dp[i] = best increasing subsequence ending at nums[i]
| value | dp value | best sequence ending here |
|---:|---:|---|
| 10 | 1 | [10] |
| 9 | 1 | [9] |
| 2 | 1 | [2] |
| 5 | 2 | [2,5] |
| 3 | 2 | [2,3] |
| 7 | 3 | [2,5,7] or [2,3,7] |
| 101 | 4 | [2,3,7,101] |
| 18 | 4 | [2,3,7,18] |

maxLength = 4.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N^2), Space: O(N) |

### Exact solution code

<details>
<summary>Open `LongestIncreasingSubsequence.java`</summary>

```java
package DSA.JPMC.path; /**
 * PROBLEM: Longest Increasing Subsequence (LIS)
 * Given an integer array nums, return the length of the longest strictly increasing subsequence.
 *
 * EXAMPLE: Input: nums = [10,9,2,5,3,7,101,18] -> Output: 4 ([2,3,7,101])
 *
 * LOGIC (DP Approach):
 * Create a DP array where dp[i] represents the length of the LIS ending at index 'i'.
 * Initialize all dp values to 1 (every number is a subsequence of length 1 by itself).
 * For every number 'i', look back at all previous numbers 'j'.
 * If nums[i] > nums[j], it means nums[i] can extend the subsequence ending at 'j'.
 * So, dp[i] = max(dp[i], dp[j] + 1).
 * The answer is the maximum value in the DP array.
 *
 * COMPLEXITY: Time: O(N^2), Space: O(N)
 * (Note: An O(N log N) solution exists using Binary Search, but DP is the standard expected answer).
 */
import java.util.Arrays;

/**
 * Learning supplement: enumerating subsequences is exponential; O(n^2) DP
 * stores the best sequence ending at each index (the implementation's
 * approach). Examples: {@code [10,9,2,5,3,7,101,18] -> 4} and
 * {@code [7,7,7] -> 1}. Invariant: dp[i] is the longest increasing
 * subsequence ending at i. For the main input, [2,3,7,101] reaches length 4.
 * Ask how the O(n log n) tails method changes the invariant.
 */
public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1); // Base case: min length is 1

        int maxLength = 1;

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                // If current number is greater than previous, we can extend the sequence
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLength = Math.max(maxLength, dp[i]); // Keep track of global max
        }

        return maxLength;
    }

    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("LIS length: " + lengthOfLIS(nums)); // 4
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

## 7. Missing Number

**Class:** `MissingNumber`
**Source:** [`MissingNumber.java`](MissingNumber.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Missing Number
Given an array containing n distinct numbers taken from 0, 1, 2, ..., n,
find the one that is missing from the array.

EXAMPLE: Input: [3, 0, 1] -> Output: 2 (Array size is 3, so expected numbers are 0,1,2,3)

LOGIC:
Use the mathematical formula for the sum of the first N numbers: Sum = N * (N + 1) / 2
Calculate the expected sum using the length of the array.
Calculate the actual sum of the array.
The difference between Expected Sum and Actual Sum is the missing number!

COMPLEXITY: Time: O(N), Space: O(1)

Learning supplement: sorting costs O(n log n) and a boolean table costs
O(n) space; XOR or arithmetic finds the missing value in O(n) time/O(1)
space. Examples: {@code [3,0,1] -> 2} and {@code [0,1] -> 2}. Invariant:
XOR cancels every present value with its expected counterpart. For the main
input, 0^1^2^3 combined with 3^0^1 leaves 2. Ask why XOR avoids overflow.

Expected sum of numbers from 0 to N
Actual sum of the elements in the array
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete sum-difference trace:

nums = [3,0,1], n = 3
expected numbers = [0,1,2,3]
expectedSum = 3 * 4 / 2 = 6
actualSum   = 3 + 0 + 1 = 4
missing     = expectedSum - actualSum = 6 - 4 = 2

The same invariant can be visualized with XOR: 0^1^2^3^3^0^1 cancels pairs and leaves 2.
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
<summary>Open `MissingNumber.java`</summary>

```java
package DSA.JPMC.path;

/**
 * PROBLEM: Missing Number
 * Given an array containing n distinct numbers taken from 0, 1, 2, ..., n,
 * find the one that is missing from the array.
 *
 * EXAMPLE: Input: [3, 0, 1] -> Output: 2 (Array size is 3, so expected numbers are 0,1,2,3)
 *
 * LOGIC:
 * Use the mathematical formula for the sum of the first N numbers: Sum = N * (N + 1) / 2
 * Calculate the expected sum using the length of the array.
 * Calculate the actual sum of the array.
 * The difference between Expected Sum and Actual Sum is the missing number!
 *
 * COMPLEXITY: Time: O(N), Space: O(1)
 */
/**
 * Learning supplement: sorting costs O(n log n) and a boolean table costs
 * O(n) space; XOR or arithmetic finds the missing value in O(n) time/O(1)
 * space. Examples: {@code [3,0,1] -> 2} and {@code [0,1] -> 2}. Invariant:
 * XOR cancels every present value with its expected counterpart. For the main
 * input, 0^1^2^3 combined with 3^0^1 leaves 2. Ask why XOR avoids overflow.
 */
public class MissingNumber {
    public static int missingNumber(int[] nums) {
        int n = nums.length;

        // Expected sum of numbers from 0 to N
        int expectedSum = n * (n + 1) / 2;

        // Actual sum of the elements in the array
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        System.out.println("Missing number: " + missingNumber(new int[]{3, 0, 1})); // 2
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

## 8. Move all zeroes to the end of an array.

**Class:** `MoveZeroes`
**Source:** [`MoveZeroes.java`](MoveZeroes.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Move all zeroes to the end of an array.
Given an integer array nums, move all 0's to the end of it while maintaining the
relative order of the non-zero elements. Must be done in-place without making a copy.

EXAMPLE:
Input: nums = [0, 1, 0, 3, 12]
Output: [1, 3, 12, 0, 0]

LOGIC:
Use a pointer (`insertPosition`) to keep track of where the next non-zero element should go.
Iterate through the array. Whenever we find a non-zero element, we place it at `insertPosition`
and increment `insertPosition`.
After the loop, all non-zero elements are in their correct relative order at the front.
Finally, fill the remaining indices from `insertPosition` to the end of the array with 0s.

DRY RUN: nums = [0, 1, 0, 3, 12]
- i=0 (val 0): Do nothing. (insertPosition = 0)
- i=1 (val 1): Place 1 at insertPosition(0). nums=[1,1,0,3,12]. insertPosition becomes 1.
- i=2 (val 0): Do nothing. (insertPosition = 1)
- i=3 (val 3): Place 3 at insertPosition(1). nums=[1,3,0,3,12]. insertPosition becomes 2.
- i=4 (val 12): Place 12 at insertPosition(2). nums=[1,3,12,3,12]. insertPosition becomes 3.
- End of loop. Now fill from index 3 to 4 with 0s -> [1,3,12,0,0].

COMPLEXITY: Time: O(N), Space: O(1)

Learning supplement: filtering into a second array uses O(n) space; the
write-pointer pass is O(n) time and O(1) extra space while preserving the
non-zero order. Examples: {@code [0,1,0,3,12] -> [1,3,12,0,0]} and
{@code [1,2] -> [1,2]}. Invariant: the prefix before insertPosition is the
stable non-zero prefix. The main trace writes 1, then 3, then 12 and fills
the suffix with zeroes. Ask why zeroes need no relative-order tracking.

Step 1: Shift all non-zero elements to the front of the array
Step 2: Fill the remaining spaces with zeroes
Output: [1, 3, 12, 0, 0]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: nums = [0, 1, 0, 3, 12]
- i=0 (val 0): Do nothing. (insertPosition = 0)
- i=1 (val 1): Place 1 at insertPosition(0). nums=[1,1,0,3,12]. insertPosition becomes 1.
- i=2 (val 0): Do nothing. (insertPosition = 1)
- i=3 (val 3): Place 3 at insertPosition(1). nums=[1,3,0,3,12]. insertPosition becomes 2.
- i=4 (val 12): Place 12 at insertPosition(2). nums=[1,3,12,3,12]. insertPosition becomes 3.
- End of loop. Now fill from index 3 to 4 with 0s -> [1,3,12,0,0].

COMPLEXITY: Time: O(N), Space: O(1)

Learning supplement: filtering into a second array uses O(n) space; the
write-pointer pass is O(n) time and O(1) extra space while preserving the
non-zero order. Examples: {@code [0,1,0,3,12] -> [1,3,12,0,0]} and
{@code [1,2] -> [1,2]}. Invariant: the prefix before insertPosition is the
stable non-zero prefix. The main trace writes 1, then 3, then 12 and fills
the suffix with zeroes. Ask why zeroes need no relative-order tracking.

Step 1: Shift all non-zero elements to the front of the array
Step 2: Fill the remaining spaces with zeroes
Output: [1, 3, 12, 0, 0]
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
<summary>Open `MoveZeroes.java`</summary>

```java
package DSA.JPMC.path; /**
 * PROBLEM: Move all zeroes to the end of an array.
 * Given an integer array nums, move all 0's to the end of it while maintaining the
 * relative order of the non-zero elements. Must be done in-place without making a copy.
 *
 * EXAMPLE:
 * Input: nums = [0, 1, 0, 3, 12]
 * Output: [1, 3, 12, 0, 0]
 *
 * LOGIC:
 * Use a pointer (`insertPosition`) to keep track of where the next non-zero element should go.
 * Iterate through the array. Whenever we find a non-zero element, we place it at `insertPosition`
 * and increment `insertPosition`.
 * After the loop, all non-zero elements are in their correct relative order at the front.
 * Finally, fill the remaining indices from `insertPosition` to the end of the array with 0s.
 *
 * DRY RUN: nums = [0, 1, 0, 3, 12]
 * - i=0 (val 0): Do nothing. (insertPosition = 0)
 * - i=1 (val 1): Place 1 at insertPosition(0). nums=[1,1,0,3,12]. insertPosition becomes 1.
 * - i=2 (val 0): Do nothing. (insertPosition = 1)
 * - i=3 (val 3): Place 3 at insertPosition(1). nums=[1,3,0,3,12]. insertPosition becomes 2.
 * - i=4 (val 12): Place 12 at insertPosition(2). nums=[1,3,12,3,12]. insertPosition becomes 3.
 * - End of loop. Now fill from index 3 to 4 with 0s -> [1,3,12,0,0].
 *
 * COMPLEXITY: Time: O(N), Space: O(1)
 */
import java.util.Arrays;

/**
 * Learning supplement: filtering into a second array uses O(n) space; the
 * write-pointer pass is O(n) time and O(1) extra space while preserving the
 * non-zero order. Examples: {@code [0,1,0,3,12] -> [1,3,12,0,0]} and
 * {@code [1,2] -> [1,2]}. Invariant: the prefix before insertPosition is the
 * stable non-zero prefix. The main trace writes 1, then 3, then 12 and fills
 * the suffix with zeroes. Ask why zeroes need no relative-order tracking.
 */
public class MoveZeroes {
    public static void moveZeroes(int[] nums) {
        if (nums == null || nums.length == 0) return;

        int insertPosition = 0;

        // Step 1: Shift all non-zero elements to the front of the array
        for (int num : nums) {
            if (num != 0) {
                nums[insertPosition] = num;
                insertPosition++;
            }
        }

        // Step 2: Fill the remaining spaces with zeroes
        while (insertPosition < nums.length) {
            nums[insertPosition] = 0;
            insertPosition++;
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZeroes(nums);
        System.out.println("Result: " + Arrays.toString(nums));
        // Output: [1, 3, 12, 0, 0]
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

## 9. Reverse-add Palindrome

**Class:** `ReverseAddPalindrome`
**Source:** [`ReverseAddPalindrome.java`](ReverseAddPalindrome.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Reverse-add Palindrome
Take a number, reverse its digits, and add it to the original. Repeat until the sum
becomes a palindrome. Print the palindrome and the number of iterations.

EXAMPLE:
Input: 195
Output: 9339 (Steps: 195+591=786 -> 786+687=1473 -> 1473+3741=5214 -> 5214+4125=9339)

LOGIC:
Use a helper function to reverse a number (using StringBuilder for ease) and another
to check if it is a palindrome. Use 'long' to prevent integer overflow during addition.
Note: Some numbers (Lychrel numbers like 196) may never form a palindrome, so cap iterations.

COMPLEXITY: Time: O(K * D) where K is iterations and D is number of digits. Space: O(D).

Learning supplement: each reverse/add step costs O(D) for D digits, so K
iterations cost O(KD) time and O(D) temporary space. Examples: 195 reaches
9339 after four additions; an already palindromic 121 needs zero additions.
Invariant: current is the result after exactly iterations reverse-add
operations. The main run advances 195->786->1473->5214->9339. Ask why a
maximum iteration guard is needed for numbers with no observed palindrome.

Helper to reverse the number
Helper to check palindrome
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete reverse-add trace:

| step | current | reverse(current) | next current |
|---:|---:|---:|---:|
| 0 | 195 | 591 | 786 |
| 1 | 786 | 687 | 1473 |
| 2 | 1473 | 3741 | 5214 |
| 3 | 5214 | 4125 | 9339 |
| 4 | 9339 | 9339 | palindrome -> stop |

The guard caps the number of iterations for inputs that do not reach a palindrome.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(K * D) where K is iterations and D is number of digits. Space: O(D). |

### Exact solution code

<details>
<summary>Open `ReverseAddPalindrome.java`</summary>

```java
package DSA.JPMC.path;

/**
 * PROBLEM: Reverse-add Palindrome
 * Take a number, reverse its digits, and add it to the original. Repeat until the sum
 * becomes a palindrome. Print the palindrome and the number of iterations.
 *
 * EXAMPLE:
 * Input: 195
 * Output: 9339 (Steps: 195+591=786 -> 786+687=1473 -> 1473+3741=5214 -> 5214+4125=9339)
 *
 * LOGIC:
 * Use a helper function to reverse a number (using StringBuilder for ease) and another
 * to check if it is a palindrome. Use 'long' to prevent integer overflow during addition.
 * Note: Some numbers (Lychrel numbers like 196) may never form a palindrome, so cap iterations.
 *
 * COMPLEXITY: Time: O(K * D) where K is iterations and D is number of digits. Space: O(D).
 */
/**
 * Learning supplement: each reverse/add step costs O(D) for D digits, so K
 * iterations cost O(KD) time and O(D) temporary space. Examples: 195 reaches
 * 9339 after four additions; an already palindromic 121 needs zero additions.
 * Invariant: current is the result after exactly iterations reverse-add
 * operations. The main run advances 195->786->1473->5214->9339. Ask why a
 * maximum iteration guard is needed for numbers with no observed palindrome.
 */
public class ReverseAddPalindrome {

    // Helper to reverse the number
    private static long reverseNumber(long num) {
        String reversedStr = new StringBuilder(String.valueOf(num)).reverse().toString();
        return Long.parseLong(reversedStr);
    }

    // Helper to check palindrome
    private static boolean isPalindrome(long num) {
        return num == reverseNumber(num);
    }

    public static void findPalindrome(long num) {
        long current = num;
        int iterations = 0;
        int MAX_ITERATIONS = 1000; // Guard against infinite loops (e.g., Lychrel numbers)

        while (!isPalindrome(current) && iterations < MAX_ITERATIONS) {
            long reversed = reverseNumber(current);
            current = current + reversed;
            iterations++;
        }

        if (iterations == MAX_ITERATIONS) {
            System.out.println("No palindrome found within limit for: " + num);
        } else {
            System.out.println("Original: " + num + " -> Palindrome: " + current + " in " + iterations + " steps.");
        }
    }

    public static void main(String[] args) {
        findPalindrome(195); // Output: Palindrome: 9339 in 4 steps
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

## 10. Given an array, remove all odd numbers, multiply each remaining number

**Class:** `StreamOperations`
**Source:** [`StreamOperations.java`](StreamOperations.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Given an array, remove all odd numbers, multiply each remaining number
by a constant, and return the sum using Java Streams.

EXAMPLE: Array: [1, 2, 3, 4, 5], Constant: 10
Even numbers: [2, 4]. Multiplied: [20, 40]. Sum: 60.

LOGIC:
Arrays.stream() -> .filter(num % 2 == 0) -> .map(num * constant) -> .sum()

Declarative Java 8 Streams pipeline
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete stream pipeline:

input = [1,2,3,4,5,6]
filter even -> [2,4,6]
map x * 10 -> [20,40,60]
sum -> 120

visual flow:
[1,2,3,4,5,6] --filter--> [2,4,6] --map--> [20,40,60] --sum--> 120
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `StreamOperations.java`</summary>

```java
package DSA.JPMC.path; /**
 * PROBLEM: Given an array, remove all odd numbers, multiply each remaining number
 * by a constant, and return the sum using Java Streams.
 *
 * EXAMPLE: Array: [1, 2, 3, 4, 5], Constant: 10
 * Even numbers: [2, 4]. Multiplied: [20, 40]. Sum: 60.
 *
 * LOGIC:
 * Arrays.stream() -> .filter(num % 2 == 0) -> .map(num * constant) -> .sum()
 */
import java.util.Arrays;

public class StreamOperations {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6};
        int constant = 10;

        // Declarative Java 8 Streams pipeline
        long sum = Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)      // Keep only even numbers
                .map(n -> n * constant)       // Multiply by constant
                .sum();                       // Aggregate sum

        System.out.println("Resulting Sum: " + sum); // Output: 120 (20+40+60)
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

## 11. Valid Anagram

**Class:** `ValidAnagram`
**Source:** [`ValidAnagram.java`](ValidAnagram.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Valid Anagram
Given two strings s and t, return true if t is an anagram of s, and false otherwise.

EXAMPLE:
Input: s = "anagram", t = "nagaram" -> Output: true
Input: s = "rat", t = "car"         -> Output: false

LOGIC:
1. If lengths are different, they cannot be anagrams.
2. Create an integer array of size 26 (to represent the lowercase English alphabet).
3. Iterate through the strings. For string 's', INCREMENT the count at the character's index.
   For string 't', DECREMENT the count at the character's index.
   (e.g., char 'a' - 'a' = index 0. char 'z' - 'a' = index 25).
4. At the end, if they are perfect anagrams, every index in the array will be exactly 0.

DRY RUN: s="aba", t="baa"
- i=0: s='a' (arr[0]++), t='b' (arr[1]--). Array: [1, -1, 0...]
- i=1: s='b' (arr[1]++), t='a' (arr[0]--). Array: [0, 0, 0...]
- i=2: s='a' (arr[0]++), t='a' (arr[0]--). Array: [0, 0, 0...]
All zeroes -> True.

COMPLEXITY: Time: O(N) where N is length of string. Space: O(1) (array size is fixed at 26).

Learning supplement: sorting both strings costs O(n log n); frequency
counting is O(n) time and O(alphabet) space. Examples:
{@code "anagram","nagaram" -> true} and {@code "rat","car" -> false}.
Invariant: counts are balanced for the processed characters. Dry run adds
counts for anagram and subtracts counts for nagaram, leaving all zero.
Ask how differing lengths can be rejected immediately.

If lengths don't match, they can't be anagrams
Frequency array for 26 lowercase English letters
Increment for characters in 's', decrement for characters in 't'
Check if any count is non-zero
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
DRY RUN: s="aba", t="baa"
- i=0: s='a' (arr[0]++), t='b' (arr[1]--). Array: [1, -1, 0...]
- i=1: s='b' (arr[1]++), t='a' (arr[0]--). Array: [0, 0, 0...]
- i=2: s='a' (arr[0]++), t='a' (arr[0]--). Array: [0, 0, 0...]
All zeroes -> True.

COMPLEXITY: Time: O(N) where N is length of string. Space: O(1) (array size is fixed at 26).

Learning supplement: sorting both strings costs O(n log n); frequency
counting is O(n) time and O(alphabet) space. Examples:
{@code "anagram","nagaram" -> true} and {@code "rat","car" -> false}.
Invariant: counts are balanced for the processed characters. Dry run adds
counts for anagram and subtracts counts for nagaram, leaving all zero.
Ask how differing lengths can be rejected immediately.

If lengths don't match, they can't be anagrams
Frequency array for 26 lowercase English letters
Increment for characters in 's', decrement for characters in 't'
Check if any count is non-zero
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: Time: O(N) where N is length of string. Space: O(1) (array size is fixed at 26). |

### Exact solution code

<details>
<summary>Open `ValidAnagram.java`</summary>

```java
package DSA.JPMC.path;

/**
 * PROBLEM: Valid Anagram
 * Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 *
 * EXAMPLE:
 * Input: s = "anagram", t = "nagaram" -> Output: true
 * Input: s = "rat", t = "car"         -> Output: false
 *
 * LOGIC:
 * 1. If lengths are different, they cannot be anagrams.
 * 2. Create an integer array of size 26 (to represent the lowercase English alphabet).
 * 3. Iterate through the strings. For string 's', INCREMENT the count at the character's index.
 *    For string 't', DECREMENT the count at the character's index.
 *    (e.g., char 'a' - 'a' = index 0. char 'z' - 'a' = index 25).
 * 4. At the end, if they are perfect anagrams, every index in the array will be exactly 0.
 *
 * DRY RUN: s="aba", t="baa"
 * - i=0: s='a' (arr[0]++), t='b' (arr[1]--). Array: [1, -1, 0...]
 * - i=1: s='b' (arr[1]++), t='a' (arr[0]--). Array: [0, 0, 0...]
 * - i=2: s='a' (arr[0]++), t='a' (arr[0]--). Array: [0, 0, 0...]
 * All zeroes -> True.
 *
 * COMPLEXITY: Time: O(N) where N is length of string. Space: O(1) (array size is fixed at 26).
 */
/**
 * Learning supplement: sorting both strings costs O(n log n); frequency
 * counting is O(n) time and O(alphabet) space. Examples:
 * {@code "anagram","nagaram" -> true} and {@code "rat","car" -> false}.
 * Invariant: counts are balanced for the processed characters. Dry run adds
 * counts for anagram and subtracts counts for nagaram, leaving all zero.
 * Ask how differing lengths can be rejected immediately.
 */
public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        // If lengths don't match, they can't be anagrams
        if (s.length() != t.length()) {
            return false;
        }

        // Frequency array for 26 lowercase English letters
        int[] charCounts = new int[26];

        // Increment for characters in 's', decrement for characters in 't'
        for (int i = 0; i < s.length(); i++) {
            charCounts[s.charAt(i) - 'a']++;
            charCounts[t.charAt(i) - 'a']--;
        }

        // Check if any count is non-zero
        for (int count : charCounts) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("Is anagram? " + isAnagram("anagram", "nagaram")); // true
        System.out.println("Is anagram? " + isAnagram("rat", "car"));         // false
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

## 12. Check if a string is a palindrome.

**Class:** `ValidPalindrome`
**Source:** [`ValidPalindrome.java`](ValidPalindrome.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM: Check if a string is a palindrome.

LOGIC (Two Pointers):
Place one pointer at the start and one at the end of the string.
Compare characters at these pointers. If they match, move inwards.
If a mismatch occurs, it's not a palindrome.
(Optional: ignore spaces/cases depending on exact constraints).

COMPLEXITY: Time: O(N), Space: O(1)

Learning supplement: normalize-and-reverse uses O(n) extra space; two
pointers compare from both ends in O(n) time and O(1) extra space.
Examples: {@code "A man, a plan, a canal: Panama" -> true} and
{@code "race a car" -> false}. Invariant: all compared normalized pairs
match. The main "Racecar" pointers meet after matching r/R, a/c, and e.
Ask whether punctuation and case should be ignored.

Compare characters ignoring case
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "race a car"

index : 0 1 2 3 4 5 6 7 8 9
value : r a c e _ a _ c a r
```

#### Actual state trace from the source

```text
Concrete two-pointer trace:

input = "Racecar"
| left char | right char | comparison | next pointers |
|---|---|---|---|
| R | r | equal ignoring case | left=1, right=5 |
| a | a | equal | left=2, right=4 |
| c | c | equal | left=3, right=3 |

Pointers meet without a mismatch -> return true.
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
<summary>Open `ValidPalindrome.java`</summary>

```java
package DSA.JPMC.path;

/**
 * PROBLEM: Check if a string is a palindrome.
 *
 * LOGIC (Two Pointers):
 * Place one pointer at the start and one at the end of the string.
 * Compare characters at these pointers. If they match, move inwards.
 * If a mismatch occurs, it's not a palindrome.
 * (Optional: ignore spaces/cases depending on exact constraints).
 *
 * COMPLEXITY: Time: O(N), Space: O(1)
 */
/**
 * Learning supplement: normalize-and-reverse uses O(n) extra space; two
 * pointers compare from both ends in O(n) time and O(1) extra space.
 * Examples: {@code "A man, a plan, a canal: Panama" -> true} and
 * {@code "race a car" -> false}. Invariant: all compared normalized pairs
 * match. The main "Racecar" pointers meet after matching r/R, a/c, and e.
 * Ask whether punctuation and case should be ignored.
 */
public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        if (s == null || s.length() == 0) return true;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Compare characters ignoring case
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false; // Mismatch found
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Is 'Racecar' palindrome? " + isPalindrome("Racecar")); // true
        System.out.println("Is 'JPMorgan' palindrome? " + isPalindrome("JPMorgan")); // false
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
