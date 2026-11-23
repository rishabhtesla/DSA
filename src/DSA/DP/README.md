# Dynamic Programming: Visual Problem Guide

This directory contains **30 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | 0/1 KNAPSACK (Classic Benchmark Problem) | [`P01_ZeroOneKnapsack.java`](P01_ZeroOneKnapsack.java) | Dynamic programming |
| 2 | COIN CHANGE II (LeetCode 518 / HackerRank "The Coin Change Problem") | [`P02_CoinChangeII.java`](P02_CoinChangeII.java) | Dynamic programming |
| 3 | COIN CHANGE I (LeetCode 322) | [`P03_CoinChangeI.java`](P03_CoinChangeI.java) | Dynamic programming |
| 4 | PARTITION EQUAL SUBSET SUM (LeetCode 416) | [`P04_PartitionEqualSubsetSum.java`](P04_PartitionEqualSubsetSum.java) | Dynamic programming |
| 5 | TARGET SUM (LeetCode 494) | [`P05_TargetSum.java`](P05_TargetSum.java) | Dynamic programming |
| 6 | LONGEST COMMON SUBSEQUENCE (LeetCode 1143 / HackerRank "Common Child") | [`P06_LongestCommonSubsequence.java`](P06_LongestCommonSubsequence.java) | Dynamic programming |
| 7 | EDIT DISTANCE (LeetCode 72) | [`P07_EditDistance.java`](P07_EditDistance.java) | Dynamic programming |
| 8 | LONGEST PALINDROMIC SUBSEQUENCE (LeetCode 516) | [`P08_LongestPalindromicSubsequence.java`](P08_LongestPalindromicSubsequence.java) | Dynamic programming |
| 9 | DISTINCT SUBSEQUENCES (LeetCode 115) | [`P09_DistinctSubsequences.java`](P09_DistinctSubsequences.java) | Dynamic programming |
| 10 | WILDCARD MATCHING (LeetCode 44) | [`P10_WildcardMatching.java`](P10_WildcardMatching.java) | Dynamic programming |
| 11 | CLIMBING STAIRS (LeetCode 70 / HackerRank "Davis' Staircase" variant) | [`P11_ClimbingStairs.java`](P11_ClimbingStairs.java) | Dynamic programming |
| 12 | HOUSE ROBBER I (LeetCode 198 / HackerRank "Max Array Sum") | [`P12_HouseRobberI.java`](P12_HouseRobberI.java) | Dynamic programming |
| 13 | HOUSE ROBBER II (LeetCode 213) | [`P13_HouseRobberII.java`](P13_HouseRobberII.java) | Dynamic programming |
| 14 | STOCK WITH COOLDOWN (LeetCode 309) | [`P14_StockWithCooldown.java`](P14_StockWithCooldown.java) | Dynamic programming |
| 15 | SHERLOCK AND COST (HackerRank Benchmark DP Problem) | [`P15_SherlockAndCost.java`](P15_SherlockAndCost.java) | Dynamic programming |
| 16 | MAXIMUM SUBARRAY (LeetCode 53 / Classic Kadane's Algorithm) | [`P16_MaximumSubarray.java`](P16_MaximumSubarray.java) | Dynamic programming |
| 17 | MAXIMUM PRODUCT SUBARRAY (LeetCode 152) | [`P17_MaximumProductSubarray.java`](P17_MaximumProductSubarray.java) | Dynamic programming |
| 18 | LONGEST INCREASING SUBSEQUENCE (LeetCode 300) | [`P18_LongestIncreasingSubsequence.java`](P18_LongestIncreasingSubsequence.java) | Dynamic programming |
| 19 | RUSSIAN DOLL ENVELOPES (LeetCode 354) | [`P19_RussianDollEnvelopes.java`](P19_RussianDollEnvelopes.java) | Dynamic programming |
| 20 | LONGEST BITONIC SUBSEQUENCE (GeeksforGeeks / Standard Assessment) | [`P20_LongestBitonicSubsequence.java`](P20_LongestBitonicSubsequence.java) | Dynamic programming |
| 21 | UNIQUE PATHS I (LeetCode 62) | [`P21_UniquePathsI.java`](P21_UniquePathsI.java) | Dynamic programming |
| 22 | UNIQUE PATHS II (LeetCode 63) | [`P22_UniquePathsII.java`](P22_UniquePathsII.java) | Dynamic programming |
| 23 | MINIMUM PATH SUM (LeetCode 64) | [`P23_MinimumPathSum.java`](P23_MinimumPathSum.java) | Dynamic programming |
| 24 | DUNGEON GAME (LeetCode 174) | [`P24_DungeonGame.java`](P24_DungeonGame.java) | Dynamic programming |
| 25 | CHERRY PICKUP (LeetCode 741) | [`P25_CherryPickup.java`](P25_CherryPickup.java) | Dynamic programming |
| 26 | MATRIX CHAIN MULTIPLICATION (Classic Benchmark / GeeksforGeeks) | [`P26_MatrixChainMultiplication.java`](P26_MatrixChainMultiplication.java) | Dynamic programming |
| 27 | PALINDROME PARTITIONING II (LeetCode 132) | [`P27_PalindromePartitioningII.java`](P27_PalindromePartitioningII.java) | Dynamic programming |
| 28 | BURST BALLOONS (LeetCode 312) | [`P28_BurstBalloons.java`](P28_BurstBalloons.java) | Dynamic programming |
| 29 | SAM AND SUB-STRINGS (HackerRank Benchmark DP) | [`P29_SamAndSubstrings.java`](P29_SamAndSubstrings.java) | Dynamic programming |
| 30 | CONSTRUCT THE ARRAY (HackerRank Hard DP Problem) | [`P30_ConstructTheArray.java`](P30_ConstructTheArray.java) | Dynamic programming |

---

## 1. 0/1 KNAPSACK (Classic Benchmark Problem)

**Class:** `P01_ZeroOneKnapsack`
**Source:** [`P01_ZeroOneKnapsack.java`](P01_ZeroOneKnapsack.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[01 / 30] - 0/1 KNAPSACK (Classic Benchmark Problem)

1. PROBLEM STATEMENT:
Given weights[] and values[] of N items, put these items in a knapsack of
capacity W to get the maximum total value in the knapsack.

Constraint: You cannot break an item; you either pick it completely (1)
or leave it (0). Each item can be picked at most ONCE.


2. RECURRENCE & DECISION LOGIC:
For each item 'i' (weight = w, value = v) and available capacity 'cap':

Choice 1: EXCLUDE item i
  - The maximum value remains whatever we could make without it: dp[i - 1][cap]

Choice 2: INCLUDE item i (only valid if w <= cap)
  - We gain value 'v', and remaining capacity drops to (cap - w):
    v + dp[i - 1][cap - w]

Recurrence:
  dp[i][cap] = Math.max(dp[i - 1][cap], v + dp[i - 1][cap - w])


3. 1D SPACE OPTIMIZATION TRICK (REVERSE TRAVERSAL):
Notice that dp[cap] depends on values from the PREVIOUS row at smaller indices:
  dp[i - 1][cap - w]

If we traverse 'cap' forwards (0 -> W), we would overwrite dp[cap - w] with
an item already used in the current round (unbounded knapsack).

Traversing 'cap' BACKWARDS (W down to w) ensures that when we compute dp[cap],
dp[cap - w] still holds the value from the PREVIOUS iteration!


4. DRY RUN TRACE:
Items:
  Item 0: wt = 1, val = 1
  Item 1: wt = 3, val = 4
  Item 2: wt = 4, val = 5
  Item 3: wt = 5, val = 7
Capacity W = 7

Initial 1D DP: [0, 0, 0, 0, 0, 0, 0, 0]

Pass 1: wt=1, val=1 (cap: 7 down to 1)
  dp = [0, 1, 1, 1, 1, 1, 1, 1]

Pass 2: wt=3, val=4 (cap: 7 down to 3)
  cap=7: max(1, 4 + dp[4]) = max(1, 4+1) = 5
  cap=6: max(1, 4 + dp[3]) = max(1, 4+1) = 5
  cap=5: max(1, 4 + dp[2]) = max(1, 4+1) = 5
  cap=4: max(1, 4 + dp[1]) = max(1, 4+1) = 5
  cap=3: max(1, 4 + dp[0]) = max(1, 4+0) = 4
  dp = [0, 1, 1, 4, 5, 5, 5, 5]

Pass 3: wt=4, val=5 (cap: 7 down to 4)
  cap=7: max(5, 5 + dp[3]) = max(5, 5+4) = 9  (Items {3, 4} -> wt 7, val 9)
  cap=6: max(5, 5 + dp[2]) = max(5, 5+1) = 6
  cap=5: max(5, 5 + dp[1]) = max(5, 5+1) = 6
  cap=4: max(5, 5 + dp[0]) = max(5, 5+0) = 5
  dp = [0, 1, 1, 4, 5, 6, 6, 9]

Pass 4: wt=5, val=7 (cap: 7 down to 5)
  cap=7: max(9, 7 + dp[2]) = max(9, 7+1) = 9
  cap=6: max(6, 7 + dp[1]) = max(6, 7+1) = 8
  cap=5: max(6, 7 + dp[0]) = max(6, 7+0) = 7
  dp = [0, 1, 1, 4, 5, 7, 8, 9]

Final Answer: dp[7] = 9


5. COMPLEXITY:
- Time Complexity:  O(N * W)
- Space Complexity: O(W) using 1D space optimization

Traverse backwards to prevent using the same item multiple times
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
Items:
  Item 0: wt = 1, val = 1
  Item 1: wt = 3, val = 4
  Item 2: wt = 4, val = 5
  Item 3: wt = 5, val = 7
Capacity W = 7

Initial 1D DP: [0, 0, 0, 0, 0, 0, 0, 0]

Pass 1: wt=1, val=1 (cap: 7 down to 1)
  dp = [0, 1, 1, 1, 1, 1, 1, 1]

Pass 2: wt=3, val=4 (cap: 7 down to 3)
  cap=7: max(1, 4 + dp[4]) = max(1, 4+1) = 5
  cap=6: max(1, 4 + dp[3]) = max(1, 4+1) = 5
  cap=5: max(1, 4 + dp[2]) = max(1, 4+1) = 5
  cap=4: max(1, 4 + dp[1]) = max(1, 4+1) = 5
  cap=3: max(1, 4 + dp[0]) = max(1, 4+0) = 4
  dp = [0, 1, 1, 4, 5, 5, 5, 5]

Pass 3: wt=4, val=5 (cap: 7 down to 4)
  cap=7: max(5, 5 + dp[3]) = max(5, 5+4) = 9  (Items {3, 4} -> wt 7, val 9)
  cap=6: max(5, 5 + dp[2]) = max(5, 5+1) = 6
  cap=5: max(5, 5 + dp[1]) = max(5, 5+1) = 6
  cap=4: max(5, 5 + dp[0]) = max(5, 5+0) = 5
  dp = [0, 1, 1, 4, 5, 6, 6, 9]

Pass 4: wt=5, val=7 (cap: 7 down to 5)
  cap=7: max(9, 7 + dp[2]) = max(9, 7+1) = 9
  cap=6: max(6, 7 + dp[1]) = max(6, 7+1) = 8
  cap=5: max(6, 7 + dp[0]) = max(6, 7+0) = 7
  dp = [0, 1, 1, 4, 5, 7, 8, 9]

Final Answer: dp[7] = 9


5. COMPLEXITY:
- Time Complexity:  O(N * W)
- Space Complexity: O(W) using 1D space optimization

Traverse backwards to prevent using the same item multiple times
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(N * W) |
| Space Complexity: O(W) using 1D space optimization |

### Exact solution code

<details>
<summary>Open `P01_ZeroOneKnapsack.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [01 / 30] - 0/1 KNAPSACK (Classic Benchmark Problem)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given weights[] and values[] of N items, put these items in a knapsack of
 * capacity W to get the maximum total value in the knapsack.
 *
 * Constraint: You cannot break an item; you either pick it completely (1)
 * or leave it (0). Each item can be picked at most ONCE.
 *
 *
 * 2. RECURRENCE & DECISION LOGIC:
 * ----------------------------------------------------------------------------
 * For each item 'i' (weight = w, value = v) and available capacity 'cap':
 *
 * Choice 1: EXCLUDE item i
 *   - The maximum value remains whatever we could make without it: dp[i - 1][cap]
 *
 * Choice 2: INCLUDE item i (only valid if w <= cap)
 *   - We gain value 'v', and remaining capacity drops to (cap - w):
 *     v + dp[i - 1][cap - w]
 *
 * Recurrence:
 *   dp[i][cap] = Math.max(dp[i - 1][cap], v + dp[i - 1][cap - w])
 *
 *
 * 3. 1D SPACE OPTIMIZATION TRICK (REVERSE TRAVERSAL):
 * ----------------------------------------------------------------------------
 * Notice that dp[cap] depends on values from the PREVIOUS row at smaller indices:
 *   dp[i - 1][cap - w]
 *
 * If we traverse 'cap' forwards (0 -> W), we would overwrite dp[cap - w] with
 * an item already used in the current round (unbounded knapsack).
 *
 * Traversing 'cap' BACKWARDS (W down to w) ensures that when we compute dp[cap],
 * dp[cap - w] still holds the value from the PREVIOUS iteration!
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * Items:
 *   Item 0: wt = 1, val = 1
 *   Item 1: wt = 3, val = 4
 *   Item 2: wt = 4, val = 5
 *   Item 3: wt = 5, val = 7
 * Capacity W = 7
 *
 * Initial 1D DP: [0, 0, 0, 0, 0, 0, 0, 0]
 *
 * Pass 1: wt=1, val=1 (cap: 7 down to 1)
 *   dp = [0, 1, 1, 1, 1, 1, 1, 1]
 *
 * Pass 2: wt=3, val=4 (cap: 7 down to 3)
 *   cap=7: max(1, 4 + dp[4]) = max(1, 4+1) = 5
 *   cap=6: max(1, 4 + dp[3]) = max(1, 4+1) = 5
 *   cap=5: max(1, 4 + dp[2]) = max(1, 4+1) = 5
 *   cap=4: max(1, 4 + dp[1]) = max(1, 4+1) = 5
 *   cap=3: max(1, 4 + dp[0]) = max(1, 4+0) = 4
 *   dp = [0, 1, 1, 4, 5, 5, 5, 5]
 *
 * Pass 3: wt=4, val=5 (cap: 7 down to 4)
 *   cap=7: max(5, 5 + dp[3]) = max(5, 5+4) = 9  (Items {3, 4} -> wt 7, val 9)
 *   cap=6: max(5, 5 + dp[2]) = max(5, 5+1) = 6
 *   cap=5: max(5, 5 + dp[1]) = max(5, 5+1) = 6
 *   cap=4: max(5, 5 + dp[0]) = max(5, 5+0) = 5
 *   dp = [0, 1, 1, 4, 5, 6, 6, 9]
 *
 * Pass 4: wt=5, val=7 (cap: 7 down to 5)
 *   cap=7: max(9, 7 + dp[2]) = max(9, 7+1) = 9
 *   cap=6: max(6, 7 + dp[1]) = max(6, 7+1) = 8
 *   cap=5: max(6, 7 + dp[0]) = max(6, 7+0) = 7
 *   dp = [0, 1, 1, 4, 5, 7, 8, 9]
 *
 * Final Answer: dp[7] = 9
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N * W)
 * - Space Complexity: O(W) using 1D space optimization
 */
public class P01_ZeroOneKnapsack {

    public static int knapSackOptimized(int capacity, int[] weights, int[] values) {
        int n = weights.length;
        int[] dp = new int[capacity + 1];

        for (int i = 0; i < n; i++) {
            int w = weights[i];
            int v = values[i];

            // Traverse backwards to prevent using the same item multiple times
            for (int cap = capacity; cap >= w; cap--) {
                dp[cap] = Math.max(dp[cap], v + dp[cap - w]);
            }
        }

        return dp[capacity];
    }

    public static void main(String[] args) {
        int capacity = 7;
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};

        int maxVal = knapSackOptimized(capacity, weights, values);
        System.out.println("Maximum Knapsack Value: " + maxVal); // Expected: 9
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

## 2. COIN CHANGE II (LeetCode 518 / HackerRank "The Coin Change Problem")

**Class:** `P02_CoinChangeII`
**Source:** [`P02_CoinChangeII.java`](P02_CoinChangeII.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[02 / 30] - COIN CHANGE II (LeetCode 518 / HackerRank "The Coin Change Problem")

1. PROBLEM STATEMENT:
Given an integer array `coins` representing coins of different denominations
and an integer `amount` representing a total sum:
Return the NUMBER OF DISTINCT COMBINATIONS that make up that amount.
You may assume an infinite number of each kind of coin.

NOTE: Combinations vs Permutations:
  [1, 2] and [2, 1] represent the SAME combination. We must not double-count!


2. RECURRENCE & THE "OUTER LOOP" AHA! MOMENT:
Why coin loop outside, amount loop inside?
  - If we process coins one by one in the outer loop, every combination is
    formed in a sorted order of coin selection (e.g., all 1s first, then all 2s).
    This strictly avoids permutation duplicates like {1, 2} vs {2, 1}.

Why forward traversal (amount = coin -> target)?
  - Unlike 0/1 Knapsack where each item is used AT MOST ONCE (requiring backward scan),
    here each coin can be REUSED infinitely.
  - Traversing forward allows `dp[amount]` to build upon the updated `dp[amount - coin]`,
    which already accounts for using this same coin multiple times.

Recurrence:
  dp[amount] = dp[amount] + dp[amount - coin]

Base Case:
  dp[0] = 1 (There is exactly 1 way to form an amount of 0: pick empty set of coins).


3. DRY RUN TRACE:
coins = [1, 2, 5], amount = 5
Initial dp: [1, 0, 0, 0, 0, 0]

Outer Loop 1 (coin = 1):
  dp[1] += dp[0] -> 1
  dp[2] += dp[1] -> 1
  dp[3] += dp[2] -> 1
  dp[4] += dp[3] -> 1
  dp[5] += dp[4] -> 1
  dp after coin 1: [1, 1, 1, 1, 1, 1]

Outer Loop 2 (coin = 2):
  dp[2] += dp[0] -> 1 + 1 = 2   ({1,1}, {2})
  dp[3] += dp[1] -> 1 + 1 = 2   ({1,1,1}, {1,2})
  dp[4] += dp[2] -> 1 + 2 = 3   ({1,1,1,1}, {1,1,2}, {2,2})
  dp[5] += dp[3] -> 1 + 2 = 3   ({1,1,1,1,1}, {1,1,1,2}, {1,2,2})
  dp after coin 2: [1, 1, 2, 2, 3, 3]

Outer Loop 3 (coin = 5):
  dp[5] += dp[0] -> 3 + 1 = 4   (previous 3 ways + {5})
  dp after coin 5: [1, 1, 2, 2, 3, 4]

Final Result: dp[5] = 4


4. COMPLEXITY:
- Time Complexity:  O(N * amount) where N = number of coin types.
- Space Complexity: O(amount) using a single 1D array.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "The Coin Change Problem"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18 19 20 21 22
value : T h e _ C o i n _ C h a n g e _ P r o b l e m
```

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
coins = [1, 2, 5], amount = 5
Initial dp: [1, 0, 0, 0, 0, 0]

Outer Loop 1 (coin = 1):
  dp[1] += dp[0] -> 1
  dp[2] += dp[1] -> 1
  dp[3] += dp[2] -> 1
  dp[4] += dp[3] -> 1
  dp[5] += dp[4] -> 1
  dp after coin 1: [1, 1, 1, 1, 1, 1]

Outer Loop 2 (coin = 2):
  dp[2] += dp[0] -> 1 + 1 = 2   ({1,1}, {2})
  dp[3] += dp[1] -> 1 + 1 = 2   ({1,1,1}, {1,2})
  dp[4] += dp[2] -> 1 + 2 = 3   ({1,1,1,1}, {1,1,2}, {2,2})
  dp[5] += dp[3] -> 1 + 2 = 3   ({1,1,1,1,1}, {1,1,1,2}, {1,2,2})
  dp after coin 2: [1, 1, 2, 2, 3, 3]

Outer Loop 3 (coin = 5):
  dp[5] += dp[0] -> 3 + 1 = 4   (previous 3 ways + {5})
  dp after coin 5: [1, 1, 2, 2, 3, 4]

Final Result: dp[5] = 4


4. COMPLEXITY:
- Time Complexity:  O(N * amount) where N = number of coin types.
- Space Complexity: O(amount) using a single 1D array.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(N * amount) where N = number of coin types. |
| Space Complexity: O(amount) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P02_CoinChangeII.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [02 / 30] - COIN CHANGE II (LeetCode 518 / HackerRank "The Coin Change Problem")
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `coins` representing coins of different denominations
 * and an integer `amount` representing a total sum:
 * Return the NUMBER OF DISTINCT COMBINATIONS that make up that amount.
 * You may assume an infinite number of each kind of coin.
 *
 * NOTE: Combinations vs Permutations:
 *   [1, 2] and [2, 1] represent the SAME combination. We must not double-count!
 *
 *
 * 2. RECURRENCE & THE "OUTER LOOP" AHA! MOMENT:
 * ----------------------------------------------------------------------------
 * Why coin loop outside, amount loop inside?
 *   - If we process coins one by one in the outer loop, every combination is
 *     formed in a sorted order of coin selection (e.g., all 1s first, then all 2s).
 *     This strictly avoids permutation duplicates like {1, 2} vs {2, 1}.
 *
 * Why forward traversal (amount = coin -> target)?
 *   - Unlike 0/1 Knapsack where each item is used AT MOST ONCE (requiring backward scan),
 *     here each coin can be REUSED infinitely.
 *   - Traversing forward allows `dp[amount]` to build upon the updated `dp[amount - coin]`,
 *     which already accounts for using this same coin multiple times.
 *
 * Recurrence:
 *   dp[amount] = dp[amount] + dp[amount - coin]
 *
 * Base Case:
 *   dp[0] = 1 (There is exactly 1 way to form an amount of 0: pick empty set of coins).
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * coins = [1, 2, 5], amount = 5
 * Initial dp: [1, 0, 0, 0, 0, 0]
 *
 * Outer Loop 1 (coin = 1):
 *   dp[1] += dp[0] -> 1
 *   dp[2] += dp[1] -> 1
 *   dp[3] += dp[2] -> 1
 *   dp[4] += dp[3] -> 1
 *   dp[5] += dp[4] -> 1
 *   dp after coin 1: [1, 1, 1, 1, 1, 1]
 *
 * Outer Loop 2 (coin = 2):
 *   dp[2] += dp[0] -> 1 + 1 = 2   ({1,1}, {2})
 *   dp[3] += dp[1] -> 1 + 1 = 2   ({1,1,1}, {1,2})
 *   dp[4] += dp[2] -> 1 + 2 = 3   ({1,1,1,1}, {1,1,2}, {2,2})
 *   dp[5] += dp[3] -> 1 + 2 = 3   ({1,1,1,1,1}, {1,1,1,2}, {1,2,2})
 *   dp after coin 2: [1, 1, 2, 2, 3, 3]
 *
 * Outer Loop 3 (coin = 5):
 *   dp[5] += dp[0] -> 3 + 1 = 4   (previous 3 ways + {5})
 *   dp after coin 5: [1, 1, 2, 2, 3, 4]
 *
 * Final Result: dp[5] = 4
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N * amount) where N = number of coin types.
 * - Space Complexity: O(amount) using a single 1D array.
 */
public class P02_CoinChangeII {

    public static int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1; // 1 way to make 0

        for (int coin : coins) {
            for (int a = coin; a <= amount; a++) {
                dp[a] += dp[a - coin];
            }
        }

        return dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 5;
        System.out.println("P02 Distinct Combinations: " + change(amount, coins)); // Expected: 4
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

## 3. COIN CHANGE I (LeetCode 322)

**Class:** `P03_CoinChangeI`
**Source:** [`P03_CoinChangeI.java`](P03_CoinChangeI.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[03 / 30] - COIN CHANGE I (LeetCode 322)

1. PROBLEM STATEMENT:
Given an integer array `coins` representing coin denominations and an integer
`amount`, return the FEWEST NUMBER OF COINS needed to make up that amount.
If that amount of money cannot be made up by any combination, return -1.
You may assume you have an infinite number of each kind of coin.


2. RECURRENCE & DECISION LOGIC:
Instead of counting combinations, we minimize the count of items used.

State:
  dp[a] = minimum number of coins needed to form amount `a`.

Base Case:
  dp[0] = 0 (0 coins required to form sum 0).
  All other dp[a] = amount + 1 (sentinel value representing infinity).
  *Why not Integer.MAX_VALUE?*
  Adding 1 to Integer.MAX_VALUE causes integer overflow into negative numbers.
  Using `amount + 1` is safe because the maximum possible answer is `amount`
  (using all 1-cent coins).

Transition:
  For every target `a` from 1 to `amount`:
    For each `coin` in coins:
      If coin <= a:
        dp[a] = Math.min(dp[a], 1 + dp[a - coin])


3. DRY RUN TRACE:
coins = [1, 2, 5], amount = 11

dp initialized: [0, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12]

Target a = 1:  min(12, 1 + dp[0]) = 1               -> dp[1] = 1
Target a = 2:  coin 1 -> 1+dp[1]=2; coin 2 -> 1+dp[0]=1 -> dp[2] = 1
Target a = 3:  coin 1 -> 1+dp[2]=2; coin 2 -> 1+dp[1]=2 -> dp[3] = 2
Target a = 5:  coin 5 -> 1+dp[0]=1                  -> dp[5] = 1
Target a = 6:  coin 5 -> 1+dp[1]=2                  -> dp[6] = 2
Target a = 10: coin 5 -> 1+dp[5]=2                  -> dp[10] = 2
Target a = 11: coin 5 -> 1+dp[6]=3; coin 1 -> 1+dp[10]=3 -> dp[11] = 3

Coins used for 11: {5, 5, 1} -> 3 coins.


4. COMPLEXITY:
- Time Complexity:  O(N * amount) where N = number of coin denominations.
- Space Complexity: O(amount) using a single 1D array.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
coins = [1, 2, 5], amount = 11

dp initialized: [0, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12]

Target a = 1:  min(12, 1 + dp[0]) = 1               -> dp[1] = 1
Target a = 2:  coin 1 -> 1+dp[1]=2; coin 2 -> 1+dp[0]=1 -> dp[2] = 1
Target a = 3:  coin 1 -> 1+dp[2]=2; coin 2 -> 1+dp[1]=2 -> dp[3] = 2
Target a = 5:  coin 5 -> 1+dp[0]=1                  -> dp[5] = 1
Target a = 6:  coin 5 -> 1+dp[1]=2                  -> dp[6] = 2
Target a = 10: coin 5 -> 1+dp[5]=2                  -> dp[10] = 2
Target a = 11: coin 5 -> 1+dp[6]=3; coin 1 -> 1+dp[10]=3 -> dp[11] = 3

Coins used for 11: {5, 5, 1} -> 3 coins.


4. COMPLEXITY:
- Time Complexity:  O(N * amount) where N = number of coin denominations.
- Space Complexity: O(amount) using a single 1D array.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(N * amount) where N = number of coin denominations. |
| Space Complexity: O(amount) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P03_CoinChangeI.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [03 / 30] - COIN CHANGE I (LeetCode 322)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `coins` representing coin denominations and an integer
 * `amount`, return the FEWEST NUMBER OF COINS needed to make up that amount.
 * If that amount of money cannot be made up by any combination, return -1.
 * You may assume you have an infinite number of each kind of coin.
 *
 *
 * 2. RECURRENCE & DECISION LOGIC:
 * ----------------------------------------------------------------------------
 * Instead of counting combinations, we minimize the count of items used.
 *
 * State:
 *   dp[a] = minimum number of coins needed to form amount `a`.
 *
 * Base Case:
 *   dp[0] = 0 (0 coins required to form sum 0).
 *   All other dp[a] = amount + 1 (sentinel value representing infinity).
 *   *Why not Integer.MAX_VALUE?*
 *   Adding 1 to Integer.MAX_VALUE causes integer overflow into negative numbers.
 *   Using `amount + 1` is safe because the maximum possible answer is `amount`
 *   (using all 1-cent coins).
 *
 * Transition:
 *   For every target `a` from 1 to `amount`:
 *     For each `coin` in coins:
 *       If coin <= a:
 *         dp[a] = Math.min(dp[a], 1 + dp[a - coin])
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * coins = [1, 2, 5], amount = 11
 *
 * dp initialized: [0, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12]
 *
 * Target a = 1:  min(12, 1 + dp[0]) = 1               -> dp[1] = 1
 * Target a = 2:  coin 1 -> 1+dp[1]=2; coin 2 -> 1+dp[0]=1 -> dp[2] = 1
 * Target a = 3:  coin 1 -> 1+dp[2]=2; coin 2 -> 1+dp[1]=2 -> dp[3] = 2
 * Target a = 5:  coin 5 -> 1+dp[0]=1                  -> dp[5] = 1
 * Target a = 6:  coin 5 -> 1+dp[1]=2                  -> dp[6] = 2
 * Target a = 10: coin 5 -> 1+dp[5]=2                  -> dp[10] = 2
 * Target a = 11: coin 5 -> 1+dp[6]=3; coin 1 -> 1+dp[10]=3 -> dp[11] = 3
 *
 * Coins used for 11: {5, 5, 1} -> 3 coins.
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N * amount) where N = number of coin denominations.
 * - Space Complexity: O(amount) using a single 1D array.
 */
public class P03_CoinChangeI {

    public static int coinChange(int[] coins, int amount) {
        if (amount < 0) return -1;
        if (amount == 0) return 0;

        int max = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, max);
        dp[0] = 0; // 0 coins needed for sum 0

        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    dp[a] = Math.min(dp[a], 1 + dp[a - coin]);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println("P03 Minimum Coins for 11: " + coinChange(coins, amount)); // Expected: 3

        int[] impossibleCoins = {2};
        int impossibleAmount = 3;
        System.out.println("P03 Minimum Coins for 3:  " + coinChange(impossibleCoins, impossibleAmount)); // Expected: -1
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

## 4. PARTITION EQUAL SUBSET SUM (LeetCode 416)

**Class:** `P04_PartitionEqualSubsetSum`
**Source:** [`P04_PartitionEqualSubsetSum.java`](P04_PartitionEqualSubsetSum.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[04 / 30] - PARTITION EQUAL SUBSET SUM (LeetCode 416)

1. PROBLEM STATEMENT:
Given an integer array `nums`, return true if you can partition the array into
two subsets such that the sum of the elements in both subsets is equal.


2. MATHEMATICAL REDUCTION TO 0/1 KNAPSACK:
Let totalSum be the sum of all elements in `nums`.

Observation 1:
  If totalSum is ODD, it is impossible to divide into two equal integer halves.
  Immediately return false!

Observation 2:
  If totalSum is EVEN, the problem transforms to:
  "Can we find ANY subset of numbers that adds up exactly to target = totalSum / 2?"
  If one subset sums to target, the remaining elements automatically sum to target.


3. RECURRENCE & 1D BOOLEAN KNAPSACK:
State:
  dp[s] = true if a subset sum of value `s` is achievable.

Base Case:
  dp[0] = true (sum 0 is always achievable with an empty set).

Direction of Loop:
  Because each element in `nums` can be picked AT MOST ONCE (0/1 Knapsack),
  we must iterate the sum backwards: `s` from `target` down to `num`.

Transition:
  dp[s] = dp[s] || dp[s - num]


4. DRY RUN TRACE:
nums = [1, 5, 11, 5]
Total sum = 22 (Even) -> target = 22 / 2 = 11.
Array size: target + 1 = 12
Initial dp: [T, F, F, F, F, F, F, F, F, F, F, F]

Pass 1: num = 1 (s: 11 down to 1)
  dp[1] = dp[1] || dp[0] -> TRUE
  dp = [T, T, F, F, F, F, F, F, F, F, F, F]

Pass 2: num = 5 (s: 11 down to 5)
  dp[6] = dp[6] || dp[1] -> TRUE
  dp[5] = dp[5] || dp[0] -> TRUE
  dp = [T, T, F, F, F, T, T, F, F, F, F, F]

Pass 3: num = 11 (s: 11 down to 11)
  dp[11] = dp[11] || dp[0] -> TRUE!
  We hit dp[target] == true immediately!


5. COMPLEXITY:
- Time Complexity:  O(N * target) where target = sum / 2.
- Space Complexity: O(target) using 1D boolean array.

Odd sum cannot be partitioned into two equal integer halves
Traverse backwards so each number is used only once
Early exit optimization
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
nums = [1, 5, 11, 5]
Total sum = 22 (Even) -> target = 22 / 2 = 11.
Array size: target + 1 = 12
Initial dp: [T, F, F, F, F, F, F, F, F, F, F, F]

Pass 1: num = 1 (s: 11 down to 1)
  dp[1] = dp[1] || dp[0] -> TRUE
  dp = [T, T, F, F, F, F, F, F, F, F, F, F]

Pass 2: num = 5 (s: 11 down to 5)
  dp[6] = dp[6] || dp[1] -> TRUE
  dp[5] = dp[5] || dp[0] -> TRUE
  dp = [T, T, F, F, F, T, T, F, F, F, F, F]

Pass 3: num = 11 (s: 11 down to 11)
  dp[11] = dp[11] || dp[0] -> TRUE!
  We hit dp[target] == true immediately!


5. COMPLEXITY:
- Time Complexity:  O(N * target) where target = sum / 2.
- Space Complexity: O(target) using 1D boolean array.

Odd sum cannot be partitioned into two equal integer halves
Traverse backwards so each number is used only once
Early exit optimization
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(N * target) where target = sum / 2. |
| Space Complexity: O(target) using 1D boolean array. |

### Exact solution code

<details>
<summary>Open `P04_PartitionEqualSubsetSum.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [04 / 30] - PARTITION EQUAL SUBSET SUM (LeetCode 416)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `nums`, return true if you can partition the array into
 * two subsets such that the sum of the elements in both subsets is equal.
 *
 *
 * 2. MATHEMATICAL REDUCTION TO 0/1 KNAPSACK:
 * ----------------------------------------------------------------------------
 * Let totalSum be the sum of all elements in `nums`.
 *
 * Observation 1:
 *   If totalSum is ODD, it is impossible to divide into two equal integer halves.
 *   Immediately return false!
 *
 * Observation 2:
 *   If totalSum is EVEN, the problem transforms to:
 *   "Can we find ANY subset of numbers that adds up exactly to target = totalSum / 2?"
 *   If one subset sums to target, the remaining elements automatically sum to target.
 *
 *
 * 3. RECURRENCE & 1D BOOLEAN KNAPSACK:
 * ----------------------------------------------------------------------------
 * State:
 *   dp[s] = true if a subset sum of value `s` is achievable.
 *
 * Base Case:
 *   dp[0] = true (sum 0 is always achievable with an empty set).
 *
 * Direction of Loop:
 *   Because each element in `nums` can be picked AT MOST ONCE (0/1 Knapsack),
 *   we must iterate the sum backwards: `s` from `target` down to `num`.
 *
 * Transition:
 *   dp[s] = dp[s] || dp[s - num]
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [1, 5, 11, 5]
 * Total sum = 22 (Even) -> target = 22 / 2 = 11.
 * Array size: target + 1 = 12
 * Initial dp: [T, F, F, F, F, F, F, F, F, F, F, F]
 *
 * Pass 1: num = 1 (s: 11 down to 1)
 *   dp[1] = dp[1] || dp[0] -> TRUE
 *   dp = [T, T, F, F, F, F, F, F, F, F, F, F]
 *
 * Pass 2: num = 5 (s: 11 down to 5)
 *   dp[6] = dp[6] || dp[1] -> TRUE
 *   dp[5] = dp[5] || dp[0] -> TRUE
 *   dp = [T, T, F, F, F, T, T, F, F, F, F, F]
 *
 * Pass 3: num = 11 (s: 11 down to 11)
 *   dp[11] = dp[11] || dp[0] -> TRUE!
 *   We hit dp[target] == true immediately!
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N * target) where target = sum / 2.
 * - Space Complexity: O(target) using 1D boolean array.
 */
public class P04_PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        // Odd sum cannot be partitioned into two equal integer halves
        if (totalSum % 2 != 0) {
            return false;
        }

        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true; // Base case: sum 0 is always possible

        for (int num : nums) {
            // Traverse backwards so each number is used only once
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }

            // Early exit optimization
            if (dp[target]) {
                return true;
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 5, 11, 5};
        System.out.println("P04 Can Partition [1, 5, 11, 5]: " + canPartition(nums1)); // Expected: true (Subsets: {11} and {1, 5, 5})

        int[] nums2 = {1, 2, 3, 5};
        System.out.println("P04 Can Partition [1, 2, 3, 5]:  " + canPartition(nums2)); // Expected: false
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

## 5. TARGET SUM (LeetCode 494)

**Class:** `P05_TargetSum`
**Source:** [`P05_TargetSum.java`](P05_TargetSum.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[05 / 30] - TARGET SUM (LeetCode 494)

1. PROBLEM STATEMENT:
Given an integer array `nums` and an integer `target`.
You want to build an expression out of nums by adding one of the symbols
'+' and '-' before each integer in nums and then concatenate all integers.

Return the number of different expressions that evaluate to `target`.


2. THE MATHEMATICAL "AHA!" REDUCTION:
Assigning '+' or '-' partitions the array into two subsets:
  P = subset of numbers given a '+'
  N = subset of numbers given a '-'

By definition:
  (1) sum(P) - sum(N) = target
  (2) sum(P) + sum(N) = totalSum

Add equation (1) and (2) together:
  sum(P) - sum(N) + sum(P) + sum(N) = target + totalSum
  2 * sum(P) = target + totalSum
  sum(P) = (target + totalSum) / 2

This reduces the problem to:
  "Find the NUMBER OF SUBSETS whose sum equals: subsetTarget = (target + totalSum) / 2"

INVALID CASES (Immediate Return 0):
  1. If Math.abs(target) > totalSum: Impossible to reach target.
  2. If (target + totalSum) is ODD: sum(P) must be an integer, so impossible.


3. RECURRENCE & 1D COUNTING KNAPSACK:
State:
  dp[s] = number of subsets that sum to `s`.

Base Case:
  dp[0] = 1 (1 way to sum to 0 using an empty subset).

Backward Traversal (0/1 Knapsack):
  dp[s] = dp[s] + dp[s - num]
  *Note: s iterates down to `num`, but can stop at 0 if num is 0.*


4. DRY RUN TRACE:
nums = [1, 1, 1, 1, 1], target = 3
totalSum = 5
(target + totalSum) = 3 + 5 = 8 (Even)
subsetTarget = 8 / 2 = 4

dp array of size 5: [1, 0, 0, 0, 0]

For each '1' in nums (repeated 5 times):
  Num 1: dp[4]+=dp[3], dp[3]+=dp[2], dp[2]+=dp[1], dp[1]+=dp[0] -> [1, 1, 0, 0, 0]
  Num 2: [1, 2, 1, 0, 0]
  Num 3: [1, 3, 3, 1, 0]
  Num 4: [1, 4, 6, 4, 1]
  Num 5: [1, 5, 10, 10, 5]

Result: dp[4] = 5
(There are 5 ways to pick four +1s and one -1 to equal 3).


5. COMPLEXITY:
- Time Complexity:  O(N * subsetTarget) where subsetTarget = (target + totalSum) / 2.
- Space Complexity: O(subsetTarget) using 1D count array.

Validity Checks
Must traverse backwards to ensure 0/1 knapsack property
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
4. DRY RUN TRACE:
nums = [1, 1, 1, 1, 1], target = 3
totalSum = 5
(target + totalSum) = 3 + 5 = 8 (Even)
subsetTarget = 8 / 2 = 4

dp array of size 5: [1, 0, 0, 0, 0]

For each '1' in nums (repeated 5 times):
  Num 1: dp[4]+=dp[3], dp[3]+=dp[2], dp[2]+=dp[1], dp[1]+=dp[0] -> [1, 1, 0, 0, 0]
  Num 2: [1, 2, 1, 0, 0]
  Num 3: [1, 3, 3, 1, 0]
  Num 4: [1, 4, 6, 4, 1]
  Num 5: [1, 5, 10, 10, 5]

Result: dp[4] = 5
(There are 5 ways to pick four +1s and one -1 to equal 3).


5. COMPLEXITY:
- Time Complexity:  O(N * subsetTarget) where subsetTarget = (target + totalSum) / 2.
- Space Complexity: O(subsetTarget) using 1D count array.

Validity Checks
Must traverse backwards to ensure 0/1 knapsack property
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(N * subsetTarget) where subsetTarget = (target + totalSum) / 2. |
| Space Complexity: O(subsetTarget) using 1D count array. |

### Exact solution code

<details>
<summary>Open `P05_TargetSum.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [05 / 30] - TARGET SUM (LeetCode 494)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `nums` and an integer `target`.
 * You want to build an expression out of nums by adding one of the symbols
 * '+' and '-' before each integer in nums and then concatenate all integers.
 *
 * Return the number of different expressions that evaluate to `target`.
 *
 *
 * 2. THE MATHEMATICAL "AHA!" REDUCTION:
 * ----------------------------------------------------------------------------
 * Assigning '+' or '-' partitions the array into two subsets:
 *   P = subset of numbers given a '+'
 *   N = subset of numbers given a '-'
 *
 * By definition:
 *   (1) sum(P) - sum(N) = target
 *   (2) sum(P) + sum(N) = totalSum
 *
 * Add equation (1) and (2) together:
 *   sum(P) - sum(N) + sum(P) + sum(N) = target + totalSum
 *   2 * sum(P) = target + totalSum
 *   sum(P) = (target + totalSum) / 2
 *
 * This reduces the problem to:
 *   "Find the NUMBER OF SUBSETS whose sum equals: subsetTarget = (target + totalSum) / 2"
 *
 * INVALID CASES (Immediate Return 0):
 *   1. If Math.abs(target) > totalSum: Impossible to reach target.
 *   2. If (target + totalSum) is ODD: sum(P) must be an integer, so impossible.
 *
 *
 * 3. RECURRENCE & 1D COUNTING KNAPSACK:
 * ----------------------------------------------------------------------------
 * State:
 *   dp[s] = number of subsets that sum to `s`.
 *
 * Base Case:
 *   dp[0] = 1 (1 way to sum to 0 using an empty subset).
 *
 * Backward Traversal (0/1 Knapsack):
 *   dp[s] = dp[s] + dp[s - num]
 *   *Note: s iterates down to `num`, but can stop at 0 if num is 0.*
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [1, 1, 1, 1, 1], target = 3
 * totalSum = 5
 * (target + totalSum) = 3 + 5 = 8 (Even)
 * subsetTarget = 8 / 2 = 4
 *
 * dp array of size 5: [1, 0, 0, 0, 0]
 *
 * For each '1' in nums (repeated 5 times):
 *   Num 1: dp[4]+=dp[3], dp[3]+=dp[2], dp[2]+=dp[1], dp[1]+=dp[0] -> [1, 1, 0, 0, 0]
 *   Num 2: [1, 2, 1, 0, 0]
 *   Num 3: [1, 3, 3, 1, 0]
 *   Num 4: [1, 4, 6, 4, 1]
 *   Num 5: [1, 5, 10, 10, 5]
 *
 * Result: dp[4] = 5
 * (There are 5 ways to pick four +1s and one -1 to equal 3).
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N * subsetTarget) where subsetTarget = (target + totalSum) / 2.
 * - Space Complexity: O(subsetTarget) using 1D count array.
 */
public class P05_TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        // Validity Checks
        if (Math.abs(target) > totalSum) {
            return 0;
        }
        if ((target + totalSum) % 2 != 0) {
            return 0;
        }

        int subsetTarget = (target + totalSum) / 2;
        int[] dp = new int[subsetTarget + 1];
        dp[0] = 1; // 1 way to form sum 0

        for (int num : nums) {
            // Must traverse backwards to ensure 0/1 knapsack property
            for (int s = subsetTarget; s >= num; s--) {
                dp[s] += dp[s - num];
            }
        }

        return dp[subsetTarget];
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 1};
        int target = 3;
        System.out.println("P05 Target Sum Ways: " + findTargetSumWays(nums, target)); // Expected: 5

        int[] nums2 = {1};
        int target2 = 1;
        System.out.println("P05 Target Sum Ways: " + findTargetSumWays(nums2, target2)); // Expected: 1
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

## 6. LONGEST COMMON SUBSEQUENCE (LeetCode 1143 / HackerRank "Common Child")

**Class:** `P06_LongestCommonSubsequence`
**Source:** [`P06_LongestCommonSubsequence.java`](P06_LongestCommonSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[06 / 30] - LONGEST COMMON SUBSEQUENCE (LeetCode 1143 / HackerRank "Common Child")

1. PROBLEM STATEMENT:
Given two strings text1 and text2, return the length of their longest common
subsequence. A subsequence is a new string generated from the original string
with some characters (can be none) deleted without changing the relative order.
If there is no common subsequence, return 0.


2. RECURRENCE & DECISION LOGIC:
Let dp[i][j] represent the LCS length of prefixes text1[0...i-1] and text2[0...j-1].

Base Case:
  dp[0][j] = 0 (empty prefix of text1)
  dp[i][0] = 0 (empty prefix of text2)

Transitions:
  If text1.charAt(i - 1) == text2.charAt(j - 1):
    dp[i][j] = 1 + dp[i - 1][j - 1]  (Match! Take top-left diagonal + 1)
  Else:
    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) (Mismatch: take max of top or left)


3. 1D SPACE OPTIMIZATION TRICK:
Since row i only depends on row i-1, we only need a 1D array.
However, when characters match, we need dp[i - 1][j - 1] (the diagonal from
the previous row before it gets overwritten).
We store `dp[j - 1]` in a variable `prevDiagonal` before updating `dp[j]`.


4. DRY RUN TRACE:
text1 = "abcde", text2 = "ace"

Initial 1D dp: [0, 0, 0, 0] (representing empty text1 against "", "a", "ac", "ace")

Pass i=1 ('a'):
  j=1 ('a'=='a') -> match! 1 + 0 = 1
  j=2 ('a'!='c') -> max(dp[2], dp[1]) = max(0, 1) = 1
  j=3 ('a'!='e') -> max(dp[3], dp[2]) = max(0, 1) = 1
  dp: [0, 1, 1, 1]

Pass i=2 ('b'):
  No match with 'a', 'c', 'e'. dp carries forward max values:
  dp: [0, 1, 1, 1]

Pass i=3 ('c'):
  j=1 ('c'!='a') -> max(1, 0) = 1
  j=2 ('c'=='c') -> match! 1 + prevDiagonal(1) = 2
  j=3 ('c'!='e') -> max(dp[3], dp[2]) = max(1, 2) = 2
  dp: [0, 1, 2, 2]

Pass i=4 ('d'):
  No match -> dp remains: [0, 1, 2, 2]

Pass i=5 ('e'):
  j=1 ('e'!='a') -> 1
  j=2 ('e'!='c') -> 2
  j=3 ('e'=='e') -> match! 1 + prevDiagonal(2) = 3
  dp: [0, 1, 2, 3]

Result: dp[3] = 3 ("ace")


5. COMPLEXITY:
- Time Complexity:  O(M * N) where M = text1.length(), N = text2.length().
- Space Complexity: O(N) using a single 1D array and a scalar variable.

Space optimization: ensure n is smaller to minimize array allocation
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Common Child"

index :  0  1  2  3  4  5  6  7  8  9 10 11
value : C o m m o n _ C h i l d
```

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
text1 = "abcde", text2 = "ace"

Initial 1D dp: [0, 0, 0, 0] (representing empty text1 against "", "a", "ac", "ace")

Pass i=1 ('a'):
  j=1 ('a'=='a') -> match! 1 + 0 = 1
  j=2 ('a'!='c') -> max(dp[2], dp[1]) = max(0, 1) = 1
  j=3 ('a'!='e') -> max(dp[3], dp[2]) = max(0, 1) = 1
  dp: [0, 1, 1, 1]

Pass i=2 ('b'):
  No match with 'a', 'c', 'e'. dp carries forward max values:
  dp: [0, 1, 1, 1]

Pass i=3 ('c'):
  j=1 ('c'!='a') -> max(1, 0) = 1
  j=2 ('c'=='c') -> match! 1 + prevDiagonal(1) = 2
  j=3 ('c'!='e') -> max(dp[3], dp[2]) = max(1, 2) = 2
  dp: [0, 1, 2, 2]

Pass i=4 ('d'):
  No match -> dp remains: [0, 1, 2, 2]

Pass i=5 ('e'):
  j=1 ('e'!='a') -> 1
  j=2 ('e'!='c') -> 2
  j=3 ('e'=='e') -> match! 1 + prevDiagonal(2) = 3
  dp: [0, 1, 2, 3]

Result: dp[3] = 3 ("ace")


5. COMPLEXITY:
- Time Complexity:  O(M * N) where M = text1.length(), N = text2.length().
- Space Complexity: O(N) using a single 1D array and a scalar variable.

Space optimization: ensure n is smaller to minimize array allocation
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(M * N) where M = text1.length(), N = text2.length(). |
| Space Complexity: O(N) using a single 1D array and a scalar variable. |

### Exact solution code

<details>
<summary>Open `P06_LongestCommonSubsequence.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [06 / 30] - LONGEST COMMON SUBSEQUENCE (LeetCode 1143 / HackerRank "Common Child")
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given two strings text1 and text2, return the length of their longest common
 * subsequence. A subsequence is a new string generated from the original string
 * with some characters (can be none) deleted without changing the relative order.
 * If there is no common subsequence, return 0.
 *
 *
 * 2. RECURRENCE & DECISION LOGIC:
 * ----------------------------------------------------------------------------
 * Let dp[i][j] represent the LCS length of prefixes text1[0...i-1] and text2[0...j-1].
 *
 * Base Case:
 *   dp[0][j] = 0 (empty prefix of text1)
 *   dp[i][0] = 0 (empty prefix of text2)
 *
 * Transitions:
 *   If text1.charAt(i - 1) == text2.charAt(j - 1):
 *     dp[i][j] = 1 + dp[i - 1][j - 1]  (Match! Take top-left diagonal + 1)
 *   Else:
 *     dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) (Mismatch: take max of top or left)
 *
 *
 * 3. 1D SPACE OPTIMIZATION TRICK:
 * ----------------------------------------------------------------------------
 * Since row i only depends on row i-1, we only need a 1D array.
 * However, when characters match, we need dp[i - 1][j - 1] (the diagonal from
 * the previous row before it gets overwritten).
 * We store `dp[j - 1]` in a variable `prevDiagonal` before updating `dp[j]`.
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * text1 = "abcde", text2 = "ace"
 *
 * Initial 1D dp: [0, 0, 0, 0] (representing empty text1 against "", "a", "ac", "ace")
 *
 * Pass i=1 ('a'):
 *   j=1 ('a'=='a') -> match! 1 + 0 = 1
 *   j=2 ('a'!='c') -> max(dp[2], dp[1]) = max(0, 1) = 1
 *   j=3 ('a'!='e') -> max(dp[3], dp[2]) = max(0, 1) = 1
 *   dp: [0, 1, 1, 1]
 *
 * Pass i=2 ('b'):
 *   No match with 'a', 'c', 'e'. dp carries forward max values:
 *   dp: [0, 1, 1, 1]
 *
 * Pass i=3 ('c'):
 *   j=1 ('c'!='a') -> max(1, 0) = 1
 *   j=2 ('c'=='c') -> match! 1 + prevDiagonal(1) = 2
 *   j=3 ('c'!='e') -> max(dp[3], dp[2]) = max(1, 2) = 2
 *   dp: [0, 1, 2, 2]
 *
 * Pass i=4 ('d'):
 *   No match -> dp remains: [0, 1, 2, 2]
 *
 * Pass i=5 ('e'):
 *   j=1 ('e'!='a') -> 1
 *   j=2 ('e'!='c') -> 2
 *   j=3 ('e'=='e') -> match! 1 + prevDiagonal(2) = 3
 *   dp: [0, 1, 2, 3]
 *
 * Result: dp[3] = 3 ("ace")
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(M * N) where M = text1.length(), N = text2.length().
 * - Space Complexity: O(N) using a single 1D array and a scalar variable.
 */
public class P06_LongestCommonSubsequence {

    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();

        // Space optimization: ensure n is smaller to minimize array allocation
        if (m < n) {
            return longestCommonSubsequence(text2, text1);
        }

        int[] dp = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            char c1 = text1.charAt(i - 1);
            int prevDiagonal = 0; // Tracks dp[i - 1][j - 1]

            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // Save dp[i - 1][j] before overwriting

                if (c1 == text2.charAt(j - 1)) {
                    dp[j] = 1 + prevDiagonal;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }

                prevDiagonal = temp;
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        String text1 = "abcde";
        String text2 = "ace";
        System.out.println("P06 LCS Length: " + longestCommonSubsequence(text1, text2)); // Expected: 3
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

## 7. EDIT DISTANCE (LeetCode 72)

**Class:** `P07_EditDistance`
**Source:** [`P07_EditDistance.java`](P07_EditDistance.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[07 / 30] - EDIT DISTANCE (LeetCode 72)

1. PROBLEM STATEMENT:
Given two strings word1 and word2, return the minimum number of operations
required to convert word1 to word2.
You have the following three operations permitted on a word:
  - Insert a character
  - Delete a character
  - Replace a character


2. RECURRENCE & THREE-WAY CHOICE LOGIC:
Let dp[i][j] = minimum operations to convert word1[0...i-1] to word2[0...j-1].

Base Cases:
  dp[0][j] = j (converting empty word1 to word2 of length j takes j inserts)
  dp[i][0] = i (converting word1 of length i to empty word2 takes i deletes)

Transitions:
  If word1.charAt(i - 1) == word2.charAt(j - 1):
    dp[i][j] = dp[i - 1][j - 1]  (No operation needed, carry diagonal forward)
  Else:
    dp[i][j] = 1 + min of:
      1. dp[i][j - 1]      -> INSERT (add word2's character into word1)
      2. dp[i - 1][j]      -> DELETE (remove word1's character)
      3. dp[i - 1][j - 1]  -> REPLACE (replace word1's char with word2's char)


3. 1D SPACE OPTIMIZATION:
We maintain a 1D array of size N + 1.
Like LCS, we use a `prevDiagonal` variable to remember dp[i - 1][j - 1]
before `dp[j]` is replaced.


4. DRY RUN TRACE:
word1 = "horse", word2 = "ros"

Base row (i = 0): dp = [0, 1, 2, 3]

Row 1 ('h'):
  j=1 ('h'!='r') -> 1 + min(dp[1]=1, dp[0]=0, diag=0) = 1
  j=2 ('h'!='o') -> 1 + min(dp[2]=2, dp[1]=1, diag=1) = 2
  j=3 ('h'!='s') -> 1 + min(dp[3]=3, dp[2]=2, diag=2) = 3
  dp: [1, 1, 2, 3]

Row 2 ('o'):
  j=1 ('o'!='r') -> 1 + min(1, 2, 1) = 2
  j=2 ('o'=='o') -> diag = 1
  j=3 ('o'!='s') -> 1 + min(3, 1, 2) = 2
  dp: [2, 2, 1, 2]

... continuing down to row 5 ('e'):
Final row becomes: [5, 3, 2, 3] -> Answer = 3
Operations: "horse" -> "rorse" (replace 'h' with 'r') -> "rose" (remove 'r') -> "ros" (remove 'e').


5. COMPLEXITY:
- Time Complexity:  O(M * N)
- Space Complexity: O(N) using a single 1D array.

Base case: transforming empty word1 to word2 requires j insertions
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "horse"

index : 0 1 2 3 4
value : h o r s e
```

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
word1 = "horse", word2 = "ros"

Base row (i = 0): dp = [0, 1, 2, 3]

Row 1 ('h'):
  j=1 ('h'!='r') -> 1 + min(dp[1]=1, dp[0]=0, diag=0) = 1
  j=2 ('h'!='o') -> 1 + min(dp[2]=2, dp[1]=1, diag=1) = 2
  j=3 ('h'!='s') -> 1 + min(dp[3]=3, dp[2]=2, diag=2) = 3
  dp: [1, 1, 2, 3]

Row 2 ('o'):
  j=1 ('o'!='r') -> 1 + min(1, 2, 1) = 2
  j=2 ('o'=='o') -> diag = 1
  j=3 ('o'!='s') -> 1 + min(3, 1, 2) = 2
  dp: [2, 2, 1, 2]

... continuing down to row 5 ('e'):
Final row becomes: [5, 3, 2, 3] -> Answer = 3
Operations: "horse" -> "rorse" (replace 'h' with 'r') -> "rose" (remove 'r') -> "ros" (remove 'e').


5. COMPLEXITY:
- Time Complexity:  O(M * N)
- Space Complexity: O(N) using a single 1D array.

Base case: transforming empty word1 to word2 requires j insertions
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(M * N) |
| Space Complexity: O(N) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P07_EditDistance.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [07 / 30] - EDIT DISTANCE (LeetCode 72)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given two strings word1 and word2, return the minimum number of operations
 * required to convert word1 to word2.
 * You have the following three operations permitted on a word:
 *   - Insert a character
 *   - Delete a character
 *   - Replace a character
 *
 *
 * 2. RECURRENCE & THREE-WAY CHOICE LOGIC:
 * ----------------------------------------------------------------------------
 * Let dp[i][j] = minimum operations to convert word1[0...i-1] to word2[0...j-1].
 *
 * Base Cases:
 *   dp[0][j] = j (converting empty word1 to word2 of length j takes j inserts)
 *   dp[i][0] = i (converting word1 of length i to empty word2 takes i deletes)
 *
 * Transitions:
 *   If word1.charAt(i - 1) == word2.charAt(j - 1):
 *     dp[i][j] = dp[i - 1][j - 1]  (No operation needed, carry diagonal forward)
 *   Else:
 *     dp[i][j] = 1 + min of:
 *       1. dp[i][j - 1]      -> INSERT (add word2's character into word1)
 *       2. dp[i - 1][j]      -> DELETE (remove word1's character)
 *       3. dp[i - 1][j - 1]  -> REPLACE (replace word1's char with word2's char)
 *
 *
 * 3. 1D SPACE OPTIMIZATION:
 * ----------------------------------------------------------------------------
 * We maintain a 1D array of size N + 1.
 * Like LCS, we use a `prevDiagonal` variable to remember dp[i - 1][j - 1]
 * before `dp[j]` is replaced.
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * word1 = "horse", word2 = "ros"
 *
 * Base row (i = 0): dp = [0, 1, 2, 3]
 *
 * Row 1 ('h'):
 *   j=1 ('h'!='r') -> 1 + min(dp[1]=1, dp[0]=0, diag=0) = 1
 *   j=2 ('h'!='o') -> 1 + min(dp[2]=2, dp[1]=1, diag=1) = 2
 *   j=3 ('h'!='s') -> 1 + min(dp[3]=3, dp[2]=2, diag=2) = 3
 *   dp: [1, 1, 2, 3]
 *
 * Row 2 ('o'):
 *   j=1 ('o'!='r') -> 1 + min(1, 2, 1) = 2
 *   j=2 ('o'=='o') -> diag = 1
 *   j=3 ('o'!='s') -> 1 + min(3, 1, 2) = 2
 *   dp: [2, 2, 1, 2]
 *
 * ... continuing down to row 5 ('e'):
 * Final row becomes: [5, 3, 2, 3] -> Answer = 3
 * Operations: "horse" -> "rorse" (replace 'h' with 'r') -> "rose" (remove 'r') -> "ros" (remove 'e').
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(M * N)
 * - Space Complexity: O(N) using a single 1D array.
 */
public class P07_EditDistance {

    public static int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int[] dp = new int[n + 1];

        // Base case: transforming empty word1 to word2 requires j insertions
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            int prevDiagonal = dp[0]; // Stores dp[i - 1][0]
            dp[0] = i;                // Base case: transforming word1[0...i-1] to empty word2 requires i deletions

            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // Save dp[i - 1][j]

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prevDiagonal;
                } else {
                    int insertOp  = dp[j - 1];
                    int deleteOp  = dp[j];
                    int replaceOp = prevDiagonal;

                    dp[j] = 1 + Math.min(replaceOp, Math.min(insertOp, deleteOp));
                }

                prevDiagonal = temp;
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        String word1 = "horse";
        String word2 = "ros";
        System.out.println("P07 Edit Distance: " + minDistance(word1, word2)); // Expected: 3

        String w1 = "intention";
        String w2 = "execution";
        System.out.println("P07 Edit Distance: " + minDistance(w1, w2)); // Expected: 5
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

## 8. LONGEST PALINDROMIC SUBSEQUENCE (LeetCode 516)

**Class:** `P08_LongestPalindromicSubsequence`
**Source:** [`P08_LongestPalindromicSubsequence.java`](P08_LongestPalindromicSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[08 / 30] - LONGEST PALINDROMIC SUBSEQUENCE (LeetCode 516)

1. PROBLEM STATEMENT:
Given a string s, find the longest palindromic subsequence's length in s.
A subsequence is palindromic if it reads the same backward as forward.


2. TWO METHODS TO SOLVE:
Method A (Reduction to LCS):
  LPS(s) = LCS(s, reverse(s)).
  The longest common subsequence between a string and its reverse is
  guaranteed to be the longest palindromic subsequence!

Method B (Interval DP - More direct):
  Let dp[i][j] = length of LPS in substring s[i...j].
  Base Case:
    dp[i][i] = 1 (single character is always a palindrome of length 1).
  Transition:
    If s.charAt(i) == s.charAt(j):
      dp[i][j] = 2 + dp[i + 1][j - 1] (both endpoints match, add 2)
    Else:
      dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]) (drop left or drop right)


3. 1D SPACE OPTIMIZATION FOR INTERVAL DP:
Notice that dp[i][j] depends on:
  - dp[i + 1][j]     (cell below)
  - dp[i][j - 1]     (cell to the left)
  - dp[i + 1][j - 1] (bottom-left diagonal)

By traversing `i` from bottom to top (n-1 down to 0) and `j` from `i + 1` up to `n - 1`,
we can collapse the grid into a single 1D array of size N!


4. DRY RUN TRACE:
s = "bbbab"
n = 5
Initial dp: [1, 1, 1, 1, 1] (every single character has length 1)

i = 3 ('a'):
  j = 4 ('b'): 'a' != 'b' -> max(dp[4], dp[3]) = max(1, 1) = 1

i = 2 ('b'):
  j = 3 ('a'): 'b' != 'a' -> max(dp[3], dp[2]) = max(1, 1) = 1
  j = 4 ('b'): 'b' == 'b' -> 2 + dp[3...3] = 2 + 1 = 3

i = 1 ('b'):
  j = 2 ('b'): 'b' == 'b' -> 2 + 0 = 2
  j = 3 ('a'): 'b' != 'a' -> max(dp[3], dp[2]) = max(1, 2) = 2
  j = 4 ('b'): 'b' == 'b' -> 2 + dp[2...3] = 2 + 1 = 3

i = 0 ('b'):
  j = 1 ('b'): 2
  j = 2 ('b'): 3
  j = 3 ('a'): 3
  j = 4 ('b'): 'b' == 'b' -> 2 + dp[1...3] = 2 + 2 = 4

Result: dp[4] = 4 (Subsequence: "bbbb")


5. COMPLEXITY:
- Time Complexity:  O(N^2) where N = s.length().
- Space Complexity: O(N) using a single 1D array.

Loop i from bottom to top
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "bbbab"

index : 0 1 2 3 4
value : b b b a b
```

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
s = "bbbab"
n = 5
Initial dp: [1, 1, 1, 1, 1] (every single character has length 1)

i = 3 ('a'):
  j = 4 ('b'): 'a' != 'b' -> max(dp[4], dp[3]) = max(1, 1) = 1

i = 2 ('b'):
  j = 3 ('a'): 'b' != 'a' -> max(dp[3], dp[2]) = max(1, 1) = 1
  j = 4 ('b'): 'b' == 'b' -> 2 + dp[3...3] = 2 + 1 = 3

i = 1 ('b'):
  j = 2 ('b'): 'b' == 'b' -> 2 + 0 = 2
  j = 3 ('a'): 'b' != 'a' -> max(dp[3], dp[2]) = max(1, 2) = 2
  j = 4 ('b'): 'b' == 'b' -> 2 + dp[2...3] = 2 + 1 = 3

i = 0 ('b'):
  j = 1 ('b'): 2
  j = 2 ('b'): 3
  j = 3 ('a'): 3
  j = 4 ('b'): 'b' == 'b' -> 2 + dp[1...3] = 2 + 2 = 4

Result: dp[4] = 4 (Subsequence: "bbbb")


5. COMPLEXITY:
- Time Complexity:  O(N^2) where N = s.length().
- Space Complexity: O(N) using a single 1D array.

Loop i from bottom to top
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(N^2) where N = s.length(). |
| Space Complexity: O(N) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P08_LongestPalindromicSubsequence.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [08 / 30] - LONGEST PALINDROMIC SUBSEQUENCE (LeetCode 516)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given a string s, find the longest palindromic subsequence's length in s.
 * A subsequence is palindromic if it reads the same backward as forward.
 *
 *
 * 2. TWO METHODS TO SOLVE:
 * ----------------------------------------------------------------------------
 * Method A (Reduction to LCS):
 *   LPS(s) = LCS(s, reverse(s)).
 *   The longest common subsequence between a string and its reverse is
 *   guaranteed to be the longest palindromic subsequence!
 *
 * Method B (Interval DP - More direct):
 *   Let dp[i][j] = length of LPS in substring s[i...j].
 *   Base Case:
 *     dp[i][i] = 1 (single character is always a palindrome of length 1).
 *   Transition:
 *     If s.charAt(i) == s.charAt(j):
 *       dp[i][j] = 2 + dp[i + 1][j - 1] (both endpoints match, add 2)
 *     Else:
 *       dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]) (drop left or drop right)
 *
 *
 * 3. 1D SPACE OPTIMIZATION FOR INTERVAL DP:
 * ----------------------------------------------------------------------------
 * Notice that dp[i][j] depends on:
 *   - dp[i + 1][j]     (cell below)
 *   - dp[i][j - 1]     (cell to the left)
 *   - dp[i + 1][j - 1] (bottom-left diagonal)
 *
 * By traversing `i` from bottom to top (n-1 down to 0) and `j` from `i + 1` up to `n - 1`,
 * we can collapse the grid into a single 1D array of size N!
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * s = "bbbab"
 * n = 5
 * Initial dp: [1, 1, 1, 1, 1] (every single character has length 1)
 *
 * i = 3 ('a'):
 *   j = 4 ('b'): 'a' != 'b' -> max(dp[4], dp[3]) = max(1, 1) = 1
 *
 * i = 2 ('b'):
 *   j = 3 ('a'): 'b' != 'a' -> max(dp[3], dp[2]) = max(1, 1) = 1
 *   j = 4 ('b'): 'b' == 'b' -> 2 + dp[3...3] = 2 + 1 = 3
 *
 * i = 1 ('b'):
 *   j = 2 ('b'): 'b' == 'b' -> 2 + 0 = 2
 *   j = 3 ('a'): 'b' != 'a' -> max(dp[3], dp[2]) = max(1, 2) = 2
 *   j = 4 ('b'): 'b' == 'b' -> 2 + dp[2...3] = 2 + 1 = 3
 *
 * i = 0 ('b'):
 *   j = 1 ('b'): 2
 *   j = 2 ('b'): 3
 *   j = 3 ('a'): 3
 *   j = 4 ('b'): 'b' == 'b' -> 2 + dp[1...3] = 2 + 2 = 4
 *
 * Result: dp[4] = 4 (Subsequence: "bbbb")
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N^2) where N = s.length().
 * - Space Complexity: O(N) using a single 1D array.
 */
public class P08_LongestPalindromicSubsequence {

    public static int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[] dp = new int[n];

        // Loop i from bottom to top
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = 1; // Base case: substring of length 1 is a palindrome of length 1
            int prevDiagonal = 0; // Tracks dp[i + 1][j - 1]

            for (int j = i + 1; j < n; j++) {
                int temp = dp[j]; // Save dp[i + 1][j]

                if (s.charAt(i) == s.charAt(j)) {
                    dp[j] = 2 + prevDiagonal;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }

                prevDiagonal = temp;
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        String s1 = "bbbab";
        System.out.println("P08 LPS of 'bbbab': " + longestPalindromeSubseq(s1)); // Expected: 4 ("bbbb")

        String s2 = "cbbd";
        System.out.println("P08 LPS of 'cbbd':  " + longestPalindromeSubseq(s2)); // Expected: 2 ("bb")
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

## 9. DISTINCT SUBSEQUENCES (LeetCode 115)

**Class:** `P09_DistinctSubsequences`
**Source:** [`P09_DistinctSubsequences.java`](P09_DistinctSubsequences.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[09 / 30] - DISTINCT SUBSEQUENCES (LeetCode 115)

1. PROBLEM STATEMENT:
Given two strings s and t, return the number of distinct subsequences of s
which equals t.

Example: s = "rabbbit", t = "rabbit" -> Output: 3
The three distinct ways to form "rabbit" correspond to removing each of the three 'b's.


2. RECURRENCE & DECISION LOGIC:
Let dp[i][j] = number of distinct subsequences of s[0...i-1] that match t[0...j-1].

Base Cases:
  dp[i][0] = 1 (An empty string t can always be formed by deleting all characters of s).
  dp[0][j] = 0 for j > 0 (A non-empty string t cannot be formed from empty string s).

Transitions:
  For every character pair s[i - 1] and t[j - 1]:

  Option 1: We can ALWAYS choose to SKIP s[i - 1] and see how many times t[0...j-1]
            was already formed by s[0...i-2]:
            dp[i - 1][j]

  Option 2: If s.charAt(i - 1) == t.charAt(j - 1), we have the ADDITIONAL choice
            to USE s[i - 1] to match t[j - 1]:
            dp[i - 1][j - 1]

  Formula:
    If s.charAt(i - 1) == t.charAt(j - 1):
      dp[i][j] = dp[i - 1][j] + dp[i - 1][j - 1]
    Else:
      dp[i][j] = dp[i - 1][j]


3. 1D SPACE OPTIMIZATION (BACKWARD SCAN):
Notice that dp[j] depends on:
  - dp[j]     (from the previous row: skip current character)
  - dp[j - 1] (from the previous row: match current character)

Just like 0/1 Knapsack, if we scan `j` BACKWARDS (from target length down to 1),
`dp[j - 1]` still contains the value from row `i - 1` and has not been overwritten yet!


4. DRY RUN TRACE:
s = "rabbbit", t = "rabbit"
Initial 1D dp of size 7: [1, 0, 0, 0, 0, 0, 0]  (dp[0] is always 1)

'r' matches t[0]='r':
  dp[1] += dp[0] -> dp = [1, 1, 0, 0, 0, 0, 0]
'a' matches t[1]='a':
  dp[2] += dp[1] -> dp = [1, 1, 1, 0, 0, 0, 0]
'b' (first) matches t[2]='b':
  dp[3] += dp[2] -> dp = [1, 1, 1, 1, 0, 0, 0]
'b' (second) matches t[3]='b' and t[2]='b':
  dp[4] += dp[3] -> dp[4] = 0 + 1 = 1
  dp[3] += dp[2] -> dp[3] = 1 + 1 = 2
  dp = [1, 1, 1, 2, 1, 0, 0]
'b' (third) matches t[3]='b' and t[2]='b':
  dp[4] += dp[3] -> dp[4] = 1 + 2 = 3
  dp[3] += dp[2] -> dp[3] = 2 + 1 = 3
  dp = [1, 1, 1, 3, 3, 0, 0]
'i' matches t[4]='i':
  dp[5] += dp[4] -> dp[5] = 0 + 3 = 3
't' matches t[5]='t':
  dp[6] += dp[5] -> dp[6] = 0 + 3 = 3

Result: dp[6] = 3


5. COMPLEXITY:
- Time Complexity:  O(M * N) where M = s.length(), N = t.length().
- Space Complexity: O(N) using a single 1D array.

Edge case: if t is longer than s, it cannot be a subsequence
Traverse backwards from n down to 1 (0/1 knapsack pattern)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "rabbbit"

index : 0 1 2 3 4 5 6
value : r a b b b i t
```

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
s = "rabbbit", t = "rabbit"
Initial 1D dp of size 7: [1, 0, 0, 0, 0, 0, 0]  (dp[0] is always 1)

'r' matches t[0]='r':
  dp[1] += dp[0] -> dp = [1, 1, 0, 0, 0, 0, 0]
'a' matches t[1]='a':
  dp[2] += dp[1] -> dp = [1, 1, 1, 0, 0, 0, 0]
'b' (first) matches t[2]='b':
  dp[3] += dp[2] -> dp = [1, 1, 1, 1, 0, 0, 0]
'b' (second) matches t[3]='b' and t[2]='b':
  dp[4] += dp[3] -> dp[4] = 0 + 1 = 1
  dp[3] += dp[2] -> dp[3] = 1 + 1 = 2
  dp = [1, 1, 1, 2, 1, 0, 0]
'b' (third) matches t[3]='b' and t[2]='b':
  dp[4] += dp[3] -> dp[4] = 1 + 2 = 3
  dp[3] += dp[2] -> dp[3] = 2 + 1 = 3
  dp = [1, 1, 1, 3, 3, 0, 0]
'i' matches t[4]='i':
  dp[5] += dp[4] -> dp[5] = 0 + 3 = 3
't' matches t[5]='t':
  dp[6] += dp[5] -> dp[6] = 0 + 3 = 3

Result: dp[6] = 3


5. COMPLEXITY:
- Time Complexity:  O(M * N) where M = s.length(), N = t.length().
- Space Complexity: O(N) using a single 1D array.

Edge case: if t is longer than s, it cannot be a subsequence
Traverse backwards from n down to 1 (0/1 knapsack pattern)
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(M * N) where M = s.length(), N = t.length(). |
| Space Complexity: O(N) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P09_DistinctSubsequences.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [09 / 30] - DISTINCT SUBSEQUENCES (LeetCode 115)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given two strings s and t, return the number of distinct subsequences of s
 * which equals t.
 *
 * Example: s = "rabbbit", t = "rabbit" -> Output: 3
 * The three distinct ways to form "rabbit" correspond to removing each of the three 'b's.
 *
 *
 * 2. RECURRENCE & DECISION LOGIC:
 * ----------------------------------------------------------------------------
 * Let dp[i][j] = number of distinct subsequences of s[0...i-1] that match t[0...j-1].
 *
 * Base Cases:
 *   dp[i][0] = 1 (An empty string t can always be formed by deleting all characters of s).
 *   dp[0][j] = 0 for j > 0 (A non-empty string t cannot be formed from empty string s).
 *
 * Transitions:
 *   For every character pair s[i - 1] and t[j - 1]:
 *
 *   Option 1: We can ALWAYS choose to SKIP s[i - 1] and see how many times t[0...j-1]
 *             was already formed by s[0...i-2]:
 *             dp[i - 1][j]
 *
 *   Option 2: If s.charAt(i - 1) == t.charAt(j - 1), we have the ADDITIONAL choice
 *             to USE s[i - 1] to match t[j - 1]:
 *             dp[i - 1][j - 1]
 *
 *   Formula:
 *     If s.charAt(i - 1) == t.charAt(j - 1):
 *       dp[i][j] = dp[i - 1][j] + dp[i - 1][j - 1]
 *     Else:
 *       dp[i][j] = dp[i - 1][j]
 *
 *
 * 3. 1D SPACE OPTIMIZATION (BACKWARD SCAN):
 * ----------------------------------------------------------------------------
 * Notice that dp[j] depends on:
 *   - dp[j]     (from the previous row: skip current character)
 *   - dp[j - 1] (from the previous row: match current character)
 *
 * Just like 0/1 Knapsack, if we scan `j` BACKWARDS (from target length down to 1),
 * `dp[j - 1]` still contains the value from row `i - 1` and has not been overwritten yet!
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * s = "rabbbit", t = "rabbit"
 * Initial 1D dp of size 7: [1, 0, 0, 0, 0, 0, 0]  (dp[0] is always 1)
 *
 * 'r' matches t[0]='r':
 *   dp[1] += dp[0] -> dp = [1, 1, 0, 0, 0, 0, 0]
 * 'a' matches t[1]='a':
 *   dp[2] += dp[1] -> dp = [1, 1, 1, 0, 0, 0, 0]
 * 'b' (first) matches t[2]='b':
 *   dp[3] += dp[2] -> dp = [1, 1, 1, 1, 0, 0, 0]
 * 'b' (second) matches t[3]='b' and t[2]='b':
 *   dp[4] += dp[3] -> dp[4] = 0 + 1 = 1
 *   dp[3] += dp[2] -> dp[3] = 1 + 1 = 2
 *   dp = [1, 1, 1, 2, 1, 0, 0]
 * 'b' (third) matches t[3]='b' and t[2]='b':
 *   dp[4] += dp[3] -> dp[4] = 1 + 2 = 3
 *   dp[3] += dp[2] -> dp[3] = 2 + 1 = 3
 *   dp = [1, 1, 1, 3, 3, 0, 0]
 * 'i' matches t[4]='i':
 *   dp[5] += dp[4] -> dp[5] = 0 + 3 = 3
 * 't' matches t[5]='t':
 *   dp[6] += dp[5] -> dp[6] = 0 + 3 = 3
 *
 * Result: dp[6] = 3
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(M * N) where M = s.length(), N = t.length().
 * - Space Complexity: O(N) using a single 1D array.
 */
public class P09_DistinctSubsequences {

    public static int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();

        // Edge case: if t is longer than s, it cannot be a subsequence
        if (m < n) return 0;

        int[] dp = new int[n + 1];
        dp[0] = 1; // Base case: empty string t can always be formed (1 way)

        for (int i = 0; i < m; i++) {
            char sc = s.charAt(i);

            // Traverse backwards from n down to 1 (0/1 knapsack pattern)
            for (int j = n; j >= 1; j--) {
                if (sc == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        String s1 = "rabbbit", t1 = "rabbit";
        System.out.println("P09 Distinct Subsequences: " + numDistinct(s1, t1)); // Expected: 3

        String s2 = "babgbag", t2 = "bag";
        System.out.println("P09 Distinct Subsequences: " + numDistinct(s2, t2)); // Expected: 5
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

## 10. WILDCARD MATCHING (LeetCode 44)

**Class:** `P10_WildcardMatching`
**Source:** [`P10_WildcardMatching.java`](P10_WildcardMatching.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[10 / 30] - WILDCARD MATCHING (LeetCode 44)

1. PROBLEM STATEMENT:
Given an input string `s` and a pattern `p`, implement wildcard pattern
matching with support for '?' and '*' where:
  - '?' Matches any single character.
  - '*' Matches any sequence of characters (including the empty sequence).
The matching should cover the ENTIRE input string (not partial).


2. RECURRENCE & BRANCHING LOGIC:
Let dp[i][j] = boolean indicating if s[0...i-1] matches pattern p[0...j-1].

Base Cases:
  dp[0][0] = true (empty string matches empty pattern).
  dp[i][0] = false for i > 0 (non-empty string cannot match empty pattern).
  dp[0][j] = dp[0][j - 1] if p.charAt(j - 1) == '*' (pattern of only '*' matches empty string).

Transitions:
  Case 1: Characters match directly, OR pattern has '?':
    dp[i][j] = dp[i - 1][j - 1] (Take diagonal)

  Case 2: Pattern has '*':
    The '*' wildcard can match:
      a) EMPTY sequence: dp[i][j - 1] (ignore the '*', look left)
      b) ONE OR MORE characters: dp[i - 1][j] (consume current char of s, keep '*' active)
    Formula:
      dp[i][j] = dp[i][j - 1] || dp[i - 1][j]

  Case 3: Mismatch:
    dp[i][j] = false


3. 1D SPACE OPTIMIZATION:
Row i only depends on row i - 1:
  - diagonal: dp[i - 1][j - 1] (stored in `prevDiagonal`)
  - top: dp[i - 1][j] (current value in `dp[j]` before update)
  - left: dp[i][j - 1] (already updated `dp[j - 1]`)


4. DRY RUN TRACE:
s = "adceb", p = "*a*b"

Base Row (i = 0, empty string):
  p[0]='*': dp[1] = true
  p[1]='a': dp[2] = false
  p[2]='*': dp[3] = dp[2] = false
  p[3]='b': dp[4] = false
  dp: [T, T, F, F, F]

Row 1 ('a'):
  j=1 ('*') -> dp[0] || dp[1] = F || T = T
  j=2 ('a'=='a') -> prevDiagonal(T) = T
  j=3 ('*') -> dp[2] || dp[3] = T || F = T
  j=4 ('b'!='a') -> F
  dp: [F, T, T, T, F]

... and so on until last row ('b') where '*' and 'b' successfully align to true.


5. COMPLEXITY:
- Time Complexity:  O(M * N) where M = s.length(), N = p.length().
- Space Complexity: O(N) using a single 1D array.

Initialize base row: leading '*' characters can match empty string
Match empty sequence (dp[j - 1]) OR match one character (dp[j])
Characters match or '?' wildcard
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "adceb"

index : 0 1 2 3 4
value : a d c e b
```

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
s = "adceb", p = "*a*b"

Base Row (i = 0, empty string):
  p[0]='*': dp[1] = true
  p[1]='a': dp[2] = false
  p[2]='*': dp[3] = dp[2] = false
  p[3]='b': dp[4] = false
  dp: [T, T, F, F, F]

Row 1 ('a'):
  j=1 ('*') -> dp[0] || dp[1] = F || T = T
  j=2 ('a'=='a') -> prevDiagonal(T) = T
  j=3 ('*') -> dp[2] || dp[3] = T || F = T
  j=4 ('b'!='a') -> F
  dp: [F, T, T, T, F]

... and so on until last row ('b') where '*' and 'b' successfully align to true.


5. COMPLEXITY:
- Time Complexity:  O(M * N) where M = s.length(), N = p.length().
- Space Complexity: O(N) using a single 1D array.

Initialize base row: leading '*' characters can match empty string
Match empty sequence (dp[j - 1]) OR match one character (dp[j])
Characters match or '?' wildcard
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(M * N) where M = s.length(), N = p.length(). |
| Space Complexity: O(N) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P10_WildcardMatching.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [10 / 30] - WILDCARD MATCHING (LeetCode 44)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an input string `s` and a pattern `p`, implement wildcard pattern
 * matching with support for '?' and '*' where:
 *   - '?' Matches any single character.
 *   - '*' Matches any sequence of characters (including the empty sequence).
 * The matching should cover the ENTIRE input string (not partial).
 *
 *
 * 2. RECURRENCE & BRANCHING LOGIC:
 * ----------------------------------------------------------------------------
 * Let dp[i][j] = boolean indicating if s[0...i-1] matches pattern p[0...j-1].
 *
 * Base Cases:
 *   dp[0][0] = true (empty string matches empty pattern).
 *   dp[i][0] = false for i > 0 (non-empty string cannot match empty pattern).
 *   dp[0][j] = dp[0][j - 1] if p.charAt(j - 1) == '*' (pattern of only '*' matches empty string).
 *
 * Transitions:
 *   Case 1: Characters match directly, OR pattern has '?':
 *     dp[i][j] = dp[i - 1][j - 1] (Take diagonal)
 *
 *   Case 2: Pattern has '*':
 *     The '*' wildcard can match:
 *       a) EMPTY sequence: dp[i][j - 1] (ignore the '*', look left)
 *       b) ONE OR MORE characters: dp[i - 1][j] (consume current char of s, keep '*' active)
 *     Formula:
 *       dp[i][j] = dp[i][j - 1] || dp[i - 1][j]
 *
 *   Case 3: Mismatch:
 *     dp[i][j] = false
 *
 *
 * 3. 1D SPACE OPTIMIZATION:
 * ----------------------------------------------------------------------------
 * Row i only depends on row i - 1:
 *   - diagonal: dp[i - 1][j - 1] (stored in `prevDiagonal`)
 *   - top: dp[i - 1][j] (current value in `dp[j]` before update)
 *   - left: dp[i][j - 1] (already updated `dp[j - 1]`)
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * s = "adceb", p = "*a*b"
 *
 * Base Row (i = 0, empty string):
 *   p[0]='*': dp[1] = true
 *   p[1]='a': dp[2] = false
 *   p[2]='*': dp[3] = dp[2] = false
 *   p[3]='b': dp[4] = false
 *   dp: [T, T, F, F, F]
 *
 * Row 1 ('a'):
 *   j=1 ('*') -> dp[0] || dp[1] = F || T = T
 *   j=2 ('a'=='a') -> prevDiagonal(T) = T
 *   j=3 ('*') -> dp[2] || dp[3] = T || F = T
 *   j=4 ('b'!='a') -> F
 *   dp: [F, T, T, T, F]
 *
 * ... and so on until last row ('b') where '*' and 'b' successfully align to true.
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(M * N) where M = s.length(), N = p.length().
 * - Space Complexity: O(N) using a single 1D array.
 */
public class P10_WildcardMatching {

    public static boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // Base case: empty string matches empty pattern

        // Initialize base row: leading '*' characters can match empty string
        for (int j = 1; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[j] = dp[j - 1];
            } else {
                break;
            }
        }

        for (int i = 1; i <= m; i++) {
            char sc = s.charAt(i - 1);
            boolean prevDiagonal = dp[0]; // Stores dp[i - 1][0]
            dp[0] = false;                // Non-empty string cannot match empty pattern

            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                boolean temp = dp[j];     // Save dp[i - 1][j] before overwriting

                if (pc == '*') {
                    // Match empty sequence (dp[j - 1]) OR match one character (dp[j])
                    dp[j] = dp[j - 1] || dp[j];
                } else if (pc == '?' || pc == sc) {
                    // Characters match or '?' wildcard
                    dp[j] = prevDiagonal;
                } else {
                    dp[j] = false;
                }

                prevDiagonal = temp;
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println("P10 Match 'aa' with 'a':     " + isMatch("aa", "a"));     // Expected: false
        System.out.println("P10 Match 'aa' with '*':     " + isMatch("aa", "*"));     // Expected: true
        System.out.println("P10 Match 'cb' with '?a':    " + isMatch("cb", "?a"));    // Expected: false
        System.out.println("P10 Match 'adceb' with '*a*b': " + isMatch("adceb", "*a*b")); // Expected: true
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

## 11. CLIMBING STAIRS (LeetCode 70 / HackerRank "Davis' Staircase" variant)

**Class:** `P11_ClimbingStairs`
**Source:** [`P11_ClimbingStairs.java`](P11_ClimbingStairs.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[11 / 30] - CLIMBING STAIRS (LeetCode 70 / HackerRank "Davis' Staircase" variant)

1. PROBLEM STATEMENT:
You are climbing a staircase. It takes n steps to reach the top.
Each time you can climb either 1 or 2 steps.
In how many distinct ways can you climb to the top?


2. RECURRENCE & DECISION LOGIC:
To reach step `i`, you must arrive from either:
  1. Step `i - 1` (by taking a 1-step leap)
  2. Step `i - 2` (by taking a 2-step leap)

State:
  dp[i] = total distinct ways to reach step i.

Recurrence:
  dp[i] = dp[i - 1] + dp[i - 2]

Base Cases:
  dp[1] = 1 (only {1})
  dp[2] = 2 (ways: {1, 1}, {2})

Space Optimization:
  Since dp[i] only depends on the previous two values, we only need two variables:
  prev2 (represents i - 2) and prev1 (represents i - 1).
  Space drops from O(n) to O(1).


3. DRY RUN TRACE:
n = 5
Initial states: prev2 = 1 (step 1), prev1 = 2 (step 2)

i = 3: current = prev1 + prev2 = 2 + 1 = 3 -> prev2 = 2, prev1 = 3
i = 4: current = prev1 + prev2 = 3 + 2 = 5 -> prev2 = 3, prev1 = 5
i = 5: current = prev1 + prev2 = 5 + 3 = 8 -> prev2 = 5, prev1 = 8

Final Result: 8 distinct ways


4. COMPLEXITY:
- Time Complexity:  O(n) - Single linear pass.
- Space Complexity: O(1) - Constant auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
n = 5
Initial states: prev2 = 1 (step 1), prev1 = 2 (step 2)

i = 3: current = prev1 + prev2 = 2 + 1 = 3 -> prev2 = 2, prev1 = 3
i = 4: current = prev1 + prev2 = 3 + 2 = 5 -> prev2 = 3, prev1 = 5
i = 5: current = prev1 + prev2 = 5 + 3 = 8 -> prev2 = 5, prev1 = 8

Final Result: 8 distinct ways


4. COMPLEXITY:
- Time Complexity:  O(n) - Single linear pass.
- Space Complexity: O(1) - Constant auxiliary space.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n) - Single linear pass. |
| Space Complexity: O(1) - Constant auxiliary space. |

### Exact solution code

<details>
<summary>Open `P11_ClimbingStairs.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [11 / 30] - CLIMBING STAIRS (LeetCode 70 / HackerRank "Davis' Staircase" variant)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are climbing a staircase. It takes n steps to reach the top.
 * Each time you can climb either 1 or 2 steps.
 * In how many distinct ways can you climb to the top?
 *
 *
 * 2. RECURRENCE & DECISION LOGIC:
 * ----------------------------------------------------------------------------
 * To reach step `i`, you must arrive from either:
 *   1. Step `i - 1` (by taking a 1-step leap)
 *   2. Step `i - 2` (by taking a 2-step leap)
 *
 * State:
 *   dp[i] = total distinct ways to reach step i.
 *
 * Recurrence:
 *   dp[i] = dp[i - 1] + dp[i - 2]
 *
 * Base Cases:
 *   dp[1] = 1 (only {1})
 *   dp[2] = 2 (ways: {1, 1}, {2})
 *
 * Space Optimization:
 *   Since dp[i] only depends on the previous two values, we only need two variables:
 *   prev2 (represents i - 2) and prev1 (represents i - 1).
 *   Space drops from O(n) to O(1).
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * n = 5
 * Initial states: prev2 = 1 (step 1), prev1 = 2 (step 2)
 *
 * i = 3: current = prev1 + prev2 = 2 + 1 = 3 -> prev2 = 2, prev1 = 3
 * i = 4: current = prev1 + prev2 = 3 + 2 = 5 -> prev2 = 3, prev1 = 5
 * i = 5: current = prev1 + prev2 = 5 + 3 = 8 -> prev2 = 5, prev1 = 8
 *
 * Final Result: 8 distinct ways
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single linear pass.
 * - Space Complexity: O(1) - Constant auxiliary space.
 */
public class P11_ClimbingStairs {

    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        int prev2 = 1; // ways to reach step 1
        int prev1 = 2; // ways to reach step 2

        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        int n1 = 3;
        System.out.println("P11 Ways to climb 3 stairs: " + climbStairs(n1)); // Expected: 3

        int n2 = 5;
        System.out.println("P11 Ways to climb 5 stairs: " + climbStairs(n2)); // Expected: 8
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

## 12. HOUSE ROBBER I (LeetCode 198 / HackerRank "Max Array Sum")

**Class:** `P12_HouseRobberI`
**Source:** [`P12_HouseRobberI.java`](P12_HouseRobberI.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[12 / 30] - HOUSE ROBBER I (LeetCode 198 / HackerRank "Max Array Sum")

1. PROBLEM STATEMENT:
You are a professional robber planning to rob houses along a street.
Each house has a certain amount of money stashed. Adjacent houses have security
systems connected, and it will automatically contact the police if two adjacent
houses were broken into on the same night.

Given an integer array `nums` representing the money of each house, return the
maximum amount of money you can rob tonight without alerting the police.


2. RECURRENCE & BINARY CHOICE LOGIC:
At each house `i`, you have exactly two choices:

Choice 1: SKIP house i
  - Profit is whatever maximum we earned up to house `i - 1`: dp[i - 1]

Choice 2: ROB house i
  - You gain `nums[i]`, but you cannot rob house `i - 1`.
  - Profit is: nums[i] + dp[i - 2]

Recurrence:
  dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2])

Space Optimization:
  We only need two variables:
    - `robPrev2`: max money robbed up to two houses ago (dp[i - 2])
    - `robPrev1`: max money robbed up to the previous house (dp[i - 1])


3. DRY RUN TRACE:
nums = [2, 7, 9, 3, 1]

Initial:
  robPrev2 = 0
  robPrev1 = 0

House 0 (val = 2):
  curr = max(robPrev1, 2 + robPrev2) = max(0, 2 + 0) = 2
  robPrev2 = 0, robPrev1 = 2

House 1 (val = 7):
  curr = max(2, 7 + 0) = 7
  robPrev2 = 2, robPrev1 = 7

House 2 (val = 9):
  curr = max(7, 9 + 2) = 11
  robPrev2 = 7, robPrev1 = 11

House 3 (val = 3):
  curr = max(11, 3 + 7) = 11
  robPrev2 = 11, robPrev1 = 11

House 4 (val = 1):
  curr = max(11, 1 + 11) = 12
  robPrev2 = 11, robPrev1 = 12

Final Result: 12 (Rob houses 0, 2, and 4 -> 2 + 9 + 1 = 12)


4. COMPLEXITY:
- Time Complexity:  O(n) - Single pass over the array.
- Space Complexity: O(1) - Constant variables.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Max Array Sum"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12
value : M a x _ A r r a y _ S u m
```

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
nums = [2, 7, 9, 3, 1]

Initial:
  robPrev2 = 0
  robPrev1 = 0

House 0 (val = 2):
  curr = max(robPrev1, 2 + robPrev2) = max(0, 2 + 0) = 2
  robPrev2 = 0, robPrev1 = 2

House 1 (val = 7):
  curr = max(2, 7 + 0) = 7
  robPrev2 = 2, robPrev1 = 7

House 2 (val = 9):
  curr = max(7, 9 + 2) = 11
  robPrev2 = 7, robPrev1 = 11

House 3 (val = 3):
  curr = max(11, 3 + 7) = 11
  robPrev2 = 11, robPrev1 = 11

House 4 (val = 1):
  curr = max(11, 1 + 11) = 12
  robPrev2 = 11, robPrev1 = 12

Final Result: 12 (Rob houses 0, 2, and 4 -> 2 + 9 + 1 = 12)


4. COMPLEXITY:
- Time Complexity:  O(n) - Single pass over the array.
- Space Complexity: O(1) - Constant variables.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n) - Single pass over the array. |
| Space Complexity: O(1) - Constant variables. |

### Exact solution code

<details>
<summary>Open `P12_HouseRobberI.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [12 / 30] - HOUSE ROBBER I (LeetCode 198 / HackerRank "Max Array Sum")
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are a professional robber planning to rob houses along a street.
 * Each house has a certain amount of money stashed. Adjacent houses have security
 * systems connected, and it will automatically contact the police if two adjacent
 * houses were broken into on the same night.
 *
 * Given an integer array `nums` representing the money of each house, return the
 * maximum amount of money you can rob tonight without alerting the police.
 *
 *
 * 2. RECURRENCE & BINARY CHOICE LOGIC:
 * ----------------------------------------------------------------------------
 * At each house `i`, you have exactly two choices:
 *
 * Choice 1: SKIP house i
 *   - Profit is whatever maximum we earned up to house `i - 1`: dp[i - 1]
 *
 * Choice 2: ROB house i
 *   - You gain `nums[i]`, but you cannot rob house `i - 1`.
 *   - Profit is: nums[i] + dp[i - 2]
 *
 * Recurrence:
 *   dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2])
 *
 * Space Optimization:
 *   We only need two variables:
 *     - `robPrev2`: max money robbed up to two houses ago (dp[i - 2])
 *     - `robPrev1`: max money robbed up to the previous house (dp[i - 1])
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [2, 7, 9, 3, 1]
 *
 * Initial:
 *   robPrev2 = 0
 *   robPrev1 = 0
 *
 * House 0 (val = 2):
 *   curr = max(robPrev1, 2 + robPrev2) = max(0, 2 + 0) = 2
 *   robPrev2 = 0, robPrev1 = 2
 *
 * House 1 (val = 7):
 *   curr = max(2, 7 + 0) = 7
 *   robPrev2 = 2, robPrev1 = 7
 *
 * House 2 (val = 9):
 *   curr = max(7, 9 + 2) = 11
 *   robPrev2 = 7, robPrev1 = 11
 *
 * House 3 (val = 3):
 *   curr = max(11, 3 + 7) = 11
 *   robPrev2 = 11, robPrev1 = 11
 *
 * House 4 (val = 1):
 *   curr = max(11, 1 + 11) = 12
 *   robPrev2 = 11, robPrev1 = 12
 *
 * Final Result: 12 (Rob houses 0, 2, and 4 -> 2 + 9 + 1 = 12)
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single pass over the array.
 * - Space Complexity: O(1) - Constant variables.
 */
public class P12_HouseRobberI {

    public static int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int robPrev2 = 0; // dp[i - 2]
        int robPrev1 = 0; // dp[i - 1]

        for (int num : nums) {
            int curr = Math.max(robPrev1, num + robPrev2);
            robPrev2 = robPrev1;
            robPrev1 = curr;
        }

        return robPrev1;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("P12 Max Robbed [1, 2, 3, 1]:    " + rob(nums1)); // Expected: 4 (1 + 3)

        int[] nums2 = {2, 7, 9, 3, 1};
        System.out.println("P12 Max Robbed [2, 7, 9, 3, 1]: " + rob(nums2)); // Expected: 12 (2 + 9 + 1)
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

## 13. HOUSE ROBBER II (LeetCode 213)

**Class:** `P13_HouseRobberII`
**Source:** [`P13_HouseRobberII.java`](P13_HouseRobberII.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[13 / 30] - HOUSE ROBBER II (LeetCode 213)

1. PROBLEM STATEMENT:
You are a professional robber planning to rob houses along a street.
All houses at this place are arranged IN A CIRCLE.
That means the first house is the neighbor of the last one.

Meanwhile, adjacent houses have a security system connected: if two adjacent
houses are broken into on the same night, the alarm will trigger.

Given an integer array `nums` representing the amount of money of each house,
return the maximum amount of money you can rob tonight without alerting the police.


2. THE CIRCULAR "AHA!" REDUCTION:
Because House 0 and House (n - 1) are adjacent, they CANNOT both be robbed.
This naturally splits into TWO mutually exclusive linear subproblems:

Case 1: Rob houses in range [0 ... n - 2]
  - We may rob House 0, but we explicitly EXCLUDE the last house (n - 1).

Case 2: Rob houses in range [1 ... n - 1]
  - We may rob House (n - 1), but we explicitly EXCLUDE the first house (0).

Overall Answer:
  max(robLinear(nums, 0, n - 2), robLinear(nums, 1, n - 1))


3. DRY RUN TRACE:
nums = [2, 3, 2] (length = 3)

Subproblem 1: Range [0 ... 1] -> subarray [2, 3]
  - House 0: 2
  - House 1: max(2, 3) = 3
  - Result 1 = 3

Subproblem 2: Range [1 ... 2] -> subarray [3, 2]
  - House 1: 3
  - House 2: max(3, 2) = 3
  - Result 2 = 3

Global Answer: max(3, 3) = 3 (Robbing house 0 and 2 together is illegal).


4. COMPLEXITY:
- Time Complexity:  O(n) - Two linear passes of House Robber I.
- Space Complexity: O(1) - Constant variables.

Take the max of:
1. Robbing from first house to second-to-last house
2. Robbing from second house to last house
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
3. DRY RUN TRACE:
nums = [2, 3, 2] (length = 3)

Subproblem 1: Range [0 ... 1] -> subarray [2, 3]
  - House 0: 2
  - House 1: max(2, 3) = 3
  - Result 1 = 3

Subproblem 2: Range [1 ... 2] -> subarray [3, 2]
  - House 1: 3
  - House 2: max(3, 2) = 3
  - Result 2 = 3

Global Answer: max(3, 3) = 3 (Robbing house 0 and 2 together is illegal).


4. COMPLEXITY:
- Time Complexity:  O(n) - Two linear passes of House Robber I.
- Space Complexity: O(1) - Constant variables.

Take the max of:
1. Robbing from first house to second-to-last house
2. Robbing from second house to last house
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n) - Two linear passes of House Robber I. |
| Space Complexity: O(1) - Constant variables. |

### Exact solution code

<details>
<summary>Open `P13_HouseRobberII.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [13 / 30] - HOUSE ROBBER II (LeetCode 213)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are a professional robber planning to rob houses along a street.
 * All houses at this place are arranged IN A CIRCLE.
 * That means the first house is the neighbor of the last one.
 *
 * Meanwhile, adjacent houses have a security system connected: if two adjacent
 * houses are broken into on the same night, the alarm will trigger.
 *
 * Given an integer array `nums` representing the amount of money of each house,
 * return the maximum amount of money you can rob tonight without alerting the police.
 *
 *
 * 2. THE CIRCULAR "AHA!" REDUCTION:
 * ----------------------------------------------------------------------------
 * Because House 0 and House (n - 1) are adjacent, they CANNOT both be robbed.
 * This naturally splits into TWO mutually exclusive linear subproblems:
 *
 * Case 1: Rob houses in range [0 ... n - 2]
 *   - We may rob House 0, but we explicitly EXCLUDE the last house (n - 1).
 *
 * Case 2: Rob houses in range [1 ... n - 1]
 *   - We may rob House (n - 1), but we explicitly EXCLUDE the first house (0).
 *
 * Overall Answer:
 *   max(robLinear(nums, 0, n - 2), robLinear(nums, 1, n - 1))
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [2, 3, 2] (length = 3)
 *
 * Subproblem 1: Range [0 ... 1] -> subarray [2, 3]
 *   - House 0: 2
 *   - House 1: max(2, 3) = 3
 *   - Result 1 = 3
 *
 * Subproblem 2: Range [1 ... 2] -> subarray [3, 2]
 *   - House 1: 3
 *   - House 2: max(3, 2) = 3
 *   - Result 2 = 3
 *
 * Global Answer: max(3, 3) = 3 (Robbing house 0 and 2 together is illegal).
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Two linear passes of House Robber I.
 * - Space Complexity: O(1) - Constant variables.
 */
public class P13_HouseRobberII {

    public static int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length;
        if (n == 1) return nums[0];
        if (n == 2) return Math.max(nums[0], nums[1]);

        // Take the max of:
        // 1. Robbing from first house to second-to-last house
        // 2. Robbing from second house to last house
        return Math.max(robRange(nums, 0, n - 2), robRange(nums, 1, n - 1));
    }

    private static int robRange(int[] nums, int start, int end) {
        int robPrev2 = 0;
        int robPrev1 = 0;

        for (int i = start; i <= end; i++) {
            int curr = Math.max(robPrev1, nums[i] + robPrev2);
            robPrev2 = robPrev1;
            robPrev1 = curr;
        }

        return robPrev1;
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 3, 2};
        System.out.println("P13 Circular Rob [2, 3, 2]:    " + rob(nums1)); // Expected: 3

        int[] nums2 = {1, 2, 3, 1};
        System.out.println("P13 Circular Rob [1, 2, 3, 1]: " + rob(nums2)); // Expected: 4 (House 1 and 3 -> 1 + 3)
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

## 14. STOCK WITH COOLDOWN (LeetCode 309)

**Class:** `P14_StockWithCooldown`
**Source:** [`P14_StockWithCooldown.java`](P14_StockWithCooldown.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[14 / 30] - STOCK WITH COOLDOWN (LeetCode 309)

1. PROBLEM STATEMENT:
You are given an array `prices` where `prices[i]` is the price of a given
stock on the i-th day.
Find the maximum profit you can achieve. You may complete as many transactions
as you like with the following restrictions:
  - After you sell your stock, you cannot buy stock on the next day (cooldown of 1 day).
  - You may not engage in multiple transactions simultaneously (must sell before buying again).


2. FINITE STATE MACHINE (FSM) ARCHITECTURE:
On any given day, you can be in one of three states:

State 0: `hold` (Holding 1 share of stock)
  - Arrived by: Continuing to hold from yesterday, OR buying today (which requires
    having been in `rest` yesterday due to cooldown).
  - Transition: hold[i] = max(hold[i - 1], rest[i - 1] - prices[i])

State 1: `sold` (Just sold stock today; triggers mandatory cooldown tomorrow)
  - Arrived by: Selling the stock that was held yesterday.
  - Transition: sold[i] = hold[i - 1] + prices[i]

State 2: `rest` (Free to buy; can stay idle or just completed cooldown)
  - Arrived by: Continuing to rest from yesterday, OR entering rest from yesterday's `sold` state.
  - Transition: rest[i] = max(rest[i - 1], sold[i - 1])


3. BASE CASES & INITIALIZATION:
Day 0:
  hold = -prices[0] (we bought on day 0)
  sold = 0          (cannot have sold yet on day 0)
  rest = 0          (idle with 0 profit)


4. DRY RUN TRACE:
prices = [1, 2, 3, 0, 2]

Day 0 (price = 1):
  hold = -1, sold = 0, rest = 0

Day 1 (price = 2):
  nextHold = max(-1, rest(0) - 2) = -1
  nextSold = hold(-1) + 2 = 1
  nextRest = max(0, sold(0)) = 0
  -> hold = -1, sold = 1, rest = 0

Day 2 (price = 3):
  nextHold = max(-1, 0 - 3) = -1
  nextSold = -1 + 3 = 2
  nextRest = max(0, 1) = 1
  -> hold = -1, sold = 2, rest = 1

Day 3 (price = 0):
  nextHold = max(-1, rest(1) - 0) = 1  (Bought at 0 using profit from cooldown!)
  nextSold = -1 + 0 = -1
  nextRest = max(1, 2) = 2
  -> hold = 1, sold = -1, rest = 2

Day 4 (price = 2):
  nextHold = max(1, 2 - 2) = 1
  nextSold = hold(1) + 2 = 3
  nextRest = max(2, -1) = 2
  -> hold = 1, sold = 3, rest = 2

Global Max Profit: max(sold, rest) = max(3, 2) = 3
(Buy day 0 at 1 -> Sell day 1 at 2 [profit 1] -> Cooldown day 2 -> Buy day 3 at 0 -> Sell day 4 at 2 [profit 2] -> Total = 3)


5. COMPLEXITY:
- Time Complexity:  O(n) - Single pass over price array.
- Space Complexity: O(1) - Three scalar state variables.

Update states
Optimal final state is either just sold or resting (never holding stock at the end)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
prices = [1, 2, 3, 0, 2]

Day 0 (price = 1):
  hold = -1, sold = 0, rest = 0

Day 1 (price = 2):
  nextHold = max(-1, rest(0) - 2) = -1
  nextSold = hold(-1) + 2 = 1
  nextRest = max(0, sold(0)) = 0
  -> hold = -1, sold = 1, rest = 0

Day 2 (price = 3):
  nextHold = max(-1, 0 - 3) = -1
  nextSold = -1 + 3 = 2
  nextRest = max(0, 1) = 1
  -> hold = -1, sold = 2, rest = 1

Day 3 (price = 0):
  nextHold = max(-1, rest(1) - 0) = 1  (Bought at 0 using profit from cooldown!)
  nextSold = -1 + 0 = -1
  nextRest = max(1, 2) = 2
  -> hold = 1, sold = -1, rest = 2

Day 4 (price = 2):
  nextHold = max(1, 2 - 2) = 1
  nextSold = hold(1) + 2 = 3
  nextRest = max(2, -1) = 2
  -> hold = 1, sold = 3, rest = 2

Global Max Profit: max(sold, rest) = max(3, 2) = 3
(Buy day 0 at 1 -> Sell day 1 at 2 [profit 1] -> Cooldown day 2 -> Buy day 3 at 0 -> Sell day 4 at 2 [profit 2] -> Total = 3)


5. COMPLEXITY:
- Time Complexity:  O(n) - Single pass over price array.
- Space Complexity: O(1) - Three scalar state variables.

Update states
Optimal final state is either just sold or resting (never holding stock at the end)
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(n) - Single pass over price array. |
| Space Complexity: O(1) - Three scalar state variables. |

### Exact solution code

<details>
<summary>Open `P14_StockWithCooldown.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [14 / 30] - STOCK WITH COOLDOWN (LeetCode 309)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are given an array `prices` where `prices[i]` is the price of a given
 * stock on the i-th day.
 * Find the maximum profit you can achieve. You may complete as many transactions
 * as you like with the following restrictions:
 *   - After you sell your stock, you cannot buy stock on the next day (cooldown of 1 day).
 *   - You may not engage in multiple transactions simultaneously (must sell before buying again).
 *
 *
 * 2. FINITE STATE MACHINE (FSM) ARCHITECTURE:
 * ----------------------------------------------------------------------------
 * On any given day, you can be in one of three states:
 *
 * State 0: `hold` (Holding 1 share of stock)
 *   - Arrived by: Continuing to hold from yesterday, OR buying today (which requires
 *     having been in `rest` yesterday due to cooldown).
 *   - Transition: hold[i] = max(hold[i - 1], rest[i - 1] - prices[i])
 *
 * State 1: `sold` (Just sold stock today; triggers mandatory cooldown tomorrow)
 *   - Arrived by: Selling the stock that was held yesterday.
 *   - Transition: sold[i] = hold[i - 1] + prices[i]
 *
 * State 2: `rest` (Free to buy; can stay idle or just completed cooldown)
 *   - Arrived by: Continuing to rest from yesterday, OR entering rest from yesterday's `sold` state.
 *   - Transition: rest[i] = max(rest[i - 1], sold[i - 1])
 *
 *
 * 3. BASE CASES & INITIALIZATION:
 * ----------------------------------------------------------------------------
 * Day 0:
 *   hold = -prices[0] (we bought on day 0)
 *   sold = 0          (cannot have sold yet on day 0)
 *   rest = 0          (idle with 0 profit)
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * prices = [1, 2, 3, 0, 2]
 *
 * Day 0 (price = 1):
 *   hold = -1, sold = 0, rest = 0
 *
 * Day 1 (price = 2):
 *   nextHold = max(-1, rest(0) - 2) = -1
 *   nextSold = hold(-1) + 2 = 1
 *   nextRest = max(0, sold(0)) = 0
 *   -> hold = -1, sold = 1, rest = 0
 *
 * Day 2 (price = 3):
 *   nextHold = max(-1, 0 - 3) = -1
 *   nextSold = -1 + 3 = 2
 *   nextRest = max(0, 1) = 1
 *   -> hold = -1, sold = 2, rest = 1
 *
 * Day 3 (price = 0):
 *   nextHold = max(-1, rest(1) - 0) = 1  (Bought at 0 using profit from cooldown!)
 *   nextSold = -1 + 0 = -1
 *   nextRest = max(1, 2) = 2
 *   -> hold = 1, sold = -1, rest = 2
 *
 * Day 4 (price = 2):
 *   nextHold = max(1, 2 - 2) = 1
 *   nextSold = hold(1) + 2 = 3
 *   nextRest = max(2, -1) = 2
 *   -> hold = 1, sold = 3, rest = 2
 *
 * Global Max Profit: max(sold, rest) = max(3, 2) = 3
 * (Buy day 0 at 1 -> Sell day 1 at 2 [profit 1] -> Cooldown day 2 -> Buy day 3 at 0 -> Sell day 4 at 2 [profit 2] -> Total = 3)
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single pass over price array.
 * - Space Complexity: O(1) - Three scalar state variables.
 */
public class P14_StockWithCooldown {

    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }

        int hold = -prices[0]; // Holding stock
        int sold = 0;          // Just sold today
        int rest = 0;          // In cooldown / idle

        for (int i = 1; i < prices.length; i++) {
            int prevHold = hold;
            int prevSold = sold;
            int prevRest = rest;

            // Update states
            hold = Math.max(prevHold, prevRest - prices[i]);
            sold = prevHold + prices[i];
            rest = Math.max(prevRest, prevSold);
        }

        // Optimal final state is either just sold or resting (never holding stock at the end)
        return Math.max(sold, rest);
    }

    public static void main(String[] args) {
        int[] prices1 = {1, 2, 3, 0, 2};
        System.out.println("P14 Stock Profit [1, 2, 3, 0, 2]: " + maxProfit(prices1)); // Expected: 3

        int[] prices2 = {1};
        System.out.println("P14 Stock Profit [1]:             " + maxProfit(prices2)); // Expected: 0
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

## 15. SHERLOCK AND COST (HackerRank Benchmark DP Problem)

**Class:** `P15_SherlockAndCost`
**Source:** [`P15_SherlockAndCost.java`](P15_SherlockAndCost.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[15 / 30] - SHERLOCK AND COST (HackerRank Benchmark DP Problem)

1. PROBLEM STATEMENT:
Given an array B of N integers, construct an array A of N integers such that:
  1 <= A[i] <= B[i] for all 0 <= i < N

Goal: Maximize the total sum of absolute differences between adjacent elements:
  S = sum of |A[i] - A[i - 1]| for i from 1 to N - 1


2. THE MATHEMATICAL "EXTREMES" AHA! MOMENT:
To maximize |A[i] - A[i - 1]|, you will NEVER pick an intermediate value
strictly between 1 and B[i].

Convexity Property:
  The absolute difference |x - y| is a convex function. Its maximum on any
  interval [1, B[i]] always occurs at the boundaries:
  A[i] is strictly either 1 OR B[i].


3. TWO-STATE TRANSITION AT EACH STEP:
At each index `i`, we maintain two values:
  - `low`:  maximum sum up to index `i` if we choose A[i] = 1
  - `high`: maximum sum up to index `i` if we choose A[i] = B[i]

Transitions from (i - 1) to (i):
  If A[i] = 1:
    nextLow = max(
      low  + |1 - 1|,        // Previous was 1
      high + |1 - B[i - 1]|  // Previous was B[i - 1]
    )

  If A[i] = B[i]:
    nextHigh = max(
      low  + |B[i] - 1|,        // Previous was 1
      high + |B[i] - B[i - 1]|  // Previous was B[i - 1]
    )


4. DRY RUN TRACE:
B = [10, 1, 10, 1, 10]

Index 0:
  low = 0, high = 0

Index 1 (B[1] = 1, prevB = 10):
  nextLow  = max(0 + |1 - 1|, 0 + |1 - 10|) = max(0, 9) = 9
  nextHigh = max(0 + |1 - 1|, 0 + |1 - 10|) = max(0, 9) = 9
  low = 9, high = 9

Index 2 (B[2] = 10, prevB = 1):
  nextLow  = max(9 + |1 - 1|, 9 + |1 - 1|) = 9
  nextHigh = max(9 + |10 - 1|, 9 + |10 - 1|) = 9 + 9 = 18
  low = 9, high = 18

Index 3 (B[3] = 1, prevB = 10):
  nextLow  = max(9 + |1 - 1|, 18 + |1 - 10|) = max(9, 18 + 9) = 27
  nextHigh = max(9 + |1 - 1|, 18 + |1 - 10|) = 27
  low = 27, high = 27

Index 4 (B[4] = 10, prevB = 1):
  nextLow  = max(27, 27) = 27
  nextHigh = max(27 + |10 - 1|, 27 + |10 - 1|) = 27 + 9 = 36
  low = 27, high = 36

Result: max(low, high) = 36
Constructed optimal A: [10, 1, 10, 1, 10]
|1-10| + |10-1| + |1-10| + |10-1| = 9 + 9 + 9 + 9 = 36.


5. COMPLEXITY:
- Time Complexity:  O(n) - Single pass over array B.
- Space Complexity: O(1) - Constant variables.

Choice 1: Pick A[i] = 1
Choice 2: Pick A[i] = currB
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "EXTREMES"

index : 0 1 2 3 4 5 6 7
value : E X T R E M E S
```

#### Actual state trace from the source

```text
4. DRY RUN TRACE:
B = [10, 1, 10, 1, 10]

Index 0:
  low = 0, high = 0

Index 1 (B[1] = 1, prevB = 10):
  nextLow  = max(0 + |1 - 1|, 0 + |1 - 10|) = max(0, 9) = 9
  nextHigh = max(0 + |1 - 1|, 0 + |1 - 10|) = max(0, 9) = 9
  low = 9, high = 9

Index 2 (B[2] = 10, prevB = 1):
  nextLow  = max(9 + |1 - 1|, 9 + |1 - 1|) = 9
  nextHigh = max(9 + |10 - 1|, 9 + |10 - 1|) = 9 + 9 = 18
  low = 9, high = 18

Index 3 (B[3] = 1, prevB = 10):
  nextLow  = max(9 + |1 - 1|, 18 + |1 - 10|) = max(9, 18 + 9) = 27
  nextHigh = max(9 + |1 - 1|, 18 + |1 - 10|) = 27
  low = 27, high = 27

Index 4 (B[4] = 10, prevB = 1):
  nextLow  = max(27, 27) = 27
  nextHigh = max(27 + |10 - 1|, 27 + |10 - 1|) = 27 + 9 = 36
  low = 27, high = 36

Result: max(low, high) = 36
Constructed optimal A: [10, 1, 10, 1, 10]
|1-10| + |10-1| + |1-10| + |10-1| = 9 + 9 + 9 + 9 = 36.


5. COMPLEXITY:
- Time Complexity:  O(n) - Single pass over array B.
- Space Complexity: O(1) - Constant variables.

Choice 1: Pick A[i] = 1
Choice 2: Pick A[i] = currB
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 5. COMPLEXITY: |
| Time Complexity: O(n) - Single pass over array B. |
| Space Complexity: O(1) - Constant variables. |

### Exact solution code

<details>
<summary>Open `P15_SherlockAndCost.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;
import java.util.List;

/**
 * ============================================================================
 * [15 / 30] - SHERLOCK AND COST (HackerRank Benchmark DP Problem)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an array B of N integers, construct an array A of N integers such that:
 *   1 <= A[i] <= B[i] for all 0 <= i < N
 *
 * Goal: Maximize the total sum of absolute differences between adjacent elements:
 *   S = sum of |A[i] - A[i - 1]| for i from 1 to N - 1
 *
 *
 * 2. THE MATHEMATICAL "EXTREMES" AHA! MOMENT:
 * ----------------------------------------------------------------------------
 * To maximize |A[i] - A[i - 1]|, you will NEVER pick an intermediate value
 * strictly between 1 and B[i].
 *
 * Convexity Property:
 *   The absolute difference |x - y| is a convex function. Its maximum on any
 *   interval [1, B[i]] always occurs at the boundaries:
 *   A[i] is strictly either 1 OR B[i].
 *
 *
 * 3. TWO-STATE TRANSITION AT EACH STEP:
 * ----------------------------------------------------------------------------
 * At each index `i`, we maintain two values:
 *   - `low`:  maximum sum up to index `i` if we choose A[i] = 1
 *   - `high`: maximum sum up to index `i` if we choose A[i] = B[i]
 *
 * Transitions from (i - 1) to (i):
 *   If A[i] = 1:
 *     nextLow = max(
 *       low  + |1 - 1|,        // Previous was 1
 *       high + |1 - B[i - 1]|  // Previous was B[i - 1]
 *     )
 *
 *   If A[i] = B[i]:
 *     nextHigh = max(
 *       low  + |B[i] - 1|,        // Previous was 1
 *       high + |B[i] - B[i - 1]|  // Previous was B[i - 1]
 *     )
 *
 *
 * 4. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * B = [10, 1, 10, 1, 10]
 *
 * Index 0:
 *   low = 0, high = 0
 *
 * Index 1 (B[1] = 1, prevB = 10):
 *   nextLow  = max(0 + |1 - 1|, 0 + |1 - 10|) = max(0, 9) = 9
 *   nextHigh = max(0 + |1 - 1|, 0 + |1 - 10|) = max(0, 9) = 9
 *   low = 9, high = 9
 *
 * Index 2 (B[2] = 10, prevB = 1):
 *   nextLow  = max(9 + |1 - 1|, 9 + |1 - 1|) = 9
 *   nextHigh = max(9 + |10 - 1|, 9 + |10 - 1|) = 9 + 9 = 18
 *   low = 9, high = 18
 *
 * Index 3 (B[3] = 1, prevB = 10):
 *   nextLow  = max(9 + |1 - 1|, 18 + |1 - 10|) = max(9, 18 + 9) = 27
 *   nextHigh = max(9 + |1 - 1|, 18 + |1 - 10|) = 27
 *   low = 27, high = 27
 *
 * Index 4 (B[4] = 10, prevB = 1):
 *   nextLow  = max(27, 27) = 27
 *   nextHigh = max(27 + |10 - 1|, 27 + |10 - 1|) = 27 + 9 = 36
 *   low = 27, high = 36
 *
 * Result: max(low, high) = 36
 * Constructed optimal A: [10, 1, 10, 1, 10]
 * |1-10| + |10-1| + |1-10| + |10-1| = 9 + 9 + 9 + 9 = 36.
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single pass over array B.
 * - Space Complexity: O(1) - Constant variables.
 */
public class P15_SherlockAndCost {

    public static int cost(List<Integer> B) {
        int n = B.size();
        if (n <= 1) return 0;

        int low = 0;  // Max sum if A[i - 1] was chosen as 1
        int high = 0; // Max sum if A[i - 1] was chosen as B[i - 1]

        for (int i = 1; i < n; i++) {
            int prevB = B.get(i - 1);
            int currB = B.get(i);

            // Choice 1: Pick A[i] = 1
            int nextLow = Math.max(
                low + Math.abs(1 - 1),
                high + Math.abs(1 - prevB)
            );

            // Choice 2: Pick A[i] = currB
            int nextHigh = Math.max(
                low + Math.abs(currB - 1),
                high + Math.abs(currB - prevB)
            );

            low = nextLow;
            high = nextHigh;
        }

        return Math.max(low, high);
    }

    public static void main(String[] args) {
        List<Integer> B1 = Arrays.asList(10, 1, 10, 1, 10);
        System.out.println("P15 Sherlock Cost [10, 1, 10, 1, 10]: " + cost(B1)); // Expected: 36

        List<Integer> B2 = Arrays.asList(4, 7, 9);
        System.out.println("P15 Sherlock Cost [4, 7, 9]:          " + cost(B2)); // Expected: 12 (A = [4, 1, 9] -> |1-4| + |9-1| = 3 + 8 = 11, or A = [1, 7, 1] -> 6 + 6 = 12)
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

## 16. MAXIMUM SUBARRAY (LeetCode 53 / Classic Kadane's Algorithm)

**Class:** `P16_MaximumSubarray`
**Source:** [`P16_MaximumSubarray.java`](P16_MaximumSubarray.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[16 / 30] - MAXIMUM SUBARRAY (LeetCode 53 / Classic Kadane's Algorithm)

1. PROBLEM STATEMENT:
Given an integer array `nums`, find the contiguous subarray (containing at least
one number) which has the largest sum and return its sum.


2. RECURRENCE & DECISION LOGIC:
A contiguous subarray ending at index `i` can either:
  Choice 1: Extend the optimal subarray ending at `i - 1` by appending `nums[i]`.
  Choice 2: Start a brand-new subarray beginning right at `nums[i]` (discarding
            all previous elements because their cumulative sum was negative).

State:
  dp[i] = maximum contiguous subarray sum ending strictly at index `i`.

Recurrence:
  dp[i] = Math.max(nums[i], dp[i - 1] + nums[i])

Global Answer:
  max(dp[0], dp[1], ..., dp[n - 1])

Space Optimization:
  Since `dp[i]` only depends on `dp[i - 1]`, we replace the entire array with
  a single variable `currentMax`. Memory drops from O(n) to O(1).


3. DRY RUN TRACE:
nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
Initial: currentMax = -2, globalMax = -2

i=1 (val= 1): currentMax = max(1, -2 + 1) = 1  | globalMax = max(-2, 1) = 1
i=2 (val=-3): currentMax = max(-3, 1 - 3) = -2 | globalMax = max(1, -2) = 1
i=3 (val= 4): currentMax = max(4, -2 + 4) = 4  | globalMax = max(1, 4) = 4
i=4 (val=-1): currentMax = max(-1, 4 - 1) = 3  | globalMax = max(4, 3) = 4
i=5 (val= 2): currentMax = max(2, 3 + 2) = 5   | globalMax = max(4, 5) = 5
i=6 (val= 1): currentMax = max(1, 5 + 1) = 6   | globalMax = max(5, 6) = 6
i=7 (val=-5): currentMax = max(-5, 6 - 5) = 1  | globalMax = max(6, 1) = 6
i=8 (val= 4): currentMax = max(4, 1 + 4) = 5   | globalMax = max(6, 5) = 6

Result: 6 (Subarray: [4, -1, 2, 1])


4. COMPLEXITY:
- Time Complexity:  O(n) - Single pass through the array.
- Space Complexity: O(1) - Constant auxiliary variables.

Either start a new subarray at nums[i] or extend the previous one
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
Initial: currentMax = -2, globalMax = -2

i=1 (val= 1): currentMax = max(1, -2 + 1) = 1  | globalMax = max(-2, 1) = 1
i=2 (val=-3): currentMax = max(-3, 1 - 3) = -2 | globalMax = max(1, -2) = 1
i=3 (val= 4): currentMax = max(4, -2 + 4) = 4  | globalMax = max(1, 4) = 4
i=4 (val=-1): currentMax = max(-1, 4 - 1) = 3  | globalMax = max(4, 3) = 4
i=5 (val= 2): currentMax = max(2, 3 + 2) = 5   | globalMax = max(4, 5) = 5
i=6 (val= 1): currentMax = max(1, 5 + 1) = 6   | globalMax = max(5, 6) = 6
i=7 (val=-5): currentMax = max(-5, 6 - 5) = 1  | globalMax = max(6, 1) = 6
i=8 (val= 4): currentMax = max(4, 1 + 4) = 5   | globalMax = max(6, 5) = 6

Result: 6 (Subarray: [4, -1, 2, 1])


4. COMPLEXITY:
- Time Complexity:  O(n) - Single pass through the array.
- Space Complexity: O(1) - Constant auxiliary variables.

Either start a new subarray at nums[i] or extend the previous one
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n) - Single pass through the array. |
| Space Complexity: O(1) - Constant auxiliary variables. |

### Exact solution code

<details>
<summary>Open `P16_MaximumSubarray.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [16 / 30] - MAXIMUM SUBARRAY (LeetCode 53 / Classic Kadane's Algorithm)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `nums`, find the contiguous subarray (containing at least
 * one number) which has the largest sum and return its sum.
 *
 *
 * 2. RECURRENCE & DECISION LOGIC:
 * ----------------------------------------------------------------------------
 * A contiguous subarray ending at index `i` can either:
 *   Choice 1: Extend the optimal subarray ending at `i - 1` by appending `nums[i]`.
 *   Choice 2: Start a brand-new subarray beginning right at `nums[i]` (discarding
 *             all previous elements because their cumulative sum was negative).
 *
 * State:
 *   dp[i] = maximum contiguous subarray sum ending strictly at index `i`.
 *
 * Recurrence:
 *   dp[i] = Math.max(nums[i], dp[i - 1] + nums[i])
 *
 * Global Answer:
 *   max(dp[0], dp[1], ..., dp[n - 1])
 *
 * Space Optimization:
 *   Since `dp[i]` only depends on `dp[i - 1]`, we replace the entire array with
 *   a single variable `currentMax`. Memory drops from O(n) to O(1).
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Initial: currentMax = -2, globalMax = -2
 *
 * i=1 (val= 1): currentMax = max(1, -2 + 1) = 1  | globalMax = max(-2, 1) = 1
 * i=2 (val=-3): currentMax = max(-3, 1 - 3) = -2 | globalMax = max(1, -2) = 1
 * i=3 (val= 4): currentMax = max(4, -2 + 4) = 4  | globalMax = max(1, 4) = 4
 * i=4 (val=-1): currentMax = max(-1, 4 - 1) = 3  | globalMax = max(4, 3) = 4
 * i=5 (val= 2): currentMax = max(2, 3 + 2) = 5   | globalMax = max(4, 5) = 5
 * i=6 (val= 1): currentMax = max(1, 5 + 1) = 6   | globalMax = max(5, 6) = 6
 * i=7 (val=-5): currentMax = max(-5, 6 - 5) = 1  | globalMax = max(6, 1) = 6
 * i=8 (val= 4): currentMax = max(4, 1 + 4) = 5   | globalMax = max(6, 5) = 6
 *
 * Result: 6 (Subarray: [4, -1, 2, 1])
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single pass through the array.
 * - Space Complexity: O(1) - Constant auxiliary variables.
 */
public class P16_MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int currentMax = nums[0];
        int globalMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either start a new subarray at nums[i] or extend the previous one
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            globalMax = Math.max(globalMax, currentMax);
        }

        return globalMax;
    }

    public static void main(String[] args) {
        int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("P16 Max Subarray Sum: " + maxSubArray(nums1)); // Expected: 6

        int[] nums2 = {-1, -2, -3};
        System.out.println("P16 All Negative:     " + maxSubArray(nums2)); // Expected: -1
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

## 17. MAXIMUM PRODUCT SUBARRAY (LeetCode 152)

**Class:** `P17_MaximumProductSubarray`
**Source:** [`P17_MaximumProductSubarray.java`](P17_MaximumProductSubarray.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[17 / 30] - MAXIMUM PRODUCT SUBARRAY (LeetCode 152)

1. PROBLEM STATEMENT:
Given an integer array `nums`, find a contiguous non-empty subarray that has
the largest product, and return the product.


2. THE SIGN-FLIP "AHA!" MOMENT:
Multiplication behaves differently than addition:
  - Multiplying two large positive numbers produces a larger positive number.
  - Multiplying a large negative number by ANOTHER negative number flips the sign
    and yields a LARGE POSITIVE number!

Therefore, a minimum (most negative) product up to index `i - 1` can suddenly become
the MAXIMUM product at index `i` if `nums[i]` is negative.

Dual State Tracking:
  At each element `nums[i]`, we must maintain:
    1. `curMax`: maximum product ending at index `i`.
    2. `curMin`: minimum product ending at index `i`.

Transitions:
  If `nums[i] < 0`, multiplying by `nums[i]` swaps maximum and minimum potentials.
  We can swap `curMax` and `curMin` before calculating:
    curMax = Math.max(nums[i], curMax * nums[i])
    curMin = Math.min(nums[i], curMin * nums[i])


3. DRY RUN TRACE:
nums = [2, 3, -2, 4, -1]
Initial: curMax = 2, curMin = 2, ans = 2

i=1 (val = 3):
  curMax = max(3, 2 * 3) = 6
  curMin = min(3, 2 * 3) = 3
  ans = max(2, 6) = 6

i=2 (val = -2) -> Negative! Swap curMax and curMin (curMax=3, curMin=6):
  curMax = max(-2, 3 * -2) = -2
  curMin = min(-2, 6 * -2) = -12
  ans = max(6, -2) = 6

i=3 (val = 4):
  curMax = max(4, -2 * 4) = 4
  curMin = min(4, -12 * 4) = -48
  ans = max(6, 4) = 6

i=4 (val = -1) -> Negative! Swap curMax and curMin (curMax=-48, curMin=4):
  curMax = max(-1, -48 * -1) = 48  <-- Negative times negative flips to max!
  curMin = min(-1, 4 * -1) = -4
  ans = max(6, 48) = 48

Result: 48 (Subarray: [2, 3, -2, 4, -1])


4. COMPLEXITY:
- Time Complexity:  O(n) - Single pass.
- Space Complexity: O(1) - Three scalar variables.

When multiplied by a negative number, max becomes min and min becomes max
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
3. DRY RUN TRACE:
nums = [2, 3, -2, 4, -1]
Initial: curMax = 2, curMin = 2, ans = 2

i=1 (val = 3):
  curMax = max(3, 2 * 3) = 6
  curMin = min(3, 2 * 3) = 3
  ans = max(2, 6) = 6

i=2 (val = -2) -> Negative! Swap curMax and curMin (curMax=3, curMin=6):
  curMax = max(-2, 3 * -2) = -2
  curMin = min(-2, 6 * -2) = -12
  ans = max(6, -2) = 6

i=3 (val = 4):
  curMax = max(4, -2 * 4) = 4
  curMin = min(4, -12 * 4) = -48
  ans = max(6, 4) = 6

i=4 (val = -1) -> Negative! Swap curMax and curMin (curMax=-48, curMin=4):
  curMax = max(-1, -48 * -1) = 48  <-- Negative times negative flips to max!
  curMin = min(-1, 4 * -1) = -4
  ans = max(6, 48) = 48

Result: 48 (Subarray: [2, 3, -2, 4, -1])


4. COMPLEXITY:
- Time Complexity:  O(n) - Single pass.
- Space Complexity: O(1) - Three scalar variables.

When multiplied by a negative number, max becomes min and min becomes max
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n) - Single pass. |
| Space Complexity: O(1) - Three scalar variables. |

### Exact solution code

<details>
<summary>Open `P17_MaximumProductSubarray.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [17 / 30] - MAXIMUM PRODUCT SUBARRAY (LeetCode 152)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `nums`, find a contiguous non-empty subarray that has
 * the largest product, and return the product.
 *
 *
 * 2. THE SIGN-FLIP "AHA!" MOMENT:
 * ----------------------------------------------------------------------------
 * Multiplication behaves differently than addition:
 *   - Multiplying two large positive numbers produces a larger positive number.
 *   - Multiplying a large negative number by ANOTHER negative number flips the sign
 *     and yields a LARGE POSITIVE number!
 *
 * Therefore, a minimum (most negative) product up to index `i - 1` can suddenly become
 * the MAXIMUM product at index `i` if `nums[i]` is negative.
 *
 * Dual State Tracking:
 *   At each element `nums[i]`, we must maintain:
 *     1. `curMax`: maximum product ending at index `i`.
 *     2. `curMin`: minimum product ending at index `i`.
 *
 * Transitions:
 *   If `nums[i] < 0`, multiplying by `nums[i]` swaps maximum and minimum potentials.
 *   We can swap `curMax` and `curMin` before calculating:
 *     curMax = Math.max(nums[i], curMax * nums[i])
 *     curMin = Math.min(nums[i], curMin * nums[i])
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [2, 3, -2, 4, -1]
 * Initial: curMax = 2, curMin = 2, ans = 2
 *
 * i=1 (val = 3):
 *   curMax = max(3, 2 * 3) = 6
 *   curMin = min(3, 2 * 3) = 3
 *   ans = max(2, 6) = 6
 *
 * i=2 (val = -2) -> Negative! Swap curMax and curMin (curMax=3, curMin=6):
 *   curMax = max(-2, 3 * -2) = -2
 *   curMin = min(-2, 6 * -2) = -12
 *   ans = max(6, -2) = 6
 *
 * i=3 (val = 4):
 *   curMax = max(4, -2 * 4) = 4
 *   curMin = min(4, -12 * 4) = -48
 *   ans = max(6, 4) = 6
 *
 * i=4 (val = -1) -> Negative! Swap curMax and curMin (curMax=-48, curMin=4):
 *   curMax = max(-1, -48 * -1) = 48  <-- Negative times negative flips to max!
 *   curMin = min(-1, 4 * -1) = -4
 *   ans = max(6, 48) = 48
 *
 * Result: 48 (Subarray: [2, 3, -2, 4, -1])
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single pass.
 * - Space Complexity: O(1) - Three scalar variables.
 */
public class P17_MaximumProductSubarray {

    public static int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int curMax = nums[0];
        int curMin = nums[0];
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            // When multiplied by a negative number, max becomes min and min becomes max
            if (num < 0) {
                int temp = curMax;
                curMax = curMin;
                curMin = temp;
            }

            curMax = Math.max(num, curMax * num);
            curMin = Math.min(num, curMin * num);

            ans = Math.max(ans, curMax);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 3, -2, 4};
        System.out.println("P17 Max Product [2, 3, -2, 4]:     " + maxProduct(nums1)); // Expected: 6

        int[] nums2 = {-2, 0, -1};
        System.out.println("P17 Max Product [-2, 0, -1]:       " + maxProduct(nums2)); // Expected: 0

        int[] nums3 = {2, 3, -2, 4, -1};
        System.out.println("P17 Max Product [2, 3, -2, 4, -1]: " + maxProduct(nums3)); // Expected: 48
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

## 18. LONGEST INCREASING SUBSEQUENCE (LeetCode 300)

**Class:** `P18_LongestIncreasingSubsequence`
**Source:** [`P18_LongestIncreasingSubsequence.java`](P18_LongestIncreasingSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[18 / 30] - LONGEST INCREASING SUBSEQUENCE (LeetCode 300)

1. PROBLEM STATEMENT:
Given an integer array `nums`, return the length of the longest strictly
increasing subsequence.


2. TWO APPROACHES:
Approach A (Standard DP): O(n^2) time, O(n) space
  - dp[i] = length of LIS ending at index i.
  - dp[i] = 1 + max(dp[j]) for all j < i where nums[j] < nums[i].

Approach B (Patience Sorting + Binary Search): O(n log n) time, O(n) space
  - Maintain an array/list `tails` where `tails[k]` stores the SMALLEST tail
    element among all increasing subsequences of length `k + 1` found so far.
  - For each number `x` in `nums`:
      - If `x` is greater than all elements in `tails`: append `x` (LIS increases by 1).
      - Else: binary search the first element in `tails` that is >= `x`, and
        replace it with `x` (this allows future numbers to have a lower bar to beat!).
  - The size of `tails` at the end is the length of the LIS.


3. DRY RUN TRACE (Patience Sort):
nums = [10, 9, 2, 5, 3, 7, 101, 18]

x = 10: tails = [10]
x = 9:  replace 10 -> tails = [9]
x = 2:  replace 9  -> tails = [2]
x = 5:  5 > 2      -> tails = [2, 5]
x = 3:  replace 5  -> tails = [2, 3]  (Subsequence {2, 3} has a better tail than {2, 5})
x = 7:  7 > 3      -> tails = [2, 3, 7]
x = 101: 101 > 7   -> tails = [2, 3, 7, 101]
x = 18: replace 101-> tails = [2, 3, 7, 18]

Result: tails.size() = 4 (e.g., [2, 3, 7, 18])


4. COMPLEXITY:
- Time Complexity:  O(n log n) - Binary search (log n) for each of the n elements.
- Space Complexity: O(n) - Auxiliary `tails` array.

Binary search: find index of first element >= x
If not found, binarySearch returns (-(insertion point) - 1)
If x is larger than all elements, append it
Otherwise, replace the existing element to keep tails as small as possible
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE (Patience Sort):
nums = [10, 9, 2, 5, 3, 7, 101, 18]

x = 10: tails = [10]
x = 9:  replace 10 -> tails = [9]
x = 2:  replace 9  -> tails = [2]
x = 5:  5 > 2      -> tails = [2, 5]
x = 3:  replace 5  -> tails = [2, 3]  (Subsequence {2, 3} has a better tail than {2, 5})
x = 7:  7 > 3      -> tails = [2, 3, 7]
x = 101: 101 > 7   -> tails = [2, 3, 7, 101]
x = 18: replace 101-> tails = [2, 3, 7, 18]

Result: tails.size() = 4 (e.g., [2, 3, 7, 18])


4. COMPLEXITY:
- Time Complexity:  O(n log n) - Binary search (log n) for each of the n elements.
- Space Complexity: O(n) - Auxiliary `tails` array.

Binary search: find index of first element >= x
If not found, binarySearch returns (-(insertion point) - 1)
If x is larger than all elements, append it
Otherwise, replace the existing element to keep tails as small as possible
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n log n) - Binary search (log n) for each of the n elements. |
| Space Complexity: O(n) - Auxiliary `tails` array. |

### Exact solution code

<details>
<summary>Open `P18_LongestIncreasingSubsequence.java`</summary>

```java
package DSA.DP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ============================================================================
 * [18 / 30] - LONGEST INCREASING SUBSEQUENCE (LeetCode 300)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an integer array `nums`, return the length of the longest strictly
 * increasing subsequence.
 *
 *
 * 2. TWO APPROACHES:
 * ----------------------------------------------------------------------------
 * Approach A (Standard DP): O(n^2) time, O(n) space
 *   - dp[i] = length of LIS ending at index i.
 *   - dp[i] = 1 + max(dp[j]) for all j < i where nums[j] < nums[i].
 *
 * Approach B (Patience Sorting + Binary Search): O(n log n) time, O(n) space
 *   - Maintain an array/list `tails` where `tails[k]` stores the SMALLEST tail
 *     element among all increasing subsequences of length `k + 1` found so far.
 *   - For each number `x` in `nums`:
 *       - If `x` is greater than all elements in `tails`: append `x` (LIS increases by 1).
 *       - Else: binary search the first element in `tails` that is >= `x`, and
 *         replace it with `x` (this allows future numbers to have a lower bar to beat!).
 *   - The size of `tails` at the end is the length of the LIS.
 *
 *
 * 3. DRY RUN TRACE (Patience Sort):
 * ----------------------------------------------------------------------------
 * nums = [10, 9, 2, 5, 3, 7, 101, 18]
 *
 * x = 10: tails = [10]
 * x = 9:  replace 10 -> tails = [9]
 * x = 2:  replace 9  -> tails = [2]
 * x = 5:  5 > 2      -> tails = [2, 5]
 * x = 3:  replace 5  -> tails = [2, 3]  (Subsequence {2, 3} has a better tail than {2, 5})
 * x = 7:  7 > 3      -> tails = [2, 3, 7]
 * x = 101: 101 > 7   -> tails = [2, 3, 7, 101]
 * x = 18: replace 101-> tails = [2, 3, 7, 18]
 *
 * Result: tails.size() = 4 (e.g., [2, 3, 7, 18])
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n log n) - Binary search (log n) for each of the n elements.
 * - Space Complexity: O(n) - Auxiliary `tails` array.
 */
public class P18_LongestIncreasingSubsequence {

    public static int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        List<Integer> tails = new ArrayList<>();

        for (int x : nums) {
            // Binary search: find index of first element >= x
            int idx = Collections.binarySearch(tails, x);

            // If not found, binarySearch returns (-(insertion point) - 1)
            if (idx < 0) {
                idx = -(idx + 1);
            }

            // If x is larger than all elements, append it
            if (idx == tails.size()) {
                tails.add(x);
            } else {
                // Otherwise, replace the existing element to keep tails as small as possible
                tails.set(idx, x);
            }
        }

        return tails.size();
    }

    public static void main(String[] args) {
        int[] nums1 = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("P18 LIS Length: " + lengthOfLIS(nums1)); // Expected: 4

        int[] nums2 = {0, 1, 0, 3, 2, 3};
        System.out.println("P18 LIS Length: " + lengthOfLIS(nums2)); // Expected: 4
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

## 19. RUSSIAN DOLL ENVELOPES (LeetCode 354)

**Class:** `P19_RussianDollEnvelopes`
**Source:** [`P19_RussianDollEnvelopes.java`](P19_RussianDollEnvelopes.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[19 / 30] - RUSSIAN DOLL ENVELOPES (LeetCode 354)

1. PROBLEM STATEMENT:
You are given a 2D array of integers `envelopes` where `envelopes[i] = [w_i, h_i]`
represents the width and the height of an envelope.
One envelope can fit into another if and only if BOTH width and height of one
envelope are strictly greater than the other envelope:
  w1 < w2 AND h1 < h2
Return the maximum number of envelopes you can Russian doll (nest inside each other).


2. THE 2D SORTING "AHA!" REDUCTION:
If we sort envelopes purely by width ascending, we can satisfy the width condition.
But what happens if two envelopes have the EXACT SAME width?
  e.g., [3, 4] and [3, 5]. We CANNOT nest one inside the other because w1 == w2.

The Clever Sorting Rule:
  1. Sort `width` in ASCENDING order.
  2. If widths are equal, sort `height` in DESCENDING order!

Why Descending Height for Equal Width?
  - Suppose envelopes are: [3, 4] and [3, 5].
  - Sorting height descending gives: [3, 5] followed by [3, 4].
  - When we run 1D LIS on heights, 4 cannot come after 5 to extend the subsequence.
    Thus, at most ONE envelope of width 3 can ever be chosen!

This reduces the entire 2D problem to:
  "Find the 1D LIS on the heights array in O(n log n) time!"


3. DRY RUN TRACE:
envelopes = [[5,4], [6,4], [6,7], [2,3]]

Step 1: Sort by width asc, then height desc:
  [2, 3]
  [5, 4]
  [6, 7]  <- width 6 has heights 7, 4. Sorted descending: 7 first, then 4!
  [6, 4]

Heights array: [3, 4, 7, 4]

Step 2: 1D LIS on heights:
  x = 3: tails = [3]
  x = 4: tails = [3, 4]
  x = 7: tails = [3, 4, 7]
  x = 4: replace 7 with 4 -> tails = [3, 4, 4] -> binary search replaces 4 with 4

Final tails size: 3 (Envelopes: [2,3] -> [5,4] -> [6,7])


4. COMPLEXITY:
- Time Complexity:  O(n log n) - O(n log n) for sorting + O(n log n) for LIS.
- Space Complexity: O(n) - Auxiliary list for tails.

Custom Sort: width asc, height desc on ties
1D LIS on the heights using Patience Sorting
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
3. DRY RUN TRACE:
envelopes = [[5,4], [6,4], [6,7], [2,3]]

Step 1: Sort by width asc, then height desc:
  [2, 3]
  [5, 4]
  [6, 7]  <- width 6 has heights 7, 4. Sorted descending: 7 first, then 4!
  [6, 4]

Heights array: [3, 4, 7, 4]

Step 2: 1D LIS on heights:
  x = 3: tails = [3]
  x = 4: tails = [3, 4]
  x = 7: tails = [3, 4, 7]
  x = 4: replace 7 with 4 -> tails = [3, 4, 4] -> binary search replaces 4 with 4

Final tails size: 3 (Envelopes: [2,3] -> [5,4] -> [6,7])


4. COMPLEXITY:
- Time Complexity:  O(n log n) - O(n log n) for sorting + O(n log n) for LIS.
- Space Complexity: O(n) - Auxiliary list for tails.

Custom Sort: width asc, height desc on ties
1D LIS on the heights using Patience Sorting
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n log n) - O(n log n) for sorting + O(n log n) for LIS. |
| Space Complexity: O(n) - Auxiliary list for tails. |

### Exact solution code

<details>
<summary>Open `P19_RussianDollEnvelopes.java`</summary>

```java
package DSA.DP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * ============================================================================
 * [19 / 30] - RUSSIAN DOLL ENVELOPES (LeetCode 354)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are given a 2D array of integers `envelopes` where `envelopes[i] = [w_i, h_i]`
 * represents the width and the height of an envelope.
 * One envelope can fit into another if and only if BOTH width and height of one
 * envelope are strictly greater than the other envelope:
 *   w1 < w2 AND h1 < h2
 * Return the maximum number of envelopes you can Russian doll (nest inside each other).
 *
 *
 * 2. THE 2D SORTING "AHA!" REDUCTION:
 * ----------------------------------------------------------------------------
 * If we sort envelopes purely by width ascending, we can satisfy the width condition.
 * But what happens if two envelopes have the EXACT SAME width?
 *   e.g., [3, 4] and [3, 5]. We CANNOT nest one inside the other because w1 == w2.
 *
 * The Clever Sorting Rule:
 *   1. Sort `width` in ASCENDING order.
 *   2. If widths are equal, sort `height` in DESCENDING order!
 *
 * Why Descending Height for Equal Width?
 *   - Suppose envelopes are: [3, 4] and [3, 5].
 *   - Sorting height descending gives: [3, 5] followed by [3, 4].
 *   - When we run 1D LIS on heights, 4 cannot come after 5 to extend the subsequence.
 *     Thus, at most ONE envelope of width 3 can ever be chosen!
 *
 * This reduces the entire 2D problem to:
 *   "Find the 1D LIS on the heights array in O(n log n) time!"
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * envelopes = [[5,4], [6,4], [6,7], [2,3]]
 *
 * Step 1: Sort by width asc, then height desc:
 *   [2, 3]
 *   [5, 4]
 *   [6, 7]  <- width 6 has heights 7, 4. Sorted descending: 7 first, then 4!
 *   [6, 4]
 *
 * Heights array: [3, 4, 7, 4]
 *
 * Step 2: 1D LIS on heights:
 *   x = 3: tails = [3]
 *   x = 4: tails = [3, 4]
 *   x = 7: tails = [3, 4, 7]
 *   x = 4: replace 7 with 4 -> tails = [3, 4, 4] -> binary search replaces 4 with 4
 *
 * Final tails size: 3 (Envelopes: [2,3] -> [5,4] -> [6,7])
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n log n) - O(n log n) for sorting + O(n log n) for LIS.
 * - Space Complexity: O(n) - Auxiliary list for tails.
 */
public class P19_RussianDollEnvelopes {

    public static int maxEnvelopes(int[][] envelopes) {
        if (envelopes == null || envelopes.length == 0) return 0;

        // Custom Sort: width asc, height desc on ties
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]); // Height descending
            }
            return Integer.compare(a[0], b[0]);     // Width ascending
        });

        // 1D LIS on the heights using Patience Sorting
        List<Integer> tails = new ArrayList<>();

        for (int[] env : envelopes) {
            int h = env[1];
            int idx = Collections.binarySearch(tails, h);

            if (idx < 0) {
                idx = -(idx + 1);
            }

            if (idx == tails.size()) {
                tails.add(h);
            } else {
                tails.set(idx, h);
            }
        }

        return tails.size();
    }

    public static void main(String[] args) {
        int[][] env1 = {{5, 4}, {6, 4}, {6, 7}, {2, 3}};
        System.out.println("P19 Max Envelopes: " + maxEnvelopes(env1)); // Expected: 3

        int[][] env2 = {{1, 1}, {1, 1}, {1, 1}};
        System.out.println("P19 Identical Envelopes: " + maxEnvelopes(env2)); // Expected: 1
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

## 20. LONGEST BITONIC SUBSEQUENCE (GeeksforGeeks / Standard Assessment)

**Class:** `P20_LongestBitonicSubsequence`
**Source:** [`P20_LongestBitonicSubsequence.java`](P20_LongestBitonicSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[20 / 30] - LONGEST BITONIC SUBSEQUENCE (GeeksforGeeks / Standard Assessment)

1. PROBLEM STATEMENT:
Given an array of positive integers `nums`, find the length of the longest
bitonic subsequence.
A subsequence is called BITONIC if it first strictly increases, and after a
peak element, strictly decreases.
  - Purely increasing or purely decreasing subsequences are also valid bitonic sequences.


2. RECURRENCE & PEAK DECOMPOSITION:
Every bitonic sequence has a "peak" element at some index `i`.
To maximize the total length around peak `i`:
  Total length = (LIS ending at i) + (LDS starting at i) - 1
  *(We subtract 1 because the peak element `nums[i]` is counted in both parts).*

Dual Array DP:
  1. `inc[i]`: Length of the longest strictly increasing subsequence ending at `i`.
     - Fill from LEFT to RIGHT:
       inc[i] = 1 + max(inc[j]) for all j < i with nums[j] < nums[i]

  2. `dec[i]`: Length of the longest strictly decreasing subsequence starting at `i`
     (which is equivalent to LIS ending at `i` from right to left).
     - Fill from RIGHT to LEFT:
       dec[i] = 1 + max(dec[j]) for all j > i with nums[j] < nums[i]

Global Answer:
  max(inc[i] + dec[i] - 1) for all 0 <= i < n


3. DRY RUN TRACE:
nums = [1, 11, 2, 10, 4, 5, 2, 1]

Left-to-Right LIS (`inc`):
  i=0 (1):  1
  i=1 (11): 2
  i=2 (2):  2
  i=3 (10): 3
  i=4 (4):  3
  i=5 (5):  4  ([1, 2, 4, 5])
  i=6 (2):  2
  i=7 (1):  1
  inc = [1, 2, 2, 3, 3, 4, 2, 1]

Right-to-Left LDS (`dec`):
  i=7 (1):  1
  i=6 (2):  2  ([2, 1])
  i=5 (5):  3  ([5, 2, 1])
  i=4 (4):  3  ([4, 2, 1])
  i=3 (10): 4  ([10, 5, 2, 1])
  i=2 (2):  2
  i=1 (11): 5  ([11, 10, 5, 2, 1])
  i=0 (1):  1
  dec = [1, 5, 2, 4, 3, 3, 2, 1]

Combining at each peak `i` (inc[i] + dec[i] - 1):
  i=1: 2 + 5 - 1 = 6  (Sequence: [1, 11, 10, 5, 2, 1])
  i=3: 3 + 4 - 1 = 6  (Sequence: [1, 2, 10, 5, 2, 1])
  i=5: 4 + 3 - 1 = 6  (Sequence: [1, 2, 4, 5, 2, 1])

Maximum Bitonic Length = 6


4. COMPLEXITY:
- Time Complexity:  O(n^2) - Two O(n^2) DP passes.
- Space Complexity: O(n) - Two auxiliary arrays `inc` and `dec`.

Step 1: Compute LIS from left to right
Step 2: Compute LDS from right to left
Step 3: Find peak that maximizes (inc[i] + dec[i] - 1)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "peak"

index : 0 1 2 3
value : p e a k

Right-to-left scan:
  index  3: k -> count = 1
  index  2: a -> count = 2
  index  1: e -> count = 3
  index  0: p -> count = 4
  result: 4
```

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
nums = [1, 11, 2, 10, 4, 5, 2, 1]

Left-to-Right LIS (`inc`):
  i=0 (1):  1
  i=1 (11): 2
  i=2 (2):  2
  i=3 (10): 3
  i=4 (4):  3
  i=5 (5):  4  ([1, 2, 4, 5])
  i=6 (2):  2
  i=7 (1):  1
  inc = [1, 2, 2, 3, 3, 4, 2, 1]

Right-to-Left LDS (`dec`):
  i=7 (1):  1
  i=6 (2):  2  ([2, 1])
  i=5 (5):  3  ([5, 2, 1])
  i=4 (4):  3  ([4, 2, 1])
  i=3 (10): 4  ([10, 5, 2, 1])
  i=2 (2):  2
  i=1 (11): 5  ([11, 10, 5, 2, 1])
  i=0 (1):  1
  dec = [1, 5, 2, 4, 3, 3, 2, 1]

Combining at each peak `i` (inc[i] + dec[i] - 1):
  i=1: 2 + 5 - 1 = 6  (Sequence: [1, 11, 10, 5, 2, 1])
  i=3: 3 + 4 - 1 = 6  (Sequence: [1, 2, 10, 5, 2, 1])
  i=5: 4 + 3 - 1 = 6  (Sequence: [1, 2, 4, 5, 2, 1])

Maximum Bitonic Length = 6


4. COMPLEXITY:
- Time Complexity:  O(n^2) - Two O(n^2) DP passes.
- Space Complexity: O(n) - Two auxiliary arrays `inc` and `dec`.

Step 1: Compute LIS from left to right
Step 2: Compute LDS from right to left
Step 3: Find peak that maximizes (inc[i] + dec[i] - 1)
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n^2) - Two O(n^2) DP passes. |
| Space Complexity: O(n) - Two auxiliary arrays `inc` and `dec`. |

### Exact solution code

<details>
<summary>Open `P20_LongestBitonicSubsequence.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [20 / 30] - LONGEST BITONIC SUBSEQUENCE (GeeksforGeeks / Standard Assessment)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an array of positive integers `nums`, find the length of the longest
 * bitonic subsequence.
 * A subsequence is called BITONIC if it first strictly increases, and after a
 * peak element, strictly decreases.
 *   - Purely increasing or purely decreasing subsequences are also valid bitonic sequences.
 *
 *
 * 2. RECURRENCE & PEAK DECOMPOSITION:
 * ----------------------------------------------------------------------------
 * Every bitonic sequence has a "peak" element at some index `i`.
 * To maximize the total length around peak `i`:
 *   Total length = (LIS ending at i) + (LDS starting at i) - 1
 *   *(We subtract 1 because the peak element `nums[i]` is counted in both parts).*
 *
 * Dual Array DP:
 *   1. `inc[i]`: Length of the longest strictly increasing subsequence ending at `i`.
 *      - Fill from LEFT to RIGHT:
 *        inc[i] = 1 + max(inc[j]) for all j < i with nums[j] < nums[i]
 *
 *   2. `dec[i]`: Length of the longest strictly decreasing subsequence starting at `i`
 *      (which is equivalent to LIS ending at `i` from right to left).
 *      - Fill from RIGHT to LEFT:
 *        dec[i] = 1 + max(dec[j]) for all j > i with nums[j] < nums[i]
 *
 * Global Answer:
 *   max(inc[i] + dec[i] - 1) for all 0 <= i < n
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [1, 11, 2, 10, 4, 5, 2, 1]
 *
 * Left-to-Right LIS (`inc`):
 *   i=0 (1):  1
 *   i=1 (11): 2
 *   i=2 (2):  2
 *   i=3 (10): 3
 *   i=4 (4):  3
 *   i=5 (5):  4  ([1, 2, 4, 5])
 *   i=6 (2):  2
 *   i=7 (1):  1
 *   inc = [1, 2, 2, 3, 3, 4, 2, 1]
 *
 * Right-to-Left LDS (`dec`):
 *   i=7 (1):  1
 *   i=6 (2):  2  ([2, 1])
 *   i=5 (5):  3  ([5, 2, 1])
 *   i=4 (4):  3  ([4, 2, 1])
 *   i=3 (10): 4  ([10, 5, 2, 1])
 *   i=2 (2):  2
 *   i=1 (11): 5  ([11, 10, 5, 2, 1])
 *   i=0 (1):  1
 *   dec = [1, 5, 2, 4, 3, 3, 2, 1]
 *
 * Combining at each peak `i` (inc[i] + dec[i] - 1):
 *   i=1: 2 + 5 - 1 = 6  (Sequence: [1, 11, 10, 5, 2, 1])
 *   i=3: 3 + 4 - 1 = 6  (Sequence: [1, 2, 10, 5, 2, 1])
 *   i=5: 4 + 3 - 1 = 6  (Sequence: [1, 2, 4, 5, 2, 1])
 *
 * Maximum Bitonic Length = 6
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n^2) - Two O(n^2) DP passes.
 * - Space Complexity: O(n) - Two auxiliary arrays `inc` and `dec`.
 */
public class P20_LongestBitonicSubsequence {

    public static int longestBitonicSequence(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n;

        int[] inc = new int[n];
        int[] dec = new int[n];
        Arrays.fill(inc, 1);
        Arrays.fill(dec, 1);

        // Step 1: Compute LIS from left to right
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    inc[i] = Math.max(inc[i], 1 + inc[j]);
                }
            }
        }

        // Step 2: Compute LDS from right to left
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (nums[j] < nums[i]) {
                    dec[i] = Math.max(dec[i], 1 + dec[j]);
                }
            }
        }

        // Step 3: Find peak that maximizes (inc[i] + dec[i] - 1)
        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, inc[i] + dec[i] - 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 11, 2, 10, 4, 5, 2, 1};
        System.out.println("P20 Longest Bitonic Subsequence: " + longestBitonicSequence(nums1)); // Expected: 6

        int[] nums2 = {12, 11, 40, 5, 3, 1};
        System.out.println("P20 Longest Bitonic Subsequence: " + longestBitonicSequence(nums2)); // Expected: 5 (12 -> 40 -> 5 -> 3 -> 1)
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

