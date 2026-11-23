# Matrix Problems: Visual Problem Guide

This directory contains **5 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | VALID SUDOKU (LeetCode 36) | [`P39_ValidSudoku.java`](P39_ValidSudoku.java) | Matrix / grid traversal |
| 2 | SPIRAL MATRIX (LeetCode 54) | [`P40_SpiralMatrix.java`](P40_SpiralMatrix.java) | Matrix / grid traversal |
| 3 | ROTATE IMAGE (LeetCode 48) | [`P41_RotateImage.java`](P41_RotateImage.java) | Matrix / grid traversal |
| 4 | SET MATRIX ZEROES (LeetCode 73) | [`P42_SetMatrixZeroes.java`](P42_SetMatrixZeroes.java) | Matrix / grid traversal |
| 5 | GAME OF LIFE (LeetCode 289) | [`P43_GameOfLife.java`](P43_GameOfLife.java) | Matrix / grid traversal |

---

## 1. VALID SUDOKU (LeetCode 36)

**Class:** `P39_ValidSudoku`
**Source:** [`P39_ValidSudoku.java`](P39_ValidSudoku.java)
**Pattern:** Matrix / grid traversal

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[39 / 43] - VALID SUDOKU (LeetCode 36)

PROBLEM STATEMENT:
Determine if a 9 x 9 Sudoku board is valid. Only the filled cells need to be
validated according to the following rules:
1. Each row must contain the digits 1-9 without repetition.
2. Each column must contain the digits 1-9 without repetition.
3. Each of the nine 3 x 3 sub-boxes must contain the digits 1-9 without repetition.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Multiple Pass Approach:
   - Scan rows, columns, and sub-boxes in separate loops using hash sets or string keys.
   - Valid, but requires multiple passes over the board or redundant lookups.

2. Optimal Single-Pass Boolean Tracking Approach (O(1) Time | O(1) Space):
   - **The Core Insight:** We can validate rows, columns, and 3x3 sub-boxes simultaneously
     in a **single pass** using fixed boolean tracking arrays or bitmasks.
   - **Sub-Box Mapping Formula:** Any cell coordinate `(r, c)` maps directly into a 3x3 sub-box index
     from `0` to `8` using: `boxIndex = (r / 3) * 3 + (c / 3)`.
   - **Step 1:** Maintain tracking arrays `rows[9][9]`, `cols[9][9]`, and `boxes[9][9]`.
   - **Step 2:** For each filled cell, convert character `ch` to a 0-indexed digit via `digit = ch - '1'`.
   - **Step 3:** Check if `rows[r][digit] || cols[c][digit] || boxes[boxIndex][digit]` is already true.
     If so, a duplicate exists -> return `false`. Otherwise, mark all three as `true`.

COMPLEXITY:
- Time:  O(1) - The board size is strictly fixed at 9x9 = 81 cells, making time complexity constant.
- Space: O(1) - Fixed boolean arrays of size 9x9 require constant auxiliary memory.

EXAMPLE:
- Validates standard filled cells on a partial or complete 9x9 Sudoku board -> returns `true`.

VISUAL DRY RUN:
  - Scan row-major. For cell `(0, 0) = '5'`: `digit = 4`, `boxIndex = 0`.
  - Checks tracking flags: all are `false`, so it marks `rows[0][4]`, `cols[0][4]`, and `boxes[0][4]` as `true`.
  - Subsequent cells are checked similarly; any collision triggers an immediate `false` return.

CRITICAL THINKING CHECKPOINTS:
1. Why does the sub-box mapping formula `(r / 3) * 3 + (c / 3)` correctly identify 3x3 boxes?
   (Integer division by 3 groups rows 0-2 into block row 0, rows 3-5 into block row 1, etc.
   Multiplying by 3 and adding `c / 3` maps the 9 sub-boxes in standard reading order from 0 to 8.)
2. Why is this problem considered O(1) time and space complexity?
   (Because the board dimensions are invariant (always 9x9), the number of operations and memory allocations
   never scale with an arbitrary input size $n$.)

Check if the digit already exists in the current row, column, or sub-box
Mark the digit as seen in all three constraints
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Scan row-major. For cell `(0, 0) = '5'`: `digit = 4`, `boxIndex = 0`.
  - Checks tracking flags: all are `false`, so it marks `rows[0][4]`, `cols[0][4]`, and `boxes[0][4]` as `true`.
  - Subsequent cells are checked similarly; any collision triggers an immediate `false` return.

CRITICAL THINKING CHECKPOINTS:
1. Why does the sub-box mapping formula `(r / 3) * 3 + (c / 3)` correctly identify 3x3 boxes?
   (Integer division by 3 groups rows 0-2 into block row 0, rows 3-5 into block row 1, etc.
   Multiplying by 3 and adding `c / 3` maps the 9 sub-boxes in standard reading order from 0 to 8.)
2. Why is this problem considered O(1) time and space complexity?
   (Because the board dimensions are invariant (always 9x9), the number of operations and memory allocations
   never scale with an arbitrary input size $n$.)

Check if the digit already exists in the current row, column, or sub-box
Mark the digit as seen in all three constraints
```

#### Pattern lens

`grid before -> selected cell/boundary -> marked or rotated grid -> next boundary -> final grid`. Track row and column boundaries explicitly so no cell is processed twice.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(1) - The board size is strictly fixed at 9x9 = 81 cells, making time complexity constant. |
| Space: O(1) - Fixed boolean arrays of size 9x9 require constant auxiliary memory. |
| 2. Why is this problem considered O(1) time and space complexity? |

### Exact solution code

<details>
<summary>Open `P39_ValidSudoku.java`</summary>

```java
package DSA.HashMaps;

