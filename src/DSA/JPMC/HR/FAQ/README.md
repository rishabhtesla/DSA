# JPMC HR FAQ Problems: Visual Problem Guide

This directory contains **14 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Binary Tree Maximum Path Sum | [`SolutionBinaryTreeMaxPath.java`](SolutionBinaryTreeMaxPath.java) | Array, string, or simulation |
| 2 | Design Financial API Hit Counter | [`SolutionHitCounter.java`](SolutionHitCounter.java) | Array, string, or simulation |
| 3 | K-diff Pairs in Financial Series | [`SolutionKDiffPairs.java`](SolutionKDiffPairs.java) | Array, string, or simulation |
| 4 | Maximum Subarray Sum with At Most One Deletion | [`SolutionMaxSubarrayOneDeletion.java`](SolutionMaxSubarrayOneDeletion.java) | Dynamic programming |
| 5 | Minimum Execution Servers / Meeting Rooms II | [`SolutionMinServersNeeded.java`](SolutionMinServersNeeded.java) | Array, string, or simulation |
| 6 | Days Until Next Price Spike | [`SolutionNextPriceSpike.java`](SolutionNextPriceSpike.java) | Array, string, or simulation |
| 7 | Packaging Automation / Maximum Final Element | [`SolutionPackagingAutomation.java`](SolutionPackagingAutomation.java) | Array, string, or simulation |
| 8 | Partition Equal Ledger Sum | [`SolutionPartitionEqualSubset.java`](SolutionPartitionEqualSubset.java) | Dynamic programming |
| 9 | Reorganize Payload String | [`SolutionReorganizeString.java`](SolutionReorganizeString.java) | Array, string, or simulation |
| 10 | Corrupted Ledger Node Propagation / Rotting Oranges | [`SolutionRottingNodes.java`](SolutionRottingNodes.java) | Array, string, or simulation |
| 11 | Search in Rotated Sorted Array | [`SolutionSearchRotatedArray.java`](SolutionSearchRotatedArray.java) | Binary search |
| 12 | Maximum Volume in Moving Window | [`SolutionSlidingWindowMax.java`](SolutionSlidingWindowMax.java) | Array, string, or simulation |
| 13 | Subarrays with Target XOR Checksum | [`SolutionSubarrayXOR.java`](SolutionSubarrayXOR.java) | Dynamic programming |
| 14 | Payload Dictionary Validator / Word Break | [`SolutionWordBreak.java`](SolutionWordBreak.java) | Array, string, or simulation |

---

## 1. Binary Tree Maximum Path Sum

**Class:** `SolutionBinaryTreeMaxPath`
**Source:** [`SolutionBinaryTreeMaxPath.java`](SolutionBinaryTreeMaxPath.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
LEETCODE 124: Binary Tree Maximum Path Sum

1. PROBLEM STATEMENT
A path in a binary tree is a sequence of nodes where each pair of adjacent
nodes in the sequence has an edge connecting them. A node can only appear in
the sequence at most once. Note that the path does NOT need to pass through
the root.

The path sum of a path is the sum of the node's values in the path.

Given the root of a binary tree, return the maximum path sum of any non-empty path.

2. EXAMPLES
Example 1:
       1
      / \
     2   3
Input: root = [1, 2, 3]
Output: 6
Explanation: The optimal path is 2 -> 1 -> 3 with path sum 2 + 1 + 3 = 6.

Example 2:
      -10
      /  \
     9   20
        /  \
       15   7
Input: root = [-10, 9, 20, null, null, 15, 7]
Output: 42
Explanation: The optimal path is 15 -> 20 -> 7 with path sum 15 + 20 + 7 = 42.

Example 3 (All Negatives):
      -3
      / \
    -2  -1
Input: root = [-3, -2, -1]
Output: -1
Explanation: The optimal path is the single node [-1]. Connecting nodes makes
the sum smaller.

3. CONSTRAINTS
- The number of nodes in the tree is in the range [1, 3 * 10^4].
- -1000 <= Node.val <= 1000

4. INTUITION & THE "ARCH" VS. "BRANCH" RULE
What constitutes a valid path?
- A path can never fork or split. It is a single continuous thread.
- For any node `u` in the tree, a path can pass through `u` in two roles:

  Role A: `u` is the HIGHEST NODE (Peak / Turning Point / Arch)
          Left Subtree <--- u ---> Right Subtree
          Here, the path takes the best from the left child, the best from
          the right child, plus `u.val`.
          Arch Path Sum = u.val + leftGain + rightGain
          CRITICAL: This path CANNOT be extended upward to `u`'s parent,
          because doing so would create an invalid "T-junction" / fork.

  Role B: `u` is an INTERMEDIATE NODE in a path extending to its parent
          Parent ---> u ---> (Left OR Right, but NOT both)
          To send a valid continuous path up to the parent, `u` can pick at
          most ONE child branch.
          Return Value to Parent = u.val + max(leftGain, rightGain)

Handling Negatives:
- If a child branch contributes a negative sum, we choose NOT to include it.
  gain = max(0, recursiveCall(child))

5. STEP-BY-STEP DRY RUN (Example 2)
Tree:
         -10
        /   \
       9     20
            /  \
           15   7

Initial state: globalMax = -INFINITY

Step 1: Visit Node 9
  - leftGain  = max(0, dfs(null)) = 0
  - rightGain = max(0, dfs(null)) = 0
  - archSum   = 9 + 0 + 0 = 9
  - globalMax = max(-INF, 9) = 9
  - returns   : 9 + max(0, 0) = 9

Step 2: Visit Node 15
  - leftGain  = max(0, dfs(null)) = 0
  - rightGain = max(0, dfs(null)) = 0
  - archSum   = 15 + 0 + 0 = 15
  - globalMax = max(9, 15) = 15
  - returns   : 15 + max(0, 0) = 15

Step 3: Visit Node 7
  - leftGain  = max(0, dfs(null)) = 0
  - rightGain = max(0, dfs(null)) = 0
  - archSum   = 7 + 0 + 0 = 7
  - globalMax = max(15, 7) = 15
  - returns   : 7 + max(0, 0) = 7

Step 4: Visit Node 20
  - leftGain  = max(0, dfs(15)) = 15
  - rightGain = max(0, dfs(7))  = 7
  - archSum   = 20 + 15 + 7 = 42
  - globalMax = max(15, 42) = 42  <-- Peak path identified: 15 -> 20 -> 7
  - returns   : 20 + max(15, 7) = 20 + 15 = 35

Step 5: Visit Node -10 (Root)
  - leftGain  = max(0, dfs(9))  = 9
  - rightGain = max(0, dfs(20)) = 35
  - archSum   = -10 + 9 + 35 = 34
  - globalMax = max(42, 34) = 42
  - returns   : -10 + max(9, 35) = -10 + 35 = 25

Output: 42

6. COMPLEXITY ANALYSIS
- Time Complexity:  O(N)
  Every node in the binary tree is visited exactly once via Post-Order DFS.
- Space Complexity: O(H)
  H is the height of the tree. In the worst-case (skewed tree), the recursion
  stack consumes O(N). In a balanced tree, O(log N).

Definition for a binary tree node.

Main API method.
Uses a single-element array to track global state safely across recursion frames.

Post-order traversal to compute the maximum contribution each branch can offer.

@param node Current tree node being evaluated
@param max  Wrapper holding the overall maximum path sum found so far
@return     Maximum path sum of a single unbranched path continuing to parent

Compute positive gains only (prune negative branches with Math.max(0, ...))
Evaluate the full path where 'node' is the peak / turning point
Return the single strongest branch extending upwards to the parent
Driver method for local testing
Build Example 2: [-10, 9, 20, null, null, 15, 7]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "ARCH"

index : 0 1 2 3
value : A R C H
```

#### Actual state trace from the source

```text
5. STEP-BY-STEP DRY RUN (Example 2)
Tree:
         -10
        /   \
       9     20
            /  \
           15   7

Initial state: globalMax = -INFINITY

Step 1: Visit Node 9
  - leftGain  = max(0, dfs(null)) = 0
  - rightGain = max(0, dfs(null)) = 0
  - archSum   = 9 + 0 + 0 = 9
  - globalMax = max(-INF, 9) = 9
  - returns   : 9 + max(0, 0) = 9

Step 2: Visit Node 15
  - leftGain  = max(0, dfs(null)) = 0
  - rightGain = max(0, dfs(null)) = 0
  - archSum   = 15 + 0 + 0 = 15
  - globalMax = max(9, 15) = 15
  - returns   : 15 + max(0, 0) = 15

Step 3: Visit Node 7
  - leftGain  = max(0, dfs(null)) = 0
  - rightGain = max(0, dfs(null)) = 0
  - archSum   = 7 + 0 + 0 = 7
  - globalMax = max(15, 7) = 15
  - returns   : 7 + max(0, 0) = 7

Step 4: Visit Node 20
  - leftGain  = max(0, dfs(15)) = 15
  - rightGain = max(0, dfs(7))  = 7
  - archSum   = 20 + 15 + 7 = 42
  - globalMax = max(15, 42) = 42  <-- Peak path identified: 15 -> 20 -> 7
  - returns   : 20 + max(15, 7) = 20 + 15 = 35

Step 5: Visit Node -10 (Root)
  - leftGain  = max(0, dfs(9))  = 9
  - rightGain = max(0, dfs(20)) = 35
  - archSum   = -10 + 9 + 35 = 34
  - globalMax = max(42, 34) = 42
  - returns   : -10 + max(9, 35) = -10 + 35 = 25

Output: 42

6. COMPLEXITY ANALYSIS
- Time Complexity:  O(N)
  Every node in the binary tree is visited exactly once via Post-Order DFS.
- Space Complexity: O(H)
  H is the height of the tree. In the worst-case (skewed tree), the recursion
  stack consumes O(N). In a balanced tree, O(log N).

Definition for a binary tree node.

Main API method.
Uses a single-element array to track global state safely across recursion frames.

Post-order traversal to compute the maximum contribution each branch can offer.

@param node Current tree node being evaluated
@param max  Wrapper holding the overall maximum path sum found so far
@return     Maximum path sum of a single unbranched path continuing to parent

Compute positive gains only (prune negative branches with Math.max(0, ...))
Evaluate the full path where 'node' is the peak / turning point
Return the single strongest branch extending upwards to the parent
Driver method for local testing
Build Example 2: [-10, 9, 20, null, null, 15, 7]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) |
| Space Complexity: O(H) |

### Exact solution code

