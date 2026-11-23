# Stack Problems: Visual Problem Guide

This directory contains **8 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | VALID PARENTHESES (LeetCode 20) | [`P66_ValidParentheses.java`](P66_ValidParentheses.java) | Stack / monotonic stack |
| 2 | SIMPLIFY PATH (LeetCode 71) | [`P67_SimplifyPath.java`](P67_SimplifyPath.java) | Stack / monotonic stack |
| 3 | MIN Stack (LeetCode 155) | [`P68_MinStack.java`](P68_MinStack.java) | Stack / monotonic stack |
| 4 | EVALUATE REVERSE POLISH NOTATION (LeetCode 150) | [`P69_EvaluateReversePolishNotation.java`](P69_EvaluateReversePolishNotation.java) | Stack / monotonic stack |
| 5 | BASIC CALCULATOR (LeetCode 224) | [`P70_BasicCalculator.java`](P70_BasicCalculator.java) | Stack / monotonic stack |
| 6 | NEXT GREATER & PREVIOUS SMALLER ELEMENT (Monotonic Stack Foundation) | [`P71_NextGreaterPreviousSmallerElement.java`](P71_NextGreaterPreviousSmallerElement.java) | Stack / monotonic stack |
| 7 | LARGEST RECTANGLE IN HISTOGRAM (LeetCode 84) | [`P72_LargestRectangleInHistogram.java`](P72_LargestRectangleInHistogram.java) | Stack / monotonic stack |
| 8 | MAXIMUM OF MINIMUMS OF EVERY WINDOW SIZE | [`P73_FindMaximumOfMinimumsOfEveryWindowSize.java`](P73_FindMaximumOfMinimumsOfEveryWindowSize.java) | Stack / monotonic stack |

---

## 1. VALID PARENTHESES (LeetCode 20)