/**
 * ============================================================================
 * [39 / 43] - VALID SUDOKU (LeetCode 36)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Determine if a 9 x 9 Sudoku board is valid. Only the filled cells need to be
 * validated according to the following rules:
 * 1. Each row must contain the digits 1-9 without repetition.
 * 2. Each column must contain the digits 1-9 without repetition.
 * 3. Each of the nine 3 x 3 sub-boxes must contain the digits 1-9 without repetition.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Multiple Pass Approach:
 *    - Scan rows, columns, and sub-boxes in separate loops using hash sets or string keys.
 *    - Valid, but requires multiple passes over the board or redundant lookups.
 *
 * 2. Optimal Single-Pass Boolean Tracking Approach (O(1) Time | O(1) Space):
 *    - **The Core Insight:** We can validate rows, columns, and 3x3 sub-boxes simultaneously
 *      in a **single pass** using fixed boolean tracking arrays or bitmasks.
 *    - **Sub-Box Mapping Formula:** Any cell coordinate `(r, c)` maps directly into a 3x3 sub-box index
 *      from `0` to `8` using: `boxIndex = (r / 3) * 3 + (c / 3)`.
 *    - **Step 1:** Maintain tracking arrays `rows[9][9]`, `cols[9][9]`, and `boxes[9][9]`.
 *    - **Step 2:** For each filled cell, convert character `ch` to a 0-indexed digit via `digit = ch - '1'`.
 *    - **Step 3:** Check if `rows[r][digit] || cols[c][digit] || boxes[boxIndex][digit]` is already true.
 *      If so, a duplicate exists -> return `false`. Otherwise, mark all three as `true`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(1) - The board size is strictly fixed at 9x9 = 81 cells, making time complexity constant.
 * - Space: O(1) - Fixed boolean arrays of size 9x9 require constant auxiliary memory.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Validates standard filled cells on a partial or complete 9x9 Sudoku board -> returns `true`.
 *
 * VISUAL DRY RUN:
 *   - Scan row-major. For cell `(0, 0) = '5'`: `digit = 4`, `boxIndex = 0`.
 *   - Checks tracking flags: all are `false`, so it marks `rows[0][4]`, `cols[0][4]`, and `boxes[0][4]` as `true`.
 *   - Subsequent cells are checked similarly; any collision triggers an immediate `false` return.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does the sub-box mapping formula `(r / 3) * 3 + (c / 3)` correctly identify 3x3 boxes?
 *    (Integer division by 3 groups rows 0-2 into block row 0, rows 3-5 into block row 1, etc.
 *    Multiplying by 3 and adding `c / 3` maps the 9 sub-boxes in standard reading order from 0 to 8.)
 * 2. Why is this problem considered O(1) time and space complexity?
 *    (Because the board dimensions are invariant (always 9x9), the number of operations and memory allocations
 *    never scale with an arbitrary input size $n$.)
 */
public class P39_ValidSudoku {

    public static boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') continue;

                int digit = ch - '1'; // Map characters '1'-'9' to indices 0-8
                int boxIndex = (r / 3) * 3 + (c / 3);

                // Check if the digit already exists in the current row, column, or sub-box
                if (rows[r][digit] || cols[c][digit] || boxes[boxIndex][digit]) {
                    return false;
                }