## 21. UNIQUE PATHS I (LeetCode 62)

**Class:** `P21_UniquePathsI`
**Source:** [`P21_UniquePathsI.java`](P21_UniquePathsI.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[21 / 30] - UNIQUE PATHS I (LeetCode 62)

1. PROBLEM STATEMENT:
A robot is located at the top-left corner of an m x n grid (grid[0][0]).
The robot tries to reach the bottom-right corner (grid[m - 1][n - 1]).
The robot can only move either DOWN or RIGHT at any point in time.
Given the two integers m and n, return the number of possible unique paths.


2. RECURRENCE & 1D SPACE OPTIMIZATION:
Let dp[i][j] = number of unique paths to reach cell (i, j).
To arrive at (i, j), the robot must come from:
  - Cell above: (i - 1, j)
  - Cell to the left: (i, j - 1)

Recurrence:
  dp[i][j] = dp[i - 1][j] + dp[i][j - 1]

Base Case:
  dp[0][j] = 1 (only 1 way to reach cells in the first row: keep moving right)
  dp[i][0] = 1 (only 1 way to reach cells in the first column: keep moving down)

1D Space Optimization:
  Notice `dp[i][j]` only needs the current row's left neighbor `dp[j - 1]`
  and the previous row's value at the same column `dp[j]`.
  Formula on a single 1D array:
    dp[j] = dp[j] + dp[j - 1]
  Memory drops from O(m * n) to O(n).


3. DRY RUN TRACE:
m = 3, n = 7
Initial 1D array of size 7: [1, 1, 1, 1, 1, 1, 1] (Row 0)

Row 1 (i = 1):
  j=1: dp[1] = dp[1] + dp[0] = 1 + 1 = 2
  j=2: dp[2] = 1 + 2 = 3
  j=3: dp[3] = 1 + 3 = 4
  j=4: dp[4] = 1 + 4 = 5
  j=5: dp[5] = 1 + 5 = 6
  j=6: dp[6] = 1 + 6 = 7
  dp becomes: [1, 2, 3, 4, 5, 6, 7]

Row 2 (i = 2):
  j=1: dp[1] = 2 + 1 = 3
  j=2: dp[2] = 3 + 3 = 6
  j=3: dp[3] = 4 + 6 = 10
  j=4: dp[4] = 5 + 10 = 15
  j=5: dp[5] = 6 + 15 = 21
  j=6: dp[6] = 7 + 21 = 28
  dp becomes: [1, 3, 6, 10, 15, 21, 28]

Final Result: dp[6] = 28


4. COMPLEXITY:
- Time Complexity:  O(m * n) - Visited every cell once.
- Space Complexity: O(n) - Single 1D array of size n.

Space optimization: allocate array of size min(m, n)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
m = 3, n = 7
Initial 1D array of size 7: [1, 1, 1, 1, 1, 1, 1] (Row 0)

Row 1 (i = 1):
  j=1: dp[1] = dp[1] + dp[0] = 1 + 1 = 2
  j=2: dp[2] = 1 + 2 = 3
  j=3: dp[3] = 1 + 3 = 4
  j=4: dp[4] = 1 + 4 = 5
  j=5: dp[5] = 1 + 5 = 6
  j=6: dp[6] = 1 + 6 = 7
  dp becomes: [1, 2, 3, 4, 5, 6, 7]

Row 2 (i = 2):
  j=1: dp[1] = 2 + 1 = 3
  j=2: dp[2] = 3 + 3 = 6
  j=3: dp[3] = 4 + 6 = 10
  j=4: dp[4] = 5 + 10 = 15
  j=5: dp[5] = 6 + 15 = 21
  j=6: dp[6] = 7 + 21 = 28
  dp becomes: [1, 3, 6, 10, 15, 21, 28]

Final Result: dp[6] = 28


4. COMPLEXITY:
- Time Complexity:  O(m * n) - Visited every cell once.
- Space Complexity: O(n) - Single 1D array of size n.

Space optimization: allocate array of size min(m, n)
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(m * n) - Visited every cell once. |
| Space Complexity: O(n) - Single 1D array of size n. |

### Exact solution code

<details>
<summary>Open `P21_UniquePathsI.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [21 / 30] - UNIQUE PATHS I (LeetCode 62)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * A robot is located at the top-left corner of an m x n grid (grid[0][0]).
 * The robot tries to reach the bottom-right corner (grid[m - 1][n - 1]).
 * The robot can only move either DOWN or RIGHT at any point in time.
 * Given the two integers m and n, return the number of possible unique paths.
 *
 *
 * 2. RECURRENCE & 1D SPACE OPTIMIZATION:
 * ----------------------------------------------------------------------------
 * Let dp[i][j] = number of unique paths to reach cell (i, j).
 * To arrive at (i, j), the robot must come from:
 *   - Cell above: (i - 1, j)
 *   - Cell to the left: (i, j - 1)
 *
 * Recurrence:
 *   dp[i][j] = dp[i - 1][j] + dp[i][j - 1]
 *
 * Base Case:
 *   dp[0][j] = 1 (only 1 way to reach cells in the first row: keep moving right)
 *   dp[i][0] = 1 (only 1 way to reach cells in the first column: keep moving down)
 *
 * 1D Space Optimization:
 *   Notice `dp[i][j]` only needs the current row's left neighbor `dp[j - 1]`
 *   and the previous row's value at the same column `dp[j]`.
 *   Formula on a single 1D array:
 *     dp[j] = dp[j] + dp[j - 1]
 *   Memory drops from O(m * n) to O(n).
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * m = 3, n = 7
 * Initial 1D array of size 7: [1, 1, 1, 1, 1, 1, 1] (Row 0)
 *
 * Row 1 (i = 1):
 *   j=1: dp[1] = dp[1] + dp[0] = 1 + 1 = 2
 *   j=2: dp[2] = 1 + 2 = 3
 *   j=3: dp[3] = 1 + 3 = 4
 *   j=4: dp[4] = 1 + 4 = 5
 *   j=5: dp[5] = 1 + 5 = 6
 *   j=6: dp[6] = 1 + 6 = 7
 *   dp becomes: [1, 2, 3, 4, 5, 6, 7]
 *
 * Row 2 (i = 2):
 *   j=1: dp[1] = 2 + 1 = 3
 *   j=2: dp[2] = 3 + 3 = 6
 *   j=3: dp[3] = 4 + 6 = 10
 *   j=4: dp[4] = 5 + 10 = 15
 *   j=5: dp[5] = 6 + 15 = 21
 *   j=6: dp[6] = 7 + 21 = 28
 *   dp becomes: [1, 3, 6, 10, 15, 21, 28]
 *
 * Final Result: dp[6] = 28
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(m * n) - Visited every cell once.
 * - Space Complexity: O(n) - Single 1D array of size n.
 */
public class P21_UniquePathsI {

    public static int uniquePaths(int m, int n) {
        // Space optimization: allocate array of size min(m, n)
        if (m < n) {
            return uniquePaths(n, m);
        }

        int[] dp = new int[n];
        Arrays.fill(dp, 1); // Row 0 has exactly 1 path to each cell

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println("P21 Unique Paths (3 x 7): " + uniquePaths(3, 7)); // Expected: 28
        System.out.println("P21 Unique Paths (3 x 2): " + uniquePaths(3, 2)); // Expected: 3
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

## 22. UNIQUE PATHS II (LeetCode 63)

**Class:** `P22_UniquePathsII`
**Source:** [`P22_UniquePathsII.java`](P22_UniquePathsII.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[22 / 30] - UNIQUE PATHS II (LeetCode 63)

1. PROBLEM STATEMENT:
You are given an m x n integer array `obstacleGrid`. There is a robot initially
at the top-left corner (grid[0][0]) attempting to reach (grid[m - 1][n - 1]).
An obstacle is marked as 1, and an empty space is marked as 0.
The robot can only move DOWN or RIGHT and cannot step through obstacles.
Return the number of possible unique paths to reach the bottom-right corner.


2. RECURRENCE & OBSTACLE LOGIC:
If a cell contains an obstacle (`grid[i][j] == 1`), no path can pass through it:
  dp[j] = 0

Otherwise:
  dp[j] = dp[j] (from top) + dp[j - 1] (from left)

Base Case:
  - If the starting cell has an obstacle (`grid[0][0] == 1`), immediately return 0.
  - Otherwise, `dp[0] = 1`.


3. DRY RUN TRACE:
obstacleGrid = [
  [0, 0, 0],
  [0, 1, 0],
  [0, 0, 0]
]

Initialize dp of size 3: [1, 0, 0]

Row 0:
  j=0: grid[0][0]=0 -> dp[0] stays 1
  j=1: grid[0][1]=0 -> dp[1] += dp[0] = 1
  j=2: grid[0][2]=0 -> dp[2] += dp[1] = 1
  dp: [1, 1, 1]

Row 1:
  j=0: grid[1][0]=0 -> dp[0] stays 1
  j=1: grid[1][1]=1 (Obstacle!) -> dp[1] = 0
  j=2: grid[1][2]=0 -> dp[2] = dp[2] + dp[1] = 1 + 0 = 1
  dp: [1, 0, 1]

Row 2:
  j=0: grid[2][0]=0 -> dp[0] stays 1
  j=1: grid[2][1]=0 -> dp[1] = dp[1] + dp[0] = 0 + 1 = 1
  j=2: grid[2][2]=0 -> dp[2] = dp[2] + dp[1] = 1 + 1 = 2
  dp: [1, 1, 2]

Final Result: dp[2] = 2


4. COMPLEXITY:
- Time Complexity:  O(m * n)
- Space Complexity: O(n) using a single 1D array.

If start or end is blocked, no path is possible
Obstacle blocks all paths through this cell
Accumulate paths from left (dp[j - 1]) onto top (dp[j])
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
obstacleGrid = [
  [0, 0, 0],
  [0, 1, 0],
  [0, 0, 0]
]

Initialize dp of size 3: [1, 0, 0]

Row 0:
  j=0: grid[0][0]=0 -> dp[0] stays 1
  j=1: grid[0][1]=0 -> dp[1] += dp[0] = 1
  j=2: grid[0][2]=0 -> dp[2] += dp[1] = 1
  dp: [1, 1, 1]

Row 1:
  j=0: grid[1][0]=0 -> dp[0] stays 1
  j=1: grid[1][1]=1 (Obstacle!) -> dp[1] = 0
  j=2: grid[1][2]=0 -> dp[2] = dp[2] + dp[1] = 1 + 0 = 1
  dp: [1, 0, 1]

Row 2:
  j=0: grid[2][0]=0 -> dp[0] stays 1
  j=1: grid[2][1]=0 -> dp[1] = dp[1] + dp[0] = 0 + 1 = 1
  j=2: grid[2][2]=0 -> dp[2] = dp[2] + dp[1] = 1 + 1 = 2
  dp: [1, 1, 2]

Final Result: dp[2] = 2


4. COMPLEXITY:
- Time Complexity:  O(m * n)
- Space Complexity: O(n) using a single 1D array.

If start or end is blocked, no path is possible
Obstacle blocks all paths through this cell
Accumulate paths from left (dp[j - 1]) onto top (dp[j])
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(m * n) |
| Space Complexity: O(n) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P22_UniquePathsII.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [22 / 30] - UNIQUE PATHS II (LeetCode 63)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are given an m x n integer array `obstacleGrid`. There is a robot initially
 * at the top-left corner (grid[0][0]) attempting to reach (grid[m - 1][n - 1]).
 * An obstacle is marked as 1, and an empty space is marked as 0.
 * The robot can only move DOWN or RIGHT and cannot step through obstacles.
 * Return the number of possible unique paths to reach the bottom-right corner.
 *
 *
 * 2. RECURRENCE & OBSTACLE LOGIC:
 * ----------------------------------------------------------------------------
 * If a cell contains an obstacle (`grid[i][j] == 1`), no path can pass through it:
 *   dp[j] = 0
 *
 * Otherwise:
 *   dp[j] = dp[j] (from top) + dp[j - 1] (from left)
 *
 * Base Case:
 *   - If the starting cell has an obstacle (`grid[0][0] == 1`), immediately return 0.
 *   - Otherwise, `dp[0] = 1`.
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * obstacleGrid = [
 *   [0, 0, 0],
 *   [0, 1, 0],
 *   [0, 0, 0]
 * ]
 *
 * Initialize dp of size 3: [1, 0, 0]
 *
 * Row 0:
 *   j=0: grid[0][0]=0 -> dp[0] stays 1
 *   j=1: grid[0][1]=0 -> dp[1] += dp[0] = 1
 *   j=2: grid[0][2]=0 -> dp[2] += dp[1] = 1
 *   dp: [1, 1, 1]
 *
 * Row 1:
 *   j=0: grid[1][0]=0 -> dp[0] stays 1
 *   j=1: grid[1][1]=1 (Obstacle!) -> dp[1] = 0
 *   j=2: grid[1][2]=0 -> dp[2] = dp[2] + dp[1] = 1 + 0 = 1
 *   dp: [1, 0, 1]
 *
 * Row 2:
 *   j=0: grid[2][0]=0 -> dp[0] stays 1
 *   j=1: grid[2][1]=0 -> dp[1] = dp[1] + dp[0] = 0 + 1 = 1
 *   j=2: grid[2][2]=0 -> dp[2] = dp[2] + dp[1] = 1 + 1 = 2
 *   dp: [1, 1, 2]
 *
 * Final Result: dp[2] = 2
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(m * n)
 * - Space Complexity: O(n) using a single 1D array.
 */
public class P22_UniquePathsII {

    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        // If start or end is blocked, no path is possible
        if (obstacleGrid[0][0] == 1 || obstacleGrid[m - 1][n - 1] == 1) {
            return 0;
        }

        int[] dp = new int[n];
        dp[0] = 1; // Base case: 1 way to stand at start

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    // Obstacle blocks all paths through this cell
                    dp[j] = 0;
                } else if (j > 0) {
                    // Accumulate paths from left (dp[j - 1]) onto top (dp[j])
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        int[][] grid1 = {
            {0, 0, 0},
            {0, 1, 0},
            {0, 0, 0}
        };
        System.out.println("P22 Unique Paths with Obstacles: " + uniquePathsWithObstacles(grid1)); // Expected: 2

        int[][] grid2 = {
            {0, 1},
            {0, 0}
        };
        System.out.println("P22 Unique Paths with Obstacles: " + uniquePathsWithObstacles(grid2)); // Expected: 1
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

## 23. MINIMUM PATH SUM (LeetCode 64)

**Class:** `P23_MinimumPathSum`
**Source:** [`P23_MinimumPathSum.java`](P23_MinimumPathSum.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[23 / 30] - MINIMUM PATH SUM (LeetCode 64)

1. PROBLEM STATEMENT:
Given an m x n grid filled with non-negative numbers, find a path from top left
to bottom right which minimizes the sum of all numbers along its path.
You can only move either DOWN or RIGHT at any point in time.


2. RECURRENCE & 1D IN-PLACE/ARRAY LOGIC:
Let dp[j] = minimum path sum to reach the current cell in column `j`.

Transition:
  To reach cell (i, j), we must arrive from either (i - 1, j) or (i, j - 1).
  We choose the minimum cost path:
    - If i == 0 and j == 0: dp[0] = grid[0][0]
    - If i == 0: dp[j] = dp[j - 1] + grid[0][j] (can only come from the left)
    - If j == 0: dp[0] = dp[0] + grid[i][0]     (can only come from above)
    - Otherwise: dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1])
                         where dp[j] is top, and dp[j - 1] is left.


3. DRY RUN TRACE:
grid = [
  [1, 3, 1],
  [1, 5, 1],
  [4, 2, 1]
]

Initial Row 0:
  dp[0] = 1
  dp[1] = dp[0] + 3 = 4
  dp[2] = dp[1] + 1 = 5
  dp = [1, 4, 5]

Row 1:
  j=0: dp[0] = dp[0] + 1 = 1 + 1 = 2
  j=1: dp[1] = 5 + min(dp[1]=4, dp[0]=2) = 5 + 2 = 7
  j=2: dp[2] = 1 + min(dp[2]=5, dp[1]=7) = 1 + 5 = 6
  dp = [2, 7, 6]

Row 2:
  j=0: dp[0] = dp[0] + 4 = 2 + 4 = 6
  j=1: dp[1] = 2 + min(dp[1]=7, dp[0]=6) = 2 + 6 = 8
  j=2: dp[2] = 1 + min(dp[2]=6, dp[1]=8) = 1 + 6 = 7
  dp = [6, 8, 7]

Final Result: dp[2] = 7 (Path: 1 -> 3 -> 1 -> 1 -> 1 = 7)


4. COMPLEXITY:
- Time Complexity:  O(m * n)
- Space Complexity: O(n) using a single 1D array.

Initialize row 0 (can only move right)
Process remaining rows
Min of coming from top (dp[j]) or left (dp[j - 1])
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
grid = [
  [1, 3, 1],
  [1, 5, 1],
  [4, 2, 1]
]

Initial Row 0:
  dp[0] = 1
  dp[1] = dp[0] + 3 = 4
  dp[2] = dp[1] + 1 = 5
  dp = [1, 4, 5]

Row 1:
  j=0: dp[0] = dp[0] + 1 = 1 + 1 = 2
  j=1: dp[1] = 5 + min(dp[1]=4, dp[0]=2) = 5 + 2 = 7
  j=2: dp[2] = 1 + min(dp[2]=5, dp[1]=7) = 1 + 5 = 6
  dp = [2, 7, 6]

Row 2:
  j=0: dp[0] = dp[0] + 4 = 2 + 4 = 6
  j=1: dp[1] = 2 + min(dp[1]=7, dp[0]=6) = 2 + 6 = 8
  j=2: dp[2] = 1 + min(dp[2]=6, dp[1]=8) = 1 + 6 = 7
  dp = [6, 8, 7]

Final Result: dp[2] = 7 (Path: 1 -> 3 -> 1 -> 1 -> 1 = 7)


4. COMPLEXITY:
- Time Complexity:  O(m * n)
- Space Complexity: O(n) using a single 1D array.

Initialize row 0 (can only move right)
Process remaining rows
Min of coming from top (dp[j]) or left (dp[j - 1])
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(m * n) |
| Space Complexity: O(n) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P23_MinimumPathSum.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [23 / 30] - MINIMUM PATH SUM (LeetCode 64)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given an m x n grid filled with non-negative numbers, find a path from top left
 * to bottom right which minimizes the sum of all numbers along its path.
 * You can only move either DOWN or RIGHT at any point in time.
 *
 *
 * 2. RECURRENCE & 1D IN-PLACE/ARRAY LOGIC:
 * ----------------------------------------------------------------------------
 * Let dp[j] = minimum path sum to reach the current cell in column `j`.
 *
 * Transition:
 *   To reach cell (i, j), we must arrive from either (i - 1, j) or (i, j - 1).
 *   We choose the minimum cost path:
 *     - If i == 0 and j == 0: dp[0] = grid[0][0]
 *     - If i == 0: dp[j] = dp[j - 1] + grid[0][j] (can only come from the left)
 *     - If j == 0: dp[0] = dp[0] + grid[i][0]     (can only come from above)
 *     - Otherwise: dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1])
 *                          where dp[j] is top, and dp[j - 1] is left.
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * grid = [
 *   [1, 3, 1],
 *   [1, 5, 1],
 *   [4, 2, 1]
 * ]
 *
 * Initial Row 0:
 *   dp[0] = 1
 *   dp[1] = dp[0] + 3 = 4
 *   dp[2] = dp[1] + 1 = 5
 *   dp = [1, 4, 5]
 *
 * Row 1:
 *   j=0: dp[0] = dp[0] + 1 = 1 + 1 = 2
 *   j=1: dp[1] = 5 + min(dp[1]=4, dp[0]=2) = 5 + 2 = 7
 *   j=2: dp[2] = 1 + min(dp[2]=5, dp[1]=7) = 1 + 5 = 6
 *   dp = [2, 7, 6]
 *
 * Row 2:
 *   j=0: dp[0] = dp[0] + 4 = 2 + 4 = 6
 *   j=1: dp[1] = 2 + min(dp[1]=7, dp[0]=6) = 2 + 6 = 8
 *   j=2: dp[2] = 1 + min(dp[2]=6, dp[1]=8) = 1 + 6 = 7
 *   dp = [6, 8, 7]
 *
 * Final Result: dp[2] = 7 (Path: 1 -> 3 -> 1 -> 1 -> 1 = 7)
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(m * n)
 * - Space Complexity: O(n) using a single 1D array.
 */
public class P23_MinimumPathSum {

    public static int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dp = new int[n];
        dp[0] = grid[0][0];

        // Initialize row 0 (can only move right)
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + grid[0][j];
        }

        // Process remaining rows
        for (int i = 1; i < m; i++) {
            dp[0] += grid[i][0]; // First column (can only move down)

            for (int j = 1; j < n; j++) {
                // Min of coming from top (dp[j]) or left (dp[j - 1])
                dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1]);
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        int[][] grid1 = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        System.out.println("P23 Min Path Sum: " + minPathSum(grid1)); // Expected: 7

        int[][] grid2 = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("P23 Min Path Sum: " + minPathSum(grid2)); // Expected: 12 (1 -> 2 -> 3 -> 6)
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

## 24. DUNGEON GAME (LeetCode 174)

**Class:** `P24_DungeonGame`
**Source:** [`P24_DungeonGame.java`](P24_DungeonGame.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[24 / 30] - DUNGEON GAME (LeetCode 174)

1. PROBLEM STATEMENT:
A knight starts at the top-left (0, 0) and must rescue the princess at the
bottom-right corner (m - 1, n - 1). The knight moves only RIGHT or DOWN.
Each room has an integer value:
  - Negative numbers represent demons (drain HP).
  - Positive numbers represent magic orbs (restore HP).
  - 0 is an empty room.

Constraint: If the knight's health points (HP) drop to 0 or below at ANY moment,
the knight dies immediately.
Return the KNIGHT'S MINIMUM INITIAL HP required to rescue the princess.


2. WHY FORWARD DP FAILS ("THE BACKWARDS AHA! MOMENT"):
If we start from top-left (0, 0) moving forward:
  Two competing factors fight each other:
    1. Current health accumulated so far.
    2. Minimum drop experienced along the way.
  A path with higher health now might hit a fatal drop later.
  This violates the "Optimal Substructure" property needed for forward DP!

The Fix: WORK BACKWARDS from Princess (m - 1, n - 1) to Knight (0, 0)!
  State: dp[i][j] = MINIMUM HP the knight needs BEFORE ENTERING room (i, j)
                    in order to successfully survive to the end.

Recurrence:
  From (i, j), the knight exits by stepping either RIGHT (i, j + 1) or DOWN (i + 1, j).
  The knight needs:
    minHPUponExit = Math.min(dp[i + 1][j], dp[i][j + 1])

  Before entering room (i, j):
    neededHP = minHPUponExit - dungeon[i][j]
    dp[i][j] = Math.max(1, neededHP)
    *(If room gives huge positive health, neededHP might be <= 0, but the knight
      must have at least 1 HP to stay alive upon entering).*


3. DRY RUN TRACE:
dungeon = [
  [-2,  -3,   3],
  [-5, -10,   1],
  [10,  30,  -5]
]

Destination cell (2, 2) has -5:
  Upon exiting, princess is rescued (needed HP after = 1).
  needed HP before entering: 1 - (-5) = 6. -> dp[2][2] = 6

Cell (2, 1) has 30:
  Can only go right to (2, 2) which needs 6.
  needed: 6 - 30 = -24 -> clamped to 1. -> dp[2][1] = 1

Cell (2, 0) has 10:
  Can only go right to (2, 1) which needs 1.
  needed: 1 - 10 = -9 -> clamped to 1. -> dp[2][0] = 1

Working all the way back to (0, 0):
  dp[0][0] ends up as 7.
  (Knight starts with 7 HP -> loses 2 -> 5 HP -> steps right to -3 -> 2 HP
   -> steps right to +3 -> 5 HP -> steps down to +1 -> 6 HP -> rescues princess at -5 -> 1 HP left!).


4. COMPLEXITY:
- Time Complexity:  O(m * n)
- Space Complexity: O(n) using a single 1D array.

dp array of size n + 1 (padded with infinity for out-of-bounds guards)
Base case: to exit the princess's cell alive, knight needs at least 1 HP
Traverse backwards from bottom row to top row
Minimum HP needed upon exiting this cell (either going down or going right)
Minimum HP needed before entering this cell
Reset right sentinel for the next row above
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
dungeon = [
  [-2,  -3,   3],
  [-5, -10,   1],
  [10,  30,  -5]
]

Destination cell (2, 2) has -5:
  Upon exiting, princess is rescued (needed HP after = 1).
  needed HP before entering: 1 - (-5) = 6. -> dp[2][2] = 6

Cell (2, 1) has 30:
  Can only go right to (2, 2) which needs 6.
  needed: 6 - 30 = -24 -> clamped to 1. -> dp[2][1] = 1

Cell (2, 0) has 10:
  Can only go right to (2, 1) which needs 1.
  needed: 1 - 10 = -9 -> clamped to 1. -> dp[2][0] = 1

Working all the way back to (0, 0):
  dp[0][0] ends up as 7.
  (Knight starts with 7 HP -> loses 2 -> 5 HP -> steps right to -3 -> 2 HP
   -> steps right to +3 -> 5 HP -> steps down to +1 -> 6 HP -> rescues princess at -5 -> 1 HP left!).


4. COMPLEXITY:
- Time Complexity:  O(m * n)
- Space Complexity: O(n) using a single 1D array.

dp array of size n + 1 (padded with infinity for out-of-bounds guards)
Base case: to exit the princess's cell alive, knight needs at least 1 HP
Traverse backwards from bottom row to top row
Minimum HP needed upon exiting this cell (either going down or going right)
Minimum HP needed before entering this cell
Reset right sentinel for the next row above
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(m * n) |
| Space Complexity: O(n) using a single 1D array. |

### Exact solution code

<details>
<summary>Open `P24_DungeonGame.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [24 / 30] - DUNGEON GAME (LeetCode 174)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * A knight starts at the top-left (0, 0) and must rescue the princess at the
 * bottom-right corner (m - 1, n - 1). The knight moves only RIGHT or DOWN.
 * Each room has an integer value:
 *   - Negative numbers represent demons (drain HP).
 *   - Positive numbers represent magic orbs (restore HP).
 *   - 0 is an empty room.
 *
 * Constraint: If the knight's health points (HP) drop to 0 or below at ANY moment,
 * the knight dies immediately.
 * Return the KNIGHT'S MINIMUM INITIAL HP required to rescue the princess.
 *
 *
 * 2. WHY FORWARD DP FAILS ("THE BACKWARDS AHA! MOMENT"):
 * ----------------------------------------------------------------------------
 * If we start from top-left (0, 0) moving forward:
 *   Two competing factors fight each other:
 *     1. Current health accumulated so far.
 *     2. Minimum drop experienced along the way.
 *   A path with higher health now might hit a fatal drop later.
 *   This violates the "Optimal Substructure" property needed for forward DP!
 *
 * The Fix: WORK BACKWARDS from Princess (m - 1, n - 1) to Knight (0, 0)!
 *   State: dp[i][j] = MINIMUM HP the knight needs BEFORE ENTERING room (i, j)
 *                     in order to successfully survive to the end.
 *
 * Recurrence:
 *   From (i, j), the knight exits by stepping either RIGHT (i, j + 1) or DOWN (i + 1, j).
 *   The knight needs:
 *     minHPUponExit = Math.min(dp[i + 1][j], dp[i][j + 1])
 *
 *   Before entering room (i, j):
 *     neededHP = minHPUponExit - dungeon[i][j]
 *     dp[i][j] = Math.max(1, neededHP)
 *     *(If room gives huge positive health, neededHP might be <= 0, but the knight
 *       must have at least 1 HP to stay alive upon entering).*
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * dungeon = [
 *   [-2,  -3,   3],
 *   [-5, -10,   1],
 *   [10,  30,  -5]
 * ]
 *
 * Destination cell (2, 2) has -5:
 *   Upon exiting, princess is rescued (needed HP after = 1).
 *   needed HP before entering: 1 - (-5) = 6. -> dp[2][2] = 6
 *
 * Cell (2, 1) has 30:
 *   Can only go right to (2, 2) which needs 6.
 *   needed: 6 - 30 = -24 -> clamped to 1. -> dp[2][1] = 1
 *
 * Cell (2, 0) has 10:
 *   Can only go right to (2, 1) which needs 1.
 *   needed: 1 - 10 = -9 -> clamped to 1. -> dp[2][0] = 1
 *
 * Working all the way back to (0, 0):
 *   dp[0][0] ends up as 7.
 *   (Knight starts with 7 HP -> loses 2 -> 5 HP -> steps right to -3 -> 2 HP
 *    -> steps right to +3 -> 5 HP -> steps down to +1 -> 6 HP -> rescues princess at -5 -> 1 HP left!).
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(m * n)
 * - Space Complexity: O(n) using a single 1D array.
 */
public class P24_DungeonGame {

    public static int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;

        // dp array of size n + 1 (padded with infinity for out-of-bounds guards)
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        // Base case: to exit the princess's cell alive, knight needs at least 1 HP
        dp[n - 1] = 1;

        // Traverse backwards from bottom row to top row
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                // Minimum HP needed upon exiting this cell (either going down or going right)
                int minHPToExit = Math.min(dp[j], dp[j + 1]);

                // Minimum HP needed before entering this cell
                dp[j] = Math.max(1, minHPToExit - dungeon[i][j]);
            }
            // Reset right sentinel for the next row above
            dp[n] = Integer.MAX_VALUE;
        }

        return dp[0];
    }

    public static void main(String[] args) {
        int[][] dungeon = {
            {-2,  -3,   3},
            {-5, -10,   1},
            {10,  30,  -5}
        };
        System.out.println("P24 Minimum Initial HP: " + calculateMinimumHP(dungeon)); // Expected: 7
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

## 25. CHERRY PICKUP (LeetCode 741)

**Class:** `P25_CherryPickup`
**Source:** [`P25_CherryPickup.java`](P25_CherryPickup.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[25 / 30] - CHERRY PICKUP (LeetCode 741)

1. PROBLEM STATEMENT:
You are given an n x n grid representing a field of cherries, where:
  - 0 is an empty cell.
  - 1 is a cell with a cherry that can be collected.
  - -1 is a thorn that blocks movement.

Objective:
  1. Start at (0, 0) and reach (n - 1, n - 1) by moving only RIGHT and DOWN.
  2. Collect cherries along the way (picked cherries become 0).
  3. Return from (n - 1, n - 1) back to (0, 0) by moving only LEFT and UP.
  Find the MAXIMUM cherries collected. If no valid round trip exists, return 0.


2. THE SIMULTANEOUS WALKING "AHA!" MOMENT:
Why walking forward then backward fails:
  Greedily picking cherries on the way forward can starve the return trip.

The Equivalent Model:
  Walking from (n - 1, n - 1) back to (0, 0) is IDENTICAL to TWO PEOPLE
  STARTING AT (0, 0) TOGETHER and walking to (n - 1, n - 1) at the SAME PACE!

The Step Coordinate Invariant:
  Let both walkers take `step` moves in total:
  For Walker 1 at (r1, c1): r1 + c1 = step  =>  c1 = step - r1
  For Walker 2 at (r2, c2): r2 + c2 = step  =>  c2 = step - r2

  Because `c1` and `c2` are completely derived from `step`, our state only needs
  THREE dimensions: (step, r1, r2) rather than 4 dimensions!

Cherry Collection:
  If r1 == r2, both walkers are on the EXACT SAME CELL:
    add grid[r1][c1] ONCE (cannot double-count the same cherry).
  If r1 != r2:
    add grid[r1][c1] + grid[r2][c2].

Transitions:
  At each step, each walker can independently move RIGHT or DOWN (4 total transitions):
    1. Walker 1 Down, Walker 2 Down: (r1 - 1, r2 - 1)
    2. Walker 1 Down, Walker 2 Right: (r1 - 1, r2)
    3. Walker 1 Right, Walker 2 Down: (r1, r2 - 1)
    4. Walker 1 Right, Walker 2 Right: (r1, r2)


3. COMPLEXITY:
- Time Complexity:  O(n^3) - Total steps = 2n - 1; r1 and r2 take values from 0 to n - 1.
- Space Complexity: O(n^2) - Collapsing step dimension into rolling 2D DP.

dp[r1][r2] stores max cherries collected when Walker 1 is at r1 and Walker 2 is at r2
Base case: starting point
Total steps taken from 1 to 2n - 2
Valid row bounds for current step
Find max cherries from the 4 previous states at (step - 1)
Collect cherries: if at same cell, count once; otherwise count both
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
Concrete grid trace for grid1:

Grid:
  row 0: [ 0,  1, -1]
  row 1: [ 1,  0, -1]
  row 2: [ 1,  1,  1]

Two-walker state (both walkers move from the start at the same pace):
| step | walker 1 | walker 2 | cells collected this step | total |
|---:|---|---|---:|---:|
| 0 | (0,0) | (0,0) | 0, count once | 0 |
| 1 | (1,0) | (0,1) | 1 + 1 = 2 | 2 |
| 2 | (2,0) | (1,1) | 1 + 0 = 1 | 3 |
| 3 | (2,1) | (2,1) | same cell: count 1 once | 4 |
| 4 | (2,2) | (2,2) | same cell: count 1 once | 5 |

The final state is dp[2][2] = 5. The second grid contains blocked states, so every path is unreachable and the method returns 0.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 3. COMPLEXITY: |
| Time Complexity: O(n^3) - Total steps = 2n - 1; r1 and r2 take values from 0 to n - 1. |
| Space Complexity: O(n^2) - Collapsing step dimension into rolling 2D DP. |

### Exact solution code

<details>
<summary>Open `P25_CherryPickup.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [25 / 30] - CHERRY PICKUP (LeetCode 741)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are given an n x n grid representing a field of cherries, where:
 *   - 0 is an empty cell.
 *   - 1 is a cell with a cherry that can be collected.
 *   - -1 is a thorn that blocks movement.
 *
 * Objective:
 *   1. Start at (0, 0) and reach (n - 1, n - 1) by moving only RIGHT and DOWN.
 *   2. Collect cherries along the way (picked cherries become 0).
 *   3. Return from (n - 1, n - 1) back to (0, 0) by moving only LEFT and UP.
 *   Find the MAXIMUM cherries collected. If no valid round trip exists, return 0.
 *
 *
 * 2. THE SIMULTANEOUS WALKING "AHA!" MOMENT:
 * ----------------------------------------------------------------------------
 * Why walking forward then backward fails:
 *   Greedily picking cherries on the way forward can starve the return trip.
 *
 * The Equivalent Model:
 *   Walking from (n - 1, n - 1) back to (0, 0) is IDENTICAL to TWO PEOPLE
 *   STARTING AT (0, 0) TOGETHER and walking to (n - 1, n - 1) at the SAME PACE!
 *
 * The Step Coordinate Invariant:
 *   Let both walkers take `step` moves in total:
 *   For Walker 1 at (r1, c1): r1 + c1 = step  =>  c1 = step - r1
 *   For Walker 2 at (r2, c2): r2 + c2 = step  =>  c2 = step - r2
 *
 *   Because `c1` and `c2` are completely derived from `step`, our state only needs
 *   THREE dimensions: (step, r1, r2) rather than 4 dimensions!
 *
 * Cherry Collection:
 *   If r1 == r2, both walkers are on the EXACT SAME CELL:
 *     add grid[r1][c1] ONCE (cannot double-count the same cherry).
 *   If r1 != r2:
 *     add grid[r1][c1] + grid[r2][c2].
 *
 * Transitions:
 *   At each step, each walker can independently move RIGHT or DOWN (4 total transitions):
 *     1. Walker 1 Down, Walker 2 Down: (r1 - 1, r2 - 1)
 *     2. Walker 1 Down, Walker 2 Right: (r1 - 1, r2)
 *     3. Walker 1 Right, Walker 2 Down: (r1, r2 - 1)
 *     4. Walker 1 Right, Walker 2 Right: (r1, r2)
 *
 *
 * 3. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n^3) - Total steps = 2n - 1; r1 and r2 take values from 0 to n - 1.
 * - Space Complexity: O(n^2) - Collapsing step dimension into rolling 2D DP.
 */
public class P25_CherryPickup {

    public static int cherryPickup(int[][] grid) {
        int n = grid.length;
        int maxSteps = 2 * n - 2;

        // dp[r1][r2] stores max cherries collected when Walker 1 is at r1 and Walker 2 is at r2
        int[][] dp = new int[n][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Base case: starting point
        dp[0][0] = grid[0][0];

        // Total steps taken from 1 to 2n - 2
        for (int step = 1; step <= maxSteps; step++) {
            int[][] nextDp = new int[n][n];
            for (int[] row : nextDp) {
                Arrays.fill(row, -1);
            }

            // Valid row bounds for current step
            int minR = Math.max(0, step - (n - 1));
            int maxR = Math.min(n - 1, step);

            for (int r1 = minR; r1 <= maxR; r1++) {
                int c1 = step - r1;
                if (grid[r1][c1] == -1) continue; // Thorns block Walker 1

                for (int r2 = minR; r2 <= maxR; r2++) {
                    int c2 = step - r2;
                    if (grid[r2][c2] == -1) continue; // Thorns block Walker 2

                    // Find max cherries from the 4 previous states at (step - 1)
                    int maxPrev = -1;
                    for (int dr1 = 0; dr1 <= 1; dr1++) {
                        for (int dr2 = 0; dr2 <= 1; dr2++) {
                            int prevR1 = r1 - dr1;
                            int prevR2 = r2 - dr2;

                            if (prevR1 >= 0 && prevR2 >= 0 && dp[prevR1][prevR2] != -1) {
                                maxPrev = Math.max(maxPrev, dp[prevR1][prevR2]);
                            }
                        }
                    }

                    if (maxPrev == -1) continue; // Unreachable from previous step

                    // Collect cherries: if at same cell, count once; otherwise count both
                    int cherries = (r1 == r2) ? grid[r1][c1] : grid[r1][c1] + grid[r2][c2];
                    nextDp[r1][r2] = maxPrev + cherries;
                }
            }

            dp = nextDp;
        }

        return Math.max(0, dp[n - 1][n - 1]);
    }

    public static void main(String[] args) {
        int[][] grid1 = {
            {0,  1, -1},
            {1,  0, -1},
            {1,  1,  1}
        };
        System.out.println("P25 Cherry Pickup: " + cherryPickup(grid1)); // Expected: 5

        int[][] grid2 = {
            {1,  1, -1},
            {1, -1,  1},
            {-1, 1,  1}
        };
        System.out.println("P25 Blocked Grid:  " + cherryPickup(grid2)); // Expected: 0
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

## 26. MATRIX CHAIN MULTIPLICATION (Classic Benchmark / GeeksforGeeks)

**Class:** `P26_MatrixChainMultiplication`
**Source:** [`P26_MatrixChainMultiplication.java`](P26_MatrixChainMultiplication.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[26 / 30] - MATRIX CHAIN MULTIPLICATION (Classic Benchmark / GeeksforGeeks)

1. PROBLEM STATEMENT:
Given a sequence of matrices, find the most efficient way to multiply them
together. The problem is NOT actually to perform the multiplications, but merely
to decide the order of parenthesizations that MINIMIZES the total number of
scalar multiplications.

Input:
  An array `arr[]` where matrix `i` has dimension arr[i - 1] x arr[i].
  For N matrices, `arr[]` has length N + 1.

Example:
  arr = [10, 20, 30, 40, 30] represents 4 matrices:
  A1: 10x20,  A2: 20x30,  A3: 30x40,  A4: 40x30


2. RECURRENCE & INTERVAL PARTITION LOGIC:
State:
  dp[i][j] = minimum scalar multiplications needed to compute A[i]...A[j].

Base Case:
  dp[i][i] = 0 (a single matrix requires 0 scalar multiplications).

Partition Choice (Split at index k):
  To compute product A[i...j], we can place the final set of parentheses
  between matrix `k` and matrix `k + 1` for any k from i to j - 1:
    (A[i]...A[k]) * (A[k+1]...A[j])

  Cost of this parenthesization:
    cost = dp[i][k] + dp[k + 1][j] + (arr[i - 1] * arr[k] * arr[j])

Recurrence:
  dp[i][j] = min { dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j] }
             for all i <= k < j

Loop Ordering (Interval Length):
  We must compute smaller intervals first!
  Outer loop: length of chain `len` from 2 to N.
  Inner loop: start index `i` from 1 to N - len + 1, end index `j = i + len - 1`.


3. DRY RUN TRACE:
arr = [40, 20, 30, 10, 30] -> 4 matrices: A1(40x20), A2(20x30), A3(30x10), A4(10x30)

len = 2 (chains of 2 matrices):
  dp[1][2] = A1 * A2 = 40 * 20 * 30 = 24,000
  dp[2][3] = A2 * A3 = 20 * 30 * 10 = 6,000
  dp[3][4] = A3 * A4 = 30 * 10 * 30 = 9,000

len = 3 (chains of 3 matrices):
  dp[1][3]: min of:
    k=1: dp[1][1] + dp[2][3] + 40*20*10 = 0 + 6000 + 8000 = 14,000  (Winner!)
    k=2: dp[1][2] + dp[3][3] + 40*30*10 = 24000 + 0 + 12000 = 36,000
    -> dp[1][3] = 14,000

  dp[2][4]: min of:
    k=2: dp[2][2] + dp[3][4] + 20*30*30 = 0 + 9000 + 18000 = 27,000
    k=3: dp[2][3] + dp[4][4] + 20*10*30 = 6000 + 0 + 6000 = 12,000  (Winner!)
    -> dp[2][4] = 12,000

len = 4 (full chain A1...A4):
  dp[1][4]: min over k in {1, 2, 3}:
    k=1: dp[1][1] + dp[2][4] + 40*20*30 = 0 + 12000 + 24000 = 36,000
    k=2: dp[1][2] + dp[3][4] + 40*30*30 = 24000 + 9000 + 36000 = 69,000
    k=3: dp[1][3] + dp[4][4] + 40*10*30 = 14000 + 0 + 12000 = 26,000  (Winner!)

Result: dp[1][4] = 26,000


4. COMPLEXITY:
- Time Complexity:  O(N^3) - Three nested loops (chain length, starting index, partition k).
- Space Complexity: O(N^2) - 2D DP table.

Base case: chains of length 1 have cost 0 (already 0 by default)
len is chain length (from 2 up to n matrices)
Try every possible split point k
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
arr = [40, 20, 30, 10, 30] -> 4 matrices: A1(40x20), A2(20x30), A3(30x10), A4(10x30)

len = 2 (chains of 2 matrices):
  dp[1][2] = A1 * A2 = 40 * 20 * 30 = 24,000
  dp[2][3] = A2 * A3 = 20 * 30 * 10 = 6,000
  dp[3][4] = A3 * A4 = 30 * 10 * 30 = 9,000

len = 3 (chains of 3 matrices):
  dp[1][3]: min of:
    k=1: dp[1][1] + dp[2][3] + 40*20*10 = 0 + 6000 + 8000 = 14,000  (Winner!)
    k=2: dp[1][2] + dp[3][3] + 40*30*10 = 24000 + 0 + 12000 = 36,000
    -> dp[1][3] = 14,000

  dp[2][4]: min of:
    k=2: dp[2][2] + dp[3][4] + 20*30*30 = 0 + 9000 + 18000 = 27,000
    k=3: dp[2][3] + dp[4][4] + 20*10*30 = 6000 + 0 + 6000 = 12,000  (Winner!)
    -> dp[2][4] = 12,000

len = 4 (full chain A1...A4):
  dp[1][4]: min over k in {1, 2, 3}:
    k=1: dp[1][1] + dp[2][4] + 40*20*30 = 0 + 12000 + 24000 = 36,000
    k=2: dp[1][2] + dp[3][4] + 40*30*30 = 24000 + 9000 + 36000 = 69,000
    k=3: dp[1][3] + dp[4][4] + 40*10*30 = 14000 + 0 + 12000 = 26,000  (Winner!)

Result: dp[1][4] = 26,000


4. COMPLEXITY:
- Time Complexity:  O(N^3) - Three nested loops (chain length, starting index, partition k).
- Space Complexity: O(N^2) - 2D DP table.

Base case: chains of length 1 have cost 0 (already 0 by default)
len is chain length (from 2 up to n matrices)
Try every possible split point k
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(N^3) - Three nested loops (chain length, starting index, partition k). |
| Space Complexity: O(N^2) - 2D DP table. |

### Exact solution code

<details>
<summary>Open `P26_MatrixChainMultiplication.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [26 / 30] - MATRIX CHAIN MULTIPLICATION (Classic Benchmark / GeeksforGeeks)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given a sequence of matrices, find the most efficient way to multiply them
 * together. The problem is NOT actually to perform the multiplications, but merely
 * to decide the order of parenthesizations that MINIMIZES the total number of
 * scalar multiplications.
 *
 * Input:
 *   An array `arr[]` where matrix `i` has dimension arr[i - 1] x arr[i].
 *   For N matrices, `arr[]` has length N + 1.
 *
 * Example:
 *   arr = [10, 20, 30, 40, 30] represents 4 matrices:
 *   A1: 10x20,  A2: 20x30,  A3: 30x40,  A4: 40x30
 *
 *
 * 2. RECURRENCE & INTERVAL PARTITION LOGIC:
 * ----------------------------------------------------------------------------
 * State:
 *   dp[i][j] = minimum scalar multiplications needed to compute A[i]...A[j].
 *
 * Base Case:
 *   dp[i][i] = 0 (a single matrix requires 0 scalar multiplications).
 *
 * Partition Choice (Split at index k):
 *   To compute product A[i...j], we can place the final set of parentheses
 *   between matrix `k` and matrix `k + 1` for any k from i to j - 1:
 *     (A[i]...A[k]) * (A[k+1]...A[j])
 *
 *   Cost of this parenthesization:
 *     cost = dp[i][k] + dp[k + 1][j] + (arr[i - 1] * arr[k] * arr[j])
 *
 * Recurrence:
 *   dp[i][j] = min { dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j] }
 *              for all i <= k < j
 *
 * Loop Ordering (Interval Length):
 *   We must compute smaller intervals first!
 *   Outer loop: length of chain `len` from 2 to N.
 *   Inner loop: start index `i` from 1 to N - len + 1, end index `j = i + len - 1`.
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * arr = [40, 20, 30, 10, 30] -> 4 matrices: A1(40x20), A2(20x30), A3(30x10), A4(10x30)
 *
 * len = 2 (chains of 2 matrices):
 *   dp[1][2] = A1 * A2 = 40 * 20 * 30 = 24,000
 *   dp[2][3] = A2 * A3 = 20 * 30 * 10 = 6,000
 *   dp[3][4] = A3 * A4 = 30 * 10 * 30 = 9,000
 *
 * len = 3 (chains of 3 matrices):
 *   dp[1][3]: min of:
 *     k=1: dp[1][1] + dp[2][3] + 40*20*10 = 0 + 6000 + 8000 = 14,000  (Winner!)
 *     k=2: dp[1][2] + dp[3][3] + 40*30*10 = 24000 + 0 + 12000 = 36,000
 *     -> dp[1][3] = 14,000
 *
 *   dp[2][4]: min of:
 *     k=2: dp[2][2] + dp[3][4] + 20*30*30 = 0 + 9000 + 18000 = 27,000
 *     k=3: dp[2][3] + dp[4][4] + 20*10*30 = 6000 + 0 + 6000 = 12,000  (Winner!)
 *     -> dp[2][4] = 12,000
 *
 * len = 4 (full chain A1...A4):
 *   dp[1][4]: min over k in {1, 2, 3}:
 *     k=1: dp[1][1] + dp[2][4] + 40*20*30 = 0 + 12000 + 24000 = 36,000
 *     k=2: dp[1][2] + dp[3][4] + 40*30*30 = 24000 + 9000 + 36000 = 69,000
 *     k=3: dp[1][3] + dp[4][4] + 40*10*30 = 14000 + 0 + 12000 = 26,000  (Winner!)
 *
 * Result: dp[1][4] = 26,000
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N^3) - Three nested loops (chain length, starting index, partition k).
 * - Space Complexity: O(N^2) - 2D DP table.
 */