<details>
<summary>Open `SolutionBinaryTreeMaxPath.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

/**
 * ============================================================================
 * LEETCODE 124: Binary Tree Maximum Path Sum
 * ============================================================================
 *
 * ----------------------------------------------------------------------------
 * 1. PROBLEM STATEMENT
 * ----------------------------------------------------------------------------
 * A path in a binary tree is a sequence of nodes where each pair of adjacent
 * nodes in the sequence has an edge connecting them. A node can only appear in
 * the sequence at most once. Note that the path does NOT need to pass through
 * the root.
 *
 * The path sum of a path is the sum of the node's values in the path.
 *
 * Given the root of a binary tree, return the maximum path sum of any non-empty path.
 *
 * ----------------------------------------------------------------------------
 * 2. EXAMPLES
 * ----------------------------------------------------------------------------
 * Example 1:
 *        1
 *       / \
 *      2   3
 * Input: root = [1, 2, 3]
 * Output: 6
 * Explanation: The optimal path is 2 -> 1 -> 3 with path sum 2 + 1 + 3 = 6.
 *
 * Example 2:
 *       -10
 *       /  \
 *      9   20
 *         /  \
 *        15   7
 * Input: root = [-10, 9, 20, null, null, 15, 7]
 * Output: 42
 * Explanation: The optimal path is 15 -> 20 -> 7 with path sum 15 + 20 + 7 = 42.
 *
 * Example 3 (All Negatives):
 *       -3
 *       / \
 *     -2  -1
 * Input: root = [-3, -2, -1]
 * Output: -1
 * Explanation: The optimal path is the single node [-1]. Connecting nodes makes
 * the sum smaller.
 *
 * ----------------------------------------------------------------------------
 * 3. CONSTRAINTS
 * ----------------------------------------------------------------------------
 * - The number of nodes in the tree is in the range [1, 3 * 10^4].
 * - -1000 <= Node.val <= 1000
 *
 * ----------------------------------------------------------------------------
 * 4. INTUITION & THE "ARCH" VS. "BRANCH" RULE
 * ----------------------------------------------------------------------------
 * What constitutes a valid path?
 * - A path can never fork or split. It is a single continuous thread.
 * - For any node `u` in the tree, a path can pass through `u` in two roles:
 *
 *   Role A: `u` is the HIGHEST NODE (Peak / Turning Point / Arch)
 *           Left Subtree <--- u ---> Right Subtree
 *           Here, the path takes the best from the left child, the best from
 *           the right child, plus `u.val`.
 *           Arch Path Sum = u.val + leftGain + rightGain
 *           CRITICAL: This path CANNOT be extended upward to `u`'s parent,
 *           because doing so would create an invalid "T-junction" / fork.
 *
 *   Role B: `u` is an INTERMEDIATE NODE in a path extending to its parent
 *           Parent ---> u ---> (Left OR Right, but NOT both)
 *           To send a valid continuous path up to the parent, `u` can pick at
 *           most ONE child branch.
 *           Return Value to Parent = u.val + max(leftGain, rightGain)
 *
 * Handling Negatives:
 * - If a child branch contributes a negative sum, we choose NOT to include it.
 *   gain = max(0, recursiveCall(child))
 *
 * ----------------------------------------------------------------------------
 * 5. STEP-BY-STEP DRY RUN (Example 2)
 * ----------------------------------------------------------------------------
 * Tree:
 *          -10
 *         /   \
 *        9     20
 *             /  \
 *            15   7
 *
 * Initial state: globalMax = -INFINITY
 *
 * Step 1: Visit Node 9
 *   - leftGain  = max(0, dfs(null)) = 0
 *   - rightGain = max(0, dfs(null)) = 0
 *   - archSum   = 9 + 0 + 0 = 9
 *   - globalMax = max(-INF, 9) = 9
 *   - returns   : 9 + max(0, 0) = 9
 *
 * Step 2: Visit Node 15
 *   - leftGain  = max(0, dfs(null)) = 0
 *   - rightGain = max(0, dfs(null)) = 0
 *   - archSum   = 15 + 0 + 0 = 15
 *   - globalMax = max(9, 15) = 15
 *   - returns   : 15 + max(0, 0) = 15
 *
 * Step 3: Visit Node 7
 *   - leftGain  = max(0, dfs(null)) = 0
 *   - rightGain = max(0, dfs(null)) = 0
 *   - archSum   = 7 + 0 + 0 = 7
 *   - globalMax = max(15, 7) = 15
 *   - returns   : 7 + max(0, 0) = 7
 *
 * Step 4: Visit Node 20
 *   - leftGain  = max(0, dfs(15)) = 15
 *   - rightGain = max(0, dfs(7))  = 7
 *   - archSum   = 20 + 15 + 7 = 42
 *   - globalMax = max(15, 42) = 42  <-- Peak path identified: 15 -> 20 -> 7
 *   - returns   : 20 + max(15, 7) = 20 + 15 = 35
 *
 * Step 5: Visit Node -10 (Root)
 *   - leftGain  = max(0, dfs(9))  = 9
 *   - rightGain = max(0, dfs(20)) = 35
 *   - archSum   = -10 + 9 + 35 = 34
 *   - globalMax = max(42, 34) = 42
 *   - returns   : -10 + max(9, 35) = -10 + 35 = 25
 *
 * Output: 42
 *
 * ----------------------------------------------------------------------------
 * 6. COMPLEXITY ANALYSIS
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(N)
 *   Every node in the binary tree is visited exactly once via Post-Order DFS.
 * - Space Complexity: O(H)
 *   H is the height of the tree. In the worst-case (skewed tree), the recursion
 *   stack consumes O(N). In a balanced tree, O(log N).
 * ============================================================================
 */
public class SolutionBinaryTreeMaxPath {

    /**
     * Definition for a binary tree node.
     */
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    /**
     * Main API method.
     * Uses a single-element array to track global state safely across recursion frames.
     */
    public int maxPathSum(TreeNode root) {
        int[] max = new int[] { Integer.MIN_VALUE };
        postOrderGain(root, max);
        return max[0];
    }

    /**
     * Post-order traversal to compute the maximum contribution each branch can offer.
     *
     * @param node Current tree node being evaluated
     * @param max  Wrapper holding the overall maximum path sum found so far
     * @return     Maximum path sum of a single unbranched path continuing to parent
     */
    private int postOrderGain(TreeNode node, int[] max) {
        if (node == null) {
            return 0;
        }

        // Compute positive gains only (prune negative branches with Math.max(0, ...))
        int leftGain = Math.max(0, postOrderGain(node.left, max));
        int rightGain = Math.max(0, postOrderGain(node.right, max));

        // Evaluate the full path where 'node' is the peak / turning point
        int currentArchPathSum = node.val + leftGain + rightGain;
        max[0] = Math.max(max[0], currentArchPathSum);

        // Return the single strongest branch extending upwards to the parent
        return node.val + Math.max(leftGain, rightGain);
    }

    // Driver method for local testing
    public static void main(String[] args) {
        SolutionBinaryTreeMaxPath solver = new SolutionBinaryTreeMaxPath();

        // Build Example 2: [-10, 9, 20, null, null, 15, 7]
        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        int result = solver.maxPathSum(root);
        System.out.println("Max Path Sum: " + result); // Expected output: 42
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

## 2. Design Financial API Hit Counter

**Class:** `SolutionHitCounter`
**Source:** [`SolutionHitCounter.java`](SolutionHitCounter.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK / LEETCODE 362: Design Financial API Hit Counter

Problem Statement:
Design a high-throughput API hit counter for market gateway surveillance.
It counts the number of hits received within the past 300 seconds (i.e., the
past 5 minutes: [current_timestamp - 299, current_timestamp]).

Implement the HitCounter class:
- HitCounter(): Initializes the hit counter system.
- void hit(int timestamp): Records a hit at given timestamp (in seconds).
  Multiple hits can arrive at the same timestamp.
- int getHits(int timestamp): Returns the total hits within the past 300 seconds.

Timestamps arrive in monotonically non-decreasing order.

Constraints:
- 1 <= timestamp <= 2 * 10^9
- Up to 3 * 10^5 calls to hit and getHits.
- Memory must remain O(1) fixed space, even under massive scale.

LOGIC & APPROACH (Fixed-Size Circular Array):
1. Why Not A Queue?
   A standard Queue<Integer> grows unboundedly during traffic bursts (O(N) memory),
   and poll operations take O(k) per query.

2. Fixed-Size Circular Buffers (Size 300):
   - `times` array of size 300: stores the latest timestamp observed at bucket `t % 300`.
   - `hits` array of size 300: stores the total hit count for that specific second.

3. Operations:
   - hit(timestamp):
       idx = timestamp % 300
       if times[idx] != timestamp: (bucket holds old data from 300+ seconds ago)
           times[idx] = timestamp
           hits[idx] = 1 (reset bucket)
       else:
           hits[idx]++ (accumulate concurrent hit)
   - getHits(timestamp):
       Sum hits[i] for all 0 <= i < 300 where (timestamp - times[i] < 300).

STEP-BY-STEP DRY RUN:
Initial State:
  times = [0, 0, 0, ..., 0]  (length 300)
  hits  = [0, 0, 0, ..., 0]  (length 300)

Step 1: counter.hit(1)
  - idx = 1 % 300 = 1
  - times[1] is 0 != 1:
      times[1] = 1
      hits[1]  = 1

Step 2: counter.hit(2)
  - idx = 2 % 300 = 2
  - times[2] is 0 != 2:
      times[2] = 2
      hits[2]  = 1

Step 3: counter.hit(3)
  - idx = 3 % 300 = 3
  - times[3] is 0 != 3:
      times[3] = 3
      hits[3]  = 1

Step 4: counter.getHits(4)
  - Window evaluated: [4 - 299, 4] = [-295, 4]
  - Condition: (4 - times[i] < 300)
      i = 1: 4 - times[1] = 4 - 1 = 3 < 300  --> totalHits += hits[1] (1)
      i = 2: 4 - times[2] = 4 - 2 = 2 < 300  --> totalHits += hits[2] (1)
      i = 3: 4 - times[3] = 4 - 3 = 1 < 300  --> totalHits += hits[3] (1)
      All other i: times[i] = 0 -> 4 - 0 = 4 < 300, but hits[i] = 0 -> adds 0
  - Output: 3

Step 5: counter.hit(300)
  - idx = 300 % 300 = 0
  - times[0] is 0 != 300:
      times[0] = 300
      hits[0]  = 1

Step 6: counter.getHits(300)
  - Window evaluated: [300 - 299, 300] = [1, 300]
  - Check valid entries:
      i = 0: times[0] = 300 -> 300 - 300 = 0 < 300  --> +1
      i = 1: times[1] = 1   -> 300 - 1 = 299 < 300  --> +1
      i = 2: times[2] = 2   -> 300 - 2 = 298 < 300  --> +1
      i = 3: times[3] = 3   -> 300 - 3 = 297 < 300  --> +1
  - Output: 4

Step 7: counter.getHits(301)  (Notice timestamp 1 falls out of the 300s window)
  - Window evaluated: [301 - 299, 301] = [2, 301]
  - Check entries:
      i = 0: times[0] = 300 -> 301 - 300 = 1 < 300   --> +1
      i = 1: times[1] = 1   -> 301 - 1 = 300 (NOT < 300) -> EXPIRED, ignored!
      i = 2: times[2] = 2   -> 301 - 2 = 299 < 300   --> +1
      i = 3: times[3] = 3   -> 301 - 3 = 298 < 300   --> +1
  - Output: 3

Step 8: counter.hit(301)  (Overwriting slot index 1)
  - idx = 301 % 300 = 1
  - times[1] is 1 != 301 (old timestamp overwritten):
      times[1] = 301
      hits[1]  = 1  (reset from old value)

COMPLEXITY:
- hit():     O(1)
- getHits(): O(300) = O(1) constant time
- Space:     O(300) = O(1) fixed auxiliary space
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
STEP-BY-STEP DRY RUN:
Initial State:
  times = [0, 0, 0, ..., 0]  (length 300)
  hits  = [0, 0, 0, ..., 0]  (length 300)

Step 1: counter.hit(1)
  - idx = 1 % 300 = 1
  - times[1] is 0 != 1:
      times[1] = 1
      hits[1]  = 1

Step 2: counter.hit(2)
  - idx = 2 % 300 = 2
  - times[2] is 0 != 2:
      times[2] = 2
      hits[2]  = 1

Step 3: counter.hit(3)
  - idx = 3 % 300 = 3
  - times[3] is 0 != 3:
      times[3] = 3
      hits[3]  = 1

Step 4: counter.getHits(4)
  - Window evaluated: [4 - 299, 4] = [-295, 4]
  - Condition: (4 - times[i] < 300)
      i = 1: 4 - times[1] = 4 - 1 = 3 < 300  --> totalHits += hits[1] (1)
      i = 2: 4 - times[2] = 4 - 2 = 2 < 300  --> totalHits += hits[2] (1)
      i = 3: 4 - times[3] = 4 - 3 = 1 < 300  --> totalHits += hits[3] (1)
      All other i: times[i] = 0 -> 4 - 0 = 4 < 300, but hits[i] = 0 -> adds 0
  - Output: 3

Step 5: counter.hit(300)
  - idx = 300 % 300 = 0
  - times[0] is 0 != 300:
      times[0] = 300
      hits[0]  = 1

Step 6: counter.getHits(300)
  - Window evaluated: [300 - 299, 300] = [1, 300]
  - Check valid entries:
      i = 0: times[0] = 300 -> 300 - 300 = 0 < 300  --> +1
      i = 1: times[1] = 1   -> 300 - 1 = 299 < 300  --> +1
      i = 2: times[2] = 2   -> 300 - 2 = 298 < 300  --> +1
      i = 3: times[3] = 3   -> 300 - 3 = 297 < 300  --> +1
  - Output: 4

Step 7: counter.getHits(301)  (Notice timestamp 1 falls out of the 300s window)
  - Window evaluated: [301 - 299, 301] = [2, 301]
  - Check entries:
      i = 0: times[0] = 300 -> 301 - 300 = 1 < 300   --> +1
      i = 1: times[1] = 1   -> 301 - 1 = 300 (NOT < 300) -> EXPIRED, ignored!
      i = 2: times[2] = 2   -> 301 - 2 = 299 < 300   --> +1
      i = 3: times[3] = 3   -> 301 - 3 = 298 < 300   --> +1
  - Output: 3

Step 8: counter.hit(301)  (Overwriting slot index 1)
  - idx = 301 % 300 = 1
  - times[1] is 1 != 301 (old timestamp overwritten):
      times[1] = 301
      hits[1]  = 1  (reset from old value)
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Space: O(300) = O(1) fixed auxiliary space |

### Exact solution code

<details>
<summary>Open `SolutionHitCounter.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * ============================================================================
 * HACKERRANK / LEETCODE 362: Design Financial API Hit Counter
 * ============================================================================
 *
 * Problem Statement:
 * Design a high-throughput API hit counter for market gateway surveillance.
 * It counts the number of hits received within the past 300 seconds (i.e., the
 * past 5 minutes: [current_timestamp - 299, current_timestamp]).
 *
 * Implement the HitCounter class:
 * - HitCounter(): Initializes the hit counter system.
 * - void hit(int timestamp): Records a hit at given timestamp (in seconds).
 *   Multiple hits can arrive at the same timestamp.
 * - int getHits(int timestamp): Returns the total hits within the past 300 seconds.
 *
 * Timestamps arrive in monotonically non-decreasing order.
 *
 * Constraints:
 * - 1 <= timestamp <= 2 * 10^9
 * - Up to 3 * 10^5 calls to hit and getHits.
 * - Memory must remain O(1) fixed space, even under massive scale.
 *
 * ============================================================================
 * LOGIC & APPROACH (Fixed-Size Circular Array):
 * ============================================================================
 * 1. Why Not A Queue?
 *    A standard Queue<Integer> grows unboundedly during traffic bursts (O(N) memory),
 *    and poll operations take O(k) per query.
 *
 * 2. Fixed-Size Circular Buffers (Size 300):
 *    - `times` array of size 300: stores the latest timestamp observed at bucket `t % 300`.
 *    - `hits` array of size 300: stores the total hit count for that specific second.
 *
 * 3. Operations:
 *    - hit(timestamp):
 *        idx = timestamp % 300
 *        if times[idx] != timestamp: (bucket holds old data from 300+ seconds ago)
 *            times[idx] = timestamp
 *            hits[idx] = 1 (reset bucket)
 *        else:
 *            hits[idx]++ (accumulate concurrent hit)
 *    - getHits(timestamp):
 *        Sum hits[i] for all 0 <= i < 300 where (timestamp - times[i] < 300).
 *
 * ============================================================================
 * STEP-BY-STEP DRY RUN:
 * ============================================================================
 * Initial State:
 *   times = [0, 0, 0, ..., 0]  (length 300)
 *   hits  = [0, 0, 0, ..., 0]  (length 300)
 *
 * ----------------------------------------------------------------------------
 * Step 1: counter.hit(1)
 *   - idx = 1 % 300 = 1
 *   - times[1] is 0 != 1:
 *       times[1] = 1
 *       hits[1]  = 1
 *
 * ----------------------------------------------------------------------------
 * Step 2: counter.hit(2)
 *   - idx = 2 % 300 = 2
 *   - times[2] is 0 != 2:
 *       times[2] = 2
 *       hits[2]  = 1
 *
 * ----------------------------------------------------------------------------
 * Step 3: counter.hit(3)
 *   - idx = 3 % 300 = 3
 *   - times[3] is 0 != 3:
 *       times[3] = 3
 *       hits[3]  = 1
 *
 * ----------------------------------------------------------------------------
 * Step 4: counter.getHits(4)
 *   - Window evaluated: [4 - 299, 4] = [-295, 4]
 *   - Condition: (4 - times[i] < 300)
 *       i = 1: 4 - times[1] = 4 - 1 = 3 < 300  --> totalHits += hits[1] (1)
 *       i = 2: 4 - times[2] = 4 - 2 = 2 < 300  --> totalHits += hits[2] (1)
 *       i = 3: 4 - times[3] = 4 - 3 = 1 < 300  --> totalHits += hits[3] (1)
 *       All other i: times[i] = 0 -> 4 - 0 = 4 < 300, but hits[i] = 0 -> adds 0
 *   - Output: 3
 *
 * ----------------------------------------------------------------------------
 * Step 5: counter.hit(300)
 *   - idx = 300 % 300 = 0
 *   - times[0] is 0 != 300:
 *       times[0] = 300
 *       hits[0]  = 1
 *
 * ----------------------------------------------------------------------------
 * Step 6: counter.getHits(300)
 *   - Window evaluated: [300 - 299, 300] = [1, 300]
 *   - Check valid entries:
 *       i = 0: times[0] = 300 -> 300 - 300 = 0 < 300  --> +1
 *       i = 1: times[1] = 1   -> 300 - 1 = 299 < 300  --> +1
 *       i = 2: times[2] = 2   -> 300 - 2 = 298 < 300  --> +1
 *       i = 3: times[3] = 3   -> 300 - 3 = 297 < 300  --> +1
 *   - Output: 4
 *
 * ----------------------------------------------------------------------------
 * Step 7: counter.getHits(301)  (Notice timestamp 1 falls out of the 300s window)
 *   - Window evaluated: [301 - 299, 301] = [2, 301]
 *   - Check entries:
 *       i = 0: times[0] = 300 -> 301 - 300 = 1 < 300   --> +1
 *       i = 1: times[1] = 1   -> 301 - 1 = 300 (NOT < 300) -> EXPIRED, ignored!
 *       i = 2: times[2] = 2   -> 301 - 2 = 299 < 300   --> +1
 *       i = 3: times[3] = 3   -> 301 - 3 = 298 < 300   --> +1
 *   - Output: 3
 *
 * ----------------------------------------------------------------------------
 * Step 8: counter.hit(301)  (Overwriting slot index 1)
 *   - idx = 301 % 300 = 1
 *   - times[1] is 1 != 301 (old timestamp overwritten):
 *       times[1] = 301
 *       hits[1]  = 1  (reset from old value)
 *
 * ============================================================================
 * COMPLEXITY:
 * - hit():     O(1)
 * - getHits(): O(300) = O(1) constant time
 * - Space:     O(300) = O(1) fixed auxiliary space
 * ============================================================================
 */