                // Mark the digit as seen in all three constraints
                rows[r][digit] = true;
                cols[c][digit] = true;
                boxes[boxIndex][digit] = true;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };
        System.out.println("P39 Output: " + isValidSudoku(board)); // Expected: true
    }
}
```

</details>

### Debugging checkpoints

1. Log row and column boundaries before each layer.
2. Mark cells only after confirming they are still unvisited.
3. Test one row, one column, one cell, and rectangular dimensions.
4. Compare the grid after each rotation, traversal, or zero-marking pass.

---

## 2. SPIRAL MATRIX (LeetCode 54)

**Class:** `P40_SpiralMatrix`
**Source:** [`P40_SpiralMatrix.java`](P40_SpiralMatrix.java)
**Pattern:** Matrix / grid traversal

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[40 / 43] - SPIRAL MATRIX (LeetCode 54)

PROBLEM STATEMENT:
Given an `m x n` matrix, return all elements of the matrix in spiral order
(clockwise starting from the top-left corner).

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Visited-Set Approach:
   - Track visited cells using a boolean matrix of the same size and change direction when hitting bounds or visited cells.
   - Valid, but requires extra space and conditional branch checks.

2. Optimal 4-Boundary Inward Shrink Pattern (O(m * n) Time | O(1) Auxiliary Space):
   - **The Core Insight:** Instead of tracking visited cells, define explicit dynamic boundaries
     that shrink inward after every directional sweep: `top`, `bottom`, `left`, and `right`.
   - **Step 1:** Sweep `top` row from left to right, then increment `top++`.
   - **Step 2:** Sweep `right` column from top to bottom, then decrement `right--`.
   - **Step 3:** Sweep `bottom` row from right to left (guarded by `top <= bottom`), then decrement `bottom--`.
   - **Step 4:** Sweep `left` column from bottom to top (guarded by `left <= right`), then increment `left++`.
   - **Step 5:** Terminate when the boundaries cross (`top > bottom || left > right`).

COMPLEXITY:
- Time:  O(m * n) - Every single cell in the matrix is visited exactly once.
- Space: O(1) - Auxiliary space (excluding the output list required to store the results).

EXAMPLE:
- Matrix:
  [1, 2, 3]
  [4, 5, 6]
  [7, 8, 9]
- Result: `[1, 2, 3, 6, 9, 8, 7, 4, 5]`

VISUAL DRY RUN:
  - Initial boundaries: `top = 0, bottom = 2, left = 0, right = 2`.
  - Traverse top row: adds `[1, 2, 3]`, `top` becomes 1.
  - Traverse right column: adds `[6, 9]`, `right` becomes 1.
  - Traverse bottom row: adds `[8, 7]`, `bottom` becomes 1.
  - Traverse left column upward: adds `[4]`, `left` becomes 1.
  - Shrinks to center cell `[5]`, appends it, and loop terminates.

CRITICAL THINKING CHECKPOINTS:
1. Why are the inner checks (`top <= bottom` and `left <= right`) mandatory before Steps 3 and 4?
   (They prevent duplicate row or column processing when the matrix has an odd number of rows or columns
   and the boundaries collapse onto a single remaining line segment.)
2. How does the boundary shrinking pattern handle rectangular matrices (e.g., 1xN or Mx1)?
   (The boundary guards and increments/decrements naturally terminate the loop as soon as any single dimension
   is fully traversed, without requiring special-case branching.)

1. Traverse Right along the top boundary
2. Traverse Down along the right boundary
3. Traverse Left along the bottom boundary (guard against single remaining row)
4. Traverse Up along the left boundary (guard against single remaining column)
Expected: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Initial boundaries: `top = 0, bottom = 2, left = 0, right = 2`.
  - Traverse top row: adds `[1, 2, 3]`, `top` becomes 1.
  - Traverse right column: adds `[6, 9]`, `right` becomes 1.
  - Traverse bottom row: adds `[8, 7]`, `bottom` becomes 1.
  - Traverse left column upward: adds `[4]`, `left` becomes 1.
  - Shrinks to center cell `[5]`, appends it, and loop terminates.

CRITICAL THINKING CHECKPOINTS:
1. Why are the inner checks (`top <= bottom` and `left <= right`) mandatory before Steps 3 and 4?
   (They prevent duplicate row or column processing when the matrix has an odd number of rows or columns
   and the boundaries collapse onto a single remaining line segment.)
2. How does the boundary shrinking pattern handle rectangular matrices (e.g., 1xN or Mx1)?
   (The boundary guards and increments/decrements naturally terminate the loop as soon as any single dimension
   is fully traversed, without requiring special-case branching.)

1. Traverse Right along the top boundary
2. Traverse Down along the right boundary
3. Traverse Left along the bottom boundary (guard against single remaining row)
4. Traverse Up along the left boundary (guard against single remaining column)
Expected: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

#### Pattern lens

`grid before -> selected cell/boundary -> marked or rotated grid -> next boundary -> final grid`. Track row and column boundaries explicitly so no cell is processed twice.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m * n) - Every single cell in the matrix is visited exactly once. |
| Space: O(1) - Auxiliary space (excluding the output list required to store the results). |

### Exact solution code

<details>
<summary>Open `P40_SpiralMatrix.java`</summary>

```java
package DSA.Matrix;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * [40 / 43] - SPIRAL MATRIX (LeetCode 54)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an `m x n` matrix, return all elements of the matrix in spiral order
 * (clockwise starting from the top-left corner).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Visited-Set Approach:
 *    - Track visited cells using a boolean matrix of the same size and change direction when hitting bounds or visited cells.
 *    - Valid, but requires extra space and conditional branch checks.
 *
 * 2. Optimal 4-Boundary Inward Shrink Pattern (O(m * n) Time | O(1) Auxiliary Space):
 *    - **The Core Insight:** Instead of tracking visited cells, define explicit dynamic boundaries
 *      that shrink inward after every directional sweep: `top`, `bottom`, `left`, and `right`.
 *    - **Step 1:** Sweep `top` row from left to right, then increment `top++`.
 *    - **Step 2:** Sweep `right` column from top to bottom, then decrement `right--`.
 *    - **Step 3:** Sweep `bottom` row from right to left (guarded by `top <= bottom`), then decrement `bottom--`.
 *    - **Step 4:** Sweep `left` column from bottom to top (guarded by `left <= right`), then increment `left++`.
 *    - **Step 5:** Terminate when the boundaries cross (`top > bottom || left > right`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m * n) - Every single cell in the matrix is visited exactly once.
 * - Space: O(1) - Auxiliary space (excluding the output list required to store the results).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Matrix:
 *   [1, 2, 3]
 *   [4, 5, 6]
 *   [7, 8, 9]
 * - Result: `[1, 2, 3, 6, 9, 8, 7, 4, 5]`
 *
 * VISUAL DRY RUN:
 *   - Initial boundaries: `top = 0, bottom = 2, left = 0, right = 2`.
 *   - Traverse top row: adds `[1, 2, 3]`, `top` becomes 1.
 *   - Traverse right column: adds `[6, 9]`, `right` becomes 1.
 *   - Traverse bottom row: adds `[8, 7]`, `bottom` becomes 1.
 *   - Traverse left column upward: adds `[4]`, `left` becomes 1.
 *   - Shrinks to center cell `[5]`, appends it, and loop terminates.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why are the inner checks (`top <= bottom` and `left <= right`) mandatory before Steps 3 and 4?
 *    (They prevent duplicate row or column processing when the matrix has an odd number of rows or columns
 *    and the boundaries collapse onto a single remaining line segment.)
 * 2. How does the boundary shrinking pattern handle rectangular matrices (e.g., 1xN or Mx1)?
 *    (The boundary guards and increments/decrements naturally terminate the loop as soon as any single dimension
 *    is fully traversed, without requiring special-case branching.)
 */
