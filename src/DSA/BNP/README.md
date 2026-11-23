# BNP Interview Problems: Visual Problem Guide

This directory contains **10 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Minimum Swaps 2 (BNP Paribas HackerRank) | [`MinimumSwaps2.java`](MinimumSwaps2.java) | Array, string, or simulation |
| 2 | Balanced Brackets Validation (BNP Paribas HackerRank) | [`BalancedBrackets.java`](BalancedBrackets.java) | Stack / monotonic stack |
| 3 | Integer String Addition (BNP Paribas HackerRank) | [`IntegerStringAddition.java`](IntegerStringAddition.java) | Array, string, or simulation |
| 4 | Longest Common Prefix (BNP Paribas HackerRank) | [`LongestCommonPrefix.java`](LongestCommonPrefix.java) | Array, string, or simulation |
| 5 | Polynomial String to Coefficient Array (BNP Paribas HackerRank) | [`PolynomialToCoefficients.java`](PolynomialToCoefficients.java) | Array, string, or simulation |
| 6 | Repeated String (BNP Paribas HackerRank) | [`RepeatedString.java`](RepeatedString.java) | Array, string, or simulation |
| 7 | Sherlock and Anagrams (BNP Paribas HackerRank) | [`SherlockAndAnagrams.java`](SherlockAndAnagrams.java) | Array, string, or simulation |
| 8 | Sliding Window Maximum (BNP Paribas HackerRank) | [`SlidingWindowMaximum.java`](SlidingWindowMaximum.java) | Array, string, or simulation |
| 9 | Special String Again (BNP Paribas HackerRank) | [`SpecialStringAgain.java`](SpecialStringAgain.java) | Array, string, or simulation |
| 10 | Target Indices After Sorting Array (BNP Paribas HackerRank) | [`TargetIndices.java`](TargetIndices.java) | Array, string, or simulation |

---

## 1. Minimum Swaps 2 (BNP Paribas HackerRank)

**Class:** `MinimumSwaps2`
**Source:** [`MinimumSwaps2.java`](MinimumSwaps2.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 9: Minimum Swaps 2 (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
You are given an unordered array consisting of consecutive integers
[1, 2, 3, ..., n] without any duplicates. You are allowed to swap any two
elements. Find the minimum number of swaps required to sort the array in
ascending order.

INPUT FORMAT:
- An integer array `arr` of size `n` containing a permutation of 1..n.

CONSTRAINTS:
- 1 <= n <= 10^5
- 1 <= arr[i] <= n

SAMPLE INPUT 0:
  arr = [4, 3, 1, 2]

SAMPLE OUTPUT 0:
  3

EXPLANATION 0:
  Given array: [4, 3, 1, 2]
  Swap 0 and 2 -> [1, 3, 4, 2]
  Swap 1 and 3 -> [1, 2, 4, 3]
  Swap 2 and 3 -> [1, 2, 3, 4]
  Minimum swaps required = 3.

SAMPLE INPUT 1:
  arr = [2, 3, 4, 1, 5]

SAMPLE OUTPUT 1:
  3

LOGIC & STEP-BY-STEP DRY RUN (arr = [4, 3, 1, 2]):
Since elements are strictly 1..n, in the sorted array, value `v` MUST reside
at index `v - 1` (i.e., arr[i] should equal i + 1).

In-Place Greedy Cycle Placement:
Iterate `i` from 0 to n - 1:
  While arr[i] != i + 1:
    Swap arr[i] directly into its true target index `targetIdx = arr[i] - 1`.
    Increment `swaps`.

Tracing arr = [4, 3, 1, 2]:
- i = 0:
    arr[0] is 4 (expected 1). Target index for 4 is 4 - 1 = 3.
    Swap arr[0] and arr[3] -> arr becomes [2, 3, 1, 4], swaps = 1.
    Still at i = 0: arr[0] is 2 (expected 1). Target index for 2 is 2 - 1 = 1.
    Swap arr[0] and arr[1] -> arr becomes [3, 2, 1, 4], swaps = 2.
    Still at i = 0: arr[0] is 3 (expected 1). Target index for 3 is 3 - 1 = 2.
    Swap arr[0] and arr[2] -> arr becomes [1, 2, 3, 4], swaps = 3.
    Now arr[0] == 1 -> exit while loop!
- i = 1: arr[1] == 2 -> already in place.
- i = 2: arr[2] == 3 -> already in place.
- i = 3: arr[3] == 4 -> already in place.

Total swaps = 3.

Why is this O(N)? Every swap places AT LEAST one number into its permanent
final home, so the inner while loop executes at most `n - 1` times total.

Time Complexity:  O(N)
Space Complexity: O(1) in-place

Keep swapping the current element to its true destination index (arr[i] - 1)
until the correct element (i + 1) lands at index `i`
Swap arr[i] with arr[targetIndex]
Expected: 3
Expected: 3
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (arr = [4, 3, 1, 2]):
Since elements are strictly 1..n, in the sorted array, value `v` MUST reside
at index `v - 1` (i.e., arr[i] should equal i + 1).

In-Place Greedy Cycle Placement:
Iterate `i` from 0 to n - 1:
  While arr[i] != i + 1:
    Swap arr[i] directly into its true target index `targetIdx = arr[i] - 1`.
    Increment `swaps`.

Tracing arr = [4, 3, 1, 2]:
- i = 0:
    arr[0] is 4 (expected 1). Target index for 4 is 4 - 1 = 3.
    Swap arr[0] and arr[3] -> arr becomes [2, 3, 1, 4], swaps = 1.
    Still at i = 0: arr[0] is 2 (expected 1). Target index for 2 is 2 - 1 = 1.
    Swap arr[0] and arr[1] -> arr becomes [3, 2, 1, 4], swaps = 2.
    Still at i = 0: arr[0] is 3 (expected 1). Target index for 3 is 3 - 1 = 2.
    Swap arr[0] and arr[2] -> arr becomes [1, 2, 3, 4], swaps = 3.
    Now arr[0] == 1 -> exit while loop!
- i = 1: arr[1] == 2 -> already in place.
- i = 2: arr[2] == 3 -> already in place.
- i = 3: arr[3] == 4 -> already in place.

Total swaps = 3.

Why is this O(N)? Every swap places AT LEAST one number into its permanent
final home, so the inner while loop executes at most `n - 1` times total.

Time Complexity:  O(N)
Space Complexity: O(1) in-place

Keep swapping the current element to its true destination index (arr[i] - 1)
until the correct element (i + 1) lands at index `i`
Swap arr[i] with arr[targetIndex]
Expected: 3
Expected: 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) |
| Space Complexity: O(1) in-place |

### Exact solution code

<details>
<summary>Open `MinimumSwaps2.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 9: Minimum Swaps 2 (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * You are given an unordered array consisting of consecutive integers
 * [1, 2, 3, ..., n] without any duplicates. You are allowed to swap any two
 * elements. Find the minimum number of swaps required to sort the array in
 * ascending order.
 *
 * INPUT FORMAT:
 * - An integer array `arr` of size `n` containing a permutation of 1..n.
 *
 * CONSTRAINTS:
 * - 1 <= n <= 10^5
 * - 1 <= arr[i] <= n
 *
 * SAMPLE INPUT 0:
 *   arr = [4, 3, 1, 2]
 *
 * SAMPLE OUTPUT 0:
 *   3
 *
 * EXPLANATION 0:
 *   Given array: [4, 3, 1, 2]
 *   Swap 0 and 2 -> [1, 3, 4, 2]
 *   Swap 1 and 3 -> [1, 2, 4, 3]
 *   Swap 2 and 3 -> [1, 2, 3, 4]
 *   Minimum swaps required = 3.
 *
 * SAMPLE INPUT 1:
 *   arr = [2, 3, 4, 1, 5]
 *
 * SAMPLE OUTPUT 1:
 *   3
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (arr = [4, 3, 1, 2]):
 * ----------------------------------------------------------------------------
 * Since elements are strictly 1..n, in the sorted array, value `v` MUST reside
 * at index `v - 1` (i.e., arr[i] should equal i + 1).
 *
 * In-Place Greedy Cycle Placement:
 * Iterate `i` from 0 to n - 1:
 *   While arr[i] != i + 1:
 *     Swap arr[i] directly into its true target index `targetIdx = arr[i] - 1`.
 *     Increment `swaps`.
 *
 * Tracing arr = [4, 3, 1, 2]:
 * - i = 0:
 *     arr[0] is 4 (expected 1). Target index for 4 is 4 - 1 = 3.
 *     Swap arr[0] and arr[3] -> arr becomes [2, 3, 1, 4], swaps = 1.
 *     Still at i = 0: arr[0] is 2 (expected 1). Target index for 2 is 2 - 1 = 1.
 *     Swap arr[0] and arr[1] -> arr becomes [3, 2, 1, 4], swaps = 2.
 *     Still at i = 0: arr[0] is 3 (expected 1). Target index for 3 is 3 - 1 = 2.
 *     Swap arr[0] and arr[2] -> arr becomes [1, 2, 3, 4], swaps = 3.
 *     Now arr[0] == 1 -> exit while loop!
 * - i = 1: arr[1] == 2 -> already in place.
 * - i = 2: arr[2] == 3 -> already in place.
 * - i = 3: arr[3] == 4 -> already in place.
 *
 * Total swaps = 3.
 *
 * Why is this O(N)? Every swap places AT LEAST one number into its permanent
 * final home, so the inner while loop executes at most `n - 1` times total.
 *
 * Time Complexity:  O(N)
 * Space Complexity: O(1) in-place
 * ============================================================================
 */
public class MinimumSwaps2 {

    public static int minimumSwaps(int[] arr) {
        int swaps = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            // Keep swapping the current element to its true destination index (arr[i] - 1)
            // until the correct element (i + 1) lands at index `i`
            while (arr[i] != i + 1) {
                int targetIndex = arr[i] - 1;

                // Swap arr[i] with arr[targetIndex]
                int temp = arr[i];
                arr[i] = arr[targetIndex];
                arr[targetIndex] = temp;

                swaps++;
            }
        }

        return swaps;
    }

    public static void main(String[] args) {
        int[] sample0 = {4, 3, 1, 2};
        System.out.println("Sample 0 Input:  " + Arrays.toString(sample0));
        System.out.println("Sample 0 Output: " + minimumSwaps(sample0));
        // Expected: 3

        int[] sample1 = {2, 3, 4, 1, 5};
        System.out.println("\nSample 1 Input:  " + Arrays.toString(sample1));
        System.out.println("Sample 1 Output: " + minimumSwaps(sample1));
        // Expected: 3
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

## 2. Balanced Brackets Validation (BNP Paribas HackerRank)

**Class:** `BalancedBrackets`
**Source:** [`BalancedBrackets.java`](BalancedBrackets.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 5: Balanced Brackets Validation (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
A bracket is considered to be any one of the following characters:
'(', ')', '{', '}', '[', or ']'.
Two brackets are considered to be a matched pair if an opening bracket
occurs to the left of a closing bracket of the exact same type.
Given a string `s` of brackets, determine whether the sequence of brackets
is balanced. Return "YES" if it is balanced; otherwise, return "NO".

INPUT FORMAT:
A single string `s` consisting of bracket characters.

CONSTRAINTS:
- 1 <= s.length <= 10^5
- Every character in `s` is one of '{', '}', '(', ')', '[', ']'.

SAMPLE INPUT 0:
  s = "{[()]}"

SAMPLE OUTPUT 0:
  YES

SAMPLE INPUT 1:
  s = "{[(])}"

SAMPLE OUTPUT 1:
  NO

EXPLANATION 1:
  The string "{[(])}" is not balanced because the brackets enclosed by the
  matched pair '(' and ')' are not balanced: '[' is opened before '(',
  so ']' cannot close before ')' closes.

LOGIC & STEP-BY-STEP DRY RUN (Sample 1: s = "{[(])}"):
Use an ArrayDeque as a LIFO Stack. Whenever we see an OPENING bracket, push
its EXPECTED CLOSING bracket onto the stack. Whenever we see a CLOSING
bracket, pop the top of the stack and check if it matches!

- char = '{' (opening): push '}' -> stack = ['}']
- char = '[' (opening): push ']' -> stack = ['}', ']']
- char = '(' (opening): push ')' -> stack = ['}', ']', ')']
- char = ']' (closing): stack is not empty; pop() gives ')' != ']' -> MISMATCH!
  Immediately return "NO".

Dry Run for Sample 0: s = "{[()]}"
- '{' -> push '}' -> ['}']
- '[' -> push ']' -> ['}', ']']
- '(' -> push ')' -> ['}', ']', ')']
- ')' -> pop() == ')' -> matches! stack = ['}', ']']
- ']' -> pop() == ']' -> matches! stack = ['}']
- '}' -> pop() == '}' -> matches! stack = []
End of string: stack.isEmpty() is true -> return "YES".

Time Complexity:  O(N)
Space Complexity: O(N) in worst case (all opening brackets)

Push the expected matching closing bracket for every opening bracket
Closing bracket encountered: stack must not be empty and top must match
Balanced only if no unclosed opening brackets remain on the stack
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "{[()]}"

index : 0 1 2 3 4 5
value : { [ ( ) ] }
```

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (Sample 1: s = "{[(])}"):
Use an ArrayDeque as a LIFO Stack. Whenever we see an OPENING bracket, push
its EXPECTED CLOSING bracket onto the stack. Whenever we see a CLOSING
bracket, pop the top of the stack and check if it matches!

- char = '{' (opening): push '}' -> stack = ['}']
- char = '[' (opening): push ']' -> stack = ['}', ']']
- char = '(' (opening): push ')' -> stack = ['}', ']', ')']
- char = ']' (closing): stack is not empty; pop() gives ')' != ']' -> MISMATCH!
  Immediately return "NO".

Dry Run for Sample 0: s = "{[()]}"
- '{' -> push '}' -> ['}']
- '[' -> push ']' -> ['}', ']']
- '(' -> push ')' -> ['}', ']', ')']
- ')' -> pop() == ')' -> matches! stack = ['}', ']']
- ']' -> pop() == ']' -> matches! stack = ['}']
- '}' -> pop() == '}' -> matches! stack = []
End of string: stack.isEmpty() is true -> return "YES".

Time Complexity:  O(N)
Space Complexity: O(N) in worst case (all opening brackets)

Push the expected matching closing bracket for every opening bracket
Closing bracket encountered: stack must not be empty and top must match
Balanced only if no unclosed opening brackets remain on the stack
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) |
| Space Complexity: O(N) in worst case (all opening brackets) |