public class SolutionHitCounter {

    private final int[] times;
    private final int[] hits;

    public SolutionHitCounter() {
        this.times = new int[300];
        this.hits = new int[300];
    }

    public void hit(int timestamp) {
        int idx = timestamp % 300;
        if (times[idx] != timestamp) {
            times[idx] = timestamp;
            hits[idx] = 1;
        } else {
            hits[idx]++;
        }
    }

    public int getHits(int timestamp) {
        int totalHits = 0;
        for (int i = 0; i < 300; i++) {
            if (timestamp - times[i] < 300) {
                totalHits += hits[i];
            }
        }
        return totalHits;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String qLine = bufferedReader.readLine();
        if (qLine == null || qLine.trim().isEmpty()) {
            return;
        }

        int q = Integer.parseInt(qLine.trim());
        SolutionHitCounter counter = new SolutionHitCounter();

        for (int i = 0; i < q; i++) {
            String[] tokens = bufferedReader.readLine().trim().split("\\s+");
            String op = tokens[0];
            int timestamp = Integer.parseInt(tokens[1]);

            if (op.equalsIgnoreCase("HIT")) {
                counter.hit(timestamp);
            } else if (op.equalsIgnoreCase("GET")) {
                System.out.println(counter.getHits(timestamp));
            }
        }

        bufferedReader.close();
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

## 3. K-diff Pairs in Financial Series

**Class:** `SolutionKDiffPairs`
**Source:** [`SolutionKDiffPairs.java`](SolutionKDiffPairs.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: K-diff Pairs in Financial Series

Problem Statement:
An algorithmic market surveillance system monitors an integer sequence of
transaction prices denoted by `nums`. The system flags unusual spread
activity by detecting unique price pairs that exhibit an exact absolute spread of k.

Given an integer array nums and an integer k, return the number of UNIQUE
k-diff pairs in the array.

A k-diff pair is an integer pair (nums[i], nums[j]) such that:
  1. 0 <= i, j < nums.length
  2. i != j
  3. |nums[i] - nums[j]| == k

Notice that pair (x, y) and (y, x) are considered the exact same pair.
The answer must only count unique pairs.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the number of elements in nums.
- Next n lines: Each line contains an integer nums[i].
- Last line: An integer k, denoting the target difference.

Constraints:
- 1 <= n <= 10^5
- -10^7 <= nums[i] <= 10^7
- 0 <= k <= 10^7

Example 1:
Input:
  5
  3
  1
  4
  1
  5
  2
Output:
  2
Explanation:
The 2-diff pairs are (1, 3) and (3, 5). Although 1 appears twice, the pair
(1, 3) is counted only once.

Example 2:
Input:
  5
  1
  2
  3
  4
  5
  1
Output:
  4
Explanation:
The four 1-diff pairs are (1, 2), (2, 3), (3, 4), and (4, 5).

Example 3:
Input:
  5
  1
  3
  1
  5
  4
  0
Output:
  1
Explanation:
The only 0-diff pair is (1, 1).

LOGIC & APPROACH (Frequency Map):
1. Corner Case:
   - If k < 0, an absolute difference |nums[i] - nums[j]| can never be negative.
     Return 0 immediately.

2. Frequency Mapping:
   Populate a HashMap storing the count of occurrences for each number in `nums`.

3. Case A: k == 0 (Zero Spread / Duplicate Search)
   - A pair (x, x) requires x to appear at least twice in the array.
   - Iterate over the entries in the frequency map: if count >= 2, increment result.

4. Case B: k > 0 (Positive Spread)
   - For each unique key x in the frequency map, check if (x + k) exists in the map.
   - Checking only (x + k) — rather than both (x + k) and (x - k) — guarantees
     that every unordered pair (x, x + k) is counted exactly once without
     requiring extra sets or deduplication checks.

Complexity:
- Time: O(n) average time complexity for populating and querying the HashMap.
- Space: O(n) auxiliary space to store unique frequencies.

DRY RUN (nums = [3, 1, 4, 1, 5], k = 2):
Frequency Map:
  1 -> 2
  3 -> 1
  4 -> 1
  5 -> 1

Iterate over unique keys:
- Key = 1: Check (1 + 2) = 3. Is 3 in map? Yes -> pair (1, 3) found -> count = 1
- Key = 3: Check (3 + 2) = 5. Is 5 in map? Yes -> pair (3, 5) found -> count = 2
- Key = 4: Check (4 + 2) = 6. Is 6 in map? No  -> count = 2
- Key = 5: Check (5 + 2) = 7. Is 7 in map? No  -> count = 2

Final Result: 2
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [3, 1, 4, 1, 5], k = 2):
Frequency Map:
  1 -> 2
  3 -> 1
  4 -> 1
  5 -> 1

Iterate over unique keys:
- Key = 1: Check (1 + 2) = 3. Is 3 in map? Yes -> pair (1, 3) found -> count = 1
- Key = 3: Check (3 + 2) = 5. Is 5 in map? Yes -> pair (3, 5) found -> count = 2
- Key = 4: Check (4 + 2) = 6. Is 6 in map? No  -> count = 2
- Key = 5: Check (5 + 2) = 7. Is 7 in map? No  -> count = 2

Final Result: 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) average time complexity for populating and querying the HashMap. |
| Space: O(n) auxiliary space to store unique frequencies. |

### Exact solution code

<details>
<summary>Open `SolutionKDiffPairs.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * HACKERRANK QUESTION: K-diff Pairs in Financial Series
 * ============================================================================
 *
 * Problem Statement:
 * An algorithmic market surveillance system monitors an integer sequence of
 * transaction prices denoted by `nums`. The system flags unusual spread
 * activity by detecting unique price pairs that exhibit an exact absolute spread of k.
 *
 * Given an integer array nums and an integer k, return the number of UNIQUE
 * k-diff pairs in the array.
 *
 * A k-diff pair is an integer pair (nums[i], nums[j]) such that:
 *   1. 0 <= i, j < nums.length
 *   2. i != j
 *   3. |nums[i] - nums[j]| == k
 *
 * Notice that pair (x, y) and (y, x) are considered the exact same pair.
 * The answer must only count unique pairs.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the number of elements in nums.
 * - Next n lines: Each line contains an integer nums[i].
 * - Last line: An integer k, denoting the target difference.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -10^7 <= nums[i] <= 10^7
 * - 0 <= k <= 10^7
 *
 * Example 1:
 * Input:
 *   5
 *   3
 *   1
 *   4
 *   1
 *   5
 *   2
 * Output:
 *   2
 * Explanation:
 * The 2-diff pairs are (1, 3) and (3, 5). Although 1 appears twice, the pair
 * (1, 3) is counted only once.
 *
 * Example 2:
 * Input:
 *   5
 *   1
 *   2
 *   3
 *   4
 *   5
 *   1
 * Output:
 *   4
 * Explanation:
 * The four 1-diff pairs are (1, 2), (2, 3), (3, 4), and (4, 5).
 *
 * Example 3:
 * Input:
 *   5
 *   1
 *   3
 *   1
 *   5
 *   4
 *   0
 * Output:
 *   1
 * Explanation:
 * The only 0-diff pair is (1, 1).
 *
 * ============================================================================
 * LOGIC & APPROACH (Frequency Map):
 * ============================================================================
 * 1. Corner Case:
 *    - If k < 0, an absolute difference |nums[i] - nums[j]| can never be negative.
 *      Return 0 immediately.
 *
 * 2. Frequency Mapping:
 *    Populate a HashMap storing the count of occurrences for each number in `nums`.
 *
 * 3. Case A: k == 0 (Zero Spread / Duplicate Search)
 *    - A pair (x, x) requires x to appear at least twice in the array.
 *    - Iterate over the entries in the frequency map: if count >= 2, increment result.
 *
 * 4. Case B: k > 0 (Positive Spread)
 *    - For each unique key x in the frequency map, check if (x + k) exists in the map.
 *    - Checking only (x + k) — rather than both (x + k) and (x - k) — guarantees
 *      that every unordered pair (x, x + k) is counted exactly once without
 *      requiring extra sets or deduplication checks.
 *
 * Complexity:
 * - Time: O(n) average time complexity for populating and querying the HashMap.
 * - Space: O(n) auxiliary space to store unique frequencies.
 *
 * ============================================================================
 * DRY RUN (nums = [3, 1, 4, 1, 5], k = 2):
 * ============================================================================
 * Frequency Map:
 *   1 -> 2
 *   3 -> 1
 *   4 -> 1
 *   5 -> 1
 *
 * Iterate over unique keys:
 * - Key = 1: Check (1 + 2) = 3. Is 3 in map? Yes -> pair (1, 3) found -> count = 1
 * - Key = 3: Check (3 + 2) = 5. Is 5 in map? Yes -> pair (3, 5) found -> count = 2
 * - Key = 4: Check (4 + 2) = 6. Is 6 in map? No  -> count = 2
 * - Key = 5: Check (5 + 2) = 7. Is 7 in map? No  -> count = 2
 *
 * Final Result: 2
 * ============================================================================
 */
public class SolutionKDiffPairs {

    public static int findPairs(List<Integer> nums, int k) {
        if (nums == null || nums.isEmpty() || k < 0) {
            return 0;
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int count = 0;

        if (k == 0) {
            for (int occurrences : freqMap.values()) {
                if (occurrences >= 2) {
                    count++;
                }
            }
        } else {
            for (int key : freqMap.keySet()) {
                if (freqMap.containsKey(key + k)) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int k = Integer.parseInt(bufferedReader.readLine().trim());

        int result = findPairs(nums, k);
        System.out.println(result);

        bufferedReader.close();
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

## 4. Maximum Subarray Sum with At Most One Deletion

**Class:** `SolutionMaxSubarrayOneDeletion`
**Source:** [`SolutionMaxSubarrayOneDeletion.java`](SolutionMaxSubarrayOneDeletion.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Maximum Subarray Sum with At Most One Deletion

Problem Statement:
Given an integer array nums representing financial profit/loss records, return
the maximum sum of a non-empty subarray with at most one element deleted.

You may choose to delete zero elements or delete exactly one element. After
deletion, the remaining subarray must not be empty.

Input Format for Custom Testing:
- Line 1: An integer n, the size of the array nums.
- Next n lines: Each line contains an integer nums[i].

Constraints:
- 1 <= n <= 10^5
- -10^4 <= nums[i] <= 10^4

Example 1:
Input:
  4
  1
  -2
  0
  3
Output:
  4
Explanation: Choose [1, -2, 0, 3] and delete -2 to get [1, 0, 3] with sum 4.

Example 2:
Input:
  3
  -1
  -2
  -3
Output:
  -1
Explanation: Deleting one negative still leaves a non-empty subarray; the maximum
             single non-empty subarray is [-1].

LOGIC & APPROACH (2-State Dynamic Programming / Kadane's Extension):
1. State Definition at index i:
   - `noDelete`: Maximum subarray sum ending at index i with 0 deletions.
     Standard Kadane's: noDelete = max(nums[i], noDelete + nums[i])
   - `oneDelete`: Maximum subarray sum ending at index i with exactly 1 deletion.
     Two possibilities to achieve this:
       a. We delete the CURRENT element nums[i]: sum is `prevNoDelete`.
       b. We already deleted an element earlier: sum is `oneDelete + nums[i]`.
     Therefore: oneDelete = max(prevNoDelete, oneDelete + nums[i])

2. Invariants:
   - Initialize `noDelete = nums[0]`, `oneDelete = 0`.
   - Global answer initialized to `nums[0]`.

Complexity:
- Time: O(n) single pass
- Space: O(1) auxiliary variables

DRY RUN (nums = [1, -2, 0, 3]):
Base state:
- noDelete = 1, oneDelete = 0, maxSoFar = 1

i = 1 (val = -2):
- oneDelete = max(prevNoDelete=1, oneDelete + (-2) = -2) = 1
- noDelete = max(-2, 1 + (-2) = -1) = -1
- maxSoFar = max(1, 1, -1) = 1

i = 2 (val = 0):
- oneDelete = max(prevNoDelete=-1, 1 + 0 = 1) = 1
- noDelete = max(0, -1 + 0 = -1) = 0
- maxSoFar = max(1, 1, 0) = 1

i = 3 (val = 3):
- oneDelete = max(prevNoDelete=0, 1 + 3 = 4) = 4
- noDelete = max(3, 0 + 3 = 3) = 3
- maxSoFar = max(1, 4, 3) = 4

Final Result: 4
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [1, -2, 0, 3]):
Base state:
- noDelete = 1, oneDelete = 0, maxSoFar = 1

i = 1 (val = -2):
- oneDelete = max(prevNoDelete=1, oneDelete + (-2) = -2) = 1
- noDelete = max(-2, 1 + (-2) = -1) = -1
- maxSoFar = max(1, 1, -1) = 1

i = 2 (val = 0):
- oneDelete = max(prevNoDelete=-1, 1 + 0 = 1) = 1
- noDelete = max(0, -1 + 0 = -1) = 0
- maxSoFar = max(1, 1, 0) = 1

i = 3 (val = 3):
- oneDelete = max(prevNoDelete=0, 1 + 3 = 4) = 4
- noDelete = max(3, 0 + 3 = 3) = 3
- maxSoFar = max(1, 4, 3) = 4

Final Result: 4
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) single pass |
| Space: O(1) auxiliary variables |

### Exact solution code

<details>
<summary>Open `SolutionMaxSubarrayOneDeletion.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Maximum Subarray Sum with At Most One Deletion
 * ============================================================================
 *
 * Problem Statement:
 * Given an integer array nums representing financial profit/loss records, return
 * the maximum sum of a non-empty subarray with at most one element deleted.
 *
 * You may choose to delete zero elements or delete exactly one element. After
 * deletion, the remaining subarray must not be empty.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, the size of the array nums.
 * - Next n lines: Each line contains an integer nums[i].
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * Example 1:
 * Input:
 *   4
 *   1
 *   -2
 *   0
 *   3
 * Output:
 *   4
 * Explanation: Choose [1, -2, 0, 3] and delete -2 to get [1, 0, 3] with sum 4.
 *
 * Example 2:
 * Input:
 *   3
 *   -1
 *   -2
 *   -3
 * Output:
 *   -1
 * Explanation: Deleting one negative still leaves a non-empty subarray; the maximum
 *              single non-empty subarray is [-1].
 *
 * ============================================================================
 * LOGIC & APPROACH (2-State Dynamic Programming / Kadane's Extension):
 * ============================================================================
 * 1. State Definition at index i:
 *    - `noDelete`: Maximum subarray sum ending at index i with 0 deletions.
 *      Standard Kadane's: noDelete = max(nums[i], noDelete + nums[i])
 *    - `oneDelete`: Maximum subarray sum ending at index i with exactly 1 deletion.
 *      Two possibilities to achieve this:
 *        a. We delete the CURRENT element nums[i]: sum is `prevNoDelete`.
 *        b. We already deleted an element earlier: sum is `oneDelete + nums[i]`.
 *      Therefore: oneDelete = max(prevNoDelete, oneDelete + nums[i])
 *
 * 2. Invariants:
 *    - Initialize `noDelete = nums[0]`, `oneDelete = 0`.
 *    - Global answer initialized to `nums[0]`.
 *
 * Complexity:
 * - Time: O(n) single pass
 * - Space: O(1) auxiliary variables
 *
 * ============================================================================
 * DRY RUN (nums = [1, -2, 0, 3]):
 * ============================================================================
 * Base state:
 * - noDelete = 1, oneDelete = 0, maxSoFar = 1
 *
 * i = 1 (val = -2):
 * - oneDelete = max(prevNoDelete=1, oneDelete + (-2) = -2) = 1
 * - noDelete = max(-2, 1 + (-2) = -1) = -1
 * - maxSoFar = max(1, 1, -1) = 1
 *
 * i = 2 (val = 0):
 * - oneDelete = max(prevNoDelete=-1, 1 + 0 = 1) = 1
 * - noDelete = max(0, -1 + 0 = -1) = 0
 * - maxSoFar = max(1, 1, 0) = 1
 *
 * i = 3 (val = 3):
 * - oneDelete = max(prevNoDelete=0, 1 + 3 = 4) = 4
 * - noDelete = max(3, 0 + 3 = 3) = 3
 * - maxSoFar = max(1, 4, 3) = 4
 *
 * Final Result: 4
 * ============================================================================
 */
public class SolutionMaxSubarrayOneDeletion {

    public static int maximumSum(List<Integer> nums) {
        if (nums == null || nums.isEmpty()) {
            return 0;
        }

        int noDelete = nums.get(0);
        int oneDelete = 0;
        int maxSoFar = nums.get(0);

        for (int i = 1; i < nums.size(); i++) {
            int val = nums.get(i);

            int prevNoDelete = noDelete;
            noDelete = Math.max(val, noDelete + val);

            if (i == 1) {
                oneDelete = prevNoDelete; // Only choice is to drop current element
            } else {
                oneDelete = Math.max(prevNoDelete, oneDelete + val);
            }

            maxSoFar = Math.max(maxSoFar, Math.max(noDelete, oneDelete));
        }

        return maxSoFar;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int result = maximumSum(nums);
        System.out.println(result);

        bufferedReader.close();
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

## 5. Minimum Execution Servers / Meeting Rooms II

**Class:** `SolutionMinServersNeeded`
**Source:** [`SolutionMinServersNeeded.java`](SolutionMinServersNeeded.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Minimum Execution Servers / Meeting Rooms II

Problem Statement:
A distributed computation engine processes background reconciliation jobs.
Each job has a scheduled start time and end time: [startTime, endTime].

If a job ends at time T, that same server can immediately begin processing another
job that starts at time T.

Given an array of job time intervals, determine the minimum number of servers
required to execute all jobs concurrently without any scheduling conflicts.

Input Format for Custom Testing:
- Line 1: An integer n, the number of jobs.
- Next n lines: Two space-separated integers startTime and endTime.

Constraints:
- 1 <= n <= 10^5
- 0 <= startTime < endTime <= 10^9

Example:
Input:
  3
  0 30
  5 10
  15 20
Output:
  2

Explanation:
- Job 1: [0, 30] runs on Server 1.
- Job 2: [5, 10] overlaps with Job 1 -> needs Server 2.
- Job 3: [15, 20] begins after Job 2 finishes (10 <= 15) -> reuses Server 2.
Total servers needed = 2.

LOGIC & APPROACH (Sweep-Line Event Sorting):
1. Event Modeling:
   - Each start time represents an incoming demand of +1 server.
   - Each end time represents an expiring demand of -1 server.

2. Tie-Breaking Rule:
   If a job starts at the exact same moment another job ends (start == end),
   the departing job must release its server BEFORE the arriving job claims it.
   Therefore, sort end events before start events on identical timestamps.

3. Sweep-Line Accumulator:
   Iterate through sorted events while tracking `currentActiveServers` and
   updating `peakServers = max(peakServers, currentActiveServers)`.

Complexity:
- Time: O(n log n) to sort 2n events.
- Space: O(n) to store events.

DRY RUN (Intervals = [[0, 30], [5, 10], [15, 20]]):
Events: (0, +1), (30, -1), (5, +1), (10, -1), (15, +1), (20, -1)
Sorted:
1. Time 0:  Start (+1) -> active = 1, peak = 1
2. Time 5:  Start (+1) -> active = 2, peak = 2
3. Time 10: End   (-1) -> active = 1, peak = 2
4. Time 15: Start (+1) -> active = 2, peak = 2
5. Time 20: End   (-1) -> active = 1, peak = 2
6. Time 30: End   (-1) -> active = 0, peak = 2

Final Result: 2

End events (-1) must be processed before start events (+1) on ties
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (Intervals = [[0, 30], [5, 10], [15, 20]]):
Events: (0, +1), (30, -1), (5, +1), (10, -1), (15, +1), (20, -1)
Sorted:
1. Time 0:  Start (+1) -> active = 1, peak = 1
2. Time 5:  Start (+1) -> active = 2, peak = 2
3. Time 10: End   (-1) -> active = 1, peak = 2
4. Time 15: Start (+1) -> active = 2, peak = 2
5. Time 20: End   (-1) -> active = 1, peak = 2
6. Time 30: End   (-1) -> active = 0, peak = 2

Final Result: 2

End events (-1) must be processed before start events (+1) on ties
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Each job has a scheduled start time and end time: [startTime, endTime]. |
| Complexity: |
| Time: O(n log n) to sort 2n events. |
| Space: O(n) to store events. |

### Exact solution code

<details>
<summary>Open `SolutionMinServersNeeded.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Minimum Execution Servers / Meeting Rooms II
 * ============================================================================
 *
 * Problem Statement:
 * A distributed computation engine processes background reconciliation jobs.
 * Each job has a scheduled start time and end time: [startTime, endTime].
 *
 * If a job ends at time T, that same server can immediately begin processing another
 * job that starts at time T.
 *
 * Given an array of job time intervals, determine the minimum number of servers
 * required to execute all jobs concurrently without any scheduling conflicts.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, the number of jobs.
 * - Next n lines: Two space-separated integers startTime and endTime.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 0 <= startTime < endTime <= 10^9
 *
 * Example:
 * Input:
 *   3
 *   0 30
 *   5 10
 *   15 20
 * Output:
 *   2
 *
 * Explanation:
 * - Job 1: [0, 30] runs on Server 1.
 * - Job 2: [5, 10] overlaps with Job 1 -> needs Server 2.
 * - Job 3: [15, 20] begins after Job 2 finishes (10 <= 15) -> reuses Server 2.
 * Total servers needed = 2.
 *
 * ============================================================================
 * LOGIC & APPROACH (Sweep-Line Event Sorting):
 * ============================================================================
 * 1. Event Modeling:
 *    - Each start time represents an incoming demand of +1 server.
 *    - Each end time represents an expiring demand of -1 server.
 *
 * 2. Tie-Breaking Rule:
 *    If a job starts at the exact same moment another job ends (start == end),
 *    the departing job must release its server BEFORE the arriving job claims it.
 *    Therefore, sort end events before start events on identical timestamps.
 *
 * 3. Sweep-Line Accumulator:
 *    Iterate through sorted events while tracking `currentActiveServers` and
 *    updating `peakServers = max(peakServers, currentActiveServers)`.
 *
 * Complexity:
 * - Time: O(n log n) to sort 2n events.
 * - Space: O(n) to store events.
 *
 * ============================================================================
 * DRY RUN (Intervals = [[0, 30], [5, 10], [15, 20]]):
 * ============================================================================
 * Events: (0, +1), (30, -1), (5, +1), (10, -1), (15, +1), (20, -1)
 * Sorted:
 * 1. Time 0:  Start (+1) -> active = 1, peak = 1
 * 2. Time 5:  Start (+1) -> active = 2, peak = 2
 * 3. Time 10: End   (-1) -> active = 1, peak = 2
 * 4. Time 15: Start (+1) -> active = 2, peak = 2
 * 5. Time 20: End   (-1) -> active = 1, peak = 2
 * 6. Time 30: End   (-1) -> active = 0, peak = 2
 *
 * Final Result: 2
 * ============================================================================
 */
public class SolutionMinServersNeeded {

    static class Event implements Comparable<Event> {
        int time;
        int delta; // +1 for job start, -1 for job end

        Event(int time, int delta) {
            this.time = time;
            this.delta = delta;
        }

        @Override
        public int compareTo(Event other) {
            if (this.time != other.time) {
                return Integer.compare(this.time, other.time);
            }
            // End events (-1) must be processed before start events (+1) on ties
            return Integer.compare(this.delta, other.delta);
        }
    }

    public static int minMeetingRooms(List<int[]> intervals) {
        if (intervals == null || intervals.isEmpty()) {
            return 0;
        }

        List<Event> events = new ArrayList<>(intervals.size() * 2);

        for (int[] interval : intervals) {
            events.add(new Event(interval[0], 1));  // Server claimed
            events.add(new Event(interval[1], -1)); // Server released
        }

        Collections.sort(events);

        int currentActive = 0;
        int peakRequired = 0;

        for (Event event : events) {
            currentActive += event.delta;
            if (currentActive > peakRequired) {
                peakRequired = currentActive;
            }
        }

        return peakRequired;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<int[]> intervals = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            String[] parts = bufferedReader.readLine().trim().split("\\s+");
            intervals.add(new int[]{Integer.parseInt(parts[0]), Integer.parseInt(parts[1])});
        }

        int result = minMeetingRooms(intervals);
        System.out.println(result);

        bufferedReader.close();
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

## 6. Days Until Next Price Spike

**Class:** `SolutionNextPriceSpike`
**Source:** [`SolutionNextPriceSpike.java`](SolutionNextPriceSpike.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Days Until Next Price Spike

Problem Statement:
Given an array of integers prices representing daily closing asset prices,
return an array answer such that answer[i] is the number of days you have to
wait after the i-th day to get a price strictly greater than prices[i].

If there is no future day for which prices[j] > prices[i], set answer[i] = 0.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the number of days.
- Next n lines: Each line contains prices[i].

Constraints:
- 1 <= n <= 10^5
- 30 <= prices[i] <= 1000

Example:
Input:
  8
  73
  74
  75
  71
  69
  72
  76
  73
Output:
  1 1 4 2 1 1 0 0

LOGIC & APPROACH (Monotonic Decreasing Stack):
1. Principle:
   Instead of looking forward from each element in O(n^2), maintain a stack
   storing indices of previous days that are still awaiting a higher price.

2. Traversal:
   At each day i with price = prices[i]:
     - While stack is not empty and prices[i] > prices[stack.peek()]:
         prevIndex = stack.pop()
         answer[prevIndex] = i - prevIndex
     - Push index i onto stack.

3. Default Values:
   Any indices left in the stack at the end have no warmer day ahead,
   and remain initialized to 0.

Complexity:
- Time: O(n) — each index is pushed and popped at most once.
- Space: O(n) for the stack.

DRY RUN (prices = [73, 74, 75, 71, 69, 72]):
i = 0 (73): stack = [0]
i = 1 (74): 74 > 73 -> pop 0, ans[0] = 1 - 0 = 1 | stack = [1]
i = 2 (75): 75 > 74 -> pop 1, ans[1] = 2 - 1 = 1 | stack = [2]
i = 3 (71): 71 < 75 -> stack = [2, 3]
i = 4 (69): 69 < 71 -> stack = [2, 3, 4]
i = 5 (72):
  - 72 > 69 -> pop 4, ans[4] = 5 - 4 = 1
  - 72 > 71 -> pop 3, ans[3] = 5 - 3 = 2
  - 72 < 75 -> stop popping
  - stack = [2, 5]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (prices = [73, 74, 75, 71, 69, 72]):
i = 0 (73): stack = [0]
i = 1 (74): 74 > 73 -> pop 0, ans[0] = 1 - 0 = 1 | stack = [1]
i = 2 (75): 75 > 74 -> pop 1, ans[1] = 2 - 1 = 1 | stack = [2]
i = 3 (71): 71 < 75 -> stack = [2, 3]
i = 4 (69): 69 < 71 -> stack = [2, 3, 4]
i = 5 (72):
  - 72 > 69 -> pop 4, ans[4] = 5 - 4 = 1
  - 72 > 71 -> pop 3, ans[3] = 5 - 3 = 2
  - 72 < 75 -> stop popping
  - stack = [2, 5]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) — each index is pushed and popped at most once. |
| Space: O(n) for the stack. |

### Exact solution code

<details>
<summary>Open `SolutionNextPriceSpike.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Days Until Next Price Spike
 * ============================================================================
 *
 * Problem Statement:
 * Given an array of integers prices representing daily closing asset prices,
 * return an array answer such that answer[i] is the number of days you have to
 * wait after the i-th day to get a price strictly greater than prices[i].
 *
 * If there is no future day for which prices[j] > prices[i], set answer[i] = 0.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the number of days.
 * - Next n lines: Each line contains prices[i].
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 30 <= prices[i] <= 1000
 *
 * Example:
 * Input:
 *   8
 *   73
 *   74
 *   75
 *   71
 *   69
 *   72
 *   76
 *   73
 * Output:
 *   1 1 4 2 1 1 0 0
 *
 * ============================================================================
 * LOGIC & APPROACH (Monotonic Decreasing Stack):
 * ============================================================================
 * 1. Principle:
 *    Instead of looking forward from each element in O(n^2), maintain a stack
 *    storing indices of previous days that are still awaiting a higher price.
 *
 * 2. Traversal:
 *    At each day i with price = prices[i]:
 *      - While stack is not empty and prices[i] > prices[stack.peek()]:
 *          prevIndex = stack.pop()
 *          answer[prevIndex] = i - prevIndex
 *      - Push index i onto stack.
 *
 * 3. Default Values:
 *    Any indices left in the stack at the end have no warmer day ahead,
 *    and remain initialized to 0.
 *
 * Complexity:
 * - Time: O(n) — each index is pushed and popped at most once.
 * - Space: O(n) for the stack.
 *
 * ============================================================================
 * DRY RUN (prices = [73, 74, 75, 71, 69, 72]):
 * ============================================================================
 * i = 0 (73): stack = [0]
 * i = 1 (74): 74 > 73 -> pop 0, ans[0] = 1 - 0 = 1 | stack = [1]
 * i = 2 (75): 75 > 74 -> pop 1, ans[1] = 2 - 1 = 1 | stack = [2]
 * i = 3 (71): 71 < 75 -> stack = [2, 3]
 * i = 4 (69): 69 < 71 -> stack = [2, 3, 4]
 * i = 5 (72):
 *   - 72 > 69 -> pop 4, ans[4] = 5 - 4 = 1
 *   - 72 > 71 -> pop 3, ans[3] = 5 - 3 = 2
 *   - 72 < 75 -> stop popping
 *   - stack = [2, 5]
 * ============================================================================
 */
public class SolutionNextPriceSpike {

    public static List<Integer> dailyTemperatures(List<Integer> prices) {
        if (prices == null || prices.isEmpty()) {
            return new ArrayList<>();
        }

        int n = prices.size();
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int currentPrice = prices.get(i);

            while (!stack.isEmpty() && currentPrice > prices.get(stack.peek())) {
                int prevDay = stack.pop();
                result[prevDay] = i - prevDay;
            }

            stack.push(i);
        }

        List<Integer> answer = new ArrayList<>(n);
        for (int days : result) {
            answer.add(days);
        }

        return answer;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> prices = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            prices.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        List<Integer> result = dailyTemperatures(prices);
        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i) + (i == result.size() - 1 ? "" : " "));
        }
        System.out.println();

        bufferedReader.close();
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

## 7. Packaging Automation / Maximum Final Element

**Class:** `SolutionPackagingAutomation`
**Source:** [`SolutionPackagingAutomation.java`](SolutionPackagingAutomation.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Packaging Automation / Maximum Final Element

Problem Statement:
An automated packaging and distribution facility arranges items in groups.
You are given an array of integers representing the number of items in each group.

To optimize packaging, you must modify the groups so that they satisfy the
following operational conditions:
  1. The first group must contain exactly 1 item.
  2. The absolute difference between adjacent groups cannot exceed 1. That is:
     arr[i] - arr[i - 1] <= 1 for all 1 <= i < n.

You are allowed to:
  - Rearrange the groups in any order.
  - Decrease the number of items in any group to any positive integer.
  - You CANNOT increase the number of items in any group.

Return the maximum possible number of items in the final group (i.e., maximize arr[n - 1]).

Input Format for Custom Testing:
- Line 1: An integer n, denoting the size of the array items.
- Next n lines: Each line contains an integer items[i].

Constraints:
- 1 <= n <= 10^5
- 1 <= items[i] <= 10^9

Example:
Input:
  4
  3
  1
  3
  4
Output:
  4

Explanation:
Initial array: [3, 1, 3, 4]
1. Sort ascending: [1, 3, 3, 4]
2. arr[0] is already 1.
3. arr[1] is 3. Max allowed is arr[0] + 1 = 2 -> reduce to 2. Array: [1, 2, 3, 4]
4. arr[2] is 3. Max allowed is arr[1] + 1 = 3 -> valid.
5. arr[3] is 4. Max allowed is arr[2] + 1 = 4 -> valid.
The final element is 4.

LOGIC & APPROACH:
1. Sorting:
   Sort the array in ascending order. Placing smaller elements first allows
   larger elements later in the sequence to build up to their maximum possible
   ceiling.

2. Greedy Adjustment:
   - Force the first element `currentMax = 1`.
   - For every subsequent element `val` at index 1 to n - 1:
       - If `val > currentMax`, we can increment the staircase by 1:
         `currentMax = currentMax + 1`.
       - If `val <= currentMax`, the value cannot support a higher step, so
         `currentMax` remains unchanged.
   - Return `currentMax`.

Complexity:
- Time: O(n log n) due to sorting.
- Space: O(1) auxiliary space (excluding input storage).

DRY RUN (items = [3, 1, 3, 4]):
Sorted: [1, 3, 3, 4]
i = 0: val = 1 -> currentMax = 1
i = 1: val = 3 -> 3 > 1 -> currentMax = 1 + 1 = 2
i = 2: val = 3 -> 3 > 2 -> currentMax = 2 + 1 = 3
i = 3: val = 4 -> 4 > 3 -> currentMax = 3 + 1 = 4

Final Result: 4
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (items = [3, 1, 3, 4]):
Sorted: [1, 3, 3, 4]
i = 0: val = 1 -> currentMax = 1
i = 1: val = 3 -> 3 > 1 -> currentMax = 1 + 1 = 2
i = 2: val = 3 -> 3 > 2 -> currentMax = 2 + 1 = 3
i = 3: val = 4 -> 4 > 3 -> currentMax = 3 + 1 = 4

Final Result: 4
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n log n) due to sorting. |
| Space: O(1) auxiliary space (excluding input storage). |

### Exact solution code

<details>
<summary>Open `SolutionPackagingAutomation.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Packaging Automation / Maximum Final Element
 * ============================================================================
 *
 * Problem Statement:
 * An automated packaging and distribution facility arranges items in groups.
 * You are given an array of integers representing the number of items in each group.
 *
 * To optimize packaging, you must modify the groups so that they satisfy the
 * following operational conditions:
 *   1. The first group must contain exactly 1 item.
 *   2. The absolute difference between adjacent groups cannot exceed 1. That is:
 *      arr[i] - arr[i - 1] <= 1 for all 1 <= i < n.
 *
 * You are allowed to:
 *   - Rearrange the groups in any order.
 *   - Decrease the number of items in any group to any positive integer.
 *   - You CANNOT increase the number of items in any group.
 *
 * Return the maximum possible number of items in the final group (i.e., maximize arr[n - 1]).
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the size of the array items.
 * - Next n lines: Each line contains an integer items[i].
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 1 <= items[i] <= 10^9
 *
 * Example:
 * Input:
 *   4
 *   3
 *   1
 *   3
 *   4
 * Output:
 *   4
 *
 * Explanation:
 * Initial array: [3, 1, 3, 4]
 * 1. Sort ascending: [1, 3, 3, 4]
 * 2. arr[0] is already 1.
 * 3. arr[1] is 3. Max allowed is arr[0] + 1 = 2 -> reduce to 2. Array: [1, 2, 3, 4]
 * 4. arr[2] is 3. Max allowed is arr[1] + 1 = 3 -> valid.
 * 5. arr[3] is 4. Max allowed is arr[2] + 1 = 4 -> valid.
 * The final element is 4.
 *
 * ============================================================================
 * LOGIC & APPROACH:
 * ============================================================================
 * 1. Sorting:
 *    Sort the array in ascending order. Placing smaller elements first allows
 *    larger elements later in the sequence to build up to their maximum possible
 *    ceiling.
 *
 * 2. Greedy Adjustment:
 *    - Force the first element `currentMax = 1`.
 *    - For every subsequent element `val` at index 1 to n - 1:
 *        - If `val > currentMax`, we can increment the staircase by 1:
 *          `currentMax = currentMax + 1`.
 *        - If `val <= currentMax`, the value cannot support a higher step, so
 *          `currentMax` remains unchanged.
 *    - Return `currentMax`.
 *
 * Complexity:
 * - Time: O(n log n) due to sorting.
 * - Space: O(1) auxiliary space (excluding input storage).
 *
 * ============================================================================
 * DRY RUN (items = [3, 1, 3, 4]):
 * ============================================================================
 * Sorted: [1, 3, 3, 4]
 * i = 0: val = 1 -> currentMax = 1
 * i = 1: val = 3 -> 3 > 1 -> currentMax = 1 + 1 = 2
 * i = 2: val = 3 -> 3 > 2 -> currentMax = 2 + 1 = 3
 * i = 3: val = 4 -> 4 > 3 -> currentMax = 3 + 1 = 4
 *
 * Final Result: 4
 * ============================================================================
 */
public class SolutionPackagingAutomation {

    public static int getMaxFinalElement(List<Integer> items) {
        if (items == null || items.isEmpty()) {
            return 0;
        }

        Collections.sort(items);

        int currentMax = 1;

        for (int i = 1; i < items.size(); i++) {
            if (items.get(i) > currentMax) {
                currentMax++;
            }
        }

        return currentMax;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> items = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            items.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int result = getMaxFinalElement(items);
        System.out.println(result);

        bufferedReader.close();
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

## 8. Partition Equal Ledger Sum

**Class:** `SolutionPartitionEqualSubset`
**Source:** [`SolutionPartitionEqualSubset.java`](SolutionPartitionEqualSubset.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Partition Equal Ledger Sum

Problem Statement:
Given an integer array nums representing financial liabilities, determine if
the array can be partitioned into two subsets such that the sum of elements
in both subsets is strictly equal.

Constraints:
- 1 <= nums.length <= 200
- 1 <= nums[i] <= 100

Logic:
1. Total sum must be even; if totalSum % 2 != 0, return false.
2. Target = totalSum / 2.
3. 1D Boolean DP array of size (target + 1):
   dp[s] = dp[s] || dp[s - num], iterating backwards to prevent reuse.

Learning supplement: enumerating subsets is exponential; one-dimensional
subset-sum DP uses O(n*target) time and O(target) space. Examples:
{@code [1,5,11,5] -> true} and {@code [1,2,3,5] -> false}. Invariant:
dp[s] says whether a processed subset can make sum s; reverse iteration
prevents reusing one item. Ask why an odd total immediately fails.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete subset-sum DP trace:

nums = [1,5,11,5], total = 22, target = 11
dp[0] = true
after 1:  reachable sums {0,1}
after 5:  reachable sums {0,1,5,6}
after 11: reachable sums {0,1,5,6,11} -> target reached
after final 5: target remains reachable

The inner loop goes backward, so one number cannot be reused in the same iteration. Return true.
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SolutionPartitionEqualSubset.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Partition Equal Ledger Sum
 * ============================================================================
 *
 * Problem Statement:
 * Given an integer array nums representing financial liabilities, determine if
 * the array can be partitioned into two subsets such that the sum of elements
 * in both subsets is strictly equal.
 *
 * Constraints:
 * - 1 <= nums.length <= 200
 * - 1 <= nums[i] <= 100
 *
 * Logic:
 * 1. Total sum must be even; if totalSum % 2 != 0, return false.
 * 2. Target = totalSum / 2.
 * 3. 1D Boolean DP array of size (target + 1):
 *    dp[s] = dp[s] || dp[s - num], iterating backwards to prevent reuse.
 * ============================================================================
 */
/**
 * Learning supplement: enumerating subsets is exponential; one-dimensional
 * subset-sum DP uses O(n*target) time and O(target) space. Examples:
 * {@code [1,5,11,5] -> true} and {@code [1,2,3,5] -> false}. Invariant:
 * dp[s] says whether a processed subset can make sum s; reverse iteration
 * prevents reusing one item. Ask why an odd total immediately fails.
 */
public class SolutionPartitionEqualSubset {

    public static boolean canPartition(List<Integer> nums) {
        if (nums == null || nums.size() <= 1) return false;

        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        if (totalSum % 2 != 0) return false;

        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) return;

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        System.out.println(canPartition(nums));
        bufferedReader.close();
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

## 9. Reorganize Payload String

**Class:** `SolutionReorganizeString`
**Source:** [`SolutionReorganizeString.java`](SolutionReorganizeString.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Reorganize Payload String

Problem Statement:
Given a string s representing event identifiers, rearrange the characters of s
so that no two adjacent characters are identical.

Return any valid rearranged string. If no valid rearrangement exists, return
an empty string "".

Input Format for Custom Testing:
- Line 1: String s.

Constraints:
- 1 <= s.length() <= 10^5
- s consists of lowercase English letters.

Example 1:
Input:
  aab
Output:
  aba

Example 2:
Input:
  aaab
Output:
  "" (Impossible because 'a' occurs 3 times, which exceeds ceil(4 / 2) = 2)

LOGIC & APPROACH (Greedy Priority Queue):
1. Pigeonhole Feasibility Check:
   Let maxFreq be the count of the most frequent character.
   If maxFreq > (n + 1) / 2, adjacent collisions are mathematically unavoidable.
   Return "" immediately.

2. Max-Heap Strategy:
   - Insert all character frequency entries into a Max-Heap based on count.
   - In each step, extract the two characters with the highest remaining
     frequencies: `first` and `second`.
   - Append `first` then `second` to the result.
   - Decrement their counts. If any count remains > 0, reinsert into heap.
   - If 1 character remains at the end, append it.

Complexity:
- Time: O(n log 26) = O(n)
- Space: O(1) auxiliary space (alphabet size <= 26)

Learning supplement: brute-force permutations are factorial; a max-heap
greedily placing two most frequent characters is O(n log alphabet) time.
Examples: {@code "aab" -> "aba"} and {@code "aaab" -> ""}. Invariant:
no adjacent output characters match and heap counts describe unplaced
characters. The main aab trace places a, then b, then a. Ask why
maxFrequency > ceil(n/2) proves impossibility.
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
characters. The main aab trace places a, then b, then a. Ask why
maxFrequency > ceil(n/2) proves impossibility.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n log 26) = O(n) |
| Space: O(1) auxiliary space (alphabet size <= 26) |

### Exact solution code

<details>
<summary>Open `SolutionReorganizeString.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.PriorityQueue;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Reorganize Payload String
 * ============================================================================
 *
 * Problem Statement:
 * Given a string s representing event identifiers, rearrange the characters of s
 * so that no two adjacent characters are identical.
 *
 * Return any valid rearranged string. If no valid rearrangement exists, return
 * an empty string "".
 *
 * Input Format for Custom Testing:
 * - Line 1: String s.
 *
 * Constraints:
 * - 1 <= s.length() <= 10^5
 * - s consists of lowercase English letters.
 *
 * Example 1:
 * Input:
 *   aab
 * Output:
 *   aba
 *
 * Example 2:
 * Input:
 *   aaab
 * Output:
 *   "" (Impossible because 'a' occurs 3 times, which exceeds ceil(4 / 2) = 2)
 *
 * ============================================================================
 * LOGIC & APPROACH (Greedy Priority Queue):
 * ============================================================================
 * 1. Pigeonhole Feasibility Check:
 *    Let maxFreq be the count of the most frequent character.
 *    If maxFreq > (n + 1) / 2, adjacent collisions are mathematically unavoidable.
 *    Return "" immediately.
 *
 * 2. Max-Heap Strategy:
 *    - Insert all character frequency entries into a Max-Heap based on count.
 *    - In each step, extract the two characters with the highest remaining
 *      frequencies: `first` and `second`.
 *    - Append `first` then `second` to the result.
 *    - Decrement their counts. If any count remains > 0, reinsert into heap.
 *    - If 1 character remains at the end, append it.
 *
 * Complexity:
 * - Time: O(n log 26) = O(n)
 * - Space: O(1) auxiliary space (alphabet size <= 26)
 * ============================================================================
 */
/**
 * Learning supplement: brute-force permutations are factorial; a max-heap
 * greedily placing two most frequent characters is O(n log alphabet) time.
 * Examples: {@code "aab" -> "aba"} and {@code "aaab" -> ""}. Invariant:
 * no adjacent output characters match and heap counts describe unplaced
 * characters. The main aab trace places a, then b, then a. Ask why
 * maxFrequency > ceil(n/2) proves impossibility.
 */
public class SolutionReorganizeString {

    static class CharFreq {
        char ch;
        int count;

        CharFreq(char ch, int count) {
            this.ch = ch;
            this.count = count;
        }
    }

    public static String reorganizeString(String s) {
        if (s == null || s.length() <= 1) {
            return s == null ? "" : s;
        }

        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int maxAllowed = (s.length() + 1) / 2;
        PriorityQueue<CharFreq> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.count, a.count));

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                if (freq[i] > maxAllowed) {
                    return "";
                }
                maxHeap.offer(new CharFreq((char) ('a' + i), freq[i]));
            }
        }