public class P40_SpiralMatrix {

    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) return result;

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // 1. Traverse Right along the top boundary
            for (int c = left; c <= right; c++) {
                result.add(matrix[top][c]);
            }
            top++;

            // 2. Traverse Down along the right boundary
            for (int r = top; r <= bottom; r++) {
                result.add(matrix[r][right]);
            }
            right--;

            // 3. Traverse Left along the bottom boundary (guard against single remaining row)
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    result.add(matrix[bottom][c]);
                }
                bottom--;
            }

            // 4. Traverse Up along the left boundary (guard against single remaining column)
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    result.add(matrix[r][left]);
                }
                left++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("P40 Output: " + spiralOrder(matrix));
        // Expected: [1, 2, 3, 6, 9, 8, 7, 4, 5]
    }
}
```

</details>

### Debugging checkpoints

1. Log row and column boundaries before each layer.
2. Mark cells only after confirming they are still unvisited.
3. Test one row, one column, one cell, and rectangular dimensions.
4. Compare the grid after each rotation, traversal, or zero-marking pass.

---

## 3. ROTATE IMAGE (LeetCode 48)

**Class:** `P41_RotateImage`
**Source:** [`P41_RotateImage.java`](P41_RotateImage.java)
**Pattern:** Matrix / grid traversal

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[41 / 43] - ROTATE IMAGE (LeetCode 48)

PROBLEM STATEMENT:
You are given an `n x n` 2D matrix representing an image. Rotate the image
by 90 degrees clockwise **in-place** (do NOT allocate another 2D matrix).

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Extra Space Approach:
   - Allocate a new `n x n` matrix and map indices using `matrix_new[j][n - 1 - i] = matrix[i][j]`.
   - Valid, but violates the strict O(1) auxiliary space constraint.

2. Optimal Linear Algebra Decomposition Approach (O(n^2) Time | O(1) Space):
   - **The Core Insight:** A 90-degree clockwise rotation of a matrix is mathematically equivalent to
     performing a **Transpose** followed by a **Horizontal Reflection (Row Reversal)**.
   - **Step 1 (Transpose):** Swap `matrix[i][j]` with `matrix[j][i]` across the main diagonal (only for `j > i`).
   - **Step 2 (Horizontal Reflection):** Reverse each individual row by swapping elements from left to right.
   - This completely avoids complex four-way index-arithmetic corner rotations while remaining clean and bug-free.

COMPLEXITY:
- Time:  O(n^2) - Transposing takes $n(n-1)/2$ swaps, and row reversal takes $n^2/2$ swaps, resulting in quadratic time.
- Space: O(1) - All swaps are performed completely in-place with zero extra memory allocations.

EXAMPLE:
- Matrix:
  [1, 2, 3]
  [4, 5, 6]
  [7, 8, 9]
- Expected Rotation:
  [7, 4, 1]
  [8, 5, 2]
  [9, 6, 3]

VISUAL DRY RUN:
  - Initial: Transpose swaps elements across the main diagonal (e.g., `2` and `4` swap, `3` and `7` swap).
    Matrix becomes: `[[1, 4, 7], [2, 5, 8], [3, 6, 9]]`.
  - Row Reversal: Reverses each row horizontally (`[1, 4, 7]` becomes `[7, 4, 1]`, etc.).
  - Final Rotated Result: `[[7, 4, 1], [8, 5, 2], [9, 6, 3]]`.

CRITICAL THINKING CHECKPOINTS:
1. Why does `j` start at `i + 1` during the transpose step?
   (Starting at `i + 1` ensures we only swap elements across the main diagonal once.
   If `j` started at `0`, we would swap elements twice, effectively undoing the transpose.)
2. Why is this matrix transformation preferred over direct 4-way corner element rotation?
   (It simplifies the pointer logic into two standard, well-understood operations (transpose + reflection),
   greatly reducing the risk of off-by-one errors or index out-of-bounds bugs under interview pressure.)

Step 1: Transpose the matrix (swap rows with columns across the main diagonal)
Step 2: Reverse each row horizontally to complete the 90° clockwise rotation
Expected: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Initial: Transpose swaps elements across the main diagonal (e.g., `2` and `4` swap, `3` and `7` swap).
    Matrix becomes: `[[1, 4, 7], [2, 5, 8], [3, 6, 9]]`.
  - Row Reversal: Reverses each row horizontally (`[1, 4, 7]` becomes `[7, 4, 1]`, etc.).
  - Final Rotated Result: `[[7, 4, 1], [8, 5, 2], [9, 6, 3]]`.

CRITICAL THINKING CHECKPOINTS:
1. Why does `j` start at `i + 1` during the transpose step?
   (Starting at `i + 1` ensures we only swap elements across the main diagonal once.
   If `j` started at `0`, we would swap elements twice, effectively undoing the transpose.)
2. Why is this matrix transformation preferred over direct 4-way corner element rotation?
   (It simplifies the pointer logic into two standard, well-understood operations (transpose + reflection),
   greatly reducing the risk of off-by-one errors or index out-of-bounds bugs under interview pressure.)

Step 1: Transpose the matrix (swap rows with columns across the main diagonal)
Step 2: Reverse each row horizontally to complete the 90° clockwise rotation
Expected: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
```

#### Pattern lens

`grid before -> selected cell/boundary -> marked or rotated grid -> next boundary -> final grid`. Track row and column boundaries explicitly so no cell is processed twice.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n^2) - Transposing takes $n(n-1)/2$ swaps, and row reversal takes $n^2/2$ swaps, resulting in quadratic time. |
| Space: O(1) - All swaps are performed completely in-place with zero extra memory allocations. |