**Class:** `P66_ValidParentheses`
**Source:** [`P66_ValidParentheses.java`](P66_ValidParentheses.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[66 / 73] - VALID PARENTHESES (LeetCode 20)

PROBLEM STATEMENT:
Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`,
determine if the input string is valid.
An input string is valid if open brackets are closed by the same type of brackets and in the correct order.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / String Replacement Approach:
   - Repeatedly replace pairs like `"()"`, `"{}"`, and `"[]"` with empty strings until no more replacements can be made.
   - Inefficient: takes $O(n^2)$ or worse due to string allocation overhead on each iteration.

2. Optimal LIFO Stack with Expected Closer Push Approach (O(n) Time | O(n) Space):
   - **The Core Insight:** The most recently opened bracket must be the first one to close, which maps
     perfectly to a Last-In, First-Out (LIFO) stack data structure.
   - **Clean Trick:** Instead of pushing opening brackets and evaluating mapping lookups upon closing,
     **push the expected closing bracket** directly onto the stack whenever an opening bracket is encountered:
     - Encountering `'('` -> push `')'`
     - Encountering `'{'` -> push `'}'`
     - Encountering `'['` -> push `']'`
   - When encountering any closing bracket, check `stack.isEmpty() || stack.pop() != c`.
     This avoids verbose nested `if/switch` checks during the pop phase.

COMPLEXITY:
- Time:  O(n) - Single linear pass over the characters of string `s`.
- Space: O(n) - Stack stores unmatched expected closing brackets (at worst, $O(n)$ if all characters are openers).

EXAMPLE:
- String: `"()[]{}"`
- Expected Result: `true`

VISUAL DRY RUN (for `"()[]{}"`):
  - Character `'('` pushes `')'` onto the stack -> Stack: `[')']`.
  - Character `')'` pops stack and matches `'j'` -> Stack: `[]`.
  - Characters `'['`, `']'`, `'{'`, `'}'` process similarly.
  - At the end, the stack is empty and every closer matched successfully -> returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is checking `(s.length() & 1) == 1` an effective initial optimization?
   (A valid sequence of matched parentheses must always have an even length.
   If the string length is odd, it can never form complete pairs, so we can return `false` instantly.)
2. Why use `ArrayDeque` instead of `Stack` in Java?
   ( `ArrayDeque` is a more modern, efficient, and faster implementation of a LIFO stack than the legacy
   synchronized `Stack` class.)

Fast-fail: odd length strings can never have fully matched pairs
Push the expected closing counterpart onto the stack for opening brackets
For closing characters, verify stack is non-empty and top matches current char
The string is valid only if all opening brackets have been successfully matched and popped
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
VISUAL DRY RUN (for `"()[]{}"`):
  - Character `'('` pushes `')'` onto the stack -> Stack: `[')']`.
  - Character `')'` pops stack and matches `'j'` -> Stack: `[]`.
  - Characters `'['`, `']'`, `'{'`, `'}'` process similarly.
  - At the end, the stack is empty and every closer matched successfully -> returns `true`.

CRITICAL THINKING CHECKPOINTS:
1. Why is checking `(s.length() & 1) == 1` an effective initial optimization?
   (A valid sequence of matched parentheses must always have an even length.
   If the string length is odd, it can never form complete pairs, so we can return `false` instantly.)
2. Why use `ArrayDeque` instead of `Stack` in Java?
   ( `ArrayDeque` is a more modern, efficient, and faster implementation of a LIFO stack than the legacy
   synchronized `Stack` class.)

Fast-fail: odd length strings can never have fully matched pairs
Push the expected closing counterpart onto the stack for opening brackets
For closing characters, verify stack is non-empty and top matches current char
The string is valid only if all opening brackets have been successfully matched and popped
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass over the characters of string `s`. |
| Space: O(n) - Stack stores unmatched expected closing brackets (at worst, $O(n)$ if all characters are openers). |

### Exact solution code

<details>
<summary>Open `P66_ValidParentheses.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * [66 / 73] - VALID PARENTHESES (LeetCode 20)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`,
 * determine if the input string is valid.
 * An input string is valid if open brackets are closed by the same type of brackets and in the correct order.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / String Replacement Approach:
 *    - Repeatedly replace pairs like `"()"`, `"{}"`, and `"[]"` with empty strings until no more replacements can be made.
 *    - Inefficient: takes $O(n^2)$ or worse due to string allocation overhead on each iteration.
 *
 * 2. Optimal LIFO Stack with Expected Closer Push Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight:** The most recently opened bracket must be the first one to close, which maps
 *      perfectly to a Last-In, First-Out (LIFO) stack data structure.
 *    - **Clean Trick:** Instead of pushing opening brackets and evaluating mapping lookups upon closing,
 *      **push the expected closing bracket** directly onto the stack whenever an opening bracket is encountered:
 *      - Encountering `'('` -> push `')'`
 *      - Encountering `'{'` -> push `'}'`
 *      - Encountering `'['` -> push `']'`
 *    - When encountering any closing bracket, check `stack.isEmpty() || stack.pop() != c`.
 *      This avoids verbose nested `if/switch` checks during the pop phase.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass over the characters of string `s`.
 * - Space: O(n) - Stack stores unmatched expected closing brackets (at worst, $O(n)$ if all characters are openers).
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - String: `"()[]{}"`
 * - Expected Result: `true`
 *
 * VISUAL DRY RUN (for `"()[]{}"`):
 *   - Character `'('` pushes `')'` onto the stack -> Stack: `[')']`.
 *   - Character `')'` pops stack and matches `'j'` -> Stack: `[]`.
 *   - Characters `'['`, `']'`, `'{'`, `'}'` process similarly.
 *   - At the end, the stack is empty and every closer matched successfully -> returns `true`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is checking `(s.length() & 1) == 1` an effective initial optimization?
 *    (A valid sequence of matched parentheses must always have an even length.
 *    If the string length is odd, it can never form complete pairs, so we can return `false` instantly.)
 * 2. Why use `ArrayDeque` instead of `Stack` in Java?
 *    ( `ArrayDeque` is a more modern, efficient, and faster implementation of a LIFO stack than the legacy
 *    synchronized `Stack` class.)
 */
public class P66_ValidParentheses {

    public static boolean isValid(String s) {
        // Fast-fail: odd length strings can never have fully matched pairs
        if (s == null || (s.length() & 1) == 1) return false;

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // Push the expected closing counterpart onto the stack for opening brackets
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                // For closing characters, verify stack is non-empty and top matches current char
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }

        // The string is valid only if all opening brackets have been successfully matched and popped
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("P66 Output ( ()[]{} ): " + isValid("()[]{}")); // Expected: true
        System.out.println("P66 Output ( (] ):     " + isValid("(]"));     // Expected: false
        System.out.println("P66 Output ( ([]) ):   " + isValid("([])"));   // Expected: true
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

## 2. SIMPLIFY PATH (LeetCode 71)

**Class:** `P67_SimplifyPath`
**Source:** [`P67_SimplifyPath.java`](P67_SimplifyPath.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[67 / 73] - SIMPLIFY PATH (LeetCode 71)

PROBLEM STATEMENT:
Given an absolute path for a Unix-style file system (starting with a slash `'/'`),
convert it to the simplified canonical path.
- A single period `'.'` represents the current directory (ignore).
- A double period `'..'` means moving up one directory level (pop from the stack).
- Multiple consecutive slashes `'//'` are treated as a single slash `'/'`.
- The canonical path must start with a single slash, and have no trailing slashes (unless it's just root `'/'`).

INTERVIEW INTUITION & EVOLUTION:
1. Naive / String Mutation Approach:
   - Search and replace relative tokens like `"/./"` or `"/../"` in-place using string operations.
   - Inefficient: prone to edge cases, complicated index tracking, and high string reallocation overhead.

2. Optimal Stack Token Parsing Approach (O(n) Time | O(n) Space):
   - **The Core Insight:** File system directory hierarchies follow a nested, LIFO (Last-In, First-Out) structure.
     We can tokenize the path by splitting it across `'/'`.
   - **Step 1:** Split the path string using `path.split("/")`.
   - **Step 2:** Iterate through each token:
     - If token is empty `""` (from consecutive slashes) or `"."`, ignore it.
     - If token is `".."`, pop the previous valid directory from the stack if the stack is non-empty.
     - Any other valid directory name is pushed onto the stack.
   - **Step 3:** Reconstruct the canonical path by draining the stack from bottom to top using `pollLast()`.

COMPLEXITY:
- Time:  O(n) - Linear pass to split the string tokens and process them through the stack.
- Space: O(n) - Stack storage and string builder allocations proportional to the number of path tokens.

EXAMPLE:
- Path: `"/home/user/Documents/../Pictures"`
- Expected Canonical Path: `"/home/user/Pictures"`

VISUAL DRY RUN (for `"/home/"`):
  - Tokens extracted: `["", "home", ""]`.
  - Empty tokens are skipped; `"home"` is pushed onto the stack -> Stack: `["home"]`.
  - Reconstructed with a leading slash -> `"/home"`.

CRITICAL THINKING CHECKPOINTS:
1. How does the stack handle an excessive number of parent directory jumps (e.g., `"/../"` from root)?
   (The guard condition `!stack.isEmpty()` prevents popping when the stack is already empty,
   correctly keeping the path anchored at the root directory `"/"`.)
2. Why do we traverse the stack using `pollLast()` instead of standard pops?
   (Because a stack pushes newer directories onto the top, draining it from bottom to top ensures
   we reconstruct the path in correct chronological order from root downwards.)

Ignore current directory markers and empty segments from multiple consecutive slashes
Double period moves up a directory level (pop from stack if not already at root)
Valid directory name; push onto stack
If stack is empty, we are at the root directory
Traverse from the bottom of the stack to the top to preserve chronological path order
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "home"

index : 0 1 2 3
value : h o m e
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `"/home/"`):
  - Tokens extracted: `["", "home", ""]`.
  - Empty tokens are skipped; `"home"` is pushed onto the stack -> Stack: `["home"]`.
  - Reconstructed with a leading slash -> `"/home"`.

CRITICAL THINKING CHECKPOINTS:
1. How does the stack handle an excessive number of parent directory jumps (e.g., `"/../"` from root)?
   (The guard condition `!stack.isEmpty()` prevents popping when the stack is already empty,
   correctly keeping the path anchored at the root directory `"/"`.)
2. Why do we traverse the stack using `pollLast()` instead of standard pops?
   (Because a stack pushes newer directories onto the top, draining it from bottom to top ensures
   we reconstruct the path in correct chronological order from root downwards.)

Ignore current directory markers and empty segments from multiple consecutive slashes
Double period moves up a directory level (pop from stack if not already at root)
Valid directory name; push onto stack
If stack is empty, we are at the root directory
Traverse from the bottom of the stack to the top to preserve chronological path order
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Linear pass to split the string tokens and process them through the stack. |
| Space: O(n) - Stack storage and string builder allocations proportional to the number of path tokens. |

### Exact solution code

<details>
<summary>Open `P67_SimplifyPath.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * [67 / 73] - SIMPLIFY PATH (LeetCode 71)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an absolute path for a Unix-style file system (starting with a slash `'/'`),
 * convert it to the simplified canonical path.
 * - A single period `'.'` represents the current directory (ignore).
 * - A double period `'..'` means moving up one directory level (pop from the stack).
 * - Multiple consecutive slashes `'//'` are treated as a single slash `'/'`.
 * - The canonical path must start with a single slash, and have no trailing slashes (unless it's just root `'/'`).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / String Mutation Approach:
 *    - Search and replace relative tokens like `"/./"` or `"/../"` in-place using string operations.
 *    - Inefficient: prone to edge cases, complicated index tracking, and high string reallocation overhead.
 *
 * 2. Optimal Stack Token Parsing Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight:** File system directory hierarchies follow a nested, LIFO (Last-In, First-Out) structure.
 *      We can tokenize the path by splitting it across `'/'`.
 *    - **Step 1:** Split the path string using `path.split("/")`.
 *    - **Step 2:** Iterate through each token:
 *      - If token is empty `""` (from consecutive slashes) or `"."`, ignore it.
 *      - If token is `".."`, pop the previous valid directory from the stack if the stack is non-empty.
 *      - Any other valid directory name is pushed onto the stack.
 *    - **Step 3:** Reconstruct the canonical path by draining the stack from bottom to top using `pollLast()`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Linear pass to split the string tokens and process them through the stack.
 * - Space: O(n) - Stack storage and string builder allocations proportional to the number of path tokens.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Path: `"/home/user/Documents/../Pictures"`
 * - Expected Canonical Path: `"/home/user/Pictures"`
 *
 * VISUAL DRY RUN (for `"/home/"`):
 *   - Tokens extracted: `["", "home", ""]`.
 *   - Empty tokens are skipped; `"home"` is pushed onto the stack -> Stack: `["home"]`.
 *   - Reconstructed with a leading slash -> `"/home"`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. How does the stack handle an excessive number of parent directory jumps (e.g., `"/../"` from root)?
 *    (The guard condition `!stack.isEmpty()` prevents popping when the stack is already empty,
 *    correctly keeping the path anchored at the root directory `"/"`.)
 * 2. Why do we traverse the stack using `pollLast()` instead of standard pops?
 *    (Because a stack pushes newer directories onto the top, draining it from bottom to top ensures
 *    we reconstruct the path in correct chronological order from root downwards.)
 */
public class P67_SimplifyPath {

    public static String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        String[] tokens = path.split("/");

        for (String token : tokens) {
            // Ignore current directory markers and empty segments from multiple consecutive slashes
            if (token.isEmpty() || token.equals(".")) {
                continue;
            }
            // Double period moves up a directory level (pop from stack if not already at root)
            if (token.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // Valid directory name; push onto stack
                stack.push(token);
            }
        }

        // If stack is empty, we are at the root directory
        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder sb = new StringBuilder();
        // Traverse from the bottom of the stack to the top to preserve chronological path order
        while (!stack.isEmpty()) {
            sb.append("/").append(stack.pollLast());
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("P67 Output: " + simplifyPath("/home/"));               // Expected: "/home"
        System.out.println("P67 Output: " + simplifyPath("/home//foo/"));           // Expected: "/home/foo"
        System.out.println("P67 Output: " + simplifyPath("/home/user/Documents/../Pictures")); // Expected: "/home/user/Pictures"
        System.out.println("P67 Output: " + simplifyPath("/../"));                  // Expected: "/"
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

## 3. MIN Stack (LeetCode 155)

**Class:** `P68_MinStack`
**Source:** [`P68_MinStack.java`](P68_MinStack.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[68 / 73] - MIN Stack (LeetCode 155)

PROBLEM STATEMENT:
Design a stack that supports `push`, `pop`, `top`, and retrieving the minimum
element in **constant time O(1)**.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Auxiliary Stack Approach:
   - Maintain a second companion `minStack` where each entry stores the minimum value up to that height.
   - Valid and straightforward, but uses extra memory for a secondary stack.

2. Optimal Single Stack with Difference Encoding Approach (O(1) Time | O(n) Space):
   - **The Core Insight:** Instead of maintaining a separate stack, we can encode the difference between
     the incoming value and the current minimum directly into the primary stack (`val - min`).
   - **Push Logic:**
     - If the stack is empty, push `0L` and set `min = val`.
     - Otherwise, push the difference `(long) val - min`. If `val < min`, update `min = val`.
   - **Pop Logic:**
     - If the popped difference is negative (`diff < 0`), it indicates that a new minimum was introduced.
       We restore the previous minimum via `min = min - diff`.
   - **Top Logic:**
     - If the top difference is negative, the top element is the current `min`.
     - Otherwise, the actual value is `min + diff`.

COMPLEXITY:
- Time:  O(1) constant time complexity for all operations (`push`, `pop`, `top`, `getMin`).
- Space: O(n) worst-case storage space to maintain the primary stack elements.

EXAMPLE:
- Operations: `push(-2)`, `push(0)`, `push(-3)`, `getMin()`, `pop()`, `top()`, `getMin()`
- Expected Outputs: `-3`, `0`, `-2`

VISUAL DRY RUN:
  - Push `-2` -> stack has diff `0`, `min = -2`.
  - Push `0` -> difference `0 - (-2) = 2`, `min` remains `-2`.
  - Push `-3` -> difference `-3 - (-2) = -1` (negative, so new min), `min` updates to `-3`.
  - `getMin()` returns `-3`.
  - `pop()` pops `-1` (negative), restores previous `min = -3 - (-1) = -2`.
  - `top()` returns `0`, `getMin()` returns `-2`.

CRITICAL THINKING CHECKPOINTS:
1. Why use `long` primitives for stack storage when the problem specifies standard `int` values?
   (Using `long` prevents potential integer overflow/underflow issues when calculating differences `val - min`
   if `val` and `min` reside near opposite ends of the 32-bit integer range.)
2. How does difference encoding save space compared to a two-stack approach?
   (It eliminates the overhead of managing synchronized node allocations in a secondary collection
   while packing metadata seamlessly into existing stack elements.)

Store the difference between val and current min
If diff is negative, this element was a new minimum; restore the previous min
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN:
  - Push `-2` -> stack has diff `0`, `min = -2`.
  - Push `0` -> difference `0 - (-2) = 2`, `min` remains `-2`.
  - Push `-3` -> difference `-3 - (-2) = -1` (negative, so new min), `min` updates to `-3`.
  - `getMin()` returns `-3`.
  - `pop()` pops `-1` (negative), restores previous `min = -3 - (-1) = -2`.
  - `top()` returns `0`, `getMin()` returns `-2`.

CRITICAL THINKING CHECKPOINTS:
1. Why use `long` primitives for stack storage when the problem specifies standard `int` values?
   (Using `long` prevents potential integer overflow/underflow issues when calculating differences `val - min`
   if `val` and `min` reside near opposite ends of the 32-bit integer range.)
2. How does difference encoding save space compared to a two-stack approach?
   (It eliminates the overhead of managing synchronized node allocations in a secondary collection
   while packing metadata seamlessly into existing stack elements.)

Store the difference between val and current min
If diff is negative, this element was a new minimum; restore the previous min
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(1) constant time complexity for all operations (`push`, `pop`, `top`, `getMin`). |
| Space: O(n) worst-case storage space to maintain the primary stack elements. |

### Exact solution code

<details>
<summary>Open `P68_MinStack.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * [68 / 73] - MIN Stack (LeetCode 155)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Design a stack that supports `push`, `pop`, `top`, and retrieving the minimum
 * element in **constant time O(1)**.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Auxiliary Stack Approach:
 *    - Maintain a second companion `minStack` where each entry stores the minimum value up to that height.
 *    - Valid and straightforward, but uses extra memory for a secondary stack.
 *
 * 2. Optimal Single Stack with Difference Encoding Approach (O(1) Time | O(n) Space):
 *    - **The Core Insight:** Instead of maintaining a separate stack, we can encode the difference between
 *      the incoming value and the current minimum directly into the primary stack (`val - min`).
 *    - **Push Logic:**
 *      - If the stack is empty, push `0L` and set `min = val`.
 *      - Otherwise, push the difference `(long) val - min`. If `val < min`, update `min = val`.
 *    - **Pop Logic:**
 *      - If the popped difference is negative (`diff < 0`), it indicates that a new minimum was introduced.
 *        We restore the previous minimum via `min = min - diff`.
 *    - **Top Logic:**
 *      - If the top difference is negative, the top element is the current `min`.
 *      - Otherwise, the actual value is `min + diff`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(1) constant time complexity for all operations (`push`, `pop`, `top`, `getMin`).
 * - Space: O(n) worst-case storage space to maintain the primary stack elements.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Operations: `push(-2)`, `push(0)`, `push(-3)`, `getMin()`, `pop()`, `top()`, `getMin()`
 * - Expected Outputs: `-3`, `0`, `-2`
 *
 * VISUAL DRY RUN:
 *   - Push `-2` -> stack has diff `0`, `min = -2`.
 *   - Push `0` -> difference `0 - (-2) = 2`, `min` remains `-2`.
 *   - Push `-3` -> difference `-3 - (-2) = -1` (negative, so new min), `min` updates to `-3`.
 *   - `getMin()` returns `-3`.
 *   - `pop()` pops `-1` (negative), restores previous `min = -3 - (-1) = -2`.
 *   - `top()` returns `0`, `getMin()` returns `-2`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why use `long` primitives for stack storage when the problem specifies standard `int` values?
 *    (Using `long` prevents potential integer overflow/underflow issues when calculating differences `val - min`
 *    if `val` and `min` reside near opposite ends of the 32-bit integer range.)
 * 2. How does difference encoding save space compared to a two-stack approach?
 *    (It eliminates the overhead of managing synchronized node allocations in a secondary collection
 *    while packing metadata seamlessly into existing stack elements.)
 */
public class P68_MinStack {

    static class MinStack {
        private final Deque<Long> stack;
        private long min;

        public MinStack() {
            stack = new ArrayDeque<>();
        }

        public void push(int val) {
            if (stack.isEmpty()) {
                stack.push(0L);
                min = val;
            } else {
                // Store the difference between val and current min
                stack.push((long) val - min);
                if (val < min) {
                    min = val; // Record the new minimum
                }
            }
        }

        public void pop() {
            if (stack.isEmpty()) return;
            long diff = stack.pop();
            // If diff is negative, this element was a new minimum; restore the previous min
            if (diff < 0) {
                min = min - diff;
            }
        }

        public int top() {
            long diff = stack.peek();
            if (diff < 0) {
                return (int) min;
            }
            return (int) (min + diff);
        }

        public int getMin() {
            return (int) min;
        }
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println("getMin: " + minStack.getMin()); // Expected: -3
        minStack.pop();
        System.out.println("top:    " + minStack.top());    // Expected: 0
        System.out.println("getMin: " + minStack.getMin()); // Expected: -2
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

## 4. EVALUATE REVERSE POLISH NOTATION (LeetCode 150)

**Class:** `P69_EvaluateReversePolishNotation`
**Source:** [`P69_EvaluateReversePolishNotation.java`](P69_EvaluateReversePolishNotation.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[69 / 73] - EVALUATE REVERSE POLISH NOTATION (LeetCode 150)

PROBLEM STATEMENT:
Evaluate the value of an arithmetic expression in Reverse Polish Notation (RPN).
Valid operators are `+`, `-`, `*`, and `/`. Each operand may be an integer or another expression.
Note that division between two integers always truncates toward zero.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Recursive Evaluation Approach:
   - Parse the expression tree recursively or evaluate strings by searching for operators.
   - Inefficient: incurs repeated string parsing and high overhead compared to a linear stack pass.

2. Optimal LIFO Operand Stack Approach (O(n) Time | O(n) Space):
   - **The Core Insight:** Postfix (RPN) expressions inherently resolve operands before operators,
     matching the Last-In, First-Out (LIFO) behavior of a stack.
   - **Step 1:** Scan the tokens array from left to right.
   - **Step 2:** If the token is a number, parse it and push it onto the stack.
   - **Step 3:** If the token is an operator, pop the **second operand (`b`)** first,
     then pop the **first operand (`a`)**, compute the result of `a op b`, and push the result back onto the stack.
   - *Crucial Detail:* Order matters strictly for subtraction and division (`a - b` and `a / b`).

COMPLEXITY:
- Time:  O(n) - Single linear pass over the list of expression tokens.
- Space: O(n) - Stack stores operands proportional to the number of tokens.

EXAMPLE:
- Tokens: `["2", "1", "+", "3", "*"]`
- Expected Value: `9` (corresponding to `(2 + 1) * 3`)

VISUAL DRY RUN (for `["2", "1", "+", "3", "*"]`):
  - Push `2` -> Stack: `[2]`
  - Push `1` -> Stack: `[2, 1]`
  - Operator `'+'` pops `1` (`b`) and `2` (`a`), computes `2 + 1 = 3`, and pushes `3` -> Stack: `[3]`
  - Push `3` -> Stack: `[3, 3]`
  - Operator `'*'` pops `3` (`b`) and `3` (`a`), computes `3 * 3 = 9`, and pushes `9` -> Stack: `[9]`
  - Returns final stack top: `9`.

CRITICAL THINKING CHECKPOINTS:
1. Why must `b` be popped *before* `a` for non-commutative operations like `-` and `/`?
   (Because elements are popped from the top of the stack in reverse order of how they were pushed.
   The top element corresponds to the right-hand operand (`b`), and the element beneath it is the left-hand operand (`a`).)
2. Does standard integer division in Java truncate toward zero automatically?
   (Yes, integer division (`/`) in Java truncates toward zero by default, matching the problem requirements.)

Addition is commutative; order of pops doesn't affect result
Order matters: pop b (right operand) first, then a (left operand)
Order matters: pop b (divisor) first, then a (dividend)
If token is a numeric operand, parse and push onto stack
The final evaluated result remains at the top of the stack
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `["2", "1", "+", "3", "*"]`):
  - Push `2` -> Stack: `[2]`
  - Push `1` -> Stack: `[2, 1]`
  - Operator `'+'` pops `1` (`b`) and `2` (`a`), computes `2 + 1 = 3`, and pushes `3` -> Stack: `[3]`
  - Push `3` -> Stack: `[3, 3]`
  - Operator `'*'` pops `3` (`b`) and `3` (`a`), computes `3 * 3 = 9`, and pushes `9` -> Stack: `[9]`
  - Returns final stack top: `9`.

CRITICAL THINKING CHECKPOINTS:
1. Why must `b` be popped *before* `a` for non-commutative operations like `-` and `/`?
   (Because elements are popped from the top of the stack in reverse order of how they were pushed.
   The top element corresponds to the right-hand operand (`b`), and the element beneath it is the left-hand operand (`a`).)
2. Does standard integer division in Java truncate toward zero automatically?
   (Yes, integer division (`/`) in Java truncates toward zero by default, matching the problem requirements.)

Addition is commutative; order of pops doesn't affect result
Order matters: pop b (right operand) first, then a (left operand)
Order matters: pop b (divisor) first, then a (dividend)
If token is a numeric operand, parse and push onto stack
The final evaluated result remains at the top of the stack
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass over the list of expression tokens. |
| Space: O(n) - Stack stores operands proportional to the number of tokens. |

### Exact solution code

<details>
<summary>Open `P69_EvaluateReversePolishNotation.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * [69 / 73] - EVALUATE REVERSE POLISH NOTATION (LeetCode 150)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Evaluate the value of an arithmetic expression in Reverse Polish Notation (RPN).
 * Valid operators are `+`, `-`, `*`, and `/`. Each operand may be an integer or another expression.
 * Note that division between two integers always truncates toward zero.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Recursive Evaluation Approach:
 *    - Parse the expression tree recursively or evaluate strings by searching for operators.
 *    - Inefficient: incurs repeated string parsing and high overhead compared to a linear stack pass.
 *
 * 2. Optimal LIFO Operand Stack Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight:** Postfix (RPN) expressions inherently resolve operands before operators,
 *      matching the Last-In, First-Out (LIFO) behavior of a stack.
 *    - **Step 1:** Scan the tokens array from left to right.
 *    - **Step 2:** If the token is a number, parse it and push it onto the stack.
 *    - **Step 3:** If the token is an operator, pop the **second operand (`b`)** first,
 *      then pop the **first operand (`a`)**, compute the result of `a op b`, and push the result back onto the stack.
 *    - *Crucial Detail:* Order matters strictly for subtraction and division (`a - b` and `a / b`).
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass over the list of expression tokens.
 * - Space: O(n) - Stack stores operands proportional to the number of tokens.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Tokens: `["2", "1", "+", "3", "*"]`
 * - Expected Value: `9` (corresponding to `(2 + 1) * 3`)
 *
 * VISUAL DRY RUN (for `["2", "1", "+", "3", "*"]`):
 *   - Push `2` -> Stack: `[2]`
 *   - Push `1` -> Stack: `[2, 1]`
 *   - Operator `'+'` pops `1` (`b`) and `2` (`a`), computes `2 + 1 = 3`, and pushes `3` -> Stack: `[3]`
 *   - Push `3` -> Stack: `[3, 3]`
 *   - Operator `'*'` pops `3` (`b`) and `3` (`a`), computes `3 * 3 = 9`, and pushes `9` -> Stack: `[9]`
 *   - Returns final stack top: `9`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why must `b` be popped *before* `a` for non-commutative operations like `-` and `/`?
 *    (Because elements are popped from the top of the stack in reverse order of how they were pushed.
 *    The top element corresponds to the right-hand operand (`b`), and the element beneath it is the left-hand operand (`a`).)
 * 2. Does standard integer division in Java truncate toward zero automatically?
 *    (Yes, integer division (`/`) in Java truncates toward zero by default, matching the problem requirements.)
 */
public class P69_EvaluateReversePolishNotation {

    public static int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            switch (token) {
                case "+":
                    // Addition is commutative; order of pops doesn't affect result
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-": {
                    // Order matters: pop b (right operand) first, then a (left operand)
                    int b = stack.pop();
                    int a = stack.pop();
                    stack.push(a - b);
                    break;
                }
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/": {
                    // Order matters: pop b (divisor) first, then a (dividend)
                    int b = stack.pop();
                    int a = stack.pop();
                    stack.push(a / b);
                    break;
                }
                default:
                    // If token is a numeric operand, parse and push onto stack
                    stack.push(Integer.parseInt(token));
                    break;
            }
        }

        // The final evaluated result remains at the top of the stack
        return stack.pop();
    }

    public static void main(String[] args) {
        String[] tokens1 = {"2", "1", "+", "3", "*"};
        System.out.println("P69 Output (Test 1): " + evalRPN(tokens1)); // Expected: 9 ((2 + 1) * 3)

        String[] tokens2 = {"4", "13", "5", "/", "+"};
        System.out.println("P69 Output (Test 2): " + evalRPN(tokens2)); // Expected: 6 (4 + (13 / 5))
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

## 5. BASIC CALCULATOR (LeetCode 224)

**Class:** `P70_BasicCalculator`
**Source:** [`P70_BasicCalculator.java`](P70_BasicCalculator.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[70 / 73] - BASIC CALCULATOR (LeetCode 224)

PROBLEM STATEMENT:
Given a string `s` representing a valid expression containing `'('`, `')'`, `'+'`, `'-'`,
non-negative integers, and spaces, implement a basic calculator to evaluate it.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Shunting-Yard or Recursion Approach:
   - Convert infix expression to postfix (RPN) or use recursive descent parsing.
   - Valid, but introduces heavy overhead since this specific calculator only contains `+`, `-`, and parentheses
     (meaning all operations have equal precedence).

2. Optimal Single-Pass State Stack Approach (O(n) Time | O(n) Space):
   - **The Core Insight:** Parentheses act as sign distributors. For example, `-(a + b - c)` expands to `-a - b + c`.
   - We can evaluate the expression on the fly with a single pass using three state variables: `result`, `sign` (+1 or -1), and `num`.
   - **Digits:** Accumulate multi-digit numbers via `num = num * 10 + (c - '0')`.
   - **Operators (`+`, `-`):** Commit the accumulated number to `result`, update `sign`, and reset `num`.
   - **Opening Parenthesis (`(`):** Push the current accumulated `result` and active `sign` onto the stack,
     then reset `result = 0` and `sign = 1` to evaluate the inner sub-expression.
   - **Closing Parenthesis (`)`):** Commit the final number, multiply by the popped parent `sign`, and add the popped prior `result`.

COMPLEXITY:
- Time:  O(n) - Single linear pass through the characters of string `s`.
- Space: O(n) - Stack depth is bounded by the maximum nesting level of parentheses.

EXAMPLE:
- Expression: `"(1 + (4 + 5 + 2) - 3) + (6 + 8)"`
- Expected Value: `23`

VISUAL DRY RUN (for `"1 + 1"`):
  - Read `'1'` -> `num = 1`.
  - Read `'+'` -> commits `result += 1 * 1` (result = 1), sets `sign = 1`, `num = 0`.
  - Read `'1'` -> `num = 1`.
  - End of loop commits remaining `sign * num` (`+1 * 1 = 1`), total result = `2`. Returns `2`.

CRITICAL THINKING CHECKPOINTS:
1. Why don't we need operator precedence handling (like multiplication/division) for this problem?
   (Because LeetCode 224 restricts operations strictly to addition, subtraction, and parentheses,
   all operators share the exact same precedence, allowing left-to-right evaluation.)
2. What purpose do the stacked `sign` and `result` values serve when entering a parenthesis block?
   (They act as a snapshot checkpoint, preserving the outer context so that when the sub-expression inside
   the parentheses finishes evaluating, it can be correctly integrated back into the running total.)

Build multi-digit numbers incrementally
Push current result and active sign onto stack as a state checkpoint
Add any remaining trailing number to the final result
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `"1 + 1"`):
  - Read `'1'` -> `num = 1`.
  - Read `'+'` -> commits `result += 1 * 1` (result = 1), sets `sign = 1`, `num = 0`.
  - Read `'1'` -> `num = 1`.
  - End of loop commits remaining `sign * num` (`+1 * 1 = 1`), total result = `2`. Returns `2`.

CRITICAL THINKING CHECKPOINTS:
1. Why don't we need operator precedence handling (like multiplication/division) for this problem?
   (Because LeetCode 224 restricts operations strictly to addition, subtraction, and parentheses,
   all operators share the exact same precedence, allowing left-to-right evaluation.)
2. What purpose do the stacked `sign` and `result` values serve when entering a parenthesis block?
   (They act as a snapshot checkpoint, preserving the outer context so that when the sub-expression inside
   the parentheses finishes evaluating, it can be correctly integrated back into the running total.)

Build multi-digit numbers incrementally
Push current result and active sign onto stack as a state checkpoint
Add any remaining trailing number to the final result
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Single linear pass through the characters of string `s`. |
| Space: O(n) - Stack depth is bounded by the maximum nesting level of parentheses. |

### Exact solution code

<details>
<summary>Open `P70_BasicCalculator.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * [70 / 73] - BASIC CALCULATOR (LeetCode 224)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given a string `s` representing a valid expression containing `'('`, `')'`, `'+'`, `'-'`,
 * non-negative integers, and spaces, implement a basic calculator to evaluate it.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Shunting-Yard or Recursion Approach:
 *    - Convert infix expression to postfix (RPN) or use recursive descent parsing.
 *    - Valid, but introduces heavy overhead since this specific calculator only contains `+`, `-`, and parentheses
 *      (meaning all operations have equal precedence).
 *
 * 2. Optimal Single-Pass State Stack Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight:** Parentheses act as sign distributors. For example, `-(a + b - c)` expands to `-a - b + c`.
 *    - We can evaluate the expression on the fly with a single pass using three state variables: `result`, `sign` (+1 or -1), and `num`.
 *    - **Digits:** Accumulate multi-digit numbers via `num = num * 10 + (c - '0')`.
 *    - **Operators (`+`, `-`):** Commit the accumulated number to `result`, update `sign`, and reset `num`.
 *    - **Opening Parenthesis (`(`):** Push the current accumulated `result` and active `sign` onto the stack,
 *      then reset `result = 0` and `sign = 1` to evaluate the inner sub-expression.
 *    - **Closing Parenthesis (`)`):** Commit the final number, multiply by the popped parent `sign`, and add the popped prior `result`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Single linear pass through the characters of string `s`.
 * - Space: O(n) - Stack depth is bounded by the maximum nesting level of parentheses.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Expression: `"(1 + (4 + 5 + 2) - 3) + (6 + 8)"`
 * - Expected Value: `23`
 *
 * VISUAL DRY RUN (for `"1 + 1"`):
 *   - Read `'1'` -> `num = 1`.
 *   - Read `'+'` -> commits `result += 1 * 1` (result = 1), sets `sign = 1`, `num = 0`.
 *   - Read `'1'` -> `num = 1`.
 *   - End of loop commits remaining `sign * num` (`+1 * 1 = 1`), total result = `2`. Returns `2`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why don't we need operator precedence handling (like multiplication/division) for this problem?
 *    (Because LeetCode 224 restricts operations strictly to addition, subtraction, and parentheses,
 *    all operators share the exact same precedence, allowing left-to-right evaluation.)
 * 2. What purpose do the stacked `sign` and `result` values serve when entering a parenthesis block?
 *    (They act as a snapshot checkpoint, preserving the outer context so that when the sub-expression inside
 *    the parentheses finishes evaluating, it can be correctly integrated back into the running total.)
 */
public class P70_BasicCalculator {

    public static int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int num = 0;
        int sign = 1; // Tracks current operation sign (+1 for addition, -1 for subtraction)

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                // Build multi-digit numbers incrementally
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                // Push current result and active sign onto stack as a state checkpoint
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                num = 0;
                result *= stack.pop(); // Multiply by the sign that preceded the parenthesis block
                result += stack.pop(); // Add the accumulated result from before the parenthesis block
            }
        }

        // Add any remaining trailing number to the final result
        result += sign * num;
        return result;
    }

    public static void main(String[] args) {
        System.out.println("P70 Output (1 + 1):           " + calculate("1 + 1"));             // Expected: 2
        System.out.println("P70 Output ( 2-1 + 2 ):       " + calculate(" 2-1 + 2 "));         // Expected: 3
        System.out.println("P70 Output ((1+(4+5+2)-3)+(6+8)): " + calculate("(1+(4+5+2)-3)+(6+8)")); // Expected: 23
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

## 6. NEXT GREATER & PREVIOUS SMALLER ELEMENT (Monotonic Stack Foundation)

**Class:** `P71_NextGreaterPreviousSmallerElement`
**Source:** [`P71_NextGreaterPreviousSmallerElement.java`](P71_NextGreaterPreviousSmallerElement.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[71 / 73] - NEXT GREATER & PREVIOUS SMALLER ELEMENT (Monotonic Stack Foundation)

PROBLEM:
  Given an array nums:
  1. Find the Next Greater Element (NGE) for each position (index or -1).
  2. Find the Previous Smaller Element (PSE) for each position (index or -1).

INTERVIEW INTUITION & "AHA!" MOMENT:
  - Monotonic Stack Concept:
    A stack that maintains elements in either monotonically increasing or decreasing order.
  - Next Greater Element (Decreasing Stack from Right to Left):
    Traverse right-to-left. Pop all elements `<= nums[i]` because `nums[i]` is closer
    and larger, completely shadowing them for any future elements to the left.
    Top of stack is now the next greater element!
  - Previous Smaller Element (Increasing Stack from Left to Right):
    Traverse left-to-right. Pop all elements `>= nums[i]`. Top of stack is the
    previous smaller element.

COMPLEXITY:
  - Time:  O(n) - Each element is pushed and popped at most once.
  - Space: O(n) - Monotonic stack auxiliary memory.


EXAMPLE:
  The first main nums=[4,5,2,10,8]; expected NGE=[5,10,10,-1,-1] and PSE indices=[-1,0,-1,2,2].

VISUAL DRY RUN:
  NGE monotonic stack: 4 waits, 5 resolves 4->5; 2 waits; 10 resolves 2 and 5 ->10;
  8 waits, so unresolved 10,8 become -1. PSE increasing stack yields indices [-1,0,-1,2,2].
CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Returns array of values representing Next Greater Element (-1 if none)
Returns array of indices representing Previous Smaller Element (-1 if none)
Expected NGE: [5, 10, 10, -1, -1]
Expected PSE indices: [-1, 0, -1, 2, 2]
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
  NGE monotonic stack: 4 waits, 5 resolves 4->5; 2 waits; 10 resolves 2 and 5 ->10;
  8 waits, so unresolved 10,8 become -1. PSE increasing stack yields indices [-1,0,-1,2,2].
CRITICAL THINKING CHECKPOINTS:
  1. Before coding, what would the brute-force solution do, and where does it repeat work?
  2. What invariant must remain true after every loop iteration?
  3. Why is each pointer/state update safe, and what counterexample would break it?
  4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
  5. Can you derive the time and extra-space complexity without looking at the answer?

Returns array of values representing Next Greater Element (-1 if none)
Returns array of indices representing Previous Smaller Element (-1 if none)
Expected NGE: [5, 10, 10, -1, -1]
Expected PSE indices: [-1, 0, -1, 2, 2]
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Each element is pushed and popped at most once. |
| Space: O(n) - Monotonic stack auxiliary memory. |
| 5. Can you derive the time and extra-space complexity without looking at the answer? |

### Exact solution code

<details>
<summary>Open `P71_NextGreaterPreviousSmallerElement.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * ============================================================================
 * [71 / 73] - NEXT GREATER & PREVIOUS SMALLER ELEMENT (Monotonic Stack Foundation)
 * ============================================================================
 *
 * PROBLEM:
 *   Given an array nums:
 *   1. Find the Next Greater Element (NGE) for each position (index or -1).
 *   2. Find the Previous Smaller Element (PSE) for each position (index or -1).
 *
 * INTERVIEW INTUITION & "AHA!" MOMENT:
 *   - Monotonic Stack Concept:
 *     A stack that maintains elements in either monotonically increasing or decreasing order.
 *   - Next Greater Element (Decreasing Stack from Right to Left):
 *     Traverse right-to-left. Pop all elements `<= nums[i]` because `nums[i]` is closer
 *     and larger, completely shadowing them for any future elements to the left.
 *     Top of stack is now the next greater element!
 *   - Previous Smaller Element (Increasing Stack from Left to Right):
 *     Traverse left-to-right. Pop all elements `>= nums[i]`. Top of stack is the
 *     previous smaller element.
 *
 * COMPLEXITY:
 *   - Time:  O(n) - Each element is pushed and popped at most once.
 *   - Space: O(n) - Monotonic stack auxiliary memory.
 *
 *
 * EXAMPLE:
 *   The first main nums=[4,5,2,10,8]; expected NGE=[5,10,10,-1,-1] and PSE indices=[-1,0,-1,2,2].
 *
 * VISUAL DRY RUN:
 *   NGE monotonic stack: 4 waits, 5 resolves 4->5; 2 waits; 10 resolves 2 and 5 ->10;
 *   8 waits, so unresolved 10,8 become -1. PSE increasing stack yields indices [-1,0,-1,2,2].
 * CRITICAL THINKING CHECKPOINTS:
 *   1. Before coding, what would the brute-force solution do, and where does it repeat work?
 *   2. What invariant must remain true after every loop iteration?
 *   3. Why is each pointer/state update safe, and what counterexample would break it?
 *   4. Which edge cases change the control flow (empty input, one item, duplicates, or boundaries)?
 *   5. Can you derive the time and extra-space complexity without looking at the answer?
 */
public class P71_NextGreaterPreviousSmallerElement {

    // Returns array of values representing Next Greater Element (-1 if none)
    public static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // Monotonic decreasing stack

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }
            nge[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }

        return nge;
    }

    // Returns array of indices representing Previous Smaller Element (-1 if none)
    public static int[] previousSmallerIndex(int[] nums) {
        int n = nums.length;
        int[] pse = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // Monotonic increasing stack of indices

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            pse[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        return pse;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 2, 10, 8};
        System.out.println("Nums:                 " + Arrays.toString(nums));
        System.out.println("Next Greater:         " + Arrays.toString(nextGreaterElement(nums)));
        // Expected NGE: [5, 10, 10, -1, -1]
        System.out.println("Prev Smaller (Index): " + Arrays.toString(previousSmallerIndex(nums)));
        // Expected PSE indices: [-1, 0, -1, 2, 2]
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

## 7. LARGEST RECTANGLE IN HISTOGRAM (LeetCode 84)

**Class:** `P72_LargestRectangleInHistogram`
**Source:** [`P72_LargestRectangleInHistogram.java`](P72_LargestRectangleInHistogram.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[72 / 73] - LARGEST RECTANGLE IN HISTOGRAM (LeetCode 84)

PROBLEM STATEMENT:
Given an array of integers `heights` representing the histogram's bar heights
where the width of each bar is `1`, return the area of the largest rectangle in the histogram.

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - For every bar, expand outwards to the left and right until encountering a shorter bar to find its max width.
   - Inefficient: takes $O(n^2)$ time, which will result in TLE for large test cases.

2. Optimal Monotonic Increasing Stack Approach (O(n) Time | O(n) Space):
   - **The Core Insight:** For each bar `i`, what is the largest rectangle where `heights[i]` acts as the bottleneck (height)?
     It extends left to the first bar strictly shorter than `heights[i]` (Previous Smaller Element / PSE)
     and right to the first bar strictly shorter (Next Smaller Element / NSE).
   - **Width Formula:** `width = NSE_index - PSE_index - 1`.
   - **Step 1:** Maintain a monotonic increasing stack storing bar indices.
   - **Step 2:** When a bar smaller than the stack's top arrives (`heights[i] < heights[stack.peek()]`),
     pop the stack: the popped bar's right boundary is `i` (NSE), and its left boundary is the new stack top (PSE).
   - **Step 3 (Sentinel Trick):** Append a dummy height of `0` at index `n` to automatically flush and evaluate
     all remaining bars left in the stack at the end of the loop.

COMPLEXITY:
- Time:  O(n) - Each bar index is pushed and popped from the stack at most once.
- Space: O(n) - Monotonic stack storage for indices.

EXAMPLE:
- Heights: `[2, 1, 5, 6, 2, 3]`
- Expected Largest Area: `10` (formed by bars of height `5` and `6` with widths spanning indices `[2, 3]`)

VISUAL DRY RUN (for `[2, 1, 5, 6, 2, 3]`):
  - Stack tracks increasing heights. When height `2` at index `4` arrives:
    - Pops `6` (width 1, area = 6 * 1 = 6).
    - Pops `5` (width 2, area = 5 * 2 = 10).
    - Pushes index `4`.
  - Sentinel `0` at the end flushes remaining bars. Max area recorded remains `10`.

CRITICAL THINKING CHECKPOINTS:
1. Why is appending a height of `0` at index `n` (the sentinel trick) so powerful?
   (Without a sentinel, any bars left in the stack at the end of the array would require an extra cleanup loop
   to compute their areas. The sentinel forces a final flush by being smaller than all positive heights.)
2. How does the stack compute the left boundary (PSE) when it becomes empty after a pop?
   (If the stack is empty after popping, it means there is no smaller element to the left,
   so the rectangle extends all the way to index `0` (`width = i`).)

Iterate up to n; treat heights[n] as 0 to automatically flush remaining bars in the stack
If current bar is shorter than the stack's top bar, pop and calculate max area
If stack is empty, width spans from index 0 to i; otherwise between stack.peek() and i
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[2, 1, 5, 6, 2, 3]`):
  - Stack tracks increasing heights. When height `2` at index `4` arrives:
    - Pops `6` (width 1, area = 6 * 1 = 6).
    - Pops `5` (width 2, area = 5 * 2 = 10).
    - Pushes index `4`.
  - Sentinel `0` at the end flushes remaining bars. Max area recorded remains `10`.

CRITICAL THINKING CHECKPOINTS:
1. Why is appending a height of `0` at index `n` (the sentinel trick) so powerful?
   (Without a sentinel, any bars left in the stack at the end of the array would require an extra cleanup loop
   to compute their areas. The sentinel forces a final flush by being smaller than all positive heights.)
2. How does the stack compute the left boundary (PSE) when it becomes empty after a pop?
   (If the stack is empty after popping, it means there is no smaller element to the left,
   so the rectangle extends all the way to index `0` (`width = i`).)

Iterate up to n; treat heights[n] as 0 to automatically flush remaining bars in the stack
If current bar is shorter than the stack's top bar, pop and calculate max area
If stack is empty, width spans from index 0 to i; otherwise between stack.peek() and i
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Each bar index is pushed and popped from the stack at most once. |
| Space: O(n) - Monotonic stack storage for indices. |

### Exact solution code

<details>
<summary>Open `P72_LargestRectangleInHistogram.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================================
 * [72 / 73] - LARGEST RECTANGLE IN HISTOGRAM (LeetCode 84)
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an array of integers `heights` representing the histogram's bar heights
 * where the width of each bar is `1`, return the area of the largest rectangle in the histogram.
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - For every bar, expand outwards to the left and right until encountering a shorter bar to find its max width.
 *    - Inefficient: takes $O(n^2)$ time, which will result in TLE for large test cases.
 *
 * 2. Optimal Monotonic Increasing Stack Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight:** For each bar `i`, what is the largest rectangle where `heights[i]` acts as the bottleneck (height)?
 *      It extends left to the first bar strictly shorter than `heights[i]` (Previous Smaller Element / PSE)
 *      and right to the first bar strictly shorter (Next Smaller Element / NSE).
 *    - **Width Formula:** `width = NSE_index - PSE_index - 1`.
 *    - **Step 1:** Maintain a monotonic increasing stack storing bar indices.
 *    - **Step 2:** When a bar smaller than the stack's top arrives (`heights[i] < heights[stack.peek()]`),
 *      pop the stack: the popped bar's right boundary is `i` (NSE), and its left boundary is the new stack top (PSE).
 *    - **Step 3 (Sentinel Trick):** Append a dummy height of `0` at index `n` to automatically flush and evaluate
 *      all remaining bars left in the stack at the end of the loop.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Each bar index is pushed and popped from the stack at most once.
 * - Space: O(n) - Monotonic stack storage for indices.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - Heights: `[2, 1, 5, 6, 2, 3]`
 * - Expected Largest Area: `10` (formed by bars of height `5` and `6` with widths spanning indices `[2, 3]`)
 *
 * VISUAL DRY RUN (for `[2, 1, 5, 6, 2, 3]`):
 *   - Stack tracks increasing heights. When height `2` at index `4` arrives:
 *     - Pops `6` (width 1, area = 6 * 1 = 6).
 *     - Pops `5` (width 2, area = 5 * 2 = 10).
 *     - Pushes index `4`.
 *   - Sentinel `0` at the end flushes remaining bars. Max area recorded remains `10`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is appending a height of `0` at index `n` (the sentinel trick) so powerful?
 *    (Without a sentinel, any bars left in the stack at the end of the array would require an extra cleanup loop
 *    to compute their areas. The sentinel forces a final flush by being smaller than all positive heights.)
 * 2. How does the stack compute the left boundary (PSE) when it becomes empty after a pop?
 *    (If the stack is empty after popping, it means there is no smaller element to the left,
 *    so the rectangle extends all the way to index `0` (`width = i`).)
 */
public class P72_LargestRectangleInHistogram {

    public static int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) return 0;

        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;

        // Iterate up to n; treat heights[n] as 0 to automatically flush remaining bars in the stack
        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];

            // If current bar is shorter than the stack's top bar, pop and calculate max area
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                // If stack is empty, width spans from index 0 to i; otherwise between stack.peek() and i
                int width = stack.isEmpty() ? i : (i - stack.peek() - 1);
                maxArea = Math.max(maxArea, height * width);
            }

            stack.push(i);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[] heights1 = {2, 1, 5, 6, 2, 3};
        System.out.println("P72 Output (Test 1): " + largestRectangleArea(heights1)); // Expected: 10 (bars [5, 6] of height 5)

        int[] heights2 = {2, 4};
        System.out.println("P72 Output (Test 2): " + largestRectangleArea(heights2)); // Expected: 4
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

## 8. MAXIMUM OF MINIMUMS OF EVERY WINDOW SIZE

**Class:** `P73_FindMaximumOfMinimumsOfEveryWindowSize`
**Source:** [`P73_FindMaximumOfMinimumsOfEveryWindowSize.java`](P73_FindMaximumOfMinimumsOfEveryWindowSize.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
[73 / 73] - MAXIMUM OF MINIMUMS OF EVERY WINDOW SIZE

PROBLEM STATEMENT:
Given an integer array `nums` of size `n`, find the maximum of minimums for every
window size from `1` to `n`.
Result `res[w]` is the maximum among the minimums of all contiguous subarrays of size `w` (1-indexed).

INTERVIEW INTUITION & EVOLUTION:
1. Naive / Brute Force Approach:
   - Generate all possible contiguous windows of size `w`, find the minimum of each, and take the maximum.
   - Inefficient: takes $O(n^3)$ or $O(n^2)$ time, which will result in TLE.

2. Optimal Monotonic Stack & Backward Propagation Approach (O(n) Time | O(n) Space):
   - **The Core Insight (Inverting the Question):** Instead of asking "For each window size `w`, what is the minimum?",
     ask: *"For each element `nums[i]`, what is the LARGEST window length where it acts as the absolute minimum?"*
   - **Step 1:** Compute the Previous Smaller Element index (`pse[i]`) and Next Smaller Element index (`nse[i]`) for each bar
     using monotonic increasing stacks.
   - **Step 2:** The maximal window length where `nums[i]` is the minimum is `len = nse[i] - pse[i] - 1`.
     Store the candidate into `ans[len] = Math.max(ans[len], nums[i])`.
   - **Step 3 (Backward Propagation):** Observe that any number that is a valid minimum for a window size `k`
     is automatically a valid candidate for any smaller window size `< k`. Propagate values backwards:
     `ans[i] = Math.max(ans[i], ans[i + 1])`.

COMPLEXITY:
- Time:  O(n) - Two linear monotonic stack passes to compute boundaries, followed by linear filling and propagation.
- Space: O(n) - Auxiliary storage for stacks, boundary index arrays (`pse`, `nse`), and answer tracking arrays.

EXAMPLE:
- `nums = [10, 20, 50, 10]`
- Expected Maximum of Minimums for window sizes `[1, 2, 3, 4]`: `[50, 20, 10, 10]`

VISUAL DRY RUN (for `[10, 20, 50, 10]`):
  - Monotonic stack spans give each element's maximal valid window:
    - `50` spans window size 1 (candidate `50`).
    - `20` spans window size 2 (candidate `20`).
    - Rightmost `10` spans window size 4 (candidate `10`).
  - Filling and propagating backwards fills missing window gaps, yielding `[50, 20, 10, 10]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is backward propagation (`ans[i] = Math.max(ans[i], ans[i + 1])`) logically sound?
   (If a subarray of size `k` has a minimum value `v`, any smaller subarray nested inside it
   can potentially feature `v` or an even larger minimum, meaning larger window capabilities cascade downward.)
2. Why do we map results using `Arrays.copyOfRange(ans, 1, n + 1)`?
   (Because window sizes are 1-indexed (from `1` to `n`), offsetting the 0th index makes boundary mapping
   cleaner before returning the final 0-indexed result array.)

Step 1: Compute Previous Smaller Element (PSE) indices
Step 2: Compute Next Smaller Element (NSE) indices
Step 3: ans[w] stores the max of minimums for a window of size w (1-indexed)
Step 4: Fill gaps from right to left (cascade larger window minimums downward)
Return 1-indexed results mapped to a 0-indexed array of size n
Expected for window sizes [1, 2, 3, 4]: [50, 20, 10, 10]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (for `[10, 20, 50, 10]`):
  - Monotonic stack spans give each element's maximal valid window:
    - `50` spans window size 1 (candidate `50`).
    - `20` spans window size 2 (candidate `20`).
    - Rightmost `10` spans window size 4 (candidate `10`).
  - Filling and propagating backwards fills missing window gaps, yielding `[50, 20, 10, 10]`.

CRITICAL THINKING CHECKPOINTS:
1. Why is backward propagation (`ans[i] = Math.max(ans[i], ans[i + 1])`) logically sound?
   (If a subarray of size `k` has a minimum value `v`, any smaller subarray nested inside it
   can potentially feature `v` or an even larger minimum, meaning larger window capabilities cascade downward.)
2. Why do we map results using `Arrays.copyOfRange(ans, 1, n + 1)`?
   (Because window sizes are 1-indexed (from `1` to `n`), offsetting the 0th index makes boundary mapping
   cleaner before returning the final 0-indexed result array.)

Step 1: Compute Previous Smaller Element (PSE) indices
Step 2: Compute Next Smaller Element (NSE) indices
Step 3: ans[w] stores the max of minimums for a window of size w (1-indexed)
Step 4: Fill gaps from right to left (cascade larger window minimums downward)
Return 1-indexed results mapped to a 0-indexed array of size n
Expected for window sizes [1, 2, 3, 4]: [50, 20, 10, 10]
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| COMPLEXITY: |
| Time: O(n) - Two linear monotonic stack passes to compute boundaries, followed by linear filling and propagation. |
| Space: O(n) - Auxiliary storage for stacks, boundary index arrays (`pse`, `nse`), and answer tracking arrays. |

### Exact solution code

<details>
<summary>Open `P73_FindMaximumOfMinimumsOfEveryWindowSize.java`</summary>

```java
package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * ============================================================================
 * [73 / 73] - MAXIMUM OF MINIMUMS OF EVERY WINDOW SIZE
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 * Given an integer array `nums` of size `n`, find the maximum of minimums for every
 * window size from `1` to `n`.
 * Result `res[w]` is the maximum among the minimums of all contiguous subarrays of size `w` (1-indexed).
 *
 * ----------------------------------------------------------------------------
 * INTERVIEW INTUITION & EVOLUTION:
 * ----------------------------------------------------------------------------
 * 1. Naive / Brute Force Approach:
 *    - Generate all possible contiguous windows of size `w`, find the minimum of each, and take the maximum.
 *    - Inefficient: takes $O(n^3)$ or $O(n^2)$ time, which will result in TLE.
 *
 * 2. Optimal Monotonic Stack & Backward Propagation Approach (O(n) Time | O(n) Space):
 *    - **The Core Insight (Inverting the Question):** Instead of asking "For each window size `w`, what is the minimum?",
 *      ask: *"For each element `nums[i]`, what is the LARGEST window length where it acts as the absolute minimum?"*
 *    - **Step 1:** Compute the Previous Smaller Element index (`pse[i]`) and Next Smaller Element index (`nse[i]`) for each bar
 *      using monotonic increasing stacks.
 *    - **Step 2:** The maximal window length where `nums[i]` is the minimum is `len = nse[i] - pse[i] - 1`.
 *      Store the candidate into `ans[len] = Math.max(ans[len], nums[i])`.
 *    - **Step 3 (Backward Propagation):** Observe that any number that is a valid minimum for a window size `k`
 *      is automatically a valid candidate for any smaller window size `< k`. Propagate values backwards:
 *      `ans[i] = Math.max(ans[i], ans[i + 1])`.
 *
 * ----------------------------------------------------------------------------
 * COMPLEXITY:
 * - Time:  O(n) - Two linear monotonic stack passes to compute boundaries, followed by linear filling and propagation.
 * - Space: O(n) - Auxiliary storage for stacks, boundary index arrays (`pse`, `nse`), and answer tracking arrays.
 *
 * ----------------------------------------------------------------------------
 * EXAMPLE:
 * - `nums = [10, 20, 50, 10]`
 * - Expected Maximum of Minimums for window sizes `[1, 2, 3, 4]`: `[50, 20, 10, 10]`
 *
 * VISUAL DRY RUN (for `[10, 20, 50, 10]`):
 *   - Monotonic stack spans give each element's maximal valid window:
 *     - `50` spans window size 1 (candidate `50`).
 *     - `20` spans window size 2 (candidate `20`).
 *     - Rightmost `10` spans window size 4 (candidate `10`).
 *   - Filling and propagating backwards fills missing window gaps, yielding `[50, 20, 10, 10]`.
 *
 * ----------------------------------------------------------------------------
 * CRITICAL THINKING CHECKPOINTS:
 * 1. Why is backward propagation (`ans[i] = Math.max(ans[i], ans[i + 1])`) logically sound?
 *    (If a subarray of size `k` has a minimum value `v`, any smaller subarray nested inside it
 *    can potentially feature `v` or an even larger minimum, meaning larger window capabilities cascade downward.)
 * 2. Why do we map results using `Arrays.copyOfRange(ans, 1, n + 1)`?
 *    (Because window sizes are 1-indexed (from `1` to `n`), offsetting the 0th index makes boundary mapping
 *    cleaner before returning the final 0-indexed result array.)
 */
public class P73_FindMaximumOfMinimumsOfEveryWindowSize {

    public static int[] maxOfMin(int[] nums) {
        int n = nums.length;
        int[] pse = new int[n];
        int[] nse = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // Step 1: Compute Previous Smaller Element (PSE) indices
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            pse[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        // Step 2: Compute Next Smaller Element (NSE) indices
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            nse[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        // Step 3: ans[w] stores the max of minimums for a window of size w (1-indexed)
        int[] ans = new int[n + 1];
        Arrays.fill(ans, Integer.MIN_VALUE);

        for (int i = 0; i < n; i++) {
            int len = nse[i] - pse[i] - 1;
            ans[len] = Math.max(ans[len], nums[i]);
        }

        // Step 4: Fill gaps from right to left (cascade larger window minimums downward)
        for (int i = n - 1; i >= 1; i--) {
            ans[i] = Math.max(ans[i], ans[i + 1]);
        }

        // Return 1-indexed results mapped to a 0-indexed array of size n
        return Arrays.copyOfRange(ans, 1, n + 1);
    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 50, 10};
        int[] result = maxOfMin(nums);
        System.out.println("P73 Output: " + Arrays.toString(result));
        // Expected for window sizes [1, 2, 3, 4]: [50, 20, 10, 10]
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