public class P26_MatrixChainMultiplication {

    public static int matrixMultiplication(int[] arr) {
        int n = arr.length - 1; // Number of matrices
        int[][] dp = new int[n + 1][n + 1];

        // Base case: chains of length 1 have cost 0 (already 0 by default)

        // len is chain length (from 2 up to n matrices)
        for (int len = 2; len <= n; len++) {
            for (int i = 1; i <= n - len + 1; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                // Try every possible split point k
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + (arr[i - 1] * arr[k] * arr[j]);
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][n];
    }

    public static void main(String[] args) {
        int[] arr1 = {40, 20, 30, 10, 30};
        System.out.println("P26 Min Multiplications: " + matrixMultiplication(arr1)); // Expected: 26000

        int[] arr2 = {10, 20, 30, 40, 30};
        System.out.println("P26 Min Multiplications: " + matrixMultiplication(arr2)); // Expected: 30000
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

## 27. PALINDROME PARTITIONING II (LeetCode 132)

**Class:** `P27_PalindromePartitioningII`
**Source:** [`P27_PalindromePartitioningII.java`](P27_PalindromePartitioningII.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[27 / 30] - PALINDROME PARTITIONING II (LeetCode 132)

1. PROBLEM STATEMENT:
Given a string `s`, partition `s` such that every substring of the partition
is a palindrome.
Return the MINIMUM CUTS needed for a palindrome partitioning of `s`.

Example:
  s = "aab" -> Can be partitioned as ["aa", "b"] with 1 cut. Output: 1.


2. RECURRENCE & PRECOMPUTATION STRATEGY:
Step 1: Precompute Palindrome Table in O(N^2)
  Let isPal[i][j] = true if substring s[i...j] is a palindrome.
  isPal[i][j] is true if:
    (s.charAt(i) == s.charAt(j)) AND (j - i <= 2 || isPal[i + 1][j - 1])

Step 2: 1D Minimum Cuts DP
  Let dp[i] = minimum cuts needed for prefix s[0...i].

  Transition:
    If s[0...i] is already a palindrome:
      dp[i] = 0 (No cuts needed!)
    Otherwise, try all possible cut points `j` (1 <= j <= i):
      If s[j...i] is a palindrome, we can cut right before `j`:
      dp[i] = min(dp[i], 1 + dp[j - 1])


3. DRY RUN TRACE:
s = "aab"

Step 1: Palindromes
  "a" (0..0) = T, "aa" (0..1) = T, "aab" (0..2) = F
  "a" (1..1) = T, "ab" (1..2) = F
  "b" (2..2) = T

Step 2: 1D Cuts DP
  i = 0 ("a"):
    isPal[0][0] is true -> dp[0] = 0

  i = 1 ("aa"):
    isPal[0][1] is true -> dp[1] = 0

  i = 2 ("aab"):
    isPal[0][2] is false.
    j = 1: s[1..2] = "ab" (not pal)
    j = 2: s[2..2] = "b" (is pal) -> 1 + dp[1] = 1 + 0 = 1
    dp[2] = 1

Result: dp[2] = 1 cut


4. COMPLEXITY:
- Time Complexity:  O(N^2) - O(N^2) palindrome matrix + O(N^2) 1D transitions.
- Space Complexity: O(N^2) - Boolean table for palindrome checks.

Step 1: Precompute isPal table
Step 2: Compute min cuts for each prefix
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
3. DRY RUN TRACE:
s = "aab"

Step 1: Palindromes
  "a" (0..0) = T, "aa" (0..1) = T, "aab" (0..2) = F
  "a" (1..1) = T, "ab" (1..2) = F
  "b" (2..2) = T

Step 2: 1D Cuts DP
  i = 0 ("a"):
    isPal[0][0] is true -> dp[0] = 0

  i = 1 ("aa"):
    isPal[0][1] is true -> dp[1] = 0

  i = 2 ("aab"):
    isPal[0][2] is false.
    j = 1: s[1..2] = "ab" (not pal)
    j = 2: s[2..2] = "b" (is pal) -> 1 + dp[1] = 1 + 0 = 1
    dp[2] = 1

Result: dp[2] = 1 cut


4. COMPLEXITY:
- Time Complexity:  O(N^2) - O(N^2) palindrome matrix + O(N^2) 1D transitions.
- Space Complexity: O(N^2) - Boolean table for palindrome checks.

Step 1: Precompute isPal table
Step 2: Compute min cuts for each prefix
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(N^2) - O(N^2) palindrome matrix + O(N^2) 1D transitions. |
| Space Complexity: O(N^2) - Boolean table for palindrome checks. |

### Exact solution code

<details>
<summary>Open `P27_PalindromePartitioningII.java`</summary>

```java
package DSA.DP;

import java.util.Arrays;

/**
 * ============================================================================
 * [27 / 30] - PALINDROME PARTITIONING II (LeetCode 132)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given a string `s`, partition `s` such that every substring of the partition
 * is a palindrome.
 * Return the MINIMUM CUTS needed for a palindrome partitioning of `s`.
 *
 * Example:
 *   s = "aab" -> Can be partitioned as ["aa", "b"] with 1 cut. Output: 1.
 *
 *
 * 2. RECURRENCE & PRECOMPUTATION STRATEGY:
 * ----------------------------------------------------------------------------
 * Step 1: Precompute Palindrome Table in O(N^2)
 *   Let isPal[i][j] = true if substring s[i...j] is a palindrome.
 *   isPal[i][j] is true if:
 *     (s.charAt(i) == s.charAt(j)) AND (j - i <= 2 || isPal[i + 1][j - 1])
 *
 * Step 2: 1D Minimum Cuts DP
 *   Let dp[i] = minimum cuts needed for prefix s[0...i].
 *
 *   Transition:
 *     If s[0...i] is already a palindrome:
 *       dp[i] = 0 (No cuts needed!)
 *     Otherwise, try all possible cut points `j` (1 <= j <= i):
 *       If s[j...i] is a palindrome, we can cut right before `j`:
 *       dp[i] = min(dp[i], 1 + dp[j - 1])
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * s = "aab"
 *
 * Step 1: Palindromes
 *   "a" (0..0) = T, "aa" (0..1) = T, "aab" (0..2) = F
 *   "a" (1..1) = T, "ab" (1..2) = F
 *   "b" (2..2) = T
 *
 * Step 2: 1D Cuts DP
 *   i = 0 ("a"):
 *     isPal[0][0] is true -> dp[0] = 0
 *
 *   i = 1 ("aa"):
 *     isPal[0][1] is true -> dp[1] = 0
 *
 *   i = 2 ("aab"):
 *     isPal[0][2] is false.
 *     j = 1: s[1..2] = "ab" (not pal)
 *     j = 2: s[2..2] = "b" (is pal) -> 1 + dp[1] = 1 + 0 = 1
 *     dp[2] = 1
 *
 * Result: dp[2] = 1 cut
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N^2) - O(N^2) palindrome matrix + O(N^2) 1D transitions.
 * - Space Complexity: O(N^2) - Boolean table for palindrome checks.
 */
public class P27_PalindromePartitioningII {

    public static int minCut(String s) {
        int n = s.length();
        if (n <= 1) return 0;

        // Step 1: Precompute isPal table
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || isPal[i + 1][j - 1])) {
                    isPal[i][j] = true;
                }
            }
        }

        // Step 2: Compute min cuts for each prefix
        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            if (isPal[0][i]) {
                dp[i] = 0; // Entire prefix is a palindrome
            } else {
                dp[i] = i; // Max cuts is cutting every single character (i cuts)
                for (int j = 1; j <= i; j++) {
                    if (isPal[j][i]) {
                        dp[i] = Math.min(dp[i], 1 + dp[j - 1]);
                    }
                }
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println("P27 Min Cuts 'aab':   " + minCut("aab"));   // Expected: 1 (["aa", "b"])
        System.out.println("P27 Min Cuts 'a':     " + minCut("a"));     // Expected: 0
        System.out.println("P27 Min Cuts 'ababb': " + minCut("ababb")); // Expected: 1 (["aba", "bb"])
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

## 28. BURST BALLOONS (LeetCode 312)

**Class:** `P28_BurstBalloons`
**Source:** [`P28_BurstBalloons.java`](P28_BurstBalloons.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[28 / 30] - BURST BALLOONS (LeetCode 312)

1. PROBLEM STATEMENT:
You are given n balloons, indexed from 0 to n - 1. Each balloon is painted with
a number represented by an array `nums`.
You are asked to burst all the balloons.
If you burst balloon `i`, you will get:
  nums[i - 1] * nums[i] * nums[i + 1] coins.
If i - 1 or i + 1 goes out of bounds, treat the boundary value as 1.
Return the MAXIMUM coins you can collect by bursting the balloons wisely.


2. THE "REVERSE THINKING" AHA! MOMENT:
Why Forward Thinking Fails:
  If you burst a balloon first, its adjacent neighbors merge together!
  This introduces dynamic dependencies across subproblems, destroying optimal substructure.

The Fix (Think of which balloon is burst LAST in an interval):
  Instead of asking "Which balloon do I burst first?", ask:
  "Which balloon `k` in interval [i...j] do I burst LAST?"

  If balloon `k` is the LAST balloon burst in interval [i...j]:
  - All other balloons in [i...j] have ALREADY been burst.
  - Therefore, the remaining adjacent neighbors of `k` are strictly the
    boundaries: `padded[i - 1]` and `padded[j + 1]`!
  - The subproblems [i ... k - 1] and [k + 1 ... j] are completely independent!

Recurrence:
  dp[i][j] = max over all k in [i...j]:
    dp[i][k - 1] + dp[k + 1][j] + (padded[i - 1] * padded[k] * padded[j + 1])


3. DRY RUN TRACE:
nums = [3, 1, 5, 8]
Padded array: [1, 3, 1, 5, 8, 1]  (length = 6, valid indices 1 to 4)

len = 1 (Single balloon burst last):
  dp[1][1] = 1 * 3 * 1 = 3
  dp[2][2] = 3 * 1 * 5 = 15
  dp[3][3] = 1 * 5 * 8 = 40
  dp[4][4] = 5 * 8 * 1 = 40

Expanding lengths up to len = 4...
Optimal order: burst 1 first, then 5, then 3, then 8 last:
  Coins = (3*1*5) + (3*5*8) + (1*3*8) + (1*8*1) = 15 + 120 + 24 + 8 = 167


4. COMPLEXITY:
- Time Complexity:  O(N^3) - All intervals [i...j] with split k.
- Space Complexity: O(N^2) - 2D DP array.

Create padded array with 1 at both boundaries
dp[i][j] = max coins from bursting balloons within index range [i...j]
len is the length of the window of balloons
Pick balloon k to burst LAST in the range [i...j]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "REVERSE THINKING"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15
value : R E V E R S E _ T H I N K I N G
```

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
nums = [3, 1, 5, 8]
Padded array: [1, 3, 1, 5, 8, 1]  (length = 6, valid indices 1 to 4)

len = 1 (Single balloon burst last):
  dp[1][1] = 1 * 3 * 1 = 3
  dp[2][2] = 3 * 1 * 5 = 15
  dp[3][3] = 1 * 5 * 8 = 40
  dp[4][4] = 5 * 8 * 1 = 40

Expanding lengths up to len = 4...
Optimal order: burst 1 first, then 5, then 3, then 8 last:
  Coins = (3*1*5) + (3*5*8) + (1*3*8) + (1*8*1) = 15 + 120 + 24 + 8 = 167


4. COMPLEXITY:
- Time Complexity:  O(N^3) - All intervals [i...j] with split k.
- Space Complexity: O(N^2) - 2D DP array.

Create padded array with 1 at both boundaries
dp[i][j] = max coins from bursting balloons within index range [i...j]
len is the length of the window of balloons
Pick balloon k to burst LAST in the range [i...j]
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(N^3) - All intervals [i...j] with split k. |
| Space Complexity: O(N^2) - 2D DP array. |

### Exact solution code

<details>
<summary>Open `P28_BurstBalloons.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [28 / 30] - BURST BALLOONS (LeetCode 312)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * You are given n balloons, indexed from 0 to n - 1. Each balloon is painted with
 * a number represented by an array `nums`.
 * You are asked to burst all the balloons.
 * If you burst balloon `i`, you will get:
 *   nums[i - 1] * nums[i] * nums[i + 1] coins.
 * If i - 1 or i + 1 goes out of bounds, treat the boundary value as 1.
 * Return the MAXIMUM coins you can collect by bursting the balloons wisely.
 *
 *
 * 2. THE "REVERSE THINKING" AHA! MOMENT:
 * ----------------------------------------------------------------------------
 * Why Forward Thinking Fails:
 *   If you burst a balloon first, its adjacent neighbors merge together!
 *   This introduces dynamic dependencies across subproblems, destroying optimal substructure.
 *
 * The Fix (Think of which balloon is burst LAST in an interval):
 *   Instead of asking "Which balloon do I burst first?", ask:
 *   "Which balloon `k` in interval [i...j] do I burst LAST?"
 *
 *   If balloon `k` is the LAST balloon burst in interval [i...j]:
 *   - All other balloons in [i...j] have ALREADY been burst.
 *   - Therefore, the remaining adjacent neighbors of `k` are strictly the
 *     boundaries: `padded[i - 1]` and `padded[j + 1]`!
 *   - The subproblems [i ... k - 1] and [k + 1 ... j] are completely independent!
 *
 * Recurrence:
 *   dp[i][j] = max over all k in [i...j]:
 *     dp[i][k - 1] + dp[k + 1][j] + (padded[i - 1] * padded[k] * padded[j + 1])
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * nums = [3, 1, 5, 8]
 * Padded array: [1, 3, 1, 5, 8, 1]  (length = 6, valid indices 1 to 4)
 *
 * len = 1 (Single balloon burst last):
 *   dp[1][1] = 1 * 3 * 1 = 3
 *   dp[2][2] = 3 * 1 * 5 = 15
 *   dp[3][3] = 1 * 5 * 8 = 40
 *   dp[4][4] = 5 * 8 * 1 = 40
 *
 * Expanding lengths up to len = 4...
 * Optimal order: burst 1 first, then 5, then 3, then 8 last:
 *   Coins = (3*1*5) + (3*5*8) + (1*3*8) + (1*8*1) = 15 + 120 + 24 + 8 = 167
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N^3) - All intervals [i...j] with split k.
 * - Space Complexity: O(N^2) - 2D DP array.
 */
public class P28_BurstBalloons {

    public static int maxCoins(int[] nums) {
        int n = nums.length;

        // Create padded array with 1 at both boundaries
        int[] padded = new int[n + 2];
        padded[0] = 1;
        padded[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            padded[i + 1] = nums[i];
        }

        // dp[i][j] = max coins from bursting balloons within index range [i...j]
        int[][] dp = new int[n + 2][n + 2];

        // len is the length of the window of balloons
        for (int len = 1; len <= n; len++) {
            for (int i = 1; i <= n - len + 1; i++) {
                int j = i + len - 1;

                // Pick balloon k to burst LAST in the range [i...j]
                for (int k = i; k <= j; k++) {
                    int coins = dp[i][k - 1] + dp[k + 1][j]
                              + (padded[i - 1] * padded[k] * padded[j + 1]);
                    dp[i][j] = Math.max(dp[i][j], coins);
                }
            }
        }

        return dp[1][n];
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 1, 5, 8};
        System.out.println("P28 Burst Balloons [3, 1, 5, 8]: " + maxCoins(nums1)); // Expected: 167

        int[] nums2 = {1, 5};
        System.out.println("P28 Burst Balloons [1, 5]:       " + maxCoins(nums2)); // Expected: 10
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

## 29. SAM AND SUB-STRINGS (HackerRank Benchmark DP)

**Class:** `P29_SamAndSubstrings`
**Source:** [`P29_SamAndSubstrings.java`](P29_SamAndSubstrings.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[29 / 30] - SAM AND SUB-STRINGS (HackerRank Benchmark DP)

1. PROBLEM STATEMENT:
Samantha and Sam are playing a numbers game. Given an integer as a string `s`,
find the sum of all substrings of `s` when interpreted as integers.
Because the sum can be huge, return the result modulo 10^9 + 7.

Example:
  s = "123"
  Substrings: "1", "2", "3", "12", "23", "123"
  Sum = 1 + 2 + 3 + 12 + 23 + 123 = 164.


2. RECURRENCE & DIGIT SHIFT LOGIC:
Let `endingSum` be the sum of all substrings ending strictly at index `i`.

When moving from index (i - 1) to index (i) with digit `d`:
  1. Every substring that ended at index (i - 1) gets extended by appending `d`.
     In place value, appending `d` shifts the previous number by 10 and adds `d`.
     Contribution = endingSum * 10.

  2. The digit `d` is added to all (i + 1) substrings ending at index `i`:
     (e.g., at i=2: "123", "23", and "3" all get digit 3 in their ones place).
     Contribution = d * (i + 1).

Transition:
  endingSum_curr = (endingSum_prev * 10 + digit * (i + 1)) % MOD
  totalSum = (totalSum + endingSum_curr) % MOD

Space Optimization:
  Only ONE scalar variable is needed for `endingSum`. Space is O(1)!


3. DRY RUN TRACE:
s = "123", MOD = 10^9 + 7

i = 0, digit = 1:
  endingSum = (0 * 10 + 1 * (0 + 1)) = 1  (Substrings: "1")
  totalSum = 0 + 1 = 1

i = 1, digit = 2:
  endingSum = (1 * 10 + 2 * (1 + 1)) = 10 + 4 = 14  (Substrings: "12" + "2" = 14)
  totalSum = 1 + 14 = 15

i = 2, digit = 3:
  endingSum = (14 * 10 + 3 * (2 + 1)) = 140 + 9 = 149  (Substrings: "123" + "23" + "3" = 149)
  totalSum = 15 + 149 = 164

Result: 164


4. COMPLEXITY:
- Time Complexity:  O(N) - Single linear pass over string of length N.
- Space Complexity: O(1) - Constant variables.

Shift all previous substrings ending at (i-1) by x10, plus digit * count
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "123"

index : 0 1 2
value : 1 2 3
```

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
s = "123", MOD = 10^9 + 7

i = 0, digit = 1:
  endingSum = (0 * 10 + 1 * (0 + 1)) = 1  (Substrings: "1")
  totalSum = 0 + 1 = 1

i = 1, digit = 2:
  endingSum = (1 * 10 + 2 * (1 + 1)) = 10 + 4 = 14  (Substrings: "12" + "2" = 14)
  totalSum = 1 + 14 = 15

i = 2, digit = 3:
  endingSum = (14 * 10 + 3 * (2 + 1)) = 140 + 9 = 149  (Substrings: "123" + "23" + "3" = 149)
  totalSum = 15 + 149 = 164

Result: 164


4. COMPLEXITY:
- Time Complexity:  O(N) - Single linear pass over string of length N.
- Space Complexity: O(1) - Constant variables.

Shift all previous substrings ending at (i-1) by x10, plus digit * count
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(N) - Single linear pass over string of length N. |
| Space Complexity: O(1) - Constant variables. |

### Exact solution code

<details>
<summary>Open `P29_SamAndSubstrings.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [29 / 30] - SAM AND SUB-STRINGS (HackerRank Benchmark DP)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Samantha and Sam are playing a numbers game. Given an integer as a string `s`,
 * find the sum of all substrings of `s` when interpreted as integers.
 * Because the sum can be huge, return the result modulo 10^9 + 7.
 *
 * Example:
 *   s = "123"
 *   Substrings: "1", "2", "3", "12", "23", "123"
 *   Sum = 1 + 2 + 3 + 12 + 23 + 123 = 164.
 *
 *
 * 2. RECURRENCE & DIGIT SHIFT LOGIC:
 * ----------------------------------------------------------------------------
 * Let `endingSum` be the sum of all substrings ending strictly at index `i`.
 *
 * When moving from index (i - 1) to index (i) with digit `d`:
 *   1. Every substring that ended at index (i - 1) gets extended by appending `d`.
 *      In place value, appending `d` shifts the previous number by 10 and adds `d`.
 *      Contribution = endingSum * 10.
 *
 *   2. The digit `d` is added to all (i + 1) substrings ending at index `i`:
 *      (e.g., at i=2: "123", "23", and "3" all get digit 3 in their ones place).
 *      Contribution = d * (i + 1).
 *
 * Transition:
 *   endingSum_curr = (endingSum_prev * 10 + digit * (i + 1)) % MOD
 *   totalSum = (totalSum + endingSum_curr) % MOD
 *
 * Space Optimization:
 *   Only ONE scalar variable is needed for `endingSum`. Space is O(1)!
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * s = "123", MOD = 10^9 + 7
 *
 * i = 0, digit = 1:
 *   endingSum = (0 * 10 + 1 * (0 + 1)) = 1  (Substrings: "1")
 *   totalSum = 0 + 1 = 1
 *
 * i = 1, digit = 2:
 *   endingSum = (1 * 10 + 2 * (1 + 1)) = 10 + 4 = 14  (Substrings: "12" + "2" = 14)
 *   totalSum = 1 + 14 = 15
 *
 * i = 2, digit = 3:
 *   endingSum = (14 * 10 + 3 * (2 + 1)) = 140 + 9 = 149  (Substrings: "123" + "23" + "3" = 149)
 *   totalSum = 15 + 149 = 164
 *
 * Result: 164
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N) - Single linear pass over string of length N.
 * - Space Complexity: O(1) - Constant variables.
 */
public class P29_SamAndSubstrings {

    public static int substrings(String s) {
        long MOD = 1_000_000_007L;
        long totalSum = 0;
        long endingSum = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';

            // Shift all previous substrings ending at (i-1) by x10, plus digit * count
            endingSum = (endingSum * 10 + (long) digit * (i + 1)) % MOD;
            totalSum = (totalSum + endingSum) % MOD;
        }

        return (int) totalSum;
    }

    public static void main(String[] args) {
        System.out.println("P29 Sam & Substrings '16':  " + substrings("16"));  // Expected: 23 (1 + 6 + 16)
        System.out.println("P29 Sam & Substrings '123': " + substrings("123")); // Expected: 164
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

## 30. CONSTRUCT THE ARRAY (HackerRank Hard DP Problem)

**Class:** `P30_ConstructTheArray`
**Source:** [`P30_ConstructTheArray.java`](P30_ConstructTheArray.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[30 / 30] - CONSTRUCT THE ARRAY (HackerRank Hard DP Problem)

1. PROBLEM STATEMENT:
Your goal is to find the number of ways to construct an array of length `n` such that:
  1. 1 <= array[i] <= k for all 0 <= i < n
  2. array[i] != array[i - 1] for all adjacent elements
  3. array[0] == 1
  4. array[n - 1] == x
Return the answer modulo 10^9 + 7.

Constraints:
  3 <= n <= 10^5, 2 <= k <= 10^5, 1 <= x <= k


2. SYMMETRY & DUAL-STATE DP:
Notice that any number other than 1 is symmetric!
At each index `i`, we only care whether the element placed is `1` or `NOT 1`:

State 0: `same` = number of valid prefixes ending at `1` at index `i`.
State 1: `diff` = number of valid prefixes ending at a specific number `v != 1` at index `i`.

Transition from index (i - 1) to (i):
  To place `1` at index `i`:
    The previous element CANNOT be 1. It must be one of the (k - 1) other numbers.
    nextSame = ((k - 1) * diff) % MOD

  To place a specific number `v != 1` at index `i`:
    The previous element could be `1` (1 choice: same),
    OR the previous element could be any other non-1 number EXCEPT `v` ((k - 2) choices: (k - 2) * diff).
    nextDiff = (same + (k - 2) * diff) % MOD

Base Case (i = 0):
  Array starts with 1:
  same = 1
  diff = 0

Final Result:
  If x == 1: return same
  If x != 1: return diff


3. DRY RUN TRACE:
n = 4, k = 3, x = 2
Start (i = 0): same = 1, diff = 0

i = 1:
  nextSame = (3 - 1) * 0 = 0
  nextDiff = 1 + (3 - 2) * 0 = 1
  same = 0, diff = 1

i = 2:
  nextSame = 2 * 1 = 2
  nextDiff = 0 + 1 * 1 = 1
  same = 2, diff = 1

i = 3 (Target length n = 4):
  nextSame = 2 * 1 = 2
  nextDiff = 2 + 1 * 1 = 3
  same = 2, diff = 3

Since x = 2 (which is != 1), answer is `diff` = 3.
(Valid arrays: [1, 2, 1, 2], [1, 2, 3, 2], [1, 3, 1, 2] -> Exactly 3 ways).


4. COMPLEXITY:
- Time Complexity:  O(n) - Single loop up to n.
- Space Complexity: O(1) - Two rolling state variables.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
3. DRY RUN TRACE:
n = 4, k = 3, x = 2
Start (i = 0): same = 1, diff = 0

i = 1:
  nextSame = (3 - 1) * 0 = 0
  nextDiff = 1 + (3 - 2) * 0 = 1
  same = 0, diff = 1

i = 2:
  nextSame = 2 * 1 = 2
  nextDiff = 0 + 1 * 1 = 1
  same = 2, diff = 1

i = 3 (Target length n = 4):
  nextSame = 2 * 1 = 2
  nextDiff = 2 + 1 * 1 = 3
  same = 2, diff = 3

Since x = 2 (which is != 1), answer is `diff` = 3.
(Valid arrays: [1, 2, 1, 2], [1, 2, 3, 2], [1, 3, 1, 2] -> Exactly 3 ways).


4. COMPLEXITY:
- Time Complexity:  O(n) - Single loop up to n.
- Space Complexity: O(1) - Two rolling state variables.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. COMPLEXITY: |
| Time Complexity: O(n) - Single loop up to n. |
| Space Complexity: O(1) - Two rolling state variables. |

### Exact solution code

<details>
<summary>Open `P30_ConstructTheArray.java`</summary>

```java
package DSA.DP;

/**
 * ============================================================================
 * [30 / 30] - CONSTRUCT THE ARRAY (HackerRank Hard DP Problem)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Your goal is to find the number of ways to construct an array of length `n` such that:
 *   1. 1 <= array[i] <= k for all 0 <= i < n
 *   2. array[i] != array[i - 1] for all adjacent elements
 *   3. array[0] == 1
 *   4. array[n - 1] == x
 * Return the answer modulo 10^9 + 7.
 *
 * Constraints:
 *   3 <= n <= 10^5, 2 <= k <= 10^5, 1 <= x <= k
 *
 *
 * 2. SYMMETRY & DUAL-STATE DP:
 * ----------------------------------------------------------------------------
 * Notice that any number other than 1 is symmetric!
 * At each index `i`, we only care whether the element placed is `1` or `NOT 1`:
 *
 * State 0: `same` = number of valid prefixes ending at `1` at index `i`.
 * State 1: `diff` = number of valid prefixes ending at a specific number `v != 1` at index `i`.
 *
 * Transition from index (i - 1) to (i):
 *   To place `1` at index `i`:
 *     The previous element CANNOT be 1. It must be one of the (k - 1) other numbers.
 *     nextSame = ((k - 1) * diff) % MOD
 *
 *   To place a specific number `v != 1` at index `i`:
 *     The previous element could be `1` (1 choice: same),
 *     OR the previous element could be any other non-1 number EXCEPT `v` ((k - 2) choices: (k - 2) * diff).
 *     nextDiff = (same + (k - 2) * diff) % MOD
 *
 * Base Case (i = 0):
 *   Array starts with 1:
 *   same = 1
 *   diff = 0
 *
 * Final Result:
 *   If x == 1: return same
 *   If x != 1: return diff
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * n = 4, k = 3, x = 2
 * Start (i = 0): same = 1, diff = 0
 *
 * i = 1:
 *   nextSame = (3 - 1) * 0 = 0
 *   nextDiff = 1 + (3 - 2) * 0 = 1
 *   same = 0, diff = 1
 *
 * i = 2:
 *   nextSame = 2 * 1 = 2
 *   nextDiff = 0 + 1 * 1 = 1
 *   same = 2, diff = 1
 *
 * i = 3 (Target length n = 4):
 *   nextSame = 2 * 1 = 2
 *   nextDiff = 2 + 1 * 1 = 3
 *   same = 2, diff = 3
 *
 * Since x = 2 (which is != 1), answer is `diff` = 3.
 * (Valid arrays: [1, 2, 1, 2], [1, 2, 3, 2], [1, 3, 1, 2] -> Exactly 3 ways).
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(n) - Single loop up to n.
 * - Space Complexity: O(1) - Two rolling state variables.
 */
public class P30_ConstructTheArray {

    public static long countArray(int n, int k, int x) {
        long MOD = 1_000_000_007L;

        long same = 1; // Ending at 1 at index 0
        long diff = 0; // Ending at non-1 at index 0

        for (int i = 1; i < n; i++) {
            long nextSame = ((long) (k - 1) * diff) % MOD;
            long nextDiff = (same + (long) (k - 2) * diff) % MOD;

            same = nextSame;
            diff = nextDiff;
        }

        return (x == 1) ? same : diff;
    }

    public static void main(String[] args) {
        System.out.println("P30 Ways (n=4, k=3, x=2): " + countArray(4, 3, 2)); // Expected: 3
        System.out.println("P30 Ways (n=5, k=2, x=1): " + countArray(5, 2, 1)); // Expected: 1 ([1, 2, 1, 2, 1])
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