        StringBuilder sb = new StringBuilder();

        while (maxHeap.size() >= 2) {
            CharFreq first = maxHeap.poll();
            CharFreq second = maxHeap.poll();

            sb.append(first.ch);
            sb.append(second.ch);

            first.count--;
            second.count--;

            if (first.count > 0) maxHeap.offer(first);
            if (second.count > 0) maxHeap.offer(second);
        }

        if (!maxHeap.isEmpty()) {
            sb.append(maxHeap.poll().ch);
        }

        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String s = bufferedReader.readLine();
        if (s != null) {
            System.out.println(reorganizeString(s.trim()));
        }
        bufferedReader.close();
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

## 10. Corrupted Ledger Node Propagation / Rotting Oranges

**Class:** `SolutionRottingNodes`
**Source:** [`SolutionRottingNodes.java`](SolutionRottingNodes.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Corrupted Ledger Node Propagation / Rotting Oranges

Problem Statement:
You are given an m x n grid representing a distributed cluster of nodes:
  - 0: Empty node
  - 1: Healthy uncorrupted node
  - 2: Corrupted/infected node

Every minute, any healthy node (1) that is 4-directionally adjacent to a
corrupted node (2) becomes corrupted.

Return the minimum minutes that must elapse until no node is healthy.
If this is impossible, return -1.

Input Format for Custom Testing:
- Line 1: Two integers m and n.
- Next m lines: n space-separated integers representing the grid rows.

Constraints:
- 1 <= m, n <= 100
- grid[i][j] is 0, 1, or 2.

Learning supplement: minute-by-minute rescanning can be O((RC)^2);
multi-source BFS is O(RC) time and O(RC) queue space. Examples:
{@code [[2,1,1],[1,1,0],[0,1,1]] -> 4} and
{@code [[2,1,1],[0,1,1],[1,0,1]] -> -1}. Invariant: each BFS layer is one
elapsed minute. The main grid enqueues all initial rotten cells, then
spreads layer by layer until healthyCount reaches zero. Ask why all sources
must enter the queue before processing.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Concrete multi-source BFS trace:

initial grid:
  [2,1,1]
  [1,1,0]
  [0,1,1]
queue = [(0,0)], healthy = 6

minute 1 -> infect (1,0),(0,1); queue becomes those cells
minute 2 -> infect (1,1),(0,2); queue becomes those cells
minute 3 -> infect (2,1); queue becomes [(2,1)]
minute 4 -> infect (2,2); healthy = 0

Each queue layer is exactly one minute, so return 4.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SolutionRottingNodes.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Queue;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Corrupted Ledger Node Propagation / Rotting Oranges
 * ============================================================================
 *
 * Problem Statement:
 * You are given an m x n grid representing a distributed cluster of nodes:
 *   - 0: Empty node
 *   - 1: Healthy uncorrupted node
 *   - 2: Corrupted/infected node
 *
 * Every minute, any healthy node (1) that is 4-directionally adjacent to a
 * corrupted node (2) becomes corrupted.
 *
 * Return the minimum minutes that must elapse until no node is healthy.
 * If this is impossible, return -1.
 *
 * Input Format for Custom Testing:
 * - Line 1: Two integers m and n.
 * - Next m lines: n space-separated integers representing the grid rows.
 *
 * Constraints:
 * - 1 <= m, n <= 100
 * - grid[i][j] is 0, 1, or 2.
 * ============================================================================
 */
/**
 * Learning supplement: minute-by-minute rescanning can be O((RC)^2);
 * multi-source BFS is O(RC) time and O(RC) queue space. Examples:
 * {@code [[2,1,1],[1,1,0],[0,1,1]] -> 4} and
 * {@code [[2,1,1],[0,1,1],[1,0,1]] -> -1}. Invariant: each BFS layer is one
 * elapsed minute. The main grid enqueues all initial rotten cells, then
 * spreads layer by layer until healthyCount reaches zero. Ask why all sources
 * must enter the queue before processing.
 */
public class SolutionRottingNodes {

    public static int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;

        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int healthyCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    healthyCount++;
                }
            }
        }

        if (healthyCount == 0) return 0;

        int minutes = 0;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty() && healthyCount > 0) {
            int size = queue.size();
            minutes++;

            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                for (int[] dir : dirs) {
                    int nr = curr[0] + dir[0];
                    int nc = curr[1] + dir[1];

                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        healthyCount--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
        }

        return healthyCount == 0 ? minutes : -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String line = bufferedReader.readLine();
        if (line == null || line.trim().isEmpty()) return;

        String[] dims = line.trim().split("\\s+");
        int m = Integer.parseInt(dims[0]);
        int n = Integer.parseInt(dims[1]);

        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++) {
            String[] rowTokens = bufferedReader.readLine().trim().split("\\s+");
            for (int j = 0; j < n; j++) {
                grid[i][j] = Integer.parseInt(rowTokens[j]);
            }
        }

        System.out.println(orangesRotting(grid));
        bufferedReader.close();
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