### Exact solution code

<details>
<summary>Open `BalancedBrackets.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 5: Balanced Brackets Validation (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * A bracket is considered to be any one of the following characters:
 * '(', ')', '{', '}', '[', or ']'.
 * Two brackets are considered to be a matched pair if an opening bracket
 * occurs to the left of a closing bracket of the exact same type.
 * Given a string `s` of brackets, determine whether the sequence of brackets
 * is balanced. Return "YES" if it is balanced; otherwise, return "NO".
 *
 * INPUT FORMAT:
 * A single string `s` consisting of bracket characters.
 *
 * CONSTRAINTS:
 * - 1 <= s.length <= 10^5
 * - Every character in `s` is one of '{', '}', '(', ')', '[', ']'.
 *
 * SAMPLE INPUT 0:
 *   s = "{[()]}"
 *
 * SAMPLE OUTPUT 0:
 *   YES
 *
 * SAMPLE INPUT 1:
 *   s = "{[(])}"
 *
 * SAMPLE OUTPUT 1:
 *   NO
 *
 * EXPLANATION 1:
 *   The string "{[(])}" is not balanced because the brackets enclosed by the
 *   matched pair '(' and ')' are not balanced: '[' is opened before '(',
 *   so ']' cannot close before ')' closes.
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (Sample 1: s = "{[(])}"):
 * ----------------------------------------------------------------------------
 * Use an ArrayDeque as a LIFO Stack. Whenever we see an OPENING bracket, push
 * its EXPECTED CLOSING bracket onto the stack. Whenever we see a CLOSING
 * bracket, pop the top of the stack and check if it matches!
 *
 * - char = '{' (opening): push '}' -> stack = ['}']
 * - char = '[' (opening): push ']' -> stack = ['}', ']']
 * - char = '(' (opening): push ')' -> stack = ['}', ']', ')']
 * - char = ']' (closing): stack is not empty; pop() gives ')' != ']' -> MISMATCH!
 *   Immediately return "NO".
 *
 * Dry Run for Sample 0: s = "{[()]}"
 * - '{' -> push '}' -> ['}']
 * - '[' -> push ']' -> ['}', ']']
 * - '(' -> push ')' -> ['}', ']', ')']
 * - ')' -> pop() == ')' -> matches! stack = ['}', ']']
 * - ']' -> pop() == ']' -> matches! stack = ['}']
 * - '}' -> pop() == '}' -> matches! stack = []
 * End of string: stack.isEmpty() is true -> return "YES".
 *
 * Time Complexity:  O(N)
 * Space Complexity: O(N) in worst case (all opening brackets)
 * ============================================================================
 */
public class BalancedBrackets {

    public static String isBalanced(String s) {
        if (s == null || s.length() % 2 != 0) {
            return "NO"; // Odd length strings can never be balanced
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            // Push the expected matching closing bracket for every opening bracket
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                // Closing bracket encountered: stack must not be empty and top must match
                if (stack.isEmpty() || stack.pop() != c) {
                    return "NO";
                }
            }
        }

        // Balanced only if no unclosed opening brackets remain on the stack
        return stack.isEmpty() ? "YES" : "NO";
    }

    public static void main(String[] args) {
        System.out.println("Sample 0 (\"{[()]}\"): " + isBalanced("{[()]}")); // Expected: YES
        System.out.println("Sample 1 (\"{[(])}\"): " + isBalanced("{[(])}")); // Expected: NO
        System.out.println("Sample 2 (\"{{[[(())]]}}\"): " + isBalanced("{{[[(())]]}}")); // Expected: YES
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

## 3. Integer String Addition (BNP Paribas HackerRank)

**Class:** `IntegerStringAddition`
**Source:** [`IntegerStringAddition.java`](IntegerStringAddition.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 2: Integer String Addition (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
Given two non-negative integers `num1` and `num2` represented as strings,
return the sum of `num1` and `num2` also represented as a string.
You must NOT use any built-in BigInteger library or convert the entire
inputs to integers directly.

INPUT FORMAT:
Two strings `num1` and `num2` containing only numeric characters '0'-'9'.

CONSTRAINTS:
- 1 <= num1.length, num2.length <= 10^4
- num1 and num2 consist of only digits 0-9.
- num1 and num2 do not contain any leading zeros except for zero itself.

SAMPLE INPUT 0:
  num1 = "456"
  num2 = "77"

SAMPLE OUTPUT 0:
  "533"

EXPLANATION 0:
  456 + 77 = 533, returned as the string "533".

LOGIC & STEP-BY-STEP DRY RUN (num1 = "456", num2 = "77"):
Initialize two pointers at the last index (least significant digit) of each
string: i = 2 ('6'), j = 1 ('7'), carry = 0, sb = "".

Iteration 1: i = 2, j = 1, carry = 0
  d1 = '6' - '0' = 6
  d2 = '7' - '0' = 7
  sum = 6 + 7 + 0 = 13
  sb.append(13 % 10) -> sb = "3"
  carry = 13 / 10 = 1
  i -> 1, j -> 0

Iteration 2: i = 1, j = 0, carry = 1
  d1 = '5' - '0' = 5
  d2 = '7' - '0' = 7
  sum = 5 + 7 + 1 = 13
  sb.append(13 % 10) -> sb = "33"
  carry = 13 / 10 = 1
  i -> 0, j -> -1

Iteration 3: i = 0, j = -1 (num2 is exhausted, so d2 defaults to 0), carry = 1
  d1 = '4' - '0' = 4
  d2 = 0
  sum = 4 + 0 + 1 = 5
  sb.append(5 % 10) -> sb = "335"
  carry = 5 / 10 = 0
  i -> -1, j -> -2

Loop terminates (i < 0 && j < 0 && carry == 0).
Reverse sb ("335") -> "533".

Time Complexity:  O(max(N, M))
Space Complexity: O(max(N, M))

Loop while either string still has digits OR a carry remains
Reverse because digits were collected from right-to-left
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "533"

index : 0 1 2
value : 5 3 3

Right-to-left scan:
  index  2: 3 -> count = 1
  index  1: 3 -> count = 2
  index  0: 5 -> count = 3
  result: 3
```

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (num1 = "456", num2 = "77"):
Initialize two pointers at the last index (least significant digit) of each
string: i = 2 ('6'), j = 1 ('7'), carry = 0, sb = "".

Iteration 1: i = 2, j = 1, carry = 0
  d1 = '6' - '0' = 6
  d2 = '7' - '0' = 7
  sum = 6 + 7 + 0 = 13
  sb.append(13 % 10) -> sb = "3"
  carry = 13 / 10 = 1
  i -> 1, j -> 0

Iteration 2: i = 1, j = 0, carry = 1
  d1 = '5' - '0' = 5
  d2 = '7' - '0' = 7
  sum = 5 + 7 + 1 = 13
  sb.append(13 % 10) -> sb = "33"
  carry = 13 / 10 = 1
  i -> 0, j -> -1

Iteration 3: i = 0, j = -1 (num2 is exhausted, so d2 defaults to 0), carry = 1
  d1 = '4' - '0' = 4
  d2 = 0
  sum = 4 + 0 + 1 = 5
  sb.append(5 % 10) -> sb = "335"
  carry = 5 / 10 = 0
  i -> -1, j -> -2

Loop terminates (i < 0 && j < 0 && carry == 0).
Reverse sb ("335") -> "533".

Time Complexity:  O(max(N, M))
Space Complexity: O(max(N, M))

Loop while either string still has digits OR a carry remains
Reverse because digits were collected from right-to-left
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(max(N, M)) |
| Space Complexity: O(max(N, M)) |

### Exact solution code

<details>
<summary>Open `IntegerStringAddition.java`</summary>