### Exact solution code

<details>
<summary>Open `P41_RotateImage.java`</summary>

```java
package DSA.Matrix;

import java.util.Arrays;

/**
 * ============================================================================
 * [41 / 43] - ROTATE IMAGE (LeetCode 48)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * You are given an `n x n` 2D matrix representing an image. Rotate the image
 * by 90 degrees clockwise **in-place** (do NOT allocate another 2D matrix).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Extra Space Approach:
 *    - Allocate a new `n x n` matrix and map indices using `matrix_new[j][n - 1 - i] = matrix[i][j]`.
 *    - Valid, but violates the strict O(1) auxiliary space constraint.
 *
 * 2. Optimal Linear Algebra Decomposition Approach (O(n^2) Time | O(1) Space):
 *    - **The Core Insight:** A 90-degree clockwise rotation of a matrix is mathematically equivalent to
 *      performing a **Transpose** followed by a **Horizontal Reflection (Row Reversal)**.
 *    - **Step 1 (Transpose):** Swap `matrix[i][j]` with `matrix[j][i]` across the main diagonal (only for `j > i`).
 *    - **Step 2 (Horizontal Reflection):** Reverse each individual row by swapping elements from left to right.
 *    - This completely avoids complex four-way index-arithmetic corner rotations while remaining clean and bug-free.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n^2) - Transposing takes $n(n-1)/2$ swaps, and row reversal takes $n^2/2$ swaps, resulting in quadratic time.
 * - Space: O(1) - All swaps are performed completely in-place with zero extra memory allocations.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Matrix:
 *   [1, 2, 3]
 *   [4, 5, 6]
 *   [7, 8, 9]
 * - Expected Rotation:
 *   [7, 4, 1]
 *   [8, 5, 2]
 *   [9, 6, 3]
 *
 * VISUAL DRY RUN:
 *   - Initial: Transpose swaps elements across the main diagonal (e.g., `2` and `4` swap, `3` and `7` swap).
 *     Matrix becomes: `[[1, 4, 7], [2, 5, 8], [3, 6, 9]]`.
 *   - Row Reversal: Reverses each row horizontally (`[1, 4, 7]` becomes `[7, 4, 1]`, etc.).
 *   - Final Rotated Result: `[[7, 4, 1], [8, 5, 2], [9, 6, 3]]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why does `j` start at `i + 1` during the transpose step?
 *    (Starting at `i + 1` ensures we only swap elements across the main diagonal once.
 *    If `j` started at `0`, we would swap elements twice, effectively undoing the transpose.)
 * 2. Why is this matrix transformation preferred over direct 4-way corner element rotation?
 *    (It simplifies the pointer logic into two standard, well-understood operations (transpose + reflection),
 *    greatly reducing the risk of off-by-one errors or index out-of-bounds bugs under interview pressure.)
 */
public class P41_RotateImage {

    public static void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: Transpose the matrix (swap rows with columns across the main diagonal)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row horizontally to complete the 90° clockwise rotation
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        rotate(matrix);
        System.out.println("P41 Output: " + Arrays.deepToString(matrix));
        // Expected: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
    }
}
```

</details>

### Debugging checkpoints

1. Log row and column boundaries before each layer.
2. Mark cells only after confirming they are still unvisited.
3. Test one row, one column, one cell, and rectangular dimensions.
4. Compare the grid after each rotation, traversal, or zero-marking pass.

---

## 4. SET MATRIX ZEROES (LeetCode 73)

**Class:** `P42_SetMatrixZeroes`
**Source:** [`P42_SetMatrixZeroes.java`](P42_SetMatrixZeroes.java)
**Pattern:** Matrix / grid traversal

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[42 / 43] - SET MATRIX ZEROES (LeetCode 73)

PROBLEM STATEMENT:
Given an `m x n` integer matrix, if an element is `0`, set its entire row and
column to `0`s **in-place**. Solve with **O(1) auxiliary space**.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Marker Arrays Approach:
   - Allocate separate `boolean[] rowZero` and `boolean[] colZero` arrays.
   - Valid, but requires `O(m + n)` auxiliary space, violating the strict O(1) space requirement.

2. Optimal In-Place First Row & Column Markers Approach (O(m * n) Time | O(1) Space):
   - **The Core Insight:** We can use the matrix's **very first row and first column** themselves
     as our marker storage arrays, eliminating extra memory allocations entirely.
   - Because `matrix[0][0]` overlaps both the first row and first column flags, we introduce an
     isolated boolean variable (`firstColHasZero`) to track column 0, and let `matrix[0][0]` track row 0.
   - **Step 1:** Determine if column 0 contains any zeros (`firstColHasZero`).
   - **Step 2:** Scan the rest of the matrix (from `r = 0`, `c = 1`). If `matrix[r][c] == 0`,
     mark `matrix[r][0] = 0` and `matrix[0][c] = 0`.
   - **Step 3:** Iterate bottom-up/inward (from `r = 1`, `c = 1`). If `matrix[r][0] == 0` or `matrix[0][c] == 0`,
     set `matrix[r][c] = 0`.
   - **Step 4:** Zero out row 0 if `matrix[0][0] == 0`.
   - **Step 5:** Zero out column 0 if `firstColHasZero == true`.

COMPLEXITY:
- Time:  O(m * n) - Two complete linear passes across the matrix cells.
- Space: O(1) - Constant auxiliary space using a single boolean tracking flag.

EXAMPLE:
- Matrix:
  [1, 1, 1]
  [1, 0, 1]
  [1, 1, 1]
- Result:
  [1, 0, 1]
  [0, 0, 0]
  [1, 0, 1]

VISUAL DRY RUN:
  - The zero at `(1, 1)` flags row `matrix[1][0] = 0` and column `matrix[0][1] = 0`.
  - Inner cell pass zeros out row 1 and column 1.
  - First row/column final handlers process flags to produce the correct transformed matrix.

CRITICAL THINKING CHECKPOINTS:
1. Why do we need the separate `firstColHasZero` boolean flag?
   (Because `matrix[0][0]` is shared as a flag for *both* row 0 and column 0, we cannot use it
   unambiguously for both without losing state. `firstColHasZero` protects column 0's flag state.)
2. Why must we update the inner cells from top-left to bottom-right, but handle row 0 and col 0 last?
   (Updating inner cells first relies on the flags in row 0 and col 0. If we modified the marker headers first,
   we would corrupt the flags needed for the rest of the matrix.)

Step 1: Scan matrix and use first row/col as marker flags
Step 2: Fill inner cells (from r=1, c=1) using the row and column flags
Step 3: Handle the first row based on matrix[0][0]
Step 4: Handle the first column based on firstColHasZero flag
Expected: [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - The zero at `(1, 1)` flags row `matrix[1][0] = 0` and column `matrix[0][1] = 0`.
  - Inner cell pass zeros out row 1 and column 1.
  - First row/column final handlers process flags to produce the correct transformed matrix.

CRITICAL THINKING CHECKPOINTS:
1. Why do we need the separate `firstColHasZero` boolean flag?
   (Because `matrix[0][0]` is shared as a flag for *both* row 0 and column 0, we cannot use it
   unambiguously for both without losing state. `firstColHasZero` protects column 0's flag state.)
2. Why must we update the inner cells from top-left to bottom-right, but handle row 0 and col 0 last?
   (Updating inner cells first relies on the flags in row 0 and col 0. If we modified the marker headers first,
   we would corrupt the flags needed for the rest of the matrix.)

Step 1: Scan matrix and use first row/col as marker flags
Step 2: Fill inner cells (from r=1, c=1) using the row and column flags
Step 3: Handle the first row based on matrix[0][0]
Step 4: Handle the first column based on firstColHasZero flag
Expected: [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
```