## 11. Search in Rotated Sorted Array

**Class:** `SolutionSearchRotatedArray`
**Source:** [`SolutionSearchRotatedArray.java`](SolutionSearchRotatedArray.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Search in Rotated Sorted Array

Problem Statement:
An ordered list of historical transaction timestamps `nums` sorted in strictly
ascending order was rotated at an unknown pivot index k (1 <= k < nums.length).

For example, [0, 1, 2, 4, 5, 6, 7] rotated at pivot index 3 becomes:
[4, 5, 6, 7, 0, 1, 2].

Given the rotated array `nums` of unique integers and an integer `target`,
return the index of target if it is in nums, or -1 if it is not in nums.

You must write an algorithm with O(log n) runtime complexity.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the length of nums.
- Next n lines: Each line contains an integer nums[i].
- Last line: An integer target.

Constraints:
- 1 <= n <= 10^5
- -10^9 <= nums[i], target <= 10^9
- All values of nums are unique.
- nums is guaranteed to be rotated at some pivot.

Example 1:
Input:
  7
  4
  5
  6
  7
  0
  1
  2
  0
Output:
  4

Example 2:
Input:
  7
  4
  5
  6
  7
  0
  1
  2
  3
Output:
  -1

LOGIC & APPROACH (Modified Binary Search with Sorted Half Invariant):
1. Key Invariant:
   For any split at midpoint `mid`, at least one of the two halves
   [low...mid] or [mid...high] is GUARANTEED to be normally sorted.

2. Decision Logic:
   - Calculate `mid = low + (high - low) / 2`.
   - If nums[mid] == target -> return mid.

   - Case A: Left half [low...mid] is sorted (nums[low] <= nums[mid]):
       - Check if target falls strictly within the left boundary:
         (nums[low] <= target && target < nums[mid])
         If yes: high = mid - 1
         Else:   low = mid + 1

   - Case B: Right half [mid...high] is sorted (nums[low] > nums[mid]):
       - Check if target falls strictly within the right boundary:
         (nums[mid] < target && target <= nums[high])
         If yes: low = mid + 1
         Else:   high = mid - 1

Complexity:
- Time: O(log n) strictly eliminates half the search space per iteration.
- Space: O(1) auxiliary space.

DRY RUN (nums = [4, 5, 6, 7, 0, 1, 2], target = 0):
low = 0, high = 6

Iteration 1:
- mid = 3, nums[mid] = 7 != 0
- nums[low] (4) <= nums[mid] (7) -> Left half [4, 5, 6, 7] is sorted.
- Is target in [4..7)? 4 <= 0 < 7 is false.
- Target must lie in right half: low = mid + 1 = 4.

Iteration 2:
- low = 4, high = 6
- mid = 5, nums[mid] = 1 != 0
- nums[low] (0) <= nums[mid] (1) -> Left half [0, 1] is sorted.
- Is target in [0..1)? 0 <= 0 < 1 is true!
- Target is in left half: high = mid - 1 = 4.

Iteration 3:
- low = 4, high = 4
- mid = 4, nums[mid] = 0 == target (0) -> Target found at index 4!

Final Result: 4

Check if left half is sorted
Otherwise, right half is sorted
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [4, 5, 6, 7, 0, 1, 2], target = 0):
low = 0, high = 6