```java
package DSA.BNP;

/**
 * ============================================================================
 * QUESTION 2: Integer String Addition (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * Given two non-negative integers `num1` and `num2` represented as strings,
 * return the sum of `num1` and `num2` also represented as a string.
 * You must NOT use any built-in BigInteger library or convert the entire
 * inputs to integers directly.
 *
 * INPUT FORMAT:
 * Two strings `num1` and `num2` containing only numeric characters '0'-'9'.
 *
 * CONSTRAINTS:
 * - 1 <= num1.length, num2.length <= 10^4
 * - num1 and num2 consist of only digits 0-9.
 * - num1 and num2 do not contain any leading zeros except for zero itself.
 *
 * SAMPLE INPUT 0:
 *   num1 = "456"
 *   num2 = "77"
 *
 * SAMPLE OUTPUT 0:
 *   "533"
 *
 * EXPLANATION 0:
 *   456 + 77 = 533, returned as the string "533".
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (num1 = "456", num2 = "77"):
 * ----------------------------------------------------------------------------
 * Initialize two pointers at the last index (least significant digit) of each
 * string: i = 2 ('6'), j = 1 ('7'), carry = 0, sb = "".
 *
 * Iteration 1: i = 2, j = 1, carry = 0
 *   d1 = '6' - '0' = 6
 *   d2 = '7' - '0' = 7
 *   sum = 6 + 7 + 0 = 13
 *   sb.append(13 % 10) -> sb = "3"
 *   carry = 13 / 10 = 1
 *   i -> 1, j -> 0
 *
 * Iteration 2: i = 1, j = 0, carry = 1
 *   d1 = '5' - '0' = 5
 *   d2 = '7' - '0' = 7
 *   sum = 5 + 7 + 1 = 13
 *   sb.append(13 % 10) -> sb = "33"
 *   carry = 13 / 10 = 1
 *   i -> 0, j -> -1
 *
 * Iteration 3: i = 0, j = -1 (num2 is exhausted, so d2 defaults to 0), carry = 1
 *   d1 = '4' - '0' = 4
 *   d2 = 0
 *   sum = 4 + 0 + 1 = 5
 *   sb.append(5 % 10) -> sb = "335"
 *   carry = 5 / 10 = 0
 *   i -> -1, j -> -2
 *
 * Loop terminates (i < 0 && j < 0 && carry == 0).
 * Reverse sb ("335") -> "533".
 *
 * Time Complexity:  O(max(N, M))
 * Space Complexity: O(max(N, M))
 * ============================================================================
 */
public class IntegerStringAddition {

    public static String addStrings(String num1, String num2) {
        StringBuilder sb = new StringBuilder();
        int i = num1.length() - 1; // Rightmost index of num1
        int j = num2.length() - 1; // Rightmost index of num2
        int carry = 0;

        // Loop while either string still has digits OR a carry remains
        while (i >= 0 || j >= 0 || carry > 0) {
            int digit1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
            int digit2 = (j >= 0) ? num2.charAt(j) - '0' : 0;

            int sum = digit1 + digit2 + carry;
            sb.append(sum % 10); // Append units digit of current column sum
            carry = sum / 10;    // Carry over tens digit to next column

            i--;
            j--;
        }

        // Reverse because digits were collected from right-to-left
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println("Sample 0 (\"456\" + \"77\"): " + addStrings("456", "77"));   // Expected: 533
        System.out.println("Sample 1 (\"999\" + \"1\"):  " + addStrings("999", "1"));     // Expected: 1000
        System.out.println("Sample 2 (\"0\" + \"0\"):    " + addStrings("0", "0"));       // Expected: 0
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

## 4. Longest Common Prefix (BNP Paribas HackerRank)

**Class:** `LongestCommonPrefix`
**Source:** [`LongestCommonPrefix.java`](LongestCommonPrefix.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 4: Longest Common Prefix (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
Write a function to find the longest common prefix string amongst an array
of strings `strs`. If there is no common prefix, return an empty string "".

INPUT FORMAT:
An array of strings `strs` of length N.

CONSTRAINTS:
- 1 <= strs.length <= 200
- 0 <= strs[i].length <= 200
- strs[i] consists of only lowercase English letters (if non-empty).

SAMPLE INPUT 0:
  strs = ["flower", "flow", "flight"]

SAMPLE OUTPUT 0:
  "fl"

EXPLANATION 0:
  All three strings share the starting characters 'f' and 'l'. At index 2,
  "flower" and "flow" have 'o', while "flight" has 'i' -> mismatch!
  Therefore, the longest common prefix is "fl".

SAMPLE INPUT 1:
  strs = ["dog", "racecar", "car"]

SAMPLE OUTPUT 1:
  ""

EXPLANATION 1:
  There is no common prefix among the input strings at index 0.

LOGIC & STEP-BY-STEP DRY RUN (strs = ["flower", "flow", "flight"]):
Approach: Vertical Scanning (Column-by-Column comparison)
Use strs[0] ("flower") as the reference string. Iterate character index `i`
from 0 to strs[0].length() - 1, and compare strs[0].charAt(i) against the
character at index `i` of every other string strs[j] (j = 1 .. N-1).

- i = 0, ch = 'f' (from "flower"):
    j = 1 ("flow"):   i < 4 and 'f' == 'f' -> match
    j = 2 ("flight"): i < 6 and 'f' == 'f' -> match

- i = 1, ch = 'l' (from "flower"):
    j = 1 ("flow"):   i < 4 and 'l' == 'l' -> match
    j = 2 ("flight"): i < 6 and 'l' == 'l' -> match

- i = 2, ch = 'o' (from "flower"):
    j = 1 ("flow"):   i < 4 and 'o' == 'o' -> match
    j = 2 ("flight"): i < 6 and 'i' != 'o' -> MISMATCH!
    Immediately return strs[0].substring(0, 2) -> "fl".

Edge Cases Handled:
1. Null or empty array -> returns ""
2. Shorter string later in array (e.g., ["flower", "flow"]) -> when i == 4,
   `i == strs[1].length()` triggers immediate return of "flow" without
   throwing StringIndexOutOfBoundsException.

Time Complexity:  O(S) where S is the sum of all characters across all strings
Space Complexity: O(1) auxiliary space

Scan each character column `i` of the first string
Compare this character with every other string at the same index `i`
Stop if string `j` has ended OR has a different character at index `i`
Entire first string is a common prefix across all strings
Expected: "fl"
Expected: ""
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
LOGIC & STEP-BY-STEP DRY RUN (strs = ["flower", "flow", "flight"]):
Approach: Vertical Scanning (Column-by-Column comparison)
Use strs[0] ("flower") as the reference string. Iterate character index `i`
from 0 to strs[0].length() - 1, and compare strs[0].charAt(i) against the
character at index `i` of every other string strs[j] (j = 1 .. N-1).

- i = 0, ch = 'f' (from "flower"):
    j = 1 ("flow"):   i < 4 and 'f' == 'f' -> match
    j = 2 ("flight"): i < 6 and 'f' == 'f' -> match

- i = 1, ch = 'l' (from "flower"):
    j = 1 ("flow"):   i < 4 and 'l' == 'l' -> match
    j = 2 ("flight"): i < 6 and 'l' == 'l' -> match

- i = 2, ch = 'o' (from "flower"):
    j = 1 ("flow"):   i < 4 and 'o' == 'o' -> match
    j = 2 ("flight"): i < 6 and 'i' != 'o' -> MISMATCH!
    Immediately return strs[0].substring(0, 2) -> "fl".

Edge Cases Handled:
1. Null or empty array -> returns ""
2. Shorter string later in array (e.g., ["flower", "flow"]) -> when i == 4,
   `i == strs[1].length()` triggers immediate return of "flow" without
   throwing StringIndexOutOfBoundsException.

Time Complexity:  O(S) where S is the sum of all characters across all strings
Space Complexity: O(1) auxiliary space

Scan each character column `i` of the first string
Compare this character with every other string at the same index `i`
Stop if string `j` has ended OR has a different character at index `i`
Entire first string is a common prefix across all strings
Expected: "fl"
Expected: ""
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(S) where S is the sum of all characters across all strings |
| Space Complexity: O(1) auxiliary space |

### Exact solution code

<details>
<summary>Open `LongestCommonPrefix.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 4: Longest Common Prefix (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * Write a function to find the longest common prefix string amongst an array
 * of strings `strs`. If there is no common prefix, return an empty string "".
 *
 * INPUT FORMAT:
 * An array of strings `strs` of length N.
 *
 * CONSTRAINTS:
 * - 1 <= strs.length <= 200
 * - 0 <= strs[i].length <= 200
 * - strs[i] consists of only lowercase English letters (if non-empty).
 *
 * SAMPLE INPUT 0:
 *   strs = ["flower", "flow", "flight"]
 *
 * SAMPLE OUTPUT 0:
 *   "fl"
 *
 * EXPLANATION 0:
 *   All three strings share the starting characters 'f' and 'l'. At index 2,
 *   "flower" and "flow" have 'o', while "flight" has 'i' -> mismatch!
 *   Therefore, the longest common prefix is "fl".
 *
 * SAMPLE INPUT 1:
 *   strs = ["dog", "racecar", "car"]
 *
 * SAMPLE OUTPUT 1:
 *   ""
 *
 * EXPLANATION 1:
 *   There is no common prefix among the input strings at index 0.
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (strs = ["flower", "flow", "flight"]):
 * ----------------------------------------------------------------------------
 * Approach: Vertical Scanning (Column-by-Column comparison)
 * Use strs[0] ("flower") as the reference string. Iterate character index `i`
 * from 0 to strs[0].length() - 1, and compare strs[0].charAt(i) against the
 * character at index `i` of every other string strs[j] (j = 1 .. N-1).
 *
 * - i = 0, ch = 'f' (from "flower"):
 *     j = 1 ("flow"):   i < 4 and 'f' == 'f' -> match
 *     j = 2 ("flight"): i < 6 and 'f' == 'f' -> match
 *
 * - i = 1, ch = 'l' (from "flower"):
 *     j = 1 ("flow"):   i < 4 and 'l' == 'l' -> match
 *     j = 2 ("flight"): i < 6 and 'l' == 'l' -> match
 *
 * - i = 2, ch = 'o' (from "flower"):
 *     j = 1 ("flow"):   i < 4 and 'o' == 'o' -> match
 *     j = 2 ("flight"): i < 6 and 'i' != 'o' -> MISMATCH!
 *     Immediately return strs[0].substring(0, 2) -> "fl".
 *
 * Edge Cases Handled:
 * 1. Null or empty array -> returns ""
 * 2. Shorter string later in array (e.g., ["flower", "flow"]) -> when i == 4,
 *    `i == strs[1].length()` triggers immediate return of "flow" without
 *    throwing StringIndexOutOfBoundsException.
 *
 * Time Complexity:  O(S) where S is the sum of all characters across all strings
 * Space Complexity: O(1) auxiliary space
 * ============================================================================
 */
public class LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Scan each character column `i` of the first string
        for (int i = 0; i < strs[0].length(); i++) {
            char currentChar = strs[0].charAt(i);

            // Compare this character with every other string at the same index `i`
            for (int j = 1; j < strs.length; j++) {
                // Stop if string `j` has ended OR has a different character at index `i`
                if (i == strs[j].length() || strs[j].charAt(i) != currentChar) {
                    return strs[0].substring(0, i);
                }
            }
        }

        // Entire first string is a common prefix across all strings
        return strs[0];
    }

    public static void main(String[] args) {
        String[] sample0 = {"flower", "flow", "flight"};
        System.out.println("Sample 0 Input:  " + Arrays.toString(sample0));
        System.out.println("Sample 0 Output: \"" + longestCommonPrefix(sample0) + "\"");
        // Expected: "fl"

        String[] sample1 = {"dog", "racecar", "car"};
        System.out.println("\nSample 1 Input:  " + Arrays.toString(sample1));
        System.out.println("Sample 1 Output: \"" + longestCommonPrefix(sample1) + "\"");
        // Expected: ""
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

## 5. Polynomial String to Coefficient Array (BNP Paribas HackerRank)

**Class:** `PolynomialToCoefficients`
**Source:** [`PolynomialToCoefficients.java`](PolynomialToCoefficients.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 1: Polynomial String to Coefficient Array (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
You are given a mathematical polynomial expression represented as a string
`poly` in variable `x`. Your task is to parse the expression and return a
list/array of strings representing the coefficients [a_0, a_1, ..., a_n],
where a_i is the coefficient of x^i and n is the highest degree of the
polynomial. Each coefficient must be formatted to 5 decimal places.

INPUT FORMAT:
A single string `poly` containing terms separated by '+' or '-' operators,
constants, 'x', and powers 'x^k'.

CONSTRAINTS:
- 1 <= poly.length <= 1000
- Exponents k are non-negative integers (0 <= k <= 50).
- Coefficients can be integers or decimals.

SAMPLE INPUT 0:
  x^2 - 3x^3 + 4

SAMPLE OUTPUT 0:
  [4.00000, 0.00000, 1.00000, -3.00000]

EXPLANATION 0:
- Constant term (x^0):  4  -> 4.00000
- Linear term (x^1):   missing -> 0.00000
- Quadratic term (x^2): 1  -> 1.00000
- Cubic term (x^3):    -3  -> -3.00000

LOGIC & STEP-BY-STEP DRY RUN (Input: "x^2 - 3x^3 + 4"):
1. Strip all whitespace:
     "x^2 - 3x^3 + 4"  -->  "x^2-3x^3+4"
2. Replace "-" with "+-" (after index 0) so splitting on "\\+" keeps signs:
     "x^2+-3x^3+4"  -->  split("\\+")  -->  ["x^2", "-3x^3", "4"]
3. Parse each token into (exponent, coefficient):
     - Token "x^2":   contains 'x' and '^'. Part before 'x' is "" -> coeff = 1.0, exp = 2
     - Token "-3x^3": contains 'x' and '^'. Part before 'x' is "-3" -> coeff = -3.0, exp = 3
     - Token "4":     no 'x'. Constant term -> coeff = 4.0, exp = 0
4. Track highest exponent seen: maxExp = 3.
5. Build result from degree 0 to 3:
     - i = 0 -> map.getOrDefault(0, 0.0) = 4.0   -> "4.00000"
     - i = 1 -> map.getOrDefault(1, 0.0) = 0.0   -> "0.00000"
     - i = 2 -> map.getOrDefault(2, 0.0) = 1.0   -> "1.00000"
     - i = 3 -> map.getOrDefault(3, 0.0) = -3.0  -> "-3.00000"

Time Complexity:  O(N) where N is length of string
Space Complexity: O(D) where D is maximum polynomial degree

Map stores: Exponent -> Summed Coefficient (handles duplicate degrees like "2x + 3x")
Step 1: Remove all spaces
Step 2: Normalize '-' into '+-' (preserving any leading '-' at index 0)
Step 3: Parse coefficient and exponent for every term
Constant term (e.g., "4" or "-7.5") -> degree is 0
Variable term (e.g., "x", "-x", "3x", "-3x^3", "x^2")
Step 4: Format coefficients from x^0 up to x^maxExp to 5 decimal places
Prevent "-0.00000" formatting artifact
Expected: [4.00000, 0.00000, 1.00000, -3.00000]
Expected: [-3.00000, 3.00000, 0.00000, 0.00000, 2.50000]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "x^2 - 3x^3 + 4"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13
value : x ^ 2 _ - _ 3 x ^ 3 _ + _ 4
```

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (Input: "x^2 - 3x^3 + 4"):
1. Strip all whitespace:
     "x^2 - 3x^3 + 4"  -->  "x^2-3x^3+4"
2. Replace "-" with "+-" (after index 0) so splitting on "\\+" keeps signs:
     "x^2+-3x^3+4"  -->  split("\\+")  -->  ["x^2", "-3x^3", "4"]
3. Parse each token into (exponent, coefficient):
     - Token "x^2":   contains 'x' and '^'. Part before 'x' is "" -> coeff = 1.0, exp = 2
     - Token "-3x^3": contains 'x' and '^'. Part before 'x' is "-3" -> coeff = -3.0, exp = 3
     - Token "4":     no 'x'. Constant term -> coeff = 4.0, exp = 0
4. Track highest exponent seen: maxExp = 3.
5. Build result from degree 0 to 3:
     - i = 0 -> map.getOrDefault(0, 0.0) = 4.0   -> "4.00000"
     - i = 1 -> map.getOrDefault(1, 0.0) = 0.0   -> "0.00000"
     - i = 2 -> map.getOrDefault(2, 0.0) = 1.0   -> "1.00000"
     - i = 3 -> map.getOrDefault(3, 0.0) = -3.0  -> "-3.00000"

Time Complexity:  O(N) where N is length of string
Space Complexity: O(D) where D is maximum polynomial degree

Map stores: Exponent -> Summed Coefficient (handles duplicate degrees like "2x + 3x")
Step 1: Remove all spaces
Step 2: Normalize '-' into '+-' (preserving any leading '-' at index 0)
Step 3: Parse coefficient and exponent for every term
Constant term (e.g., "4" or "-7.5") -> degree is 0
Variable term (e.g., "x", "-x", "3x", "-3x^3", "x^2")
Step 4: Format coefficients from x^0 up to x^maxExp to 5 decimal places
Prevent "-0.00000" formatting artifact
Expected: [4.00000, 0.00000, 1.00000, -3.00000]
Expected: [-3.00000, 3.00000, 0.00000, 0.00000, 2.50000]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 1. Strip all whitespace: |
| Time Complexity: O(N) where N is length of string |
| Space Complexity: O(D) where D is maximum polynomial degree |

### Exact solution code

<details>
<summary>Open `PolynomialToCoefficients.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 1: Polynomial String to Coefficient Array (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * You are given a mathematical polynomial expression represented as a string
 * `poly` in variable `x`. Your task is to parse the expression and return a
 * list/array of strings representing the coefficients [a_0, a_1, ..., a_n],
 * where a_i is the coefficient of x^i and n is the highest degree of the
 * polynomial. Each coefficient must be formatted to 5 decimal places.
 *
 * INPUT FORMAT:
 * A single string `poly` containing terms separated by '+' or '-' operators,
 * constants, 'x', and powers 'x^k'.
 *
 * CONSTRAINTS:
 * - 1 <= poly.length <= 1000
 * - Exponents k are non-negative integers (0 <= k <= 50).
 * - Coefficients can be integers or decimals.
 *
 * SAMPLE INPUT 0:
 *   x^2 - 3x^3 + 4
 *
 * SAMPLE OUTPUT 0:
 *   [4.00000, 0.00000, 1.00000, -3.00000]
 *
 * EXPLANATION 0:
 * - Constant term (x^0):  4  -> 4.00000
 * - Linear term (x^1):   missing -> 0.00000
 * - Quadratic term (x^2): 1  -> 1.00000
 * - Cubic term (x^3):    -3  -> -3.00000
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (Input: "x^2 - 3x^3 + 4"):
 * ----------------------------------------------------------------------------
 * 1. Strip all whitespace:
 *      "x^2 - 3x^3 + 4"  -->  "x^2-3x^3+4"
 * 2. Replace "-" with "+-" (after index 0) so splitting on "\\+" keeps signs:
 *      "x^2+-3x^3+4"  -->  split("\\+")  -->  ["x^2", "-3x^3", "4"]
 * 3. Parse each token into (exponent, coefficient):
 *      - Token "x^2":   contains 'x' and '^'. Part before 'x' is "" -> coeff = 1.0, exp = 2
 *      - Token "-3x^3": contains 'x' and '^'. Part before 'x' is "-3" -> coeff = -3.0, exp = 3
 *      - Token "4":     no 'x'. Constant term -> coeff = 4.0, exp = 0
 * 4. Track highest exponent seen: maxExp = 3.
 * 5. Build result from degree 0 to 3:
 *      - i = 0 -> map.getOrDefault(0, 0.0) = 4.0   -> "4.00000"
 *      - i = 1 -> map.getOrDefault(1, 0.0) = 0.0   -> "0.00000"
 *      - i = 2 -> map.getOrDefault(2, 0.0) = 1.0   -> "1.00000"
 *      - i = 3 -> map.getOrDefault(3, 0.0) = -3.0  -> "-3.00000"
 *
 * Time Complexity:  O(N) where N is length of string
 * Space Complexity: O(D) where D is maximum polynomial degree
 * ============================================================================
 */
public class PolynomialToCoefficients {

    public static List<String> parsePolynomial(String poly) {
        // Map stores: Exponent -> Summed Coefficient (handles duplicate degrees like "2x + 3x")
        Map<Integer, Double> termMap = new HashMap<>();
        int maxExp = 0;

        // Step 1: Remove all spaces
        String cleaned = poly.replaceAll("\\s+", "");
        if (cleaned.isEmpty()) return Collections.emptyList();

        // Step 2: Normalize '-' into '+-' (preserving any leading '-' at index 0)
        String normalized = cleaned.charAt(0) + cleaned.substring(1).replace("-", "+-");
        String[] terms = normalized.split("\\+");

        // Step 3: Parse coefficient and exponent for every term
        for (String term : terms) {
            if (term.isEmpty()) continue;

            double coeff;
            int exp;

            if (!term.contains("x")) {
                // Constant term (e.g., "4" or "-7.5") -> degree is 0
                coeff = Double.parseDouble(term);
                exp = 0;
            } else {
                // Variable term (e.g., "x", "-x", "3x", "-3x^3", "x^2")
                int xIndex = term.indexOf('x');
                String coeffPart = term.substring(0, xIndex);

                if (coeffPart.isEmpty() || coeffPart.equals("+")) {
                    coeff = 1.0;
                } else if (coeffPart.equals("-")) {
                    coeff = -1.0;
                } else {
                    coeff = Double.parseDouble(coeffPart);
                }

                if (term.contains("^")) {
                    exp = Integer.parseInt(term.substring(term.indexOf('^') + 1));
                } else {
                    exp = 1;
                }
            }

            maxExp = Math.max(maxExp, exp);
            termMap.put(exp, termMap.getOrDefault(exp, 0.0) + coeff);
        }

        // Step 4: Format coefficients from x^0 up to x^maxExp to 5 decimal places
        List<String> result = new ArrayList<>();
        for (int i = 0; i <= maxExp; i++) {
            double val = termMap.getOrDefault(i, 0.0);
            // Prevent "-0.00000" formatting artifact
            if (Math.abs(val) < 1e-9) val = 0.0;
            result.add(String.format(Locale.US, "%.5f", val));
        }

        return result;
    }

    public static void main(String[] args) {
        String sample0 = "x^2 - 3x^3 + 4";
        System.out.println("Sample 0 Input:  " + sample0);
        System.out.println("Sample 0 Output: " + parsePolynomial(sample0));
        // Expected: [4.00000, 0.00000, 1.00000, -3.00000]

        String sample1 = "-x + 2.5x^4 - 3 + 4x";
        System.out.println("\nSample 1 Input:  " + sample1);
        System.out.println("Sample 1 Output: " + parsePolynomial(sample1));
        // Expected: [-3.00000, 3.00000, 0.00000, 0.00000, 2.50000]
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

## 6. Repeated String (BNP Paribas HackerRank)

**Class:** `RepeatedString`
**Source:** [`RepeatedString.java`](RepeatedString.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 8: Repeated String (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
There is a string `s` of lowercase English letters that is repeated infinitely
many times. Given an integer `n`, find and print the number of letter 'a's in
the first `n` letters of the infinite string.

INPUT FORMAT:
- The first line contains a single string `s`.
- The second line contains a single long integer `n`.

CONSTRAINTS:
- 1 <= s.length <= 100
- 1 <= n <= 10^12
- For 25% of test cases, n <= 10^6.

SAMPLE INPUT 0:
  s = "aba"
  n = 10

SAMPLE OUTPUT 0:
  7

EXPLANATION 0:
  The first n = 10 letters of the infinite string are "abaabaabaa".
  Because there are 7 'a's, we return 7.

SAMPLE INPUT 1:
  s = "a"
  n = 1000000000000

SAMPLE OUTPUT 1:
  1000000000000

LOGIC & STEP-BY-STEP DRY RUN (s = "aba", n = 10):
Because `n` can be up to 10^12, building the repeated string causes an
OutOfMemoryError and Time Limit Exceeded. Use integer division and modulo!

1. Let len = s.length() = 3.
2. Count occurrences of 'a' in ONE full copy of `s` ("aba"):
     countInSingle = 2 (indices 0 and 2).
3. Find how many complete copies of `s` fit inside `n` characters:
     fullRepeats = n / len = 10 / 3 = 3 complete copies ("aba" + "aba" + "aba").
     Contribution from full copies = fullRepeats * countInSingle = 3 * 2 = 6.
4. Find the leftover prefix length using modulo:
     remainder = n % len = 10 % 3 = 1 character (s.substring(0, 1) -> "a").
5. Count 'a's in the first `remainder` (1) characters of `s`:
     index 0 is 'a' -> remainderCount = 1.
6. Total = 6 + 1 = 7.

Critical Edge Case: Use `long` everywhere; `int` overflows past 2.14 * 10^9.

Time Complexity:  O(L) where L = s.length() (at most 100 operations)
Space Complexity: O(1)

Step 1: Count 'a' in a single full instance of `s`
Step 2: Calculate full repeats and remaining prefix length
Step 3: Count 'a' in the partial leftover prefix of length `remainder`
Expected: 7
Expected: 1000000000000
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "aba"

index : 0 1 2
value : a b a
```

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (s = "aba", n = 10):
Because `n` can be up to 10^12, building the repeated string causes an
OutOfMemoryError and Time Limit Exceeded. Use integer division and modulo!

1. Let len = s.length() = 3.
2. Count occurrences of 'a' in ONE full copy of `s` ("aba"):
     countInSingle = 2 (indices 0 and 2).
3. Find how many complete copies of `s` fit inside `n` characters:
     fullRepeats = n / len = 10 / 3 = 3 complete copies ("aba" + "aba" + "aba").
     Contribution from full copies = fullRepeats * countInSingle = 3 * 2 = 6.
4. Find the leftover prefix length using modulo:
     remainder = n % len = 10 % 3 = 1 character (s.substring(0, 1) -> "a").
5. Count 'a's in the first `remainder` (1) characters of `s`:
     index 0 is 'a' -> remainderCount = 1.
6. Total = 6 + 1 = 7.

Critical Edge Case: Use `long` everywhere; `int` overflows past 2.14 * 10^9.

Time Complexity:  O(L) where L = s.length() (at most 100 operations)
Space Complexity: O(1)

Step 1: Count 'a' in a single full instance of `s`
Step 2: Calculate full repeats and remaining prefix length
Step 3: Count 'a' in the partial leftover prefix of length `remainder`
Expected: 7
Expected: 1000000000000
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(L) where L = s.length() (at most 100 operations) |
| Space Complexity: O(1) |

### Exact solution code

<details>
<summary>Open `RepeatedString.java`</summary>

```java
package DSA.BNP;

/**
 * ============================================================================
 * QUESTION 8: Repeated String (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * There is a string `s` of lowercase English letters that is repeated infinitely
 * many times. Given an integer `n`, find and print the number of letter 'a's in
 * the first `n` letters of the infinite string.
 *
 * INPUT FORMAT:
 * - The first line contains a single string `s`.
 * - The second line contains a single long integer `n`.
 *
 * CONSTRAINTS:
 * - 1 <= s.length <= 100
 * - 1 <= n <= 10^12
 * - For 25% of test cases, n <= 10^6.
 *
 * SAMPLE INPUT 0:
 *   s = "aba"
 *   n = 10
 *
 * SAMPLE OUTPUT 0:
 *   7
 *
 * EXPLANATION 0:
 *   The first n = 10 letters of the infinite string are "abaabaabaa".
 *   Because there are 7 'a's, we return 7.
 *
 * SAMPLE INPUT 1:
 *   s = "a"
 *   n = 1000000000000
 *
 * SAMPLE OUTPUT 1:
 *   1000000000000
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (s = "aba", n = 10):
 * ----------------------------------------------------------------------------
 * Because `n` can be up to 10^12, building the repeated string causes an
 * OutOfMemoryError and Time Limit Exceeded. Use integer division and modulo!
 *
 * 1. Let len = s.length() = 3.
 * 2. Count occurrences of 'a' in ONE full copy of `s` ("aba"):
 *      countInSingle = 2 (indices 0 and 2).
 * 3. Find how many complete copies of `s` fit inside `n` characters:
 *      fullRepeats = n / len = 10 / 3 = 3 complete copies ("aba" + "aba" + "aba").
 *      Contribution from full copies = fullRepeats * countInSingle = 3 * 2 = 6.
 * 4. Find the leftover prefix length using modulo:
 *      remainder = n % len = 10 % 3 = 1 character (s.substring(0, 1) -> "a").
 * 5. Count 'a's in the first `remainder` (1) characters of `s`:
 *      index 0 is 'a' -> remainderCount = 1.
 * 6. Total = 6 + 1 = 7.
 *
 * Critical Edge Case: Use `long` everywhere; `int` overflows past 2.14 * 10^9.
 *
 * Time Complexity:  O(L) where L = s.length() (at most 100 operations)
 * Space Complexity: O(1)
 * ============================================================================
 */
public class RepeatedString {

    public static long repeatedString(String s, long n) {
        if (s == null || s.isEmpty() || n <= 0) return 0L;

        long len = s.length();
        long countInSingle = 0;

        // Step 1: Count 'a' in a single full instance of `s`
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == 'a') {
                countInSingle++;
            }
        }

        // Step 2: Calculate full repeats and remaining prefix length
        long fullRepeats = n / len;
        long remainder = n % len;

        long totalCount = fullRepeats * countInSingle;

        // Step 3: Count 'a' in the partial leftover prefix of length `remainder`
        for (int i = 0; i < remainder; i++) {
            if (s.charAt(i) == 'a') {
                totalCount++;
            }
        }

        return totalCount;
    }

    public static void main(String[] args) {
        System.out.println("Sample 0 (\"aba\", 10): " + repeatedString("aba", 10L));
        // Expected: 7

        System.out.println("Sample 1 (\"a\", 1000000000000): " + repeatedString("a", 1_000_000_000_000L));
        // Expected: 1000000000000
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

## 7. Sherlock and Anagrams (BNP Paribas HackerRank)

**Class:** `SherlockAndAnagrams`
**Source:** [`SherlockAndAnagrams.java`](SherlockAndAnagrams.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 7: Sherlock and Anagrams (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
Two strings are anagrams of each other if the letters of one string can be
rearranged to form the other string. Given a string `s`, find the number of
pairs of substrings of the string that are anagrams of each other.

INPUT FORMAT:
A single string `s` consisting of lowercase English letters.

CONSTRAINTS:
- 2 <= s.length <= 100
- s contains only lowercase ASCII characters 'a'-'z'.

SAMPLE INPUT 0:
  s = "abba"

SAMPLE OUTPUT 0:
  4

EXPLANATION 0:
  The list of all anagrammatic pairs in "abba" is:
  1. [s[0..0], s[3..3]] -> ("a", "a")
  2. [s[1..1], s[2..2]] -> ("b", "b")
  3. [s[0..1], s[2..3]] -> ("ab", "ba")
  4. [s[0..2], s[1..3]] -> ("abb", "bba")
  Total pairs = 4.

SAMPLE INPUT 1:
  s = "abcd"

SAMPLE OUTPUT 1:
  0

LOGIC & STEP-BY-STEP DRY RUN (s = "abba"):
Two substrings are anagrams if and only if they have the EXACT SAME character
frequency signature (or identical sorted characters).

1. Generate all substrings s[i..j] (0 <= i <= j < N).
2. Compute a canonical 26-char frequency signature for each substring and
   store its count in a HashMap<String, Integer>.

Tracing frequencies for s = "abba":
- Length 1 substrings:
    "a" (idx 0), "a" (idx 3) -> signature for 'a': count = 2
    "b" (idx 1), "b" (idx 2) -> signature for 'b': count = 2
- Length 2 substrings:
    "ab" (0..1), "ba" (2..3) -> signature for 'a':1,'b':1 -> count = 2
    "bb" (1..2)              -> signature for 'b':2       -> count = 1
- Length 3 substrings:
    "abb" (0..2), "bba" (1..3) -> signature for 'a':1,'b':2 -> count = 2
- Length 4 substring:
    "abba" (0..3)              -> signature for 'a':2,'b':2 -> count = 1

3. If a signature appears `k` times, the number of unordered pairs we can
   form from those `k` substrings is k * (k - 1) / 2:
     - 'a' (k=2):   2 * 1 / 2 = 1 pair
     - 'b' (k=2):   2 * 1 / 2 = 1 pair
     - 'ab' (k=2):  2 * 1 / 2 = 1 pair
     - 'abb' (k=2): 2 * 1 / 2 = 1 pair
   Total = 1 + 1 + 1 + 1 = 4 pairs.

Time Complexity:  O(N^2) using sliding frequency updates per start index `i`
Space Complexity: O(N^2) to store substring signatures in the map

Fix starting index `i` of substring
Extend ending index `j` from `i` to `n - 1`
Convert int[26] frequency table into a unique immutable map key
Sum nC2 = count * (count - 1) / 2 for every anagram group
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "abba"

index : 0 1 2 3
value : a b b a
```

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (s = "abba"):
Two substrings are anagrams if and only if they have the EXACT SAME character
frequency signature (or identical sorted characters).

1. Generate all substrings s[i..j] (0 <= i <= j < N).
2. Compute a canonical 26-char frequency signature for each substring and
   store its count in a HashMap<String, Integer>.

Tracing frequencies for s = "abba":
- Length 1 substrings:
    "a" (idx 0), "a" (idx 3) -> signature for 'a': count = 2
    "b" (idx 1), "b" (idx 2) -> signature for 'b': count = 2
- Length 2 substrings:
    "ab" (0..1), "ba" (2..3) -> signature for 'a':1,'b':1 -> count = 2
    "bb" (1..2)              -> signature for 'b':2       -> count = 1
- Length 3 substrings:
    "abb" (0..2), "bba" (1..3) -> signature for 'a':1,'b':2 -> count = 2
- Length 4 substring:
    "abba" (0..3)              -> signature for 'a':2,'b':2 -> count = 1

3. If a signature appears `k` times, the number of unordered pairs we can
   form from those `k` substrings is k * (k - 1) / 2:
     - 'a' (k=2):   2 * 1 / 2 = 1 pair
     - 'b' (k=2):   2 * 1 / 2 = 1 pair
     - 'ab' (k=2):  2 * 1 / 2 = 1 pair
     - 'abb' (k=2): 2 * 1 / 2 = 1 pair
   Total = 1 + 1 + 1 + 1 = 4 pairs.

Time Complexity:  O(N^2) using sliding frequency updates per start index `i`
Space Complexity: O(N^2) to store substring signatures in the map

Fix starting index `i` of substring
Extend ending index `j` from `i` to `n - 1`
Convert int[26] frequency table into a unique immutable map key
Sum nC2 = count * (count - 1) / 2 for every anagram group
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N^2) using sliding frequency updates per start index `i` |
| Space Complexity: O(N^2) to store substring signatures in the map |

### Exact solution code

<details>
<summary>Open `SherlockAndAnagrams.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 7: Sherlock and Anagrams (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * Two strings are anagrams of each other if the letters of one string can be
 * rearranged to form the other string. Given a string `s`, find the number of
 * pairs of substrings of the string that are anagrams of each other.
 *
 * INPUT FORMAT:
 * A single string `s` consisting of lowercase English letters.
 *
 * CONSTRAINTS:
 * - 2 <= s.length <= 100
 * - s contains only lowercase ASCII characters 'a'-'z'.
 *
 * SAMPLE INPUT 0:
 *   s = "abba"
 *
 * SAMPLE OUTPUT 0:
 *   4
 *
 * EXPLANATION 0:
 *   The list of all anagrammatic pairs in "abba" is:
 *   1. [s[0..0], s[3..3]] -> ("a", "a")
 *   2. [s[1..1], s[2..2]] -> ("b", "b")
 *   3. [s[0..1], s[2..3]] -> ("ab", "ba")
 *   4. [s[0..2], s[1..3]] -> ("abb", "bba")
 *   Total pairs = 4.
 *
 * SAMPLE INPUT 1:
 *   s = "abcd"
 *
 * SAMPLE OUTPUT 1:
 *   0
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (s = "abba"):
 * ----------------------------------------------------------------------------
 * Two substrings are anagrams if and only if they have the EXACT SAME character
 * frequency signature (or identical sorted characters).
 *
 * 1. Generate all substrings s[i..j] (0 <= i <= j < N).
 * 2. Compute a canonical 26-char frequency signature for each substring and
 *    store its count in a HashMap<String, Integer>.
 *
 * Tracing frequencies for s = "abba":
 * - Length 1 substrings:
 *     "a" (idx 0), "a" (idx 3) -> signature for 'a': count = 2
 *     "b" (idx 1), "b" (idx 2) -> signature for 'b': count = 2
 * - Length 2 substrings:
 *     "ab" (0..1), "ba" (2..3) -> signature for 'a':1,'b':1 -> count = 2
 *     "bb" (1..2)              -> signature for 'b':2       -> count = 1
 * - Length 3 substrings:
 *     "abb" (0..2), "bba" (1..3) -> signature for 'a':1,'b':2 -> count = 2
 * - Length 4 substring:
 *     "abba" (0..3)              -> signature for 'a':2,'b':2 -> count = 1
 *
 * 3. If a signature appears `k` times, the number of unordered pairs we can
 *    form from those `k` substrings is k * (k - 1) / 2:
 *      - 'a' (k=2):   2 * 1 / 2 = 1 pair
 *      - 'b' (k=2):   2 * 1 / 2 = 1 pair
 *      - 'ab' (k=2):  2 * 1 / 2 = 1 pair
 *      - 'abb' (k=2): 2 * 1 / 2 = 1 pair
 *    Total = 1 + 1 + 1 + 1 = 4 pairs.
 *
 * Time Complexity:  O(N^2) using sliding frequency updates per start index `i`
 * Space Complexity: O(N^2) to store substring signatures in the map
 * ============================================================================
 */
public class SherlockAndAnagrams {

    public static int sherlockAndAnagrams(String s) {
        Map<String, Integer> signatureCounts = new HashMap<>();
        int n = s.length();

        // Fix starting index `i` of substring
        for (int i = 0; i < n; i++) {
            int[] freq = new int[26]; // Reset frequency array for each new start `i`

            // Extend ending index `j` from `i` to `n - 1`
            for (int j = i; j < n; j++) {
                freq[s.charAt(j) - 'a']++;

                // Convert int[26] frequency table into a unique immutable map key
                String signature = Arrays.toString(freq);
                signatureCounts.put(signature, signatureCounts.getOrDefault(signature, 0) + 1);
            }
        }

        // Sum nC2 = count * (count - 1) / 2 for every anagram group
        int totalPairs = 0;
        for (int count : signatureCounts.values()) {
            if (count > 1) {
                totalPairs += (count * (count - 1)) / 2;
            }
        }

        return totalPairs;
    }

    public static void main(String[] args) {
        System.out.println("Sample 0 (\"abba\"): " + sherlockAndAnagrams("abba")); // Expected: 4
        System.out.println("Sample 1 (\"abcd\"): " + sherlockAndAnagrams("abcd")); // Expected: 0
        System.out.println("Sample 2 (\"kkkk\"): " + sherlockAndAnagrams("kkkk")); // Expected: 10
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

## 8. Sliding Window Maximum (BNP Paribas HackerRank)

**Class:** `SlidingWindowMaximum`
**Source:** [`SlidingWindowMaximum.java`](SlidingWindowMaximum.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 3: Sliding Window Maximum (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
You are given an array of integers `nums`, and there is a sliding window of
size `k` which is moving from the very left of the array to the very right.
You can only see the `k` numbers in the window. Each time the sliding window
moves right by one position, return the max sliding window.

INPUT FORMAT:
- An integer array `nums` of length n
- An integer `k` representing the window size

CONSTRAINTS:
- 1 <= nums.length <= 10^5
- -10^4 <= nums[i] <= 10^4
- 1 <= k <= nums.length

SAMPLE INPUT 0:
  nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3

SAMPLE OUTPUT 0:
  [3, 3, 5, 5, 6, 7]

EXPLANATION 0:
  Window position                Max
  ---------------               -----
  [1  3  -1] -3  5  3  6  7       3
   1 [3  -1  -3] 5  3  6  7       3
   1  3 [-1  -3  5] 3  6  7       5
   1  3  -1 [-3  5  3] 6  7       5
   1  3  -1  -3 [5  3  6] 7       6
   1  3  -1  -3  5 [3  6  7]      7

LOGIC & STEP-BY-STEP DRY RUN (nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3):
Use a Monotonic Decreasing Deque storing INDICES of useful elements.
- Front of deque (peekFirst) is ALWAYS the index of the current window max.
- Before adding index `i`, pop any index from the back whose value is < nums[i]
  (because that smaller value can never be the max while nums[i] is in window).

i = 0 (val = 1):  deque=[] -> offer(0) -> deque=[0(1)]
i = 1 (val = 3):  3 > nums[0](1) -> popBack(0) -> offer(1) -> deque=[1(3)]
i = 2 (val = -1): -1 < nums[1](3) -> offer(2) -> deque=[1(3), 2(-1)]
                  i >= 2 -> record nums[1] = 3.  Result = [3]
i = 3 (val = -3): -3 < nums[2](-1) -> offer(3) -> deque=[1(3), 2(-1), 3(-3)]
                  i >= 2 -> record nums[1] = 3.  Result = [3, 3]
i = 4 (val = 5):  Index 1 < (4 - 3 + 1 = 2) -> out of window, popFront(1).
                  5 > nums[3](-3) & nums[2](-1) -> popBack(3), popBack(2).
                  offer(4) -> deque=[4(5)].
                  i >= 2 -> record nums[4] = 5.  Result = [3, 3, 5]
i = 5 (val = 3):  3 < nums[4](5) -> offer(5) -> deque=[4(5), 5(3)]
                  i >= 2 -> record nums[4] = 5.  Result = [3, 3, 5, 5]
i = 6 (val = 6):  6 > nums[5](3) & nums[4](5) -> popBack(5), popBack(4).
                  offer(6) -> deque=[6(6)].
                  i >= 2 -> record nums[6] = 6.  Result = [3, 3, 5, 5, 6]
i = 7 (val = 7):  7 > nums[6](6) -> popBack(6) -> offer(7) -> deque=[7(7)].
                  i >= 2 -> record nums[7] = 7.  Result = [3, 3, 5, 5, 6, 7]

Time Complexity:  O(N) - each index is pushed and popped at most once
Space Complexity: O(K) - deque holds at most k indices

1. Remove front index if it has slid outside the window [i - k + 1, i]
2. Remove all back indices whose values are smaller than current nums[i]
3. Push current index onto the back of the deque
4. Once first full window of size k is formed (i >= k - 1), record max
Expected: [3, 3, 5, 5, 6, 7]
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3):
Use a Monotonic Decreasing Deque storing INDICES of useful elements.
- Front of deque (peekFirst) is ALWAYS the index of the current window max.
- Before adding index `i`, pop any index from the back whose value is < nums[i]
  (because that smaller value can never be the max while nums[i] is in window).

i = 0 (val = 1):  deque=[] -> offer(0) -> deque=[0(1)]
i = 1 (val = 3):  3 > nums[0](1) -> popBack(0) -> offer(1) -> deque=[1(3)]
i = 2 (val = -1): -1 < nums[1](3) -> offer(2) -> deque=[1(3), 2(-1)]
                  i >= 2 -> record nums[1] = 3.  Result = [3]
i = 3 (val = -3): -3 < nums[2](-1) -> offer(3) -> deque=[1(3), 2(-1), 3(-3)]
                  i >= 2 -> record nums[1] = 3.  Result = [3, 3]
i = 4 (val = 5):  Index 1 < (4 - 3 + 1 = 2) -> out of window, popFront(1).
                  5 > nums[3](-3) & nums[2](-1) -> popBack(3), popBack(2).
                  offer(4) -> deque=[4(5)].
                  i >= 2 -> record nums[4] = 5.  Result = [3, 3, 5]
i = 5 (val = 3):  3 < nums[4](5) -> offer(5) -> deque=[4(5), 5(3)]
                  i >= 2 -> record nums[4] = 5.  Result = [3, 3, 5, 5]
i = 6 (val = 6):  6 > nums[5](3) & nums[4](5) -> popBack(5), popBack(4).
                  offer(6) -> deque=[6(6)].
                  i >= 2 -> record nums[6] = 6.  Result = [3, 3, 5, 5, 6]
i = 7 (val = 7):  7 > nums[6](6) -> popBack(6) -> offer(7) -> deque=[7(7)].
                  i >= 2 -> record nums[7] = 7.  Result = [3, 3, 5, 5, 6, 7]

Time Complexity:  O(N) - each index is pushed and popped at most once
Space Complexity: O(K) - deque holds at most k indices

1. Remove front index if it has slid outside the window [i - k + 1, i]
2. Remove all back indices whose values are smaller than current nums[i]
3. Push current index onto the back of the deque
4. Once first full window of size k is formed (i >= k - 1), record max
Expected: [3, 3, 5, 5, 6, 7]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) - each index is pushed and popped at most once |
| Space Complexity: O(K) - deque holds at most k indices |

### Exact solution code

<details>
<summary>Open `SlidingWindowMaximum.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 3: Sliding Window Maximum (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * You are given an array of integers `nums`, and there is a sliding window of
 * size `k` which is moving from the very left of the array to the very right.
 * You can only see the `k` numbers in the window. Each time the sliding window
 * moves right by one position, return the max sliding window.
 *
 * INPUT FORMAT:
 * - An integer array `nums` of length n
 * - An integer `k` representing the window size
 *
 * CONSTRAINTS:
 * - 1 <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 * - 1 <= k <= nums.length
 *
 * SAMPLE INPUT 0:
 *   nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 *
 * SAMPLE OUTPUT 0:
 *   [3, 3, 5, 5, 6, 7]
 *
 * EXPLANATION 0:
 *   Window position                Max
 *   ---------------               -----
 *   [1  3  -1] -3  5  3  6  7       3
 *    1 [3  -1  -3] 5  3  6  7       3
 *    1  3 [-1  -3  5] 3  6  7       5
 *    1  3  -1 [-3  5  3] 6  7       5
 *    1  3  -1  -3 [5  3  6] 7       6
 *    1  3  -1  -3  5 [3  6  7]      7
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3):
 * ----------------------------------------------------------------------------
 * Use a Monotonic Decreasing Deque storing INDICES of useful elements.
 * - Front of deque (peekFirst) is ALWAYS the index of the current window max.
 * - Before adding index `i`, pop any index from the back whose value is < nums[i]
 *   (because that smaller value can never be the max while nums[i] is in window).
 *
 * i = 0 (val = 1):  deque=[] -> offer(0) -> deque=[0(1)]
 * i = 1 (val = 3):  3 > nums[0](1) -> popBack(0) -> offer(1) -> deque=[1(3)]
 * i = 2 (val = -1): -1 < nums[1](3) -> offer(2) -> deque=[1(3), 2(-1)]
 *                   i >= 2 -> record nums[1] = 3.  Result = [3]
 * i = 3 (val = -3): -3 < nums[2](-1) -> offer(3) -> deque=[1(3), 2(-1), 3(-3)]
 *                   i >= 2 -> record nums[1] = 3.  Result = [3, 3]
 * i = 4 (val = 5):  Index 1 < (4 - 3 + 1 = 2) -> out of window, popFront(1).
 *                   5 > nums[3](-3) & nums[2](-1) -> popBack(3), popBack(2).
 *                   offer(4) -> deque=[4(5)].
 *                   i >= 2 -> record nums[4] = 5.  Result = [3, 3, 5]
 * i = 5 (val = 3):  3 < nums[4](5) -> offer(5) -> deque=[4(5), 5(3)]
 *                   i >= 2 -> record nums[4] = 5.  Result = [3, 3, 5, 5]
 * i = 6 (val = 6):  6 > nums[5](3) & nums[4](5) -> popBack(5), popBack(4).
 *                   offer(6) -> deque=[6(6)].
 *                   i >= 2 -> record nums[6] = 6.  Result = [3, 3, 5, 5, 6]
 * i = 7 (val = 7):  7 > nums[6](6) -> popBack(6) -> offer(7) -> deque=[7(7)].
 *                   i >= 2 -> record nums[7] = 7.  Result = [3, 3, 5, 5, 6, 7]
 *
 * Time Complexity:  O(N) - each index is pushed and popped at most once
 * Space Complexity: O(K) - deque holds at most k indices
 * ============================================================================
 */
public class SlidingWindowMaximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return new int[0];

        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // Stores indices in decreasing value order

        for (int i = 0; i < n; i++) {
            // 1. Remove front index if it has slid outside the window [i - k + 1, i]
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // 2. Remove all back indices whose values are smaller than current nums[i]
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            // 3. Push current index onto the back of the deque
            deque.offerLast(i);

            // 4. Once first full window of size k is formed (i >= k - 1), record max
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        System.out.println("Sample 0 Input:  nums = " + Arrays.toString(nums) + ", k = " + k);
        System.out.println("Sample 0 Output: " + Arrays.toString(maxSlidingWindow(nums, k)));
        // Expected: [3, 3, 5, 5, 6, 7]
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

## 9. Special String Again (BNP Paribas HackerRank)

**Class:** `SpecialStringAgain`
**Source:** [`SpecialStringAgain.java`](SpecialStringAgain.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 10: Special String Again (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
A string is said to be a "special string" if either of two conditions is met:
  1. All of the characters are the same, e.g., "aaa".
  2. All characters except the middle one are the same, e.g., "aadaa".
A special substring is any substring of a string which meets one of those
criteria. Given a string `s`, determine how many special substrings can be
formed from it.

INPUT FORMAT:
- An integer `n`, the length of string `s`
- A string `s`

CONSTRAINTS:
- 1 <= n <= 10^6
- All characters in `s` are lowercase English letters 'a'-'z'.

SAMPLE INPUT 0:
  n = 7, s = "abcbaba"

SAMPLE OUTPUT 0:
  10

EXPLANATION 0:
  The 10 special substrings of "abcbaba" are:
  - 7 single characters: "a", "b", "c", "b", "a", "b", "a" (Rule 1)
  - 3 middle-pivot substrings: "bcb", "bab", "aba" (Rule 2)
  Total = 10.

SAMPLE INPUT 1:
  n = 4, s = "aaaa"

SAMPLE OUTPUT 1:
  10

EXPLANATION 1:
  "a" (4), "aa" (3), "aaa" (2), "aaaa" (1) -> 4 + 3 + 2 + 1 = 10.

LOGIC & STEP-BY-STEP DRY RUN (s = "abcbaba"):
Because n <= 10^6, O(N^2) substring generation will time out.
Compress consecutive identical characters into Run-Length Pairs (char, count):

Step 1: Build compressed list for "abcbaba":
  [('a', 1), ('b', 1), ('c', 1), ('b', 1), ('a', 1), ('b', 1), ('a', 1)]
  (For "aaaa", this would compress to [('a', 4)]).

Step 2: Count Rule 1 substrings (all characters identical):
  A run of `k` identical characters forms k * (k + 1) / 2 special substrings.
  Each of the 7 runs has count = 1 -> 7 * (1 * 2 / 2) = 7.

Step 3: Count Rule 2 substrings (same outer char around a single pivot):
  Look at every triple of adjacent runs (runs[i-1], runs[i], runs[i+1]):
  If middle run has count == 1 AND runs[i-1].ch == runs[i+1].ch:
    It forms min(runs[i-1].count, runs[i+1].count) valid substrings!
  Checking triples in "abcbaba":
  - ('a',1), ('b',1), ('c',1) -> 'a' != 'c' (0)
  - ('b',1), ('c',1), ('b',1) -> middle count==1 & 'b'=='b' -> +min(1,1) = +1 ("bcb")
  - ('c',1), ('b',1), ('a',1) -> 'c' != 'a' (0)
  - ('b',1), ('a',1), ('b',1) -> middle count==1 & 'b'=='b' -> +min(1,1) = +1 ("bab")
  - ('a',1), ('b',1), ('a',1) -> middle count==1 & 'a'=='a' -> +min(1,1) = +1 ("aba")

Total = 7 + 1 + 1 + 1 = 10.

Time Complexity:  O(N) single pass
Space Complexity: O(N) for run-length list

Helper class representing a contiguous run of identical characters
Step 1: Run-Length Encode the string into contiguous character groups
Step 2: Rule 1 - All characters identical within each single run
Step 3: Rule 2 - Single middle pivot character flanked by identical outer runs
Expected: 10
Expected: 10
Expected: 7 ("a", "s", "a", "s", "d", "asa", "sas")
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "special string"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13
value : s p e c i a l _ s t r i n g
```

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (s = "abcbaba"):
Because n <= 10^6, O(N^2) substring generation will time out.
Compress consecutive identical characters into Run-Length Pairs (char, count):

Step 1: Build compressed list for "abcbaba":
  [('a', 1), ('b', 1), ('c', 1), ('b', 1), ('a', 1), ('b', 1), ('a', 1)]
  (For "aaaa", this would compress to [('a', 4)]).

Step 2: Count Rule 1 substrings (all characters identical):
  A run of `k` identical characters forms k * (k + 1) / 2 special substrings.
  Each of the 7 runs has count = 1 -> 7 * (1 * 2 / 2) = 7.

Step 3: Count Rule 2 substrings (same outer char around a single pivot):
  Look at every triple of adjacent runs (runs[i-1], runs[i], runs[i+1]):
  If middle run has count == 1 AND runs[i-1].ch == runs[i+1].ch:
    It forms min(runs[i-1].count, runs[i+1].count) valid substrings!
  Checking triples in "abcbaba":
  - ('a',1), ('b',1), ('c',1) -> 'a' != 'c' (0)
  - ('b',1), ('c',1), ('b',1) -> middle count==1 & 'b'=='b' -> +min(1,1) = +1 ("bcb")
  - ('c',1), ('b',1), ('a',1) -> 'c' != 'a' (0)
  - ('b',1), ('a',1), ('b',1) -> middle count==1 & 'b'=='b' -> +min(1,1) = +1 ("bab")
  - ('a',1), ('b',1), ('a',1) -> middle count==1 & 'a'=='a' -> +min(1,1) = +1 ("aba")

Total = 7 + 1 + 1 + 1 = 10.

Time Complexity:  O(N) single pass
Space Complexity: O(N) for run-length list

Helper class representing a contiguous run of identical characters
Step 1: Run-Length Encode the string into contiguous character groups
Step 2: Rule 1 - All characters identical within each single run
Step 3: Rule 2 - Single middle pivot character flanked by identical outer runs
Expected: 10
Expected: 10
Expected: 7 ("a", "s", "a", "s", "d", "asa", "sas")
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) single pass |
| Space Complexity: O(N) for run-length list |

### Exact solution code

<details>
<summary>Open `SpecialStringAgain.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 10: Special String Again (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * A string is said to be a "special string" if either of two conditions is met:
 *   1. All of the characters are the same, e.g., "aaa".
 *   2. All characters except the middle one are the same, e.g., "aadaa".
 * A special substring is any substring of a string which meets one of those
 * criteria. Given a string `s`, determine how many special substrings can be
 * formed from it.
 *
 * INPUT FORMAT:
 * - An integer `n`, the length of string `s`
 * - A string `s`
 *
 * CONSTRAINTS:
 * - 1 <= n <= 10^6
 * - All characters in `s` are lowercase English letters 'a'-'z'.
 *
 * SAMPLE INPUT 0:
 *   n = 7, s = "abcbaba"
 *
 * SAMPLE OUTPUT 0:
 *   10
 *
 * EXPLANATION 0:
 *   The 10 special substrings of "abcbaba" are:
 *   - 7 single characters: "a", "b", "c", "b", "a", "b", "a" (Rule 1)
 *   - 3 middle-pivot substrings: "bcb", "bab", "aba" (Rule 2)
 *   Total = 10.
 *
 * SAMPLE INPUT 1:
 *   n = 4, s = "aaaa"
 *
 * SAMPLE OUTPUT 1:
 *   10
 *
 * EXPLANATION 1:
 *   "a" (4), "aa" (3), "aaa" (2), "aaaa" (1) -> 4 + 3 + 2 + 1 = 10.
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (s = "abcbaba"):
 * ----------------------------------------------------------------------------
 * Because n <= 10^6, O(N^2) substring generation will time out.
 * Compress consecutive identical characters into Run-Length Pairs (char, count):
 *
 * Step 1: Build compressed list for "abcbaba":
 *   [('a', 1), ('b', 1), ('c', 1), ('b', 1), ('a', 1), ('b', 1), ('a', 1)]
 *   (For "aaaa", this would compress to [('a', 4)]).
 *
 * Step 2: Count Rule 1 substrings (all characters identical):
 *   A run of `k` identical characters forms k * (k + 1) / 2 special substrings.
 *   Each of the 7 runs has count = 1 -> 7 * (1 * 2 / 2) = 7.
 *
 * Step 3: Count Rule 2 substrings (same outer char around a single pivot):
 *   Look at every triple of adjacent runs (runs[i-1], runs[i], runs[i+1]):
 *   If middle run has count == 1 AND runs[i-1].ch == runs[i+1].ch:
 *     It forms min(runs[i-1].count, runs[i+1].count) valid substrings!
 *   Checking triples in "abcbaba":
 *   - ('a',1), ('b',1), ('c',1) -> 'a' != 'c' (0)
 *   - ('b',1), ('c',1), ('b',1) -> middle count==1 & 'b'=='b' -> +min(1,1) = +1 ("bcb")
 *   - ('c',1), ('b',1), ('a',1) -> 'c' != 'a' (0)
 *   - ('b',1), ('a',1), ('b',1) -> middle count==1 & 'b'=='b' -> +min(1,1) = +1 ("bab")
 *   - ('a',1), ('b',1), ('a',1) -> middle count==1 & 'a'=='a' -> +min(1,1) = +1 ("aba")
 *
 * Total = 7 + 1 + 1 + 1 = 10.
 *
 * Time Complexity:  O(N) single pass
 * Space Complexity: O(N) for run-length list
 * ============================================================================
 */
public class SpecialStringAgain {

    // Helper class representing a contiguous run of identical characters
    static class CharRun {
        char ch;
        long count;

        CharRun(char ch, long count) {
            this.ch = ch;
            this.count = count;
        }
    }

    public static long substrCount(int n, String s) {
        if (s == null || n == 0) return 0L;

        // Step 1: Run-Length Encode the string into contiguous character groups
        List<CharRun> runs = new ArrayList<>();
        int i = 0;
        while (i < n) {
            char current = s.charAt(i);
            long runLength = 0;
            while (i < n && s.charAt(i) == current) {
                runLength++;
                i++;
            }
            runs.add(new CharRun(current, runLength));
        }

        long totalSpecial = 0;

        // Step 2: Rule 1 - All characters identical within each single run
        for (CharRun run : runs) {
            totalSpecial += (run.count * (run.count + 1)) / 2;
        }

        // Step 3: Rule 2 - Single middle pivot character flanked by identical outer runs
        for (int j = 1; j < runs.size() - 1; j++) {
            CharRun prev = runs.get(j - 1);
            CharRun mid = runs.get(j);
            CharRun next = runs.get(j + 1);

            if (mid.count == 1 && prev.ch == next.ch) {
                totalSpecial += Math.min(prev.count, next.count);
            }
        }

        return totalSpecial;
    }

    public static void main(String[] args) {
        String sample0 = "abcbaba";
        System.out.println("Sample 0 (\"abcbaba\"): " + substrCount(sample0.length(), sample0));
        // Expected: 10

        String sample1 = "aaaa";
        System.out.println("Sample 1 (\"aaaa\"):    " + substrCount(sample1.length(), sample1));
        // Expected: 10

        String sample2 = "asasd";
        System.out.println("Sample 2 (\"asasd\"):   " + substrCount(sample2.length(), sample2));
        // Expected: 7 ("a", "s", "a", "s", "d", "asa", "sas")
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

## 10. Target Indices After Sorting Array (BNP Paribas HackerRank)

**Class:** `TargetIndices`
**Source:** [`TargetIndices.java`](TargetIndices.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 6: Target Indices After Sorting Array (BNP Paribas HackerRank)

PROBLEM DESCRIPTION:
You are given a 0-indexed integer array `nums` and a target element `target`.
A target index is an index `i` such that `nums[i] == target` after sorting
`nums` in non-decreasing order.
Return a list of the target indices of `nums` after sorting `nums` in
non-decreasing order. If there are no target indices, return an empty list.
The returned list must be sorted in increasing order.

INPUT FORMAT:
- An integer array `nums`
- An integer `target`

CONSTRAINTS:
- 1 <= nums.length <= 10^5
- 1 <= nums[i], target <= 10^5

SAMPLE INPUT 0:
  nums = [1, 2, 5, 2, 3], target = 2

SAMPLE OUTPUT 0:
  [1, 2]

EXPLANATION 0:
  After sorting, nums is [1, 2, 2, 3, 5].
  The indices where nums[i] == 2 are 1 and 2.

SAMPLE INPUT 1:
  nums = [1, 2, 5, 2, 3], target = 4

SAMPLE OUTPUT 1:
  []

LOGIC & STEP-BY-STEP DRY RUN (nums = [1, 2, 5, 2, 3], target = 2):
Optimal O(N) Counting Approach (No O(N log N) sorting needed!):
In a sorted array, all elements strictly LESS than `target` appear before
`target`, and all elements EQUAL to `target` appear consecutively right after.

Single pass through nums = [1, 2, 5, 2, 3] with target = 2:
- num = 1: 1 < 2  -> lessCount = 1, equalCount = 0
- num = 2: 2 == 2 -> lessCount = 1, equalCount = 1
- num = 5: 5 > 2  -> lessCount = 1, equalCount = 1
- num = 2: 2 == 2 -> lessCount = 1, equalCount = 2
- num = 3: 3 > 2  -> lessCount = 1, equalCount = 2

Result construction:
Since 1 element is smaller than 2, the first '2' lands at index 1 (lessCount).
Since there are 2 occurrences of '2' (equalCount = 2), they occupy indices:
  i = 0 -> lessCount + 0 = 1
  i = 1 -> lessCount + 1 = 2
Result = [1, 2].

Time Complexity:  O(N) (Beats O(N log N) sorting on large hidden inputs)
Space Complexity: O(1) extra space (excluding output list)

Target elements will occupy indices from `lessCount` to `lessCount + equalCount - 1`
Expected: [1, 2]
Expected: []
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
LOGIC & STEP-BY-STEP DRY RUN (nums = [1, 2, 5, 2, 3], target = 2):
Optimal O(N) Counting Approach (No O(N log N) sorting needed!):
In a sorted array, all elements strictly LESS than `target` appear before
`target`, and all elements EQUAL to `target` appear consecutively right after.

Single pass through nums = [1, 2, 5, 2, 3] with target = 2:
- num = 1: 1 < 2  -> lessCount = 1, equalCount = 0
- num = 2: 2 == 2 -> lessCount = 1, equalCount = 1
- num = 5: 5 > 2  -> lessCount = 1, equalCount = 1
- num = 2: 2 == 2 -> lessCount = 1, equalCount = 2
- num = 3: 3 > 2  -> lessCount = 1, equalCount = 2

Result construction:
Since 1 element is smaller than 2, the first '2' lands at index 1 (lessCount).
Since there are 2 occurrences of '2' (equalCount = 2), they occupy indices:
  i = 0 -> lessCount + 0 = 1
  i = 1 -> lessCount + 1 = 2
Result = [1, 2].

Time Complexity:  O(N) (Beats O(N log N) sorting on large hidden inputs)
Space Complexity: O(1) extra space (excluding output list)

Target elements will occupy indices from `lessCount` to `lessCount + equalCount - 1`
Expected: [1, 2]
Expected: []
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N) (Beats O(N log N) sorting on large hidden inputs) |
| Space Complexity: O(1) extra space (excluding output list) |

### Exact solution code

<details>
<summary>Open `TargetIndices.java`</summary>

```java
package DSA.BNP;

import java.util.*;

/**
 * ============================================================================
 * QUESTION 6: Target Indices After Sorting Array (BNP Paribas HackerRank)
 * ============================================================================
 *
 * PROBLEM DESCRIPTION:
 * You are given a 0-indexed integer array `nums` and a target element `target`.
 * A target index is an index `i` such that `nums[i] == target` after sorting
 * `nums` in non-decreasing order.
 * Return a list of the target indices of `nums` after sorting `nums` in
 * non-decreasing order. If there are no target indices, return an empty list.
 * The returned list must be sorted in increasing order.
 *
 * INPUT FORMAT:
 * - An integer array `nums`
 * - An integer `target`
 *
 * CONSTRAINTS:
 * - 1 <= nums.length <= 10^5
 * - 1 <= nums[i], target <= 10^5
 *
 * SAMPLE INPUT 0:
 *   nums = [1, 2, 5, 2, 3], target = 2
 *
 * SAMPLE OUTPUT 0:
 *   [1, 2]
 *
 * EXPLANATION 0:
 *   After sorting, nums is [1, 2, 2, 3, 5].
 *   The indices where nums[i] == 2 are 1 and 2.
 *
 * SAMPLE INPUT 1:
 *   nums = [1, 2, 5, 2, 3], target = 4
 *
 * SAMPLE OUTPUT 1:
 *   []
 *
 * ----------------------------------------------------------------------------
 * LOGIC & STEP-BY-STEP DRY RUN (nums = [1, 2, 5, 2, 3], target = 2):
 * ----------------------------------------------------------------------------
 * Optimal O(N) Counting Approach (No O(N log N) sorting needed!):
 * In a sorted array, all elements strictly LESS than `target` appear before
 * `target`, and all elements EQUAL to `target` appear consecutively right after.
 *
 * Single pass through nums = [1, 2, 5, 2, 3] with target = 2:
 * - num = 1: 1 < 2  -> lessCount = 1, equalCount = 0
 * - num = 2: 2 == 2 -> lessCount = 1, equalCount = 1
 * - num = 5: 5 > 2  -> lessCount = 1, equalCount = 1
 * - num = 2: 2 == 2 -> lessCount = 1, equalCount = 2
 * - num = 3: 3 > 2  -> lessCount = 1, equalCount = 2
 *
 * Result construction:
 * Since 1 element is smaller than 2, the first '2' lands at index 1 (lessCount).
 * Since there are 2 occurrences of '2' (equalCount = 2), they occupy indices:
 *   i = 0 -> lessCount + 0 = 1
 *   i = 1 -> lessCount + 1 = 2
 * Result = [1, 2].
 *
 * Time Complexity:  O(N) (Beats O(N log N) sorting on large hidden inputs)
 * Space Complexity: O(1) extra space (excluding output list)
 * ============================================================================
 */
public class TargetIndices {

    public static List<Integer> targetIndices(int[] nums, int target) {
        int lessCount = 0;  // Count of elements strictly smaller than target
        int equalCount = 0; // Count of elements equal to target

        for (int num : nums) {
            if (num < target) {
                lessCount++;
            } else if (num == target) {
                equalCount++;
            }
        }

        // Target elements will occupy indices from `lessCount` to `lessCount + equalCount - 1`
        List<Integer> result = new ArrayList<>(equalCount);
        for (int i = 0; i < equalCount; i++) {
            result.add(lessCount + i);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums0 = {1, 2, 5, 2, 3};
        System.out.println("Sample 0 Input:  nums = " + Arrays.toString(nums0) + ", target = 2");
        System.out.println("Sample 0 Output: " + targetIndices(nums0, 2));
        // Expected: [1, 2]

        System.out.println("\nSample 1 Input:  nums = " + Arrays.toString(nums0) + ", target = 4");
        System.out.println("Sample 1 Output: " + targetIndices(nums0, 4));
        // Expected: []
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