#### Pattern lens

`grid before -> selected cell/boundary -> marked or rotated grid -> next boundary -> final grid`. Track row and column boundaries explicitly so no cell is processed twice.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m * n) - Two complete linear passes across the matrix cells. |
| Space: O(1) - Constant auxiliary space using a single boolean tracking flag. |

### Exact solution code

<details>
<summary>Open `P42_SetMatrixZeroes.java`</summary>

```java
package DSA.Matrix;

import java.util.Arrays;

/**
 * ============================================================================
 * [42 / 43] - SET MATRIX ZEROES (LeetCode 73)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an `m x n` integer matrix, if an element is `0`, set its entire row and
 * column to `0`s **in-place**. Solve with **O(1) auxiliary space**.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Marker Arrays Approach:
 *    - Allocate separate `boolean[] rowZero` and `boolean[] colZero` arrays.
 *    - Valid, but requires `O(m + n)` auxiliary space, violating the strict O(1) space requirement.
 *
 * 2. Optimal In-Place First Row & Column Markers Approach (O(m * n) Time | O(1) Space):
 *    - **The Core Insight:** We can use the matrix's **very first row and first column** themselves
 *      as our marker storage arrays, eliminating extra memory allocations entirely.
 *    - Because `matrix[0][0]` overlaps both the first row and first column flags, we introduce an
 *      isolated boolean variable (`firstColHasZero`) to track column 0, and let `matrix[0][0]` track row 0.
 *    - **Step 1:** Determine if column 0 contains any zeros (`firstColHasZero`).
 *    - **Step 2:** Scan the rest of the matrix (from `r = 0`, `c = 1`). If `matrix[r][c] == 0`,
 *      mark `matrix[r][0] = 0` and `matrix[0][c] = 0`.
 *    - **Step 3:** Iterate bottom-up/inward (from `r = 1`, `c = 1`). If `matrix[r][0] == 0` or `matrix[0][c] == 0`,
 *      set `matrix[r][c] = 0`.
 *    - **Step 4:** Zero out row 0 if `matrix[0][0] == 0`.
 *    - **Step 5:** Zero out column 0 if `firstColHasZero == true`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m * n) - Two complete linear passes across the matrix cells.
 * - Space: O(1) - Constant auxiliary space using a single boolean tracking flag.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Matrix:
 *   [1, 1, 1]
 *   [1, 0, 1]
 *   [1, 1, 1]
 * - Result:
 *   [1, 0, 1]
 *   [0, 0, 0]
 *   [1, 0, 1]
 *
 * VISUAL DRY RUN:
 *   - The zero at `(1, 1)` flags row `matrix[1][0] = 0` and column `matrix[0][1] = 0`.
 *   - Inner cell pass zeros out row 1 and column 1.
 *   - First row/column final handlers process flags to produce the correct transformed matrix.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why do we need the separate `firstColHasZero` boolean flag?
 *    (Because `matrix[0][0]` is shared as a flag for *both* row 0 and column 0, we cannot use it
 *    unambiguously for both without losing state. `firstColHasZero` protects column 0's flag state.)
 * 2. Why must we update the inner cells from top-left to bottom-right, but handle row 0 and col 0 last?
 *    (Updating inner cells first relies on the flags in row 0 and col 0. If we modified the marker headers first,
 *    we would corrupt the flags needed for the rest of the matrix.)
 */
public class P42_SetMatrixZeroes {

    public static void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean firstColHasZero = false;

        // Step 1: Scan matrix and use first row/col as marker flags
        for (int r = 0; r < m; r++) {
            if (matrix[r][0] == 0) {
                firstColHasZero = true;
            }

            for (int c = 1; c < n; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }

        // Step 2: Fill inner cells (from r=1, c=1) using the row and column flags
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }

        // Step 3: Handle the first row based on matrix[0][0]
        if (matrix[0][0] == 0) {
            for (int c = 0; c < n; c++) {
                matrix[0][c] = 0;
            }
        }

        // Step 4: Handle the first column based on firstColHasZero flag
        if (firstColHasZero) {
            for (int r = 0; r < m; r++) {
                matrix[r][0] = 0;
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        setZeroes(matrix);
        System.out.println("P42 Output: " + Arrays.deepToString(matrix));
        // Expected: [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
    }
}
```