Iteration 1:
- mid = 3, nums[mid] = 7 != 0
- nums[low] (4) <= nums[mid] (7) -> Left half [4, 5, 6, 7] is sorted.
- Is target in [4..7)? 4 <= 0 < 7 is false.
- Target must lie in right half: low = mid + 1 = 4.

Iteration 2:
- low = 4, high = 6
- mid = 5, nums[mid] = 1 != 0
- nums[low] (0) <= nums[mid] (1) -> Left half [0, 1] is sorted.
- Is target in [0..1)? 0 <= 0 < 1 is true!
- Target is in left half: high = mid - 1 = 4.

Iteration 3:
- low = 4, high = 4
- mid = 4, nums[mid] = 0 == target (0) -> Target found at index 4!

Final Result: 4

Check if left half is sorted
Otherwise, right half is sorted
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| You must write an algorithm with O(log n) runtime complexity. |
| Complexity: |
| Time: O(log n) strictly eliminates half the search space per iteration. |
| Space: O(1) auxiliary space. |

### Exact solution code

<details>
<summary>Open `SolutionSearchRotatedArray.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Search in Rotated Sorted Array
 * ============================================================================
 *
 * Problem Statement:
 * An ordered list of historical transaction timestamps `nums` sorted in strictly
 * ascending order was rotated at an unknown pivot index k (1 <= k < nums.length).
 *
 * For example, [0, 1, 2, 4, 5, 6, 7] rotated at pivot index 3 becomes:
 * [4, 5, 6, 7, 0, 1, 2].
 *
 * Given the rotated array `nums` of unique integers and an integer `target`,
 * return the index of target if it is in nums, or -1 if it is not in nums.
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the length of nums.
 * - Next n lines: Each line contains an integer nums[i].
 * - Last line: An integer target.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - -10^9 <= nums[i], target <= 10^9
 * - All values of nums are unique.
 * - nums is guaranteed to be rotated at some pivot.
 *
 * Example 1:
 * Input:
 *   7
 *   4
 *   5
 *   6
 *   7
 *   0
 *   1
 *   2
 *   0
 * Output:
 *   4
 *
 * Example 2:
 * Input:
 *   7
 *   4
 *   5
 *   6
 *   7
 *   0
 *   1
 *   2
 *   3
 * Output:
 *   -1
 *
 * ============================================================================
 * LOGIC & APPROACH (Modified Binary Search with Sorted Half Invariant):
 * ============================================================================
 * 1. Key Invariant:
 *    For any split at midpoint `mid`, at least one of the two halves
 *    [low...mid] or [mid...high] is GUARANTEED to be normally sorted.
 *
 * 2. Decision Logic:
 *    - Calculate `mid = low + (high - low) / 2`.
 *    - If nums[mid] == target -> return mid.
 *
 *    - Case A: Left half [low...mid] is sorted (nums[low] <= nums[mid]):
 *        - Check if target falls strictly within the left boundary:
 *          (nums[low] <= target && target < nums[mid])
 *          If yes: high = mid - 1
 *          Else:   low = mid + 1
 *
 *    - Case B: Right half [mid...high] is sorted (nums[low] > nums[mid]):
 *        - Check if target falls strictly within the right boundary:
 *          (nums[mid] < target && target <= nums[high])
 *          If yes: low = mid + 1
 *          Else:   high = mid - 1
 *
 * Complexity:
 * - Time: O(log n) strictly eliminates half the search space per iteration.
 * - Space: O(1) auxiliary space.
 *
 * ============================================================================
 * DRY RUN (nums = [4, 5, 6, 7, 0, 1, 2], target = 0):
 * ============================================================================
 * low = 0, high = 6
 *
 * Iteration 1:
 * - mid = 3, nums[mid] = 7 != 0
 * - nums[low] (4) <= nums[mid] (7) -> Left half [4, 5, 6, 7] is sorted.
 * - Is target in [4..7)? 4 <= 0 < 7 is false.
 * - Target must lie in right half: low = mid + 1 = 4.
 *
 * Iteration 2:
 * - low = 4, high = 6
 * - mid = 5, nums[mid] = 1 != 0
 * - nums[low] (0) <= nums[mid] (1) -> Left half [0, 1] is sorted.
 * - Is target in [0..1)? 0 <= 0 < 1 is true!
 * - Target is in left half: high = mid - 1 = 4.
 *
 * Iteration 3:
 * - low = 4, high = 4
 * - mid = 4, nums[mid] = 0 == target (0) -> Target found at index 4!
 *
 * Final Result: 4
 * ============================================================================
 */
public class SolutionSearchRotatedArray {

    public static int search(List<Integer> nums, int target) {
        if (nums == null || nums.isEmpty()) {
            return -1;
        }

        int low = 0;
        int high = nums.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = nums.get(mid);

            if (midVal == target) {
                return mid;
            }

            // Check if left half is sorted
            if (nums.get(low) <= midVal) {
                if (nums.get(low) <= target && target < midVal) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            // Otherwise, right half is sorted
            else {
                if (midVal < target && target <= nums.get(high)) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int target = Integer.parseInt(bufferedReader.readLine().trim());

        int result = search(nums, target);
        System.out.println(result);

        bufferedReader.close();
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

## 12. Maximum Volume in Moving Window

**Class:** `SolutionSlidingWindowMax`
**Source:** [`SolutionSlidingWindowMax.java`](SolutionSlidingWindowMax.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Maximum Volume in Moving Window

Problem Statement:
A trading surveillance engine tracks trade volumes over time in an array `volumes`.
Given an integer window size k, calculate the peak trade volume inside each
contiguous sliding window of size k moving from left to right.

Return an array of size (n - k + 1) containing the maximum volume for each window.
An O(n) solution is expected.

Input Format for Custom Testing:
- Line 1: An integer n, the size of volumes.
- Next n lines: Each line contains an integer volumes[i].
- Last line: An integer k, the window size.

Constraints:
- 1 <= n <= 10^5
- 1 <= k <= n
- -10^4 <= volumes[i] <= 10^4

Example:
Input:
  8
  1
  3
  -1
  -3
  5
  3
  6
  7
  3
Output:
  3 3 5 5 6 7

LOGIC & APPROACH (Monotonic Decreasing Deque):
1. Monotonic Deque Invariant:
   Maintain an `ArrayDeque<Integer>` storing indices such that the values
   represented by those indices are strictly in decreasing order.

2. Window Traversal:
   At each step i:
     a. Evict Stale Indices:
        If deque.peekFirst() <= i - k, the index is outside the window of size k;
        remove it using pollFirst().
     b. Maintain Monotonicity:
        While deque is not empty and volumes[deque.peekLast()] <= volumes[i],
        pollLast() because those smaller elements can never be the maximum
        within this window or any future window that contains index i.
     c. Push Current Index:
        deque.offerLast(i).
     d. Record Window Maximum:
        Once i >= k - 1, the front of the deque (`deque.peekFirst()`) holds
        the index of the maximum element for window ending at i.

Complexity:
- Time: O(n) — each element index is added and removed from the deque at most once.
- Space: O(k) for the monotonic deque.

DRY RUN (volumes = [1, 3, -1, -3, 5], k = 3):
i = 0: val = 1  | deque = [0 (val 1)]
i = 1: val = 3  | 3 > 1 -> pop index 0 | deque = [1 (val 3)]
i = 2: val = -1 | -1 < 3 -> append     | deque = [1 (val 3), 2 (val -1)]
       i >= 2 -> Window [1, 3, -1] Max = volumes[1] = 3
i = 3: val = -3 | -3 < -1 -> append    | deque = [1, 2, 3]
       i >= 2 -> Window [3, -1, -3] Max = volumes[1] = 3
i = 4: val = 5  | stale check: 1 <= 4-3=1 -> pop index 1!
       5 > -3, 5 > -1 -> pop indices 3 and 2!
       deque = [4 (val 5)]
       i >= 2 -> Window [-1, -3, 5] Max = volumes[4] = 5

Result: [3, 3, 5]

Remove indices outside the current sliding window
Remove smaller elements as they are dominated by volumes[i]
Record maximum once window reaches size k
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (volumes = [1, 3, -1, -3, 5], k = 3):
i = 0: val = 1  | deque = [0 (val 1)]
i = 1: val = 3  | 3 > 1 -> pop index 0 | deque = [1 (val 3)]
i = 2: val = -1 | -1 < 3 -> append     | deque = [1 (val 3), 2 (val -1)]
       i >= 2 -> Window [1, 3, -1] Max = volumes[1] = 3
i = 3: val = -3 | -3 < -1 -> append    | deque = [1, 2, 3]
       i >= 2 -> Window [3, -1, -3] Max = volumes[1] = 3
i = 4: val = 5  | stale check: 1 <= 4-3=1 -> pop index 1!
       5 > -3, 5 > -1 -> pop indices 3 and 2!
       deque = [4 (val 5)]
       i >= 2 -> Window [-1, -3, 5] Max = volumes[4] = 5

Result: [3, 3, 5]

Remove indices outside the current sliding window
Remove smaller elements as they are dominated by volumes[i]
Record maximum once window reaches size k
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) — each element index is added and removed from the deque at most once. |
| Space: O(k) for the monotonic deque. |

### Exact solution code

<details>
<summary>Open `SolutionSlidingWindowMax.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Maximum Volume in Moving Window
 * ============================================================================
 *
 * Problem Statement:
 * A trading surveillance engine tracks trade volumes over time in an array `volumes`.
 * Given an integer window size k, calculate the peak trade volume inside each
 * contiguous sliding window of size k moving from left to right.
 *
 * Return an array of size (n - k + 1) containing the maximum volume for each window.
 * An O(n) solution is expected.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, the size of volumes.
 * - Next n lines: Each line contains an integer volumes[i].
 * - Last line: An integer k, the window size.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 1 <= k <= n
 * - -10^4 <= volumes[i] <= 10^4
 *
 * Example:
 * Input:
 *   8
 *   1
 *   3
 *   -1
 *   -3
 *   5
 *   3
 *   6
 *   7
 *   3
 * Output:
 *   3 3 5 5 6 7
 *
 * ============================================================================
 * LOGIC & APPROACH (Monotonic Decreasing Deque):
 * ============================================================================
 * 1. Monotonic Deque Invariant:
 *    Maintain an `ArrayDeque<Integer>` storing indices such that the values
 *    represented by those indices are strictly in decreasing order.
 *
 * 2. Window Traversal:
 *    At each step i:
 *      a. Evict Stale Indices:
 *         If deque.peekFirst() <= i - k, the index is outside the window of size k;
 *         remove it using pollFirst().
 *      b. Maintain Monotonicity:
 *         While deque is not empty and volumes[deque.peekLast()] <= volumes[i],
 *         pollLast() because those smaller elements can never be the maximum
 *         within this window or any future window that contains index i.
 *      c. Push Current Index:
 *         deque.offerLast(i).
 *      d. Record Window Maximum:
 *         Once i >= k - 1, the front of the deque (`deque.peekFirst()`) holds
 *         the index of the maximum element for window ending at i.
 *
 * Complexity:
 * - Time: O(n) — each element index is added and removed from the deque at most once.
 * - Space: O(k) for the monotonic deque.
 *
 * ============================================================================
 * DRY RUN (volumes = [1, 3, -1, -3, 5], k = 3):
 * ============================================================================
 * i = 0: val = 1  | deque = [0 (val 1)]
 * i = 1: val = 3  | 3 > 1 -> pop index 0 | deque = [1 (val 3)]
 * i = 2: val = -1 | -1 < 3 -> append     | deque = [1 (val 3), 2 (val -1)]
 *        i >= 2 -> Window [1, 3, -1] Max = volumes[1] = 3
 * i = 3: val = -3 | -3 < -1 -> append    | deque = [1, 2, 3]
 *        i >= 2 -> Window [3, -1, -3] Max = volumes[1] = 3
 * i = 4: val = 5  | stale check: 1 <= 4-3=1 -> pop index 1!
 *        5 > -3, 5 > -1 -> pop indices 3 and 2!
 *        deque = [4 (val 5)]
 *        i >= 2 -> Window [-1, -3, 5] Max = volumes[4] = 5
 *
 * Result: [3, 3, 5]
 * ============================================================================
 */
public class SolutionSlidingWindowMax {

    public static List<Integer> maxSlidingWindow(List<Integer> volumes, int k) {
        if (volumes == null || volumes.isEmpty() || k <= 0) {
            return new ArrayList<>();
        }

        int n = volumes.size();
        List<Integer> result = new ArrayList<>(n - k + 1);
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // Remove indices outside the current sliding window
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Remove smaller elements as they are dominated by volumes[i]
            int currentVal = volumes.get(i);
            while (!deque.isEmpty() && volumes.get(deque.peekLast()) <= currentVal) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // Record maximum once window reaches size k
            if (i >= k - 1) {
                result.add(volumes.get(deque.peekFirst()));
            }
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> volumes = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            volumes.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int k = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> result = maxSlidingWindow(volumes, k);
        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i) + (i == result.size() - 1 ? "" : " "));
        }
        System.out.println();

        bufferedReader.close();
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

## 13. Subarrays with Target XOR Checksum

**Class:** `SolutionSubarrayXOR`
**Source:** [`SolutionSubarrayXOR.java`](SolutionSubarrayXOR.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Subarrays with Target XOR Checksum

Problem Statement:
A transaction audit system validates continuous streams of data packets.
Each packet has a 32-bit checksum integer value.

Given an integer array nums and an integer k, find the total number of
continuous subarrays having bitwise XOR of all elements equal to k.

Input Format for Custom Testing:
- Line 1: An integer n, denoting the length of nums.
- Next n lines: Each line contains an integer nums[i].
- Last line: An integer k, the target XOR.

Constraints:
- 1 <= n <= 10^5
- 0 <= nums[i], k <= 10^9

Example:
Input:
  6
  4
  2
  2
  6
  4
  6
Output:
  4

Explanation:
The subarrays having XOR sum equal to 6 are:
1. [4, 2] from index 0 to 1 (4 ^ 2 = 6)
2. [2, 2, 6] from index 1 to 3 (2 ^ 2 ^ 6 = 6)
3. [6] at index 3
4. [4, 2, 2, 6, 4] from index 0 to 4 (4 ^ 2 ^ 2 ^ 6 ^ 4 = 6)
Total count = 4.

LOGIC & APPROACH (Prefix XOR + Hash Map):
1. XOR Invariant:
   Let prefixXor[i] = nums[0] ^ nums[1] ^ ... ^ nums[i].
   The XOR of a subarray from index j to i is:
       subXor(j, i) = prefixXor[i] ^ prefixXor[j - 1]
   To satisfy subXor(j, i) == k:
       prefixXor[i] ^ prefixXor[j - 1] = k
   XORing both sides with prefixXor[j - 1] ^ k gives:
       prefixXor[j - 1] = prefixXor[i] ^ k

2. Frequency Hash Map:
   - Maintain running `currentPrefixXor`.
   - Initialize map with `{0: 1}` to account for subarrays starting at index 0.
   - For each element in nums:
       currentPrefixXor ^= val
       required = currentPrefixXor ^ k
       If map contains required, add its frequency to totalCount.
       Update currentPrefixXor in map.

Complexity:
- Time: O(n) average
- Space: O(n) for frequency map

DRY RUN (nums = [4, 2, 2, 6, 4], k = 6):
map = {0: 1}, currentXor = 0, count = 0

i = 0: val = 4 -> currentXor = 4
       target = 4 ^ 6 = 2 (not in map)
       map = {0: 1, 4: 1}

i = 1: val = 2 -> currentXor = 4 ^ 2 = 6
       target = 6 ^ 6 = 0 (exists with count 1) -> count = 1 [subarray: 4, 2]
       map = {0: 1, 4: 1, 6: 1}

i = 2: val = 2 -> currentXor = 6 ^ 2 = 4
       target = 4 ^ 6 = 2 (not in map)
       map = {0: 1, 4: 2, 6: 1}

i = 3: val = 6 -> currentXor = 4 ^ 6 = 2
       target = 2 ^ 6 = 4 (exists with count 2) -> count = 1 + 2 = 3
       map = {0: 1, 4: 2, 6: 1, 2: 1}

i = 4: val = 4 -> currentXor = 2 ^ 4 = 6
       target = 6 ^ 6 = 0 (exists with count 1) -> count = 3 + 1 = 4
       map = {0: 1, 4: 2, 6: 2, 2: 1}

Output: 4
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN (nums = [4, 2, 2, 6, 4], k = 6):
map = {0: 1}, currentXor = 0, count = 0

i = 0: val = 4 -> currentXor = 4
       target = 4 ^ 6 = 2 (not in map)
       map = {0: 1, 4: 1}

i = 1: val = 2 -> currentXor = 4 ^ 2 = 6
       target = 6 ^ 6 = 0 (exists with count 1) -> count = 1 [subarray: 4, 2]
       map = {0: 1, 4: 1, 6: 1}

i = 2: val = 2 -> currentXor = 6 ^ 2 = 4
       target = 4 ^ 6 = 2 (not in map)
       map = {0: 1, 4: 2, 6: 1}

i = 3: val = 6 -> currentXor = 4 ^ 6 = 2
       target = 2 ^ 6 = 4 (exists with count 2) -> count = 1 + 2 = 3
       map = {0: 1, 4: 2, 6: 1, 2: 1}

i = 4: val = 4 -> currentXor = 2 ^ 4 = 6
       target = 6 ^ 6 = 0 (exists with count 1) -> count = 3 + 1 = 4
       map = {0: 1, 4: 2, 6: 2, 2: 1}

Output: 4
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n) average |
| Space: O(n) for frequency map |