</details>

### Debugging checkpoints

1. Log row and column boundaries before each layer.
2. Mark cells only after confirming they are still unvisited.
3. Test one row, one column, one cell, and rectangular dimensions.
4. Compare the grid after each rotation, traversal, or zero-marking pass.

---

## 5. GAME OF LIFE (LeetCode 289)

**Class:** `P43_GameOfLife`
**Source:** [`P43_GameOfLife.java`](P43_GameOfLife.java)
**Pattern:** Matrix / grid traversal

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[43 / 43] - GAME OF LIFE (LeetCode 289)

PROBLEM STATEMENT:
According to Wikipedia's article: "Conway's Game of Life is a zero-player game..."
Given a board of `m x n` integers representing cells where each cell is live (`1`) or dead (`0`),
update the board to its next state simultaneously according to the 4 classic rules:
1. Live cell with < 2 live neighbors dies (underpopulation).
2. Live cell with 2 or 3 live neighbors lives.
3. Live cell with > 3 live neighbors dies (overpopulation).
4. Dead cell with exactly 3 live neighbors becomes live (reproduction).
**Constraint:** Update the board **in-place** without creating a copy matrix.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Copy Matrix Approach:
   - Allocate a duplicate `m x n` matrix to compute next states without affecting current neighbor counts.
   - Valid, but violates the O(1) auxiliary space requirement.

2. Optimal Two-Bit State Encoding Approach (O(m * n) Time | O(1) Space):
   - **The Core Insight:** Since cell states update *simultaneously*, mutating a cell directly would
     ruin neighbor calculations for neighboring cells. We can solve this by encoding **two states**
     (Next State & Current State) into the same integer using 2 bits:
     - `0`: Dead -> Dead
     - `1`: Live -> Live
     - `2`: Live -> Dead
     - `3`: Dead -> Live
   - **Step 1:** Scan every cell, count its live neighbors (interpreting both `1` and `2` as previously alive),
     and assign encoded states `2` or `3` where transitions occur.
   - **Step 2:** Run a final decoding pass to convert all `2`s to `0`s and `3`s to `1`s.

COMPLEXITY:
- Time:  O(m * n) - Two linear passes over the grid (one for neighbor checking/encoding, one for decoding).
- Space: O(1) - In-place integer state encoding requires zero auxiliary matrix allocations.

EXAMPLE:
- Board:
  [0, 1, 0]
  [0, 0, 1]
  [1, 1, 1]
  [0, 0, 0]
- Expected Next State:
  [0, 0, 0]
  [1, 0, 1]
  [0, 1, 1]
  [0, 1, 0]

VISUAL DRY RUN:
  - Cell `(0, 1)` has 1 live neighbor -> dies underpopulation (encoded as state `2`).
  - Cell `(1, 0)` has 3 live neighbors -> reproduces (encoded as state `3`).
  - After the first pass, temporary states preserve original neighbor data.
  - The final pass decodes `2 -> 0` and `3 -> 1`, yielding the correct next board state.

CRITICAL THINKING CHECKPOINTS:
1. Why is direct mutation impossible without state encoding?
   (Because updating a cell's value from `1` to `0` prematurely would cause subsequent neighbor checks
   to read an incorrect lower live count, cascading into calculation errors.)
2. How do we distinguish between a cell that is *currently* alive versus one that *was* alive?
   (By checking `board[nr][nc] == 1 || board[nr][nc] == 2`, since both states signify that the cell
   was alive in the current generation.)

Step 1: Compute next states and encode them using state values 2 and 3
Rule 1 & 3: Live cell dies due to underpopulation or overpopulation
Rule 4: Dead cell becomes live due to reproduction
Step 2: Final pass to decode intermediate states into final 0 or 1
1 means currently alive; 2 means was alive but will die in next state
Expected: [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Cell `(0, 1)` has 1 live neighbor -> dies underpopulation (encoded as state `2`).
  - Cell `(1, 0)` has 3 live neighbors -> reproduces (encoded as state `3`).
  - After the first pass, temporary states preserve original neighbor data.
  - The final pass decodes `2 -> 0` and `3 -> 1`, yielding the correct next board state.

CRITICAL THINKING CHECKPOINTS:
1. Why is direct mutation impossible without state encoding?
   (Because updating a cell's value from `1` to `0` prematurely would cause subsequent neighbor checks
   to read an incorrect lower live count, cascading into calculation errors.)
2. How do we distinguish between a cell that is *currently* alive versus one that *was* alive?
   (By checking `board[nr][nc] == 1 || board[nr][nc] == 2`, since both states signify that the cell
   was alive in the current generation.)

Step 1: Compute next states and encode them using state values 2 and 3
Rule 1 & 3: Live cell dies due to underpopulation or overpopulation
Rule 4: Dead cell becomes live due to reproduction
Step 2: Final pass to decode intermediate states into final 0 or 1
1 means currently alive; 2 means was alive but will die in next state
Expected: [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]
```

#### Pattern lens

`grid before -> selected cell/boundary -> marked or rotated grid -> next boundary -> final grid`. Track row and column boundaries explicitly so no cell is processed twice.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(m * n) - Two linear passes over the grid (one for neighbor checking/encoding, one for decoding). |
| Space: O(1) - In-place integer state encoding requires zero auxiliary matrix allocations. |

### Exact solution code

<details>
<summary>Open `P43_GameOfLife.java`</summary>

```java
package DSA.Matrix;

import java.util.Arrays;

/**
 * ============================================================================
 * [43 / 43] - GAME OF LIFE (LeetCode 289)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * According to Wikipedia's article: "Conway's Game of Life is a zero-player game..."
 * Given a board of `m x n` integers representing cells where each cell is live (`1`) or dead (`0`),
 * update the board to its next state simultaneously according to the 4 classic rules:
 * 1. Live cell with < 2 live neighbors dies (underpopulation).
 * 2. Live cell with 2 or 3 live neighbors lives.
 * 3. Live cell with > 3 live neighbors dies (overpopulation).
 * 4. Dead cell with exactly 3 live neighbors becomes live (reproduction).
 * **Constraint:** Update the board **in-place** without creating a copy matrix.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Copy Matrix Approach:
 *    - Allocate a duplicate `m x n` matrix to compute next states without affecting current neighbor counts.
 *    - Valid, but violates the O(1) auxiliary space requirement.
 *
 * 2. Optimal Two-Bit State Encoding Approach (O(m * n) Time | O(1) Space):
 *    - **The Core Insight:** Since cell states update *simultaneously*, mutating a cell directly would
 *      ruin neighbor calculations for neighboring cells. We can solve this by encoding **two states**
 *      (Next State & Current State) into the same integer using 2 bits:
 *      - `0`: Dead -> Dead
 *      - `1`: Live -> Live
 *      - `2`: Live -> Dead
 *      - `3`: Dead -> Live
 *    - **Step 1:** Scan every cell, count its live neighbors (interpreting both `1` and `2` as previously alive),
 *      and assign encoded states `2` or `3` where transitions occur.
 *    - **Step 2:** Run a final decoding pass to convert all `2`s to `0`s and `3`s to `1`s.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(m * n) - Two linear passes over the grid (one for neighbor checking/encoding, one for decoding).
 * - Space: O(1) - In-place integer state encoding requires zero auxiliary matrix allocations.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Board:
 *   [0, 1, 0]
 *   [0, 0, 1]
 *   [1, 1, 1]
 *   [0, 0, 0]
 * - Expected Next State:
 *   [0, 0, 0]
 *   [1, 0, 1]
 *   [0, 1, 1]
 *   [0, 1, 0]
 *
 * VISUAL DRY RUN:
 *   - Cell `(0, 1)` has 1 live neighbor -> dies underpopulation (encoded as state `2`).
 *   - Cell `(1, 0)` has 3 live neighbors -> reproduces (encoded as state `3`).
 *   - After the first pass, temporary states preserve original neighbor data.
 *   - The final pass decodes `2 -> 0` and `3 -> 1`, yielding the correct next board state.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is direct mutation impossible without state encoding?
 *    (Because updating a cell's value from `1` to `0` prematurely would cause subsequent neighbor checks
 *    to read an incorrect lower live count, cascading into calculation errors.)
 * 2. How do we distinguish between a cell that is *currently* alive versus one that *was* alive?
 *    (By checking `board[nr][nc] == 1 || board[nr][nc] == 2`, since both states signify that the cell
 *    was alive in the current generation.)
 */
public class P43_GameOfLife {

    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            { 0, -1},          { 0, 1},
            { 1, -1}, { 1, 0}, { 1, 1}
    };

    public static void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        // Step 1: Compute next states and encode them using state values 2 and 3
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int liveNeighbors = countLiveNeighbors(board, r, c, m, n);

                if (board[r][c] == 1) {
                    // Rule 1 & 3: Live cell dies due to underpopulation or overpopulation
                    if (liveNeighbors < 2 || liveNeighbors > 3) {
                        board[r][c] = 2; // Transition: Live -> Dead
                    }
                } else {
                    // Rule 4: Dead cell becomes live due to reproduction
                    if (liveNeighbors == 3) {
                        board[r][c] = 3; // Transition: Dead -> Live
                    }
                }
            }
        }

        // Step 2: Final pass to decode intermediate states into final 0 or 1
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 2) {
                    board[r][c] = 0;
                } else if (board[r][c] == 3) {
                    board[r][c] = 1;
                }
            }
        }
    }

    private static int countLiveNeighbors(int[][] board, int r, int c, int m, int n) {
        int live = 0;
        for (int[] d : DIRECTIONS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                // 1 means currently alive; 2 means was alive but will die in next state
                if (board[nr][nc] == 1 || board[nr][nc] == 2) {
                    live++;
                }
            }
        }
        return live;
    }

    public static void main(String[] args) {
        int[][] board = {
                {0, 1, 0},
                {0, 0, 1},
                {1, 1, 1},
                {0, 0, 0}
        };
        gameOfLife(board);
        System.out.println("P43 Output: " + Arrays.deepToString(board));
        // Expected: [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]
    }
}
```

</details>

### Debugging checkpoints

1. Log row and column boundaries before each layer.
2. Mark cells only after confirming they are still unvisited.
3. Test one row, one column, one cell, and rectangular dimensions.
4. Compare the grid after each rotation, traversal, or zero-marking pass.

---