### Exact solution code

<details>
<summary>Open `SolutionSubarrayXOR.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Subarrays with Target XOR Checksum
 * ============================================================================
 *
 * Problem Statement:
 * A transaction audit system validates continuous streams of data packets.
 * Each packet has a 32-bit checksum integer value.
 *
 * Given an integer array nums and an integer k, find the total number of
 * continuous subarrays having bitwise XOR of all elements equal to k.
 *
 * Input Format for Custom Testing:
 * - Line 1: An integer n, denoting the length of nums.
 * - Next n lines: Each line contains an integer nums[i].
 * - Last line: An integer k, the target XOR.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 0 <= nums[i], k <= 10^9
 *
 * Example:
 * Input:
 *   6
 *   4
 *   2
 *   2
 *   6
 *   4
 *   6
 * Output:
 *   4
 *
 * Explanation:
 * The subarrays having XOR sum equal to 6 are:
 * 1. [4, 2] from index 0 to 1 (4 ^ 2 = 6)
 * 2. [2, 2, 6] from index 1 to 3 (2 ^ 2 ^ 6 = 6)
 * 3. [6] at index 3
 * 4. [4, 2, 2, 6, 4] from index 0 to 4 (4 ^ 2 ^ 2 ^ 6 ^ 4 = 6)
 * Total count = 4.
 *
 * ============================================================================
 * LOGIC & APPROACH (Prefix XOR + Hash Map):
 * ============================================================================
 * 1. XOR Invariant:
 *    Let prefixXor[i] = nums[0] ^ nums[1] ^ ... ^ nums[i].
 *    The XOR of a subarray from index j to i is:
 *        subXor(j, i) = prefixXor[i] ^ prefixXor[j - 1]
 *    To satisfy subXor(j, i) == k:
 *        prefixXor[i] ^ prefixXor[j - 1] = k
 *    XORing both sides with prefixXor[j - 1] ^ k gives:
 *        prefixXor[j - 1] = prefixXor[i] ^ k
 *
 * 2. Frequency Hash Map:
 *    - Maintain running `currentPrefixXor`.
 *    - Initialize map with `{0: 1}` to account for subarrays starting at index 0.
 *    - For each element in nums:
 *        currentPrefixXor ^= val
 *        required = currentPrefixXor ^ k
 *        If map contains required, add its frequency to totalCount.
 *        Update currentPrefixXor in map.
 *
 * Complexity:
 * - Time: O(n) average
 * - Space: O(n) for frequency map
 *
 * ============================================================================
 * DRY RUN (nums = [4, 2, 2, 6, 4], k = 6):
 * ============================================================================
 * map = {0: 1}, currentXor = 0, count = 0
 *
 * i = 0: val = 4 -> currentXor = 4
 *        target = 4 ^ 6 = 2 (not in map)
 *        map = {0: 1, 4: 1}
 *
 * i = 1: val = 2 -> currentXor = 4 ^ 2 = 6
 *        target = 6 ^ 6 = 0 (exists with count 1) -> count = 1 [subarray: 4, 2]
 *        map = {0: 1, 4: 1, 6: 1}
 *
 * i = 2: val = 2 -> currentXor = 6 ^ 2 = 4
 *        target = 4 ^ 6 = 2 (not in map)
 *        map = {0: 1, 4: 2, 6: 1}
 *
 * i = 3: val = 6 -> currentXor = 4 ^ 6 = 2
 *        target = 2 ^ 6 = 4 (exists with count 2) -> count = 1 + 2 = 3
 *        map = {0: 1, 4: 2, 6: 1, 2: 1}
 *
 * i = 4: val = 4 -> currentXor = 2 ^ 4 = 6
 *        target = 6 ^ 6 = 0 (exists with count 1) -> count = 3 + 1 = 4
 *        map = {0: 1, 4: 2, 6: 2, 2: 1}
 *
 * Output: 4
 * ============================================================================
 */
public class SolutionSubarrayXOR {

    public static long countSubarraysWithXOR(List<Integer> nums, int k) {
        if (nums == null || nums.isEmpty()) {
            return 0L;
        }

        Map<Integer, Integer> xorFreq = new HashMap<>();
        xorFreq.put(0, 1);

        int currentPrefixXor = 0;
        long totalSubarrays = 0;

        for (int val : nums) {
            currentPrefixXor ^= val;
            int required = currentPrefixXor ^ k;

            if (xorFreq.containsKey(required)) {
                totalSubarrays += xorFreq.get(required);
            }

            xorFreq.put(currentPrefixXor, xorFreq.getOrDefault(currentPrefixXor, 0) + 1);
        }

        return totalSubarrays;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String nLine = bufferedReader.readLine();
        if (nLine == null || nLine.trim().isEmpty()) {
            return;
        }

        int n = Integer.parseInt(nLine.trim());
        List<Integer> nums = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(bufferedReader.readLine().trim()));
        }

        int k = Integer.parseInt(bufferedReader.readLine().trim());

        long result = countSubarraysWithXOR(nums, k);
        System.out.println(result);

        bufferedReader.close();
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

## 14. Payload Dictionary Validator / Word Break

**Class:** `SolutionWordBreak`
**Source:** [`SolutionWordBreak.java`](SolutionWordBreak.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
HACKERRANK QUESTION: Payload Dictionary Validator / Word Break

Problem Statement:
A financial payload parser receives a contiguous alphanumeric string s and a
dictionary of approved protocol tokens wordDict.

Determine if s can be segmented into a space-separated sequence of one or more
dictionary tokens.

You may reuse the same token in wordDict multiple times.

Input Format for Custom Testing:
- Line 1: String s.
- Line 2: An integer m, denoting the size of wordDict.
- Next m lines: Each line contains a string representing a dictionary token.

Constraints:
- 1 <= s.length() <= 300
- 1 <= wordDict.size() <= 1000
- 1 <= wordDict[i].length() <= 20
- s and wordDict[i] consist only of lowercase English letters.
- All tokens in wordDict are unique.

Example 1:
Input:
  applepenapple
  2
  apple
  pen
Output:
  true
Explanation: "applepenapple" can be segmented as "apple pen apple".

Example 2:
Input:
  catsandog
  5
  cats
  dog
  sand
  and
  cat
Output:
  false

LOGIC & APPROACH (Bottom-Up 1D Dynamic Programming):
1. State Definition:
   Let dp[i] be true if substring s[0...i-1] can be segmented into valid
   dictionary tokens, and false otherwise.

2. Base Case:
   dp[0] = true (an empty prefix is trivially valid).

3. Transitions:
   For every ending position i from 1 to s.length():
     For every starting position j from 0 to i - 1:
       If dp[j] is true AND s.substring(j, i) exists in wordDict:
         dp[i] = true
         break (move to next i)

4. Optimization:
   Store wordDict in a HashSet for O(1) average lookup, and restrict j to
   max(0, i - maxWordLength) to avoid inspecting substrings longer than the
   longest word in the dictionary.

Complexity:
- Time: O(n * L^2) where n = s.length(), L = maximum word length in dictionary.
- Space: O(n + total dictionary characters) for DP table and HashSet.

DRY RUN (s = "applepenapple", dict = {"apple", "pen"}):
dp array size 14 initialized to false, dp[0] = true.
- i = 5:  j = 0 -> s[0..5] = "apple" (in dict), dp[0] is true -> dp[5] = true
- i = 8:  j = 5 -> s[5..8] = "pen" (in dict), dp[5] is true -> dp[8] = true
- i = 13: j = 8 -> s[8..13] = "apple" (in dict), dp[8] is true -> dp[13] = true

Final dp[13] = true
Output: true
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "applepenapple"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12
value : a p p l e p e n a p p l e
```

#### Actual state trace from the source

```text
DRY RUN (s = "applepenapple", dict = {"apple", "pen"}):
dp array size 14 initialized to false, dp[0] = true.
- i = 5:  j = 0 -> s[0..5] = "apple" (in dict), dp[0] is true -> dp[5] = true
- i = 8:  j = 5 -> s[5..8] = "pen" (in dict), dp[5] is true -> dp[8] = true
- i = 13: j = 8 -> s[8..13] = "apple" (in dict), dp[8] is true -> dp[13] = true

Final dp[13] = true
Output: true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Complexity: |
| Time: O(n * L^2) where n = s.length(), L = maximum word length in dictionary. |
| Space: O(n + total dictionary characters) for DP table and HashSet. |

### Exact solution code

<details>
<summary>Open `SolutionWordBreak.java`</summary>

```java
package DSA.JPMC.HR.FAQ;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * ============================================================================
 * HACKERRANK QUESTION: Payload Dictionary Validator / Word Break
 * ============================================================================
 *
 * Problem Statement:
 * A financial payload parser receives a contiguous alphanumeric string s and a
 * dictionary of approved protocol tokens wordDict.
 *
 * Determine if s can be segmented into a space-separated sequence of one or more
 * dictionary tokens.
 *
 * You may reuse the same token in wordDict multiple times.
 *
 * Input Format for Custom Testing:
 * - Line 1: String s.
 * - Line 2: An integer m, denoting the size of wordDict.
 * - Next m lines: Each line contains a string representing a dictionary token.
 *
 * Constraints:
 * - 1 <= s.length() <= 300
 * - 1 <= wordDict.size() <= 1000
 * - 1 <= wordDict[i].length() <= 20
 * - s and wordDict[i] consist only of lowercase English letters.
 * - All tokens in wordDict are unique.
 *
 * Example 1:
 * Input:
 *   applepenapple
 *   2
 *   apple
 *   pen
 * Output:
 *   true
 * Explanation: "applepenapple" can be segmented as "apple pen apple".
 *
 * Example 2:
 * Input:
 *   catsandog
 *   5
 *   cats
 *   dog
 *   sand
 *   and
 *   cat
 * Output:
 *   false
 *
 * ============================================================================
 * LOGIC & APPROACH (Bottom-Up 1D Dynamic Programming):
 * ============================================================================
 * 1. State Definition:
 *    Let dp[i] be true if substring s[0...i-1] can be segmented into valid
 *    dictionary tokens, and false otherwise.
 *
 * 2. Base Case:
 *    dp[0] = true (an empty prefix is trivially valid).
 *
 * 3. Transitions:
 *    For every ending position i from 1 to s.length():
 *      For every starting position j from 0 to i - 1:
 *        If dp[j] is true AND s.substring(j, i) exists in wordDict:
 *          dp[i] = true
 *          break (move to next i)
 *
 * 4. Optimization:
 *    Store wordDict in a HashSet for O(1) average lookup, and restrict j to
 *    max(0, i - maxWordLength) to avoid inspecting substrings longer than the
 *    longest word in the dictionary.
 *
 * Complexity:
 * - Time: O(n * L^2) where n = s.length(), L = maximum word length in dictionary.
 * - Space: O(n + total dictionary characters) for DP table and HashSet.
 *
 * ============================================================================
 * DRY RUN (s = "applepenapple", dict = {"apple", "pen"}):
 * ============================================================================
 * dp array size 14 initialized to false, dp[0] = true.
 * - i = 5:  j = 0 -> s[0..5] = "apple" (in dict), dp[0] is true -> dp[5] = true
 * - i = 8:  j = 5 -> s[5..8] = "pen" (in dict), dp[5] is true -> dp[8] = true
 * - i = 13: j = 8 -> s[8..13] = "apple" (in dict), dp[8] is true -> dp[13] = true
 *
 * Final dp[13] = true
 * Output: true
 * ============================================================================
 */
public class SolutionWordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        if (s == null || s.isEmpty()) {
            return false;
        }

        Set<String> dict = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String w : wordDict) {
            maxLen = Math.max(maxLen, w.length());
        }

        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            int startBound = Math.max(0, i - maxLen);
            for (int j = i - 1; j >= startBound; j--) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String s = bufferedReader.readLine();
        if (s == null || s.trim().isEmpty()) {
            return;
        }

        int m = Integer.parseInt(bufferedReader.readLine().trim());
        List<String> wordDict = new ArrayList<>(m);

        for (int i = 0; i < m; i++) {
            wordDict.add(bufferedReader.readLine().trim());
        }

        boolean result = wordBreak(s.trim(), wordDict);
        System.out.println(result);

        bufferedReader.close();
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
