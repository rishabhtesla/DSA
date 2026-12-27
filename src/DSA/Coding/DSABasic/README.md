# DSA Basic: Visual Solution Guide

This README documents the first four distinct questions in `DSABasic`:

| File | LeetCode | Question | Main idea |
|---|---:|---|---|
| `P01_PalindromeNumber.java` | 9 | Palindrome Number | Reverse digits |
| `P02_PowerOfTwo.java` | 231 | Power of Two | Repeated division |
| `P03_FibonacciNumber.java` | 509 | Fibonacci Number | Rolling two-value state |
| `P04_NthTribonacciNumber.java` | 1137 | N-th Tribonacci Number | Rolling three-value state |

The visual explanations use the same variable names and loop structure as the Java classes. Read each problem in this order:

```text
question
  -> input/output contract
  -> observation
  -> state/invariant
  -> Java implementation
  -> visual dry run
  -> edge cases
  -> complexity
```

## How to visualize a loop

For every iteration, track:

1. **What is the current state?**
2. **What value is extracted or calculated?**
3. **Which variable changes?**
4. **What does the state mean after the update?**
5. **What condition stops the loop?**

The most important rule is to understand what each variable means **before and after** an iteration. The code becomes much easier to debug once the invariant is clear.

## Scala versions

The complete P01-P100 set is also available as beginner-oriented Scala
examples. Start with the [Scala guide and source folder](scala/README.md) to
learn the language constructs alongside the same DSA patterns.

---

# P01 - Palindrome Number

**File:** [`P01_PalindromeNumber.java`](P01_PalindromeNumber.java)
**LeetCode:** 9

## 1. Question

Given an integer `x`, return `true` if `x` reads the same from left to right and right to left. Otherwise, return `false`.

Examples:

```text
x = 121   -> true
x = -121  -> false
x = 10    -> false
x = 0     -> true
```

## 2. Important observations

The number can be checked by building its reverse:

```text
original number -> take last digit repeatedly -> build reversed number
```

For `121`:

```text
rightmost digit: 1
middle digit:    2
leftmost digit:  1
reverse:       121
```

A negative number is immediately rejected because the minus sign would need to appear at both ends:

```text
-121 reversed mathematically becomes 121-
```

That is not a valid integer palindrome.

## 3. Variables and their meaning

| Variable | Meaning |
|---|---|
| `x` | The original input. It never changes. |
| `n` | A working copy from which digits are removed. |
| `digit` | The last digit currently being processed. |
| `revNum` | The reverse built so far. |

## 4. Core operations

### Get the last digit with `% 10`

```text
121 % 10 = 1
12  % 10 = 2
1   % 10 = 1
```

`n % 10` gives the digit at the far right.

### Remove the last digit with integer division

```text
121 / 10 = 12
12  / 10 = 1
1   / 10 = 0
```

Because `n` is an integer, the fractional part is discarded.

### Append a digit to `revNum`

```text
revNum = revNum * 10 + digit
```

If `revNum = 12` and `digit = 1`:

```text
12 * 10 + 1 = 121
```

Multiplying by 10 shifts the existing digits left and creates a space for the new digit.

## 5. Java solution

```java
package DSA.Coding.DSABasic;

public class P01_PalindromeNumber {
    public static boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int n = x;
        int revNum = 0;

        while (n > 0) {
            int digit = n % 10;
            revNum = revNum * 10 + digit;
            n = n / 10;
        }

        if (revNum == x) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(121));
    }
}
```

## 6. Visual dry run: `x = 121`

### Starting state

```text
x      = 121       original value
n      = 121       working copy
revNum = 0         nothing reversed yet
```

### Iteration 1

```text
digit = n % 10
      = 121 % 10
      = 1

revNum = revNum * 10 + digit
       = 0 * 10 + 1
       = 1

n = n / 10
  = 121 / 10
  = 12
```

| before `n` | extracted digit | reverse before | reverse after | `n` after |
|---:|---:|---:|---:|---:|
| 121 | 1 | 0 | 1 | 12 |

Visual movement:

```text
121
  ^ take 1 from the right

original remaining: 12
reverse built:       1
```

### Iteration 2

```text
digit = 12 % 10 = 2
revNum = 1 * 10 + 2 = 12
n = 12 / 10 = 1
```

| before `n` | extracted digit | reverse before | reverse after | `n` after |
|---:|---:|---:|---:|---:|
| 12 | 2 | 1 | 12 | 1 |

```text
12
 ^ take 2

original remaining: 1
reverse built:      12
```

### Iteration 3

```text
digit = 1 % 10 = 1
revNum = 12 * 10 + 1 = 121
n = 1 / 10 = 0
```

| before `n` | extracted digit | reverse before | reverse after | `n` after |
|---:|---:|---:|---:|---:|
| 1 | 1 | 12 | 121 | 0 |

```text
1
^ take 1

original remaining: 0
reverse built:      121
```

### Loop termination and result

```text
n = 0
while (n > 0) is false

revNum == x
121    == 121
true
```

## 7. Visual dry run: `x = 10`

| step | `n` before | digit | `revNum` after | `n` after |
|---:|---:|---:|---:|---:|
| 1 | 10 | 0 | 0 | 1 |
| 2 | 1 | 1 | 1 | 0 |

Final comparison:

```text
revNum = 1
x      = 10
1 != 10 -> false
```

The zero at the end of `10` becomes the first extracted digit, but leading zeroes are not preserved when an integer is rebuilt.

## 8. Invariant

At the start of every iteration:

```text
n contains the unprocessed prefix of x
revNum contains the reverse of the digits already removed from n
```

After the loop:

```text
n = 0
revNum = the complete reversed number
```

## 9. Edge cases

| Input | Reason | Result |
|---:|---|---|
| `0` | The loop is skipped; `revNum` and `x` are both 0. | `true` |
| `-121` | Negative values are rejected immediately. | `false` |
| `10` | Reverse is `1`, not `10`. | `false` |
| `1221` | Reverse equals original. | `true` |
| `123` | Reverse is `321`. | `false` |

## 10. Complexity

If `x` has `d` digits:

```text
Time:  O(d), or O(log10(x))
Space: O(1)
```

Each digit is processed once, and only integer variables are used.

## 11. Debugging checklist

When debugging, print:

```java
System.out.println(
    "n = " + n + ", digit = " + digit + ", revNum = " + revNum
);
```

Check that:

- `digit` is always between 0 and 9.
- `n` becomes smaller after every iteration.
- `revNum` grows by appending one digit.
- The loop terminates when `n` reaches 0.

---

# P02 - Power of Two

**File:** [`P02_PowerOfTwo.java`](P02_PowerOfTwo.java)
**LeetCode:** 231

## 1. Question

Given an integer `n`, return `true` if it is a power of two.

Examples:

```text
1  -> true  because 2^0 = 1
2  -> true  because 2^1 = 2
16 -> true  because 2^4 = 16
18 -> false
0  -> false
```

## 2. Important observation

A positive power of two can be divided by 2 repeatedly until it becomes exactly 1:

```text
16 -> 8 -> 4 -> 2 -> 1
```

But a number such as 18 eventually becomes 9:

```text
18 -> 9
```

Since 9 is not 1, 18 contained another factor besides 2.

## 3. Variables and operations

| Code | Meaning |
|---|---|
| `n % 2` | Remainder after division by 2. |
| `n % 2 == 0` | The current number is divisible by 2. |
| `n = n / 2` | Remove one factor of 2. |
| `n == 1` | Every factor was 2. |

The code uses a destructive working value. The original value is not needed after the test starts.

## 4. Java solution

```java
package DSA.Coding.DSABasic;

public class P02_PowerOfTwo {
    public static boolean isPowerOfTwo(int n) {
        if (n == 0) {
            return false;
        }

        while (n % 2 == 0) {
            n = n / 2;
        }

        if (n == 1) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(16));
    }
}
```

## 5. Visual dry run: `n = 16`

### Starting state

```text
n = 16
```

### Repeated division

| step | current `n` | `n % 2` | divisible? | next `n` |
|---:|---:|---:|---|---:|
| 0 | 16 | 0 | yes | 8 |
| 1 | 8 | 0 | yes | 4 |
| 2 | 4 | 0 | yes | 2 |
| 3 | 2 | 0 | yes | 1 |
| 4 | 1 | 1 | no | stop |

Visual factor removal:

```text
16 = 2 * 8
   8 = 2 * 4
   4 = 2 * 2
   2 = 2 * 1
```

All factors removed were 2, and the final remainder is 1:

```text
n == 1 -> true
```

## 6. Visual dry run: `n = 18`

| step | current `n` | `n % 2` | action |
|---:|---:|---:|---|
| 0 | 18 | 0 | divide -> 9 |
| 1 | 9 | 1 | stop |

```text
final n = 9
9 != 1
return false
```

The first division removed one factor of 2, but the remaining factor 9 proves that the original number was not made only from powers of 2.

## 7. Visual dry run: special inputs

### `n = 1`

```text
1 % 2 != 0
loop is skipped
1 == 1 -> true
```

### `n = 0`

```text
0 is handled before the loop
return false
```

If zero were allowed into the loop, `0 / 2` would remain zero forever, so the guard is also necessary for termination.

### `n = -8`

```text
-8 -> -4 -> -2 -> -1
-1 != 1 -> false
```

## 8. Invariant

At the start of every loop iteration:

```text
the current n is the original number after removing some factors of 2
```

The loop continues only while the current value is divisible by 2. When it stops:

```text
either n = 1, meaning only factors of 2 existed,
or n is another odd value, meaning another factor existed.
```

## 9. Edge cases

| Input | Result | Explanation |
|---:|---|---|
| `0` | `false` | Zero is not a positive power of two and needs the early guard. |
| `1` | `true` | `1 = 2^0`. |
| `2` | `true` | One division reaches 1. |
| `16` | `true` | Every division reaches 1. |
| `18` | `false` | Division stops at 9. |
| `-8` | `false` | Division stops at -1, not 1. |

## 10. Complexity

If the magnitude of `n` is `n`:

```text
Time:  O(log n)
Space: O(1)
```

Every loop divides the working value by 2.

## 11. Debugging checklist

For every row in the trace, verify:

- If the loop continues, `current n % 2 == 0`.
- `n` gets smaller after division.
- The loop cannot run forever for `n != 0`.
- The final check is `n == 1`, not merely `n % 2 == 0`.

---

# P03 - Fibonacci Number

**File:** [`P03_FibonacciNumber.java`](P03_FibonacciNumber.java)
**LeetCode:** 509

## 1. Question

The Fibonacci sequence is:

```text
F(0) = 0
F(1) = 1
F(n) = F(n - 1) + F(n - 2)
```

Return `F(n)`.

Examples:

```text
n = 0 -> 0
n = 1 -> 1
n = 2 -> 1
n = 4 -> 3
n = 6 -> 8
```

## 2. Important observation

To calculate the next Fibonacci number, only the previous two values are needed:

```text
0, 1 -> 1
1, 1 -> 2
1, 2 -> 3
2, 3 -> 5
```

There is no need to store the entire sequence.

## 3. Variables and invariant

| Variable | Meaning at the start of iteration `i` |
|---|---|
| `ft` | `F(i - 1)` |
| `st` | `F(i)` |
| `tt` | Temporary next value, `ft + st` |
| `i` | The position being advanced |

The shift:

```java
tt = ft + st;
ft = st;
st = tt;
```

moves the two-value window one position to the right.

Before iteration `i = 1`:

```text
ft = F(0) = 0
st = F(1) = 1
```

After iteration `i = 1`:

```text
ft = F(1) = 1
st = F(2) = 1
```

## 4. Java solution

```java
package DSA.Coding.DSABasic;

public class P03_FibonacciNumber {
    public static int fib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }

        int ft = 0;
        int st = 1;

        for (int i = 1; i <= n; i++) {
            int tt = ft + st;
            ft = st;
            st = tt;
        }

        return ft;
    }

    public static void main(String[] args) {
        System.out.println(fib(6));
    }
}
```

## 5. Visual dry run: `n = 6`

### Starting state

```text
ft = 0 = F(0)
st = 1 = F(1)
```

### Every loop iteration

| iteration `i` | `ft` before | `st` before | `tt = ft + st` | `ft` after | `st` after |
|---:|---:|---:|---:|---:|---:|
| 1 | 0 | 1 | 1 | 1 | 1 |
| 2 | 1 | 1 | 2 | 1 | 2 |
| 3 | 1 | 2 | 3 | 2 | 3 |
| 4 | 2 | 3 | 5 | 3 | 5 |
| 5 | 3 | 5 | 8 | 5 | 8 |
| 6 | 5 | 8 | 13 | 8 | 13 |

After iteration 6:

```text
ft = 8 = F(6)
st = 13 = F(7)
return ft -> 8
```

### State movement diagram

```text
Before i = 1: [ft=0, st=1]
                         next = 1
After  i = 1: [ft=1, st=1]

Before i = 2: [ft=1, st=1]
                         next = 2
After  i = 2: [ft=1, st=2]

Before i = 3: [ft=1, st=2]
                         next = 3
After  i = 3: [ft=2, st=3]
```

The pair always represents two adjacent Fibonacci values.

## 6. Base cases

The loop is not needed for the first two positions:

```text
fib(0) -> 0
fib(1) -> 1
```

These guards also prevent the rolling state from being used with an invalid starting position.

## 7. Invariant

At the beginning of iteration `i`:

```text
ft = F(i - 1)
st = F(i)
```

The temporary value computes:

```text
tt = F(i - 1) + F(i) = F(i + 1)
```

Then the assignments move the invariant forward:

```text
ft = F(i)
st = F(i + 1)
```

At the end of iteration `n`, `ft = F(n)`.

## 8. Edge cases

| Input | Execution | Result |
|---:|---|---:|
| `0` | Return base case immediately. | 0 |
| `1` | Return base case immediately. | 1 |
| `2` | Compute 1, then return `ft`. | 1 |
| `6` | Six rolling updates. | 8 |

## 9. Complexity

```text
Time:  O(n)
Space: O(1)
```

The method performs a constant amount of work for each position and stores only three integers.

## 10. Debugging checklist

Print the state before and after each shift:

```java
System.out.println(
    "i = " + i
        + ", ft = " + ft
        + ", st = " + st
        + ", tt = " + tt
);
```

Check:

- `ft` and `st` always represent adjacent Fibonacci values.
- `tt` is calculated before either state variable is overwritten.
- The return value is `ft`, not `st`.
- The base cases execute before the loop.

---

# P04 - N-th Tribonacci Number

**File:** [`P04_NthTribonacciNumber.java`](P04_NthTribonacciNumber.java)
**LeetCode:** 1137

## 1. Question

The Tribonacci sequence is:

```text
T(0) = 0
T(1) = 1
T(2) = 1
T(n) = T(n - 1) + T(n - 2) + T(n - 3)
```

Return `T(n)`.

Examples:

```text
n = 0  -> 0
n = 1  -> 1
n = 2  -> 1
n = 3  -> 2
n = 4  -> 4
n = 25 -> 1389537
```

## 2. Important observation

The next value depends on the previous **three** values:

```text
[T(0), T(1), T(2)] = [0, 1, 1]

next = 0 + 1 + 1 = 2
shift = [1, 1, 2]

next = 1 + 1 + 2 = 4
shift = [1, 2, 4]
```

Only a rolling window of three values is required.

## 3. Variables and invariant

At the beginning of iteration `i`:

| Variable | Meaning |
|---|---|
| `ft` | `T(i - 1)` |
| `st` | `T(i)` |
| `tt` | `T(i + 1)` |
| `fot` | Next value, `T(i + 2)` |

The shift:

```java
fot = ft + st + tt;
ft = st;
st = tt;
tt = fot;
```

moves a three-value window one position forward.

## 4. Java solution

```java
package DSA.Coding.DSABasic;

public class P04_NthTribonacciNumber {
    public static int tribonacci(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1 || n == 2) {
            return 1;
        }

        int ft = 0;
        int st = 1;
        int tt = 1;

        for (int i = 1; i <= n; i++) {
            int fot = ft + st + tt;
            ft = st;
            st = tt;
            tt = fot;
        }

        return ft;
    }

    public static void main(String[] args) {
        System.out.println(tribonacci(4));
    }
}
```

## 5. Visual dry run: `n = 4`

### Starting state

```text
ft = T(0) = 0
st = T(1) = 1
tt = T(2) = 1
```

### Every loop iteration

| iteration `i` | `ft` before | `st` before | `tt` before | `fot = sum` | `ft` after | `st` after | `tt` after |
|---:|---:|---:|---:|---:|---:|---:|---:|
| 1 | 0 | 1 | 1 | 2 | 1 | 1 | 2 |
| 2 | 1 | 1 | 2 | 4 | 1 | 2 | 4 |
| 3 | 1 | 2 | 4 | 7 | 2 | 4 | 7 |
| 4 | 2 | 4 | 7 | 13 | 4 | 7 | 13 |

After iteration 4:

```text
ft = 4 = T(4)
return ft -> 4
```

### Three-slot window diagram

```text
initial:  [0, 1, 1]
sum:           2
shift:    [1, 1, 2]

sum:           4
shift:    [1, 2, 4]

sum:           7
shift:    [2, 4, 7]

sum:          13
shift:    [4, 7, 13]
```

The leftmost value of the final window is the requested result after `n` shifts.

## 6. Base cases

```text
tribonacci(0) -> 0
tribonacci(1) -> 1
tribonacci(2) -> 1
```

The initial rolling state is valid only because these three base values are known.

## 7. Invariant

At the beginning of iteration `i`:

```text
ft = T(i - 1)
st = T(i)
tt = T(i + 1)
```

The new value is:

```text
fot = T(i - 1) + T(i) + T(i + 1)
    = T(i + 2)
```

After shifting:

```text
ft = T(i)
st = T(i + 1)
tt = T(i + 2)
```

The invariant is preserved.

## 8. Edge cases

| Input | Execution | Result |
|---:|---|---:|
| `0` | Return first base value. | 0 |
| `1` | Return second base value. | 1 |
| `2` | Return third base value. | 1 |
| `3` | `0 + 1 + 1`. | 2 |
| `4` | Next value after 2 is 4. | 4 |

## 9. Complexity

```text
Time:  O(n)
Space: O(1)
```

The method performs one constant-size state shift for each index.

## 10. Debugging checklist

Print all three state values before calculating `fot`:

```java
System.out.println(
    "i = " + i
        + ", ft = " + ft
        + ", st = " + st
        + ", tt = " + tt
        + ", fot = " + fot
);
```

Check:

- The sum is calculated before the variables shift.
- `ft`, `st`, and `tt` always represent three consecutive Tribonacci values.
- The return value is `ft` after the final shift.
- Base cases are handled before the loop.

---

# P01-P04 comparison

These four problems use the same fundamental learning pattern: repeatedly transform a small state until the answer is available.

| Problem | State tracked | State update | Stop condition |
|---|---|---|---|
| Palindrome | `n`, `revNum` | Remove one digit and append it to reverse | `n == 0` |
| Power of Two | `n` | Divide by 2 while divisible | `n % 2 != 0` |
| Fibonacci | `ft`, `st` | Shift a two-value window | Required index reached |
| Tribonacci | `ft`, `st`, `tt` | Shift a three-value window | Required index reached |

## Final study exercise

Before looking at the code, try to fill these statements:

```text
P01:
  n means __________________________
  revNum means _____________________

P02:
  each division removes __________________
  final value 1 means ____________________

P03:
  ft and st represent ____________________
  tt is calculated before ________________

P04:
  ft, st, tt represent _________________
  fot is the next ________________________
```

If you can fill those statements and reproduce the tables, you understand the implementation rather than only recognizing the final answer.

<!-- GENERATED DSA DIRECTORY APPENDIX: DO NOT REMOVE -->

# Complete DSABasic Directory Inventory

The first four chapters above are intentionally expanded for guided study. The following chapters cover every remaining distinct source-backed problem in this directory using the same source-linked question, visual model, code, complexity, and debugging format.

## Child directory guides

- [Merge lists practice](mergelists/README.md)

## Remaining question index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Water Bottles | [`P05_WaterBottles.java`](P05_WaterBottles.java) | Array, string, or simulation |
| 2 | Two Sum | [`P06_TwoSum.java`](P06_TwoSum.java) | Array, string, or simulation |
| 3 | Add To Array Form Of Integer | [`P07_AddToArrayFormOfInteger.java`](P07_AddToArrayFormOfInteger.java) | Array, string, or simulation |
| 4 | Maximum Product Of Two Elements | [`P08_MaximumProductOfTwoElements.java`](P08_MaximumProductOfTwoElements.java) | Array, string, or simulation |
| 5 | Median Of Two Sorted Arrays | [`P09_MedianOfTwoSortedArrays.java`](P09_MedianOfTwoSortedArrays.java) | Array, string, or simulation |
| 6 | Missing Number | [`P10_MissingNumber.java`](P10_MissingNumber.java) | Array, string, or simulation |
| 7 | Remove Element | [`P11_RemoveElement.java`](P11_RemoveElement.java) | Array, string, or simulation |
| 8 | Squares Of A Sorted Array | [`P12_SquaresOfASortedArray.java`](P12_SquaresOfASortedArray.java) | Array, string, or simulation |
| 9 | Two Sum I I Input Array Is Sorted | [`P13_TwoSumIIInputArrayIsSorted.java`](P13_TwoSumIIInputArrayIsSorted.java) | Array, string, or simulation |
| 10 | Product Of Array Except Self | [`P14_ProductOfArrayExceptSelf.java`](P14_ProductOfArrayExceptSelf.java) | Array, string, or simulation |
| 11 | Bulb Switcher | [`P15_BulbSwitcher.java`](P15_BulbSwitcher.java) | Array, string, or simulation |
| 12 | Largest Number At Least Twice Of Others | [`P16_LargestNumberAtLeastTwiceOfOthers.java`](P16_LargestNumberAtLeastTwiceOfOthers.java) | Array, string, or simulation |
| 13 | Container With Most Water | [`P17_ContainerWithMostWater.java`](P17_ContainerWithMostWater.java) | Array, string, or simulation |
| 14 | Trapping Rain Water | [`P18_TrappingRainWater.java`](P18_TrappingRainWater.java) | Array, string, or simulation |
| 15 | Rotate Array | [`P19_RotateArray.java`](P19_RotateArray.java) | Array, string, or simulation |
| 16 | Find Lucky Integer | [`P20_FindLuckyInteger.java`](P20_FindLuckyInteger.java) | Array, string, or simulation |
| 17 | Binary Search | [`P21_BinarySearch.java`](P21_BinarySearch.java) | Binary search |
| 18 | Find First And Last Position | [`P22_FindFirstAndLastPosition.java`](P22_FindFirstAndLastPosition.java) | Array, string, or simulation |
| 19 | Search In Rotated Sorted Array | [`P23_SearchInRotatedSortedArray.java`](P23_SearchInRotatedSortedArray.java) | Array, string, or simulation |
| 20 | Find Minimum In Rotated Sorted Array | [`P24_FindMinimumInRotatedSortedArray.java`](P24_FindMinimumInRotatedSortedArray.java) | Binary search |
| 21 | Peak Index In Mountain Array | [`P25_PeakIndexInMountainArray.java`](P25_PeakIndexInMountainArray.java) | Binary search |
| 22 | Search Insert Position | [`P26_SearchInsertPosition.java`](P26_SearchInsertPosition.java) | Binary search |
| 23 | Single Element In Sorted Array | [`P27_SingleElementInSortedArray.java`](P27_SingleElementInSortedArray.java) | Array, string, or simulation |
| 24 | Find Target Indices After Sorting Array | [`P28_FindTargetIndicesAfterSortingArray.java`](P28_FindTargetIndicesAfterSortingArray.java) | Array, string, or simulation |
| 25 | Sqrt X | [`P29_SqrtX.java`](P29_SqrtX.java) | Binary search |
| 26 | Koko Eating Bananas | [`P30_KokoEatingBananas.java`](P30_KokoEatingBananas.java) | Binary search |
| 27 | Sort Colors | [`P31_SortColors.java`](P31_SortColors.java) | Array, string, or simulation |
| 28 | Largest Number | [`P32_LargestNumber.java`](P32_LargestNumber.java) | Array, string, or simulation |
| 29 | Maximum Count Positive And Negative | [`P33_MaximumCountPositiveAndNegative.java`](P33_MaximumCountPositiveAndNegative.java) | Array, string, or simulation |
| 30 | Plus One | [`P34_PlusOne.java`](P34_PlusOne.java) | Array, string, or simulation |
| 31 | Kth Largest Element | [`P35_KthLargestElement.java`](P35_KthLargestElement.java) | Array, string, or simulation |
| 32 | Top K Frequent Elements | [`P36_TopKFrequentElements.java`](P36_TopKFrequentElements.java) | Array, string, or simulation |
| 33 | Min Stack | [`P37_MinStack.java`](P37_MinStack.java) | Array, string, or simulation |
| 34 | Implement Stack Using Queues | [`P38_ImplementStackUsingQueues.java`](P38_ImplementStackUsingQueues.java) | Array, string, or simulation |
| 35 | Implement Queue Using Stacks | [`P39_ImplementQueueUsingStacks.java`](P39_ImplementQueueUsingStacks.java) | Array, string, or simulation |
| 36 | Next Greater Element I | [`P40_NextGreaterElementI.java`](P40_NextGreaterElementI.java) | Array, string, or simulation |
| 37 | Next Greater Element I I | [`P41_NextGreaterElementII.java`](P41_NextGreaterElementII.java) | Array, string, or simulation |
| 38 | Daily Temperatures | [`P42_DailyTemperatures.java`](P42_DailyTemperatures.java) | Array, string, or simulation |
| 39 | Largest Rectangle In Histogram | [`P43_LargestRectangleInHistogram.java`](P43_LargestRectangleInHistogram.java) | Stack / monotonic stack |
| 40 | Boats To Save People | [`P44_BoatsToSavePeople.java`](P44_BoatsToSavePeople.java) | Array, string, or simulation |
| 41 | Length Of Last Word | [`P45_LengthOfLastWord.java`](P45_LengthOfLastWord.java) | Array, string, or simulation |
| 42 | Remove Duplicate Letters | [`P46_RemoveDuplicateLetters.java`](P46_RemoveDuplicateLetters.java) | Array, string, or simulation |
| 43 | Reverse Words In A String | [`P47_ReverseWordsInAString.java`](P47_ReverseWordsInAString.java) | Array, string, or simulation |
| 44 | First Unique Character In A String | [`P48_FirstUniqueCharacterInAString.java`](P48_FirstUniqueCharacterInAString.java) | Array, string, or simulation |
| 45 | Decode String | [`P49_DecodeString.java`](P49_DecodeString.java) | Array, string, or simulation |
| 46 | Redistribute Characters To Make All Strings Equal | [`P50_RedistributeCharactersToMakeAllStringsEqual.java`](P50_RedistributeCharactersToMakeAllStringsEqual.java) | Array, string, or simulation |
| 47 | Consecutive Characters | [`P51_ConsecutiveCharacters.java`](P51_ConsecutiveCharacters.java) | Array, string, or simulation |
| 48 | Minimum Add To Make Parentheses Valid | [`P52_MinimumAddToMakeParenthesesValid.java`](P52_MinimumAddToMakeParenthesesValid.java) | Stack / monotonic stack |
| 49 | Valid Parentheses | [`P53_ValidParentheses.java`](P53_ValidParentheses.java) | Stack / monotonic stack |
| 50 | Valid Anagram | [`P54_ValidAnagram.java`](P54_ValidAnagram.java) | Array, string, or simulation |
| 51 | Group Anagrams | [`P55_GroupAnagrams.java`](P55_GroupAnagrams.java) | Array, string, or simulation |
| 52 | Matrix Diagonal Sum | [`P56_MatrixDiagonalSum.java`](P56_MatrixDiagonalSum.java) | Array, string, or simulation |
| 53 | Transpose Matrix | [`P57_TransposeMatrix.java`](P57_TransposeMatrix.java) | Array, string, or simulation |
| 54 | Spiral Matrix I I | [`P58_SpiralMatrixII.java`](P58_SpiralMatrixII.java) | Array, string, or simulation |
| 55 | Search A2 D Matrix | [`P59_SearchA2DMatrix.java`](P59_SearchA2DMatrix.java) | Array, string, or simulation |
| 56 | Rotate Image | [`P60_RotateImage.java`](P60_RotateImage.java) | Array, string, or simulation |
| 57 | Reverse Linked List | [`P61_ReverseLinkedList.java`](P61_ReverseLinkedList.java) | Array, string, or simulation |
| 58 | Merge Two Sorted Lists | [`P62_MergeTwoSortedLists.java`](P62_MergeTwoSortedLists.java) | Array, string, or simulation |
| 59 | Remove Duplicates From Sorted List | [`P63_RemoveDuplicatesFromSortedList.java`](P63_RemoveDuplicatesFromSortedList.java) | Array, string, or simulation |
| 60 | Remove Duplicates From Sorted List I I | [`P64_RemoveDuplicatesFromSortedListII.java`](P64_RemoveDuplicatesFromSortedListII.java) | Array, string, or simulation |
| 61 | Intersection Of Two Linked Lists | [`P65_IntersectionOfTwoLinkedLists.java`](P65_IntersectionOfTwoLinkedLists.java) | Array, string, or simulation |
| 62 | Linked List Cycle | [`P66_LinkedListCycle.java`](P66_LinkedListCycle.java) | Array, string, or simulation |
| 63 | Linked List Cycle I I | [`P67_LinkedListCycleII.java`](P67_LinkedListCycleII.java) | Array, string, or simulation |
| 64 | Remove Nth Node From End Of List | [`P68_RemoveNthNodeFromEndOfList.java`](P68_RemoveNthNodeFromEndOfList.java) | Array, string, or simulation |
| 65 | Delete Node In A Linked List | [`P69_DeleteNodeInALinkedList.java`](P69_DeleteNodeInALinkedList.java) | Array, string, or simulation |
| 66 | Middle Of The Linked List | [`P70_MiddleOfTheLinkedList.java`](P70_MiddleOfTheLinkedList.java) | Array, string, or simulation |
| 67 | Palindrome Linked List | [`P71_PalindromeLinkedList.java`](P71_PalindromeLinkedList.java) | Array, string, or simulation |
| 68 | Next Greater Node In Linked List | [`P72_NextGreaterNodeInLinkedList.java`](P72_NextGreaterNodeInLinkedList.java) | Array, string, or simulation |
| 69 | Swap Nodes In Pairs | [`P73_SwapNodesInPairs.java`](P73_SwapNodesInPairs.java) | Array, string, or simulation |
| 70 | Reverse Linked List I I | [`P74_ReverseLinkedListII.java`](P74_ReverseLinkedListII.java) | Array, string, or simulation |
| 71 | Merge In Between Linked Lists | [`P75_MergeInBetweenLinkedLists.java`](P75_MergeInBetweenLinkedLists.java) | Array, string, or simulation |
| 72 | Merge K Sorted Lists | [`P76_MergeKSortedLists.java`](P76_MergeKSortedLists.java) | Array, string, or simulation |
| 73 | Binary Tree Preorder Traversal | [`P77_BinaryTreePreorderTraversal.java`](P77_BinaryTreePreorderTraversal.java) | Array, string, or simulation |
| 74 | Binary Tree Inorder Traversal | [`P78_BinaryTreeInorderTraversal.java`](P78_BinaryTreeInorderTraversal.java) | Array, string, or simulation |
| 75 | Binary Tree Postorder Traversal | [`P79_BinaryTreePostorderTraversal.java`](P79_BinaryTreePostorderTraversal.java) | Array, string, or simulation |
| 76 | Binary Tree Level Order Traversal | [`P80_BinaryTreeLevelOrderTraversal.java`](P80_BinaryTreeLevelOrderTraversal.java) | Array, string, or simulation |
| 77 | Binary Tree Zigzag Level Order Traversal | [`P81_BinaryTreeZigzagLevelOrderTraversal.java`](P81_BinaryTreeZigzagLevelOrderTraversal.java) | Array, string, or simulation |
| 78 | Maximum Depth Of Binary Tree | [`P82_MaximumDepthOfBinaryTree.java`](P82_MaximumDepthOfBinaryTree.java) | Array, string, or simulation |
| 79 | Balanced Binary Tree | [`P83_BalancedBinaryTree.java`](P83_BalancedBinaryTree.java) | Array, string, or simulation |
| 80 | Symmetric Tree | [`P84_SymmetricTree.java`](P84_SymmetricTree.java) | Array, string, or simulation |
| 81 | Diameter Of Binary Tree | [`P85_DiameterOfBinaryTree.java`](P85_DiameterOfBinaryTree.java) | Array, string, or simulation |
| 82 | Binary Tree Right Side View | [`P86_BinaryTreeRightSideView.java`](P86_BinaryTreeRightSideView.java) | Array, string, or simulation |
| 83 | Search In A Binary Search Tree | [`P87_SearchInABinarySearchTree.java`](P87_SearchInABinarySearchTree.java) | Binary search |
| 84 | Insert Into A Binary Search Tree | [`P88_InsertIntoABinarySearchTree.java`](P88_InsertIntoABinarySearchTree.java) | Binary search |
| 85 | Delete Node In A B S T | [`P89_DeleteNodeInABST.java`](P89_DeleteNodeInABST.java) | Array, string, or simulation |
| 86 | Convert Sorted Array To B S T | [`P90_ConvertSortedArrayToBST.java`](P90_ConvertSortedArrayToBST.java) | Array, string, or simulation |
| 87 | Kth Smallest Element In B S T | [`P91_KthSmallestElementInBST.java`](P91_KthSmallestElementInBST.java) | Array, string, or simulation |
| 88 | Lowest Common Ancestor Of B S T | [`P92_LowestCommonAncestorOfBST.java`](P92_LowestCommonAncestorOfBST.java) | Array, string, or simulation |
| 89 | Convert Sorted List To B S T | [`P93_ConvertSortedListToBST.java`](P93_ConvertSortedListToBST.java) | Array, string, or simulation |
| 90 | Balance B S T | [`P94_BalanceBST.java`](P94_BalanceBST.java) | Array, string, or simulation |
| 91 | B S T To Greater Sum Tree | [`P95_BSTToGreaterSumTree.java`](P95_BSTToGreaterSumTree.java) | Array, string, or simulation |
| 92 | Climbing Stairs | [`P96_ClimbingStairs.java`](P96_ClimbingStairs.java) | Array, string, or simulation |
| 93 | House Robber | [`P97_HouseRobber.java`](P97_HouseRobber.java) | Array, string, or simulation |
| 94 | Maximum Subarray | [`P98_MaximumSubarray.java`](P98_MaximumSubarray.java) | Dynamic programming |
| 95 | Jump Game | [`P99_JumpGame.java`](P99_JumpGame.java) | Array, string, or simulation |
| 96 | Best Time To Buy And Sell Stock | [`P100_BestTimeToBuyAndSellStock.java`](P100_BestTimeToBuyAndSellStock.java) | Array, string, or simulation |
| 97 | You are given two non-empty linked lists representing two non-negative integers [00:00:23]. | [`AddTwoNumbers.java`](AddTwoNumbers.java) | Array, string, or simulation |
| 98 | Given an array of unique integers 'salary' where salary[i] is the salary of the i-th employee, | [`AverageSalary.java`](AverageSalary.java) | Array, string, or simulation |
| 99 | You are given the head of a linked list. Delete the middle node, and return the head | [`DeleteMiddleNodeOfLinkedList.java`](DeleteMiddleNodeOfLinkedList.java) | Array, string, or simulation |
| 100 | You are given the head of a non-empty linked list representing a non-negative integer [00:00:22]. | [`DoubleNumberAsLinkedList.java`](DoubleNumberAsLinkedList.java) | Array, string, or simulation |
| 101 | Given an array of integers 'nums' containing 'n + 1' integers where each integer is in the range [1, n] inclusive. | [`FindTheDuplicateNumber.java`](FindTheDuplicateNumber.java) | Array, string, or simulation |
| 102 | Given an integer array 'nums', return true if there exists a triple of indices (i, j, k) | [`IncreasingTripletSubsequence.java`](IncreasingTripletSubsequence.java) | Dynamic programming |
| 103 | You are given an array of integers 'stones' where stones[i] is the weight of the i-th stone [00:00:16]. | [`LastStoneWeight.java`](LastStoneWeight.java) | Array, string, or simulation |
| 104 | Given an unsorted array of integers 'nums', return the length of the longest consecutive elements sequence [00:00:22]. | [`LongestConsecutiveSequence.java`](LongestConsecutiveSequence.java) | Array, string, or simulation |
| 105 | Given an array of positive integers 'nums', return the maximum possible sum of an ascending sub-array. | [`MaximumAscendingSubarraySum.java`](MaximumAscendingSubarraySum.java) | Dynamic programming |
| 106 | Given the head of a singly linked list, group all the nodes with odd indices together | [`OddEvenLinkedList.java`](OddEvenLinkedList.java) | Array, string, or simulation |
| 107 | Priority Queue Stable Summation | [`PriorityQueueStableSummation.java`](PriorityQueueStableSummation.java) | Array, string, or simulation |
| 108 | Given the head of a linked list and an integer val, remove all the nodes | [`RemoveLinkedListElements.java`](RemoveLinkedListElements.java) | Array, string, or simulation |
| 109 | Given an array of characters 'chars', compress it using the following algorithm | [`StringCompression.java`](StringCompression.java) | Array, string, or simulation |
| 110 | A binary tree is univalued if every node in the tree has the same value [00:00:43]. | [`UnivaluedBinaryTree.java`](UnivaluedBinaryTree.java) | Array, string, or simulation |
| 111 | A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and | [`ValidPalindrome.java`](ValidPalindrome.java) | Array, string, or simulation |

### Supporting types

These files are shared data structures rather than separate questions:

- [`ListNode.java`](ListNode.java)
- [`TreeNode.java`](TreeNode.java)

---

## 1. Water Bottles

**Class:** `P05_WaterBottles`
**Source:** [`P05_WaterBottles.java`](P05_WaterBottles.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P05: WATER BOTTLES

Question
Compute how many bottles can be drunk by exchanging empty bottles.

Example
9 bottles, exchange 3 -> 13 bottles drunk.

Constraints
1 <= numBottles, numExchange <= 100.

Approach used by edSlash
1. Drink every current bottle, then turn empties into full bottles using quotient and retain the remainder.
2. Add the bottles currently available to the total, because every one of them can be drunk.
3. Repeat the exchange while enough empty bottles remain, then add the final bottles that cannot be exchanged.

Dry run
Example from main: 9 bottles, exchange 3 -> 13 bottles drunk.
  Visual state table:

  Step | numBottles before | totalBottles before | add to total | next numBottles
  -----|-------------------|---------------------|--------------|----------------
    0  |         9         |          0          |      9       |       3
    1  |         3         |          9          |      3       |       1
  Stop because 1 < numExchange (3).
  Final answer = totalBottles 12 + remaining numBottles 1 = 13.

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: 9 bottles, exchange 3 -> 13 bottles drunk.
  Visual state table:

  Step | numBottles before | totalBottles before | add to total | next numBottles
  -----|-------------------|---------------------|--------------|----------------
    0  |         9         |          0          |      9       |       3
    1  |         3         |          9          |      3       |       1
  Stop because 1 < numExchange (3).
  Final answer = totalBottles 12 + remaining numBottles 1 = 13.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P05_WaterBottles.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P05: WATER BOTTLES
 *
 * Question
 * Compute how many bottles can be drunk by exchanging empty bottles.
 *
 * Example
 * 9 bottles, exchange 3 -> 13 bottles drunk.
 *
 * Constraints
 * 1 <= numBottles, numExchange <= 100.
 *
 * Approach used by edSlash
 * 1. Drink every current bottle, then turn empties into full bottles using quotient and retain the remainder.
 * 2. Add the bottles currently available to the total, because every one of them can be drunk.
 * 3. Repeat the exchange while enough empty bottles remain, then add the final bottles that cannot be exchanged.
 *
 * Dry run
 * Example from main: 9 bottles, exchange 3 -> 13 bottles drunk.
 *   Visual state table:
 *
 *   Step | numBottles before | totalBottles before | add to total | next numBottles
 *   -----|-------------------|---------------------|--------------|----------------
 *     0  |         9         |          0          |      9       |       3
 *     1  |         3         |          9          |      3       |       1
 *   Stop because 1 < numExchange (3).
 *   Final answer = totalBottles 12 + remaining numBottles 1 = 13.
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P05_WaterBottles {
    public static int numWaterBottles(int numBottles, int numExchange) {
        int totalBottles = 0;
        while (numBottles >= numExchange) {
            totalBottles += numBottles;
            numBottles = numBottles / numExchange + numBottles % numExchange;
        }
        return totalBottles + numBottles;
    }

    public static void main(String[] args) {
        System.out.println(numWaterBottles(9, 3));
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

## 2. Two Sum

**Class:** `P06_TwoSum`
**Source:** [`P06_TwoSum.java`](P06_TwoSum.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P06: TWO SUM

Question
Find two distinct indices whose values add to target.

Example
[2,7,11,15], 9 -> [0,1].

Constraints
2 <= n <= 10^4; exactly one answer; values fit 32-bit integers.

Approach used by edSlash
1. Store value-to-index complements while scanning once.
2. For each value, check whether its complement target - value was seen earlier.
3. If the complement exists, return its saved index and the current index; otherwise save the current value.

Dry run
Example from main: [2,7,11,15], 9 -> [0,1].
  Visual state table:

  Index | nums[index] | needed value | indexMap before | action
  ------|-------------|--------------|-----------------|--------------------
    0   |      2      |       7      |       {}        | save 2 -> 0
    1   |      7      |       2      |     {2 -> 0}     | found 2 at index 0

  Return [0, 1] because nums[0] + nums[1] = 2 + 7 = 9.

Complexity
O(n) time and O(n) auxiliary space for the value-to-index map.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: [2,7,11,15], 9 -> [0,1].
  Visual state table:

  Index | nums[index] | needed value | indexMap before | action
  ------|-------------|--------------|-----------------|--------------------
    0   |      2      |       7      |       {}        | save 2 -> 0
    1   |      7      |       2      |     {2 -> 0}     | found 2 at index 0

  Return [0, 1] because nums[0] + nums[1] = 2 + 7 = 9.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P06_TwoSum.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P06: TWO SUM
 *
 * Question
 * Find two distinct indices whose values add to target.
 *
 * Example
 * [2,7,11,15], 9 -> [0,1].
 *
 * Constraints
 * 2 <= n <= 10^4; exactly one answer; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Store value-to-index complements while scanning once.
 * 2. For each value, check whether its complement target - value was seen earlier.
 * 3. If the complement exists, return its saved index and the current index; otherwise save the current value.
 *
 * Dry run
 * Example from main: [2,7,11,15], 9 -> [0,1].
 *   Visual state table:
 *
 *   Index | nums[index] | needed value | indexMap before | action
 *   ------|-------------|--------------|-----------------|--------------------
 *     0   |      2      |       7      |       {}        | save 2 -> 0
 *     1   |      7      |       2      |     {2 -> 0}     | found 2 at index 0
 *
 *   Return [0, 1] because nums[0] + nums[1] = 2 + 7 = 9.
 *
 * Complexity
 * O(n) time and O(n) auxiliary space for the value-to-index map.
 */
public class P06_TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            if (indexMap.containsKey(target - nums[index])) return new int[]{indexMap.get(target - nums[index]), index};
            indexMap.put(nums[index], index);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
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

## 3. Add To Array Form Of Integer

**Class:** `P07_AddToArrayFormOfInteger`
**Source:** [`P07_AddToArrayFormOfInteger.java`](P07_AddToArrayFormOfInteger.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P07: ADD TO ARRAY FORM OF INTEGER

Question
Add non-negative integer k to an integer represented by digit array.

Example
[1,2,0,0]+34 -> [1,2,3,4].

Constraints
1 <= num.length <= 10^4; digits are 0..9; k >= 0.

Approach used by edSlash
1. Add from the least significant ends, carry through k, and prepend each resulting digit.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
Example from main: [1,2,0,0]+34 -> [1,2,3,4].
  Digits are processed from right to left:

  Step | index used | digit added | carry before | output digit | carry after | result
  -----|------------|-------------|---------------|--------------|-------------|--------
    1  |      3     |      0      |      34       |      4       |      3      | [4]
    2  |      2     |      0      |       3       |      3       |      0      | [3,4]
    3  |      1     |      2      |       0       |      2       |      0      | [2,3,4]
    4  |      0     |      1      |       0       |      1       |      0      | [1,2,3,4]

  The result is built from the front because the least significant digit
  is calculated first.

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: [1,2,0,0]+34 -> [1,2,3,4].
  Digits are processed from right to left:

  Step | index used | digit added | carry before | output digit | carry after | result
  -----|------------|-------------|---------------|--------------|-------------|--------
    1  |      3     |      0      |      34       |      4       |      3      | [4]
    2  |      2     |      0      |       3       |      3       |      0      | [3,4]
    3  |      1     |      2      |       0       |      2       |      0      | [2,3,4]
    4  |      0     |      1      |       0       |      1       |      0      | [1,2,3,4]

  The result is built from the front because the least significant digit
  is calculated first.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P07_AddToArrayFormOfInteger.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P07: ADD TO ARRAY FORM OF INTEGER
 *
 * Question
 * Add non-negative integer k to an integer represented by digit array.
 *
 * Example
 * [1,2,0,0]+34 -> [1,2,3,4].
 *
 * Constraints
 * 1 <= num.length <= 10^4; digits are 0..9; k >= 0.
 *
 * Approach used by edSlash
 * 1. Add from the least significant ends, carry through k, and prepend each resulting digit.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 * Example from main: [1,2,0,0]+34 -> [1,2,3,4].
 *   Digits are processed from right to left:
 *
 *   Step | index used | digit added | carry before | output digit | carry after | result
 *   -----|------------|-------------|---------------|--------------|-------------|--------
 *     1  |      3     |      0      |      34       |      4       |      3      | [4]
 *     2  |      2     |      0      |       3       |      3       |      0      | [3,4]
 *     3  |      1     |      2      |       0       |      2       |      0      | [2,3,4]
 *     4  |      0     |      1      |       0       |      1       |      0      | [1,2,3,4]
 *
 *   The result is built from the front because the least significant digit
 *   is calculated first.
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P07_AddToArrayFormOfInteger {
    public static List<Integer> addToArrayForm(int[] nums, int k) {
        LinkedList<Integer> r = new LinkedList<>();
        int i = nums.length - 1, carry = k;
        while (i >= 0 || carry > 0) {
            if (i >= 0) carry += nums[i--];
            r.addFirst(carry % 10);
            carry /= 10;
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(addToArrayForm(new int[]{1, 2, 0, 0}, 34));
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

## 4. Maximum Product Of Two Elements

**Class:** `P08_MaximumProductOfTwoElements`
**Source:** [`P08_MaximumProductOfTwoElements.java`](P08_MaximumProductOfTwoElements.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P08: MAXIMUM PRODUCT OF TWO ELEMENTS

Question
Maximize (nums[i]-1)(nums[j]-1) over two distinct elements.

Example
[3,4,5,2] -> 12 from 5 and 4.

Constraints
2 <= n <= 500; 1 <= nums[i] <= 1000.

Approach used by edSlash
1. Track the largest and second-largest values in one pass.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
Example from main: [3,4,5,2] -> 12 from 5 and 4.
  Visual state table:

  Value | largest x | second-largest y | action
  ------|-----------|------------------|--------------------
     3  |     3     |        -1        | x = 3
     4  |     4     |         3        | x = 4, y = 3
     5  |     5     |         4        | x = 5, y = 4
     2  |     5     |         4        | no change

  Final calculation: (5 - 1) * (4 - 1) = 4 * 3 = 12.

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: [3,4,5,2] -> 12 from 5 and 4.
  Visual state table:

  Value | largest x | second-largest y | action
  ------|-----------|------------------|--------------------
     3  |     3     |        -1        | x = 3
     4  |     4     |         3        | x = 4, y = 3
     5  |     5     |         4        | x = 5, y = 4
     2  |     5     |         4        | no change

  Final calculation: (5 - 1) * (4 - 1) = 4 * 3 = 12.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P08_MaximumProductOfTwoElements.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P08: MAXIMUM PRODUCT OF TWO ELEMENTS
 *
 * Question
 * Maximize (nums[i]-1)(nums[j]-1) over two distinct elements.
 *
 * Example
 * [3,4,5,2] -> 12 from 5 and 4.
 *
 * Constraints
 * 2 <= n <= 500; 1 <= nums[i] <= 1000.
 *
 * Approach used by edSlash
 * 1. Track the largest and second-largest values in one pass.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 * Example from main: [3,4,5,2] -> 12 from 5 and 4.
 *   Visual state table:
 *
 *   Value | largest x | second-largest y | action
 *   ------|-----------|------------------|--------------------
 *      3  |     3     |        -1        | x = 3
 *      4  |     4     |         3        | x = 4, y = 3
 *      5  |     5     |         4        | x = 5, y = 4
 *      2  |     5     |         4        | no change
 *
 *   Final calculation: (5 - 1) * (4 - 1) = 4 * 3 = 12.
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P08_MaximumProductOfTwoElements {
    public static int maxProduct(int[] nums) {
        int x = -1, y = -1;
        for (int v : nums) {
            if (v > x) {
                y = x;
                x = v;
            } else if (v > y) y = v;
        }
        return (x - 1) * (y - 1);
    }

    public static void main(String[] args) {
        System.out.println(maxProduct(new int[]{3, 4, 5, 2}));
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

## 5. Median Of Two Sorted Arrays

**Class:** `P09_MedianOfTwoSortedArrays`
**Source:** [`P09_MedianOfTwoSortedArrays.java`](P09_MedianOfTwoSortedArrays.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P09: MEDIAN OF TWO SORTED ARRAYS

Question
Find the median of two sorted arrays as if they were merged.

Example
[1,3] and [2] -> 2.0.

Constraints
Total length is 1..2000; arrays are individually sorted; values fit 32-bit integers.

Approach used by edSlash
1. Copy and sort the combined values, then select the middle or average of the two middles.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
Example from main: [1,3] and [2] -> 2.0.
  Visual transformation:

  firstArray       = [1, 3]
  secondArray      = [2]
  copied combined  = [1, 3, 2]
  sorted combined  = [1, 2, 3]
  length           = 3
  middle index     = 3 / 2 = 1
  median           = combined[1] = 2.0

Complexity
O(n log n) time and O(n) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: [1,3] and [2] -> 2.0.
  Visual transformation:

  firstArray       = [1, 3]
  secondArray      = [2]
  copied combined  = [1, 3, 2]
  sorted combined  = [1, 2, 3]
  length           = 3
  middle index     = 3 / 2 = 1
  median           = combined[1] = 2.0
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P09_MedianOfTwoSortedArrays.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P09: MEDIAN OF TWO SORTED ARRAYS
 *
 * Question
 * Find the median of two sorted arrays as if they were merged.
 *
 * Example
 * [1,3] and [2] -> 2.0.
 *
 * Constraints
 * Total length is 1..2000; arrays are individually sorted; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Copy and sort the combined values, then select the middle or average of the two middles.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 * Example from main: [1,3] and [2] -> 2.0.
 *   Visual transformation:
 *
 *   firstArray       = [1, 3]
 *   secondArray      = [2]
 *   copied combined  = [1, 3, 2]
 *   sorted combined  = [1, 2, 3]
 *   length           = 3
 *   middle index     = 3 / 2 = 1
 *   median           = combined[1] = 2.0
 *
 * Complexity
 * O(n log n) time and O(n) auxiliary space.
 */
public class P09_MedianOfTwoSortedArrays {
    public static double findMedianSortedArrays(int[] firstArray, int[] secondArray) {
        int[] c = new int[firstArray.length + secondArray.length];
        System.arraycopy(firstArray, 0, c, 0, firstArray.length);
        System.arraycopy(secondArray, 0, c, firstArray.length, secondArray.length);
        Arrays.sort(c);
        int n = c.length;
        return n % 2 == 1 ? c[n / 2] : (c[n / 2 - 1] + c[n / 2]) / 2.0;
    }

    public static void main(String[] args) {
        System.out.println(findMedianSortedArrays(new int[]{1, 3}, new int[]{2}));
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

## 6. Missing Number

**Class:** `P10_MissingNumber`
**Source:** [`P10_MissingNumber.java`](P10_MissingNumber.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P10: MISSING NUMBER

Question
Find the absent value from distinct numbers in [0,n].

Example
[3,0,1] -> 2.

Constraints
n values are distinct and lie in [0,n].

Approach used by edSlash
1. XOR every index and value; equal pairs cancel, leaving the missing number.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
Example from main: [3,0,1] -> 2.
  Visual XOR state table:

  Step | index i | nums[i] | x before | calculation        | x after
  -----|---------|---------|----------|--------------------|--------
    0  |    -    |    -    |    3     | start with n = 3  |   3
    1  |    0    |    3    |    3     | 3 ^ 0 ^ 3          |   0
    2  |    1    |    0    |    0     | 0 ^ 1 ^ 0          |   1
    3  |    2    |    1    |    1     | 1 ^ 2 ^ 1          |   2

  Matching values cancel because x ^ x = 0. The value left is 2,
  so return 2.

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: [3,0,1] -> 2.
  Visual XOR state table:

  Step | index i | nums[i] | x before | calculation        | x after
  -----|---------|---------|----------|--------------------|--------
    0  |    -    |    -    |    3     | start with n = 3  |   3
    1  |    0    |    3    |    3     | 3 ^ 0 ^ 3          |   0
    2  |    1    |    0    |    0     | 0 ^ 1 ^ 0          |   1
    3  |    2    |    1    |    1     | 1 ^ 2 ^ 1          |   2

  Matching values cancel because x ^ x = 0. The value left is 2,
  so return 2.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P10_MissingNumber.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P10: MISSING NUMBER
 *
 * Question
 * Find the absent value from distinct numbers in [0,n].
 *
 * Example
 * [3,0,1] -> 2.
 *
 * Constraints
 * n values are distinct and lie in [0,n].
 *
 * Approach used by edSlash
 * 1. XOR every index and value; equal pairs cancel, leaving the missing number.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 * Example from main: [3,0,1] -> 2.
 *   Visual XOR state table:
 *
 *   Step | index i | nums[i] | x before | calculation        | x after
 *   -----|---------|---------|----------|--------------------|--------
 *     0  |    -    |    -    |    3     | start with n = 3  |   3
 *     1  |    0    |    3    |    3     | 3 ^ 0 ^ 3          |   0
 *     2  |    1    |    0    |    0     | 0 ^ 1 ^ 0          |   1
 *     3  |    2    |    1    |    1     | 1 ^ 2 ^ 1          |   2
 *
 *   Matching values cancel because x ^ x = 0. The value left is 2,
 *   so return 2.
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P10_MissingNumber {
    public static int missingNumber(int[] nums) {
        int x = nums.length;
        for (int i = 0; i < nums.length; i++) x ^= i ^ nums[i];
        return x;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{3, 0, 1}));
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

## 7. Remove Element

**Class:** `P11_RemoveElement`
**Source:** [`P11_RemoveElement.java`](P11_RemoveElement.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P11: REMOVE ELEMENT

Question
Remove all occurrences of val in-place and return the new length.

Example
[3,2,2,3], val=3 -> length 2, prefix [2,2].

Constraints
0 <= length <= 100; order of retained values need not change.

Approach used by edSlash
1. Write each non-target value at the next compact position.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  State table for [3,2,2,3], val = 3:
    index 0: 3 == val, skip; writeIndex = 0
    index 1: 2 != val, write nums[0] = 2; writeIndex = 1
    index 2: 2 != val, write nums[1] = 2; writeIndex = 2
    index 3: 3 == val, skip; final prefix = [2,2], length = 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  State table for [3,2,2,3], val = 3:
    index 0: 3 == val, skip; writeIndex = 0
    index 1: 2 != val, write nums[0] = 2; writeIndex = 1
    index 2: 2 != val, write nums[1] = 2; writeIndex = 2
    index 3: 3 == val, skip; final prefix = [2,2], length = 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P11_RemoveElement.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P11: REMOVE ELEMENT
 *
 * Question
 * Remove all occurrences of val in-place and return the new length.
 *
 * Example
 * [3,2,2,3], val=3 -> length 2, prefix [2,2].
 *
 * Constraints
 * 0 <= length <= 100; order of retained values need not change.
 *
 * Approach used by edSlash
 * 1. Write each non-target value at the next compact position.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   State table for [3,2,2,3], val = 3:
 *     index 0: 3 == val, skip; writeIndex = 0
 *     index 1: 2 != val, write nums[0] = 2; writeIndex = 1
 *     index 2: 2 != val, write nums[1] = 2; writeIndex = 2
 *     index 3: 3 == val, skip; final prefix = [2,2], length = 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P11_RemoveElement {
    public static int removeElement(int[] nums, int v) {
        int k = 0;
        for (int x : nums) if (x != v) nums[k++] = x;
        return k;
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        System.out.println(removeElement(nums, 3));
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

## 8. Squares Of A Sorted Array

**Class:** `P12_SquaresOfASortedArray`
**Source:** [`P12_SquaresOfASortedArray.java`](P12_SquaresOfASortedArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P12: SQUARES OF A SORTED ARRAY

Question
Return squares of a nondecreasing array in nondecreasing order.

Example
[-4,-1,0,3,10] -> [0,1,9,16,100].

Constraints
1 <= n <= 10^4; input is sorted; values fit 32-bit integers.

Approach used by edSlash
1. Compare absolute values at both ends and fill the output from right to left.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  State flow for [-4,-1,0,3,10]:
    left=-4, right=10 -> place 100 at the end
    left=-4, right=3  -> place 16 at the next position
    left=-1, right=3  -> place 9 at the next position
    left=-1, right=0  -> place 1, then place 0
    result is filled from right to left: [0,1,9,16,100]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  State flow for [-4,-1,0,3,10]:
    left=-4, right=10 -> place 100 at the end
    left=-4, right=3  -> place 16 at the next position
    left=-1, right=3  -> place 9 at the next position
    left=-1, right=0  -> place 1, then place 0
    result is filled from right to left: [0,1,9,16,100]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P12_SquaresOfASortedArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P12: SQUARES OF A SORTED ARRAY
 *
 * Question
 * Return squares of a nondecreasing array in nondecreasing order.
 *
 * Example
 * [-4,-1,0,3,10] -> [0,1,9,16,100].
 *
 * Constraints
 * 1 <= n <= 10^4; input is sorted; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Compare absolute values at both ends and fill the output from right to left.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   State flow for [-4,-1,0,3,10]:
 *     left=-4, right=10 -> place 100 at the end
 *     left=-4, right=3  -> place 16 at the next position
 *     left=-1, right=3  -> place 9 at the next position
 *     left=-1, right=0  -> place 1, then place 0
 *     result is filled from right to left: [0,1,9,16,100]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P12_SquaresOfASortedArray {
    public static int[] sortedSquares(int[] nums) {
        int[] r = new int[nums.length];
        int l = 0, h = nums.length - 1, k = h;
        while (l <= h) {
            int x = Math.abs(nums[l]), y = Math.abs(nums[h]);
            r[k--] = x > y ? x * x : y * y;
            if (x > y) l++;
            else h--;
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortedSquares(new int[]{-4, -1, 0, 3, 10})));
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

## 9. Two Sum I I Input Array Is Sorted

**Class:** `P13_TwoSumIIInputArrayIsSorted`
**Source:** [`P13_TwoSumIIInputArrayIsSorted.java`](P13_TwoSumIIInputArrayIsSorted.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P13: TWO SUM II INPUT ARRAY IS SORTED

Question
Find 1-based indices of two sorted values adding to target.

Example
[2,7,11,15], 9 -> [1,2].

Constraints
2 <= n <= 3*10^4; strictly increasing; exactly one pair.

Approach used by edSlash
1. Move the left pointer up when the sum is small and right down when it is large.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Pointer table for [2,7,11,15], target = 9:
    left=0, right=3: 2+15=17, too large -> move right
    left=0, right=2: 2+11=13, too large -> move right
    left=0, right=1: 2+7=9, found -> return [1,2]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Pointer table for [2,7,11,15], target = 9:
    left=0, right=3: 2+15=17, too large -> move right
    left=0, right=2: 2+11=13, too large -> move right
    left=0, right=1: 2+7=9, found -> return [1,2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P13_TwoSumIIInputArrayIsSorted.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P13: TWO SUM II INPUT ARRAY IS SORTED
 *
 * Question
 * Find 1-based indices of two sorted values adding to target.
 *
 * Example
 * [2,7,11,15], 9 -> [1,2].
 *
 * Constraints
 * 2 <= n <= 3*10^4; strictly increasing; exactly one pair.
 *
 * Approach used by edSlash
 * 1. Move the left pointer up when the sum is small and right down when it is large.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Pointer table for [2,7,11,15], target = 9:
 *     left=0, right=3: 2+15=17, too large -> move right
 *     left=0, right=2: 2+11=13, too large -> move right
 *     left=0, right=1: 2+7=9, found -> return [1,2]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P13_TwoSumIIInputArrayIsSorted {
    public static int[] twoSum(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int s = nums[l] + nums[r];
            if (s == target) return new int[]{l + 1, r + 1};
            if (s < target) l++;
            else r--;
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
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

## 10. Product Of Array Except Self

**Class:** `P14_ProductOfArrayExceptSelf`
**Source:** [`P14_ProductOfArrayExceptSelf.java`](P14_ProductOfArrayExceptSelf.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P14: PRODUCT OF ARRAY EXCEPT SELF

Question
Return each position's product of all other values without division.

Example
[1,2,3,4] -> [24,12,8,6].

Constraints
2 <= n <= 10^5; products fit 32-bit output; division is forbidden.

Approach used by edSlash
1. First store products left of each index, then multiply by a right-to-left suffix product.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Prefix/suffix visual for [1,2,3,4]:
    prefix products before each index: [1,1,2,6]
    suffix products after each index:  [24,12,4,1]
    multiply matching positions -> [24,12,8,6]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Prefix/suffix visual for [1,2,3,4]:
    prefix products before each index: [1,1,2,6]
    suffix products after each index:  [24,12,4,1]
    multiply matching positions -> [24,12,8,6]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P14_ProductOfArrayExceptSelf.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P14: PRODUCT OF ARRAY EXCEPT SELF
 *
 * Question
 * Return each position's product of all other values without division.
 *
 * Example
 * [1,2,3,4] -> [24,12,8,6].
 *
 * Constraints
 * 2 <= n <= 10^5; products fit 32-bit output; division is forbidden.
 *
 * Approach used by edSlash
 * 1. First store products left of each index, then multiply by a right-to-left suffix product.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Prefix/suffix visual for [1,2,3,4]:
 *     prefix products before each index: [1,1,2,6]
 *     suffix products after each index:  [24,12,4,1]
 *     multiply matching positions -> [24,12,8,6]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P14_ProductOfArrayExceptSelf {
    public static int[] productExceptSelf(int[] nums) {
        int[] r = new int[nums.length];
        Arrays.fill(r, 1);
        int p = 1;
        for (int i = 0; i < nums.length; i++) {
            r[i] = p;
            p *= nums[i];
        }
        p = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            r[i] *= p;
            p *= nums[i];
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4})));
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

## 11. Bulb Switcher

**Class:** `P15_BulbSwitcher`
**Source:** [`P15_BulbSwitcher.java`](P15_BulbSwitcher.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P15: BULB SWITCHER

Question
After n rounds of toggling divisors, count bulbs left on.

Example
n=3 -> 1.

Constraints
0 <= n <= 10^9.

Approach used by edSlash
1. Only bulbs with an odd divisor count remain on, exactly perfect squares.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Bulb state visual for n = 3:
    bulb 1 is toggled on rounds 1,2,3 -> off
    bulb 2 is toggled on rounds 1,2 -> on
    bulb 3 is toggled on round 1 -> on
    one bulb remains on, so return 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Bulb state visual for n = 3:
    bulb 1 is toggled on rounds 1,2,3 -> off
    bulb 2 is toggled on rounds 1,2 -> on
    bulb 3 is toggled on round 1 -> on
    one bulb remains on, so return 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P15_BulbSwitcher.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P15: BULB SWITCHER
 *
 * Question
 * After n rounds of toggling divisors, count bulbs left on.
 *
 * Example
 * n=3 -> 1.
 *
 * Constraints
 * 0 <= n <= 10^9.
 *
 * Approach used by edSlash
 * 1. Only bulbs with an odd divisor count remain on, exactly perfect squares.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Bulb state visual for n = 3:
 *     bulb 1 is toggled on rounds 1,2,3 -> off
 *     bulb 2 is toggled on rounds 1,2 -> on
 *     bulb 3 is toggled on round 1 -> on
 *     one bulb remains on, so return 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P15_BulbSwitcher {
    public static int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }

    public static void main(String[] args) {
        System.out.println(bulbSwitch(3));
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

## 12. Largest Number At Least Twice Of Others

**Class:** `P16_LargestNumberAtLeastTwiceOfOthers`
**Source:** [`P16_LargestNumberAtLeastTwiceOfOthers.java`](P16_LargestNumberAtLeastTwiceOfOthers.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P16: LARGEST NUMBER AT LEAST TWICE OF OTHERS

Question
Return the index of the largest value if it is at least twice every other value.

Example
[3,6,1,0] -> 1 because 6 >= 2*3.

Constraints
2 <= n <= 50; values are non-negative and fit 32-bit integers.

Approach used by edSlash
1. Track the largest and runner-up values, then compare their ratio.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Largest-value state for [3,6,1,0]:
    read 3 -> largest index = 0
    read 6 -> largest index = 1, second-largest index = 0
    read 1, then 0 -> largest remains 6
    6 >= 2*3, so return index 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Largest-value state for [3,6,1,0]:
    read 3 -> largest index = 0
    read 6 -> largest index = 1, second-largest index = 0
    read 1, then 0 -> largest remains 6
    6 >= 2*3, so return index 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P16_LargestNumberAtLeastTwiceOfOthers.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P16: LARGEST NUMBER AT LEAST TWICE OF OTHERS
 *
 * Question
 * Return the index of the largest value if it is at least twice every other value.
 *
 * Example
 * [3,6,1,0] -> 1 because 6 >= 2*3.
 *
 * Constraints
 * 2 <= n <= 50; values are non-negative and fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Track the largest and runner-up values, then compare their ratio.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Largest-value state for [3,6,1,0]:
 *     read 3 -> largest index = 0
 *     read 6 -> largest index = 1, second-largest index = 0
 *     read 1, then 0 -> largest remains 6
 *     6 >= 2*3, so return index 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P16_LargestNumberAtLeastTwiceOfOthers {
    public static int dominantIndex(int[] nums) {
        int m = 0, s = -1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[m]) {
                s = m;
                m = i;
            } else if (s < 0 || nums[i] > nums[s]) s = i;
        }
        return s < 0 || nums[m] >= 2 * nums[s] ? m : -1;
    }

    public static void main(String[] args) {
        System.out.println(dominantIndex(new int[]{3, 6, 1, 0}));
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

## 13. Container With Most Water

**Class:** `P17_ContainerWithMostWater`
**Source:** [`P17_ContainerWithMostWater.java`](P17_ContainerWithMostWater.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P17: CONTAINER WITH MOST WATER

Question
Choose two vertical lines that hold the greatest water area.

Example
[1,8,6,2,5,4,8,3,7] -> 49.

Constraints
2 <= n <= 10^5; heights are non-negative.

Approach used by edSlash
1. Start at both ends; discard the shorter wall because moving the taller wall cannot improve the limiting height.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Two-pointer visual for [1,8,6,2,5,4,8,3,7]:
    start at heights 1 and 7 -> area = 8
    move the shorter side and keep the best area
    the best pair is height 8 at index 1 and height 7 at index 8
    width = 7, area = 7*7 = 49

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Two-pointer visual for [1,8,6,2,5,4,8,3,7]:
    start at heights 1 and 7 -> area = 8
    move the shorter side and keep the best area
    the best pair is height 8 at index 1 and height 7 at index 8
    width = 7, area = 7*7 = 49
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P17_ContainerWithMostWater.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P17: CONTAINER WITH MOST WATER
 *
 * Question
 * Choose two vertical lines that hold the greatest water area.
 *
 * Example
 * [1,8,6,2,5,4,8,3,7] -> 49.
 *
 * Constraints
 * 2 <= n <= 10^5; heights are non-negative.
 *
 * Approach used by edSlash
 * 1. Start at both ends; discard the shorter wall because moving the taller wall cannot improve the limiting height.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Two-pointer visual for [1,8,6,2,5,4,8,3,7]:
 *     start at heights 1 and 7 -> area = 8
 *     move the shorter side and keep the best area
 *     the best pair is height 8 at index 1 and height 7 at index 8
 *     width = 7, area = 7*7 = 49
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P17_ContainerWithMostWater {
    public static int maxArea(int[] nums) {
        int l = 0, r = nums.length - 1, ans = 0;
        while (l < r) {
            ans = Math.max(ans, Math.min(nums[l], nums[r]) * (r - l));
            if (nums[l] < nums[r]) l++;
            else r--;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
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

## 14. Trapping Rain Water

**Class:** `P18_TrappingRainWater`
**Source:** [`P18_TrappingRainWater.java`](P18_TrappingRainWater.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P18: TRAPPING RAIN WATER

Question
Compute rainwater trapped between elevation bars.

Example
[0,1,0,2,1,0,1,3,2,1,2,1] -> 6.

Constraints
0 <= n <= 2*10^4; heights are non-negative.

Approach used by edSlash
1. Two pointers maintain left/right maximum walls and add water on the side with the lower current wall.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Water accumulation visual:
    left and right pointers move inward from the two ends
    each side stores its highest wall seen so far
    trapped water at a position = side maximum - current height
    all trapped units add up to 6

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Water accumulation visual:
    left and right pointers move inward from the two ends
    each side stores its highest wall seen so far
    trapped water at a position = side maximum - current height
    all trapped units add up to 6
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P18_TrappingRainWater.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P18: TRAPPING RAIN WATER
 *
 * Question
 * Compute rainwater trapped between elevation bars.
 *
 * Example
 * [0,1,0,2,1,0,1,3,2,1,2,1] -> 6.
 *
 * Constraints
 * 0 <= n <= 2*10^4; heights are non-negative.
 *
 * Approach used by edSlash
 * 1. Two pointers maintain left/right maximum walls and add water on the side with the lower current wall.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Water accumulation visual:
 *     left and right pointers move inward from the two ends
 *     each side stores its highest wall seen so far
 *     trapped water at a position = side maximum - current height
 *     all trapped units add up to 6
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P18_TrappingRainWater {
    public static int trap(int[] nums) {
        int l = 0, r = nums.length - 1, lm = 0, rm = 0, ans = 0;
        while (l < r) {
            if (nums[l] < nums[r]) {
                lm = Math.max(lm, nums[l]);
                ans += lm - nums[l++];
            } else {
                rm = Math.max(rm, nums[r]);
                ans += rm - nums[r--];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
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

## 15. Rotate Array

**Class:** `P19_RotateArray`
**Source:** [`P19_RotateArray.java`](P19_RotateArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P19: ROTATE ARRAY

Question
Rotate an array right by k positions in-place.

Example
[1,2,3,4,5,6,7], k=3 -> [5,6,7,1,2,3,4].

Constraints
1 <= n <= 10^5; k >= 0.

Approach used by edSlash
1. Reverse all elements, reverse the first k, then reverse the remainder.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Reverse-sections visual for [1,2,3,4,5,6,7], k = 3:
    reverse whole array:      [7,6,5,4,3,2,1]
    reverse first 3 values:   [5,6,7,4,3,2,1]
    reverse remaining values:  [5,6,7,1,2,3,4]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Reverse-sections visual for [1,2,3,4,5,6,7], k = 3:
    reverse whole array:      [7,6,5,4,3,2,1]
    reverse first 3 values:   [5,6,7,4,3,2,1]
    reverse remaining values:  [5,6,7,1,2,3,4]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P19_RotateArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P19: ROTATE ARRAY
 *
 * Question
 * Rotate an array right by k positions in-place.
 *
 * Example
 * [1,2,3,4,5,6,7], k=3 -> [5,6,7,1,2,3,4].
 *
 * Constraints
 * 1 <= n <= 10^5; k >= 0.
 *
 * Approach used by edSlash
 * 1. Reverse all elements, reverse the first k, then reverse the remainder.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Reverse-sections visual for [1,2,3,4,5,6,7], k = 3:
 *     reverse whole array:      [7,6,5,4,3,2,1]
 *     reverse first 3 values:   [5,6,7,4,3,2,1]
 *     reverse remaining values:  [5,6,7,1,2,3,4]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P19_RotateArray {
    public static void rotate(int[] nums, int rotationCount) {
        rotationCount %= nums.length;
        rev(nums, 0, nums.length - 1);
        rev(nums, 0, rotationCount - 1);
        rev(nums, rotationCount, nums.length - 1);
    }

    static void rev(int[] nums, int left, int right) {
        while (left < right) {
            int t = nums[left];
            nums[left++] = nums[right];
            nums[right--] = t;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        rotate(nums, 3);
        System.out.println(Arrays.toString(nums));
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

## 16. Find Lucky Integer

**Class:** `P20_FindLuckyInteger`
**Source:** [`P20_FindLuckyInteger.java`](P20_FindLuckyInteger.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P20: FIND LUCKY INTEGER

Question
Return the largest integer whose frequency equals its value.

Example
[2,2,3,4] -> 2.

Constraints
1 <= n <= 500; values are 1..500.

Approach used by edSlash
1. Count frequencies, then inspect candidate values from 500 down to 1.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Frequency visual for [2,2,3,4]:
    frequency[2] = 2, frequency[3] = 1, frequency[4] = 1
    scan possible values from largest to smallest
    value 2 has frequency 2, so return 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Frequency visual for [2,2,3,4]:
    frequency[2] = 2, frequency[3] = 1, frequency[4] = 1
    scan possible values from largest to smallest
    value 2 has frequency 2, so return 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P20_FindLuckyInteger.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P20: FIND LUCKY INTEGER
 *
 * Question
 * Return the largest integer whose frequency equals its value.
 *
 * Example
 * [2,2,3,4] -> 2.
 *
 * Constraints
 * 1 <= n <= 500; values are 1..500.
 *
 * Approach used by edSlash
 * 1. Count frequencies, then inspect candidate values from 500 down to 1.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Frequency visual for [2,2,3,4]:
 *     frequency[2] = 2, frequency[3] = 1, frequency[4] = 1
 *     scan possible values from largest to smallest
 *     value 2 has frequency 2, so return 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P20_FindLuckyInteger {
    public static int findLucky(int[] nums) {
        int[] f = new int[501];
        for (int x : nums) f[x]++;
        for (int i = 500; i > 0; i--) if (f[i] == i) return i;
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(findLucky(new int[]{2, 2, 3, 4}));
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

## 17. Binary Search

**Class:** `P21_BinarySearch`
**Source:** [`P21_BinarySearch.java`](P21_BinarySearch.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P21: BINARY SEARCH

Question
Find target in a sorted array or return -1.

Example
[-1,0,3,5,9,12], 9 -> 4.

Constraints
1 <= n <= 10^4; values are strictly increasing.

Approach used by edSlash
1. Compare target with the midpoint and discard the impossible half each iteration.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Binary-search table for [-1,0,3,5,9,12], target = 9:
    start=0, end=5, mid=2 -> 3 < 9, move start to 3
    start=3, end=5, mid=4 -> nums[4]=9, return 4

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Binary-search table for [-1,0,3,5,9,12], target = 9:
    start=0, end=5, mid=2 -> 3 < 9, move start to 3
    start=3, end=5, mid=4 -> nums[4]=9, return 4
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P21_BinarySearch.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P21: BINARY SEARCH
 *
 * Question
 * Find target in a sorted array or return -1.
 *
 * Example
 * [-1,0,3,5,9,12], 9 -> 4.
 *
 * Constraints
 * 1 <= n <= 10^4; values are strictly increasing.
 *
 * Approach used by edSlash
 * 1. Compare target with the midpoint and discard the impossible half each iteration.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Binary-search table for [-1,0,3,5,9,12], target = 9:
 *     start=0, end=5, mid=2 -> 3 < 9, move start to 3
 *     start=3, end=5, mid=4 -> nums[4]=9, return 4
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P21_BinarySearch {
    public static int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) start = mid + 1;
            else end = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{-1, 0, 3, 5, 9, 12}, 9));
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

## 18. Find First And Last Position

**Class:** `P22_FindFirstAndLastPosition`
**Source:** [`P22_FindFirstAndLastPosition.java`](P22_FindFirstAndLastPosition.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P22: FIND FIRST AND LAST POSITION

Question
Return the first and last index of target in a sorted array.

Example
[5,7,7,8,8,10], 8 -> [3,4].

Constraints
0 <= n <= 10^5; sorted nondecreasing.

Approach used by edSlash
1. Run one lower-bound binary search for the first occurrence and one upper-bound search for the last.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Two binary searches for [5,7,7,8,8,10], target = 8:
    lower-bound search keeps moving left after finding 8 -> first = 3
    upper-bound search keeps moving right after finding 8 -> last = 4
    return [first,last] = [3,4]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Two binary searches for [5,7,7,8,8,10], target = 8:
    lower-bound search keeps moving left after finding 8 -> first = 3
    upper-bound search keeps moving right after finding 8 -> last = 4
    return [first,last] = [3,4]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P22_FindFirstAndLastPosition.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P22: FIND FIRST AND LAST POSITION
 *
 * Question
 * Return the first and last index of target in a sorted array.
 *
 * Example
 * [5,7,7,8,8,10], 8 -> [3,4].
 *
 * Constraints
 * 0 <= n <= 10^5; sorted nondecreasing.
 *
 * Approach used by edSlash
 * 1. Run one lower-bound binary search for the first occurrence and one upper-bound search for the last.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Two binary searches for [5,7,7,8,8,10], target = 8:
 *     lower-bound search keeps moving left after finding 8 -> first = 3
 *     upper-bound search keeps moving right after finding 8 -> last = 4
 *     return [first,last] = [3,4]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P22_FindFirstAndLastPosition {
    public static int[] searchRange(int[] nums, int target) {
        int start = 0, end = nums.length - 1, first = -1, last = -1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] >= target) {
                if (nums[mid] == target) first = mid;
                end = mid - 1;
            } else start = mid + 1;
        }
        start = 0;
        end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] <= target) {
                if (nums[mid] == target) last = mid;
                start = mid + 1;
            } else end = mid - 1;
        }
        return new int[]{first, last};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)));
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

## 19. Search In Rotated Sorted Array

**Class:** `P23_SearchInRotatedSortedArray`
**Source:** [`P23_SearchInRotatedSortedArray.java`](P23_SearchInRotatedSortedArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P23: SEARCH IN ROTATED SORTED ARRAY

Question
Find target in a sorted array rotated once with distinct values.

Example
[4,5,6,7,0,1,2], 0 -> 4.

Constraints
1 <= n <= 5000; values are distinct and sorted before rotation.

Approach used by edSlash
1. At each midpoint identify the sorted half, then test whether target lies inside it.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Rotated-search visual for [4,5,6,7,0,1,2], target = 0:
    mid=3 -> 7; left half [4,5,6,7] is sorted, target is outside it
    search right half: [0,1,2]
    mid=4 -> 0, return index 4

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Rotated-search visual for [4,5,6,7,0,1,2], target = 0:
    mid=3 -> 7; left half [4,5,6,7] is sorted, target is outside it
    search right half: [0,1,2]
    mid=4 -> 0, return index 4
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P23_SearchInRotatedSortedArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P23: SEARCH IN ROTATED SORTED ARRAY
 *
 * Question
 * Find target in a sorted array rotated once with distinct values.
 *
 * Example
 * [4,5,6,7,0,1,2], 0 -> 4.
 *
 * Constraints
 * 1 <= n <= 5000; values are distinct and sorted before rotation.
 *
 * Approach used by edSlash
 * 1. At each midpoint identify the sorted half, then test whether target lies inside it.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Rotated-search visual for [4,5,6,7,0,1,2], target = 0:
 *     mid=3 -> 7; left half [4,5,6,7] is sorted, target is outside it
 *     search right half: [0,1,2]
 *     mid=4 -> 0, return index 4
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P23_SearchInRotatedSortedArray {
    public static int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] == target) return mid;
            if (nums[start] <= nums[mid]) {
                if (nums[start] <= target && target < nums[mid]) end = mid - 1;
                else start = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[end]) start = mid + 1;
                else end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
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

## 20. Find Minimum In Rotated Sorted Array

**Class:** `P24_FindMinimumInRotatedSortedArray`
**Source:** [`P24_FindMinimumInRotatedSortedArray.java`](P24_FindMinimumInRotatedSortedArray.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P24: FIND MINIMUM IN ROTATED SORTED ARRAY

Question
Find the minimum in a rotated sorted array of distinct values.

Example
[3,4,5,1,2] -> 1.

Constraints
1 <= n <= 5000; values are distinct.

Approach used by edSlash
1. Compare midpoint with the right endpoint to decide whether the minimum is right of mid or at/before it.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Minimum-search visual for [3,4,5,1,2]:
    mid=2 -> 5 > nums[end]=2, so minimum is right of mid
    search [1,2]; mid=3 -> 1 <= 2, keep the left side
    start=end=3, return nums[3] = 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Minimum-search visual for [3,4,5,1,2]:
    mid=2 -> 5 > nums[end]=2, so minimum is right of mid
    search [1,2]; mid=3 -> 1 <= 2, keep the left side
    start=end=3, return nums[3] = 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P24_FindMinimumInRotatedSortedArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P24: FIND MINIMUM IN ROTATED SORTED ARRAY
 *
 * Question
 * Find the minimum in a rotated sorted array of distinct values.
 *
 * Example
 * [3,4,5,1,2] -> 1.
 *
 * Constraints
 * 1 <= n <= 5000; values are distinct.
 *
 * Approach used by edSlash
 * 1. Compare midpoint with the right endpoint to decide whether the minimum is right of mid or at/before it.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Minimum-search visual for [3,4,5,1,2]:
 *     mid=2 -> 5 > nums[end]=2, so minimum is right of mid
 *     search [1,2]; mid=3 -> 1 <= 2, keep the left side
 *     start=end=3, return nums[3] = 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P24_FindMinimumInRotatedSortedArray {
    public static int findMin(int[] nums) {
        int start = 0, end = nums.length - 1;
        while (start < end) {
            int mid = (start + end) / 2;
            if (nums[mid] > nums[end]) start = mid + 1;
            else end = mid;
        }
        return nums[start];
    }

    public static void main(String[] args) {
        System.out.println(findMin(new int[]{3, 4, 5, 1, 2}));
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

## 21. Peak Index In Mountain Array

**Class:** `P25_PeakIndexInMountainArray`
**Source:** [`P25_PeakIndexInMountainArray.java`](P25_PeakIndexInMountainArray.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P25: PEAK INDEX IN MOUNTAIN ARRAY

Question
Return the peak index of a mountain array.

Example
[0,2,1,0] -> 1.

Constraints
3 <= n <= 10^5; values strictly rise then strictly fall.

Approach used by edSlash
1. If a[mid] < a[mid+1], climb right; otherwise keep the peak at or left of mid.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Peak-search visual for [0,2,1,0]:
    mid=1 -> 2 > 1, so the peak is at mid or to its left
    move end to 1; start=end=1
    return peak index 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Peak-search visual for [0,2,1,0]:
    mid=1 -> 2 > 1, so the peak is at mid or to its left
    move end to 1; start=end=1
    return peak index 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P25_PeakIndexInMountainArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P25: PEAK INDEX IN MOUNTAIN ARRAY
 *
 * Question
 * Return the peak index of a mountain array.
 *
 * Example
 * [0,2,1,0] -> 1.
 *
 * Constraints
 * 3 <= n <= 10^5; values strictly rise then strictly fall.
 *
 * Approach used by edSlash
 * 1. If a[mid] < a[mid+1], climb right; otherwise keep the peak at or left of mid.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Peak-search visual for [0,2,1,0]:
 *     mid=1 -> 2 > 1, so the peak is at mid or to its left
 *     move end to 1; start=end=1
 *     return peak index 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P25_PeakIndexInMountainArray {
    public static int peakIndexInMountainArray(int[] nums) {
        int start = 0, end = nums.length - 1;
        while (start < end) {
            int mid = (start + end) / 2;
            if (nums[mid] < nums[mid + 1]) start = mid + 1;
            else end = mid;
        }
        return start;
    }

    public static void main(String[] args) {
        System.out.println(peakIndexInMountainArray(new int[]{0, 2, 1, 0}));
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

## 22. Search Insert Position

**Class:** `P26_SearchInsertPosition`
**Source:** [`P26_SearchInsertPosition.java`](P26_SearchInsertPosition.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P26: SEARCH INSERT POSITION

Question
Return target's index or the position where it belongs in sorted order.

Example
[1,3,5,6], 2 -> 1.

Constraints
1 <= n <= 10^4; values sorted and distinct.

Approach used by edSlash
1. Start with start at the first index and end at the last index.
2. Check the middle value. Return immediately when it equals target.
3. If target is larger, search the right half; otherwise search the left half.
4. When the loop ends, start is the correct insertion position.

Dry run
Example from main: [1,3,5,6], 2 -> 1.
1. For [1, 3, 5, 6] and target 2, start = 0 and end = 3.
2. mid = 1, and nums[mid] = 3. Target 2 is smaller, so end becomes 0.
3. mid = 0, and nums[mid] = 1. Target 2 is larger, so start becomes 1.
4. The loop ends because start is greater than end. Return start = 1.

Complexity
O(log n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
Example from main: [1,3,5,6], 2 -> 1.
1. For [1, 3, 5, 6] and target 2, start = 0 and end = 3.
2. mid = 1, and nums[mid] = 3. Target 2 is smaller, so end becomes 0.
3. mid = 0, and nums[mid] = 1. Target 2 is larger, so start becomes 1.
4. The loop ends because start is greater than end. Return start = 1.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P26_SearchInsertPosition.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P26: SEARCH INSERT POSITION
 *
 * Question
 * Return target's index or the position where it belongs in sorted order.
 *
 * Example
 * [1,3,5,6], 2 -> 1.
 *
 * Constraints
 * 1 <= n <= 10^4; values sorted and distinct.
 *
 * Approach used by edSlash
 * 1. Start with start at the first index and end at the last index.
 * 2. Check the middle value. Return immediately when it equals target.
 * 3. If target is larger, search the right half; otherwise search the left half.
 * 4. When the loop ends, start is the correct insertion position.
 *
 * Dry run
 * Example from main: [1,3,5,6], 2 -> 1.
 * 1. For [1, 3, 5, 6] and target 2, start = 0 and end = 3.
 * 2. mid = 1, and nums[mid] = 3. Target 2 is smaller, so end becomes 0.
 * 3. mid = 0, and nums[mid] = 1. Target 2 is larger, so start becomes 1.
 * 4. The loop ends because start is greater than end. Return start = 1.
 *
 * Complexity
 * O(log n) time and O(1) auxiliary space.
 */
public class P26_SearchInsertPosition {
    public static int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return start;
    }

    public static void main(String[] args) {
        System.out.println(searchInsert(new int[]{1, 3, 5, 6}, 5));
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

## 23. Single Element In Sorted Array

**Class:** `P27_SingleElementInSortedArray`
**Source:** [`P27_SingleElementInSortedArray.java`](P27_SingleElementInSortedArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P27: SINGLE ELEMENT IN SORTED ARRAY

Question
Find the only value appearing once when all others appear twice.

Example
[1,1,2,3,3] -> 2.

Constraints
1 <= n <= 10^5; sorted; exactly one singleton.

Approach used by edSlash
1. Align midpoint to an even index; equal pairs before the singleton move left boundary past them.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Pair-alignment visual for [1,1,2,3,3]:
    align mid to an even index so a complete pair is mid, mid+1
    pair [1,1] is complete, so skip it
    the remaining interval contains [2,3,3]; its first value is the singleton
    return 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Pair-alignment visual for [1,1,2,3,3]:
    align mid to an even index so a complete pair is mid, mid+1
    pair [1,1] is complete, so skip it
    the remaining interval contains [2,3,3]; its first value is the singleton
    return 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P27_SingleElementInSortedArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P27: SINGLE ELEMENT IN SORTED ARRAY
 *
 * Question
 * Find the only value appearing once when all others appear twice.
 *
 * Example
 * [1,1,2,3,3] -> 2.
 *
 * Constraints
 * 1 <= n <= 10^5; sorted; exactly one singleton.
 *
 * Approach used by edSlash
 * 1. Align midpoint to an even index; equal pairs before the singleton move left boundary past them.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Pair-alignment visual for [1,1,2,3,3]:
 *     align mid to an even index so a complete pair is mid, mid+1
 *     pair [1,1] is complete, so skip it
 *     the remaining interval contains [2,3,3]; its first value is the singleton
 *     return 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P27_SingleElementInSortedArray {
    public static int singleNonDuplicate(int[] nums) {
        int start = 0, end = nums.length - 1;
        while (start < end) {
            int mid = (start + end) / 2;
            if ((mid & 1) == 1) mid--;
            if (nums[mid] == nums[mid + 1]) start = mid + 2;
            else end = mid;
        }
        return nums[start];
    }

    public static void main(String[] args) {
        System.out.println(singleNonDuplicate(new int[]{1, 1, 2, 3, 3}));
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

## 24. Find Target Indices After Sorting Array

**Class:** `P28_FindTargetIndicesAfterSortingArray`
**Source:** [`P28_FindTargetIndicesAfterSortingArray.java`](P28_FindTargetIndicesAfterSortingArray.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P28: FIND TARGET INDICES AFTER SORTING ARRAY

Question
Return indices containing target after sorting the array.

Example
[1,2,5,2,3], target 2 -> [1,2].

Constraints
1 <= n <= 100; values are 1..100.

Approach used by edSlash
1. Sort, then collect every index equal to target.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Sort-and-collect visual for [1,2,5,2,3], target = 2:
    sort input -> [1,2,2,3,5]
    scan indices: index 1 matches, index 2 matches
    return target indices [1,2]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Sort-and-collect visual for [1,2,5,2,3], target = 2:
    sort input -> [1,2,2,3,5]
    scan indices: index 1 matches, index 2 matches
    return target indices [1,2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P28_FindTargetIndicesAfterSortingArray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P28: FIND TARGET INDICES AFTER SORTING ARRAY
 *
 * Question
 * Return indices containing target after sorting the array.
 *
 * Example
 * [1,2,5,2,3], target 2 -> [1,2].
 *
 * Constraints
 * 1 <= n <= 100; values are 1..100.
 *
 * Approach used by edSlash
 * 1. Sort, then collect every index equal to target.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Sort-and-collect visual for [1,2,5,2,3], target = 2:
 *     sort input -> [1,2,2,3,5]
 *     scan indices: index 1 matches, index 2 matches
 *     return target indices [1,2]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P28_FindTargetIndicesAfterSortingArray {
    public static List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> targetIndices = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) if (nums[i] == target) targetIndices.add(i);
        return targetIndices;
    }

    public static void main(String[] args) {
        System.out.println(targetIndices(new int[]{1, 2, 5, 2, 3}, 2));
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

## 25. Sqrt X

**Class:** `P29_SqrtX`
**Source:** [`P29_SqrtX.java`](P29_SqrtX.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P29: SQRT X

Question
Return floor(sqrt(x)) without using a square-root library.

Example
x=8 -> 2.

Constraints
0 <= x <= 2^31-1.

Approach used by edSlash
1. Binary-search the greatest integer whose square is at most x, using long multiplication.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Binary-search table for x = 8:
    test mid values and keep only values whose square may still be valid
    2*2 = 4 <= 8, so 2 is feasible
    3*3 = 9 > 8, so values from 3 upward are discarded
    return the greatest feasible value, 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Binary-search table for x = 8:
    test mid values and keep only values whose square may still be valid
    2*2 = 4 <= 8, so 2 is feasible
    3*3 = 9 > 8, so values from 3 upward are discarded
    return the greatest feasible value, 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P29_SqrtX.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P29: SQRT X
 *
 * Question
 * Return floor(sqrt(x)) without using a square-root library.
 *
 * Example
 * x=8 -> 2.
 *
 * Constraints
 * 0 <= x <= 2^31-1.
 *
 * Approach used by edSlash
 * 1. Binary-search the greatest integer whose square is at most x, using long multiplication.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Binary-search table for x = 8:
 *     test mid values and keep only values whose square may still be valid
 *     2*2 = 4 <= 8, so 2 is feasible
 *     3*3 = 9 > 8, so values from 3 upward are discarded
 *     return the greatest feasible value, 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P29_SqrtX {
    public static int mySqrt(int x) {
        long start = 0, end = x;
        while (start <= end) {
            long mid = (start + end) / 2;
            if (mid * mid <= x) start = mid + 1;
            else end = mid - 1;
        }
        return (int) end;
    }

    public static void main(String[] args) {
        System.out.println(mySqrt(8));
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

## 26. Koko Eating Bananas

**Class:** `P30_KokoEatingBananas`
**Source:** [`P30_KokoEatingBananas.java`](P30_KokoEatingBananas.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P30: KOKO EATING BANANAS

Question
Find minimum integer eating speed that finishes all piles within h hours.

Example
[3,6,7,11], h=8 -> 4.

Constraints
1 <= piles.length <= 10^4; 1 <= h <= 10^9.

Approach used by edSlash
1. Binary-search speed; compute required ceiling hours and keep feasible speeds.
2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
3. Move the left and right boundaries until the answer is found or the search interval becomes empty.

Dry run
  Speed-search visual for piles [3,6,7,11], h = 8:
    speed 6 needs 1+1+2+2 = 6 hours, so try a slower speed
    speed 3 needs 1+2+3+4 = 10 hours, too slow
    speed 4 needs 1+2+2+3 = 8 hours, feasible
    return the smallest feasible speed, 4

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Speed-search visual for piles [3,6,7,11], h = 8:
    speed 6 needs 1+1+2+2 = 6 hours, so try a slower speed
    speed 3 needs 1+2+3+4 = 10 hours, too slow
    speed 4 needs 1+2+2+3 = 8 hours, feasible
    return the smallest feasible speed, 4
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P30_KokoEatingBananas.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P30: KOKO EATING BANANAS
 *
 * Question
 * Find minimum integer eating speed that finishes all piles within h hours.
 *
 * Example
 * [3,6,7,11], h=8 -> 4.
 *
 * Constraints
 * 1 <= piles.length <= 10^4; 1 <= h <= 10^9.
 *
 * Approach used by edSlash
 * 1. Binary-search speed; compute required ceiling hours and keep feasible speeds.
 * 2. Use the sorted or rotated structure to discard the part of the search space that cannot contain the answer.
 * 3. Move the left and right boundaries until the answer is found or the search interval becomes empty.
 *
 * Dry run
 *   Speed-search visual for piles [3,6,7,11], h = 8:
 *     speed 6 needs 1+1+2+2 = 6 hours, so try a slower speed
 *     speed 3 needs 1+2+3+4 = 10 hours, too slow
 *     speed 4 needs 1+2+2+3 = 8 hours, feasible
 *     return the smallest feasible speed, 4
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P30_KokoEatingBananas {
    public static int minEatingSpeed(int[] piles, int hours) {
        int start = 1, end = 0;
        for (int x : piles) end = Math.max(end, x);
        while (start < end) {
            int mid = (start + end) / 2;
            long requiredHours = 0;
            for (int pile : piles) {
                requiredHours += (pile + mid - 1) / mid;
            }
            if (requiredHours <= hours) end = mid;
            else start = mid + 1;
        }
        return start;
    }

    public static void main(String[] args) {
        System.out.println(minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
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

## 27. Sort Colors

**Class:** `P31_SortColors`
**Source:** [`P31_SortColors.java`](P31_SortColors.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P31: SORT COLORS

Question
Sort an array containing only 0, 1, and 2 in-place.

Example
[2,0,2,1,1,0] -> [0,0,1,1,2,2].

Constraints
n <= 300; values are only 0,1,2.

Approach used by edSlash
1. Dutch National Flag pointers maintain processed 0s, unknowns, and 2s.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Dutch National Flag visual for [2,0,2,1,1,0]:
    low marks the next 0 position, mid scans, high marks the next 2 position
    move 0 to the low region and 2 to the high region
    leave 1 in the middle region
    final array: [0,0,1,1,2,2]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Dutch National Flag visual for [2,0,2,1,1,0]:
    low marks the next 0 position, mid scans, high marks the next 2 position
    move 0 to the low region and 2 to the high region
    leave 1 in the middle region
    final array: [0,0,1,1,2,2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P31_SortColors.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P31: SORT COLORS
 *
 * Question
 * Sort an array containing only 0, 1, and 2 in-place.
 *
 * Example
 * [2,0,2,1,1,0] -> [0,0,1,1,2,2].
 *
 * Constraints
 * n <= 300; values are only 0,1,2.
 *
 * Approach used by edSlash
 * 1. Dutch National Flag pointers maintain processed 0s, unknowns, and 2s.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Dutch National Flag visual for [2,0,2,1,1,0]:
 *     low marks the next 0 position, mid scans, high marks the next 2 position
 *     move 0 to the low region and 2 to the high region
 *     leave 1 in the middle region
 *     final array: [0,0,1,1,2,2]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P31_SortColors {
    public static void sortColors(int[] nums) {
        int l = 0, m = 0, r = nums.length - 1;
        while (m <= r) {
            if (nums[m] == 0) {
                int target = nums[l];
                nums[l++] = nums[m];
                nums[m++] = target;
            } else if (nums[m] == 2) {
                int target = nums[m];
                nums[m] = nums[r];
                nums[r--] = target;
            } else m++;
        }
    }

    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        sortColors(nums);
        System.out.println(Arrays.toString(nums));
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

## 28. Largest Number

**Class:** `P32_LargestNumber`
**Source:** [`P32_LargestNumber.java`](P32_LargestNumber.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P32: LARGEST NUMBER

Question
Arrange nonnegative integers to form the largest concatenated number.

Example
[3,30,34,5,9] -> "9534330".

Constraints
1 <= n <= 100; each value is 0..10^9.

Approach used by edSlash
1. Sort strings by whether xy is larger than yx, then concatenate; collapse all-zero output.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Comparator visual for [3,30,34,5,9]:
    compare pairs by concatenation: 9+5 is larger than 5+9
    sorted order becomes [9,5,34,3,30]
    concatenate values -> 9534330

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Comparator visual for [3,30,34,5,9]:
    compare pairs by concatenation: 9+5 is larger than 5+9
    sorted order becomes [9,5,34,3,30]
    concatenate values -> 9534330
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P32_LargestNumber.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P32: LARGEST NUMBER
 *
 * Question
 * Arrange nonnegative integers to form the largest concatenated number.
 *
 * Example
 * [3,30,34,5,9] -> "9534330".
 *
 * Constraints
 * 1 <= n <= 100; each value is 0..10^9.
 *
 * Approach used by edSlash
 * 1. Sort strings by whether xy is larger than yx, then concatenate; collapse all-zero output.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Comparator visual for [3,30,34,5,9]:
 *     compare pairs by concatenation: 9+5 is larger than 5+9
 *     sorted order becomes [9,5,34,3,30]
 *     concatenate values -> 9534330
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P32_LargestNumber {
    public static String largestNumber(int[] nums) {
        String[] s = new String[nums.length];
        for (int i = 0; i < nums.length; i++) s[i] = "" + nums[i];
        Arrays.sort(s, (x, y) -> (y + x).compareTo(x + y));
        String r = String.join("", s);
        return r.charAt(0) == '0' ? "0" : r;
    }

    public static void main(String[] args) {
        System.out.println(largestNumber(new int[]{3, 30, 34, 5, 9}));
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

## 29. Maximum Count Positive And Negative

**Class:** `P33_MaximumCountPositiveAndNegative`
**Source:** [`P33_MaximumCountPositiveAndNegative.java`](P33_MaximumCountPositiveAndNegative.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P33: MAXIMUM COUNT POSITIVE AND NEGATIVE

Question
Return the larger count of positive and negative values, ignoring zero.

Example
[-2,-1,-1,1,2,3] -> 3.

Constraints
1 <= n <= 2000; values are sorted and fit 32-bit integers.

Approach used by edSlash
1. Count signs and return their maximum.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Count visual for [-2,-1,-1,1,2,3]:
    negative values = 3, positive values = 3
    maximum(negative count, positive count) = maximum(3,3) = 3

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Count visual for [-2,-1,-1,1,2,3]:
    negative values = 3, positive values = 3
    maximum(negative count, positive count) = maximum(3,3) = 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P33_MaximumCountPositiveAndNegative.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P33: MAXIMUM COUNT POSITIVE AND NEGATIVE
 *
 * Question
 * Return the larger count of positive and negative values, ignoring zero.
 *
 * Example
 * [-2,-1,-1,1,2,3] -> 3.
 *
 * Constraints
 * 1 <= n <= 2000; values are sorted and fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Count signs and return their maximum.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Count visual for [-2,-1,-1,1,2,3]:
 *     negative values = 3, positive values = 3
 *     maximum(negative count, positive count) = maximum(3,3) = 3
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P33_MaximumCountPositiveAndNegative {
    public static int maximumCount(int[] nums) {
        int p = 0, n = 0;
        for (int x : nums) {
            if (x > 0) p++;
            if (x < 0) n++;
        }
        return Math.max(p, n);
    }

    public static void main(String[] args) {
        System.out.println(maximumCount(new int[]{-2, -1, -1, 1, 2, 3}));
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

## 30. Plus One

**Class:** `P34_PlusOne`
**Source:** [`P34_PlusOne.java`](P34_PlusOne.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P34: PLUS ONE

Question
Add one to a nonnegative integer represented by digits.

Example
[1,2,9] -> [1,3,0].

Constraints
1 <= digits.length <= 100; digits are 0..9 and no leading zero except zero.

Approach used by edSlash
1. Process from right to left; stop when a digit does not overflow, otherwise create a leading 1.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Right-to-left carry visual for [1,2,9]:
    9 + 1 = 10 -> write 0, carry 1
    2 + 1 = 3  -> write 3, carry 0
    1 remains unchanged
    result: [1,3,0]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Right-to-left carry visual for [1,2,9]:
    9 + 1 = 10 -> write 0, carry 1
    2 + 1 = 3  -> write 3, carry 0
    1 remains unchanged
    result: [1,3,0]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P34_PlusOne.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P34: PLUS ONE
 *
 * Question
 * Add one to a nonnegative integer represented by digits.
 *
 * Example
 * [1,2,9] -> [1,3,0].
 *
 * Constraints
 * 1 <= digits.length <= 100; digits are 0..9 and no leading zero except zero.
 *
 * Approach used by edSlash
 * 1. Process from right to left; stop when a digit does not overflow, otherwise create a leading 1.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Right-to-left carry visual for [1,2,9]:
 *     9 + 1 = 10 -> write 0, carry 1
 *     2 + 1 = 3  -> write 3, carry 0
 *     1 remains unchanged
 *     result: [1,3,0]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P34_PlusOne {
    public static int[] plusOne(int[] nums) {
        for (int i = nums.length - 1; i >= 0; i--) if (nums[i]++ < 9) return nums;
        int[] r = new int[nums.length + 1];
        r[0] = 1;
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(plusOne(new int[]{1, 2, 9})));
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

## 31. Kth Largest Element

**Class:** `P35_KthLargestElement`
**Source:** [`P35_KthLargestElement.java`](P35_KthLargestElement.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P35: KTH LARGEST ELEMENT

Question
Return the kth largest element in an unsorted array.

Example
[3,2,1,5,6,4], k=2 -> 5.

Constraints
1 <= k <= n <= 10^5; values fit 32-bit integers.

Approach used by edSlash
1. Sort ascending and select index n-k.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Sorted-order visual for [3,2,1,5,6,4], k = 2:
    sort values -> [1,2,3,4,5,6]
    the 2nd largest value is at index length-k = 4
    return sorted[4] = 5

Complexity
O(n log n) time and O(n) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Sorted-order visual for [3,2,1,5,6,4], k = 2:
    sort values -> [1,2,3,4,5,6]
    the 2nd largest value is at index length-k = 4
    return sorted[4] = 5
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P35_KthLargestElement.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P35: KTH LARGEST ELEMENT
 *
 * Question
 * Return the kth largest element in an unsorted array.
 *
 * Example
 * [3,2,1,5,6,4], k=2 -> 5.
 *
 * Constraints
 * 1 <= k <= n <= 10^5; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Sort ascending and select index n-k.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Sorted-order visual for [3,2,1,5,6,4], k = 2:
 *     sort values -> [1,2,3,4,5,6]
 *     the 2nd largest value is at index length-k = 4
 *     return sorted[4] = 5
 *
 * Complexity
 * O(n log n) time and O(n) auxiliary space.
 */
public class P35_KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
    }

    public static void main(String[] args) {
        System.out.println(findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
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

## 32. Top K Frequent Elements

**Class:** `P36_TopKFrequentElements`
**Source:** [`P36_TopKFrequentElements.java`](P36_TopKFrequentElements.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P36: TOP K FREQUENT ELEMENTS

Question
Return the k values with highest frequencies.

Example
[1,1,1,2,2,3], k=2 -> [1,2].

Constraints
1 <= n <= 10^5; answer is unique; values fit 32-bit integers.

Approach used by edSlash
1. Count with a map, sort distinct keys by descending frequency, and take k.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Frequency visual for [1,1,1,2,2,3], k = 2:
    frequencies: 1 -> 3, 2 -> 2, 3 -> 1
    sort values by frequency descending -> [1,2,3]
    take the first 2 values -> [1,2]

Complexity
O(n log n) time and O(n) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Frequency visual for [1,1,1,2,2,3], k = 2:
    frequencies: 1 -> 3, 2 -> 2, 3 -> 1
    sort values by frequency descending -> [1,2,3]
    take the first 2 values -> [1,2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P36_TopKFrequentElements.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P36: TOP K FREQUENT ELEMENTS
 *
 * Question
 * Return the k values with highest frequencies.
 *
 * Example
 * [1,1,1,2,2,3], k=2 -> [1,2].
 *
 * Constraints
 * 1 <= n <= 10^5; answer is unique; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Count with a map, sort distinct keys by descending frequency, and take k.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Frequency visual for [1,1,1,2,2,3], k = 2:
 *     frequencies: 1 -> 3, 2 -> 2, 3 -> 1
 *     sort values by frequency descending -> [1,2,3]
 *     take the first 2 values -> [1,2]
 *
 * Complexity
 * O(n log n) time and O(n) auxiliary space.
 */
public class P36_TopKFrequentElements {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int x : nums) m.put(x, m.getOrDefault(x, 0) + 1);
        List<Integer> l = new ArrayList<>(m.keySet());
        l.sort((x, y) -> m.get(y) - m.get(x));
        return l.subList(0, k).stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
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

## 33. Min Stack

**Class:** `P37_MinStack`
**Source:** [`P37_MinStack.java`](P37_MinStack.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P37: MIN STACK

Question
Design a stack supporting push, pop, top, and minimum in constant time.

Example
push(2), push(1), getMin() -> 1.

Constraints
Operations <= 3*10^4; values fit 32-bit integers.

Approach used by edSlash
1. Keep a parallel stack whose top is the minimum for every depth.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  MinStack state visual:
    push(2): values = [2], minimums = [2]
    push(1): values = [2,1], minimums = [2,1]
    getMin() reads the top of minimums -> 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  MinStack state visual:
    push(2): values = [2], minimums = [2]
    push(1): values = [2,1], minimums = [2,1]
    getMin() reads the top of minimums -> 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P37_MinStack.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P37: MIN STACK
 *
 * Question
 * Design a stack supporting push, pop, top, and minimum in constant time.
 *
 * Example
 * push(2), push(1), getMin() -> 1.
 *
 * Constraints
 * Operations <= 3*10^4; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Keep a parallel stack whose top is the minimum for every depth.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   MinStack state visual:
 *     push(2): values = [2], minimums = [2]
 *     push(1): values = [2,1], minimums = [2,1]
 *     getMin() reads the top of minimums -> 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P37_MinStack {
    private final Deque<Integer> s = new ArrayDeque<>(), mins = new ArrayDeque<>();

    public void push(int x) {
        s.push(x);
        mins.push(mins.isEmpty() ? x : Math.min(x, mins.peek()));
    }

    public void pop() {
        s.pop();
        mins.pop();
    }

    public int top() {
        return s.peek();
    }

    public int getMin() {
        return mins.peek();
    }

    public static void main(String[] args) {
        P37_MinStack x = new P37_MinStack();
        x.push(2);
        x.push(1);
        System.out.println(x.getMin());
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

## 34. Implement Stack Using Queues

**Class:** `P38_ImplementStackUsingQueues`
**Source:** [`P38_ImplementStackUsingQueues.java`](P38_ImplementStackUsingQueues.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P38: IMPLEMENT STACK USING QUEUES

Question
Implement LIFO stack operations using queues.

Example
push(1), push(2), pop() -> 2.

Constraints
At most 100 operations; standard queue operations only.

Approach used by edSlash
1. After enqueue, rotate existing elements behind the new element so the front is the stack top.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Stack-using-queue visual:
    push(1) -> queue [1]
    push(2) -> add 2, then rotate old values -> queue [2,1]
    pop() removes the front value -> 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Stack-using-queue visual:
    push(1) -> queue [1]
    push(2) -> add 2, then rotate old values -> queue [2,1]
    pop() removes the front value -> 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P38_ImplementStackUsingQueues.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P38: IMPLEMENT STACK USING QUEUES
 *
 * Question
 * Implement LIFO stack operations using queues.
 *
 * Example
 * push(1), push(2), pop() -> 2.
 *
 * Constraints
 * At most 100 operations; standard queue operations only.
 *
 * Approach used by edSlash
 * 1. After enqueue, rotate existing elements behind the new element so the front is the stack top.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Stack-using-queue visual:
 *     push(1) -> queue [1]
 *     push(2) -> add 2, then rotate old values -> queue [2,1]
 *     pop() removes the front value -> 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P38_ImplementStackUsingQueues {
    private final Queue<Integer> q = new ArrayDeque<>();

    public void push(int x) {
        q.add(x);
        for (int i = 1; i < q.size(); i++) q.add(q.remove());
    }

    public int pop() {
        return q.remove();
    }

    public int top() {
        return q.element();
    }

    public boolean empty() {
        return q.isEmpty();
    }

    public static void main(String[] args) {
        P38_ImplementStackUsingQueues x = new P38_ImplementStackUsingQueues();
        x.push(1);
        x.push(2);
        System.out.println(x.pop());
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

## 35. Implement Queue Using Stacks

**Class:** `P39_ImplementQueueUsingStacks`
**Source:** [`P39_ImplementQueueUsingStacks.java`](P39_ImplementQueueUsingStacks.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P39: IMPLEMENT QUEUE USING STACKS

Question
Implement FIFO queue operations using two stacks.

Example
push(1), push(2), peek() -> 1.

Constraints
At most 100 operations; standard stack operations only.

Approach used by edSlash
1. Push into input; lazily transfer to output when output is empty, reversing twice into FIFO order.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Queue-using-stacks visual:
    push(1), push(2) -> input stack [1,2]
    move values to output stack -> output top is 1
    peek() reads 1 without removing it

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Queue-using-stacks visual:
    push(1), push(2) -> input stack [1,2]
    move values to output stack -> output top is 1
    peek() reads 1 without removing it
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P39_ImplementQueueUsingStacks.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P39: IMPLEMENT QUEUE USING STACKS
 *
 * Question
 * Implement FIFO queue operations using two stacks.
 *
 * Example
 * push(1), push(2), peek() -> 1.
 *
 * Constraints
 * At most 100 operations; standard stack operations only.
 *
 * Approach used by edSlash
 * 1. Push into input; lazily transfer to output when output is empty, reversing twice into FIFO order.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Queue-using-stacks visual:
 *     push(1), push(2) -> input stack [1,2]
 *     move values to output stack -> output top is 1
 *     peek() reads 1 without removing it
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P39_ImplementQueueUsingStacks {
    private final Deque<Integer> in = new ArrayDeque<>(), out = new ArrayDeque<>();

    public void push(int x) {
        in.push(x);
    }

    private void move() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
    }

    public int pop() {
        move();
        return out.pop();
    }

    public int peek() {
        move();
        return out.peek();
    }

    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }

    public static void main(String[] args) {
        P39_ImplementQueueUsingStacks x = new P39_ImplementQueueUsingStacks();
        x.push(1);
        x.push(2);
        System.out.println(x.peek());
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

## 36. Next Greater Element I

**Class:** `P40_NextGreaterElementI`
**Source:** [`P40_NextGreaterElementI.java`](P40_NextGreaterElementI.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P40: NEXT GREATER ELEMENT I

Question
For each query value, find its first greater value to the right in nums2.

Example
nums1=[4,1,2], nums2=[1,3,4,2] -> [-1,3,-1].

Constraints
nums2 values are distinct; nums1 is a subset.

Approach used by edSlash
1. A decreasing monotonic stack resolves values when a larger value arrives, then map queries.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Next-greater mapping for nums2 = [1,3,4,2]:
    read 1, then 3 resolves 1 -> next greater is 3
    read 4 resolves 3 -> next greater is 4
    4 and 2 have no greater value to their right -> -1
    nums1 [4,1,2] maps to [-1,3,-1]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Next-greater mapping for nums2 = [1,3,4,2]:
    read 1, then 3 resolves 1 -> next greater is 3
    read 4 resolves 3 -> next greater is 4
    4 and 2 have no greater value to their right -> -1
    nums1 [4,1,2] maps to [-1,3,-1]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P40_NextGreaterElementI.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P40: NEXT GREATER ELEMENT I
 *
 * Question
 * For each query value, find its first greater value to the right in nums2.
 *
 * Example
 * nums1=[4,1,2], nums2=[1,3,4,2] -> [-1,3,-1].
 *
 * Constraints
 * nums2 values are distinct; nums1 is a subset.
 *
 * Approach used by edSlash
 * 1. A decreasing monotonic stack resolves values when a larger value arrives, then map queries.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Next-greater mapping for nums2 = [1,3,4,2]:
 *     read 1, then 3 resolves 1 -> next greater is 3
 *     read 4 resolves 3 -> next greater is 4
 *     4 and 2 have no greater value to their right -> -1
 *     nums1 [4,1,2] maps to [-1,3,-1]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P40_NextGreaterElementI {
    public static int[] nextGreaterElement(int[] findNums, int[] nums) {
        Map<Integer, Integer> m = new HashMap<>();
        Deque<Integer> s = new ArrayDeque<>();
        for (int x : nums) {
            while (!s.isEmpty() && s.peek() < x) m.put(s.pop(), x);
            s.push(x);
        }
        int[] r = new int[findNums.length];
        for (int i = 0; i < findNums.length; i++) r[i] = m.getOrDefault(findNums[i], -1);
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreaterElement(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2})));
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

## 37. Next Greater Element I I

**Class:** `P41_NextGreaterElementII`
**Source:** [`P41_NextGreaterElementII.java`](P41_NextGreaterElementII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P41: NEXT GREATER ELEMENT II

Question
Find circular next-greater values for every array element.

Example
[1,2,1] -> [2,-1,2].

Constraints
1 <= n <= 10^4; values fit 32-bit integers.

Approach used by edSlash
1. Scan indices twice; stack stores unresolved indices from the first pass.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Circular next-greater visual for [1,2,1]:
    scan indices twice: [0,1,2,0,1,2]
    1 at index 0 sees 2 -> answer 2
    2 has no greater value -> -1
    1 at index 2 wraps around and sees 2 -> answer 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Circular next-greater visual for [1,2,1]:
    scan indices twice: [0,1,2,0,1,2]
    1 at index 0 sees 2 -> answer 2
    2 has no greater value -> -1
    1 at index 2 wraps around and sees 2 -> answer 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P41_NextGreaterElementII.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P41: NEXT GREATER ELEMENT II
 *
 * Question
 * Find circular next-greater values for every array element.
 *
 * Example
 * [1,2,1] -> [2,-1,2].
 *
 * Constraints
 * 1 <= n <= 10^4; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Scan indices twice; stack stores unresolved indices from the first pass.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Circular next-greater visual for [1,2,1]:
 *     scan indices twice: [0,1,2,0,1,2]
 *     1 at index 0 sees 2 -> answer 2
 *     2 has no greater value -> -1
 *     1 at index 2 wraps around and sees 2 -> answer 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P41_NextGreaterElementII {
    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] r = new int[n];
        Arrays.fill(r, -1);
        Deque<Integer> s = new ArrayDeque<>();
        for (int i = 0; i < 2 * n; i++) {
            while (!s.isEmpty() && nums[s.peek()] < nums[i % n]) r[s.pop()] = nums[i % n];
            if (i < n) s.push(i);
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreaterElements(new int[]{1, 2, 1})));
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

## 38. Daily Temperatures

**Class:** `P42_DailyTemperatures`
**Source:** [`P42_DailyTemperatures.java`](P42_DailyTemperatures.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P42: DAILY TEMPERATURES

Question
For each day, return days until a warmer temperature.

Example
[73,74,75,71,69,72,76,73] -> [1,1,4,2,1,1,0,0].

Constraints
1 <= n <= 10^5; temperatures are 30..100.

Approach used by edSlash
1. Maintain decreasing temperatures' indices; a warmer day pops and resolves them.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Temperature stack visual for [73,74,75,71,69,72,76,73]:
    74 resolves 73 -> 1 day
    75 resolves 74 -> 1 day
    72 resolves 71 and 69 -> 2 and 1 days
    76 resolves all remaining lower temperatures; result = [1,1,4,2,1,1,0,0]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Temperature stack visual for [73,74,75,71,69,72,76,73]:
    74 resolves 73 -> 1 day
    75 resolves 74 -> 1 day
    72 resolves 71 and 69 -> 2 and 1 days
    76 resolves all remaining lower temperatures; result = [1,1,4,2,1,1,0,0]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P42_DailyTemperatures.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P42: DAILY TEMPERATURES
 *
 * Question
 * For each day, return days until a warmer temperature.
 *
 * Example
 * [73,74,75,71,69,72,76,73] -> [1,1,4,2,1,1,0,0].
 *
 * Constraints
 * 1 <= n <= 10^5; temperatures are 30..100.
 *
 * Approach used by edSlash
 * 1. Maintain decreasing temperatures' indices; a warmer day pops and resolves them.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Temperature stack visual for [73,74,75,71,69,72,76,73]:
 *     74 resolves 73 -> 1 day
 *     75 resolves 74 -> 1 day
 *     72 resolves 71 and 69 -> 2 and 1 days
 *     76 resolves all remaining lower temperatures; result = [1,1,4,2,1,1,0,0]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P42_DailyTemperatures {
    public static int[] dailyTemperatures(int[] nums) {
        int[] r = new int[nums.length];
        Deque<Integer> s = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!s.isEmpty() && nums[i] > nums[s.peek()]) {
                int j = s.pop();
                r[j] = i - j;
            }
            s.push(i);
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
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

## 39. Largest Rectangle In Histogram

**Class:** `P43_LargestRectangleInHistogram`
**Source:** [`P43_LargestRectangleInHistogram.java`](P43_LargestRectangleInHistogram.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P43: LARGEST RECTANGLE IN HISTOGRAM

Question
Find the largest rectangle area under adjacent histogram bars.

Example
[2,1,5,6,2,3] -> 10.

Constraints
1 <= n <= 10^5; heights are non-negative.

Approach used by edSlash
1. A monotonic increasing stack identifies each bar's maximal left/right span when it is popped.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Histogram visual for [2,1,5,6,2,3]:
    increasing bars 5 and 6 are kept on the stack
    bar 2 closes height 6 with width 1 and height 5 with width 2
    largest rectangle is height 5 * width 2 = 10

Complexity
O(n log n) time and O(n) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Histogram visual for [2,1,5,6,2,3]:
    increasing bars 5 and 6 are kept on the stack
    bar 2 closes height 6 with width 1 and height 5 with width 2
    largest rectangle is height 5 * width 2 = 10
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P43_LargestRectangleInHistogram.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P43: LARGEST RECTANGLE IN HISTOGRAM
 *
 * Question
 * Find the largest rectangle area under adjacent histogram bars.
 *
 * Example
 * [2,1,5,6,2,3] -> 10.
 *
 * Constraints
 * 1 <= n <= 10^5; heights are non-negative.
 *
 * Approach used by edSlash
 * 1. A monotonic increasing stack identifies each bar's maximal left/right span when it is popped.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Histogram visual for [2,1,5,6,2,3]:
 *     increasing bars 5 and 6 are kept on the stack
 *     bar 2 closes height 6 with width 1 and height 5 with width 2
 *     largest rectangle is height 5 * width 2 = 10
 *
 * Complexity
 * O(n log n) time and O(n) auxiliary space.
 */
public class P43_LargestRectangleInHistogram {
    public static int largestRectangleArea(int[] nums) {
        Deque<Integer> s = new ArrayDeque<>();
        int ans = 0;
        for (int i = 0; i <= nums.length; i++) {
            int h = i == nums.length ? 0 : nums[i];
            while (!s.isEmpty() && h < nums[s.peek()]) {
                int ht = nums[s.pop()], w = s.isEmpty() ? i : i - s.peek() - 1;
                ans = Math.max(ans, ht * w);
            }
            s.push(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}));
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

## 40. Boats To Save People

**Class:** `P44_BoatsToSavePeople`
**Source:** [`P44_BoatsToSavePeople.java`](P44_BoatsToSavePeople.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P44: BOATS TO SAVE PEOPLE

Question
Use boats carrying at most two people to minimize boat count.

Example
[3,2,2,1], limit=3 -> 3.

Constraints
1 <= n <= 5*10^4; each weight <= limit.

Approach used by edSlash
1. Sort weights; pair lightest with heaviest when they fit, otherwise send heaviest alone.
2. Scan the input while keeping the smallest amount of state needed to make the next decision.
3. Update the result immediately when the current value proves a better answer or completes a valid condition.

Dry run
  Boat-pairing visual for [3,2,2,1], limit = 3:
    sort -> [1,2,2,3]
    pair 1+2 -> boat 1; pair 2 alone -> boat 2; pair 3 alone -> boat 3
    total boats = 3

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Boat-pairing visual for [3,2,2,1], limit = 3:
    sort -> [1,2,2,3]
    pair 1+2 -> boat 1; pair 2 alone -> boat 2; pair 3 alone -> boat 3
    total boats = 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P44_BoatsToSavePeople.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P44: BOATS TO SAVE PEOPLE
 *
 * Question
 * Use boats carrying at most two people to minimize boat count.
 *
 * Example
 * [3,2,2,1], limit=3 -> 3.
 *
 * Constraints
 * 1 <= n <= 5*10^4; each weight <= limit.
 *
 * Approach used by edSlash
 * 1. Sort weights; pair lightest with heaviest when they fit, otherwise send heaviest alone.
 * 2. Scan the input while keeping the smallest amount of state needed to make the next decision.
 * 3. Update the result immediately when the current value proves a better answer or completes a valid condition.
 *
 * Dry run
 *   Boat-pairing visual for [3,2,2,1], limit = 3:
 *     sort -> [1,2,2,3]
 *     pair 1+2 -> boat 1; pair 2 alone -> boat 2; pair 3 alone -> boat 3
 *     total boats = 3
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P44_BoatsToSavePeople {
    public static int numRescueBoats(int[] nums, int lim) {
        Arrays.sort(nums);
        int l = 0, r = nums.length - 1, c = 0;
        while (l <= r) {
            if (nums[l] + nums[r] <= lim) l++;
            r--;
            c++;
        }
        return c;
    }

    public static void main(String[] args) {
        System.out.println(numRescueBoats(new int[]{3, 2, 2, 1}, 3));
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

## 41. Length Of Last Word

**Class:** `P45_LengthOfLastWord`
**Source:** [`P45_LengthOfLastWord.java`](P45_LengthOfLastWord.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P45: LENGTH OF LAST WORD

Question
Return the length of the final word in a space-separated string.

Example
"Hello World" -> 5.

Constraints
1 <= s.length <= 10^4; words contain letters and spaces.

Approach used by edSlash
1. Trim trailing spaces, split words, and measure the final token.
2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
3. Update the state in the same order as the recurrence so each iteration represents one more input position.

Dry run
  Right-to-left word visual for "Hello World":
    skip trailing spaces, then count letters in World -> 5
    stop at the space before World
    return 5

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Hello World"

index :  0  1  2  3  4  5  6  7  8  9 10
value : H e l l o _ W o r l d

Right-to-left scan:
  index 10: d -> count = 1
  index  9: l -> count = 2
  index  8: r -> count = 3
  index  7: o -> count = 4
  index  6: W -> count = 5
  index  5: _ -> stop at separator
  result: 5
```

#### Actual state trace from the source

```text
Dry run
  Right-to-left word visual for "Hello World":
    skip trailing spaces, then count letters in World -> 5
    stop at the space before World
    return 5
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P45_LengthOfLastWord.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P45: LENGTH OF LAST WORD
 *
 * Question
 * Return the length of the final word in a space-separated string.
 *
 * Example
 * "Hello World" -> 5.
 *
 * Constraints
 * 1 <= s.length <= 10^4; words contain letters and spaces.
 *
 * Approach used by edSlash
 * 1. Trim trailing spaces, split words, and measure the final token.
 * 2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
 * 3. Update the state in the same order as the recurrence so each iteration represents one more input position.
 *
 * Dry run
 *   Right-to-left word visual for "Hello World":
 *     skip trailing spaces, then count letters in World -> 5
 *     stop at the space before World
 *     return 5
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P45_LengthOfLastWord {
    public static int lengthOfLastWord(String s) {
        String[] p = s.trim().split("\s+");
        return p[p.length - 1].length();
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLastWord("Hello World"));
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

## 42. Remove Duplicate Letters

**Class:** `P46_RemoveDuplicateLetters`
**Source:** [`P46_RemoveDuplicateLetters.java`](P46_RemoveDuplicateLetters.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P46: REMOVE DUPLICATE LETTERS

Question
Remove repeated letters for the lexicographically smallest subsequence containing each letter once.

Example
"cbacdcbc" -> "acdb".

Constraints
1 <= s.length <= 10^4; lowercase English letters.

Approach used by edSlash
1. Use remaining counts and a monotonic stack; pop a larger letter only if it appears later.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Monotonic-stack visual for "cbacdcbc":
    remove c when a smaller unused a appears -> keep a
    continue with b, c, d; repeated c is skipped
    final stack order is "acdb"

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "cbacdcbc"

index : 0 1 2 3 4 5 6 7
value : c b a c d c b c
```

#### Actual state trace from the source

```text
Dry run
  Monotonic-stack visual for "cbacdcbc":
    remove c when a smaller unused a appears -> keep a
    continue with b, c, d; repeated c is skipped
    final stack order is "acdb"
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P46_RemoveDuplicateLetters.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P46: REMOVE DUPLICATE LETTERS
 *
 * Question
 * Remove repeated letters for the lexicographically smallest subsequence containing each letter once.
 *
 * Example
 * "cbacdcbc" -> "acdb".
 *
 * Constraints
 * 1 <= s.length <= 10^4; lowercase English letters.
 *
 * Approach used by edSlash
 * 1. Use remaining counts and a monotonic stack; pop a larger letter only if it appears later.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Monotonic-stack visual for "cbacdcbc":
 *     remove c when a smaller unused a appears -> keep a
 *     continue with b, c, d; repeated c is skipped
 *     final stack order is "acdb"
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P46_RemoveDuplicateLetters {
    public static String removeDuplicateLetters(String s) {
        int[] f = new int[26];
        for (char c : s.toCharArray()) f[c - 'a']++;
        boolean[] u = new boolean[26];
        Deque<Character> q = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            int i = c - 'a';
            f[i]--;
            if (u[i]) continue;
            while (!q.isEmpty() && q.peek() > c && f[q.peek() - 'a'] > 0) u[q.pop() - 'a'] = false;
            q.push(c);
            u[i] = true;
        }
        StringBuilder b = new StringBuilder();
        for (char c : q) b.append(c);
        return b.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicateLetters("cbacdcbc"));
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

## 43. Reverse Words In A String

**Class:** `P47_ReverseWordsInAString`
**Source:** [`P47_ReverseWordsInAString.java`](P47_ReverseWordsInAString.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P47: REVERSE WORDS IN A STRING

Question
Reverse word order while removing extra spaces.

Example
"the sky is blue" -> "blue is sky the".

Constraints
1 <= s.length <= 10^4; words are non-empty.

Approach used by edSlash
1. Split on whitespace, reverse the word list, and join with single spaces.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Word-order visual for "the sky is blue":
    read words from right to left: blue, is, sky, the
    join them with one space
    result: "blue is sky the"

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "the sky is blue"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14
value : t h e _ s k y _ i s _ b l u e

Right-to-left scan:
  index 14: e -> count = 1
  index 13: u -> count = 2
  index 12: l -> count = 3
  index 11: b -> count = 4
  index 10: _ -> stop at separator
  result: 4
```

#### Actual state trace from the source

```text
Dry run
  Word-order visual for "the sky is blue":
    read words from right to left: blue, is, sky, the
    join them with one space
    result: "blue is sky the"
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P47_ReverseWordsInAString.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P47: REVERSE WORDS IN A STRING
 *
 * Question
 * Reverse word order while removing extra spaces.
 *
 * Example
 * "the sky is blue" -> "blue is sky the".
 *
 * Constraints
 * 1 <= s.length <= 10^4; words are non-empty.
 *
 * Approach used by edSlash
 * 1. Split on whitespace, reverse the word list, and join with single spaces.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Word-order visual for "the sky is blue":
 *     read words from right to left: blue, is, sky, the
 *     join them with one space
 *     result: "blue is sky the"
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P47_ReverseWordsInAString {
    public static String reverseWords(String s) {
        String[] p = s.trim().split("\s+");
        Collections.reverse(Arrays.asList(p));
        return String.join(" ", p);
    }

    public static void main(String[] args) {
        System.out.println(reverseWords("the sky is blue"));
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

## 44. First Unique Character In A String

**Class:** `P48_FirstUniqueCharacterInAString`
**Source:** [`P48_FirstUniqueCharacterInAString.java`](P48_FirstUniqueCharacterInAString.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P48: FIRST UNIQUE CHARACTER IN A STRING

Question
Return the first index whose character occurs exactly once.

Example
"leetcode" -> 0.

Constraints
1 <= s.length <= 10^5; lowercase English letters.

Approach used by edSlash
1. Count all letters, then scan left-to-right for the first count of one.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Frequency visual for "leetcode":
    count each character; l, e, t, c, o, d occur once and e occurs twice
    scan from left: l is the first character with count 1
    return index 0

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "leetcode"

index : 0 1 2 3 4 5 6 7
value : l e e t c o d e
```

#### Actual state trace from the source

```text
Dry run
  Frequency visual for "leetcode":
    count each character; l, e, t, c, o, d occur once and e occurs twice
    scan from left: l is the first character with count 1
    return index 0
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P48_FirstUniqueCharacterInAString.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P48: FIRST UNIQUE CHARACTER IN A STRING
 *
 * Question
 * Return the first index whose character occurs exactly once.
 *
 * Example
 * "leetcode" -> 0.
 *
 * Constraints
 * 1 <= s.length <= 10^5; lowercase English letters.
 *
 * Approach used by edSlash
 * 1. Count all letters, then scan left-to-right for the first count of one.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Frequency visual for "leetcode":
 *     count each character; l, e, t, c, o, d occur once and e occurs twice
 *     scan from left: l is the first character with count 1
 *     return index 0
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P48_FirstUniqueCharacterInAString {
    public static int firstUniqChar(String s) {
        int[] f = new int[26];
        for (char c : s.toCharArray()) f[c - 'a']++;
        for (int i = 0; i < s.length(); i++) if (f[s.charAt(i) - 'a'] == 1) return i;
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode"));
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

## 45. Decode String

**Class:** `P49_DecodeString`
**Source:** [`P49_DecodeString.java`](P49_DecodeString.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P49: DECODE STRING

Question
Decode nested repetition syntax k[encoded].

Example
"3[a2[c]]" -> "accaccacc".

Constraints
1 <= s.length <= 30^4; digits, letters, brackets; encoded output <= 10^5.

Approach used by edSlash
1. Use stacks for repeat counts and previous strings when entering brackets.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Nested-stack visual for "3[a2[c]]":
    read 3 -> repeat count 3; read a -> current text "a"
    read 2 -> nested count; read c -> nested text "c"
    close inner bracket -> "acc"; close outer bracket -> "accaccacc"

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "accaccacc"

index : 0 1 2 3 4 5 6 7 8
value : a c c a c c a c c
```

#### Actual state trace from the source

```text
Dry run
  Nested-stack visual for "3[a2[c]]":
    read 3 -> repeat count 3; read a -> current text "a"
    read 2 -> nested count; read c -> nested text "c"
    close inner bracket -> "acc"; close outer bracket -> "accaccacc"
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P49_DecodeString.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P49: DECODE STRING
 *
 * Question
 * Decode nested repetition syntax k[encoded].
 *
 * Example
 * "3[a2[c]]" -> "accaccacc".
 *
 * Constraints
 * 1 <= s.length <= 30^4; digits, letters, brackets; encoded output <= 10^5.
 *
 * Approach used by edSlash
 * 1. Use stacks for repeat counts and previous strings when entering brackets.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Nested-stack visual for "3[a2[c]]":
 *     read 3 -> repeat count 3; read a -> current text "a"
 *     read 2 -> nested count; read c -> nested text "c"
 *     close inner bracket -> "acc"; close outer bracket -> "accaccacc"
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P49_DecodeString {
    public static String decodeString(String s) {
        Deque<Integer> ns = new ArrayDeque<>();
        Deque<String> ss = new ArrayDeque<>();
        String cur = "";
        int n = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) n = n * 10 + c - '0';
            else if (c == '[') {
                ns.push(n);
                ss.push(cur);
                n = 0;
                cur = "";
            } else if (c == ']') {
                String x = cur;
                cur = ss.pop();
                cur += x.repeat(ns.pop());
            } else cur += c;
        }
        return cur;
    }

    public static void main(String[] args) {
        System.out.println(decodeString("3[a2[c]]"));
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

## 46. Redistribute Characters To Make All Strings Equal

**Class:** `P50_RedistributeCharactersToMakeAllStringsEqual`
**Source:** [`P50_RedistributeCharactersToMakeAllStringsEqual.java`](P50_RedistributeCharactersToMakeAllStringsEqual.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P50: REDISTRIBUTE CHARACTERS TO MAKE ALL STRINGS EQUAL

Question
Determine whether characters can be rearranged so all words become identical.

Example
["abc","aabc","bc"] -> true.

Constraints
1 <= words.length <= 100; lowercase letters.

Approach used by edSlash
1. Total frequency of every character must be divisible by the number of words.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Character-count visual for ["abc","aabc","bc"]:
    total counts: a=3, b=3, c=3
    there are 3 strings, and each count is divisible by 3
    every character can be evenly redistributed -> true

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "abc"

index : 0 1 2
value : a b c
```

#### Actual state trace from the source

```text
Dry run
  Character-count visual for ["abc","aabc","bc"]:
    total counts: a=3, b=3, c=3
    there are 3 strings, and each count is divisible by 3
    every character can be evenly redistributed -> true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P50_RedistributeCharactersToMakeAllStringsEqual.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P50: REDISTRIBUTE CHARACTERS TO MAKE ALL STRINGS EQUAL
 *
 * Question
 * Determine whether characters can be rearranged so all words become identical.
 *
 * Example
 * ["abc","aabc","bc"] -> true.
 *
 * Constraints
 * 1 <= words.length <= 100; lowercase letters.
 *
 * Approach used by edSlash
 * 1. Total frequency of every character must be divisible by the number of words.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Character-count visual for ["abc","aabc","bc"]:
 *     total counts: a=3, b=3, c=3
 *     there are 3 strings, and each count is divisible by 3
 *     every character can be evenly redistributed -> true
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P50_RedistributeCharactersToMakeAllStringsEqual {
    public static boolean makeEqual(String[] words) {
        int[] f = new int[26];
        for (String s : words) for (char c : s.toCharArray()) f[c - 'a']++;
        for (int x : f) if (x % words.length != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(makeEqual(new String[]{"abc", "aabc", "bc"}));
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

## 47. Consecutive Characters

**Class:** `P51_ConsecutiveCharacters`
**Source:** [`P51_ConsecutiveCharacters.java`](P51_ConsecutiveCharacters.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P51: CONSECUTIVE CHARACTERS

Question
Return the maximum run length of one repeated character.

Example
"abbcccddddeeeeedcba" -> 5.

Constraints
1 <= s.length <= 500; lowercase letters.

Approach used by edSlash
1. Track current run when the character matches the previous one and update the maximum.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Run-length visual for "abbcccddddeeeeedcba":
    runs have lengths 1,2,3,4,5,1,1,1,1,1
    the longest run is "eeeee" with length 5
    return 5

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "abbcccddddeeeeedcba"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18
value : a b b c c c d d d d e e e e e d c b a
```

#### Actual state trace from the source

```text
Dry run
  Run-length visual for "abbcccddddeeeeedcba":
    runs have lengths 1,2,3,4,5,1,1,1,1,1
    the longest run is "eeeee" with length 5
    return 5
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P51_ConsecutiveCharacters.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P51: CONSECUTIVE CHARACTERS
 *
 * Question
 * Return the maximum run length of one repeated character.
 *
 * Example
 * "abbcccddddeeeeedcba" -> 5.
 *
 * Constraints
 * 1 <= s.length <= 500; lowercase letters.
 *
 * Approach used by edSlash
 * 1. Track current run when the character matches the previous one and update the maximum.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Run-length visual for "abbcccddddeeeeedcba":
 *     runs have lengths 1,2,3,4,5,1,1,1,1,1
 *     the longest run is "eeeee" with length 5
 *     return 5
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P51_ConsecutiveCharacters {
    public static int maxPower(String s) {
        int ans = 0, c = 0;
        char p = 0;
        for (char x : s.toCharArray()) {
            c = x == p ? c + 1 : 1;
            p = x;
            ans = Math.max(ans, c);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(maxPower("abbcccddddeeeeedcba"));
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

## 48. Minimum Add To Make Parentheses Valid

**Class:** `P52_MinimumAddToMakeParenthesesValid`
**Source:** [`P52_MinimumAddToMakeParenthesesValid.java`](P52_MinimumAddToMakeParenthesesValid.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P52: MINIMUM ADD TO MAKE PARENTHESES VALID

Question
Find minimum parentheses insertions needed to make a string valid.

Example
"()))((" -> 4.

Constraints
1 <= s.length <= 1000; characters are '(' or ')'.

Approach used by edSlash
1. Track unmatched opens; unmatched closes require immediate opens; remaining opens need closes.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Parenthesis-balance visual for "()))(":
    balance changes: 1 -> 0 -> 1 -> 0 -> -1 -> 0
    one closing parenthesis has no matching opening parenthesis
    one opening parenthesis remains unmatched at the end
    additions needed = 1 + 1 = 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Parenthesis-balance visual for "()))(":
    balance changes: 1 -> 0 -> 1 -> 0 -> -1 -> 0
    one closing parenthesis has no matching opening parenthesis
    one opening parenthesis remains unmatched at the end
    additions needed = 1 + 1 = 2
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P52_MinimumAddToMakeParenthesesValid.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P52: MINIMUM ADD TO MAKE PARENTHESES VALID
 *
 * Question
 * Find minimum parentheses insertions needed to make a string valid.
 *
 * Example
 * "()))((" -> 4.
 *
 * Constraints
 * 1 <= s.length <= 1000; characters are '(' or ')'.
 *
 * Approach used by edSlash
 * 1. Track unmatched opens; unmatched closes require immediate opens; remaining opens need closes.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Parenthesis-balance visual for "()))(":
 *     balance changes: 1 -> 0 -> 1 -> 0 -> -1 -> 0
 *     one closing parenthesis has no matching opening parenthesis
 *     one opening parenthesis remains unmatched at the end
 *     additions needed = 1 + 1 = 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P52_MinimumAddToMakeParenthesesValid {
    public static int minAddToMakeValid(String s) {
        int open = 0, add = 0;
        for (char c : s.toCharArray())
            if (c == '(') open++;
            else if (open > 0) open--;
            else add++;
        return add + open;
    }

    public static void main(String[] args) {
        System.out.println(minAddToMakeValid("()))(("));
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

## 49. Valid Parentheses

**Class:** `P53_ValidParentheses`
**Source:** [`P53_ValidParentheses.java`](P53_ValidParentheses.java)
**Pattern:** Stack / monotonic stack

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P53: VALID PARENTHESES

Question
Check whether brackets are correctly nested and matched.

Example
"()[]{}" -> true; "([)]" -> false.

Constraints
1 <= s.length <= 10^4; only bracket characters.

Approach used by edSlash
1. Push opening brackets and require the matching opener for each closing bracket.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Bracket-stack visual:
    "()[]{}": push open brackets, then pop matching pairs -> valid
    "([)]": after '(' and '[', ')' does not match '[' -> invalid

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Bracket-stack visual:
    "()[]{}": push open brackets, then pop matching pairs -> valid
    "([)]": after '(' and '[', ')' does not match '[' -> invalid
```

#### Pattern lens

`input item -> stack top comparison -> push or pop -> stack after step`. The stack contains unresolved items; a pop means the current item has supplied the missing answer.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P53_ValidParentheses.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P53: VALID PARENTHESES
 *
 * Question
 * Check whether brackets are correctly nested and matched.
 *
 * Example
 * "()[]{}" -> true; "([)]" -> false.
 *
 * Constraints
 * 1 <= s.length <= 10^4; only bracket characters.
 *
 * Approach used by edSlash
 * 1. Push opening brackets and require the matching opener for each closing bracket.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Bracket-stack visual:
 *     "()[]{}": push open brackets, then pop matching pairs -> valid
 *     "([)]": after '(' and '[', ')' does not match '[' -> invalid
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P53_ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> q = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') q.push(c);
            else {
                if (q.isEmpty()) return false;
                char o = q.pop();
                if ((c == ')' && o != '(') || (c == ']' && o != '[') || (c == '}' && o != '{')) return false;
            }
        }
        return q.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}"));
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

## 50. Valid Anagram

**Class:** `P54_ValidAnagram`
**Source:** [`P54_ValidAnagram.java`](P54_ValidAnagram.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P54: VALID ANAGRAM

Question
Determine whether two strings are anagrams.

Example
"anagram", "nagaram" -> true.

Constraints
Strings have equal lengths and lowercase English letters.

Approach used by edSlash
1. Increment counts for the first string and decrement for the second.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Character-count visual for "anagram" and "nagaram":
    add counts for the first string and subtract counts for the second
    every count ends at zero
    return true

Complexity
O(n) time and O(1) auxiliary space.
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
Dry run
  Character-count visual for "anagram" and "nagaram":
    add counts for the first string and subtract counts for the second
    every count ends at zero
    return true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P54_ValidAnagram.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P54: VALID ANAGRAM
 *
 * Question
 * Determine whether two strings are anagrams.
 *
 * Example
 * "anagram", "nagaram" -> true.
 *
 * Constraints
 * Strings have equal lengths and lowercase English letters.
 *
 * Approach used by edSlash
 * 1. Increment counts for the first string and decrement for the second.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Character-count visual for "anagram" and "nagaram":
 *     add counts for the first string and subtract counts for the second
 *     every count ends at zero
 *     return true
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P54_ValidAnagram {
    public static boolean isAnagram(String first, String second) {
        if (first.length() != second.length()) return false;
        int[] f = new int[26];
        for (int i = 0; i < first.length(); i++) {
            f[first.charAt(i) - 'a']++;
            f[second.charAt(i) - 'a']--;
        }
        for (int x : f) if (x != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram"));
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

## 51. Group Anagrams

**Class:** `P55_GroupAnagrams`
**Source:** [`P55_GroupAnagrams.java`](P55_GroupAnagrams.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P55: GROUP ANAGRAMS

Question
Group strings that contain the same letters with the same multiplicities.

Example
["eat","tea","tan","ate","nat","bat"] -> groups [eat,tea,ate], [tan,nat], [bat].

Constraints
1 <= total characters <= 10^4; lowercase English letters.

Approach used by edSlash
1. Sort each word's characters as a canonical key and collect words by that key.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Anagram-group visual:
    "eat", "tea", "ate" share sorted key "aet"
    "tan", "nat" share sorted key "ant"
    "bat" has key "abt"
    return three groups

Complexity
O(n log n) time and O(n) auxiliary space.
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
Dry run
  Anagram-group visual:
    "eat", "tea", "ate" share sorted key "aet"
    "tan", "nat" share sorted key "ant"
    "bat" has key "abt"
    return three groups
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P55_GroupAnagrams.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P55: GROUP ANAGRAMS
 *
 * Question
 * Group strings that contain the same letters with the same multiplicities.
 *
 * Example
 * ["eat","tea","tan","ate","nat","bat"] -> groups [eat,tea,ate], [tan,nat], [bat].
 *
 * Constraints
 * 1 <= total characters <= 10^4; lowercase English letters.
 *
 * Approach used by edSlash
 * 1. Sort each word's characters as a canonical key and collect words by that key.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Anagram-group visual:
 *     "eat", "tea", "ate" share sorted key "aet"
 *     "tan", "nat" share sorted key "ant"
 *     "bat" has key "abt"
 *     return three groups
 *
 * Complexity
 * O(n log n) time and O(n) auxiliary space.
 */
public class P55_GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> m = new HashMap<>();
        for (String s : words) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            m.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(m.values());
    }

    public static void main(String[] args) {
        System.out.println(groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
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

## 52. Matrix Diagonal Sum

**Class:** `P56_MatrixDiagonalSum`
**Source:** [`P56_MatrixDiagonalSum.java`](P56_MatrixDiagonalSum.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P56: MATRIX DIAGONAL SUM

Question
Sum both diagonals of a square matrix without double-counting the center.

Example
[[1,2,3],[4,5,6],[7,8,9]] -> 25.

Constraints
1 <= n <= 100; matrix is n by n.

Approach used by edSlash
1. Add a[i][i] and a[i][n-1-i], then subtract the center once for odd n.
2. Track the current row, column, or boundary so every cell is visited in the required order.
3. Update the boundary or position after each value is placed or read, avoiding repeated work.

Dry run
  Diagonal visual for the 3x3 matrix:
    main diagonal: 1 + 5 + 9 = 15
    secondary diagonal: 3 + 5 + 7 = 15
    subtract the center 5 once because it was counted twice
    total = 15 + 15 - 5 = 25

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Diagonal visual for the 3x3 matrix:
    main diagonal: 1 + 5 + 9 = 15
    secondary diagonal: 3 + 5 + 7 = 15
    subtract the center 5 once because it was counted twice
    total = 15 + 15 - 5 = 25
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P56_MatrixDiagonalSum.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P56: MATRIX DIAGONAL SUM
 *
 * Question
 * Sum both diagonals of a square matrix without double-counting the center.
 *
 * Example
 * [[1,2,3],[4,5,6],[7,8,9]] -> 25.
 *
 * Constraints
 * 1 <= n <= 100; matrix is n by n.
 *
 * Approach used by edSlash
 * 1. Add a[i][i] and a[i][n-1-i], then subtract the center once for odd n.
 * 2. Track the current row, column, or boundary so every cell is visited in the required order.
 * 3. Update the boundary or position after each value is placed or read, avoiding repeated work.
 *
 * Dry run
 *   Diagonal visual for the 3x3 matrix:
 *     main diagonal: 1 + 5 + 9 = 15
 *     secondary diagonal: 3 + 5 + 7 = 15
 *     subtract the center 5 once because it was counted twice
 *     total = 15 + 15 - 5 = 25
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P56_MatrixDiagonalSum {
    public static int diagonalSum(int[][] a) {
        int n = a.length, s = 0;
        for (int i = 0; i < n; i++) s += a[i][i] + a[i][n - 1 - i];
        if (n % 2 == 1) s -= a[n / 2][n / 2];
        return s;
    }

    public static void main(String[] args) {
        System.out.println(diagonalSum(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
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

## 53. Transpose Matrix

**Class:** `P57_TransposeMatrix`
**Source:** [`P57_TransposeMatrix.java`](P57_TransposeMatrix.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P57: TRANSPOSE MATRIX

Question
Return the transpose of a rectangular matrix.

Example
[[1,2,3],[4,5,6]] -> [[1,4],[2,5],[3,6]].

Constraints
1 <= rows,cols <= 100; matrix is rectangular.

Approach used by edSlash
1. Create a cols-by-rows result and assign result[j][i]=matrix[i][j].
2. Track the current row, column, or boundary so every cell is visited in the required order.
3. Update the boundary or position after each value is placed or read, avoiding repeated work.

Dry run
  Transpose visual:
    row [1,2,3] becomes column [1,2,3]
    row [4,5,6] becomes column [4,5,6]
    result rows are [1,4], [2,5], [3,6]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Transpose visual:
    row [1,2,3] becomes column [1,2,3]
    row [4,5,6] becomes column [4,5,6]
    result rows are [1,4], [2,5], [3,6]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P57_TransposeMatrix.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P57: TRANSPOSE MATRIX
 *
 * Question
 * Return the transpose of a rectangular matrix.
 *
 * Example
 * [[1,2,3],[4,5,6]] -> [[1,4],[2,5],[3,6]].
 *
 * Constraints
 * 1 <= rows,cols <= 100; matrix is rectangular.
 *
 * Approach used by edSlash
 * 1. Create a cols-by-rows result and assign result[j][i]=matrix[i][j].
 * 2. Track the current row, column, or boundary so every cell is visited in the required order.
 * 3. Update the boundary or position after each value is placed or read, avoiding repeated work.
 *
 * Dry run
 *   Transpose visual:
 *     row [1,2,3] becomes column [1,2,3]
 *     row [4,5,6] becomes column [4,5,6]
 *     result rows are [1,4], [2,5], [3,6]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P57_TransposeMatrix {
    public static int[][] transpose(int[][] a) {
        int[][] r = new int[a[0].length][a.length];
        for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) r[j][i] = a[i][j];
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(transpose(new int[][]{{1, 2, 3}, {4, 5, 6}})));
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

## 54. Spiral Matrix I I

**Class:** `P58_SpiralMatrixII`
**Source:** [`P58_SpiralMatrixII.java`](P58_SpiralMatrixII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P58: SPIRAL MATRIX II

Question
Generate an n by n matrix filled 1..n² in spiral order.

Example
n=3 -> [[1,2,3],[8,9,4],[7,6,5]].

Constraints
1 <= n <= 20.

Approach used by edSlash
1. Maintain top,bottom,left,right boundaries and fill each side before shrinking it.
2. Track the current row, column, or boundary so every cell is visited in the required order.
3. Update the boundary or position after each value is placed or read, avoiding repeated work.

Dry run
  Spiral-fill visual for n = 3:
    top row:      1 2 3
    right column:       4
    bottom row:   7 6 5
    left column and center: 8 9
    result: [[1,2,3],[8,9,4],[7,6,5]]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Spiral-fill visual for n = 3:
    top row:      1 2 3
    right column:       4
    bottom row:   7 6 5
    left column and center: 8 9
    result: [[1,2,3],[8,9,4],[7,6,5]]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P58_SpiralMatrixII.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P58: SPIRAL MATRIX II
 *
 * Question
 * Generate an n by n matrix filled 1..n² in spiral order.
 *
 * Example
 * n=3 -> [[1,2,3],[8,9,4],[7,6,5]].
 *
 * Constraints
 * 1 <= n <= 20.
 *
 * Approach used by edSlash
 * 1. Maintain top,bottom,left,right boundaries and fill each side before shrinking it.
 * 2. Track the current row, column, or boundary so every cell is visited in the required order.
 * 3. Update the boundary or position after each value is placed or read, avoiding repeated work.
 *
 * Dry run
 *   Spiral-fill visual for n = 3:
 *     top row:      1 2 3
 *     right column:       4
 *     bottom row:   7 6 5
 *     left column and center: 8 9
 *     result: [[1,2,3],[8,9,4],[7,6,5]]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P58_SpiralMatrixII {
    public static int[][] generateMatrix(int n) {
        int[][] a = new int[n][n];
        int target = 0, b = n - 1, l = 0, r = n - 1, v = 1;
        while (target <= b) {
            for (int j = l; j <= r; j++) a[target][j] = v++;
            target++;
            for (int i = target; i <= b; i++) a[i][r] = v++;
            r--;
            if (target <= b) {
                for (int j = r; j >= l; j--) a[b][j] = v++;
                b--;
            }
            if (l <= r) {
                for (int i = b; i >= target; i--) a[i][l] = v++;
                l++;
            }
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(generateMatrix(3)));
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

## 55. Search A2 D Matrix

**Class:** `P59_SearchA2DMatrix`
**Source:** [`P59_SearchA2DMatrix.java`](P59_SearchA2DMatrix.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P59: SEARCH A2D MATRIX

Question
Search a row-wise sorted matrix whose rows are globally ordered.

Example
[[1,3,5],[7,9,11]], target=9 -> true.

Constraints
m,n >= 1; each row sorted and first value greater than prior row's last.

Approach used by edSlash
1. Treat the matrix as one sorted array and map flat index to row and column.
2. Track the current row, column, or boundary so every cell is visited in the required order.
3. Update the boundary or position after each value is placed or read, avoiding repeated work.

Dry run
  Matrix-search visual for target 9:
    start at matrix[0][0] = 1 and move through the sorted row/column order
    values 1,3,5,7 are smaller than 9, so continue
    reach 9 -> return true

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Matrix-search visual for target 9:
    start at matrix[0][0] = 1 and move through the sorted row/column order
    values 1,3,5,7 are smaller than 9, so continue
    reach 9 -> return true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P59_SearchA2DMatrix.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P59: SEARCH A2D MATRIX
 *
 * Question
 * Search a row-wise sorted matrix whose rows are globally ordered.
 *
 * Example
 * [[1,3,5],[7,9,11]], target=9 -> true.
 *
 * Constraints
 * m,n >= 1; each row sorted and first value greater than prior row's last.
 *
 * Approach used by edSlash
 * 1. Treat the matrix as one sorted array and map flat index to row and column.
 * 2. Track the current row, column, or boundary so every cell is visited in the required order.
 * 3. Update the boundary or position after each value is placed or read, avoiding repeated work.
 *
 * Dry run
 *   Matrix-search visual for target 9:
 *     start at matrix[0][0] = 1 and move through the sorted row/column order
 *     values 1,3,5,7 are smaller than 9, so continue
 *     reach 9 -> return true
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P59_SearchA2DMatrix {
    public static boolean searchMatrix(int[][] a, int target) {
        int m = a.length, n = a[0].length, l = 0, r = m * n - 1;
        while (l <= r) {
            int x = (l + r) / 2, v = a[x / n][x % n];
            if (v == target) return true;
            if (v < target) l = x + 1;
            else r = x - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(searchMatrix(new int[][]{{1, 3, 5}, {7, 9, 11}}, 9));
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

## 56. Rotate Image

**Class:** `P60_RotateImage`
**Source:** [`P60_RotateImage.java`](P60_RotateImage.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P60: ROTATE IMAGE

Question
Rotate an n by n matrix 90 degrees clockwise in-place.

Example
[[1,2],[3,4]] -> [[3,1],[4,2]].

Constraints
1 <= n <= 20; matrix is square.

Approach used by edSlash
1. Transpose across the diagonal, then reverse every row.
2. Track the current row, column, or boundary so every cell is visited in the required order.
3. Update the boundary or position after each value is placed or read, avoiding repeated work.

Dry run
  Clockwise-rotation visual for [[1,2],[3,4]]:
    transpose -> [[1,3],[2,4]]
    reverse each row -> [[3,1],[4,2]]
    return the rotated matrix

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Clockwise-rotation visual for [[1,2],[3,4]]:
    transpose -> [[1,3],[2,4]]
    reverse each row -> [[3,1],[4,2]]
    return the rotated matrix
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P60_RotateImage.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P60: ROTATE IMAGE
 *
 * Question
 * Rotate an n by n matrix 90 degrees clockwise in-place.
 *
 * Example
 * [[1,2],[3,4]] -> [[3,1],[4,2]].
 *
 * Constraints
 * 1 <= n <= 20; matrix is square.
 *
 * Approach used by edSlash
 * 1. Transpose across the diagonal, then reverse every row.
 * 2. Track the current row, column, or boundary so every cell is visited in the required order.
 * 3. Update the boundary or position after each value is placed or read, avoiding repeated work.
 *
 * Dry run
 *   Clockwise-rotation visual for [[1,2],[3,4]]:
 *     transpose -> [[1,3],[2,4]]
 *     reverse each row -> [[3,1],[4,2]]
 *     return the rotated matrix
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P60_RotateImage {
    public static void rotate(int[][] a) {
        int n = a.length;
        for (int i = 0; i < n; i++)
            for (int j = i; j < n; j++) {
                int target = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = target;
            }
        for (int[] r : a)
            for (int l = 0, h = n - 1; l < h; l++, h--) {
                int target = r[l];
                r[l] = r[h];
                r[h] = target;
            }
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};
        rotate(a);
        System.out.println(Arrays.deepToString(a));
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

## 57. Reverse Linked List

**Class:** `P61_ReverseLinkedList`
**Source:** [`P61_ReverseLinkedList.java`](P61_ReverseLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P61: REVERSE LINKED LIST

Question
Reverse the links of a singly linked list.

Example
1->2->null -> 2->1->null.

Constraints
0 <= nodes <= 5000; node values fit 32-bit integers.

Approach used by edSlash
1. Keep previous and current pointers; save next, point current backward, then advance.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Pointer visual for 1->2->null:
    current=1: save next=2, point 1 to null
    current=2: save next=null, point 2 to 1
    current=null: stop; new head is 2 -> 1 -> null

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Pointer visual for 1->2->null:
    current=1: save next=2, point 1 to null
    current=2: save next=null, point 2 to 1
    current=null: stop; new head is 2 -> 1 -> null
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P61_ReverseLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P61: REVERSE LINKED LIST
 *
 * Question
 * Reverse the links of a singly linked list.
 *
 * Example
 * 1->2->null -> 2->1->null.
 *
 * Constraints
 * 0 <= nodes <= 5000; node values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Keep previous and current pointers; save next, point current backward, then advance.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Pointer visual for 1->2->null:
 *     current=1: save next=2, point 1 to null
 *     current=2: save next=null, point 2 to 1
 *     current=null: stop; new head is 2 -> 1 -> null
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P61_ReverseLinkedList {
    public static ListNode reverseList(ListNode head) {
        ListNode p = null;
        while (head != null) {
            ListNode n = head.next;
            head.next = p;
            p = head;
            head = n;
        }
        return p;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2));
        System.out.println(reverseList(head).val);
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

## 58. Merge Two Sorted Lists

**Class:** `P62_MergeTwoSortedLists`
**Source:** [`P62_MergeTwoSortedLists.java`](P62_MergeTwoSortedLists.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P62: MERGE TWO SORTED LISTS

Question
Merge two sorted linked lists into one sorted list.

Example
1->2 and 1->3 -> 1->1->2->3.

Constraints
0 <= total nodes <= 50; lists are sorted.

Approach used by edSlash
1. Use a dummy tail and repeatedly link the smaller head.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Merge visual for 1->2 and 1->3:
    compare 1 and 1 -> attach first 1
    compare 2 and 1 -> attach second 1
    attach 2, then remaining 3
    result: 1->1->2->3

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Merge visual for 1->2 and 1->3:
    compare 1 and 1 -> attach first 1
    compare 2 and 1 -> attach second 1
    attach 2, then remaining 3
    result: 1->1->2->3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P62_MergeTwoSortedLists.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P62: MERGE TWO SORTED LISTS
 *
 * Question
 * Merge two sorted linked lists into one sorted list.
 *
 * Example
 * 1->2 and 1->3 -> 1->1->2->3.
 *
 * Constraints
 * 0 <= total nodes <= 50; lists are sorted.
 *
 * Approach used by edSlash
 * 1. Use a dummy tail and repeatedly link the smaller head.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Merge visual for 1->2 and 1->3:
 *     compare 1 and 1 -> attach first 1
 *     compare 2 and 1 -> attach second 1
 *     attach 2, then remaining 3
 *     result: 1->1->2->3
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P62_MergeTwoSortedLists {
    public static ListNode mergeTwoLists(ListNode firstList, ListNode secondList) {
        ListNode d = new ListNode(), p = d;
        while (firstList != null && secondList != null) {
            if (firstList.val <= secondList.val) {
                p.next = firstList;
                firstList = firstList.next;
            } else {
                p.next = secondList;
                secondList = secondList.next;
            }
            p = p.next;
        }
        p.next = firstList == null ? secondList : firstList;
        return d.next;
    }

    public static void main(String[] args) {
        System.out.println(mergeTwoLists(new ListNode(1), new ListNode(2)).val);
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

## 59. Remove Duplicates From Sorted List

**Class:** `P63_RemoveDuplicatesFromSortedList`
**Source:** [`P63_RemoveDuplicatesFromSortedList.java`](P63_RemoveDuplicatesFromSortedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P63: REMOVE DUPLICATES FROM SORTED LIST

Question
Collapse repeated values in a sorted linked list to one node.

Example
1->1->2 -> 1->2.

Constraints
0 <= nodes <= 300; sorted nondecreasing.

Approach used by edSlash
1. Compare each node with its next; bypass the next node when values match.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Duplicate-skip visual for 1->1->2:
    compare first 1 with next 1 -> skip the duplicate
    compare 1 with 2 -> advance
    result: 1->2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Duplicate-skip visual for 1->1->2:
    compare first 1 with next 1 -> skip the duplicate
    compare 1 with 2 -> advance
    result: 1->2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P63_RemoveDuplicatesFromSortedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P63: REMOVE DUPLICATES FROM SORTED LIST
 *
 * Question
 * Collapse repeated values in a sorted linked list to one node.
 *
 * Example
 * 1->1->2 -> 1->2.
 *
 * Constraints
 * 0 <= nodes <= 300; sorted nondecreasing.
 *
 * Approach used by edSlash
 * 1. Compare each node with its next; bypass the next node when values match.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Duplicate-skip visual for 1->1->2:
 *     compare first 1 with next 1 -> skip the duplicate
 *     compare 1 with 2 -> advance
 *     result: 1->2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P63_RemoveDuplicatesFromSortedList {
    public static ListNode deleteDuplicates(ListNode head) {
        for (ListNode p = head; p != null && p.next != null; )
            if (p.val == p.next.val) p.next = p.next.next;
            else p = p.next;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(deleteDuplicates(new ListNode(1, new ListNode(1))).val);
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

## 60. Remove Duplicates From Sorted List I I

**Class:** `P64_RemoveDuplicatesFromSortedListII`
**Source:** [`P64_RemoveDuplicatesFromSortedListII.java`](P64_RemoveDuplicatesFromSortedListII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P64: REMOVE DUPLICATES FROM SORTED LIST II

Question
Remove every value that occurs more than once from a sorted list.

Example
1->1->2 -> 2.

Constraints
0 <= nodes <= 300; sorted nondecreasing.

Approach used by edSlash
1. Use a dummy predecessor; skip an entire equal-value run when a duplicate is found.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Duplicate-run visual for 1->1->2:
    detect the run 1->1 and remove the entire run
    value 2 is not duplicated, so keep it
    result: 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Duplicate-run visual for 1->1->2:
    detect the run 1->1 and remove the entire run
    value 2 is not duplicated, so keep it
    result: 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P64_RemoveDuplicatesFromSortedListII.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P64: REMOVE DUPLICATES FROM SORTED LIST II
 *
 * Question
 * Remove every value that occurs more than once from a sorted list.
 *
 * Example
 * 1->1->2 -> 2.
 *
 * Constraints
 * 0 <= nodes <= 300; sorted nondecreasing.
 *
 * Approach used by edSlash
 * 1. Use a dummy predecessor; skip an entire equal-value run when a duplicate is found.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Duplicate-run visual for 1->1->2:
 *     detect the run 1->1 and remove the entire run
 *     value 2 is not duplicated, so keep it
 *     result: 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P64_RemoveDuplicatesFromSortedListII {
    public static ListNode deleteDuplicates(ListNode head) {
        ListNode d = new ListNode(0, head), p = d;
        while (head != null) {
            if (head.next != null && head.val == head.next.val) {
                int v = head.val;
                while (head != null && head.val == v) head = head.next;
                p.next = head;
            } else {
                p = head;
                head = head.next;
            }
        }
        return d.next;
    }

    public static void main(String[] args) {
        System.out.println(deleteDuplicates(new ListNode(1, new ListNode(1, new ListNode(2)))).val);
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

## 61. Intersection Of Two Linked Lists

**Class:** `P65_IntersectionOfTwoLinkedLists`
**Source:** [`P65_IntersectionOfTwoLinkedLists.java`](P65_IntersectionOfTwoLinkedLists.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P65: INTERSECTION OF TWO LINKED LISTS

Question
Find the node reference where two singly linked lists intersect.

Example
A and B both enter shared node 7 -> return that node.

Constraints
0 <= each length <= 3*10^4; intersection is by reference, not value.

Approach used by edSlash
1. Advance two pointers; when one ends, restart it at the other head so path lengths equalize.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Two-pointer visual:
    pointer A walks list A, pointer B walks list B
    when a pointer reaches null, redirect it to the other list
    both pointers then travel the same total distance and meet at node 7

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Two-pointer visual:
    pointer A walks list A, pointer B walks list B
    when a pointer reaches null, redirect it to the other list
    both pointers then travel the same total distance and meet at node 7
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P65_IntersectionOfTwoLinkedLists.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P65: INTERSECTION OF TWO LINKED LISTS
 *
 * Question
 * Find the node reference where two singly linked lists intersect.
 *
 * Example
 * A and B both enter shared node 7 -> return that node.
 *
 * Constraints
 * 0 <= each length <= 3*10^4; intersection is by reference, not value.
 *
 * Approach used by edSlash
 * 1. Advance two pointers; when one ends, restart it at the other head so path lengths equalize.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Two-pointer visual:
 *     pointer A walks list A, pointer B walks list B
 *     when a pointer reaches null, redirect it to the other list
 *     both pointers then travel the same total distance and meet at node 7
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P65_IntersectionOfTwoLinkedLists {
    public static ListNode getIntersectionNode(ListNode firstHead, ListNode secondHead) {
        ListNode p = firstHead, q = secondHead;
        while (p != q) {
            p = p == null ? secondHead : p.next;
            q = q == null ? firstHead : q.next;
        }
        return p;
    }

    public static void main(String[] args) {
        ListNode x = new ListNode(7);
        System.out.println(getIntersectionNode(x, x).val);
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

## 62. Linked List Cycle

**Class:** `P66_LinkedListCycle`
**Source:** [`P66_LinkedListCycle.java`](P66_LinkedListCycle.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P66: LINKED LIST CYCLE

Question
Determine whether a linked list contains a cycle.

Example
1->2->1 cycle -> true.

Constraints
0 <= nodes <= 10^4; next may point to any node or null.

Approach used by edSlash
1. Floyd slow/fast pointers meet exactly when a cycle exists.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Cycle-detection visual for 1->2->1:
    slow moves one node and fast moves two nodes
    slow and fast eventually point to the same node
    meeting means a cycle exists -> true

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Cycle-detection visual for 1->2->1:
    slow moves one node and fast moves two nodes
    slow and fast eventually point to the same node
    meeting means a cycle exists -> true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P66_LinkedListCycle.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P66: LINKED LIST CYCLE
 *
 * Question
 * Determine whether a linked list contains a cycle.
 *
 * Example
 * 1->2->1 cycle -> true.
 *
 * Constraints
 * 0 <= nodes <= 10^4; next may point to any node or null.
 *
 * Approach used by edSlash
 * 1. Floyd slow/fast pointers meet exactly when a cycle exists.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Cycle-detection visual for 1->2->1:
 *     slow moves one node and fast moves two nodes
 *     slow and fast eventually point to the same node
 *     meeting means a cycle exists -> true
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P66_LinkedListCycle {
    public static boolean hasCycle(ListNode head) {
        ListNode s = head, f = head;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
            if (s == f) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ListNode x = new ListNode(1);
        x.next = x;
        System.out.println(hasCycle(x));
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

## 63. Linked List Cycle I I

**Class:** `P67_LinkedListCycleII`
**Source:** [`P67_LinkedListCycleII.java`](P67_LinkedListCycleII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P67: LINKED LIST CYCLE II

Question
Return the node where a linked-list cycle begins.

Example
0->1->2->1 -> node 1.

Constraints
0 <= nodes <= 10^4; cycle may be absent.

Approach used by edSlash
1. After Floyd pointers meet, reset one to head; equal remaining distances make their next meeting the entry.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Cycle-entry visual for 0->1->2->1:
    slow and fast first meet inside the cycle
    reset one pointer to the head
    move both one node at a time; they meet at node 1
    return node 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Cycle-entry visual for 0->1->2->1:
    slow and fast first meet inside the cycle
    reset one pointer to the head
    move both one node at a time; they meet at node 1
    return node 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P67_LinkedListCycleII.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P67: LINKED LIST CYCLE II
 *
 * Question
 * Return the node where a linked-list cycle begins.
 *
 * Example
 * 0->1->2->1 -> node 1.
 *
 * Constraints
 * 0 <= nodes <= 10^4; cycle may be absent.
 *
 * Approach used by edSlash
 * 1. After Floyd pointers meet, reset one to head; equal remaining distances make their next meeting the entry.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Cycle-entry visual for 0->1->2->1:
 *     slow and fast first meet inside the cycle
 *     reset one pointer to the head
 *     move both one node at a time; they meet at node 1
 *     return node 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P67_LinkedListCycleII {
    public static ListNode detectCycle(ListNode head) {
        ListNode s = head, f = head;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
            if (s == f) {
                s = head;
                while (s != f) {
                    s = s.next;
                    f = f.next;
                }
                return s;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(detectCycle(null));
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

## 64. Remove Nth Node From End Of List

**Class:** `P68_RemoveNthNodeFromEndOfList`
**Source:** [`P68_RemoveNthNodeFromEndOfList.java`](P68_RemoveNthNodeFromEndOfList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P68: REMOVE NTH NODE FROM END OF LIST

Question
Remove the nth node from the end and return the head.

Example
1->2, n=1 -> 1.

Constraints
1 <= nodes <= 30; 1 <= n <= nodes.

Approach used by edSlash
1. Keep fast n nodes ahead of slow; when fast reaches tail, slow precedes the target.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Gap-pointer visual for 1->2, n = 1:
    move the fast pointer n+1 positions ahead of slow
    advance both until fast reaches null
    slow is just before the node to remove; remove node 2
    result: 1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Gap-pointer visual for 1->2, n = 1:
    move the fast pointer n+1 positions ahead of slow
    advance both until fast reaches null
    slow is just before the node to remove; remove node 2
    result: 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P68_RemoveNthNodeFromEndOfList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P68: REMOVE NTH NODE FROM END OF LIST
 *
 * Question
 * Remove the nth node from the end and return the head.
 *
 * Example
 * 1->2, n=1 -> 1.
 *
 * Constraints
 * 1 <= nodes <= 30; 1 <= n <= nodes.
 *
 * Approach used by edSlash
 * 1. Keep fast n nodes ahead of slow; when fast reaches tail, slow precedes the target.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Gap-pointer visual for 1->2, n = 1:
 *     move the fast pointer n+1 positions ahead of slow
 *     advance both until fast reaches null
 *     slow is just before the node to remove; remove node 2
 *     result: 1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P68_RemoveNthNodeFromEndOfList {
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode d = new ListNode(0, head), p = d;
        for (int i = 0; i < n; i++) p = p.next;
        ListNode q = d;
        while (p.next != null) {
            p = p.next;
            q = q.next;
        }
        q.next = q.next.next;
        return d.next;
    }

    public static void main(String[] args) {
        System.out.println(removeNthFromEnd(new ListNode(1, new ListNode(2)), 1).val);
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

## 65. Delete Node In A Linked List

**Class:** `P69_DeleteNodeInALinkedList`
**Source:** [`P69_DeleteNodeInALinkedList.java`](P69_DeleteNodeInALinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P69: DELETE NODE IN A LINKED LIST

Question
Delete a node when only that node reference is provided, not the head.

Example
1->2, delete node 1 -> 2.

Constraints
Node is not the tail; list has at least two nodes.

Approach used by edSlash
1. Copy the successor's value into the node, then bypass the successor.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  In-place delete visual for 1->2:
    copy the next node's value 2 into the node to delete
    bypass the next node
    remaining list is 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  In-place delete visual for 1->2:
    copy the next node's value 2 into the node to delete
    bypass the next node
    remaining list is 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P69_DeleteNodeInALinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P69: DELETE NODE IN A LINKED LIST
 *
 * Question
 * Delete a node when only that node reference is provided, not the head.
 *
 * Example
 * 1->2, delete node 1 -> 2.
 *
 * Constraints
 * Node is not the tail; list has at least two nodes.
 *
 * Approach used by edSlash
 * 1. Copy the successor's value into the node, then bypass the successor.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   In-place delete visual for 1->2:
 *     copy the next node's value 2 into the node to delete
 *     bypass the next node
 *     remaining list is 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P69_DeleteNodeInALinkedList {
    public static void deleteNode(ListNode n) {
        n.val = n.next.val;
        n.next = n.next.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2));
        deleteNode(head);
        System.out.println(head.val);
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

## 66. Middle Of The Linked List

**Class:** `P70_MiddleOfTheLinkedList`
**Source:** [`P70_MiddleOfTheLinkedList.java`](P70_MiddleOfTheLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P70: MIDDLE OF THE LINKED LIST

Question
Return the middle node, choosing the second middle for even length.

Example
1->2 -> node 2.

Constraints
1 <= nodes <= 100; values fit 32-bit integers.

Approach used by edSlash
1. Move slow one step and fast two; slow reaches the middle when fast ends.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Slow/fast visual for 1->2:
    slow starts at 1 and fast starts at 1
    slow moves to 2 while fast reaches the end
    return slow, node 2

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Slow/fast visual for 1->2:
    slow starts at 1 and fast starts at 1
    slow moves to 2 while fast reaches the end
    return slow, node 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P70_MiddleOfTheLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P70: MIDDLE OF THE LINKED LIST
 *
 * Question
 * Return the middle node, choosing the second middle for even length.
 *
 * Example
 * 1->2 -> node 2.
 *
 * Constraints
 * 1 <= nodes <= 100; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Move slow one step and fast two; slow reaches the middle when fast ends.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Slow/fast visual for 1->2:
 *     slow starts at 1 and fast starts at 1
 *     slow moves to 2 while fast reaches the end
 *     return slow, node 2
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P70_MiddleOfTheLinkedList {
    public static ListNode middleNode(ListNode head) {
        ListNode s = head, f = head;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }
        return s;
    }

    public static void main(String[] args) {
        System.out.println(middleNode(new ListNode(1, new ListNode(2))).val);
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

## 67. Palindrome Linked List

**Class:** `P71_PalindromeLinkedList`
**Source:** [`P71_PalindromeLinkedList.java`](P71_PalindromeLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P71: PALINDROME LINKED LIST

Question
Determine whether a linked-list sequence is the same forwards and backwards.

Example
1->1 -> true.

Constraints
1 <= nodes <= 10^5; node values fit 32-bit integers.

Approach used by edSlash
1. Copy values to an array and compare symmetric positions.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Palindrome visual for 1->1:
    compare the first half with the reversed second half
    values are 1 and 1, so every comparison matches
    return true

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Palindrome visual for 1->1:
    compare the first half with the reversed second half
    values are 1 and 1, so every comparison matches
    return true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P71_PalindromeLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P71: PALINDROME LINKED LIST
 *
 * Question
 * Determine whether a linked-list sequence is the same forwards and backwards.
 *
 * Example
 * 1->1 -> true.
 *
 * Constraints
 * 1 <= nodes <= 10^5; node values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Copy values to an array and compare symmetric positions.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Palindrome visual for 1->1:
 *     compare the first half with the reversed second half
 *     values are 1 and 1, so every comparison matches
 *     return true
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P71_PalindromeLinkedList {
    public static boolean isPalindrome(ListNode head) {
        ArrayList<Integer> a = new ArrayList<>();
        for (; head != null; head = head.next) a.add(head.val);
        for (int i = 0, j = a.size() - 1; i < j; i++, j--) if (!a.get(i).equals(a.get(j))) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(new ListNode(1, new ListNode(1))));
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

## 68. Next Greater Node In Linked List

**Class:** `P72_NextGreaterNodeInLinkedList`
**Source:** [`P72_NextGreaterNodeInLinkedList.java`](P72_NextGreaterNodeInLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P72: NEXT GREATER NODE IN LINKED LIST

Question
For each list node, find the next later node with a greater value.

Example
2->1->5 -> [5,5,0].

Constraints
1 <= nodes <= 10^4; values are 1..10^9.

Approach used by edSlash
1. Convert to indexed values and use a decreasing index stack to resolve smaller predecessors.
2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.

Dry run
  Next-greater linked-list visual for 2->1->5:
    value 2 waits on the stack; value 1 also waits
    value 5 resolves 1 -> 5 and 2 -> 5
    no later value resolves 5 -> 0
    result: [5,5,0]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Next-greater linked-list visual for 2->1->5:
    value 2 waits on the stack; value 1 also waits
    value 5 resolves 1 -> 5 and 2 -> 5
    no later value resolves 5 -> 0
    result: [5,5,0]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P72_NextGreaterNodeInLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P72: NEXT GREATER NODE IN LINKED LIST
 *
 * Question
 * For each list node, find the next later node with a greater value.
 *
 * Example
 * 2->1->5 -> [5,5,0].
 *
 * Constraints
 * 1 <= nodes <= 10^4; values are 1..10^9.
 *
 * Approach used by edSlash
 * 1. Convert to indexed values and use a decreasing index stack to resolve smaller predecessors.
 * 2. Process the input from left to right and keep unresolved values in the stack until a later value resolves them.
 * 3. Remove or preserve stack entries according to the ordering or balance rule required by the problem.
 *
 * Dry run
 *   Next-greater linked-list visual for 2->1->5:
 *     value 2 waits on the stack; value 1 also waits
 *     value 5 resolves 1 -> 5 and 2 -> 5
 *     no later value resolves 5 -> 0
 *     result: [5,5,0]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P72_NextGreaterNodeInLinkedList {
    public static int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> a = new ArrayList<>();
        for (; head != null; head = head.next) a.add(head.val);
        int[] r = new int[a.size()];
        Deque<Integer> s = new ArrayDeque<>();
        for (int i = 0; i < a.size(); i++) {
            while (!s.isEmpty() && a.get(s.peek()) < a.get(i)) r[s.pop()] = a.get(i);
            s.push(i);
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextLargerNodes(new ListNode(2, new ListNode(1, new ListNode(5))))));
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

## 69. Swap Nodes In Pairs

**Class:** `P73_SwapNodesInPairs`
**Source:** [`P73_SwapNodesInPairs.java`](P73_SwapNodesInPairs.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P73: SWAP NODES IN PAIRS

Question
Swap every adjacent pair in a linked list without changing values.

Example
1->2->3 -> 2->1->3.

Constraints
0 <= nodes <= 100; links may be rewired only.

Approach used by edSlash
1. Use a dummy predecessor and rotate each two-node block.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Pair-swap visual for 1->2->3:
    first pair is 1,2 -> swap links to 2->1
    3 has no partner, so leave it in place
    result: 2->1->3

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Pair-swap visual for 1->2->3:
    first pair is 1,2 -> swap links to 2->1
    3 has no partner, so leave it in place
    result: 2->1->3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P73_SwapNodesInPairs.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P73: SWAP NODES IN PAIRS
 *
 * Question
 * Swap every adjacent pair in a linked list without changing values.
 *
 * Example
 * 1->2->3 -> 2->1->3.
 *
 * Constraints
 * 0 <= nodes <= 100; links may be rewired only.
 *
 * Approach used by edSlash
 * 1. Use a dummy predecessor and rotate each two-node block.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Pair-swap visual for 1->2->3:
 *     first pair is 1,2 -> swap links to 2->1
 *     3 has no partner, so leave it in place
 *     result: 2->1->3
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P73_SwapNodesInPairs {
    public static ListNode swapPairs(ListNode head) {
        ListNode d = new ListNode(0, head);
        for (ListNode p = d; p.next != null && p.next.next != null; ) {
            ListNode a = p.next, b = a.next;
            a.next = b.next;
            b.next = a;
            p.next = b;
            p = a;
        }
        return d.next;
    }

    public static void main(String[] args) {
        System.out.println(swapPairs(new ListNode(1, new ListNode(2))).val);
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

## 70. Reverse Linked List I I

**Class:** `P74_ReverseLinkedListII`
**Source:** [`P74_ReverseLinkedListII.java`](P74_ReverseLinkedListII.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P74: REVERSE LINKED LIST II

Question
Reverse links from position left through right, preserving the rest.

Example
1->2, left=1,right=2 -> 2->1.

Constraints
1 <= left <= right <= n <= 500.

Approach used by edSlash
1. Repeatedly remove the node after the reversed segment head and insert it at the front.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Sublist-reversal visual for 1->2, left=1, right=2:
    isolate the section 1->2
    reverse its link -> 2->1
    reconnect unchanged prefix and suffix
    result: 2->1

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Sublist-reversal visual for 1->2, left=1, right=2:
    isolate the section 1->2
    reverse its link -> 2->1
    reconnect unchanged prefix and suffix
    result: 2->1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P74_ReverseLinkedListII.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P74: REVERSE LINKED LIST II
 *
 * Question
 * Reverse links from position left through right, preserving the rest.
 *
 * Example
 * 1->2, left=1,right=2 -> 2->1.
 *
 * Constraints
 * 1 <= left <= right <= n <= 500.
 *
 * Approach used by edSlash
 * 1. Repeatedly remove the node after the reversed segment head and insert it at the front.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Sublist-reversal visual for 1->2, left=1, right=2:
 *     isolate the section 1->2
 *     reverse its link -> 2->1
 *     reconnect unchanged prefix and suffix
 *     result: 2->1
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P74_ReverseLinkedListII {
    public static ListNode reverseBetween(ListNode head, int leftPosition, int rightPosition) {
        ListNode d = new ListNode(0, head), p = d;
        for (int i = 1; i < leftPosition; i++) p = p.next;
        ListNode q = p.next;
        for (int i = 0; i < rightPosition - leftPosition; i++) {
            ListNode x = q.next;
            q.next = x.next;
            x.next = p.next;
            p.next = x;
        }
        return d.next;
    }

    public static void main(String[] args) {
        System.out.println(reverseBetween(new ListNode(1, new ListNode(2)), 1, 2).val);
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

## 71. Merge In Between Linked Lists

**Class:** `P75_MergeInBetweenLinkedLists`
**Source:** [`P75_MergeInBetweenLinkedLists.java`](P75_MergeInBetweenLinkedLists.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P75: MERGE IN BETWEEN LINKED LISTS

Question
Replace nodes from index a through b in list1 with list2.

Example
[0,1,2], a=1,b=1, [9] -> [0,9,2].

Constraints
3 <= list1 length <= 10^4; 0 <= a <= b < length-1.

Approach used by edSlash
1. Find predecessor at a-1 and successor at b+1, splice list2 between them.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Merge-between visual for [0,1,2], a=1, b=1, [9]:
    keep node 0 before the replacement range
    remove node 1 through node 1
    connect 0 -> 9 -> 2
    result: [0,9,2]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Merge-between visual for [0,1,2], a=1, b=1, [9]:
    keep node 0 before the replacement range
    remove node 1 through node 1
    connect 0 -> 9 -> 2
    result: [0,9,2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P75_MergeInBetweenLinkedLists.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P75: MERGE IN BETWEEN LINKED LISTS
 *
 * Question
 * Replace nodes from index a through b in list1 with list2.
 *
 * Example
 * [0,1,2], a=1,b=1, [9] -> [0,9,2].
 *
 * Constraints
 * 3 <= list1 length <= 10^4; 0 <= a <= b < length-1.
 *
 * Approach used by edSlash
 * 1. Find predecessor at a-1 and successor at b+1, splice list2 between them.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Merge-between visual for [0,1,2], a=1, b=1, [9]:
 *     keep node 0 before the replacement range
 *     remove node 1 through node 1
 *     connect 0 -> 9 -> 2
 *     result: [0,9,2]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P75_MergeInBetweenLinkedLists {
    public static ListNode mergeInBetween(ListNode list1, int startIndex, int endIndex, ListNode list2) {
        ListNode p = list1;
        for (int i = 1; i < startIndex; i++) p = p.next;
        ListNode q = p;
        for (int i = startIndex; i <= endIndex; i++) q = q.next;
        p.next = list2;
        while (list2.next != null) list2 = list2.next;
        list2.next = q.next;
        return list1;
    }

    public static void main(String[] args) {
        System.out.println(mergeInBetween(new ListNode(0, new ListNode(1, new ListNode(2))), 1, 1, new ListNode(9)).next.val);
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

## 72. Merge K Sorted Lists

**Class:** `P76_MergeKSortedLists`
**Source:** [`P76_MergeKSortedLists.java`](P76_MergeKSortedLists.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P76: MERGE K SORTED LISTS

Question
Merge k sorted linked lists into one sorted list.

Example
[1] and [2] -> 1->2.

Constraints
0 <= k <= 10^4; total nodes <= 10^4; each list sorted.

Approach used by edSlash
1. Put each head in a min-heap and repeatedly extract the smallest, adding its successor.
2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
3. Save the next node before changing links, then advance the pointers while preserving the list structure.

Dry run
  Min-heap visual for lists [1] and [2]:
    heap starts with 1 and 2
    poll 1 -> output 1; its list has no next node
    poll 2 -> output 2
    result: 1->2

Complexity
O(n log n) time and O(n) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Min-heap visual for lists [1] and [2]:
    heap starts with 1 and 2
    poll 1 -> output 1; its list has no next node
    poll 2 -> output 2
    result: 1->2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P76_MergeKSortedLists.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P76: MERGE K SORTED LISTS
 *
 * Question
 * Merge k sorted linked lists into one sorted list.
 *
 * Example
 * [1] and [2] -> 1->2.
 *
 * Constraints
 * 0 <= k <= 10^4; total nodes <= 10^4; each list sorted.
 *
 * Approach used by edSlash
 * 1. Put each head in a min-heap and repeatedly extract the smallest, adding its successor.
 * 2. Use pointers to represent the already-processed part and the nodes that still need to be visited.
 * 3. Save the next node before changing links, then advance the pointers while preserving the list structure.
 *
 * Dry run
 *   Min-heap visual for lists [1] and [2]:
 *     heap starts with 1 and 2
 *     poll 1 -> output 1; its list has no next node
 *     poll 2 -> output 2
 *     result: 1->2
 *
 * Complexity
 * O(n log n) time and O(n) auxiliary space.
 */
public class P76_MergeKSortedLists {
    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> q = new PriorityQueue<>((x, y) -> x.val - y.val);
        for (ListNode n : lists) if (n != null) q.add(n);
        ListNode d = new ListNode(), p = d;
        while (!q.isEmpty()) {
            ListNode n = q.poll();
            p.next = n;
            p = n;
            if (n.next != null) q.add(n.next);
        }
        return d.next;
    }

    public static void main(String[] args) {
        System.out.println(mergeKLists(new ListNode[]{new ListNode(1), new ListNode(2)}).val);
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

## 73. Binary Tree Preorder Traversal

**Class:** `P77_BinaryTreePreorderTraversal`
**Source:** [`P77_BinaryTreePreorderTraversal.java`](P77_BinaryTreePreorderTraversal.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P77: BINARY TREE PREORDER TRAVERSAL

Question
Return binary-tree values in root-left-right order.

Example
tree [1,null,2,3] -> [1,2,3].

Constraints
0 <= nodes <= 100; values fit 32-bit integers.

Approach used by edSlash
1. Visit root before recursively traversing left and right subtrees.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Preorder visual for tree [1,null,2,3]:
    visit root 1
    left child is null; visit right child 2
    visit 2's left child 3
    result: [1,2,3]

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Preorder visual for tree [1,null,2,3]:
    visit root 1
    left child is null; visit right child 2
    visit 2's left child 3
    result: [1,2,3]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P77_BinaryTreePreorderTraversal.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P77: BINARY TREE PREORDER TRAVERSAL
 *
 * Question
 * Return binary-tree values in root-left-right order.
 *
 * Example
 * tree [1,null,2,3] -> [1,2,3].
 *
 * Constraints
 * 0 <= nodes <= 100; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Visit root before recursively traversing left and right subtrees.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Preorder visual for tree [1,null,2,3]:
 *     visit root 1
 *     left child is null; visit right child 2
 *     visit 2's left child 3
 *     result: [1,2,3]
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P77_BinaryTreePreorderTraversal {
    public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> o = new ArrayList<>();
        pre(root, o);
        return o;
    }

    static void pre(TreeNode n, List<Integer> o) {
        if (n == null) return;
        o.add(n.val);
        pre(n.left, o);
        pre(n.right, o);
    }

    public static void main(String[] args) {
        System.out.println(preorderTraversal(new TreeNode(1)));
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

## 74. Binary Tree Inorder Traversal

**Class:** `P78_BinaryTreeInorderTraversal`
**Source:** [`P78_BinaryTreeInorderTraversal.java`](P78_BinaryTreeInorderTraversal.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P78: BINARY TREE INORDER TRAVERSAL

Question
Return binary-tree values in left-root-right order.

Example
tree [1,null,2,3] -> [1,3,2].

Constraints
0 <= nodes <= 100; values fit 32-bit integers.

Approach used by edSlash
1. Recursively finish the left subtree, record root, then finish right subtree.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Inorder visual for tree [1,null,2,3]:
    go left from 1 (null), then visit 1
    go right to 2, visit its left child 3 first
    visit 2 last
    result: [1,3,2]

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Inorder visual for tree [1,null,2,3]:
    go left from 1 (null), then visit 1
    go right to 2, visit its left child 3 first
    visit 2 last
    result: [1,3,2]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P78_BinaryTreeInorderTraversal.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P78: BINARY TREE INORDER TRAVERSAL
 *
 * Question
 * Return binary-tree values in left-root-right order.
 *
 * Example
 * tree [1,null,2,3] -> [1,3,2].
 *
 * Constraints
 * 0 <= nodes <= 100; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Recursively finish the left subtree, record root, then finish right subtree.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Inorder visual for tree [1,null,2,3]:
 *     go left from 1 (null), then visit 1
 *     go right to 2, visit its left child 3 first
 *     visit 2 last
 *     result: [1,3,2]
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P78_BinaryTreeInorderTraversal {
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> o = new ArrayList<>();
        in(root, o);
        return o;
    }

    static void in(TreeNode n, List<Integer> o) {
        if (n == null) return;
        in(n.left, o);
        o.add(n.val);
        in(n.right, o);
    }

    public static void main(String[] args) {
        System.out.println(inorderTraversal(new TreeNode(1)));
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

## 75. Binary Tree Postorder Traversal

**Class:** `P79_BinaryTreePostorderTraversal`
**Source:** [`P79_BinaryTreePostorderTraversal.java`](P79_BinaryTreePostorderTraversal.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P79: BINARY TREE POSTORDER TRAVERSAL

Question
Return binary-tree values in left-right-root order.

Example
tree [1,null,2,3] -> [3,2,1].

Constraints
0 <= nodes <= 100; values fit 32-bit integers.

Approach used by edSlash
1. Recursively process both children before recording each root.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Postorder visual for tree [1,null,2,3]:
    visit left subtree (empty)
    visit 2's left child 3
    visit node 2, then root 1
    result: [3,2,1]

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Postorder visual for tree [1,null,2,3]:
    visit left subtree (empty)
    visit 2's left child 3
    visit node 2, then root 1
    result: [3,2,1]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P79_BinaryTreePostorderTraversal.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P79: BINARY TREE POSTORDER TRAVERSAL
 *
 * Question
 * Return binary-tree values in left-right-root order.
 *
 * Example
 * tree [1,null,2,3] -> [3,2,1].
 *
 * Constraints
 * 0 <= nodes <= 100; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Recursively process both children before recording each root.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Postorder visual for tree [1,null,2,3]:
 *     visit left subtree (empty)
 *     visit 2's left child 3
 *     visit node 2, then root 1
 *     result: [3,2,1]
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P79_BinaryTreePostorderTraversal {
    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> o = new ArrayList<>();
        post(root, o);
        return o;
    }

    static void post(TreeNode n, List<Integer> o) {
        if (n == null) return;
        post(n.left, o);
        post(n.right, o);
        o.add(n.val);
    }

    public static void main(String[] args) {
        System.out.println(postorderTraversal(new TreeNode(1)));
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

## 76. Binary Tree Level Order Traversal

**Class:** `P80_BinaryTreeLevelOrderTraversal`
**Source:** [`P80_BinaryTreeLevelOrderTraversal.java`](P80_BinaryTreeLevelOrderTraversal.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P80: BINARY TREE LEVEL ORDER TRAVERSAL

Question
Return values grouped by tree depth from left to right.

Example
tree [3,9,20,null,null,15,7] -> [[3],[9,20],[15,7]].

Constraints
0 <= nodes <= 2000; values fit 32-bit integers.

Approach used by edSlash
1. Use a queue and process exactly its current size as one level.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Level-order queue visual:
    queue [3] -> output [3], enqueue 9 and 20
    queue [9,20] -> output [9,20], enqueue 15 and 7
    queue [15,7] -> output [15,7]
    result: [[3],[9,20],[15,7]]

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Level-order queue visual:
    queue [3] -> output [3], enqueue 9 and 20
    queue [9,20] -> output [9,20], enqueue 15 and 7
    queue [15,7] -> output [15,7]
    result: [[3],[9,20],[15,7]]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P80_BinaryTreeLevelOrderTraversal.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P80: BINARY TREE LEVEL ORDER TRAVERSAL
 *
 * Question
 * Return values grouped by tree depth from left to right.
 *
 * Example
 * tree [3,9,20,null,null,15,7] -> [[3],[9,20],[15,7]].
 *
 * Constraints
 * 0 <= nodes <= 2000; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Use a queue and process exactly its current size as one level.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Level-order queue visual:
 *     queue [3] -> output [3], enqueue 9 and 20
 *     queue [9,20] -> output [9,20], enqueue 15 and 7
 *     queue [15,7] -> output [15,7]
 *     result: [[3],[9,20],[15,7]]
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P80_BinaryTreeLevelOrderTraversal {
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> o = new ArrayList<>();
        if (root == null) return o;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            List<Integer> z = new ArrayList<>();
            for (int n = q.size(); n > 0; n--) {
                TreeNode x = q.remove();
                z.add(x.val);
                if (x.left != null) q.add(x.left);
                if (x.right != null) q.add(x.right);
            }
            o.add(z);
        }
        return o;
    }

    public static void main(String[] args) {
        System.out.println(levelOrder(new TreeNode(1)));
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

## 77. Binary Tree Zigzag Level Order Traversal

**Class:** `P81_BinaryTreeZigzagLevelOrderTraversal`
**Source:** [`P81_BinaryTreeZigzagLevelOrderTraversal.java`](P81_BinaryTreeZigzagLevelOrderTraversal.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P81: BINARY TREE ZIGZAG LEVEL ORDER TRAVERSAL

Question
Return level-order values alternating left-to-right and right-to-left.

Example
[3,9,20,null,null,15,7] -> [[3],[20,9],[15,7]].

Constraints
0 <= nodes <= 2000.

Approach used by edSlash
1. Breadth-first traversal uses a deque output; prepend values on reversed levels.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Zigzag queue visual:
    level 0 left-to-right -> [3]
    level 1 right-to-left -> [20,9]
    level 2 left-to-right -> [15,7]
    result: [[3],[20,9],[15,7]]

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Zigzag queue visual:
    level 0 left-to-right -> [3]
    level 1 right-to-left -> [20,9]
    level 2 left-to-right -> [15,7]
    result: [[3],[20,9],[15,7]]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P81_BinaryTreeZigzagLevelOrderTraversal.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P81: BINARY TREE ZIGZAG LEVEL ORDER TRAVERSAL
 *
 * Question
 * Return level-order values alternating left-to-right and right-to-left.
 *
 * Example
 * [3,9,20,null,null,15,7] -> [[3],[20,9],[15,7]].
 *
 * Constraints
 * 0 <= nodes <= 2000.
 *
 * Approach used by edSlash
 * 1. Breadth-first traversal uses a deque output; prepend values on reversed levels.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Zigzag queue visual:
 *     level 0 left-to-right -> [3]
 *     level 1 right-to-left -> [20,9]
 *     level 2 left-to-right -> [15,7]
 *     result: [[3],[20,9],[15,7]]
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P81_BinaryTreeZigzagLevelOrderTraversal {
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> o = new ArrayList<>();
        if (root == null) return o;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        boolean rev = false;
        while (!q.isEmpty()) {
            LinkedList<Integer> z = new LinkedList<>();
            for (int n = q.size(); n > 0; n--) {
                TreeNode x = q.remove();
                if (rev) z.addFirst(x.val);
                else z.add(x.val);
                if (x.left != null) q.add(x.left);
                if (x.right != null) q.add(x.right);
            }
            o.add(z);
            rev = !rev;
        }
        return o;
    }

    public static void main(String[] args) {
        System.out.println(zigzagLevelOrder(new TreeNode(1)));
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

## 78. Maximum Depth Of Binary Tree

**Class:** `P82_MaximumDepthOfBinaryTree`
**Source:** [`P82_MaximumDepthOfBinaryTree.java`](P82_MaximumDepthOfBinaryTree.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P82: MAXIMUM DEPTH OF BINARY TREE

Question
Return the number of nodes on the longest root-to-leaf path.

Example
tree [3,9,20,null,null,15,7] -> 3.

Constraints
0 <= nodes <= 10^4.

Approach used by edSlash
1. Depth is zero for null; otherwise one plus the larger child depth.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Depth recursion visual for tree [3,9,20,null,null,15,7]:
    depth(9) = 1
    depth(15) = depth(7) = 1, so depth(20) = 2
    depth(3) = 1 + max(1,2) = 3
    return 3

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Depth recursion visual for tree [3,9,20,null,null,15,7]:
    depth(9) = 1
    depth(15) = depth(7) = 1, so depth(20) = 2
    depth(3) = 1 + max(1,2) = 3
    return 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P82_MaximumDepthOfBinaryTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P82: MAXIMUM DEPTH OF BINARY TREE
 *
 * Question
 * Return the number of nodes on the longest root-to-leaf path.
 *
 * Example
 * tree [3,9,20,null,null,15,7] -> 3.
 *
 * Constraints
 * 0 <= nodes <= 10^4.
 *
 * Approach used by edSlash
 * 1. Depth is zero for null; otherwise one plus the larger child depth.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Depth recursion visual for tree [3,9,20,null,null,15,7]:
 *     depth(9) = 1
 *     depth(15) = depth(7) = 1, so depth(20) = 2
 *     depth(3) = 1 + max(1,2) = 3
 *     return 3
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P82_MaximumDepthOfBinaryTree {
    public static int maxDepth(TreeNode root) {
        return root == null ? 0 : 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        System.out.println(maxDepth(new TreeNode(1)));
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

## 79. Balanced Binary Tree

**Class:** `P83_BalancedBinaryTree`
**Source:** [`P83_BalancedBinaryTree.java`](P83_BalancedBinaryTree.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P83: BALANCED BINARY TREE

Question
Determine whether every node's subtree heights differ by at most one.

Example
[3,9,20,null,null,15,7] -> true.

Constraints
0 <= nodes <= 5000.

Approach used by edSlash
1. Return height, or -1 as soon as a subtree is unbalanced, avoiding repeated scans.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Balance visual for tree [3,9,20,null,null,15,7]:
    left subtree height = 1
    right subtree height = 2
    root difference = |1-2| = 1 <= 1
    every subtree satisfies the rule -> true

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Balance visual for tree [3,9,20,null,null,15,7]:
    left subtree height = 1
    right subtree height = 2
    root difference = |1-2| = 1 <= 1
    every subtree satisfies the rule -> true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P83_BalancedBinaryTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P83: BALANCED BINARY TREE
 *
 * Question
 * Determine whether every node's subtree heights differ by at most one.
 *
 * Example
 * [3,9,20,null,null,15,7] -> true.
 *
 * Constraints
 * 0 <= nodes <= 5000.
 *
 * Approach used by edSlash
 * 1. Return height, or -1 as soon as a subtree is unbalanced, avoiding repeated scans.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Balance visual for tree [3,9,20,null,null,15,7]:
 *     left subtree height = 1
 *     right subtree height = 2
 *     root difference = |1-2| = 1 <= 1
 *     every subtree satisfies the rule -> true
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P83_BalancedBinaryTree {
    public static boolean isBalanced(TreeNode root) {
        return h(root) >= 0;
    }

    static int h(TreeNode n) {
        if (n == null) return 0;
        int a = h(n.left), b = h(n.right);
        return a < 0 || b < 0 || Math.abs(a - b) > 1 ? -1 : 1 + Math.max(a, b);
    }

    public static void main(String[] args) {
        System.out.println(isBalanced(new TreeNode(1)));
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

## 80. Symmetric Tree

**Class:** `P84_SymmetricTree`
**Source:** [`P84_SymmetricTree.java`](P84_SymmetricTree.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P84: SYMMETRIC TREE

Question
Determine whether a tree is a mirror of itself around its root.

Example
[1,2,2,3,4,4,3] -> true.

Constraints
0 <= nodes <= 1000.

Approach used by edSlash
1. Compare left subtree with the opposite right subtree recursively.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Mirror-pair visual for [1,2,2,3,4,4,3]:
    compare root children 2 and 2 -> match
    compare outer pair 3 and 3 -> match
    compare inner pair 4 and 4 -> match
    all mirror pairs match -> true

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Mirror-pair visual for [1,2,2,3,4,4,3]:
    compare root children 2 and 2 -> match
    compare outer pair 3 and 3 -> match
    compare inner pair 4 and 4 -> match
    all mirror pairs match -> true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P84_SymmetricTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P84: SYMMETRIC TREE
 *
 * Question
 * Determine whether a tree is a mirror of itself around its root.
 *
 * Example
 * [1,2,2,3,4,4,3] -> true.
 *
 * Constraints
 * 0 <= nodes <= 1000.
 *
 * Approach used by edSlash
 * 1. Compare left subtree with the opposite right subtree recursively.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Mirror-pair visual for [1,2,2,3,4,4,3]:
 *     compare root children 2 and 2 -> match
 *     compare outer pair 3 and 3 -> match
 *     compare inner pair 4 and 4 -> match
 *     all mirror pairs match -> true
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P84_SymmetricTree {
    public static boolean isSymmetric(TreeNode root) {
        return root == null || same(root.left, root.right);
    }

    static boolean same(TreeNode a, TreeNode b) {
        return a == null || b == null ? a == b : a.val == b.val && same(a.left, b.right) && same(a.right, b.left);
    }

    public static void main(String[] args) {
        System.out.println(isSymmetric(new TreeNode(1)));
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

## 81. Diameter Of Binary Tree

**Class:** `P85_DiameterOfBinaryTree`
**Source:** [`P85_DiameterOfBinaryTree.java`](P85_DiameterOfBinaryTree.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P85: DIAMETER OF BINARY TREE

Question
Return the largest number of edges on any path between two tree nodes.

Example
[1,2,3,4,5] -> 3.

Constraints
1 <= nodes <= 10^4.

Approach used by edSlash
1. Postorder height gives longest downward arm; update best with left height plus right height.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Diameter visual for [1,2,3,4,5]:
    subtree at 2 has left and right heights 1 and 1
    path through 2 has 2 edges
    path 4->2->1->3 has 3 edges, which is the best
    return 3

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Diameter visual for [1,2,3,4,5]:
    subtree at 2 has left and right heights 1 and 1
    path through 2 has 2 edges
    path 4->2->1->3 has 3 edges, which is the best
    return 3
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P85_DiameterOfBinaryTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P85: DIAMETER OF BINARY TREE
 *
 * Question
 * Return the largest number of edges on any path between two tree nodes.
 *
 * Example
 * [1,2,3,4,5] -> 3.
 *
 * Constraints
 * 1 <= nodes <= 10^4.
 *
 * Approach used by edSlash
 * 1. Postorder height gives longest downward arm; update best with left height plus right height.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Diameter visual for [1,2,3,4,5]:
 *     subtree at 2 has left and right heights 1 and 1
 *     path through 2 has 2 edges
 *     path 4->2->1->3 has 3 edges, which is the best
 *     return 3
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P85_DiameterOfBinaryTree {
    static int best;

    public static int diameterOfBinaryTree(TreeNode root) {
        best = 0;
        d(root);
        return best;
    }

    static int d(TreeNode n) {
        if (n == null) return 0;
        int a = d(n.left), b = d(n.right);
        best = Math.max(best, a + b);
        return 1 + Math.max(a, b);
    }

    public static void main(String[] args) {
        System.out.println(diameterOfBinaryTree(new TreeNode(1)));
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

## 82. Binary Tree Right Side View

**Class:** `P86_BinaryTreeRightSideView`
**Source:** [`P86_BinaryTreeRightSideView.java`](P86_BinaryTreeRightSideView.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P86: BINARY TREE RIGHT SIDE VIEW

Question
Return the value visible at each depth from the right side.

Example
[1,2,3,null,5,null,4] -> [1,3,4].

Constraints
0 <= nodes <= 100.

Approach used by edSlash
1. Breadth-first traversal records the final node removed from each level.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Right-view level visual:
    level 0: rightmost node is 1
    level 1: rightmost node is 3
    level 2: rightmost node is 4
    result: [1,3,4]

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Right-view level visual:
    level 0: rightmost node is 1
    level 1: rightmost node is 3
    level 2: rightmost node is 4
    result: [1,3,4]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P86_BinaryTreeRightSideView.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P86: BINARY TREE RIGHT SIDE VIEW
 *
 * Question
 * Return the value visible at each depth from the right side.
 *
 * Example
 * [1,2,3,null,5,null,4] -> [1,3,4].
 *
 * Constraints
 * 0 <= nodes <= 100.
 *
 * Approach used by edSlash
 * 1. Breadth-first traversal records the final node removed from each level.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Right-view level visual:
 *     level 0: rightmost node is 1
 *     level 1: rightmost node is 3
 *     level 2: rightmost node is 4
 *     result: [1,3,4]
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P86_BinaryTreeRightSideView {
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> o = new ArrayList<>();
        if (root == null) return o;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode x = null;
            for (int n = q.size(); n > 0; n--) {
                x = q.remove();
                if (x.left != null) q.add(x.left);
                if (x.right != null) q.add(x.right);
            }
            o.add(x.val);
        }
        return o;
    }

    public static void main(String[] args) {
        System.out.println(rightSideView(new TreeNode(1)));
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

## 83. Search In A Binary Search Tree

**Class:** `P87_SearchInABinarySearchTree`
**Source:** [`P87_SearchInABinarySearchTree.java`](P87_SearchInABinarySearchTree.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P87: SEARCH IN A BINARY SEARCH TREE

Question
Return the subtree rooted at value val in a BST.

Example
BST [4,2,7,1,3], val=2 -> subtree rooted at 2.

Constraints
1 <= nodes <= 5000; values unique and BST-ordered.

Approach used by edSlash
1. Compare val with current node and move left or right until found or null.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  BST-search visual for value 2:
    root 4: 2 < 4, move left
    node 2: value matches
    return subtree rooted at 2

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  BST-search visual for value 2:
    root 4: 2 < 4, move left
    node 2: value matches
    return subtree rooted at 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P87_SearchInABinarySearchTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P87: SEARCH IN A BINARY SEARCH TREE
 *
 * Question
 * Return the subtree rooted at value val in a BST.
 *
 * Example
 * BST [4,2,7,1,3], val=2 -> subtree rooted at 2.
 *
 * Constraints
 * 1 <= nodes <= 5000; values unique and BST-ordered.
 *
 * Approach used by edSlash
 * 1. Compare val with current node and move left or right until found or null.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   BST-search visual for value 2:
 *     root 4: 2 < 4, move left
 *     node 2: value matches
 *     return subtree rooted at 2
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P87_SearchInABinarySearchTree {
    public static TreeNode searchBST(TreeNode root, int value) {
        while (root != null && root.val != value) root = value < root.val ? root.left : root.right;
        return root;
    }

    public static void main(String[] args) {
        System.out.println(searchBST(new TreeNode(2), 2).val);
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

## 84. Insert Into A Binary Search Tree

**Class:** `P88_InsertIntoABinarySearchTree`
**Source:** [`P88_InsertIntoABinarySearchTree.java`](P88_InsertIntoABinarySearchTree.java)
**Pattern:** Binary search

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P88: INSERT INTO A BINARY SEARCH TREE

Question
Insert a value into a BST while preserving ordering.

Example
BST [4,2,7], insert 5 -> [4,2,7,null,null,5].

Constraints
0 <= nodes <= 5000; values are unique.

Approach used by edSlash
1. Recurse toward the proper null child according to comparison.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  BST-insert visual for value 5:
    at 4: 5 > 4, move right to 7
    at 7: 5 < 7, move left
    left child is null, insert 5 there

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  BST-insert visual for value 5:
    at 4: 5 > 4, move right to 7
    at 7: 5 < 7, move left
    left child is null, insert 5 there
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P88_InsertIntoABinarySearchTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P88: INSERT INTO A BINARY SEARCH TREE
 *
 * Question
 * Insert a value into a BST while preserving ordering.
 *
 * Example
 * BST [4,2,7], insert 5 -> [4,2,7,null,null,5].
 *
 * Constraints
 * 0 <= nodes <= 5000; values are unique.
 *
 * Approach used by edSlash
 * 1. Recurse toward the proper null child according to comparison.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   BST-insert visual for value 5:
 *     at 4: 5 > 4, move right to 7
 *     at 7: 5 < 7, move left
 *     left child is null, insert 5 there
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P88_InsertIntoABinarySearchTree {
    public static TreeNode insertIntoBST(TreeNode root, int value) {
        if (root == null) return new TreeNode(value);
        if (value < root.val) root.left = insertIntoBST(root.left, value);
        else root.right = insertIntoBST(root.right, value);
        return root;
    }

    public static void main(String[] args) {
        System.out.println(insertIntoBST(new TreeNode(2), 1).left.val);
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

## 85. Delete Node In A B S T

**Class:** `P89_DeleteNodeInABST`
**Source:** [`P89_DeleteNodeInABST.java`](P89_DeleteNodeInABST.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P89: DELETE NODE IN ABST

Question
Delete a key from a BST and preserve its ordering.

Example
BST [5,3,6,2,4,null,7], delete 3 -> valid BST rooted at 5.

Constraints
0 <= nodes <= 5000; keys are unique.

Approach used by edSlash
1. Find key; replace a two-child node with its right-subtree successor, then delete successor.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  BST-delete visual for key 3:
    at 5: 3 < 5, move left to 3
    node 3 has two children; replace it with its inorder successor 4
    remove the original successor node 4
    the tree remains a valid BST

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  BST-delete visual for key 3:
    at 5: 3 < 5, move left to 3
    node 3 has two children; replace it with its inorder successor 4
    remove the original successor node 4
    the tree remains a valid BST
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P89_DeleteNodeInABST.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P89: DELETE NODE IN ABST
 *
 * Question
 * Delete a key from a BST and preserve its ordering.
 *
 * Example
 * BST [5,3,6,2,4,null,7], delete 3 -> valid BST rooted at 5.
 *
 * Constraints
 * 0 <= nodes <= 5000; keys are unique.
 *
 * Approach used by edSlash
 * 1. Find key; replace a two-child node with its right-subtree successor, then delete successor.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   BST-delete visual for key 3:
 *     at 5: 3 < 5, move left to 3
 *     node 3 has two children; replace it with its inorder successor 4
 *     remove the original successor node 4
 *     the tree remains a valid BST
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P89_DeleteNodeInABST {
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.val) root.left = deleteNode(root.left, key);
        else if (key > root.val) root.right = deleteNode(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            TreeNode s = root.right;
            while (s.left != null) s = s.left;
            root.val = s.val;
            root.right = deleteNode(root.right, s.val);
        }
        return root;
    }

    public static void main(String[] args) {
        System.out.println(deleteNode(new TreeNode(1), 1));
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

## 86. Convert Sorted Array To B S T

**Class:** `P90_ConvertSortedArrayToBST`
**Source:** [`P90_ConvertSortedArrayToBST.java`](P90_ConvertSortedArrayToBST.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P90: CONVERT SORTED ARRAY TO BST

Question
Create a height-balanced BST from a sorted array.

Example
[-10,-3,0,5,9] -> root 0 in one valid balanced tree.

Constraints
1 <= n <= 10^4; array strictly increasing.

Approach used by edSlash
1. Choose midpoint as root and recursively build left and right halves.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Balanced-BST visual for [-10,-3,0,5,9]:
    choose middle value 0 as root
    recursively build left subtree from [-10,-3]
    recursively build right subtree from [5,9]
    root of one valid balanced tree is 0

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Balanced-BST visual for [-10,-3,0,5,9]:
    choose middle value 0 as root
    recursively build left subtree from [-10,-3]
    recursively build right subtree from [5,9]
    root of one valid balanced tree is 0
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P90_ConvertSortedArrayToBST.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P90: CONVERT SORTED ARRAY TO BST
 *
 * Question
 * Create a height-balanced BST from a sorted array.
 *
 * Example
 * [-10,-3,0,5,9] -> root 0 in one valid balanced tree.
 *
 * Constraints
 * 1 <= n <= 10^4; array strictly increasing.
 *
 * Approach used by edSlash
 * 1. Choose midpoint as root and recursively build left and right halves.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Balanced-BST visual for [-10,-3,0,5,9]:
 *     choose middle value 0 as root
 *     recursively build left subtree from [-10,-3]
 *     recursively build right subtree from [5,9]
 *     root of one valid balanced tree is 0
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P90_ConvertSortedArrayToBST {
    public static TreeNode sortedArrayToBST(int[] nums) {
        return b(nums, 0, nums.length - 1);
    }

    static TreeNode b(int[] nums, int l, int r) {
        if (l > r) return null;
        int m = (l + r) / 2;
        return new TreeNode(nums[m], b(nums, l, m - 1), b(nums, m + 1, r));
    }

    public static void main(String[] args) {
        System.out.println(sortedArrayToBST(new int[]{-10, -3, 0, 5, 9}).val);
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

## 87. Kth Smallest Element In B S T

**Class:** `P91_KthSmallestElementInBST`
**Source:** [`P91_KthSmallestElementInBST.java`](P91_KthSmallestElementInBST.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P91: KTH SMALLEST ELEMENT IN BST

Question
Return the kth smallest key in a BST.

Example
BST [3,1,4,null,2], k=1 -> 1.

Constraints
1 <= k <= nodes <= 10^4; keys unique.

Approach used by edSlash
1. Iterative inorder traversal visits BST keys in sorted order; stop at kth visit.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Inorder/BST-order visual for [3,1,4,null,2], k = 1:
    inorder traversal visits 1, then 2, then 3, then 4
    the first visited value is the smallest value
    return 1

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Inorder/BST-order visual for [3,1,4,null,2], k = 1:
    inorder traversal visits 1, then 2, then 3, then 4
    the first visited value is the smallest value
    return 1
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P91_KthSmallestElementInBST.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P91: KTH SMALLEST ELEMENT IN BST
 *
 * Question
 * Return the kth smallest key in a BST.
 *
 * Example
 * BST [3,1,4,null,2], k=1 -> 1.
 *
 * Constraints
 * 1 <= k <= nodes <= 10^4; keys unique.
 *
 * Approach used by edSlash
 * 1. Iterative inorder traversal visits BST keys in sorted order; stop at kth visit.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Inorder/BST-order visual for [3,1,4,null,2], k = 1:
 *     inorder traversal visits 1, then 2, then 3, then 4
 *     the first visited value is the smallest value
 *     return 1
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P91_KthSmallestElementInBST {
    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> s = new ArrayDeque<>();
        while (true) {
            while (root != null) {
                s.push(root);
                root = root.left;
            }
            root = s.pop();
            if (--k == 0) return root.val;
            root = root.right;
        }
    }

    public static void main(String[] args) {
        System.out.println(kthSmallest(new TreeNode(2, new TreeNode(1), new TreeNode(3)), 1));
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

## 88. Lowest Common Ancestor Of B S T

**Class:** `P92_LowestCommonAncestorOfBST`
**Source:** [`P92_LowestCommonAncestorOfBST.java`](P92_LowestCommonAncestorOfBST.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P92: LOWEST COMMON ANCESTOR OF BST

Question
Find the lowest node whose subtree contains p and q in a BST.

Example
BST [6,2,8,0,4,7,9], p=2,q=8 -> 6.

Constraints
All values unique; p and q exist in the BST.

Approach used by edSlash
1. If both values are smaller go left; both larger go right; otherwise current node splits them.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  BST-LCA visual for p=2 and q=8:
    root 6 lies between 2 and 8
    one target is on each side of 6
    first split point is 6, so return 6

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  BST-LCA visual for p=2 and q=8:
    root 6 lies between 2 and 8
    one target is on each side of 6
    first split point is 6, so return 6
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P92_LowestCommonAncestorOfBST.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P92: LOWEST COMMON ANCESTOR OF BST
 *
 * Question
 * Find the lowest node whose subtree contains p and q in a BST.
 *
 * Example
 * BST [6,2,8,0,4,7,9], p=2,q=8 -> 6.
 *
 * Constraints
 * All values unique; p and q exist in the BST.
 *
 * Approach used by edSlash
 * 1. If both values are smaller go left; both larger go right; otherwise current node splits them.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   BST-LCA visual for p=2 and q=8:
 *     root 6 lies between 2 and 8
 *     one target is on each side of 6
 *     first split point is 6, so return 6
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P92_LowestCommonAncestorOfBST {
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode firstNode, TreeNode secondNode) {
        while (root != null) {
            if (firstNode.val < root.val && secondNode.val < root.val) root = root.left;
            else if (firstNode.val > root.val && secondNode.val > root.val) root = root.right;
            else return root;
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(lowestCommonAncestor(new TreeNode(2, new TreeNode(1), new TreeNode(3)), new TreeNode(1), new TreeNode(3)).val);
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

## 89. Convert Sorted List To B S T

**Class:** `P93_ConvertSortedListToBST`
**Source:** [`P93_ConvertSortedListToBST.java`](P93_ConvertSortedListToBST.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P93: CONVERT SORTED LIST TO BST

Question
Create a height-balanced BST from a sorted singly linked list.

Example
1->2->3 -> root 2.

Constraints
0 <= n <= 2*10^4; list sorted strictly increasing.

Approach used by edSlash
1. Copy list values, choose midpoint recursively, and build both halves.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Sorted-list-to-BST visual for 1->2->3:
    copy values in sorted order -> [1,2,3]
    choose middle value 2 as root
    values 1 and 3 become the left and right children
    return root 2

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Sorted-list-to-BST visual for 1->2->3:
    copy values in sorted order -> [1,2,3]
    choose middle value 2 as root
    values 1 and 3 become the left and right children
    return root 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P93_ConvertSortedListToBST.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P93: CONVERT SORTED LIST TO BST
 *
 * Question
 * Create a height-balanced BST from a sorted singly linked list.
 *
 * Example
 * 1->2->3 -> root 2.
 *
 * Constraints
 * 0 <= n <= 2*10^4; list sorted strictly increasing.
 *
 * Approach used by edSlash
 * 1. Copy list values, choose midpoint recursively, and build both halves.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Sorted-list-to-BST visual for 1->2->3:
 *     copy values in sorted order -> [1,2,3]
 *     choose middle value 2 as root
 *     values 1 and 3 become the left and right children
 *     return root 2
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P93_ConvertSortedListToBST {
    public static TreeNode sortedListToBST(ListNode head) {
        ArrayList<Integer> a = new ArrayList<>();
        for (; head != null; head = head.next) a.add(head.val);
        return b(a, 0, a.size() - 1);
    }

    static TreeNode b(ArrayList<Integer> a, int l, int r) {
        if (l > r) return null;
        int m = (l + r) / 2;
        return new TreeNode(a.get(m), b(a, l, m - 1), b(a, m + 1, r));
    }

    public static void main(String[] args) {
        System.out.println(sortedListToBST(new ListNode(1, new ListNode(2, new ListNode(3)))).val);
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

## 90. Balance B S T

**Class:** `P94_BalanceBST`
**Source:** [`P94_BalanceBST.java`](P94_BalanceBST.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P94: BALANCE BST

Question
Rebuild an unbalanced BST into a height-balanced BST with the same keys.

Example
BST 1->2->3 -> balanced root 2.

Constraints
1 <= nodes <= 10^4; input is a valid BST.

Approach used by edSlash
1. Inorder produces sorted keys; midpoint recursion rebuilds a balanced tree.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Balance-BST visual for 1->2->3:
    inorder values are [1,2,3]
    choose middle value 2 as the new root
    attach 1 to the left and 3 to the right
    return balanced root 2

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Balance-BST visual for 1->2->3:
    inorder values are [1,2,3]
    choose middle value 2 as the new root
    attach 1 to the left and 3 to the right
    return balanced root 2
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P94_BalanceBST.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P94: BALANCE BST
 *
 * Question
 * Rebuild an unbalanced BST into a height-balanced BST with the same keys.
 *
 * Example
 * BST 1->2->3 -> balanced root 2.
 *
 * Constraints
 * 1 <= nodes <= 10^4; input is a valid BST.
 *
 * Approach used by edSlash
 * 1. Inorder produces sorted keys; midpoint recursion rebuilds a balanced tree.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Balance-BST visual for 1->2->3:
 *     inorder values are [1,2,3]
 *     choose middle value 2 as the new root
 *     attach 1 to the left and 3 to the right
 *     return balanced root 2
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P94_BalanceBST {
    public static TreeNode balanceBST(TreeNode root) {
        List<Integer> a = new ArrayList<>();
        in(root, a);
        return b(a, 0, a.size() - 1);
    }

    static void in(TreeNode n, List<Integer> a) {
        if (n == null) return;
        in(n.left, a);
        a.add(n.val);
        in(n.right, a);
    }

    static TreeNode b(List<Integer> a, int l, int root) {
        if (l > root) return null;
        int m = (l + root) / 2;
        return new TreeNode(a.get(m), b(a, l, m - 1), b(a, m + 1, root));
    }

    public static void main(String[] args) {
        System.out.println(balanceBST(new TreeNode(1)).val);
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

## 91. B S T To Greater Sum Tree

**Class:** `P95_BSTToGreaterSumTree`
**Source:** [`P95_BSTToGreaterSumTree.java`](P95_BSTToGreaterSumTree.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P95: BST TO GREATER SUM TREE

Question
Replace each BST key with itself plus every key greater than it.

Example
BST [4,1,6,0,2,5,7] -> node 4 becomes 22.

Constraints
1 <= nodes <= 100; keys are unique.

Approach used by edSlash
1. Reverse inorder visits descending keys while maintaining cumulative sum.
2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
3. The base case for a null node stops the recursion and supplies the identity value for the combination.

Dry run
  Reverse-inorder GST visual for [4,1,6,0,2,5,7]:
    visit values in descending order: 7,6,5,4,2,1,0
    running sum at 7 = 7; at 6 = 13; at 5 = 18
    running sum at 4 = 22, so node 4 becomes 22
    continue updating smaller values with the running sum

Complexity
O(n) time and O(h) auxiliary space, where h is tree height.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Reverse-inorder GST visual for [4,1,6,0,2,5,7]:
    visit values in descending order: 7,6,5,4,2,1,0
    running sum at 7 = 7; at 6 = 13; at 5 = 18
    running sum at 4 = 22, so node 4 becomes 22
    continue updating smaller values with the running sum
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P95_BSTToGreaterSumTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P95: BST TO GREATER SUM TREE
 *
 * Question
 * Replace each BST key with itself plus every key greater than it.
 *
 * Example
 * BST [4,1,6,0,2,5,7] -> node 4 becomes 22.
 *
 * Constraints
 * 1 <= nodes <= 100; keys are unique.
 *
 * Approach used by edSlash
 * 1. Reverse inorder visits descending keys while maintaining cumulative sum.
 * 2. Solve the same problem for the left and right subtrees, then combine their results at the current node.
 * 3. The base case for a null node stops the recursion and supplies the identity value for the combination.
 *
 * Dry run
 *   Reverse-inorder GST visual for [4,1,6,0,2,5,7]:
 *     visit values in descending order: 7,6,5,4,2,1,0
 *     running sum at 7 = 7; at 6 = 13; at 5 = 18
 *     running sum at 4 = 22, so node 4 becomes 22
 *     continue updating smaller values with the running sum
 *
 * Complexity
 * O(n) time and O(h) auxiliary space, where h is tree height.
 */
public class P95_BSTToGreaterSumTree {
    static int sum;

    public static TreeNode bstToGst(TreeNode root) {
        sum = 0;
        go(root);
        return root;
    }

    static void go(TreeNode n) {
        if (n == null) return;
        go(n.right);
        sum += n.val;
        n.val = sum;
        go(n.left);
    }

    public static void main(String[] args) {
        System.out.println(bstToGst(new TreeNode(1)).val);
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

## 92. Climbing Stairs

**Class:** `P96_ClimbingStairs`
**Source:** [`P96_ClimbingStairs.java`](P96_ClimbingStairs.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P96: CLIMBING STAIRS

Question
Count ways to reach step n using one- or two-step moves.

Example
n=3 -> 3 ways: 1+1+1, 1+2, 2+1.

Constraints
1 <= n <= 45.

Approach used by edSlash
1. The ways recurrence is dp[n]=dp[n-1]+dp[n-2], stored in two variables.
2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
3. Update the state in the same order as the recurrence so each iteration represents one more input position.

Dry run
  Stair-count visual for n = 3:
    ways(1) = 1: [1]
    ways(2) = 2: [1+1], [2]
    ways(3) = ways(2)+ways(1) = 2+1 = 3
    ways are [1+1+1], [1+2], [2+1]

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Stair-count visual for n = 3:
    ways(1) = 1: [1]
    ways(2) = 2: [1+1], [2]
    ways(3) = ways(2)+ways(1) = 2+1 = 3
    ways are [1+1+1], [1+2], [2+1]
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P96_ClimbingStairs.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P96: CLIMBING STAIRS
 *
 * Question
 * Count ways to reach step n using one- or two-step moves.
 *
 * Example
 * n=3 -> 3 ways: 1+1+1, 1+2, 2+1.
 *
 * Constraints
 * 1 <= n <= 45.
 *
 * Approach used by edSlash
 * 1. The ways recurrence is dp[n]=dp[n-1]+dp[n-2], stored in two variables.
 * 2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
 * 3. Update the state in the same order as the recurrence so each iteration represents one more input position.
 *
 * Dry run
 *   Stair-count visual for n = 3:
 *     ways(1) = 1: [1]
 *     ways(2) = 2: [1+1], [2]
 *     ways(3) = ways(2)+ways(1) = 2+1 = 3
 *     ways are [1+1+1], [1+2], [2+1]
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P96_ClimbingStairs {
    public static int climbStairs(int n) {
        int a = 1, b = 1;
        for (int i = 0; i < n; i++) {
            int target = a + b;
            a = b;
            b = target;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(3));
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

## 93. House Robber

**Class:** `P97_HouseRobber`
**Source:** [`P97_HouseRobber.java`](P97_HouseRobber.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P97: HOUSE ROBBER

Question
Maximize stolen money without robbing adjacent houses.

Example
[2,7,9,3,1] -> 12.

Constraints
1 <= n <= 100; amounts are non-negative.

Approach used by edSlash
1. For each house choose skip current or rob it plus best through two houses back.
2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
3. Update the state in the same order as the recurrence so each iteration represents one more input position.

Dry run
  House-robber state visual for [2,7,9,3,1]:
    house 2 -> best = 2
    house 7 -> best = 7
    house 9 -> max(7,2+9) = 11
    house 3 -> max(11,7+3) = 11; house 1 -> max(11,11+1) = 12
    return 12

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  House-robber state visual for [2,7,9,3,1]:
    house 2 -> best = 2
    house 7 -> best = 7
    house 9 -> max(7,2+9) = 11
    house 3 -> max(11,7+3) = 11; house 1 -> max(11,11+1) = 12
    return 12
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P97_HouseRobber.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P97: HOUSE ROBBER
 *
 * Question
 * Maximize stolen money without robbing adjacent houses.
 *
 * Example
 * [2,7,9,3,1] -> 12.
 *
 * Constraints
 * 1 <= n <= 100; amounts are non-negative.
 *
 * Approach used by edSlash
 * 1. For each house choose skip current or rob it plus best through two houses back.
 * 2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
 * 3. Update the state in the same order as the recurrence so each iteration represents one more input position.
 *
 * Dry run
 *   House-robber state visual for [2,7,9,3,1]:
 *     house 2 -> best = 2
 *     house 7 -> best = 7
 *     house 9 -> max(7,2+9) = 11
 *     house 3 -> max(11,7+3) = 11; house 1 -> max(11,11+1) = 12
 *     return 12
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P97_HouseRobber {
    public static int rob(int[] nums) {
        int prev = 0, cur = 0;
        for (int x : nums) {
            int target = cur;
            cur = Math.max(cur, prev + x);
            prev = target;
        }
        return cur;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{2, 7, 9, 3, 1}));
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

## 94. Maximum Subarray

**Class:** `P98_MaximumSubarray`
**Source:** [`P98_MaximumSubarray.java`](P98_MaximumSubarray.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P98: MAXIMUM SUBARRAY

Question
Find the contiguous subarray with maximum sum.

Example
[-2,1,-3,4,-1,2,1,-5,4] -> 6 from [4,-1,2,1].

Constraints
1 <= n <= 10^5; values fit 32-bit integers.

Approach used by edSlash
1. Kadane's recurrence keeps the best subarray ending at the current element.
2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
3. Update the state in the same order as the recurrence so each iteration represents one more input position.

Dry run
  Kadane-state visual for [-2,1,-3,4,-1,2,1,-5,4]:
    restart at 1 after the negative prefix
    best subarray grows: [4] -> [4,-1,2,1] with sum 6
    later values do not exceed 6
    return 6

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Kadane-state visual for [-2,1,-3,4,-1,2,1,-5,4]:
    restart at 1 after the negative prefix
    best subarray grows: [4] -> [4,-1,2,1] with sum 6
    later values do not exceed 6
    return 6
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P98_MaximumSubarray.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P98: MAXIMUM SUBARRAY
 *
 * Question
 * Find the contiguous subarray with maximum sum.
 *
 * Example
 * [-2,1,-3,4,-1,2,1,-5,4] -> 6 from [4,-1,2,1].
 *
 * Constraints
 * 1 <= n <= 10^5; values fit 32-bit integers.
 *
 * Approach used by edSlash
 * 1. Kadane's recurrence keeps the best subarray ending at the current element.
 * 2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
 * 3. Update the state in the same order as the recurrence so each iteration represents one more input position.
 *
 * Dry run
 *   Kadane-state visual for [-2,1,-3,4,-1,2,1,-5,4]:
 *     restart at 1 after the negative prefix
 *     best subarray grows: [4] -> [4,-1,2,1] with sum 6
 *     later values do not exceed 6
 *     return 6
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P98_MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        int best = nums[0], cur = 0;
        for (int x : nums) {
            cur = Math.max(x, cur + x);
            best = Math.max(best, cur);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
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

## 95. Jump Game

**Class:** `P99_JumpGame`
**Source:** [`P99_JumpGame.java`](P99_JumpGame.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P99: JUMP GAME

Question
Determine whether the last index is reachable using jump lengths.

Example
[2,3,1,1,4] -> true.

Constraints
1 <= n <= 10^4; nums[i] >= 0.

Approach used by edSlash
1. Track the farthest reachable index and stop if an index lies beyond it.
2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
3. Update the state in the same order as the recurrence so each iteration represents one more input position.

Dry run
  Reachability visual for [2,3,1,1,4]:
    start at index 0, maximum reachable index = 2
    index 1 extends reach to 4
    index 4 is reachable, so the last position can be reached
    return true

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Reachability visual for [2,3,1,1,4]:
    start at index 0, maximum reachable index = 2
    index 1 extends reach to 4
    index 4 is reachable, so the last position can be reached
    return true
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P99_JumpGame.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P99: JUMP GAME
 *
 * Question
 * Determine whether the last index is reachable using jump lengths.
 *
 * Example
 * [2,3,1,1,4] -> true.
 *
 * Constraints
 * 1 <= n <= 10^4; nums[i] >= 0.
 *
 * Approach used by edSlash
 * 1. Track the farthest reachable index and stop if an index lies beyond it.
 * 2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
 * 3. Update the state in the same order as the recurrence so each iteration represents one more input position.
 *
 * Dry run
 *   Reachability visual for [2,3,1,1,4]:
 *     start at index 0, maximum reachable index = 2
 *     index 1 extends reach to 4
 *     index 4 is reachable, so the last position can be reached
 *     return true
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P99_JumpGame {
    public static boolean canJump(int[] nums) {
        int reach = 0;
        for (int i = 0; i < nums.length && i <= reach; i++) reach = Math.max(reach, i + nums[i]);
        return reach >= nums.length - 1;
    }

    public static void main(String[] args) {
        System.out.println(canJump(new int[]{2, 3, 1, 1, 4}));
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

## 96. Best Time To Buy And Sell Stock

**Class:** `P100_BestTimeToBuyAndSellStock`
**Source:** [`P100_BestTimeToBuyAndSellStock.java`](P100_BestTimeToBuyAndSellStock.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
DSA BASIC P100: BEST TIME TO BUY AND SELL STOCK

Question
Maximize profit from one buy followed by one sell.

Example
[7,1,5,3,6,4] -> 5 (buy 1, sell 6).

Constraints
1 <= n <= 10^5; prices are non-negative.

Approach used by edSlash
1. Track the smallest price seen before today and maximize today’s price minus that minimum.
2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
3. Update the state in the same order as the recurrence so each iteration represents one more input position.

Dry run
  Profit-state visual for [7,1,5,3,6,4]:
    minimum price starts at 7; profit = 0
    read 1 -> minimum price becomes 1
    read 5 -> profit = 5-1 = 4
    read 6 -> profit = 6-1 = 5, the best result
    return 5

Complexity
O(n) time and O(1) auxiliary space.
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Dry run
  Profit-state visual for [7,1,5,3,6,4]:
    minimum price starts at 7; profit = 0
    read 1 -> minimum price becomes 1
    read 5 -> profit = 5-1 = 4
    read 6 -> profit = 6-1 = 5, the best result
    return 5
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `P100_BestTimeToBuyAndSellStock.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;


/*
 * DSA BASIC P100: BEST TIME TO BUY AND SELL STOCK
 *
 * Question
 * Maximize profit from one buy followed by one sell.
 *
 * Example
 * [7,1,5,3,6,4] -> 5 (buy 1, sell 6).
 *
 * Constraints
 * 1 <= n <= 10^5; prices are non-negative.
 *
 * Approach used by edSlash
 * 1. Track the smallest price seen before today and maximize today’s price minus that minimum.
 * 2. Keep only the previous states needed to calculate the next state instead of recomputing earlier answers.
 * 3. Update the state in the same order as the recurrence so each iteration represents one more input position.
 *
 * Dry run
 *   Profit-state visual for [7,1,5,3,6,4]:
 *     minimum price starts at 7; profit = 0
 *     read 1 -> minimum price becomes 1
 *     read 5 -> profit = 5-1 = 4
 *     read 6 -> profit = 6-1 = 5, the best result
 *     return 5
 *
 * Complexity
 * O(n) time and O(1) auxiliary space.
 */
public class P100_BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] nums) {
        int min = Integer.MAX_VALUE, ans = 0;
        for (int x : nums) {
            min = Math.min(min, x);
            ans = Math.max(ans, x - min);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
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

## 97. You are given two non-empty linked lists representing two non-negative integers [00:00:23].

**Class:** `AddTwoNumbers`
**Source:** [`AddTwoNumbers.java`](AddTwoNumbers.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Shared Definition for Singly-Linked List Node.
<p>
<p>
/**
PROBLEM STATEMENT:
You are given two non-empty linked lists representing two non-negative integers [00:00:23].
The digits are stored in reverse order, and each of their nodes contains a single digit [00:00:27].
Add the two numbers and return the sum as a linked list [00:00:54].
<p>
EXAMPLES & EXPLANATION:
Example 1: l1 = [2, 4, 3], l2 = [5, 6, 4] [00:00:34, 00:01:09]
- Digit Addition:
- ones: 2 + 5 = 7 (carry = 0) [00:01:00]
- tens: 4 + 6 = 10 -> digit = 0, carry = 1 [00:01:03]
- hundreds: 3 + 4 + 1(carry) = 8 (carry = 0) [00:01:07]
- Result: [7, 0, 8] (represents 342 + 465 = 807 in reverse order) [00:01:13].
<p>
Example 2: l1 = [4, 7, 3, 9], l2 = [1, 6, 5, 7] (Simulated inside video explanation [00:16:58, 00:21:48])
- Digits processing:
- 4 + 1 + 0 = 5 -> append 5 (carry = 0) [00:17:58]
- 7 + 6 + 0 = 13 -> append 3 (carry = 1) [00:18:52]
- 3 + 5 + 1 = 9 -> append 9 (carry = 0) [00:19:44]
- 9 + 7 + 0 = 16 -> append 6 (carry = 1) [00:20:30]
- Loop ends, leftover carry = 1 -> append trailing node 1 [00:21:12].
- Result: [5, 3, 9, 6, 1] [00:21:33]
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Dummy Anchor with Dynamic Carry Propagation):
• Pointer & Variable Initialization:
- Early null checks: if `l1 == null` return `l2`; if `l2 == null` return `l1` [00:07:59, 00:08:19].
- `dummy = new ListNode(-1)` serves as construction anchor [00:02:46, 00:08:40].
- `ans = dummy` captures starting reference for final return [00:06:05, 00:09:15].
- Iterators `pointer1 = l1`, `pointer2 = l2`, and tracking scalar `carry = 0` [00:09:29, 00:11:42].
• Condition Boundaries:
- Main traversal loop condition: `while (pointer1 != null || pointer2 != null)` [00:09:48, 00:10:10].
- Safe ternary value extraction: if pointer is non-null take `val`; else assume `0` [00:10:37, 00:11:11].
- Carry update: `carry = sum / 10` [00:12:12].
- Digit extraction: `d = sum % 10` [00:11:59].
- Safe pointer advancement: if `pointer != null`, move to `pointer.next`; else keep `null` [00:13:04, 00:13:28].
- Post-loop leftover carry: `if (carry > 0)` append trailing node storing `carry` value [00:14:02, 00:14:18].
• Operational Steps:
1. Create `dummy` (-1) node and `ans = dummy` reference [00:08:40, 00:09:15].
2. Iterate as long as at least one list has remaining nodes (`pointer1 != null || pointer2 != null`) [00:09:48].
3. Extract `v1` and `v2` safely using ternary null checks [00:10:37, 00:11:11].
4. Compute total `sum = v1 + v2 + carry` [00:11:34, 00:11:47].
5. Calculate `d = sum % 10` and `carry = sum / 10` [00:11:59, 00:12:12].
6. Create new node with digit `d`, attach to `dummy.next`, advance `dummy = dummy.next` [00:12:18, 00:12:40].
7. Safely advance list iterators [00:13:04, 00:13:28].
8. Append trailing node if `carry > 0` after loop ends [00:14:02, 00:14:18].
9. Return `ans.next` [00:14:25].
• Time Complexity: O(max(N, M)) - Linear pass bounded by the longer of the two input lists.
• Space Complexity: O(max(N, M)) - Allocated for the new result linked list.
• LOGIC BEHIND THIS APPROACH:
Lists represent numbers in reverse order [00:00:27].
The logical OR (`||`) loop condition handles lists of unequal lengths without early termination [00:10:10].
Defaulting missing nodes to `0` prevents `NullPointerException` errors [00:07:29, 00:10:57].
Extracting carry via integer division (`/ 10`) and node digits via modulo (`% 10`) handles high-order numeric overflow seamlessly [00:03:51, 00:12:12].
<p>
---
VISUAL DRY RUN (APPROACH 1: Dummy Anchor - l1 = [2, 4], l2 = [5, 6, 4]):
Initial: dummy(-1), ans = dummy, carry = 0, p1 = 2, p2 = 5 [00:17:28]
<p>
Iteration 1:
- v1 = 2, v2 = 5
- sum = 2 + 5 + 0 = 7 -> d = 7, carry = 0 [00:17:58]
- dummy.next = Node(7), dummy = Node(7)
- p1 = 4, p2 = 6
<p>
Iteration 2:
- v1 = 4, v2 = 6
- sum = 4 + 6 + 0 = 10 -> d = 0, carry = 1 [00:18:52]
- dummy.next = Node(0), dummy = Node(0)
- p1 = null, p2 = 4
<p>
Iteration 3:
- p1 is null -> v1 = 0 (defaulted safely) [00:10:57]
- v2 = 4
- sum = 0 + 4 + 1 = 5 -> d = 5, carry = 0
- dummy.next = Node(5), dummy = Node(5)
- p1 = null, p2 = null
<p>
Loop terminates. Leftover carry = 0.
Return ans.next -> [7, 0, 5].
<p>
---
VISUAL DRY RUN (APPROACH 2: Recursive Addition Strategy - l1 = [2, 4], l2 = [5, 6]):
addHelper(l1, l2, carry = 0):
- Frame 1: sum = 2 + 5 + 0 = 7 -> node(7), next = addHelper(4, 6, 0)
- Frame 2: sum = 4 + 6 + 0 = 10 -> node(0), next = addHelper(null, null, 1)
- Frame 3: l1=null, l2=null, carry=1 -> returns node(1)
Unwinds to form [7 -> 0 -> 1].

APPROACH 1: Dummy Anchor with Dynamic Carry Propagation (Anchor Strategy)
Base Cases: if either list is null, return the non-null list directly [00:07:59, 00:08:19]
Dummy node initialization [00:08:40]
Loop as long as at least one list contains unprocessed nodes [00:09:48, 00:10:10]
Extract digit value from l1 safely; default to 0 if null [00:10:37, 00:10:57]
Extract digit value from l2 safely; default to 0 if null [00:11:11, 00:11:19]
Compute running digit sum [00:11:34, 00:11:47]
Create new result node and link to dummy chain [00:12:18, 00:12:40]
Safely advance list 1 iterator [00:13:04, 00:13:23]
Safely advance list 2 iterator [00:13:28, 00:13:39]
Post-loop check: if a leftover carry exists, append an extra digit node [00:14:02, 00:14:18]
APPROACH 2: Pure Recursive Addition Strategy
Solves digit addition recursively frame-by-frame, passing carry down the call stack.
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Addition 342 + 465 = 807) ---
--- TEST CASE 2 (From Video Board Explanation - Carry Overflow) ---
--- TEST CASE 3 (Leftover Carry Final Node 99 + 1 = 100) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: Dummy Anchor - l1 = [2, 4], l2 = [5, 6, 4]):
Initial: dummy(-1), ans = dummy, carry = 0, p1 = 2, p2 = 5 [00:17:28]
<p>
Iteration 1:
- v1 = 2, v2 = 5
- sum = 2 + 5 + 0 = 7 -> d = 7, carry = 0 [00:17:58]
- dummy.next = Node(7), dummy = Node(7)
- p1 = 4, p2 = 6
<p>
Iteration 2:
- v1 = 4, v2 = 6
- sum = 4 + 6 + 0 = 10 -> d = 0, carry = 1 [00:18:52]
- dummy.next = Node(0), dummy = Node(0)
- p1 = null, p2 = 4
<p>
Iteration 3:
- p1 is null -> v1 = 0 (defaulted safely) [00:10:57]
- v2 = 4
- sum = 0 + 4 + 1 = 5 -> d = 5, carry = 0
- dummy.next = Node(5), dummy = Node(5)
- p1 = null, p2 = null
<p>
Loop terminates. Leftover carry = 0.
Return ans.next -> [7, 0, 5].
<p>
---
VISUAL DRY RUN (APPROACH 2: Recursive Addition Strategy - l1 = [2, 4], l2 = [5, 6]):
addHelper(l1, l2, carry = 0):
- Frame 1: sum = 2 + 5 + 0 = 7 -> node(7), next = addHelper(4, 6, 0)
- Frame 2: sum = 4 + 6 + 0 = 10 -> node(0), next = addHelper(null, null, 1)
- Frame 3: l1=null, l2=null, carry=1 -> returns node(1)
Unwinds to form [7 -> 0 -> 1].

APPROACH 1: Dummy Anchor with Dynamic Carry Propagation (Anchor Strategy)
Base Cases: if either list is null, return the non-null list directly [00:07:59, 00:08:19]
Dummy node initialization [00:08:40]
Loop as long as at least one list contains unprocessed nodes [00:09:48, 00:10:10]
Extract digit value from l1 safely; default to 0 if null [00:10:37, 00:10:57]
Extract digit value from l2 safely; default to 0 if null [00:11:11, 00:11:19]
Compute running digit sum [00:11:34, 00:11:47]
Create new result node and link to dummy chain [00:12:18, 00:12:40]
Safely advance list 1 iterator [00:13:04, 00:13:23]
Safely advance list 2 iterator [00:13:28, 00:13:39]
Post-loop check: if a leftover carry exists, append an extra digit node [00:14:02, 00:14:18]
APPROACH 2: Pure Recursive Addition Strategy
Solves digit addition recursively frame-by-frame, passing carry down the call stack.
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Addition 342 + 465 = 807) ---
--- TEST CASE 2 (From Video Board Explanation - Carry Overflow) ---
--- TEST CASE 3 (Leftover Carry Final Node 99 + 1 = 100) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(max(N, M)) - Linear pass bounded by the longer of the two input lists. |
| • Space Complexity: O(max(N, M)) - Allocated for the new result linked list. |

### Exact solution code

<details>
<summary>Open `AddTwoNumbers.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Shared Definition for Singly-Linked List Node.
 * <p>
 * <p>
 * /**
 * PROBLEM STATEMENT:
 * You are given two non-empty linked lists representing two non-negative integers [00:00:23].
 * The digits are stored in reverse order, and each of their nodes contains a single digit [00:00:27].
 * Add the two numbers and return the sum as a linked list [00:00:54].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: l1 = [2, 4, 3], l2 = [5, 6, 4] [00:00:34, 00:01:09]
 * - Digit Addition:
 * - ones: 2 + 5 = 7 (carry = 0) [00:01:00]
 * - tens: 4 + 6 = 10 -> digit = 0, carry = 1 [00:01:03]
 * - hundreds: 3 + 4 + 1(carry) = 8 (carry = 0) [00:01:07]
 * - Result: [7, 0, 8] (represents 342 + 465 = 807 in reverse order) [00:01:13].
 * <p>
 * Example 2: l1 = [4, 7, 3, 9], l2 = [1, 6, 5, 7] (Simulated inside video explanation [00:16:58, 00:21:48])
 * - Digits processing:
 * - 4 + 1 + 0 = 5 -> append 5 (carry = 0) [00:17:58]
 * - 7 + 6 + 0 = 13 -> append 3 (carry = 1) [00:18:52]
 * - 3 + 5 + 1 = 9 -> append 9 (carry = 0) [00:19:44]
 * - 9 + 7 + 0 = 16 -> append 6 (carry = 1) [00:20:30]
 * - Loop ends, leftover carry = 1 -> append trailing node 1 [00:21:12].
 * - Result: [5, 3, 9, 6, 1] [00:21:33]
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Dummy Anchor with Dynamic Carry Propagation):
 * • Pointer & Variable Initialization:
 * - Early null checks: if `l1 == null` return `l2`; if `l2 == null` return `l1` [00:07:59, 00:08:19].
 * - `dummy = new ListNode(-1)` serves as construction anchor [00:02:46, 00:08:40].
 * - `ans = dummy` captures starting reference for final return [00:06:05, 00:09:15].
 * - Iterators `pointer1 = l1`, `pointer2 = l2`, and tracking scalar `carry = 0` [00:09:29, 00:11:42].
 * • Condition Boundaries:
 * - Main traversal loop condition: `while (pointer1 != null || pointer2 != null)` [00:09:48, 00:10:10].
 * - Safe ternary value extraction: if pointer is non-null take `val`; else assume `0` [00:10:37, 00:11:11].
 * - Carry update: `carry = sum / 10` [00:12:12].
 * - Digit extraction: `d = sum % 10` [00:11:59].
 * - Safe pointer advancement: if `pointer != null`, move to `pointer.next`; else keep `null` [00:13:04, 00:13:28].
 * - Post-loop leftover carry: `if (carry > 0)` append trailing node storing `carry` value [00:14:02, 00:14:18].
 * • Operational Steps:
 * 1. Create `dummy` (-1) node and `ans = dummy` reference [00:08:40, 00:09:15].
 * 2. Iterate as long as at least one list has remaining nodes (`pointer1 != null || pointer2 != null`) [00:09:48].
 * 3. Extract `v1` and `v2` safely using ternary null checks [00:10:37, 00:11:11].
 * 4. Compute total `sum = v1 + v2 + carry` [00:11:34, 00:11:47].
 * 5. Calculate `d = sum % 10` and `carry = sum / 10` [00:11:59, 00:12:12].
 * 6. Create new node with digit `d`, attach to `dummy.next`, advance `dummy = dummy.next` [00:12:18, 00:12:40].
 * 7. Safely advance list iterators [00:13:04, 00:13:28].
 * 8. Append trailing node if `carry > 0` after loop ends [00:14:02, 00:14:18].
 * 9. Return `ans.next` [00:14:25].
 * • Time Complexity: O(max(N, M)) - Linear pass bounded by the longer of the two input lists.
 * • Space Complexity: O(max(N, M)) - Allocated for the new result linked list.
 * • LOGIC BEHIND THIS APPROACH:
 * Lists represent numbers in reverse order [00:00:27].
 * The logical OR (`||`) loop condition handles lists of unequal lengths without early termination [00:10:10].
 * Defaulting missing nodes to `0` prevents `NullPointerException` errors [00:07:29, 00:10:57].
 * Extracting carry via integer division (`/ 10`) and node digits via modulo (`% 10`) handles high-order numeric overflow seamlessly [00:03:51, 00:12:12].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: Dummy Anchor - l1 = [2, 4], l2 = [5, 6, 4]):
 * Initial: dummy(-1), ans = dummy, carry = 0, p1 = 2, p2 = 5 [00:17:28]
 * <p>
 * Iteration 1:
 * - v1 = 2, v2 = 5
 * - sum = 2 + 5 + 0 = 7 -> d = 7, carry = 0 [00:17:58]
 * - dummy.next = Node(7), dummy = Node(7)
 * - p1 = 4, p2 = 6
 * <p>
 * Iteration 2:
 * - v1 = 4, v2 = 6
 * - sum = 4 + 6 + 0 = 10 -> d = 0, carry = 1 [00:18:52]
 * - dummy.next = Node(0), dummy = Node(0)
 * - p1 = null, p2 = 4
 * <p>
 * Iteration 3:
 * - p1 is null -> v1 = 0 (defaulted safely) [00:10:57]
 * - v2 = 4
 * - sum = 0 + 4 + 1 = 5 -> d = 5, carry = 0
 * - dummy.next = Node(5), dummy = Node(5)
 * - p1 = null, p2 = null
 * <p>
 * Loop terminates. Leftover carry = 0.
 * Return ans.next -> [7, 0, 5].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Recursive Addition Strategy - l1 = [2, 4], l2 = [5, 6]):
 * addHelper(l1, l2, carry = 0):
 * - Frame 1: sum = 2 + 5 + 0 = 7 -> node(7), next = addHelper(4, 6, 0)
 * - Frame 2: sum = 4 + 6 + 0 = 10 -> node(0), next = addHelper(null, null, 1)
 * - Frame 3: l1=null, l2=null, carry=1 -> returns node(1)
 * Unwinds to form [7 -> 0 -> 1].
 */
public class AddTwoNumbers {

    // APPROACH 1: Dummy Anchor with Dynamic Carry Propagation (Anchor Strategy)
    public static ListNode addTwoNumbersOptimal(ListNode l1, ListNode l2) {
        // Base Cases: if either list is null, return the non-null list directly [00:07:59, 00:08:19]
        if (l1 == null) return l2;
        if (l2 == null) return l1;

        // Dummy node initialization [00:08:40]
        ListNode dummy = new ListNode(-1);
        ListNode ans = dummy; // Save anchor reference [00:09:15]

        ListNode pointer1 = l1; // List 1 iterator [00:09:29]
        ListNode pointer2 = l2; // List 2 iterator [00:09:40]

        int carry = 0; // Carry tracker [00:11:42]

        // Loop as long as at least one list contains unprocessed nodes [00:09:48, 00:10:10]
        while (pointer1 != null || pointer2 != null) {

            // Extract digit value from l1 safely; default to 0 if null [00:10:37, 00:10:57]
            int val1 = (pointer1 != null) ? pointer1.val : 0;

            // Extract digit value from l2 safely; default to 0 if null [00:11:11, 00:11:19]
            int val2 = (pointer2 != null) ? pointer2.val : 0;

            // Compute running digit sum [00:11:34, 00:11:47]
            int sum = val1 + val2 + carry;

            int d = sum % 10;     // Extract single digit for current node [00:11:59]
            carry = sum / 10;     // Extract carry for next position [00:12:12]

            // Create new result node and link to dummy chain [00:12:18, 00:12:40]
            ListNode temp = new ListNode(d);
            dummy.next = temp;
            dummy = dummy.next; // Advance dummy construction pointer [00:12:48]

            // Safely advance list 1 iterator [00:13:04, 00:13:23]
            pointer1 = (pointer1 != null) ? pointer1.next : null;

            // Safely advance list 2 iterator [00:13:28, 00:13:39]
            pointer2 = (pointer2 != null) ? pointer2.next : null;
        }

        // Post-loop check: if a leftover carry exists, append an extra digit node [00:14:02, 00:14:18]
        if (carry > 0) {
            ListNode temp = new ListNode(carry);
            dummy.next = temp;
        }

        return ans.next; // Return head skipping placeholder dummy [00:14:25]
    }

    // APPROACH 2: Pure Recursive Addition Strategy
    // Solves digit addition recursively frame-by-frame, passing carry down the call stack.
    public static ListNode addTwoNumbersRecursive(ListNode l1, ListNode l2) {
        return addRecursiveHelper(l1, l2, 0);
    }

    private static ListNode addRecursiveHelper(ListNode l1, ListNode l2, int carry) {
        if (l1 == null && l2 == null && carry == 0) {
            return null;
        }

        int sum = carry;
        if (l1 != null) {
            sum += l1.val;
            l1 = l1.next;
        }
        if (l2 != null) {
            sum += l2.val;
            l2 = l2.next;
        }

        ListNode resultNode = new ListNode(sum % 10);
        resultNode.next = addRecursiveHelper(l1, l2, sum / 10);

        return resultNode;
    }

    // Helper method to build a linked list from an array
    private static ListNode buildList(int[] values) {
        if (values == null || values.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Helper method to convert linked list to standard List for assertions
    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.val);
            head = head.next;
        }
        return result;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Addition 342 + 465 = 807) ---
        ListNode l1_1 = buildList(new int[]{2, 4, 3});
        ListNode l1_2 = buildList(new int[]{5, 6, 4});

        ListNode res1_1 = addTwoNumbersOptimal(l1_1, l1_2);
        ListNode res1_2 = addTwoNumbersRecursive(buildList(new int[]{2, 4, 3}), buildList(new int[]{5, 6, 4}));

        System.out.println("Test Case 1: l1 = [2,4,3], l2 = [5,6,4]");
        System.out.println("Approach 1 (Optimal Loop) Result: " + toList(res1_1));
        System.out.println("Approach 2 (Recursive)    Result: " + toList(res1_2));
        boolean check1 = toList(res1_1).equals(Arrays.asList(7, 0, 8)) &&
                toList(res1_2).equals(Arrays.asList(7, 0, 8));
        System.out.println("Verification: " + (check1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation - Carry Overflow) ---
        ListNode l2_1 = buildList(new int[]{4, 7, 3, 9});
        ListNode l2_2 = buildList(new int[]{1, 6, 5, 7});

        ListNode res2_1 = addTwoNumbersOptimal(l2_1, l2_2);
        ListNode res2_2 = addTwoNumbersRecursive(buildList(new int[]{4, 7, 3, 9}), buildList(new int[]{1, 6, 5, 7}));

        System.out.println("Test Case 2: l1 = [4,7,3,9], l2 = [1,6,5,7]");
        System.out.println("Approach 1 (Optimal Loop) Result: " + toList(res2_1));
        System.out.println("Approach 2 (Recursive)    Result: " + toList(res2_2));
        boolean check2 = toList(res2_1).equals(Arrays.asList(5, 3, 9, 6, 1)) &&
                toList(res2_2).equals(Arrays.asList(5, 3, 9, 6, 1));
        System.out.println("Verification: " + (check2 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (Leftover Carry Final Node 99 + 1 = 100) ---
        ListNode l3_1 = buildList(new int[]{9, 9});
        ListNode l3_2 = buildList(new int[]{1});

        ListNode res3_1 = addTwoNumbersOptimal(l3_1, l3_2);

        System.out.println("Test Case 3: l1 = [9,9], l2 = [1]");
        System.out.println("Approach 1 (Optimal Loop) Result: " + toList(res3_1));
        System.out.println("Verification: " + (toList(res3_1).equals(Arrays.asList(0, 0, 1)) ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 98. Given an array of unique integers 'salary' where salary[i] is the salary of the i-th employee,

**Class:** `AverageSalary`
**Source:** [`AverageSalary.java`](AverageSalary.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an array of unique integers 'salary' where salary[i] is the salary of the i-th employee,
return the average salary of employees excluding the minimum and maximum salary [00:00:18].
Answers within 10^-5 of the actual answer will be accepted [00:01:15].
<p>
EXAMPLES & EXPLANATION:
Example 1: salary = [4000, 3000, 1000, 2000] [00:00:30]
- Minimum salary is 1000, Maximum salary is 4000 [00:00:47].
- Remaining elements after excluding min and max: [3000, 2000].
- Sum of remaining elements = 3000 + 2000 = 5000 [00:01:00].
- Average = 5000 / 2 = 2500.0 [00:01:08].
- Result: 2500.0
<p>
Example 2: salary = [400, 200, 100, 300, 600] (Simulated inside the video explanation [00:08:35])
- Process:
- Initialize 'maxSalary', 'minSalary', and 'totalSum' to salary[0] = 400 [00:08:55].
- Iterating through the array updates the values to: maxSalary = 600, minSalary = 100, totalSum = 1600 [00:10:50].
- Exclude extremes from aggregate: filteredSum = 1600 - 100 - 600 = 900 [00:11:21].
- The count of elements to divide by is `length - 2` = 5 - 2 = 3 [00:11:35].
- Average = 900.0 / 3 = 300.0 [00:11:55].
- Result: 300.0
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Extreme Accumulation Pass):
• Index Initialization: Scanning variable 'i' iterates sequentially from index 1 to salary.length - 1 [00:05:29].
• Condition Boundaries: Primitives track the absolute global extremes (`minSalary`, `maxSalary`) alongside the overall mathematical sum [00:02:10].
• Operational Steps:
1. Initialize `minSalary`, `maxSalary`, and `totalSum` using the first baseline element salary[0] [00:05:04].
2. Iterate from index 1 forward, comparing and updating extremes while adding values to `totalSum` [00:05:37].
3. Exclude the absolute extremes: `filteredSum = totalSum - minSalary - maxSalary` [00:07:10].
4. Cast values to precision floats (`double`) and divide by `salary.length - 2` [00:07:22, 00:07:56].
• Time Complexity: O(n) - Resolves all state tracks inside a single linear array-scanning pass.
• Space Complexity: O(1) - Primitive tracking monitors are modified purely in-place.
• LOGIC BEHIND THIS APPROACH:
Calculating the average requires finding the aggregate sum and dividing it by the net count of contributing elements [00:04:22].
Instead of sorting the data, which would increase time complexity to O(n log n), tracking the absolute
minimum and maximum values allows us to exclude them from the sum at the end, maintaining linear efficiency [00:01:42].
<p>
---
VISUAL DRY RUN (salary = [400, 200, 100, 300, 600]):
Initial: maxSalary = 400, minSalary = 400, totalSum = 400 [00:08:55]
i = 1 (val 200): 200 < minSalary -> minSalary = 200. totalSum = 400 + 200 = 600 [00:09:11].
i = 2 (val 100): 100 < minSalary -> minSalary = 100. totalSum = 600 + 100 = 700 [00:09:40].
i = 3 (val 300): No change to extremes. totalSum = 700 + 300 = 1000 [00:10:09].
i = 4 (val 600): 600 > maxSalary -> maxSalary = 600. totalSum = 1000 + 600 = 1600 [00:10:37].
Loop Termination.
filteredSum = 1600 - 100 - 600 = 900 [00:11:21].
validElementsCount = 5 - 2 = 3 [00:11:35].
Return 900.0 / 3 = 300.0 [00:11:55].

APPROACH 1: Extreme Accumulation Pass (Anchor Strategy)
Accumulate entire numeric sum while updating extreme bounds concurrently [00:05:04]
Isolate sub-partition boundaries by pulling out extreme variables [00:07:10]
Explicitly typecast variables to double precision primitives to map fraction divisions safely [00:07:56]
APPROACH 2: Structural Sorting Modification Strategy
Sorts the array using the native library's quicksort algorithm.
This allows us to skip the first and last indices to find the average, resulting in an O(n log n) pattern.
Step clear over indices 0 and length-1 directly
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Relies on terminal collectors that perform linear mapping scans over stream pipelines.
This introduces object-boxing overhead that impacts performance compared to in-place operations.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Base Elements) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (salary = [400, 200, 100, 300, 600]):
Initial: maxSalary = 400, minSalary = 400, totalSum = 400 [00:08:55]
i = 1 (val 200): 200 < minSalary -> minSalary = 200. totalSum = 400 + 200 = 600 [00:09:11].
i = 2 (val 100): 100 < minSalary -> minSalary = 100. totalSum = 600 + 100 = 700 [00:09:40].
i = 3 (val 300): No change to extremes. totalSum = 700 + 300 = 1000 [00:10:09].
i = 4 (val 600): 600 > maxSalary -> maxSalary = 600. totalSum = 1000 + 600 = 1600 [00:10:37].
Loop Termination.
filteredSum = 1600 - 100 - 600 = 900 [00:11:21].
validElementsCount = 5 - 2 = 3 [00:11:35].
Return 900.0 / 3 = 300.0 [00:11:55].

APPROACH 1: Extreme Accumulation Pass (Anchor Strategy)
Accumulate entire numeric sum while updating extreme bounds concurrently [00:05:04]
Isolate sub-partition boundaries by pulling out extreme variables [00:07:10]
Explicitly typecast variables to double precision primitives to map fraction divisions safely [00:07:56]
APPROACH 2: Structural Sorting Modification Strategy
Sorts the array using the native library's quicksort algorithm.
This allows us to skip the first and last indices to find the average, resulting in an O(n log n) pattern.
Step clear over indices 0 and length-1 directly
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Relies on terminal collectors that perform linear mapping scans over stream pipelines.
This introduces object-boxing overhead that impacts performance compared to in-place operations.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Base Elements) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Resolves all state tracks inside a single linear array-scanning pass. |
| • Space Complexity: O(1) - Primitive tracking monitors are modified purely in-place. |
| Instead of sorting the data, which would increase time complexity to O(n log n), tracking the absolute |

### Exact solution code

<details>
<summary>Open `AverageSalary.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.Arrays;

/**
 * PROBLEM STATEMENT:
 * Given an array of unique integers 'salary' where salary[i] is the salary of the i-th employee,
 * return the average salary of employees excluding the minimum and maximum salary [00:00:18].
 * Answers within 10^-5 of the actual answer will be accepted [00:01:15].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: salary = [4000, 3000, 1000, 2000] [00:00:30]
 * - Minimum salary is 1000, Maximum salary is 4000 [00:00:47].
 * - Remaining elements after excluding min and max: [3000, 2000].
 * - Sum of remaining elements = 3000 + 2000 = 5000 [00:01:00].
 * - Average = 5000 / 2 = 2500.0 [00:01:08].
 * - Result: 2500.0
 * <p>
 * Example 2: salary = [400, 200, 100, 300, 600] (Simulated inside the video explanation [00:08:35])
 * - Process:
 * - Initialize 'maxSalary', 'minSalary', and 'totalSum' to salary[0] = 400 [00:08:55].
 * - Iterating through the array updates the values to: maxSalary = 600, minSalary = 100, totalSum = 1600 [00:10:50].
 * - Exclude extremes from aggregate: filteredSum = 1600 - 100 - 600 = 900 [00:11:21].
 * - The count of elements to divide by is `length - 2` = 5 - 2 = 3 [00:11:35].
 * - Average = 900.0 / 3 = 300.0 [00:11:55].
 * - Result: 300.0
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Extreme Accumulation Pass):
 * • Index Initialization: Scanning variable 'i' iterates sequentially from index 1 to salary.length - 1 [00:05:29].
 * • Condition Boundaries: Primitives track the absolute global extremes (`minSalary`, `maxSalary`) alongside the overall mathematical sum [00:02:10].
 * • Operational Steps:
 * 1. Initialize `minSalary`, `maxSalary`, and `totalSum` using the first baseline element salary[0] [00:05:04].
 * 2. Iterate from index 1 forward, comparing and updating extremes while adding values to `totalSum` [00:05:37].
 * 3. Exclude the absolute extremes: `filteredSum = totalSum - minSalary - maxSalary` [00:07:10].
 * 4. Cast values to precision floats (`double`) and divide by `salary.length - 2` [00:07:22, 00:07:56].
 * • Time Complexity: O(n) - Resolves all state tracks inside a single linear array-scanning pass.
 * • Space Complexity: O(1) - Primitive tracking monitors are modified purely in-place.
 * • LOGIC BEHIND THIS APPROACH:
 * Calculating the average requires finding the aggregate sum and dividing it by the net count of contributing elements [00:04:22].
 * Instead of sorting the data, which would increase time complexity to O(n log n), tracking the absolute
 * minimum and maximum values allows us to exclude them from the sum at the end, maintaining linear efficiency [00:01:42].
 * <p>
 * ---
 * VISUAL DRY RUN (salary = [400, 200, 100, 300, 600]):
 * Initial: maxSalary = 400, minSalary = 400, totalSum = 400 [00:08:55]
 * i = 1 (val 200): 200 < minSalary -> minSalary = 200. totalSum = 400 + 200 = 600 [00:09:11].
 * i = 2 (val 100): 100 < minSalary -> minSalary = 100. totalSum = 600 + 100 = 700 [00:09:40].
 * i = 3 (val 300): No change to extremes. totalSum = 700 + 300 = 1000 [00:10:09].
 * i = 4 (val 600): 600 > maxSalary -> maxSalary = 600. totalSum = 1000 + 600 = 1600 [00:10:37].
 * Loop Termination.
 * filteredSum = 1600 - 100 - 600 = 900 [00:11:21].
 * validElementsCount = 5 - 2 = 3 [00:11:35].
 * Return 900.0 / 3 = 300.0 [00:11:55].
 */
public class AverageSalary {

    // APPROACH 1: Extreme Accumulation Pass (Anchor Strategy)
    public static double averageOptimal(int[] salary) {
        if (salary == null || salary.length <= 2) return 0.0;

        int maxSalary = salary[0];
        int minSalary = salary[0];
        int totalSum = salary[0];

        // Accumulate entire numeric sum while updating extreme bounds concurrently [00:05:04]
        for (int i = 1; i < salary.length; i++) {
            if (salary[i] > maxSalary) {
                maxSalary = salary[i];
            }
            if (salary[i] < minSalary) {
                minSalary = salary[i];
            }
            totalSum += salary[i];
        }

        // Isolate sub-partition boundaries by pulling out extreme variables [00:07:10]
        int filteredSum = totalSum - minSalary - maxSalary;
        int validCount = salary.length - 2;

        // Explicitly typecast variables to double precision primitives to map fraction divisions safely [00:07:56]
        return (double) filteredSum / validCount;
    }

    // APPROACH 2: Structural Sorting Modification Strategy
    // Sorts the array using the native library's quicksort algorithm.
    // This allows us to skip the first and last indices to find the average, resulting in an O(n log n) pattern.
    public static double averageSortingVariant(int[] salary) {
        if (salary == null || salary.length <= 2) return 0.0;

        Arrays.sort(salary);

        int totalSum = 0;
        // Step clear over indices 0 and length-1 directly
        for (int i = 1; i < salary.length - 1; i++) {
            totalSum += salary[i];
        }

        return (double) totalSum / (salary.length - 2);
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Relies on terminal collectors that perform linear mapping scans over stream pipelines.
    // This introduces object-boxing overhead that impacts performance compared to in-place operations.
    public static double averageStream(int[] salary) {
        if (salary == null || salary.length <= 2) return 0.0;

        int maxSalary = Arrays.stream(salary).max().orElse(0);
        int minSalary = Arrays.stream(salary).min().orElse(0);

        return Arrays.stream(salary)
                .filter(s -> s != maxSalary && s != minSalary)
                .average()
                .orElse(0.0);
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Base Elements) ---
        int[] test1 = {4000, 3000, 1000, 2000};
        double res1_1 = averageOptimal(test1);
        double res1_2 = averageSortingVariant(test1.clone());
        double res1_3 = averageStream(test1);

        System.out.println("Test Case 1: [4000, 3000, 1000, 2000]");
        System.out.println("Approach 1 (Optimal Pass) Result: " + res1_1);
        System.out.println("Approach 2 (Sort Variant) Result: " + res1_2);
        System.out.println("Approach 3 (Stream Layers) Result: " + res1_3);
        System.out.println("Verification: " + (Math.abs(res1_1 - 2500.0) < 1e-5 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        int[] test2 = {400, 200, 100, 300, 600};
        double res2_1 = averageOptimal(test2);
        double res2_2 = averageSortingVariant(test2.clone());
        double res2_3 = averageStream(test2);

        System.out.println("Test Case 2: [400, 200, 100, 300, 600]");
        System.out.println("Approach 1 (Optimal Pass) Result: " + res2_1);
        System.out.println("Approach 2 (Sort Variant) Result: " + res2_2);
        System.out.println("Approach 3 (Stream Layers) Result: " + res2_3);
        System.out.println("Verification: " + (Math.abs(res2_1 - 300.0) < 1e-5 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 99. You are given the head of a linked list. Delete the middle node, and return the head

**Class:** `DeleteMiddleNodeOfLinkedList`
**Source:** [`DeleteMiddleNodeOfLinkedList.java`](DeleteMiddleNodeOfLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Shared Definition for Singly-Linked List Node.

PROBLEM STATEMENT:
You are given the head of a linked list. Delete the middle node, and return the head
of the modified linked list [00:00:36, 00:00:40].
The middle node is the floor(N / 2)-th node from start using 0-based indexing [00:00:50].
<p>
EXAMPLES & EXPLANATION:
Example 1: head = [1, 3, 4, 7, 1, 2, 6] (N = 7)
- Index floor(7 / 2) = 3 -> Node(7) is deleted.
- Result: [1, 3, 4, 1, 2, 6]
<p>
Example 2: head = [1, 2, 3, 4, 5, 6] (N = 6, Even length from video explanation [00:05:29])
- Index floor(6 / 2) = 3 -> Node(4) is deleted [00:01:25, 00:06:44].
- Initial: fast = 1, slow = 1, prev = 1 [00:05:50]
- Pass 1: prev = 1, slow = 2, fast = 3
- Pass 2: prev = 2, slow = 3, fast = 5 [00:06:18]
- Pass 3: prev = 3, slow = 4, fast = null [00:06:29, 00:06:44]
- Deletion: prev(3).next = slow(4).next (5) -> Node 4 bypassed! [00:06:50]
- Result: [1, 2, 3, 5, 6]
<p>
Example 3: head = [1] (Single node edge case [00:07:20])
- Single node is middle -> deleting middle leaves empty list [00:07:25].
- Condition head.next == null triggers -> return null [00:07:29, 00:07:36].
- Result: []
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Fast/Slow Pointers with Lagging Predecessor):
• Edge Cases:
- Single node list: `if (head.next == null) return null` [00:07:20, 00:07:36].
• Pointer Initialization:
- `fast = head` (2 steps per turn) [00:07:59].
- `slow = head` (1 step per turn) [00:08:08].
- `prev = slow` (tracks node prior to slow) [00:08:13].
• Condition Boundaries:
- Main traversal loop condition: `while (fast != null && fast.next != null)` [00:08:19, 00:08:30].
- Advance `prev`: `prev = slow` before moving `slow` [00:08:36].
- Advance `slow`: `slow = slow.next` [00:08:42].
- Advance `fast`: `fast = fast.next.next` [00:08:51].
• Operational Steps:
1. Handle single-node edge case (`head.next == null`) by returning `null` [00:07:29].
2. Instantiate `fast`, `slow`, and `prev` pointers at `head` [00:07:59, 00:08:13].
3. While `fast != null && fast.next != null` [00:08:19]:
- Assign `prev = slow` [00:08:36].
- Advance `slow = slow.next` [00:08:42].
- Advance `fast = fast.next.next` [00:08:51].
4. Bypass middle node: `prev.next = prev.next.next` (or `prev.next = slow.next`) [00:09:08].
5. Return `head` [00:09:13].
• Time Complexity: O(N) - Single pass traversal over N/2 steps.
• Space Complexity: O(1) auxiliary space - Performs modification directly in-place.
• LOGIC BEHIND THIS APPROACH:
`fast` moving twice as fast as `slow` guarantees `slow` lands on the middle node when `fast` reaches tail [00:03:13, 00:03:56].
Tracking `prev` right behind `slow` allows instantaneous $O(1)$ node bypassing [00:05:08, 00:09:08].
<p>
---
VISUAL DRY RUN (APPROACH 1: Fast/Slow with Prev - head = [1, 2, 3, 4, 5]):
Initial: fast = 1, slow = 1, prev = 1 [00:10:00]
<p>
Iteration 1:
- prev = slow (1)
- slow = 2, fast = 3 [00:10:18]
<p>
Iteration 2:
- prev = slow (2)
- slow = 3, fast = 5 [00:10:35, 00:10:43]
<p>
Iteration 3:
- fast.next is null -> Loop terminates [00:10:49].
- slow is on Node(3) [middle], prev is on Node(2) [predecessor] [00:10:54].
- prev.next = prev.next.next (Node(4)) -> 2 points to 4 [00:10:59].
Return head -> [1, 2, 4, 5] [00:11:05].
<p>
---
VISUAL DRY RUN (APPROACH 2: Dummy Node Fast/Slow Strategy - head = [1, 2, 3, 4, 5]):
Create dummy node (0) -> 0 -> 1 -> 2 -> 3 -> 4 -> 5
slow = dummy, fast = head (1)
Iteration 1: slow = 1, fast = 3
Iteration 2: slow = 2, fast = 5
Loop terminates (fast.next is null).
slow lands on Node(2) (predecessor directly!).
slow.next = slow.next.next (4) -> Node(3) deleted!
Return dummy.next -> [1, 2, 4, 5].

APPROACH 1: Fast & Slow Pointers with Lagging Predecessor (Anchor Strategy)
Base Case: single node list -> deleting middle yields empty list [00:07:20, 00:07:36]
Loop while fast and fast.next are valid [00:08:19, 00:08:30]
Bypass middle node (slow) by connecting predecessor to slow's successor [00:09:08]
APPROACH 2: Dummy Sentinel Offset Strategy (Direct Predecessor Landing)
Starts `slow` pointer at a `dummy` node before `head`.
Automatically causes `slow` to land on the predecessor node without needing a 3rd `prev` pointer.
slow lands directly on node before middle
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Odd Length [1,2,3,4,5] -> Middle 3 Deleted) ---
--- TEST CASE 2 (Even Length [1,2,3,4,5,6] -> Middle 4 Deleted) ---
--- TEST CASE 3 (Single Node Edge Case [1]) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: Fast/Slow with Prev - head = [1, 2, 3, 4, 5]):
Initial: fast = 1, slow = 1, prev = 1 [00:10:00]
<p>
Iteration 1:
- prev = slow (1)
- slow = 2, fast = 3 [00:10:18]
<p>
Iteration 2:
- prev = slow (2)
- slow = 3, fast = 5 [00:10:35, 00:10:43]
<p>
Iteration 3:
- fast.next is null -> Loop terminates [00:10:49].
- slow is on Node(3) [middle], prev is on Node(2) [predecessor] [00:10:54].
- prev.next = prev.next.next (Node(4)) -> 2 points to 4 [00:10:59].
Return head -> [1, 2, 4, 5] [00:11:05].
<p>
---
VISUAL DRY RUN (APPROACH 2: Dummy Node Fast/Slow Strategy - head = [1, 2, 3, 4, 5]):
Create dummy node (0) -> 0 -> 1 -> 2 -> 3 -> 4 -> 5
slow = dummy, fast = head (1)
Iteration 1: slow = 1, fast = 3
Iteration 2: slow = 2, fast = 5
Loop terminates (fast.next is null).
slow lands on Node(2) (predecessor directly!).
slow.next = slow.next.next (4) -> Node(3) deleted!
Return dummy.next -> [1, 2, 4, 5].

APPROACH 1: Fast & Slow Pointers with Lagging Predecessor (Anchor Strategy)
Base Case: single node list -> deleting middle yields empty list [00:07:20, 00:07:36]
Loop while fast and fast.next are valid [00:08:19, 00:08:30]
Bypass middle node (slow) by connecting predecessor to slow's successor [00:09:08]
APPROACH 2: Dummy Sentinel Offset Strategy (Direct Predecessor Landing)
Starts `slow` pointer at a `dummy` node before `head`.
Automatically causes `slow` to land on the predecessor node without needing a 3rd `prev` pointer.
slow lands directly on node before middle
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Odd Length [1,2,3,4,5] -> Middle 3 Deleted) ---
--- TEST CASE 2 (Even Length [1,2,3,4,5,6] -> Middle 4 Deleted) ---
--- TEST CASE 3 (Single Node Edge Case [1]) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(N) - Single pass traversal over N/2 steps. |
| • Space Complexity: O(1) auxiliary space - Performs modification directly in-place. |

### Exact solution code

<details>
<summary>Open `DeleteMiddleNodeOfLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Shared Definition for Singly-Linked List Node.
 */

/**
 * PROBLEM STATEMENT:
 * You are given the head of a linked list. Delete the middle node, and return the head
 * of the modified linked list [00:00:36, 00:00:40].
 * The middle node is the floor(N / 2)-th node from start using 0-based indexing [00:00:50].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: head = [1, 3, 4, 7, 1, 2, 6] (N = 7)
 * - Index floor(7 / 2) = 3 -> Node(7) is deleted.
 * - Result: [1, 3, 4, 1, 2, 6]
 * <p>
 * Example 2: head = [1, 2, 3, 4, 5, 6] (N = 6, Even length from video explanation [00:05:29])
 * - Index floor(6 / 2) = 3 -> Node(4) is deleted [00:01:25, 00:06:44].
 * - Initial: fast = 1, slow = 1, prev = 1 [00:05:50]
 * - Pass 1: prev = 1, slow = 2, fast = 3
 * - Pass 2: prev = 2, slow = 3, fast = 5 [00:06:18]
 * - Pass 3: prev = 3, slow = 4, fast = null [00:06:29, 00:06:44]
 * - Deletion: prev(3).next = slow(4).next (5) -> Node 4 bypassed! [00:06:50]
 * - Result: [1, 2, 3, 5, 6]
 * <p>
 * Example 3: head = [1] (Single node edge case [00:07:20])
 * - Single node is middle -> deleting middle leaves empty list [00:07:25].
 * - Condition head.next == null triggers -> return null [00:07:29, 00:07:36].
 * - Result: []
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Fast/Slow Pointers with Lagging Predecessor):
 * • Edge Cases:
 * - Single node list: `if (head.next == null) return null` [00:07:20, 00:07:36].
 * • Pointer Initialization:
 * - `fast = head` (2 steps per turn) [00:07:59].
 * - `slow = head` (1 step per turn) [00:08:08].
 * - `prev = slow` (tracks node prior to slow) [00:08:13].
 * • Condition Boundaries:
 * - Main traversal loop condition: `while (fast != null && fast.next != null)` [00:08:19, 00:08:30].
 * - Advance `prev`: `prev = slow` before moving `slow` [00:08:36].
 * - Advance `slow`: `slow = slow.next` [00:08:42].
 * - Advance `fast`: `fast = fast.next.next` [00:08:51].
 * • Operational Steps:
 * 1. Handle single-node edge case (`head.next == null`) by returning `null` [00:07:29].
 * 2. Instantiate `fast`, `slow`, and `prev` pointers at `head` [00:07:59, 00:08:13].
 * 3. While `fast != null && fast.next != null` [00:08:19]:
 * - Assign `prev = slow` [00:08:36].
 * - Advance `slow = slow.next` [00:08:42].
 * - Advance `fast = fast.next.next` [00:08:51].
 * 4. Bypass middle node: `prev.next = prev.next.next` (or `prev.next = slow.next`) [00:09:08].
 * 5. Return `head` [00:09:13].
 * • Time Complexity: O(N) - Single pass traversal over N/2 steps.
 * • Space Complexity: O(1) auxiliary space - Performs modification directly in-place.
 * • LOGIC BEHIND THIS APPROACH:
 * `fast` moving twice as fast as `slow` guarantees `slow` lands on the middle node when `fast` reaches tail [00:03:13, 00:03:56].
 * Tracking `prev` right behind `slow` allows instantaneous $O(1)$ node bypassing [00:05:08, 00:09:08].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: Fast/Slow with Prev - head = [1, 2, 3, 4, 5]):
 * Initial: fast = 1, slow = 1, prev = 1 [00:10:00]
 * <p>
 * Iteration 1:
 * - prev = slow (1)
 * - slow = 2, fast = 3 [00:10:18]
 * <p>
 * Iteration 2:
 * - prev = slow (2)
 * - slow = 3, fast = 5 [00:10:35, 00:10:43]
 * <p>
 * Iteration 3:
 * - fast.next is null -> Loop terminates [00:10:49].
 * - slow is on Node(3) [middle], prev is on Node(2) [predecessor] [00:10:54].
 * - prev.next = prev.next.next (Node(4)) -> 2 points to 4 [00:10:59].
 * Return head -> [1, 2, 4, 5] [00:11:05].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Dummy Node Fast/Slow Strategy - head = [1, 2, 3, 4, 5]):
 * Create dummy node (0) -> 0 -> 1 -> 2 -> 3 -> 4 -> 5
 * slow = dummy, fast = head (1)
 * Iteration 1: slow = 1, fast = 3
 * Iteration 2: slow = 2, fast = 5
 * Loop terminates (fast.next is null).
 * slow lands on Node(2) (predecessor directly!).
 * slow.next = slow.next.next (4) -> Node(3) deleted!
 * Return dummy.next -> [1, 2, 4, 5].
 */
public class DeleteMiddleNodeOfLinkedList {

    // APPROACH 1: Fast & Slow Pointers with Lagging Predecessor (Anchor Strategy)
    public static ListNode deleteMiddleOptimal(ListNode head) {
        // Base Case: single node list -> deleting middle yields empty list [00:07:20, 00:07:36]
        if (head == null || head.next == null) {
            return null;
        }

        ListNode fast = head; // Fast pointer (2 steps) [00:07:59]
        ListNode slow = head; // Slow pointer (1 step) [00:08:08]
        ListNode prev = slow; // Predecessor pointer tracking node before slow [00:08:13]

        // Loop while fast and fast.next are valid [00:08:19, 00:08:30]
        while (fast != null && fast.next != null) {
            prev = slow;            // Store current slow as predecessor [00:08:36]
            slow = slow.next;      // Advance slow 1 step [00:08:42]
            fast = fast.next.next; // Advance fast 2 steps [00:08:51]
        }

        // Bypass middle node (slow) by connecting predecessor to slow's successor [00:09:08]
        prev.next = prev.next.next;

        return head; // Return modified list head [00:09:13]
    }

    // APPROACH 2: Dummy Sentinel Offset Strategy (Direct Predecessor Landing)
    // Starts `slow` pointer at a `dummy` node before `head`.
    // Automatically causes `slow` to land on the predecessor node without needing a 3rd `prev` pointer.
    public static ListNode deleteMiddleDummy(ListNode head) {
        if (head == null || head.next == null) return null;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // slow lands directly on node before middle
        slow.next = slow.next.next;

        return dummy.next;
    }

    // Helper method to build a linked list from an array
    private static ListNode buildList(int[] values) {
        if (values == null || values.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Helper method to convert linked list to standard List for assertions
    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.val);
            head = head.next;
        }
        return result;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Odd Length [1,2,3,4,5] -> Middle 3 Deleted) ---
        ListNode test1_1 = buildList(new int[]{1, 2, 3, 4, 5});
        ListNode test1_2 = buildList(new int[]{1, 2, 3, 4, 5});

        ListNode res1_1 = deleteMiddleOptimal(test1_1);
        ListNode res1_2 = deleteMiddleDummy(test1_2);

        System.out.println("Test Case 1: [1, 2, 3, 4, 5]");
        System.out.println("Approach 1 (Fast/Slow Prev) Result: " + toList(res1_1));
        System.out.println("Approach 2 (Dummy Offset)   Result: " + toList(res1_2));
        boolean check1 = toList(res1_1).equals(Arrays.asList(1, 2, 4, 5)) &&
                toList(res1_2).equals(Arrays.asList(1, 2, 4, 5));
        System.out.println("Verification: " + (check1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (Even Length [1,2,3,4,5,6] -> Middle 4 Deleted) ---
        ListNode test2_1 = buildList(new int[]{1, 2, 3, 4, 5, 6});
        ListNode test2_2 = buildList(new int[]{1, 2, 3, 4, 5, 6});

        ListNode res2_1 = deleteMiddleOptimal(test2_1);
        ListNode res2_2 = deleteMiddleDummy(test2_2);

        System.out.println("Test Case 2: [1, 2, 3, 4, 5, 6]");
        System.out.println("Approach 1 (Fast/Slow Prev) Result: " + toList(res2_1));
        System.out.println("Approach 2 (Dummy Offset)   Result: " + toList(res2_2));
        boolean check2 = toList(res2_1).equals(Arrays.asList(1, 2, 3, 5, 6)) &&
                toList(res2_2).equals(Arrays.asList(1, 2, 3, 5, 6));
        System.out.println("Verification: " + (check2 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (Single Node Edge Case [1]) ---
        ListNode test3_1 = buildList(new int[]{1});
        ListNode test3_2 = buildList(new int[]{1});

        ListNode res3_1 = deleteMiddleOptimal(test3_1);
        ListNode res3_2 = deleteMiddleDummy(test3_2);

        System.out.println("Test Case 3: Single node [1]");
        System.out.println("Approach 1 (Fast/Slow Prev) Result: " + toList(res3_1));
        System.out.println("Approach 2 (Dummy Offset)   Result: " + toList(res3_2));
        boolean check3 = toList(res3_1).isEmpty() && toList(res3_2).isEmpty();
        System.out.println("Verification: " + (check3 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 100. You are given the head of a non-empty linked list representing a non-negative integer [00:00:22].

**Class:** `DoubleNumberAsLinkedList`
**Source:** [`DoubleNumberAsLinkedList.java`](DoubleNumberAsLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Shared Definition for Singly-Linked List Node.

PROBLEM STATEMENT:
You are given the head of a non-empty linked list representing a non-negative integer [00:00:22].
Return the head of the linked list after doubling its value [00:00:52].
<p>
EXAMPLES & EXPLANATION:
Example 1: head = [1, 8, 9] [00:00:30]
- Number represented = 189 [00:00:38].
- Doubled value = 189 * 2 = 378 [00:01:13].
- Output linked list = [3, 7, 8] [00:01:24].
<p>
Example 2: head = [9, 9, 9]
- Number represented = 999.
- Doubled value = 999 * 2 = 1998.
- Output linked list = [1, 9, 9, 8].
<p>
Example 3: head = [4, 3, 9, 2] (Simulated inside video explanation [00:18:10, 00:23:07])
- Step 1: Reverse input list -> 2 -> 9 -> 3 -> 4 [00:18:28]
- Step 2: Double with carry tracking [00:19:02, 00:22:10]:
- Node 2: 2 + 2 + 0 = 4 -> digit 4, carry 0 [00:19:11]
- Node 9: 9 + 9 + 0 = 18 -> digit 8, carry 1 [00:20:05]
- Node 3: 3 + 3 + 1 = 7 -> digit 7, carry 0 [00:21:08]
- Node 4: 4 + 4 + 0 = 8 -> digit 8, carry 0 [00:21:50]
- Intermediate result list: 4 -> 8 -> 7 -> 8 [00:22:18]
- Step 3: Reverse result list -> 8 -> 7 -> 8 -> 4 [00:22:36]
- Result: [8, 7, 8, 4] (4392 * 2 = 8784) [00:23:00]
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Double Reversal with Carry Accumulation):
• Pointer & Helper Initialization:
- `reverseList(ListNode head)` helper reverses list using 3 pointers (`curr`, `prev`, `temp`) [00:09:24, 00:10:19].
- `newHead = reverseList(head)` turns input least-significant-digit first [00:11:25].
- `dummy = new ListNode(-1)` serves as construction anchor [00:11:35].
- `ans = dummy` captures initial dummy node anchor [00:11:53].
- Carry variable `carry = 0` [00:12:29].
• Condition Boundaries:
- Reversal loop condition: `while (curr != null)` [00:10:00].
- Doubling loop condition: `while (newHead != null)` [00:12:00].
- Single digit extraction: `d = sum % 10` [00:12:42].
- Carry update: `carry = sum / 10` [00:12:51].
- Post-loop leftover carry check: `if (carry > 0)` append extra node storing `carry` [00:14:19, 00:14:33].
• Operational Steps:
1. Reverse original linked list using iterative 3-pointer reversal helper [00:11:25].
2. Instantiate `dummy` node and `carry = 0` tracker [00:11:35, 00:12:29].
3. Iterate reversed list: `sum = newHead.val + newHead.val + carry` [00:12:12, 00:16:44].
4. Compute single digit `d = sum % 10` and carry `carry = sum / 10` [00:12:42, 00:12:51].
5. Create node with `d`, link to `dummy.next`, advance `dummy` and `newHead` pointers [00:13:41, 00:14:07].
6. Check for leftover trailing carry after loop terminates [00:14:19].
7. Reverse generated result list starting at `ans.next` (`reverseList(ans.next)`) [00:15:38, 00:15:50].
8. Return final reversed head node [00:15:56].
• Time Complexity: O(n) - Three linear passes over the linked list (reverse input, process doubling, reverse output).
• Space Complexity: O(n) auxiliary space - New linked list created for output result.
• LOGIC BEHIND THIS APPROACH:
Reversing the list positions units digit at head, enabling linear carry propagation [00:02:11].
Doubling `val + val + carry` mimics grade-school multiplication [00:03:41, 00:12:12].
Reversing the final result restores most-significant-digit ordering [00:04:06, 00:15:38].
<p>
---
VISUAL DRY RUN (APPROACH 1: Double Reversal - head = [1, 8, 9]):
Step 1: Reverse Input List:
Original: 1 -> 8 -> 9
Reversed: 9 -> 8 -> 1 (newHead) [00:02:22]
<p>
Step 2: Doubling Iteration:
- Node 9: sum = 9 + 9 + 0 = 18 -> digit = 8, carry = 1. dummy -> Node(8) [00:13:03]
- Node 8: sum = 8 + 8 + 1 = 17 -> digit = 7, carry = 1. dummy -> Node(8) -> Node(7)
- Node 1: sum = 1 + 1 + 1 = 3  -> digit = 3, carry = 0. dummy -> Node(8) -> Node(7) -> Node(3)
Un-reversed intermediate result = 8 -> 7 -> 3 [00:04:00].
<p>
Step 3: Reverse Result List:
Reverse 8 -> 7 -> 3 -> 3 -> 7 -> 8 [00:04:13].
Return [3, 7, 8] [00:01:24].
<p>
---
VISUAL DRY RUN (APPROACH 2: Single Pass Stack LIFO Strategy - head = [1, 8, 9]):
Push all nodes to Stack: [1, 8, 9] (top is 9)
Pop & Double:
- Pop 9: 9*2 + 0 = 18 -> create node(8), carry = 1, head = node(8)
- Pop 8: 8*2 + 1 = 17 -> create node(7), node(7).next = head, carry = 1, head = node(7)
- Pop 1: 1*2 + 1 = 3  -> create node(3), node(3).next = head, carry = 0, head = node(3)
Output = 3 -> 7 -> 8.

APPROACH 1: Double Reversal with Carry Accumulation (Anchor Strategy)
Step 1: Reverse input list to start from least significant digit [00:02:11, 00:11:25]
Dummy node initialization [00:11:35]
Step 2: Traverse reversed list and double each digit [00:12:00]
Compute sum by doubling node value plus carry [00:12:12, 00:16:44]
Create new result node and append [00:13:41, 00:13:49]
Post-loop check: append extra leading digit if carry remains [00:14:19, 00:14:33]
Step 3: Reverse result list back to original order [00:04:06, 00:15:38]
Helper method to reverse a singly-linked list iteratively in O(n) time [00:09:24]
APPROACH 2: Single Pass Stack LIFO Strategy
Uses an explicit Stack to process nodes from right-to-left without modifying list pointers.
Push all nodes to stack
Pop from stack and construct new list in reverse prepending order
Prepend leftover carry node if present
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Doubling 189 * 2 = 378) ---
--- TEST CASE 2 (Carry Expansion 999 * 2 = 1998) ---
--- TEST CASE 3 (From Video Board Explanation 4392 * 2 = 8784) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: Double Reversal - head = [1, 8, 9]):
Step 1: Reverse Input List:
Original: 1 -> 8 -> 9
Reversed: 9 -> 8 -> 1 (newHead) [00:02:22]
<p>
Step 2: Doubling Iteration:
- Node 9: sum = 9 + 9 + 0 = 18 -> digit = 8, carry = 1. dummy -> Node(8) [00:13:03]
- Node 8: sum = 8 + 8 + 1 = 17 -> digit = 7, carry = 1. dummy -> Node(8) -> Node(7)
- Node 1: sum = 1 + 1 + 1 = 3  -> digit = 3, carry = 0. dummy -> Node(8) -> Node(7) -> Node(3)
Un-reversed intermediate result = 8 -> 7 -> 3 [00:04:00].
<p>
Step 3: Reverse Result List:
Reverse 8 -> 7 -> 3 -> 3 -> 7 -> 8 [00:04:13].
Return [3, 7, 8] [00:01:24].
<p>
---
VISUAL DRY RUN (APPROACH 2: Single Pass Stack LIFO Strategy - head = [1, 8, 9]):
Push all nodes to Stack: [1, 8, 9] (top is 9)
Pop & Double:
- Pop 9: 9*2 + 0 = 18 -> create node(8), carry = 1, head = node(8)
- Pop 8: 8*2 + 1 = 17 -> create node(7), node(7).next = head, carry = 1, head = node(7)
- Pop 1: 1*2 + 1 = 3  -> create node(3), node(3).next = head, carry = 0, head = node(3)
Output = 3 -> 7 -> 8.

APPROACH 1: Double Reversal with Carry Accumulation (Anchor Strategy)
Step 1: Reverse input list to start from least significant digit [00:02:11, 00:11:25]
Dummy node initialization [00:11:35]
Step 2: Traverse reversed list and double each digit [00:12:00]
Compute sum by doubling node value plus carry [00:12:12, 00:16:44]
Create new result node and append [00:13:41, 00:13:49]
Post-loop check: append extra leading digit if carry remains [00:14:19, 00:14:33]
Step 3: Reverse result list back to original order [00:04:06, 00:15:38]
Helper method to reverse a singly-linked list iteratively in O(n) time [00:09:24]
APPROACH 2: Single Pass Stack LIFO Strategy
Uses an explicit Stack to process nodes from right-to-left without modifying list pointers.
Push all nodes to stack
Pop from stack and construct new list in reverse prepending order
Prepend leftover carry node if present
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Doubling 189 * 2 = 378) ---
--- TEST CASE 2 (Carry Expansion 999 * 2 = 1998) ---
--- TEST CASE 3 (From Video Board Explanation 4392 * 2 = 8784) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Three linear passes over the linked list (reverse input, process doubling, reverse output). |
| • Space Complexity: O(n) auxiliary space - New linked list created for output result. |

### Exact solution code

<details>
<summary>Open `DoubleNumberAsLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

/**
 * Shared Definition for Singly-Linked List Node.
 */


/**
 * PROBLEM STATEMENT:
 * You are given the head of a non-empty linked list representing a non-negative integer [00:00:22].
 * Return the head of the linked list after doubling its value [00:00:52].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: head = [1, 8, 9] [00:00:30]
 * - Number represented = 189 [00:00:38].
 * - Doubled value = 189 * 2 = 378 [00:01:13].
 * - Output linked list = [3, 7, 8] [00:01:24].
 * <p>
 * Example 2: head = [9, 9, 9]
 * - Number represented = 999.
 * - Doubled value = 999 * 2 = 1998.
 * - Output linked list = [1, 9, 9, 8].
 * <p>
 * Example 3: head = [4, 3, 9, 2] (Simulated inside video explanation [00:18:10, 00:23:07])
 * - Step 1: Reverse input list -> 2 -> 9 -> 3 -> 4 [00:18:28]
 * - Step 2: Double with carry tracking [00:19:02, 00:22:10]:
 * - Node 2: 2 + 2 + 0 = 4 -> digit 4, carry 0 [00:19:11]
 * - Node 9: 9 + 9 + 0 = 18 -> digit 8, carry 1 [00:20:05]
 * - Node 3: 3 + 3 + 1 = 7 -> digit 7, carry 0 [00:21:08]
 * - Node 4: 4 + 4 + 0 = 8 -> digit 8, carry 0 [00:21:50]
 * - Intermediate result list: 4 -> 8 -> 7 -> 8 [00:22:18]
 * - Step 3: Reverse result list -> 8 -> 7 -> 8 -> 4 [00:22:36]
 * - Result: [8, 7, 8, 4] (4392 * 2 = 8784) [00:23:00]
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Double Reversal with Carry Accumulation):
 * • Pointer & Helper Initialization:
 * - `reverseList(ListNode head)` helper reverses list using 3 pointers (`curr`, `prev`, `temp`) [00:09:24, 00:10:19].
 * - `newHead = reverseList(head)` turns input least-significant-digit first [00:11:25].
 * - `dummy = new ListNode(-1)` serves as construction anchor [00:11:35].
 * - `ans = dummy` captures initial dummy node anchor [00:11:53].
 * - Carry variable `carry = 0` [00:12:29].
 * • Condition Boundaries:
 * - Reversal loop condition: `while (curr != null)` [00:10:00].
 * - Doubling loop condition: `while (newHead != null)` [00:12:00].
 * - Single digit extraction: `d = sum % 10` [00:12:42].
 * - Carry update: `carry = sum / 10` [00:12:51].
 * - Post-loop leftover carry check: `if (carry > 0)` append extra node storing `carry` [00:14:19, 00:14:33].
 * • Operational Steps:
 * 1. Reverse original linked list using iterative 3-pointer reversal helper [00:11:25].
 * 2. Instantiate `dummy` node and `carry = 0` tracker [00:11:35, 00:12:29].
 * 3. Iterate reversed list: `sum = newHead.val + newHead.val + carry` [00:12:12, 00:16:44].
 * 4. Compute single digit `d = sum % 10` and carry `carry = sum / 10` [00:12:42, 00:12:51].
 * 5. Create node with `d`, link to `dummy.next`, advance `dummy` and `newHead` pointers [00:13:41, 00:14:07].
 * 6. Check for leftover trailing carry after loop terminates [00:14:19].
 * 7. Reverse generated result list starting at `ans.next` (`reverseList(ans.next)`) [00:15:38, 00:15:50].
 * 8. Return final reversed head node [00:15:56].
 * • Time Complexity: O(n) - Three linear passes over the linked list (reverse input, process doubling, reverse output).
 * • Space Complexity: O(n) auxiliary space - New linked list created for output result.
 * • LOGIC BEHIND THIS APPROACH:
 * Reversing the list positions units digit at head, enabling linear carry propagation [00:02:11].
 * Doubling `val + val + carry` mimics grade-school multiplication [00:03:41, 00:12:12].
 * Reversing the final result restores most-significant-digit ordering [00:04:06, 00:15:38].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: Double Reversal - head = [1, 8, 9]):
 * Step 1: Reverse Input List:
 * Original: 1 -> 8 -> 9
 * Reversed: 9 -> 8 -> 1 (newHead) [00:02:22]
 * <p>
 * Step 2: Doubling Iteration:
 * - Node 9: sum = 9 + 9 + 0 = 18 -> digit = 8, carry = 1. dummy -> Node(8) [00:13:03]
 * - Node 8: sum = 8 + 8 + 1 = 17 -> digit = 7, carry = 1. dummy -> Node(8) -> Node(7)
 * - Node 1: sum = 1 + 1 + 1 = 3  -> digit = 3, carry = 0. dummy -> Node(8) -> Node(7) -> Node(3)
 * Un-reversed intermediate result = 8 -> 7 -> 3 [00:04:00].
 * <p>
 * Step 3: Reverse Result List:
 * Reverse 8 -> 7 -> 3 -> 3 -> 7 -> 8 [00:04:13].
 * Return [3, 7, 8] [00:01:24].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Single Pass Stack LIFO Strategy - head = [1, 8, 9]):
 * Push all nodes to Stack: [1, 8, 9] (top is 9)
 * Pop & Double:
 * - Pop 9: 9*2 + 0 = 18 -> create node(8), carry = 1, head = node(8)
 * - Pop 8: 8*2 + 1 = 17 -> create node(7), node(7).next = head, carry = 1, head = node(7)
 * - Pop 1: 1*2 + 1 = 3  -> create node(3), node(3).next = head, carry = 0, head = node(3)
 * Output = 3 -> 7 -> 8.
 */
public class DoubleNumberAsLinkedList {

    // APPROACH 1: Double Reversal with Carry Accumulation (Anchor Strategy)
    public static ListNode doubleItOptimal(ListNode head) {
        if (head == null) return null;

        // Step 1: Reverse input list to start from least significant digit [00:02:11, 00:11:25]
        ListNode newHead = reverseList(head);

        // Dummy node initialization [00:11:35]
        ListNode dummy = new ListNode(-1);
        ListNode ans = dummy; // Save anchor reference [00:11:53]

        int carry = 0; // Carry tracker [00:12:29]

        // Step 2: Traverse reversed list and double each digit [00:12:00]
        while (newHead != null) {
            // Compute sum by doubling node value plus carry [00:12:12, 00:16:44]
            int sum = newHead.val + newHead.val + carry;

            int d = sum % 10;     // Extract units digit [00:12:42]
            carry = sum / 10;     // Extract tens carry [00:12:51]

            // Create new result node and append [00:13:41, 00:13:49]
            ListNode temp = new ListNode(d);
            dummy.next = temp;
            dummy = dummy.next;   // Advance construction pointer [00:13:59]

            newHead = newHead.next; // Advance input list pointer [00:14:07]
        }

        // Post-loop check: append extra leading digit if carry remains [00:14:19, 00:14:33]
        if (carry > 0) {
            ListNode temp = new ListNode(carry);
            dummy.next = temp;
        }

        // Step 3: Reverse result list back to original order [00:04:06, 00:15:38]
        ans = reverseList(ans.next);

        return ans; // Return head of doubled linked list [00:15:56]
    }

    // Helper method to reverse a singly-linked list iteratively in O(n) time [00:09:24]
    private static ListNode reverseList(ListNode head) {
        ListNode current = head; // Current node iterator [00:09:47]
        ListNode previous = null; // Previous node pointer [00:09:56]

        while (current != null) {
            ListNode temp = current.next; // Store next node reference [00:10:10]
            current.next = previous;      // Reverse direction link [00:10:19]
            previous = current;           // Advance previous pointer [00:10:25]
            current = temp;               // Advance current pointer [00:10:28]
        }

        return previous; // New head of reversed list [00:10:39]
    }

    // APPROACH 2: Single Pass Stack LIFO Strategy
    // Uses an explicit Stack to process nodes from right-to-left without modifying list pointers.
    public static ListNode doubleItStack(ListNode head) {
        if (head == null) return null;

        Stack<ListNode> stack = new Stack<>();
        ListNode curr = head;

        // Push all nodes to stack
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }

        int carry = 0;
        ListNode newTail = null;

        // Pop from stack and construct new list in reverse prepending order
        while (!stack.isEmpty()) {
            ListNode node = stack.pop();
            int sum = node.val * 2 + carry;

            ListNode newNode = new ListNode(sum % 10);
            newNode.next = newTail;
            newTail = newNode;

            carry = sum / 10;
        }

        // Prepend leftover carry node if present
        if (carry > 0) {
            ListNode carryNode = new ListNode(carry);
            carryNode.next = newTail;
            newTail = carryNode;
        }

        return newTail;
    }

    // Helper method to build a linked list from an array
    private static ListNode buildList(int[] values) {
        if (values == null || values.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Helper method to convert linked list to standard List for assertions
    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.val);
            head = head.next;
        }
        return result;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Doubling 189 * 2 = 378) ---
        ListNode l1_1 = buildList(new int[]{1, 8, 9});
        ListNode l1_2 = buildList(new int[]{1, 8, 9});

        ListNode res1_1 = doubleItOptimal(l1_1);
        ListNode res1_2 = doubleItStack(l1_2);

        System.out.println("Test Case 1: head = [1, 8, 9]");
        System.out.println("Approach 1 (Double Reversal) Result: " + toList(res1_1));
        System.out.println("Approach 2 (Stack LIFO)      Result: " + toList(res1_2));
        boolean check1 = toList(res1_1).equals(Arrays.asList(3, 7, 8)) &&
                toList(res1_2).equals(Arrays.asList(3, 7, 8));
        System.out.println("Verification: " + (check1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (Carry Expansion 999 * 2 = 1998) ---
        ListNode l2_1 = buildList(new int[]{9, 9, 9});
        ListNode l2_2 = buildList(new int[]{9, 9, 9});

        ListNode res2_1 = doubleItOptimal(l2_1);
        ListNode res2_2 = doubleItStack(l2_2);

        System.out.println("Test Case 2: head = [9, 9, 9]");
        System.out.println("Approach 1 (Double Reversal) Result: " + toList(res2_1));
        System.out.println("Approach 2 (Stack LIFO)      Result: " + toList(res2_2));
        boolean check2 = toList(res2_1).equals(Arrays.asList(1, 9, 9, 8)) &&
                toList(res2_2).equals(Arrays.asList(1, 9, 9, 8));
        System.out.println("Verification: " + (check2 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (From Video Board Explanation 4392 * 2 = 8784) ---
        ListNode l3_1 = buildList(new int[]{4, 3, 9, 2});
        ListNode l3_2 = buildList(new int[]{4, 3, 9, 2});

        ListNode res3_1 = doubleItOptimal(l3_1);
        ListNode res3_2 = doubleItStack(l3_2);

        System.out.println("Test Case 3: head = [4, 3, 9, 2]");
        System.out.println("Approach 1 (Double Reversal) Result: " + toList(res3_1));
        System.out.println("Approach 2 (Stack LIFO)      Result: " + toList(res3_2));
        boolean check3 = toList(res3_1).equals(Arrays.asList(8, 7, 8, 4)) &&
                toList(res3_2).equals(Arrays.asList(8, 7, 8, 4));
        System.out.println("Verification: " + (check3 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 101. Given an array of integers 'nums' containing 'n + 1' integers where each integer is in the range [1, n] inclusive.

**Class:** `FindTheDuplicateNumber`
**Source:** [`FindTheDuplicateNumber.java`](FindTheDuplicateNumber.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an array of integers 'nums' containing 'n + 1' integers where each integer is in the range [1, n] inclusive.
There is only one repeated integer in 'nums', return this repeated integer [00:00:40].
You must solve the problem without modifying the array 'nums' and uses only constant extra space [00:06:34].
<p>
EXAMPLES & EXPLANATION:
Example 1: nums = [1, 3, 4, 2, 2]
- Process: Elements are within the valid index boundaries. Sifting across values identifies 2 as appearing twice.
- Result: 2
<p>
Example 2: nums = [3, 1, 3, 4, 2] (Simulated inside the video explanation [00:05:43, 00:12:34])
- Process:
- Use array values themselves as matching index locations by jumping via absolute magnitudes [00:04:34].
- index 0 (val 3): Go to index 3 and negate its element: `nums[3]` (4) becomes -4 [00:05:59].
- index 1 (val 1): Go to index 1 and negate its element: `nums[1]` (1) becomes -1 [00:06:06].
- index 2 (val 3): Go to index 3. `nums[3]` is already negative (-4) [00:06:16].
- This indicates that index 3 was visited before, mapping 3 as the duplicate number [00:06:21].
- To adhere to the non-modification constraint, restore the array elements back to positive values before returning [00:06:44, 00:11:05].
- Result: 3 [00:14:02]
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Negative Index Marking with In-Place Restoration):
• Index Initialization: Single pointer loop 'i' increments sequentially from 0 up to nums.length - 1 [00:07:00].
• Condition Boundaries: Extract the absolute value of the element to avoid out-of-bounds metrics: `element = Math.abs(nums[i])` [00:07:39].
• Operational Steps:
1. Iterate over the array elements sequentially [00:07:00].
2. For each element, fetch its absolute magnitude to determine the target tracking index [00:07:39].
3. If `nums[element] > 0`, negate the value at that index to mark it as visited [00:07:55, 00:08:00].
4. If `nums[element] < 0`, the duplicate number is found. Store it and break the loop [00:08:10, 00:10:59].
5. Run a secondary loop to restore all negated numbers back to positive before returning the answer [00:11:05, 00:11:21].
• Time Complexity: O(n) - Two independent single-pass linear scans through the array dataset.
• Space Complexity: O(1) - Constant auxiliary tracking variables modified completely in-place.
• LOGIC BEHIND THIS APPROACH:
Since the elements are strictly bounded within the range `[1, n]`, each value can be mapped to a valid array index [00:03:17].
Using the array itself as a state registry by flipping elements to negative values removes the need for extra memory [00:03:35].
The first number that attempts to map to an already negative value reveals itself as the duplicate [00:04:05, 00:06:16].
<p>
---
VISUAL DRY RUN (nums = [3, 1, 3, 4, 2]):
Initial State: nums = [3, 1, 3, 4, 2], answer = 0 [00:12:43]
i = 0: element = abs(nums[0]) = 3. `nums[3]` = 4 > 0 -> negate: `nums[3]` becomes -4. Array: [3, 1, 3, -4, 2] [00:12:59].
i = 1: element = abs(nums[1]) = 1. `nums[1]` = 1 > 0 -> negate: `nums[1]` becomes -1. Array: [3, -1, 3, -4, 2] [00:13:13].
i = 2: element = abs(nums[2]) = 3. `nums[3]` = -4 < 0 -> Match found! answer = 3, trigger break [00:13:34].
Restoration Loop [00:11:05]: Re-iterate to run `nums[i] = Math.abs(nums[i])`. Array restored back to [3, 1, 3, 4, 2].
Final returned answer = 3 [00:14:02].

APPROACH 1: Negative Index Marking with In-Place Restoration (Anchor Strategy)
Linear tracking pass using values as internal index flags [00:07:00]
If the element at the target index is positive, flag it as visited [00:07:55]
Parity mismatch maps an already visited location, indicating a duplicate element [00:08:10]
Restoration loop to maintain the array's original values [00:06:44, 00:11:05]
APPROACH 2: Floyd's Tortoise and Hare Cycle Detection Algorithm
Treats the array values as pointer nodes to form a linked list structure. Since there is a duplicate number,
a cycle is guaranteed to form. This approach requires zero array modifications or extra space.
Phase 1: Locate the intersection point inside the cycle loop
Phase 2: Find the entrance to the cycle loop (the duplicate value)
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Relies on matching distinct values inside intermediate collection maps.
This transitions space utilization metrics up to linear O(n) dimensions, adding object-boxing overhead.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Layout) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (nums = [3, 1, 3, 4, 2]):
Initial State: nums = [3, 1, 3, 4, 2], answer = 0 [00:12:43]
i = 0: element = abs(nums[0]) = 3. `nums[3]` = 4 > 0 -> negate: `nums[3]` becomes -4. Array: [3, 1, 3, -4, 2] [00:12:59].
i = 1: element = abs(nums[1]) = 1. `nums[1]` = 1 > 0 -> negate: `nums[1]` becomes -1. Array: [3, -1, 3, -4, 2] [00:13:13].
i = 2: element = abs(nums[2]) = 3. `nums[3]` = -4 < 0 -> Match found! answer = 3, trigger break [00:13:34].
Restoration Loop [00:11:05]: Re-iterate to run `nums[i] = Math.abs(nums[i])`. Array restored back to [3, 1, 3, 4, 2].
Final returned answer = 3 [00:14:02].

APPROACH 1: Negative Index Marking with In-Place Restoration (Anchor Strategy)
Linear tracking pass using values as internal index flags [00:07:00]
If the element at the target index is positive, flag it as visited [00:07:55]
Parity mismatch maps an already visited location, indicating a duplicate element [00:08:10]
Restoration loop to maintain the array's original values [00:06:44, 00:11:05]
APPROACH 2: Floyd's Tortoise and Hare Cycle Detection Algorithm
Treats the array values as pointer nodes to form a linked list structure. Since there is a duplicate number,
a cycle is guaranteed to form. This approach requires zero array modifications or extra space.
Phase 1: Locate the intersection point inside the cycle loop
Phase 2: Find the entrance to the cycle loop (the duplicate value)
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Relies on matching distinct values inside intermediate collection maps.
This transitions space utilization metrics up to linear O(n) dimensions, adding object-boxing overhead.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Layout) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Two independent single-pass linear scans through the array dataset. |
| • Space Complexity: O(1) - Constant auxiliary tracking variables modified completely in-place. |

### Exact solution code

<details>
<summary>Open `FindTheDuplicateNumber.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * PROBLEM STATEMENT:
 * Given an array of integers 'nums' containing 'n + 1' integers where each integer is in the range [1, n] inclusive.
 * There is only one repeated integer in 'nums', return this repeated integer [00:00:40].
 * You must solve the problem without modifying the array 'nums' and uses only constant extra space [00:06:34].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: nums = [1, 3, 4, 2, 2]
 * - Process: Elements are within the valid index boundaries. Sifting across values identifies 2 as appearing twice.
 * - Result: 2
 * <p>
 * Example 2: nums = [3, 1, 3, 4, 2] (Simulated inside the video explanation [00:05:43, 00:12:34])
 * - Process:
 * - Use array values themselves as matching index locations by jumping via absolute magnitudes [00:04:34].
 * - index 0 (val 3): Go to index 3 and negate its element: `nums[3]` (4) becomes -4 [00:05:59].
 * - index 1 (val 1): Go to index 1 and negate its element: `nums[1]` (1) becomes -1 [00:06:06].
 * - index 2 (val 3): Go to index 3. `nums[3]` is already negative (-4) [00:06:16].
 * - This indicates that index 3 was visited before, mapping 3 as the duplicate number [00:06:21].
 * - To adhere to the non-modification constraint, restore the array elements back to positive values before returning [00:06:44, 00:11:05].
 * - Result: 3 [00:14:02]
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Negative Index Marking with In-Place Restoration):
 * • Index Initialization: Single pointer loop 'i' increments sequentially from 0 up to nums.length - 1 [00:07:00].
 * • Condition Boundaries: Extract the absolute value of the element to avoid out-of-bounds metrics: `element = Math.abs(nums[i])` [00:07:39].
 * • Operational Steps:
 * 1. Iterate over the array elements sequentially [00:07:00].
 * 2. For each element, fetch its absolute magnitude to determine the target tracking index [00:07:39].
 * 3. If `nums[element] > 0`, negate the value at that index to mark it as visited [00:07:55, 00:08:00].
 * 4. If `nums[element] < 0`, the duplicate number is found. Store it and break the loop [00:08:10, 00:10:59].
 * 5. Run a secondary loop to restore all negated numbers back to positive before returning the answer [00:11:05, 00:11:21].
 * • Time Complexity: O(n) - Two independent single-pass linear scans through the array dataset.
 * • Space Complexity: O(1) - Constant auxiliary tracking variables modified completely in-place.
 * • LOGIC BEHIND THIS APPROACH:
 * Since the elements are strictly bounded within the range `[1, n]`, each value can be mapped to a valid array index [00:03:17].
 * Using the array itself as a state registry by flipping elements to negative values removes the need for extra memory [00:03:35].
 * The first number that attempts to map to an already negative value reveals itself as the duplicate [00:04:05, 00:06:16].
 * <p>
 * ---
 * VISUAL DRY RUN (nums = [3, 1, 3, 4, 2]):
 * Initial State: nums = [3, 1, 3, 4, 2], answer = 0 [00:12:43]
 * i = 0: element = abs(nums[0]) = 3. `nums[3]` = 4 > 0 -> negate: `nums[3]` becomes -4. Array: [3, 1, 3, -4, 2] [00:12:59].
 * i = 1: element = abs(nums[1]) = 1. `nums[1]` = 1 > 0 -> negate: `nums[1]` becomes -1. Array: [3, -1, 3, -4, 2] [00:13:13].
 * i = 2: element = abs(nums[2]) = 3. `nums[3]` = -4 < 0 -> Match found! answer = 3, trigger break [00:13:34].
 * Restoration Loop [00:11:05]: Re-iterate to run `nums[i] = Math.abs(nums[i])`. Array restored back to [3, 1, 3, 4, 2].
 * Final returned answer = 3 [00:14:02].
 */
public class FindTheDuplicateNumber {

    // APPROACH 1: Negative Index Marking with In-Place Restoration (Anchor Strategy)
    public static int findDuplicateMarking(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int answer = 0;

        // Linear tracking pass using values as internal index flags [00:07:00]
        for (int i = 0; i < nums.length; i++) {
            int element = Math.abs(nums[i]); // Fetch pure magnitude to handle negative lookups safely [00:07:39]

            // If the element at the target index is positive, flag it as visited [00:07:55]
            if (nums[element] > 0) {
                nums[element] = -nums[element];
            } else {
                // Parity mismatch maps an already visited location, indicating a duplicate element [00:08:10]
                answer = element;
                break; // Terminate loop mutations immediately [00:10:59]
            }
        }

        // Restoration loop to maintain the array's original values [00:06:44, 00:11:05]
        for (int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i]);
        }

        return answer;
    }

    // APPROACH 2: Floyd's Tortoise and Hare Cycle Detection Algorithm
    // Treats the array values as pointer nodes to form a linked list structure. Since there is a duplicate number,
    // a cycle is guaranteed to form. This approach requires zero array modifications or extra space.
    public static int findDuplicateCycleDetection(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int tortoise = nums[0];
        int hare = nums[0];

        // Phase 1: Locate the intersection point inside the cycle loop
        do {
            tortoise = nums[tortoise];
            hare = nums[nums[hare]];
        } while (tortoise != hare);

        // Phase 2: Find the entrance to the cycle loop (the duplicate value)
        tortoise = nums[0];
        while (tortoise != hare) {
            tortoise = nums[tortoise];
            hare = nums[hare];
        }

        return tortoise;
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Relies on matching distinct values inside intermediate collection maps.
    // This transitions space utilization metrics up to linear O(n) dimensions, adding object-boxing overhead.
    public static int findDuplicateStream(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Set<Integer> uniqueSet = new HashSet<>();
        return Arrays.stream(nums)
                .boxed()
                .filter(num -> !uniqueSet.add(num)) // Filters out the first element that fails to add (the duplicate)
                .findFirst()
                .orElse(0);
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Layout) ---
        int[] test1 = {1, 3, 4, 2, 2};
        int res1_1 = findDuplicateMarking(test1.clone());
        int res1_2 = findDuplicateCycleDetection(test1);
        int res1_3 = findDuplicateStream(test1);

        System.out.println("Test Case 1: [1, 3, 4, 2, 2]");
        System.out.println("Approach 1 (Index Marking)  Result: " + res1_1);
        System.out.println("Approach 2 (Cycle Detect)   Result: " + res1_2);
        System.out.println("Approach 3 (Stream Pipeline) Result: " + res1_3);
        System.out.println("Verification: " + (res1_1 == 2 && res1_2 == 2 && res1_3 == 2 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        int[] test2 = {3, 1, 3, 4, 2};
        int res2_1 = findDuplicateMarking(test2.clone());
        int res2_2 = findDuplicateCycleDetection(test2);
        int res2_3 = findDuplicateStream(test2);

        System.out.println("Test Case 2: [3, 1, 3, 4, 2]");
        System.out.println("Approach 1 (Index Marking)  Result: " + res2_1);
        System.out.println("Approach 2 (Cycle Detect)   Result: " + res2_2);
        System.out.println("Approach 3 (Stream Pipeline) Result: " + res2_3);
        System.out.println("Verification: " + (res2_1 == 3 && res2_2 == 3 && res2_3 == 3 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 102. Given an integer array 'nums', return true if there exists a triple of indices (i, j, k)

**Class:** `IncreasingTripletSubsequence`
**Source:** [`IncreasingTripletSubsequence.java`](IncreasingTripletSubsequence.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an integer array 'nums', return true if there exists a triple of indices (i, j, k)
such that i < j < k and nums[i] < nums[j] < nums[k]. If no such indices exist, return false.
<p>
EXAMPLES & EXPLANATION:
Example 1: nums = [1, 2, 3, 4, 5]
- Process: The numbers are strictly ascending. Indices (0, 1, 2) correspond to values 1 < 2 < 3.
- Result: true
<p>
Example 2: nums = [8, 4, 3, 5, 7] (Simulated inside the video explanation [00:09:47])
- Process:
- 'first' initializes to +Infinity, tracks the lowest values: 8 -> 4 -> 3 [00:11:48].
- 5 arrives: 5 > 'first' (3), so it shifts down and updates 'second' = 5 [00:12:35].
- 7 arrives: 7 > 'first' (3) and 7 > 'second' (5). It falls to the 'else' branch [00:13:14].
- All three variables ('first', 'second', 'third') become resolved as 3 < 5 < 7.
- Result: true
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Two Variable State Preservation):
• Index Initialization: Single loop index 'i' goes from 0 to nums.length - 1 [00:08:04].
Two state boundaries, 'first' and 'second', are assigned Integer.MAX_VALUE [00:07:20].
• Condition Boundaries: If an element is smaller or equal to 'first', it replaces 'first'.
Else if it is smaller or equal to 'second', it replaces 'second'. Otherwise, it is strictly greater than both, completing the triplet.
• Operational Steps:
1. Iterate over array elements [00:08:04].
2. Update 'first' if element <= first [00:08:23].
3. Update 'second' if element <= second [00:08:52].
4. Return true if an element is greater than both [00:09:16].
• Time Complexity: O(n) - Single linear scanning loop.
• Space Complexity: O(1) - Uses constant extra space primitives.
• LOGIC BEHIND THIS APPROACH:
By dynamically minimizing 'first' and 'second', we maximize the potential window for a valid 'third' value to fall
beyond them [00:11:26]. Even if a smaller 'first' is encountered later without updating 'second', 'second' still stores
a valid threshold historical state linked implicitly to an older, larger 'first', ensuring sequence correctness.
<p>
---
VISUAL DRY RUN (nums = [8, 4, 3, 5, 7]):
Initial: first = INF, second = INF, third = INF [00:09:47]
i = 0: element = 8 -> 8 <= INF -> first = 8.
i = 1: element = 4 -> 4 <= 8   -> first = 4 [00:11:19].
i = 2: element = 3 -> 3 <= 4   -> first = 3 [00:11:48].
i = 3: element = 5 -> 5 > 3, 5 <= INF -> second = 5 [00:12:35].
i = 4: element = 7 -> 7 > 3, 7 > 5   -> Hits else branch. third = 7 [00:13:14]. Return true!

APPROACH 1: Two Variable State Preservation (Anchor Strategy)
If an element is greater than both 'first' and 'second', a valid triplet exists
APPROACH 2: Dynamic Suffix/Prefix Extreme Tracking (Min-Max Auxiliary Arrays)
Alternative structural design mapping historical left-min and right-max states to resolve tracking conditions.
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Using structural streams drops performance to O(n) space and extra complexity layering.
Maps the atomic reductions to verify state changes inside an custom accumulator array wrapper object.
Index 0: first, Index 1: second, Index 2: found flag (1=true, 0=false)
Comprehensive Verification Test Suite
--- TEST CASE 1 (Strictly Increasing) ---
--- TEST CASE 2 (From Video Board Explanation) ---
--- TEST CASE 3 (Negative Case - Decreasing) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (nums = [8, 4, 3, 5, 7]):
Initial: first = INF, second = INF, third = INF [00:09:47]
i = 0: element = 8 -> 8 <= INF -> first = 8.
i = 1: element = 4 -> 4 <= 8   -> first = 4 [00:11:19].
i = 2: element = 3 -> 3 <= 4   -> first = 3 [00:11:48].
i = 3: element = 5 -> 5 > 3, 5 <= INF -> second = 5 [00:12:35].
i = 4: element = 7 -> 7 > 3, 7 > 5   -> Hits else branch. third = 7 [00:13:14]. Return true!

APPROACH 1: Two Variable State Preservation (Anchor Strategy)
If an element is greater than both 'first' and 'second', a valid triplet exists
APPROACH 2: Dynamic Suffix/Prefix Extreme Tracking (Min-Max Auxiliary Arrays)
Alternative structural design mapping historical left-min and right-max states to resolve tracking conditions.
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Using structural streams drops performance to O(n) space and extra complexity layering.
Maps the atomic reductions to verify state changes inside an custom accumulator array wrapper object.
Index 0: first, Index 1: second, Index 2: found flag (1=true, 0=false)
Comprehensive Verification Test Suite
--- TEST CASE 1 (Strictly Increasing) ---
--- TEST CASE 2 (From Video Board Explanation) ---
--- TEST CASE 3 (Negative Case - Decreasing) ---
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Single linear scanning loop. |
| • Space Complexity: O(1) - Uses constant extra space primitives. |

### Exact solution code

<details>
<summary>Open `IncreasingTripletSubsequence.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.Arrays;

/**
 * PROBLEM STATEMENT:
 * Given an integer array 'nums', return true if there exists a triple of indices (i, j, k)
 * such that i < j < k and nums[i] < nums[j] < nums[k]. If no such indices exist, return false.
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: nums = [1, 2, 3, 4, 5]
 * - Process: The numbers are strictly ascending. Indices (0, 1, 2) correspond to values 1 < 2 < 3.
 * - Result: true
 * <p>
 * Example 2: nums = [8, 4, 3, 5, 7] (Simulated inside the video explanation [00:09:47])
 * - Process:
 * - 'first' initializes to +Infinity, tracks the lowest values: 8 -> 4 -> 3 [00:11:48].
 * - 5 arrives: 5 > 'first' (3), so it shifts down and updates 'second' = 5 [00:12:35].
 * - 7 arrives: 7 > 'first' (3) and 7 > 'second' (5). It falls to the 'else' branch [00:13:14].
 * - All three variables ('first', 'second', 'third') become resolved as 3 < 5 < 7.
 * - Result: true
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Two Variable State Preservation):
 * • Index Initialization: Single loop index 'i' goes from 0 to nums.length - 1 [00:08:04].
 * Two state boundaries, 'first' and 'second', are assigned Integer.MAX_VALUE [00:07:20].
 * • Condition Boundaries: If an element is smaller or equal to 'first', it replaces 'first'.
 * Else if it is smaller or equal to 'second', it replaces 'second'. Otherwise, it is strictly greater than both, completing the triplet.
 * • Operational Steps:
 * 1. Iterate over array elements [00:08:04].
 * 2. Update 'first' if element <= first [00:08:23].
 * 3. Update 'second' if element <= second [00:08:52].
 * 4. Return true if an element is greater than both [00:09:16].
 * • Time Complexity: O(n) - Single linear scanning loop.
 * • Space Complexity: O(1) - Uses constant extra space primitives.
 * • LOGIC BEHIND THIS APPROACH:
 * By dynamically minimizing 'first' and 'second', we maximize the potential window for a valid 'third' value to fall
 * beyond them [00:11:26]. Even if a smaller 'first' is encountered later without updating 'second', 'second' still stores
 * a valid threshold historical state linked implicitly to an older, larger 'first', ensuring sequence correctness.
 * <p>
 * ---
 * VISUAL DRY RUN (nums = [8, 4, 3, 5, 7]):
 * Initial: first = INF, second = INF, third = INF [00:09:47]
 * i = 0: element = 8 -> 8 <= INF -> first = 8.
 * i = 1: element = 4 -> 4 <= 8   -> first = 4 [00:11:19].
 * i = 2: element = 3 -> 3 <= 4   -> first = 3 [00:11:48].
 * i = 3: element = 5 -> 5 > 3, 5 <= INF -> second = 5 [00:12:35].
 * i = 4: element = 7 -> 7 > 3, 7 > 5   -> Hits else branch. third = 7 [00:13:14]. Return true!
 */
public class IncreasingTripletSubsequence {

    // APPROACH 1: Two Variable State Preservation (Anchor Strategy)
    public static boolean increasingTripletOptimal(int[] nums) {
        if (nums == null || nums.length < 3) return false;

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int num : nums) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
            } else {
                // If an element is greater than both 'first' and 'second', a valid triplet exists
                return true;
            }
        }
        return false;
    }

    // APPROACH 2: Dynamic Suffix/Prefix Extreme Tracking (Min-Max Auxiliary Arrays)
    // Alternative structural design mapping historical left-min and right-max states to resolve tracking conditions.
    public static boolean increasingTripletAuxiliaryArrays(int[] nums) {
        if (nums == null || nums.length < 3) return false;

        int n = nums.length;
        int[] minLeft = new int[n];
        int[] maxRight = new int[n];

        minLeft[0] = nums[0];
        for (int i = 1; i < n; i++) {
            minLeft[i] = Math.min(minLeft[i - 1], nums[i]);
        }

        maxRight[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], nums[i]);
        }

        for (int j = 1; j < n - 1; j++) {
            if (nums[j] > minLeft[j] && nums[j] < maxRight[j]) {
                return true;
            }
        }
        return false;
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Using structural streams drops performance to O(n) space and extra complexity layering.
    // Maps the atomic reductions to verify state changes inside an custom accumulator array wrapper object.
    public static boolean increasingTripletStream(int[] nums) {
        if (nums == null || nums.length < 3) return false;

        // Index 0: first, Index 1: second, Index 2: found flag (1=true, 0=false)
        int[] resultState = Arrays.stream(nums)
                .boxed()
                .reduce(
                        new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 0},
                        (state, current) -> {
                            if (state[2] == 1) return state; // Shortcut if found
                            if (current <= state[0]) {
                                state[0] = current;
                            } else if (current <= state[1]) {
                                state[1] = current;
                            } else {
                                state[2] = 1;
                            }
                            return state;
                        },
                        (s1, s2) -> s1 // Standard dummy combiner for sequential flows
                );

        return resultState[2] == 1;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Strictly Increasing) ---
        int[] test1 = {1, 2, 3, 4, 5};
        boolean res1_1 = increasingTripletOptimal(test1);
        boolean res1_2 = increasingTripletAuxiliaryArrays(test1);
        boolean res1_3 = increasingTripletStream(test1);

        System.out.println("Test Case 1: [1, 2, 3, 4, 5]");
        System.out.println("Approach 1 (Two Variable) Result: " + res1_1);
        System.out.println("Approach 2 (Aux Arrays)   Result: " + res1_2);
        System.out.println("Approach 3 (Stream API)   Result: " + res1_3);
        System.out.println("Verification: " + (res1_1 && res1_2 && res1_3 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        int[] test2 = {8, 4, 3, 5, 7};
        boolean res2_1 = increasingTripletOptimal(test2);
        boolean res2_2 = increasingTripletAuxiliaryArrays(test2);
        boolean res2_3 = increasingTripletStream(test2);

        System.out.println("Test Case 2: [8, 4, 3, 5, 7]");
        System.out.println("Approach 1 (Two Variable) Result: " + res2_1);
        System.out.println("Approach 2 (Aux Arrays)   Result: " + res2_2);
        System.out.println("Approach 3 (Stream API)   Result: " + res2_3);
        System.out.println("Verification: " + (res2_1 && res2_2 && res2_3 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (Negative Case - Decreasing) ---
        int[] test3 = {5, 4, 3, 2, 1};
        boolean res3_1 = increasingTripletOptimal(test3);
        boolean res3_2 = increasingTripletAuxiliaryArrays(test3);
        boolean res3_3 = increasingTripletStream(test3);

        System.out.println("Test Case 3: [5, 4, 3, 2, 1]");
        System.out.println("Approach 1 (Two Variable) Result: " + res3_1);
        System.out.println("Approach 2 (Aux Arrays)   Result: " + res3_2);
        System.out.println("Approach 3 (Stream API)   Result: " + res3_3);
        System.out.println("Verification: " + (!res3_1 && !res3_2 && !res3_3 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 103. You are given an array of integers 'stones' where stones[i] is the weight of the i-th stone [00:00:16].

**Class:** `LastStoneWeight`
**Source:** [`LastStoneWeight.java`](LastStoneWeight.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
You are given an array of integers 'stones' where stones[i] is the weight of the i-th stone [00:00:16].
We are playing a game with the stones. On each turn, we choose the heaviest two stones and smash them together [00:00:20].
Suppose the heaviest two stones have weights x and y with x <= y [00:00:41]. The result of this smash is:
- If x == y, both stones are completely destroyed [00:00:54].
- If x != y, the stone of weight x is destroyed, and the stone of weight y has new weight y - x [00:01:00].
At the end of the game, there is at most one stone left [00:01:06]. Return the weight of the last remaining stone.
If there are no stones left, return 0 [00:01:15].
<p>
EXAMPLES & EXPLANATION:
Example 1: stones = [2, 7, 4, 1, 8, 1] [00:01:30]
- Process:
- Smash 8 and 7 -> result 1. Array becomes [2, 4, 1, 1, 1] [00:01:38].
- Smash 4 and 2 -> result 2. Array becomes [2, 1, 1, 1] [00:01:51].
- Smash 2 and 1 -> result 1. Array becomes [1, 1, 1] [00:01:55].
- Smash 1 and 1 -> result 0 (both destroyed). Array becomes [1] [00:01:59].
- Result: 1 [00:02:05]
<p>
Example 2: stones = [8, 6, 7, 3] (Simulated inside the video explanation [00:09:59])
- Process:
- Load elements into a Max-Heap (PriorityQueue with Collections.reverseOrder()) [00:06:20].
- Turn 1: Poll 8 and 7 -> diff = 8 - 7 = 1. Add 1 back to heap [00:10:23]. Heap: [6, 3, 1].
- Turn 2: Poll 6 and 3 -> diff = 6 - 3 = 3. Add 3 back to heap [00:10:37]. Heap: [3, 1].
- Turn 3: Poll 3 and 1 -> diff = 3 - 1 = 2. Add 2 back to heap [00:10:52]. Heap: [2].
- Loop terminates since heap size is now 1 (not > 1) [00:11:01].
- Result: 2 [00:11:10]
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Max-Heap PriorityQueue):
• Index Initialization: No explicit array index pointer is used; state mutations are entirely managed
via sequential polling on a priority container [00:06:46].
• Condition Boundaries: Processing driving loops run dynamically while `maxHeap.size() > 1` [00:07:36].
• Operational Steps:
1. Initialize a `PriorityQueue<Integer>` configured with `Collections.reverseOrder()` to function as a Max-Heap [00:05:59].
2. Push all elements of the primitive array directly into the heap structure [00:06:46].
3. Inside the loop, extract the two largest elements using `.poll()` [00:07:50, 00:07:59].
4. Compute the difference. If `stone1 - stone2 > 0`, insert the difference back into the max-heap [00:08:15].
5. Post-loop check: if the heap is empty, return 0 [00:09:04]; otherwise, return the final top item [00:09:08].
• Time Complexity: O(n log n) - Extracting or inserting items requires logarithmic O(log n) time per step [00:05:35].
• Space Complexity: O(n) - Auxiliary space needed to allocate the underlying tree network structure [00:06:11].
• LOGIC BEHIND THIS APPROACH:
Sorting the array repeatedly after each smash is highly inefficient, leading to an O(n^2 log n) complexity [00:03:51].
A Max-Heap provides constant-time O(1) access to the largest elements and updates in logarithmic time O(log n) [00:05:29].
This ensures that the two heaviest stones are always processed first throughout all smashing rounds [00:04:35].
<p>
---
VISUAL DRY RUN (stones = [8, 6, 7, 3]):
Initial: heap = [8, 7, 6, 3] [00:09:59]
Turn 1: max = poll() -> 8. secondMax = poll() -> 7 [00:07:50, 00:07:59].
diff = 8 - 7 = 1. Since 1 != 0, push(1) [00:08:15]. Heap = [6, 3, 1] [00:10:23].
Turn 2: max = poll() -> 6. secondMax = poll() -> 3.
diff = 6 - 3 = 3. Since 3 != 0, push(3). Heap = [3, 1] [00:10:37].
Turn 3: max = poll() -> 3. secondMax = poll() -> 1.
diff = 3 - 1 = 2. Since 2 != 0, push(2). Heap = [2] [00:10:52].
Loop End: maxHeap.size() == 1. Check empty boundary: false [00:11:01].
Return maxHeap.poll() = 2 [00:11:10].

APPROACH 1: Max-Heap PriorityQueue (Anchor Strategy)
Instantiate Java PriorityQueue explicitly configured with reverse order comparator flags [00:05:59]
Bulk push entries directly to establish tree nodes [00:06:46]
Smashing loop runs until less than 2 elements remain [00:07:36]
Calculate structural residual weight boundaries
Handle empty boundary edge checks safely [00:09:04]
APPROACH 2: In-Place Sorting Iteration Strategy
Avoids separate heap structure allocations by utilizing primitive in-place library sorts.
Triggers severe recurring execution costs because sorting calls run sequentially inside the loop.
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Forcing stream allocations inside reduction layers triggers boxing cycles.
This dramatically impacts time efficiency markers compared to optimal primitive in-place heaps.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Classic Setup) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (stones = [8, 6, 7, 3]):
Initial: heap = [8, 7, 6, 3] [00:09:59]
Turn 1: max = poll() -> 8. secondMax = poll() -> 7 [00:07:50, 00:07:59].
diff = 8 - 7 = 1. Since 1 != 0, push(1) [00:08:15]. Heap = [6, 3, 1] [00:10:23].
Turn 2: max = poll() -> 6. secondMax = poll() -> 3.
diff = 6 - 3 = 3. Since 3 != 0, push(3). Heap = [3, 1] [00:10:37].
Turn 3: max = poll() -> 3. secondMax = poll() -> 1.
diff = 3 - 1 = 2. Since 2 != 0, push(2). Heap = [2] [00:10:52].
Loop End: maxHeap.size() == 1. Check empty boundary: false [00:11:01].
Return maxHeap.poll() = 2 [00:11:10].

APPROACH 1: Max-Heap PriorityQueue (Anchor Strategy)
Instantiate Java PriorityQueue explicitly configured with reverse order comparator flags [00:05:59]
Bulk push entries directly to establish tree nodes [00:06:46]
Smashing loop runs until less than 2 elements remain [00:07:36]
Calculate structural residual weight boundaries
Handle empty boundary edge checks safely [00:09:04]
APPROACH 2: In-Place Sorting Iteration Strategy
Avoids separate heap structure allocations by utilizing primitive in-place library sorts.
Triggers severe recurring execution costs because sorting calls run sequentially inside the loop.
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Forcing stream allocations inside reduction layers triggers boxing cycles.
This dramatically impacts time efficiency markers compared to optimal primitive in-place heaps.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Classic Setup) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n log n) - Extracting or inserting items requires logarithmic O(log n) time per step [00:05:35]. |
| • Space Complexity: O(n) - Auxiliary space needed to allocate the underlying tree network structure [00:06:11]. |

### Exact solution code

<details>
<summary>Open `LastStoneWeight.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

/**
 * PROBLEM STATEMENT:
 * You are given an array of integers 'stones' where stones[i] is the weight of the i-th stone [00:00:16].
 * We are playing a game with the stones. On each turn, we choose the heaviest two stones and smash them together [00:00:20].
 * Suppose the heaviest two stones have weights x and y with x <= y [00:00:41]. The result of this smash is:
 * - If x == y, both stones are completely destroyed [00:00:54].
 * - If x != y, the stone of weight x is destroyed, and the stone of weight y has new weight y - x [00:01:00].
 * At the end of the game, there is at most one stone left [00:01:06]. Return the weight of the last remaining stone.
 * If there are no stones left, return 0 [00:01:15].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: stones = [2, 7, 4, 1, 8, 1] [00:01:30]
 * - Process:
 * - Smash 8 and 7 -> result 1. Array becomes [2, 4, 1, 1, 1] [00:01:38].
 * - Smash 4 and 2 -> result 2. Array becomes [2, 1, 1, 1] [00:01:51].
 * - Smash 2 and 1 -> result 1. Array becomes [1, 1, 1] [00:01:55].
 * - Smash 1 and 1 -> result 0 (both destroyed). Array becomes [1] [00:01:59].
 * - Result: 1 [00:02:05]
 * <p>
 * Example 2: stones = [8, 6, 7, 3] (Simulated inside the video explanation [00:09:59])
 * - Process:
 * - Load elements into a Max-Heap (PriorityQueue with Collections.reverseOrder()) [00:06:20].
 * - Turn 1: Poll 8 and 7 -> diff = 8 - 7 = 1. Add 1 back to heap [00:10:23]. Heap: [6, 3, 1].
 * - Turn 2: Poll 6 and 3 -> diff = 6 - 3 = 3. Add 3 back to heap [00:10:37]. Heap: [3, 1].
 * - Turn 3: Poll 3 and 1 -> diff = 3 - 1 = 2. Add 2 back to heap [00:10:52]. Heap: [2].
 * - Loop terminates since heap size is now 1 (not > 1) [00:11:01].
 * - Result: 2 [00:11:10]
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Max-Heap PriorityQueue):
 * • Index Initialization: No explicit array index pointer is used; state mutations are entirely managed
 * via sequential polling on a priority container [00:06:46].
 * • Condition Boundaries: Processing driving loops run dynamically while `maxHeap.size() > 1` [00:07:36].
 * • Operational Steps:
 * 1. Initialize a `PriorityQueue<Integer>` configured with `Collections.reverseOrder()` to function as a Max-Heap [00:05:59].
 * 2. Push all elements of the primitive array directly into the heap structure [00:06:46].
 * 3. Inside the loop, extract the two largest elements using `.poll()` [00:07:50, 00:07:59].
 * 4. Compute the difference. If `stone1 - stone2 > 0`, insert the difference back into the max-heap [00:08:15].
 * 5. Post-loop check: if the heap is empty, return 0 [00:09:04]; otherwise, return the final top item [00:09:08].
 * • Time Complexity: O(n log n) - Extracting or inserting items requires logarithmic O(log n) time per step [00:05:35].
 * • Space Complexity: O(n) - Auxiliary space needed to allocate the underlying tree network structure [00:06:11].
 * • LOGIC BEHIND THIS APPROACH:
 * Sorting the array repeatedly after each smash is highly inefficient, leading to an O(n^2 log n) complexity [00:03:51].
 * A Max-Heap provides constant-time O(1) access to the largest elements and updates in logarithmic time O(log n) [00:05:29].
 * This ensures that the two heaviest stones are always processed first throughout all smashing rounds [00:04:35].
 * <p>
 * ---
 * VISUAL DRY RUN (stones = [8, 6, 7, 3]):
 * Initial: heap = [8, 7, 6, 3] [00:09:59]
 * Turn 1: max = poll() -> 8. secondMax = poll() -> 7 [00:07:50, 00:07:59].
 * diff = 8 - 7 = 1. Since 1 != 0, push(1) [00:08:15]. Heap = [6, 3, 1] [00:10:23].
 * Turn 2: max = poll() -> 6. secondMax = poll() -> 3.
 * diff = 6 - 3 = 3. Since 3 != 0, push(3). Heap = [3, 1] [00:10:37].
 * Turn 3: max = poll() -> 3. secondMax = poll() -> 1.
 * diff = 3 - 1 = 2. Since 2 != 0, push(2). Heap = [2] [00:10:52].
 * Loop End: maxHeap.size() == 1. Check empty boundary: false [00:11:01].
 * Return maxHeap.poll() = 2 [00:11:10].
 */
public class LastStoneWeight {

    // APPROACH 1: Max-Heap PriorityQueue (Anchor Strategy)
    public static int lastStoneWeightOptimal(int[] stones) {
        if (stones == null || stones.length == 0) return 0;

        // Instantiate Java PriorityQueue explicitly configured with reverse order comparator flags [00:05:59]
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // Bulk push entries directly to establish tree nodes [00:06:46]
        for (int stone : stones) {
            maxHeap.add(stone);
        }

        // Smashing loop runs until less than 2 elements remain [00:07:36]
        while (maxHeap.size() > 1) {
            int absoluteMax = maxHeap.poll(); // Pull out heaviest element [00:07:50]
            int secondaryMax = maxHeap.poll(); // Pull out second heaviest element [00:07:59]

            // Calculate structural residual weight boundaries
            if (absoluteMax != secondaryMax) {
                maxHeap.add(absoluteMax - secondaryMax); // Re-insert residual fragment back to heap [00:08:34]
            }
        }

        // Handle empty boundary edge checks safely [00:09:04]
        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }

    // APPROACH 2: In-Place Sorting Iteration Strategy
    // Avoids separate heap structure allocations by utilizing primitive in-place library sorts.
    // Triggers severe recurring execution costs because sorting calls run sequentially inside the loop.
    public static int lastStoneWeightSorting(int[] stones) {
        if (stones == null || stones.length == 0) return 0;

        int validLength = stones.length;

        while (validLength > 1) {
            Arrays.sort(stones, 0, validLength);

            int stone1 = stones[validLength - 1];
            int stone2 = stones[validLength - 2];

            if (stone1 == stone2) {
                validLength -= 2;
            } else {
                stones[validLength - 2] = stone1 - stone2;
                validLength -= 1;
            }
        }

        return validLength == 0 ? 0 : stones[0];
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Forcing stream allocations inside reduction layers triggers boxing cycles.
    // This dramatically impacts time efficiency markers compared to optimal primitive in-place heaps.
    public static int lastStoneWeightStream(int[] stones) {
        if (stones == null || stones.length == 0) return 0;

        PriorityQueue<Integer> maxHeap = Arrays.stream(stones)
                .boxed()
                .collect(Collectors.toCollection(() -> new PriorityQueue<>(Collections.reverseOrder())));

        while (maxHeap.size() > 1) {
            int s1 = maxHeap.poll();
            int s2 = maxHeap.poll();
            if (s1 != s2) {
                maxHeap.add(s1 - s2);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Classic Setup) ---
        int[] test1 = {2, 7, 4, 1, 8, 1};
        int res1_1 = lastStoneWeightOptimal(test1.clone());
        int res1_2 = lastStoneWeightSorting(test1.clone());
        int res1_3 = lastStoneWeightStream(test1.clone());

        System.out.println("Test Case 1: [2, 7, 4, 1, 8, 1]");
        System.out.println("Approach 1 (Max Heap)    Result: " + res1_1);
        System.out.println("Approach 2 (In-Place S)  Result: " + res1_2);
        System.out.println("Approach 3 (Stream API)  Result: " + res1_3);
        System.out.println("Verification: " + (res1_1 == 1 && res1_2 == 1 && res1_3 == 1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        int[] test2 = {8, 6, 7, 3};
        int res2_1 = lastStoneWeightOptimal(test2.clone());
        int res2_2 = lastStoneWeightSorting(test2.clone());
        int res2_3 = lastStoneWeightStream(test2.clone());

        System.out.println("Test Case 2: [8, 6, 7, 3]");
        System.out.println("Approach 1 (Max Heap)    Result: " + res2_1);
        System.out.println("Approach 2 (In-Place S)  Result: " + res2_2);
        System.out.println("Approach 3 (Stream API)  Result: " + res2_3);
        System.out.println("Verification: " + (res2_1 == 2 && res2_2 == 2 && res2_3 == 2 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 104. Given an unsorted array of integers 'nums', return the length of the longest consecutive elements sequence [00:00:22].

**Class:** `LongestConsecutiveSequence`
**Source:** [`LongestConsecutiveSequence.java`](LongestConsecutiveSequence.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an unsorted array of integers 'nums', return the length of the longest consecutive elements sequence [00:00:22].
You must write an algorithm that runs in O(n) time complexity [00:02:05].
<p>
EXAMPLES & EXPLANATION:
Example 1: nums = [100, 4, 200, 1, 3, 2] [00:00:43]
- Process: The longest consecutive elements sequence is [1, 2, 3, 4]. Its length is 4 [00:00:52].
- Result: 4
<p>
Example 2: nums = [10, 120, 1, 9, 2, 3, 4, 5] (Simulated inside the video explanation [00:02:30, 00:17:03])
- Process:
- Load all numbers into a `HashMap<Integer, Boolean>` initially paired with `false` [00:04:12, 00:17:11].
- Check for cluster starting boundaries (anchors): A number starts a sequence if `num - 1` is completely
absent from our tracking catalog [00:05:39, 00:17:40].
- 120, 1, and 9 qualify as sequence starting points [00:07:46, 00:18:40].
- Anchor 1 expands continuously: 1 -> 2 -> 3 -> 4 -> 5, accumulating a streak length of 5 [00:08:41, 00:20:44].
- Anchor 9 expands to 10, capturing a streak length of 2 [00:09:05, 00:21:18].
- Max streak found across sequences is 5 [00:09:14, 00:21:46].
- Result: 5
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - HashMap Sequence Boundary Anchoring):
• Index Initialization: Sequential iterations scan individual keys populated directly from the associative map's unique keySet [00:10:52, 00:14:04].
• Condition Boundaries: If `map.containsKey(num - 1)` is false, flag the element as a cluster start anchor (`map.put(num, true)`) [00:06:29, 00:11:42].
• Operational Steps:
1. Build a `HashMap<Integer, Boolean>` storing array keys matched initially to a default false state flag [00:09:35, 00:10:13].
2. Identify sequences boundaries: if `num - 1` is missing, mark the key as a sequence starter [00:06:35, 00:11:50].
3. If marked true, run an inner loop `while(map.containsKey(num + streakCount))` to extend the count [00:08:06, 00:14:44].
4. Benchmark updates: `maxStreak = max(maxStreak, streakCount)` at each completion phase [00:08:45, 00:15:26].
• Time Complexity: O(n) - Although an inner loop exists, each element is visited at most twice across executions [00:02:05].
• Space Complexity: O(n) - Storage tracking mapping arrays over structural hashing maps [00:06:11].
• LOGIC BEHIND THIS APPROACH:
Sorting a collection natively breaches the O(n) linear performance boundary by scaling at O(n log n) [00:02:10].
An associative lookup allows us to check for neighbors in constant time O(1) [00:03:16]. By processing sequences
only from their absolute beginning (the anchor where `num - 1` does not exist), we prevent redundant sub-streak calculations,
keeping the total algorithm overhead linear [00:04:42].
<p>
---
VISUAL DRY RUN (nums = [10, 120, 1, 9, 2, 3, 4, 5]):
Hashing Catalog State [00:17:11]: {10=false, 120=true, 1=true, 9=true, 2=false, 3=false, 4=false, 5=false}
Processing Loop (maxStreak = 0) [00:18:58]:
- key = 10 -> map.get(10) is false -> Skip internal tracking loops.
- key = 120 -> map.get(120) is true -> Loop: containsKey(121) is false. streak=1. maxStreak = max(0, 1) = 1 [00:19:42].
- key = 1 -> map.get(1) is true -> Loop updates: containsKey(2)=true, containsKey(3)=true, containsKey(4)=true, containsKey(5)=true,
containsKey(6)=false. streakCount reaches 5. maxStreak = max(1, 5) = 5 [00:20:44].
- key = 9 -> map.get(9) is true -> Loop updates: containsKey(10)=true, containsKey(11)=false. streakCount reaches 2.
maxStreak = max(5, 2) = 5 [00:21:28].
- Trailing keys (2, 3, 4, 5) evaluate to false, skipping execution loops [00:21:37].
Output returned = 5.

APPROACH 1: HashMap Sequence Boundary Anchoring (Anchor Strategy)
Initial setup pass to catalog unique elements into the hash layer [00:09:35]
Boundary scanning pass to label valid cluster anchors [00:10:34]
Sequence expansion pass evaluating marked starting baselines [00:13:58]
Greedily count consecutive elements forward in constant time [00:14:44]
APPROACH 2: HashSet Sequence Core Optimization
Streamlines Approach 1 by using a `HashSet` instead of a map. The membership test `!set.contains(num - 1)`
provides clean anchor tracking with a smaller extra memory footprint.
Check if 'num' behaves as the true initial block anchor
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Collecting elements into sets and evaluating streams adds significant object boxing
overhead. While the pipeline abstraction is clean, it relies on complete linear memory passes, making it less
performant than primitive configurations.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Elements) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (nums = [10, 120, 1, 9, 2, 3, 4, 5]):
Hashing Catalog State [00:17:11]: {10=false, 120=true, 1=true, 9=true, 2=false, 3=false, 4=false, 5=false}
Processing Loop (maxStreak = 0) [00:18:58]:
- key = 10 -> map.get(10) is false -> Skip internal tracking loops.
- key = 120 -> map.get(120) is true -> Loop: containsKey(121) is false. streak=1. maxStreak = max(0, 1) = 1 [00:19:42].
- key = 1 -> map.get(1) is true -> Loop updates: containsKey(2)=true, containsKey(3)=true, containsKey(4)=true, containsKey(5)=true,
containsKey(6)=false. streakCount reaches 5. maxStreak = max(1, 5) = 5 [00:20:44].
- key = 9 -> map.get(9) is true -> Loop updates: containsKey(10)=true, containsKey(11)=false. streakCount reaches 2.
maxStreak = max(5, 2) = 5 [00:21:28].
- Trailing keys (2, 3, 4, 5) evaluate to false, skipping execution loops [00:21:37].
Output returned = 5.

APPROACH 1: HashMap Sequence Boundary Anchoring (Anchor Strategy)
Initial setup pass to catalog unique elements into the hash layer [00:09:35]
Boundary scanning pass to label valid cluster anchors [00:10:34]
Sequence expansion pass evaluating marked starting baselines [00:13:58]
Greedily count consecutive elements forward in constant time [00:14:44]
APPROACH 2: HashSet Sequence Core Optimization
Streamlines Approach 1 by using a `HashSet` instead of a map. The membership test `!set.contains(num - 1)`
provides clean anchor tracking with a smaller extra memory footprint.
Check if 'num' behaves as the true initial block anchor
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Collecting elements into sets and evaluating streams adds significant object boxing
overhead. While the pipeline abstraction is clean, it relies on complete linear memory passes, making it less
performant than primitive configurations.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Elements) ---
--- TEST CASE 2 (From Video Board Explanation) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| You must write an algorithm that runs in O(n) time complexity [00:02:05]. |
| • Time Complexity: O(n) - Although an inner loop exists, each element is visited at most twice across executions [00:02:05]. |
| • Space Complexity: O(n) - Storage tracking mapping arrays over structural hashing maps [00:06:11]. |

### Exact solution code

<details>
<summary>Open `LongestConsecutiveSequence.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.*;
import java.util.stream.Collectors;

/**
 * PROBLEM STATEMENT:
 * Given an unsorted array of integers 'nums', return the length of the longest consecutive elements sequence [00:00:22].
 * You must write an algorithm that runs in O(n) time complexity [00:02:05].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: nums = [100, 4, 200, 1, 3, 2] [00:00:43]
 * - Process: The longest consecutive elements sequence is [1, 2, 3, 4]. Its length is 4 [00:00:52].
 * - Result: 4
 * <p>
 * Example 2: nums = [10, 120, 1, 9, 2, 3, 4, 5] (Simulated inside the video explanation [00:02:30, 00:17:03])
 * - Process:
 * - Load all numbers into a `HashMap<Integer, Boolean>` initially paired with `false` [00:04:12, 00:17:11].
 * - Check for cluster starting boundaries (anchors): A number starts a sequence if `num - 1` is completely
 * absent from our tracking catalog [00:05:39, 00:17:40].
 * - 120, 1, and 9 qualify as sequence starting points [00:07:46, 00:18:40].
 * - Anchor 1 expands continuously: 1 -> 2 -> 3 -> 4 -> 5, accumulating a streak length of 5 [00:08:41, 00:20:44].
 * - Anchor 9 expands to 10, capturing a streak length of 2 [00:09:05, 00:21:18].
 * - Max streak found across sequences is 5 [00:09:14, 00:21:46].
 * - Result: 5
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - HashMap Sequence Boundary Anchoring):
 * • Index Initialization: Sequential iterations scan individual keys populated directly from the associative map's unique keySet [00:10:52, 00:14:04].
 * • Condition Boundaries: If `map.containsKey(num - 1)` is false, flag the element as a cluster start anchor (`map.put(num, true)`) [00:06:29, 00:11:42].
 * • Operational Steps:
 * 1. Build a `HashMap<Integer, Boolean>` storing array keys matched initially to a default false state flag [00:09:35, 00:10:13].
 * 2. Identify sequences boundaries: if `num - 1` is missing, mark the key as a sequence starter [00:06:35, 00:11:50].
 * 3. If marked true, run an inner loop `while(map.containsKey(num + streakCount))` to extend the count [00:08:06, 00:14:44].
 * 4. Benchmark updates: `maxStreak = max(maxStreak, streakCount)` at each completion phase [00:08:45, 00:15:26].
 * • Time Complexity: O(n) - Although an inner loop exists, each element is visited at most twice across executions [00:02:05].
 * • Space Complexity: O(n) - Storage tracking mapping arrays over structural hashing maps [00:06:11].
 * • LOGIC BEHIND THIS APPROACH:
 * Sorting a collection natively breaches the O(n) linear performance boundary by scaling at O(n log n) [00:02:10].
 * An associative lookup allows us to check for neighbors in constant time O(1) [00:03:16]. By processing sequences
 * only from their absolute beginning (the anchor where `num - 1` does not exist), we prevent redundant sub-streak calculations,
 * keeping the total algorithm overhead linear [00:04:42].
 * <p>
 * ---
 * VISUAL DRY RUN (nums = [10, 120, 1, 9, 2, 3, 4, 5]):
 * Hashing Catalog State [00:17:11]: {10=false, 120=true, 1=true, 9=true, 2=false, 3=false, 4=false, 5=false}
 * Processing Loop (maxStreak = 0) [00:18:58]:
 * - key = 10 -> map.get(10) is false -> Skip internal tracking loops.
 * - key = 120 -> map.get(120) is true -> Loop: containsKey(121) is false. streak=1. maxStreak = max(0, 1) = 1 [00:19:42].
 * - key = 1 -> map.get(1) is true -> Loop updates: containsKey(2)=true, containsKey(3)=true, containsKey(4)=true, containsKey(5)=true,
 * containsKey(6)=false. streakCount reaches 5. maxStreak = max(1, 5) = 5 [00:20:44].
 * - key = 9 -> map.get(9) is true -> Loop updates: containsKey(10)=true, containsKey(11)=false. streakCount reaches 2.
 * maxStreak = max(5, 2) = 5 [00:21:28].
 * - Trailing keys (2, 3, 4, 5) evaluate to false, skipping execution loops [00:21:37].
 * Output returned = 5.
 */
public class LongestConsecutiveSequence {

    // APPROACH 1: HashMap Sequence Boundary Anchoring (Anchor Strategy)
    public static int longestConsecutiveOptimal(int[] nums) {
        if (nums == null || nums.length == 0) return 0; // Guard clause for empty boundaries [00:13:45, 00:19:19]

        Map<Integer, Boolean> trackingMap = new HashMap<>();

        // Initial setup pass to catalog unique elements into the hash layer [00:09:35]
        for (int num : nums) {
            trackingMap.put(num, false);
        }

        // Boundary scanning pass to label valid cluster anchors [00:10:34]
        for (int key : trackingMap.keySet()) {
            if (!trackingMap.containsKey(key - 1)) {
                trackingMap.put(key, true); // Mark element as a verified sequence starter [00:06:35, 00:11:50]
            }
        }

        int maxStreak = 0;

        // Sequence expansion pass evaluating marked starting baselines [00:13:58]
        for (int key : trackingMap.keySet()) {
            if (trackingMap.get(key)) { // Process only active starting points [00:14:15]
                int currentStreak = 1;

                // Greedily count consecutive elements forward in constant time [00:14:44]
                while (trackingMap.containsKey(key + currentStreak)) {
                    currentStreak++;
                }

                maxStreak = Math.max(maxStreak, currentStreak); // Sync maximum metric [00:15:26]
            }
        }
        return maxStreak;
    }

    // APPROACH 2: HashSet Sequence Core Optimization
    // Streamlines Approach 1 by using a `HashSet` instead of a map. The membership test `!set.contains(num - 1)`
    // provides clean anchor tracking with a smaller extra memory footprint.
    public static int longestConsecutiveSet(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Set<Integer> uniqueSet = new HashSet<>();
        for (int num : nums) {
            uniqueSet.add(num);
        }

        int maxStreak = 0;

        for (int num : uniqueSet) {
            // Check if 'num' behaves as the true initial block anchor
            if (!uniqueSet.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (uniqueSet.contains(currentNum + 1)) {
                    currentNum += 1;
                    currentStreak += 1;
                }

                maxStreak = Math.max(maxStreak, currentStreak);
            }
        }
        return maxStreak;
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Collecting elements into sets and evaluating streams adds significant object boxing
    // overhead. While the pipeline abstraction is clean, it relies on complete linear memory passes, making it less
    // performant than primitive configurations.
    public static int longestConsecutiveStream(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Set<Integer> uniqueSet = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toSet());

        return uniqueSet.stream()
                .filter(num -> !uniqueSet.contains(num - 1)) // Filter out non-anchor items
                .mapToInt(anchor -> {
                    int streak = 1;
                    while (uniqueSet.contains(anchor + streak)) {
                        streak++;
                    }
                    return streak;
                })
                .max()
                .orElse(0);
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Elements) ---
        int[] test1 = {100, 4, 200, 1, 3, 2};
        int res1_1 = longestConsecutiveOptimal(test1);
        int res1_2 = longestConsecutiveSet(test1);
        int res1_3 = longestConsecutiveStream(test1);

        System.out.println("Test Case 1: [100, 4, 200, 1, 3, 2]");
        System.out.println("Approach 1 (HashMap Anchor) Result: " + res1_1);
        System.out.println("Approach 2 (HashSet Lookup) Result: " + res1_2);
        System.out.println("Approach 3 (Stream Pipeline) Result: " + res1_3);
        System.out.println("Verification: " + (res1_1 == 4 && res1_2 == 4 && res1_3 == 4 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        int[] test2 = {10, 120, 1, 9, 2, 3, 4, 5};
        int res2_1 = longestConsecutiveOptimal(test2);
        int res2_2 = longestConsecutiveSet(test2);
        int res2_3 = longestConsecutiveStream(test2);

        System.out.println("Test Case 2: [10, 120, 1, 9, 2, 3, 4, 5]");
        System.out.println("Approach 1 (HashMap Anchor) Result: " + res2_1);
        System.out.println("Approach 2 (HashSet Lookup) Result: " + res2_2);
        System.out.println("Approach 3 (Stream Pipeline) Result: " + res2_3);
        System.out.println("Verification: " + (res2_1 == 5 && res2_2 == 5 && res2_3 == 5 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 105. Given an array of positive integers 'nums', return the maximum possible sum of an ascending sub-array.

**Class:** `MaximumAscendingSubarraySum`
**Source:** [`MaximumAscendingSubarraySum.java`](MaximumAscendingSubarraySum.java)
**Pattern:** Dynamic programming

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an array of positive integers 'nums', return the maximum possible sum of an ascending sub-array.
A sub-array is defined as a contiguous sequence of elements in an array [00:00:25].
A sub-array [nums[l], nums[l+1], ..., nums[r-1], nums[r]] is ascending if for all i where l <= i < r,
nums[i] < nums[i+1]. Note that a sub-array of size 1 is considered ascending [00:03:44].
<p>
EXAMPLES & EXPLANATION:
Example 1: nums = [10, 20, 30, 5, 10, 50] [00:00:46]
- Process: There are two main ascending sub-arrays:
- [10, 20, 30] -> Sum = 10 + 20 + 30 = 60.
- [5, 10, 50]  -> Sum = 5 + 10 + 50 = 65.
- Comparing both sums, 65 is larger.
- Result: 65
<p>
Example 2: nums = [10, 20, 30, 10, 50, 80] (Simulated inside the video explanation [00:09:07])
- Process:
- The first sub-array is [10, 20, 30] -> Sum = 60 [00:10:18].
- At index 3, the element breaks the ascending order (10 is not > 30), triggering an evaluation update.
'maxSum' locks in 60 [00:10:29].
- The next ascending sub-array starts from index 3: [10, 50, 80] -> Sum = 10 + 50 + 80 = 140 [00:11:20].
- After processing terminates, a final edge comparison sets the maximum value to 140 [00:11:38].
- Result: 140
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Iterative Accumulation & Reset):
• Index Initialization: Single pointer loop 'i' steps from index 1 up to nums.length - 1 [00:06:59].
• Condition Boundaries: If `nums[i] > nums[i - 1]`, add to the current running sum sequence [00:07:16].
Otherwise, update the global maximum accumulator state and reset the sequence baseline [00:07:47].
• Operational Steps:
1. Initialize `currentSum = nums[0]` and `maxSum = nums[0]` [00:06:44].
2. Iterate from `i = 1` through the array [00:06:59].
3. If descending/equal sequence break: compute `maxSum = max(maxSum, currentSum)`, then overwrite `currentSum = nums[i]` [00:07:52].
4. Post-loop evaluation check: `maxSum = max(maxSum, currentSum)` to handle trailing sub-array structures [00:08:24].
• Time Complexity: O(n) - Single scan pass across the array elements.
• Space Complexity: O(1) - Evaluates operations entirely in-place with minimal extra overhead.
• LOGIC BEHIND THIS APPROACH:
Because all numbers are positive, extending a valid ascending sequence directly adds net positive value to our sum [00:01:18].
When the ascending rule breaks, the current sub-array can no longer be legally extended. We record its sum, and immediately
use the current value as the starting foundation for a fresh tracking candidate [00:05:23].
<p>
---
VISUAL DRY RUN (nums = [10, 20, 30, 10, 50, 80]):
Initial: currentSum = 10, maxSum = 10 [00:09:36]
i = 1: nums[1]=20 > nums[0]=10 -> currentSum = 10 + 20 = 30 [00:10:06].
i = 2: nums[2]=30 > nums[1]=20 -> currentSum = 30 + 30 = 60 [00:10:18].
i = 3: nums[3]=10 <= nums[2]=30 -> Break! maxSum = max(10, 60) = 60. Reset currentSum = 10 [00:10:29].
i = 4: nums[4]=50 > nums[3]=10 -> currentSum = 10 + 50 = 60 [00:11:08].
i = 5: nums[5]=80 > nums[4]=50 -> currentSum = 60 + 80 = 140 [00:11:20].
Loop End: Post-evaluation -> maxSum = max(60, 140) = 140 [00:11:38]. Final return = 140.

APPROACH 1: Iterative Accumulation & Reset (Anchor Strategy)
Final trailing check to capture sequences ending at the last index boundary
APPROACH 2: Flagged Space In-Place Two-Pointer Window Strategy
Uses structural limits mapping window ranges via start and end indicators instead of checking immediate neighbors directly.
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Relies on stateful reduction logic wrapping primitive parameters in custom object state boxes.
Triggers severe resource overhead from tracking transient reference instances instead of updating array elements in-place.
index 0: global max sum, index 1: rolling current sequence sum
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Mixed Arrays) ---
--- TEST CASE 2 (From Video Board Explanation) ---
--- TEST CASE 3 (Strictly Decreasing Constraints) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (nums = [10, 20, 30, 10, 50, 80]):
Initial: currentSum = 10, maxSum = 10 [00:09:36]
i = 1: nums[1]=20 > nums[0]=10 -> currentSum = 10 + 20 = 30 [00:10:06].
i = 2: nums[2]=30 > nums[1]=20 -> currentSum = 30 + 30 = 60 [00:10:18].
i = 3: nums[3]=10 <= nums[2]=30 -> Break! maxSum = max(10, 60) = 60. Reset currentSum = 10 [00:10:29].
i = 4: nums[4]=50 > nums[3]=10 -> currentSum = 10 + 50 = 60 [00:11:08].
i = 5: nums[5]=80 > nums[4]=50 -> currentSum = 60 + 80 = 140 [00:11:20].
Loop End: Post-evaluation -> maxSum = max(60, 140) = 140 [00:11:38]. Final return = 140.

APPROACH 1: Iterative Accumulation & Reset (Anchor Strategy)
Final trailing check to capture sequences ending at the last index boundary
APPROACH 2: Flagged Space In-Place Two-Pointer Window Strategy
Uses structural limits mapping window ranges via start and end indicators instead of checking immediate neighbors directly.
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Relies on stateful reduction logic wrapping primitive parameters in custom object state boxes.
Triggers severe resource overhead from tracking transient reference instances instead of updating array elements in-place.
index 0: global max sum, index 1: rolling current sequence sum
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Mixed Arrays) ---
--- TEST CASE 2 (From Video Board Explanation) ---
--- TEST CASE 3 (Strictly Decreasing Constraints) ---
```

#### Pattern lens

`input choices -> state table -> transition -> completed row/column -> answer`. Write down what one cell means before calculating the next cell; the invariant is that every completed cell already represents the best answer for its subproblem.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Single scan pass across the array elements. |
| • Space Complexity: O(1) - Evaluates operations entirely in-place with minimal extra overhead. |

### Exact solution code

<details>
<summary>Open `MaximumAscendingSubarraySum.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.stream.IntStream;

/**
 * PROBLEM STATEMENT:
 * Given an array of positive integers 'nums', return the maximum possible sum of an ascending sub-array.
 * A sub-array is defined as a contiguous sequence of elements in an array [00:00:25].
 * A sub-array [nums[l], nums[l+1], ..., nums[r-1], nums[r]] is ascending if for all i where l <= i < r,
 * nums[i] < nums[i+1]. Note that a sub-array of size 1 is considered ascending [00:03:44].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: nums = [10, 20, 30, 5, 10, 50] [00:00:46]
 * - Process: There are two main ascending sub-arrays:
 * - [10, 20, 30] -> Sum = 10 + 20 + 30 = 60.
 * - [5, 10, 50]  -> Sum = 5 + 10 + 50 = 65.
 * - Comparing both sums, 65 is larger.
 * - Result: 65
 * <p>
 * Example 2: nums = [10, 20, 30, 10, 50, 80] (Simulated inside the video explanation [00:09:07])
 * - Process:
 * - The first sub-array is [10, 20, 30] -> Sum = 60 [00:10:18].
 * - At index 3, the element breaks the ascending order (10 is not > 30), triggering an evaluation update.
 * 'maxSum' locks in 60 [00:10:29].
 * - The next ascending sub-array starts from index 3: [10, 50, 80] -> Sum = 10 + 50 + 80 = 140 [00:11:20].
 * - After processing terminates, a final edge comparison sets the maximum value to 140 [00:11:38].
 * - Result: 140
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Iterative Accumulation & Reset):
 * • Index Initialization: Single pointer loop 'i' steps from index 1 up to nums.length - 1 [00:06:59].
 * • Condition Boundaries: If `nums[i] > nums[i - 1]`, add to the current running sum sequence [00:07:16].
 * Otherwise, update the global maximum accumulator state and reset the sequence baseline [00:07:47].
 * • Operational Steps:
 * 1. Initialize `currentSum = nums[0]` and `maxSum = nums[0]` [00:06:44].
 * 2. Iterate from `i = 1` through the array [00:06:59].
 * 3. If descending/equal sequence break: compute `maxSum = max(maxSum, currentSum)`, then overwrite `currentSum = nums[i]` [00:07:52].
 * 4. Post-loop evaluation check: `maxSum = max(maxSum, currentSum)` to handle trailing sub-array structures [00:08:24].
 * • Time Complexity: O(n) - Single scan pass across the array elements.
 * • Space Complexity: O(1) - Evaluates operations entirely in-place with minimal extra overhead.
 * • LOGIC BEHIND THIS APPROACH:
 * Because all numbers are positive, extending a valid ascending sequence directly adds net positive value to our sum [00:01:18].
 * When the ascending rule breaks, the current sub-array can no longer be legally extended. We record its sum, and immediately
 * use the current value as the starting foundation for a fresh tracking candidate [00:05:23].
 * <p>
 * ---
 * VISUAL DRY RUN (nums = [10, 20, 30, 10, 50, 80]):
 * Initial: currentSum = 10, maxSum = 10 [00:09:36]
 * i = 1: nums[1]=20 > nums[0]=10 -> currentSum = 10 + 20 = 30 [00:10:06].
 * i = 2: nums[2]=30 > nums[1]=20 -> currentSum = 30 + 30 = 60 [00:10:18].
 * i = 3: nums[3]=10 <= nums[2]=30 -> Break! maxSum = max(10, 60) = 60. Reset currentSum = 10 [00:10:29].
 * i = 4: nums[4]=50 > nums[3]=10 -> currentSum = 10 + 50 = 60 [00:11:08].
 * i = 5: nums[5]=80 > nums[4]=50 -> currentSum = 60 + 80 = 140 [00:11:20].
 * Loop End: Post-evaluation -> maxSum = max(60, 140) = 140 [00:11:38]. Final return = 140.
 */
public class MaximumAscendingSubarraySum {

    // APPROACH 1: Iterative Accumulation & Reset (Anchor Strategy)
    public static int maxAscendingSumOptimal(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                currentSum += nums[i];
            } else {
                maxSum = Math.max(maxSum, currentSum);
                currentSum = nums[i]; // Reset sequence tracker using current break component boundary
            }
        }

        // Final trailing check to capture sequences ending at the last index boundary
        return Math.max(maxSum, currentSum);
    }

    // APPROACH 2: Flagged Space In-Place Two-Pointer Window Strategy
    // Uses structural limits mapping window ranges via start and end indicators instead of checking immediate neighbors directly.
    public static int maxAscendingSumTwoPointer(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int n = nums.length;
        int maxSum = 0;
        int start = 0;

        while (start < n) {
            int runningSum = nums[start];
            int end = start + 1;

            while (end < n && nums[end] > nums[end - 1]) {
                runningSum += nums[end];
                end++;
            }

            maxSum = Math.max(maxSum, runningSum);
            start = end; // Forward pointer jumps over the fully scanned section
        }

        return maxSum;
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Relies on stateful reduction logic wrapping primitive parameters in custom object state boxes.
    // Triggers severe resource overhead from tracking transient reference instances instead of updating array elements in-place.
    public static int maxAscendingSumStream(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        // index 0: global max sum, index 1: rolling current sequence sum
        int[] resultState = IntStream.range(1, nums.length)
                .boxed()
                .reduce(
                        new int[]{nums[0], nums[0]},
                        (state, idx) -> {
                            if (nums[idx] > nums[idx - 1]) {
                                state[1] += nums[idx];
                            } else {
                                state[0] = Math.max(state[0], state[1]);
                                state[1] = nums[idx];
                            }
                            return state;
                        },
                        (s1, s2) -> s1
                );

        return Math.max(resultState[0], resultState[1]);
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Mixed Arrays) ---
        int[] test1 = {10, 20, 30, 5, 10, 50};
        int res1_1 = maxAscendingSumOptimal(test1);
        int res1_2 = maxAscendingSumTwoPointer(test1);
        int res1_3 = maxAscendingSumStream(test1);

        System.out.println("Test Case 1: [10, 20, 30, 5, 10, 50]");
        System.out.println("Approach 1 (Optimal Reset) Result: " + res1_1);
        System.out.println("Approach 2 (Two-Pointer Window)   Result: " + res1_2);
        System.out.println("Approach 3 (Stream API Pipeline)  Result: " + res1_3);
        System.out.println("Verification: " + (res1_1 == 65 && res1_2 == 65 && res1_3 == 65 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        int[] test2 = {10, 20, 30, 10, 50, 80};
        int res2_1 = maxAscendingSumOptimal(test2);
        int res2_2 = maxAscendingSumTwoPointer(test2);
        int res2_3 = maxAscendingSumStream(test2);

        System.out.println("Test Case 2: [10, 20, 30, 10, 50, 80]");
        System.out.println("Approach 1 (Optimal Reset) Result: " + res2_1);
        System.out.println("Approach 2 (Two-Pointer Window)   Result: " + res2_2);
        System.out.println("Approach 3 (Stream API Pipeline)  Result: " + res2_3);
        System.out.println("Verification: " + (res2_1 == 140 && res2_2 == 140 && res2_3 == 140 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (Strictly Decreasing Constraints) ---
        int[] test3 = {12, 11, 10, 9, 8};
        int res3_1 = maxAscendingSumOptimal(test3);
        int res3_2 = maxAscendingSumTwoPointer(test3);
        int res3_3 = maxAscendingSumStream(test3);

        System.out.println("Test Case 3: [12, 11, 10, 9, 8]");
        System.out.println("Approach 1 (Optimal Reset) Result: " + res3_1);
        System.out.println("Approach 2 (Two-Pointer Window)   Result: " + res3_2);
        System.out.println("Approach 3 (Stream API Pipeline)  Result: " + res3_3);
        System.out.println("Verification: " + (res3_1 == 12 && res3_2 == 12 && res3_3 == 12 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 106. Given the head of a singly linked list, group all the nodes with odd indices together

**Class:** `OddEvenLinkedList`
**Source:** [`OddEvenLinkedList.java`](OddEvenLinkedList.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Shared Definition for Singly-Linked List Node.

PROBLEM STATEMENT:
Given the head of a singly linked list, group all the nodes with odd indices together
followed by the nodes with even indices, and return the reordered list [00:00:22, 00:00:36].
The relative order inside both groups should remain as it was in the input [00:00:53].
Solve in O(1) extra space and O(n) time complexity [00:00:58].
<p>
EXAMPLES & EXPLANATION:
Example 1: head = [1, 2, 3, 4, 5, 6] [00:01:10]
- Odd-indexed nodes: Node 1 (1), Node 3 (3), Node 5 (5) [00:01:30]
- Even-indexed nodes: Node 2 (2), Node 4 (4), Node 6 (6) [00:01:35]
- Grouped result: 1 -> 3 -> 5 -> 2 -> 4 -> 6 [00:01:51]
<p>
Example 2: head = [2, 1, 3, 5, 6, 4, 7]
- Odd-indexed nodes: Node 1 (2), Node 3 (3), Node 5 (6), Node 7 (7)
- Even-indexed nodes: Node 2 (1), Node 4 (5), Node 6 (4)
- Grouped result: 2 -> 3 -> 6 -> 7 -> 1 -> 5 -> 4
<p>
Example 3: head = [2, 3, 4, 5, 6] (Simulated inside video explanation [00:16:51, 00:19:26])
- Initial pointers: oddHead = Node(2), evenHead = Node(3), evenStart = Node(3) [00:17:07, 00:17:14]
- Pass 1:
- oddHead.next = 2.next.next -> Node(4) [00:17:33]
- evenHead.next = 3.next.next -> Node(5) [00:17:46]
- oddHead moves to 4, evenHead moves to 5 [00:18:03]
- Pass 2:
- oddHead.next = 4.next.next -> Node(6) [00:18:25]
- evenHead.next = 5.next.next -> null [00:18:33]
- oddHead moves to 6, evenHead moves to null [00:18:52]
- Loop terminates because evenHead is null [00:18:52].
- Attach lists: oddHead.next (Node 6) = evenStart (Node 3) [00:18:57].
- Result: 2 -> 4 -> 6 -> 3 -> 5 [00:19:20].
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Interleaved Two-Pointer In-Place Rearrangement):
• Edge Cases:
- If `head == null || head.next == null || head.next.next == null`, list length <= 2 requires no changes [00:15:29, 00:15:50].
• Pointer Initialization:
- `oddHead = head` tracks current odd node [00:10:49].
- `evenHead = head.next` tracks current even node [00:10:55].
- `evenStart = evenHead` saves starting point of even list [00:11:18].
• Condition Boundaries:
- Traversal loop condition: `while (evenHead != null && evenHead.next != null)` [00:12:41, 00:14:06].
- Leapfrog linkage for odd nodes: `oddHead.next = oddHead.next.next` [00:11:36].
- Leapfrog linkage for even nodes: `evenHead.next = evenHead.next.next` [00:11:49].
• Operational Steps:
1. Check base edge cases (`head == null` or length <= 2) and return `head` [00:15:29].
2. Set pointers `oddHead = head`, `evenHead = head.next`, and save `evenStart = evenHead` [00:10:49, 00:11:18].
3. Loop while `evenHead != null && evenHead.next != null` [00:12:41, 00:14:06].
4. Link current `oddHead` to next odd node (`oddHead.next.next`) [00:11:36].
5. Link current `evenHead` to next even node (`evenHead.next.next`) [00:11:49].
6. Advance `oddHead = oddHead.next` and `evenHead = evenHead.next` [00:12:08, 00:12:17].
7. After loop ends, join end of odd sub-list to start of even sub-list: `oddHead.next = evenStart` [00:14:26].
8. Return original `head` [00:14:34].
• Time Complexity: O(n) - Single pass through all n nodes [00:00:58].
• Space Complexity: O(1) auxiliary space - Re-links existing pointers in-place without generating new nodes [00:00:58].
• LOGIC BEHIND THIS APPROACH:
Since `evenHead` always stays ahead of `oddHead`, checking `evenHead != null && evenHead.next != null` safely prevents `NullPointerException` errors on lists with either odd or even lengths [00:10:12, 00:14:06].
Leapfrogging pointers directly severs and reconstructs forward links in $O(1)$ space [00:06:55, 00:07:10].
<p>
---
VISUAL DRY RUN (APPROACH 1: Interleaved Two-Pointer - head = [1, 2, 3, 4, 5]):
Initial: oddHead = 1, evenHead = 2, evenStart = 2
Loop 1:
- oddHead.next = 1.next.next (3) -> 1 points to 3 [00:11:36]
- evenHead.next = 2.next.next (4) -> 2 points to 4 [00:11:49]
- oddHead = 3, evenHead = 4 [00:12:08]
Loop 2:
- oddHead.next = 3.next.next (5) -> 3 points to 5
- evenHead.next = 4.next.next (null) -> 4 points to null
- oddHead = 5, evenHead = null
Loop Ends (evenHead is null).
Attach: oddHead.next (5.next) = evenStart (2) -> 5 points to 2 [00:14:26].
Return head -> [1, 3, 5, 2, 4].
<p>
---
VISUAL DRY RUN (APPROACH 2: Array Buffer Strategy - head = [1, 2, 3, 4]):
Collect all nodes into ArrayList: [node1, node2, node3, node4]
Filter odd indices: [node1, node3]
Filter even indices: [node2, node4]
Re-link sequential nodes: node1 -> node3 -> node2 -> node4 -> null.
Return node1.

APPROACH 1: Interleaved Two-Pointer In-Place Rearrangement (Anchor Strategy)
Handle edge cases where list length is 0, 1, or 2 [00:15:29, 00:15:50]
Loop as long as even head and its next node exist [00:12:41, 00:14:06]
Re-link odd pointer to next odd node [00:11:36]
Re-link even pointer to next even node [00:11:49]
Advance both pointers forward [00:12:08, 00:12:17]
Attach head of even list to tail of odd list [00:14:26]
APPROACH 2: Auxiliary List Buffer Strategy (O(n) Space Comparison Strategy)
Extracts node references into an intermediate buffer list before reconstructing links.
Re-link odd nodes
Re-link even nodes
Connect tail of odd list to head of even list
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Even Length List [1,2,3,4,5,6]) ---
--- TEST CASE 2 (Odd Length List from Video Explanation [2,3,4,5,6]) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: Interleaved Two-Pointer - head = [1, 2, 3, 4, 5]):
Initial: oddHead = 1, evenHead = 2, evenStart = 2
Loop 1:
- oddHead.next = 1.next.next (3) -> 1 points to 3 [00:11:36]
- evenHead.next = 2.next.next (4) -> 2 points to 4 [00:11:49]
- oddHead = 3, evenHead = 4 [00:12:08]
Loop 2:
- oddHead.next = 3.next.next (5) -> 3 points to 5
- evenHead.next = 4.next.next (null) -> 4 points to null
- oddHead = 5, evenHead = null
Loop Ends (evenHead is null).
Attach: oddHead.next (5.next) = evenStart (2) -> 5 points to 2 [00:14:26].
Return head -> [1, 3, 5, 2, 4].
<p>
---
VISUAL DRY RUN (APPROACH 2: Array Buffer Strategy - head = [1, 2, 3, 4]):
Collect all nodes into ArrayList: [node1, node2, node3, node4]
Filter odd indices: [node1, node3]
Filter even indices: [node2, node4]
Re-link sequential nodes: node1 -> node3 -> node2 -> node4 -> null.
Return node1.

APPROACH 1: Interleaved Two-Pointer In-Place Rearrangement (Anchor Strategy)
Handle edge cases where list length is 0, 1, or 2 [00:15:29, 00:15:50]
Loop as long as even head and its next node exist [00:12:41, 00:14:06]
Re-link odd pointer to next odd node [00:11:36]
Re-link even pointer to next even node [00:11:49]
Advance both pointers forward [00:12:08, 00:12:17]
Attach head of even list to tail of odd list [00:14:26]
APPROACH 2: Auxiliary List Buffer Strategy (O(n) Space Comparison Strategy)
Extracts node references into an intermediate buffer list before reconstructing links.
Re-link odd nodes
Re-link even nodes
Connect tail of odd list to head of even list
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Even Length List [1,2,3,4,5,6]) ---
--- TEST CASE 2 (Odd Length List from Video Explanation [2,3,4,5,6]) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Solve in O(1) extra space and O(n) time complexity [00:00:58]. |
| • Time Complexity: O(n) - Single pass through all n nodes [00:00:58]. |
| • Space Complexity: O(1) auxiliary space - Re-links existing pointers in-place without generating new nodes [00:00:58]. |

### Exact solution code

<details>
<summary>Open `OddEvenLinkedList.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Shared Definition for Singly-Linked List Node.
 */


/**
 * PROBLEM STATEMENT:
 * Given the head of a singly linked list, group all the nodes with odd indices together
 * followed by the nodes with even indices, and return the reordered list [00:00:22, 00:00:36].
 * The relative order inside both groups should remain as it was in the input [00:00:53].
 * Solve in O(1) extra space and O(n) time complexity [00:00:58].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: head = [1, 2, 3, 4, 5, 6] [00:01:10]
 * - Odd-indexed nodes: Node 1 (1), Node 3 (3), Node 5 (5) [00:01:30]
 * - Even-indexed nodes: Node 2 (2), Node 4 (4), Node 6 (6) [00:01:35]
 * - Grouped result: 1 -> 3 -> 5 -> 2 -> 4 -> 6 [00:01:51]
 * <p>
 * Example 2: head = [2, 1, 3, 5, 6, 4, 7]
 * - Odd-indexed nodes: Node 1 (2), Node 3 (3), Node 5 (6), Node 7 (7)
 * - Even-indexed nodes: Node 2 (1), Node 4 (5), Node 6 (4)
 * - Grouped result: 2 -> 3 -> 6 -> 7 -> 1 -> 5 -> 4
 * <p>
 * Example 3: head = [2, 3, 4, 5, 6] (Simulated inside video explanation [00:16:51, 00:19:26])
 * - Initial pointers: oddHead = Node(2), evenHead = Node(3), evenStart = Node(3) [00:17:07, 00:17:14]
 * - Pass 1:
 * - oddHead.next = 2.next.next -> Node(4) [00:17:33]
 * - evenHead.next = 3.next.next -> Node(5) [00:17:46]
 * - oddHead moves to 4, evenHead moves to 5 [00:18:03]
 * - Pass 2:
 * - oddHead.next = 4.next.next -> Node(6) [00:18:25]
 * - evenHead.next = 5.next.next -> null [00:18:33]
 * - oddHead moves to 6, evenHead moves to null [00:18:52]
 * - Loop terminates because evenHead is null [00:18:52].
 * - Attach lists: oddHead.next (Node 6) = evenStart (Node 3) [00:18:57].
 * - Result: 2 -> 4 -> 6 -> 3 -> 5 [00:19:20].
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Interleaved Two-Pointer In-Place Rearrangement):
 * • Edge Cases:
 * - If `head == null || head.next == null || head.next.next == null`, list length <= 2 requires no changes [00:15:29, 00:15:50].
 * • Pointer Initialization:
 * - `oddHead = head` tracks current odd node [00:10:49].
 * - `evenHead = head.next` tracks current even node [00:10:55].
 * - `evenStart = evenHead` saves starting point of even list [00:11:18].
 * • Condition Boundaries:
 * - Traversal loop condition: `while (evenHead != null && evenHead.next != null)` [00:12:41, 00:14:06].
 * - Leapfrog linkage for odd nodes: `oddHead.next = oddHead.next.next` [00:11:36].
 * - Leapfrog linkage for even nodes: `evenHead.next = evenHead.next.next` [00:11:49].
 * • Operational Steps:
 * 1. Check base edge cases (`head == null` or length <= 2) and return `head` [00:15:29].
 * 2. Set pointers `oddHead = head`, `evenHead = head.next`, and save `evenStart = evenHead` [00:10:49, 00:11:18].
 * 3. Loop while `evenHead != null && evenHead.next != null` [00:12:41, 00:14:06].
 * 4. Link current `oddHead` to next odd node (`oddHead.next.next`) [00:11:36].
 * 5. Link current `evenHead` to next even node (`evenHead.next.next`) [00:11:49].
 * 6. Advance `oddHead = oddHead.next` and `evenHead = evenHead.next` [00:12:08, 00:12:17].
 * 7. After loop ends, join end of odd sub-list to start of even sub-list: `oddHead.next = evenStart` [00:14:26].
 * 8. Return original `head` [00:14:34].
 * • Time Complexity: O(n) - Single pass through all n nodes [00:00:58].
 * • Space Complexity: O(1) auxiliary space - Re-links existing pointers in-place without generating new nodes [00:00:58].
 * • LOGIC BEHIND THIS APPROACH:
 * Since `evenHead` always stays ahead of `oddHead`, checking `evenHead != null && evenHead.next != null` safely prevents `NullPointerException` errors on lists with either odd or even lengths [00:10:12, 00:14:06].
 * Leapfrogging pointers directly severs and reconstructs forward links in $O(1)$ space [00:06:55, 00:07:10].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: Interleaved Two-Pointer - head = [1, 2, 3, 4, 5]):
 * Initial: oddHead = 1, evenHead = 2, evenStart = 2
 * Loop 1:
 * - oddHead.next = 1.next.next (3) -> 1 points to 3 [00:11:36]
 * - evenHead.next = 2.next.next (4) -> 2 points to 4 [00:11:49]
 * - oddHead = 3, evenHead = 4 [00:12:08]
 * Loop 2:
 * - oddHead.next = 3.next.next (5) -> 3 points to 5
 * - evenHead.next = 4.next.next (null) -> 4 points to null
 * - oddHead = 5, evenHead = null
 * Loop Ends (evenHead is null).
 * Attach: oddHead.next (5.next) = evenStart (2) -> 5 points to 2 [00:14:26].
 * Return head -> [1, 3, 5, 2, 4].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Array Buffer Strategy - head = [1, 2, 3, 4]):
 * Collect all nodes into ArrayList: [node1, node2, node3, node4]
 * Filter odd indices: [node1, node3]
 * Filter even indices: [node2, node4]
 * Re-link sequential nodes: node1 -> node3 -> node2 -> node4 -> null.
 * Return node1.
 */
public class OddEvenLinkedList {

    // APPROACH 1: Interleaved Two-Pointer In-Place Rearrangement (Anchor Strategy)
    public static ListNode oddEvenListOptimal(ListNode head) {
        // Handle edge cases where list length is 0, 1, or 2 [00:15:29, 00:15:50]
        if (head == null || head.next == null || head.next.next == null) {
            return head;
        }

        ListNode oddHead = head;            // Pointer for odd list [00:10:49]
        ListNode evenHead = head.next;      // Pointer for even list [00:10:55]
        ListNode evenStart = evenHead;      // Anchor reference to join even sub-list later [00:11:18]

        // Loop as long as even head and its next node exist [00:12:41, 00:14:06]
        while (evenHead != null && evenHead.next != null) {
            // Re-link odd pointer to next odd node [00:11:36]
            oddHead.next = oddHead.next.next;

            // Re-link even pointer to next even node [00:11:49]
            evenHead.next = evenHead.next.next;

            // Advance both pointers forward [00:12:08, 00:12:17]
            oddHead = oddHead.next;
            evenHead = evenHead.next;
        }

        // Attach head of even list to tail of odd list [00:14:26]
        oddHead.next = evenStart;

        return head; // Return original head [00:14:34]
    }

    // APPROACH 2: Auxiliary List Buffer Strategy (O(n) Space Comparison Strategy)
    // Extracts node references into an intermediate buffer list before reconstructing links.
    public static ListNode oddEvenListBuffer(ListNode head) {
        if (head == null || head.next == null) return head;

        List<ListNode> oddNodes = new ArrayList<>();
        List<ListNode> evenNodes = new ArrayList<>();

        ListNode curr = head;
        int index = 1;

        while (curr != null) {
            if (index % 2 != 0) {
                oddNodes.add(curr);
            } else {
                evenNodes.add(curr);
            }
            curr = curr.next;
            index++;
        }

        // Re-link odd nodes
        for (int i = 0; i < oddNodes.size() - 1; i++) {
            oddNodes.get(i).next = oddNodes.get(i + 1);
        }

        // Re-link even nodes
        for (int i = 0; i < evenNodes.size() - 1; i++) {
            evenNodes.get(i).next = evenNodes.get(i + 1);
        }

        // Connect tail of odd list to head of even list
        if (!oddNodes.isEmpty()) {
            oddNodes.get(oddNodes.size() - 1).next = evenNodes.isEmpty() ? null : evenNodes.get(0);
        }
        if (!evenNodes.isEmpty()) {
            evenNodes.get(evenNodes.size() - 1).next = null;
        }

        return oddNodes.get(0);
    }

    // Helper method to build a linked list from an array
    private static ListNode buildList(int[] values) {
        if (values == null || values.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Helper method to convert linked list to standard List for assertions
    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.val);
            head = head.next;
        }
        return result;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Even Length List [1,2,3,4,5,6]) ---
        ListNode test1_1 = buildList(new int[]{1, 2, 3, 4, 5, 6});
        ListNode test1_2 = buildList(new int[]{1, 2, 3, 4, 5, 6});

        ListNode res1_1 = oddEvenListOptimal(test1_1);
        ListNode res1_2 = oddEvenListBuffer(test1_2);

        System.out.println("Test Case 1: [1, 2, 3, 4, 5, 6]");
        System.out.println("Approach 1 (Two-Pointer In-Place) Result: " + toList(res1_1));
        System.out.println("Approach 2 (Buffer Strategy)      Result: " + toList(res1_2));
        boolean check1 = toList(res1_1).equals(Arrays.asList(1, 3, 5, 2, 4, 6)) &&
                toList(res1_2).equals(Arrays.asList(1, 3, 5, 2, 4, 6));
        System.out.println("Verification: " + (check1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (Odd Length List from Video Explanation [2,3,4,5,6]) ---
        ListNode test2_1 = buildList(new int[]{2, 3, 4, 5, 6});
        ListNode test2_2 = buildList(new int[]{2, 3, 4, 5, 6});

        ListNode res2_1 = oddEvenListOptimal(test2_1);
        ListNode res2_2 = oddEvenListBuffer(test2_2);

        System.out.println("Test Case 2: [2, 3, 4, 5, 6]");
        System.out.println("Approach 1 (Two-Pointer In-Place) Result: " + toList(res2_1));
        System.out.println("Approach 2 (Buffer Strategy)      Result: " + toList(res2_2));
        boolean check2 = toList(res2_1).equals(Arrays.asList(2, 4, 6, 3, 5)) &&
                toList(res2_2).equals(Arrays.asList(2, 4, 6, 3, 5));
        System.out.println("Verification: " + (check2 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 107. Priority Queue Stable Summation

**Class:** `PriorityQueueStableSummation`
**Source:** [`PriorityQueueStableSummation.java`](PriorityQueueStableSummation.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
CLASS: PriorityQueueStableSummation
PURPOSE:
This class processes a dataset of values and priorities. It securely extracts
the top 'K' highest-priority elements to compute their total sum.
If two elements share identical priorities, it relies on a "stable sort"
mechanism ensuring the element that entered the dataset first is picked first.
<p>
APPROACH LOGIC
1. OBJECT WRAPPING:
We wrap each item's data (value, priority, and original index) into a
custom 'Element' class. Storing the index ('insertOrder') is crucial
because standard Java PriorityQueues do not guarantee stable sorting
for elements with identical keys.
<p>
2. CUSTOM COMPARATOR HIERARCHY (The Core Strategy):
We pass a custom lambda comparator to the PriorityQueue that operates
on a two-tier sorting system:
- Tier 1 (Primary): Max-Heap on 'priority'. We compare `b.priority`
against `a.priority`. Higher priorities gravitate to the top.
- Tier 2 (Tie-breaker): Min-Heap on 'insertOrder'. If priorities match,
we compare `a.insertOrder` against `b.insertOrder`. The element that
arrived earlier (smaller index) gravitates to the top.
<p>
3. PROCESSING & SUMMATION:
- Step 1: Push all elements into the queue. The heap auto-arranges them.
- Step 2: Extract (poll) elements up to 'numk' times.
- Safety Guard: The extraction loop condition checks `!pq.isEmpty()`
to prevent `NullPointerException` errors if 'numk' exceeds array size.
<p>
COMPLEXITY ANALYSIS
- Time Complexity: O(N log N) to insert all items into the priority queue,
and O(K log N) to poll K elements. Total Time: O((N + K) log N).
- Space Complexity: O(N) to store the elements inside the Priority Queue.

           n = 4 elements, k = 2
           Index 0: (10, 5)
           Index 1: (20, 10)  <- Same priority as index 2, but came first
           Index 2: (30, 10)
           Index 3: (40, 2)

           Expected Selection Order: Index 1 first, then Index 2.
           Expected Sum: 20 + 30 = 50

           n = 3 elements, k = 5
           Elements: (50, 1), (60, 3), (70, 2)

           Expected Selection Order: Safe extraction of all available items.
           Expected Sum: 60 + 70 + 50 = 180

Priority Queue with specific custom tie-breaking sorting logic
Tier 1: Max-Heap on Priority
Tier 2: Min-Heap on Insertion Order (Stable tie-breaking)
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "stable sort"

index :  0  1  2  3  4  5  6  7  8  9 10
value : s t a b l e _ s o r t
```

#### Actual state trace from the source

```text
Concrete priority-queue trace:

input (value, priority, insertion order):
  (10,5,0), (20,10,1), (30,10,2), (40,2,3), k=2
heap order: (20,10,1) -> (30,10,2) -> (10,5,0) -> (40,2,3)
poll 1: (20,10,1), running sum = 20
poll 2: (30,10,2), running sum = 50

Priority is descending; equal priorities use insertion order ascending. Return sum 50.
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(N log N) to insert all items into the priority queue, |
| and O(K log N) to poll K elements. Total Time: O((N + K) log N). |
| Space Complexity: O(N) to store the elements inside the Priority Queue. |

### Exact solution code

<details>
<summary>Open `PriorityQueueStableSummation.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.PriorityQueue;

/**
 * =========================================================================
 * CLASS: PriorityQueueStableSummation
 * =========================================================================
 * PURPOSE:
 * This class processes a dataset of values and priorities. It securely extracts
 * the top 'K' highest-priority elements to compute their total sum.
 * If two elements share identical priorities, it relies on a "stable sort"
 * mechanism ensuring the element that entered the dataset first is picked first.
 * <p>
 * =========================================================================
 * APPROACH LOGIC
 * =========================================================================
 * 1. OBJECT WRAPPING:
 * We wrap each item's data (value, priority, and original index) into a
 * custom 'Element' class. Storing the index ('insertOrder') is crucial
 * because standard Java PriorityQueues do not guarantee stable sorting
 * for elements with identical keys.
 * <p>
 * 2. CUSTOM COMPARATOR HIERARCHY (The Core Strategy):
 * We pass a custom lambda comparator to the PriorityQueue that operates
 * on a two-tier sorting system:
 * - Tier 1 (Primary): Max-Heap on 'priority'. We compare `b.priority`
 * against `a.priority`. Higher priorities gravitate to the top.
 * - Tier 2 (Tie-breaker): Min-Heap on 'insertOrder'. If priorities match,
 * we compare `a.insertOrder` against `b.insertOrder`. The element that
 * arrived earlier (smaller index) gravitates to the top.
 * <p>
 * 3. PROCESSING & SUMMATION:
 * - Step 1: Push all elements into the queue. The heap auto-arranges them.
 * - Step 2: Extract (poll) elements up to 'numk' times.
 * - Safety Guard: The extraction loop condition checks `!pq.isEmpty()`
 * to prevent `NullPointerException` errors if 'numk' exceeds array size.
 * <p>
 * =========================================================================
 * COMPLEXITY ANALYSIS
 * =========================================================================
 * - Time Complexity: O(N log N) to insert all items into the priority queue,
 * and O(K log N) to poll K elements. Total Time: O((N + K) log N).
 * - Space Complexity: O(N) to store the elements inside the Priority Queue.
 * =========================================================================
 */
public class PriorityQueueStableSummation {

    static class Element {
        int value;
        int priority;
        int insertOrder;

        public Element(int value, int priority, int insertOrder) {
            this.value = value;
            this.priority = priority;
            this.insertOrder = insertOrder;
        }

        @Override
        public String toString() {
            return String.format("[Val: %d, Priority: %d, Order: %d]", value, priority, insertOrder);
        }
    }

    public static void processData(int n, int numk, int[] x, int[] y) {
        // Priority Queue with specific custom tie-breaking sorting logic
        PriorityQueue<Element> pq = new PriorityQueue<>((a, b) -> {
            // Tier 1: Max-Heap on Priority
            if (b.priority != a.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            // Tier 2: Min-Heap on Insertion Order (Stable tie-breaking)
            return Integer.compare(a.insertOrder, b.insertOrder);
        });

        System.out.println("--- DRY RUN START ---");
        System.out.println("Step 1: Populating Priority Queue");
        for (int i = 0; i < n; i++) {
            Element el = new Element(x[i], y[i], i);
            pq.add(el);
            System.out.println("  -> Inserted: " + el);
        }

        System.out.println("\nStep 2: Polling up to " + numk + " elements from Queue");
        long sum = 0;

        for (int i = 0; i < numk && !pq.isEmpty(); i++) {
            Element pulled = pq.poll();
            sum += pulled.value;
            System.out.println("  -> Polled element " + (i + 1) + ": " + pulled + " | Running Sum: " + sum);
        }

        System.out.println("\nFinal Sum Result: " + sum);
        System.out.println("--- DRY RUN END ---\n");
    }

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("TEST CASE 1: Standard sorting & tie-breaking");
        System.out.println("=================================================");
        /*
           n = 4 elements, k = 2
           Index 0: (10, 5)
           Index 1: (20, 10)  <- Same priority as index 2, but came first
           Index 2: (30, 10)
           Index 3: (40, 2)

           Expected Selection Order: Index 1 first, then Index 2.
           Expected Sum: 20 + 30 = 50
        */
        int n1 = 4;
        int k1 = 2;
        int[] x1 = {10, 20, 30, 40};
        int[] y1 = {5, 10, 10, 2};
        processData(n1, k1, x1, y1);

        System.out.println("=================================================");
        System.out.println("TEST CASE 2: K is greater than array size (K > N)");
        System.out.println("=================================================");
        /*
           n = 3 elements, k = 5
           Elements: (50, 1), (60, 3), (70, 2)

           Expected Selection Order: Safe extraction of all available items.
           Expected Sum: 60 + 70 + 50 = 180
        */
        int n2 = 3;
        int k2 = 5;
        int[] x2 = {50, 60, 70};
        int[] y2 = {1, 3, 2};
        processData(n2, k2, x2, y2);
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

## 108. Given the head of a linked list and an integer val, remove all the nodes

**Class:** `RemoveLinkedListElements`
**Source:** [`RemoveLinkedListElements.java`](RemoveLinkedListElements.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Shared Definition for Singly-Linked List Node.

PROBLEM STATEMENT:
Given the head of a linked list and an integer val, remove all the nodes
of the linked list that have Node.val == val, and return the new head [00:00:22, 00:00:30].
<p>
EXAMPLES & EXPLANATION:
Example 1: head = [1, 2, 6, 3, 4, 5, 6], val = 6 [00:00:36]
- Prepend dummy node: dummy(-1) -> 1 -> 2 -> 6 -> 3 -> 4 -> 5 -> 6
- Process node 6 at index 2: bypass -> 2 points to 3 [00:01:14].
- Process trailing node 6: bypass -> 5 points to null [00:01:19].
- Result: [1, 2, 3, 4, 5] [00:01:00].
<p>
Example 2: head = [6, 3, 6, 6, 5], val = 6 (Simulated inside video explanation [00:04:29, 00:06:40])
- Prepend dummy: dummy(-1) -> 6 -> 3 -> 6 -> 6 -> 5
- current at dummy(-1): current.next.val == 6 -> bypass head -> dummy points to 3 [00:05:11].
- current stays at dummy(-1): current.next.val (3) != 6 -> move current to 3 [00:05:36].
- current at 3: current.next.val (6) == 6 -> bypass -> 3 points to second 6 [00:05:48].
- current STAYS at 3: current.next.val (second 6) == 6 -> bypass again -> 3 points to 5 [00:06:10].
- Result: [3, 5].
<p>
Example 3: head = [7, 7, 7, 7], val = 7
- All nodes bypassed from dummy -> return dummy.next (null).
- Result: []
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Dummy Sentinel Node Strategy):
• Edge Cases:
- Base condition: `if (head == null) return null` [00:06:59].
• Pointer Initialization:
- `dummy = new ListNode(-1)` [00:07:11].
- Link dummy to head: `dummy.next = head` [00:07:34].
- Traversal pointer: `current = dummy` [00:07:48].
• Condition Boundaries:
- Main traversal loop: `while (current.next != null)` [00:06:47, 00:07:59].
- Match check: `if (current.next.val == val)` -> bypass `current.next = current.next.next` [00:08:10, 00:08:28].
- Non-match case: `else` -> advance `current = current.next` [00:08:36].
• Operational Steps:
1. Check if `head == null` [00:06:59].
2. Instantiate dummy sentinel node (-1) and link `dummy.next = head` [00:07:11, 00:07:34].
3. Set `current = dummy` [00:07:48].
4. While `current.next != null` [00:07:59]:
- If `current.next.val == val`, skip node by linking `current.next = current.next.next` [00:08:28].
- Otherwise, advance `current = current.next` [00:08:36].
5. Return `dummy.next` as new head [00:08:51].
• Time Complexity: O(N) - Single pass through all N list nodes.
• Space Complexity: O(1) auxiliary space - Modifies node references in-place using a single dummy node.
• LOGIC BEHIND THIS APPROACH:
Inspecting `current.next` allows deleting head nodes without conditional logic [00:04:51].
Refraining from advancing `current` on node removal handles consecutive target values safely [00:02:59, 00:06:10].
<p>
---
VISUAL DRY RUN (APPROACH 1: Dummy Sentinel - head = [3, 4, 3], val = 3):
Initial: dummy(-1) -> 3 -> 4 -> 3, current = dummy(-1) [00:09:44]
<p>
Pass 1 (current = dummy(-1)):
- current.next.val (3) == val (3) -> bypass! dummy.next = Node(4) [00:10:04].
- current STAYS at dummy(-1).
<p>
Pass 2 (current = dummy(-1)):
- current.next.val (4) != val (3) -> current moves to Node(4) [00:10:20].
<p>
Pass 3 (current = Node(4)):
- current.next.val (3) == val (3) -> bypass! Node(4).next = null [00:10:34].
- current STAYS at Node(4).
<p>
Pass 4: current.next is null -> Loop terminates [00:10:51].
Return dummy.next -> Node(4) [00:10:56].
<p>
---
VISUAL DRY RUN (APPROACH 2: Recursive Sub-problem Elimination Strategy):
head = [3, 4, 3], val = 3
Frame 1: head = 3. Recurse on [4, 3] -> returns [4]
Frame 2: head = 4. Recurse on [3] -> returns null
Frame 3: head = 3. Recurse on null -> returns null. head(3) == 3 -> returns null.
Unwind Frame 2: head(4) != 3 -> 4.next = null -> returns [4].
Unwind Frame 1: head(3) == 3 -> returns 3.next ([4]).
Result: [4].

APPROACH 1: Dummy Sentinel Node Strategy (Anchor Strategy - O(1) Space)
Base case: empty list [00:06:59]
Create dummy sentinel node to handle head removals seamlessly [00:07:11]
Iterate until there are no further nodes to inspect [00:07:59]
Target value match detected on successor node [00:08:10]
Bypass target node by re-linking next pointer [00:08:28]
Note: current pointer does NOT advance here to inspect consecutive matches [00:02:59]
Unique node: advance current pointer forward [00:08:36]
APPROACH 2: Pure Recursive Sub-problem Elimination Strategy
Solves node removal recursively by processing the suffix sub-list first
and dropping the current head node if its value matches `val`.
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Removal [1,2,6,3,4,5,6], val=6) ---
--- TEST CASE 2 (Consecutive & Head Removal [6, 3, 6, 6, 5], val=6) ---
--- TEST CASE 3 (All Elements Match [7, 7, 7, 7], val=7) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: Dummy Sentinel - head = [3, 4, 3], val = 3):
Initial: dummy(-1) -> 3 -> 4 -> 3, current = dummy(-1) [00:09:44]
<p>
Pass 1 (current = dummy(-1)):
- current.next.val (3) == val (3) -> bypass! dummy.next = Node(4) [00:10:04].
- current STAYS at dummy(-1).
<p>
Pass 2 (current = dummy(-1)):
- current.next.val (4) != val (3) -> current moves to Node(4) [00:10:20].
<p>
Pass 3 (current = Node(4)):
- current.next.val (3) == val (3) -> bypass! Node(4).next = null [00:10:34].
- current STAYS at Node(4).
<p>
Pass 4: current.next is null -> Loop terminates [00:10:51].
Return dummy.next -> Node(4) [00:10:56].
<p>
---
VISUAL DRY RUN (APPROACH 2: Recursive Sub-problem Elimination Strategy):
head = [3, 4, 3], val = 3
Frame 1: head = 3. Recurse on [4, 3] -> returns [4]
Frame 2: head = 4. Recurse on [3] -> returns null
Frame 3: head = 3. Recurse on null -> returns null. head(3) == 3 -> returns null.
Unwind Frame 2: head(4) != 3 -> 4.next = null -> returns [4].
Unwind Frame 1: head(3) == 3 -> returns 3.next ([4]).
Result: [4].

APPROACH 1: Dummy Sentinel Node Strategy (Anchor Strategy - O(1) Space)
Base case: empty list [00:06:59]
Create dummy sentinel node to handle head removals seamlessly [00:07:11]
Iterate until there are no further nodes to inspect [00:07:59]
Target value match detected on successor node [00:08:10]
Bypass target node by re-linking next pointer [00:08:28]
Note: current pointer does NOT advance here to inspect consecutive matches [00:02:59]
Unique node: advance current pointer forward [00:08:36]
APPROACH 2: Pure Recursive Sub-problem Elimination Strategy
Solves node removal recursively by processing the suffix sub-list first
and dropping the current head node if its value matches `val`.
Helper method to build a linked list from an array
Helper method to convert linked list to standard List for assertions
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Removal [1,2,6,3,4,5,6], val=6) ---
--- TEST CASE 2 (Consecutive & Head Removal [6, 3, 6, 6, 5], val=6) ---
--- TEST CASE 3 (All Elements Match [7, 7, 7, 7], val=7) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(N) - Single pass through all N list nodes. |
| • Space Complexity: O(1) auxiliary space - Modifies node references in-place using a single dummy node. |

### Exact solution code

<details>
<summary>Open `RemoveLinkedListElements.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Shared Definition for Singly-Linked List Node.
 */


/**
 * PROBLEM STATEMENT:
 * Given the head of a linked list and an integer val, remove all the nodes
 * of the linked list that have Node.val == val, and return the new head [00:00:22, 00:00:30].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: head = [1, 2, 6, 3, 4, 5, 6], val = 6 [00:00:36]
 * - Prepend dummy node: dummy(-1) -> 1 -> 2 -> 6 -> 3 -> 4 -> 5 -> 6
 * - Process node 6 at index 2: bypass -> 2 points to 3 [00:01:14].
 * - Process trailing node 6: bypass -> 5 points to null [00:01:19].
 * - Result: [1, 2, 3, 4, 5] [00:01:00].
 * <p>
 * Example 2: head = [6, 3, 6, 6, 5], val = 6 (Simulated inside video explanation [00:04:29, 00:06:40])
 * - Prepend dummy: dummy(-1) -> 6 -> 3 -> 6 -> 6 -> 5
 * - current at dummy(-1): current.next.val == 6 -> bypass head -> dummy points to 3 [00:05:11].
 * - current stays at dummy(-1): current.next.val (3) != 6 -> move current to 3 [00:05:36].
 * - current at 3: current.next.val (6) == 6 -> bypass -> 3 points to second 6 [00:05:48].
 * - current STAYS at 3: current.next.val (second 6) == 6 -> bypass again -> 3 points to 5 [00:06:10].
 * - Result: [3, 5].
 * <p>
 * Example 3: head = [7, 7, 7, 7], val = 7
 * - All nodes bypassed from dummy -> return dummy.next (null).
 * - Result: []
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Dummy Sentinel Node Strategy):
 * • Edge Cases:
 * - Base condition: `if (head == null) return null` [00:06:59].
 * • Pointer Initialization:
 * - `dummy = new ListNode(-1)` [00:07:11].
 * - Link dummy to head: `dummy.next = head` [00:07:34].
 * - Traversal pointer: `current = dummy` [00:07:48].
 * • Condition Boundaries:
 * - Main traversal loop: `while (current.next != null)` [00:06:47, 00:07:59].
 * - Match check: `if (current.next.val == val)` -> bypass `current.next = current.next.next` [00:08:10, 00:08:28].
 * - Non-match case: `else` -> advance `current = current.next` [00:08:36].
 * • Operational Steps:
 * 1. Check if `head == null` [00:06:59].
 * 2. Instantiate dummy sentinel node (-1) and link `dummy.next = head` [00:07:11, 00:07:34].
 * 3. Set `current = dummy` [00:07:48].
 * 4. While `current.next != null` [00:07:59]:
 * - If `current.next.val == val`, skip node by linking `current.next = current.next.next` [00:08:28].
 * - Otherwise, advance `current = current.next` [00:08:36].
 * 5. Return `dummy.next` as new head [00:08:51].
 * • Time Complexity: O(N) - Single pass through all N list nodes.
 * • Space Complexity: O(1) auxiliary space - Modifies node references in-place using a single dummy node.
 * • LOGIC BEHIND THIS APPROACH:
 * Inspecting `current.next` allows deleting head nodes without conditional logic [00:04:51].
 * Refraining from advancing `current` on node removal handles consecutive target values safely [00:02:59, 00:06:10].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: Dummy Sentinel - head = [3, 4, 3], val = 3):
 * Initial: dummy(-1) -> 3 -> 4 -> 3, current = dummy(-1) [00:09:44]
 * <p>
 * Pass 1 (current = dummy(-1)):
 * - current.next.val (3) == val (3) -> bypass! dummy.next = Node(4) [00:10:04].
 * - current STAYS at dummy(-1).
 * <p>
 * Pass 2 (current = dummy(-1)):
 * - current.next.val (4) != val (3) -> current moves to Node(4) [00:10:20].
 * <p>
 * Pass 3 (current = Node(4)):
 * - current.next.val (3) == val (3) -> bypass! Node(4).next = null [00:10:34].
 * - current STAYS at Node(4).
 * <p>
 * Pass 4: current.next is null -> Loop terminates [00:10:51].
 * Return dummy.next -> Node(4) [00:10:56].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Recursive Sub-problem Elimination Strategy):
 * head = [3, 4, 3], val = 3
 * Frame 1: head = 3. Recurse on [4, 3] -> returns [4]
 * Frame 2: head = 4. Recurse on [3] -> returns null
 * Frame 3: head = 3. Recurse on null -> returns null. head(3) == 3 -> returns null.
 * Unwind Frame 2: head(4) != 3 -> 4.next = null -> returns [4].
 * Unwind Frame 1: head(3) == 3 -> returns 3.next ([4]).
 * Result: [4].
 */
public class RemoveLinkedListElements {

    // APPROACH 1: Dummy Sentinel Node Strategy (Anchor Strategy - O(1) Space)
    public static ListNode removeElementsOptimal(ListNode head, int val) {
        // Base case: empty list [00:06:59]
        if (head == null) {
            return null;
        }

        // Create dummy sentinel node to handle head removals seamlessly [00:07:11]
        ListNode dummy = new ListNode(-1);
        dummy.next = head; // Attach dummy to original head [00:07:34]

        ListNode current = dummy; // Iteration pointer starting at dummy [00:07:48]

        // Iterate until there are no further nodes to inspect [00:07:59]
        while (current.next != null) {
            // Target value match detected on successor node [00:08:10]
            if (current.next.val == val) {
                // Bypass target node by re-linking next pointer [00:08:28]
                current.next = current.next.next;
                // Note: current pointer does NOT advance here to inspect consecutive matches [00:02:59]
            } else {
                // Unique node: advance current pointer forward [00:08:36]
                current = current.next;
            }
        }

        return dummy.next; // Return head skipping sentinel node [00:08:51]
    }

    // APPROACH 2: Pure Recursive Sub-problem Elimination Strategy
    // Solves node removal recursively by processing the suffix sub-list first
    // and dropping the current head node if its value matches `val`.
    public static ListNode removeElementsRecursive(ListNode head, int val) {
        if (head == null) return null;

        head.next = removeElementsRecursive(head.next, val);

        return (head.val == val) ? head.next : head;
    }

    // Helper method to build a linked list from an array
    private static ListNode buildList(int[] values) {
        if (values == null || values.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Helper method to convert linked list to standard List for assertions
    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.val);
            head = head.next;
        }
        return result;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Removal [1,2,6,3,4,5,6], val=6) ---
        ListNode test1_1 = buildList(new int[]{1, 2, 6, 3, 4, 5, 6});
        ListNode test1_2 = buildList(new int[]{1, 2, 6, 3, 4, 5, 6});

        ListNode res1_1 = removeElementsOptimal(test1_1, 6);
        ListNode res1_2 = removeElementsRecursive(test1_2, 6);

        System.out.println("Test Case 1: [1, 2, 6, 3, 4, 5, 6], val = 6");
        System.out.println("Approach 1 (Dummy Sentinel) Result: " + toList(res1_1));
        System.out.println("Approach 2 (Recursive)      Result: " + toList(res1_2));
        boolean check1 = toList(res1_1).equals(Arrays.asList(1, 2, 3, 4, 5)) &&
                toList(res1_2).equals(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("Verification: " + (check1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (Consecutive & Head Removal [6, 3, 6, 6, 5], val=6) ---
        ListNode test2_1 = buildList(new int[]{6, 3, 6, 6, 5});
        ListNode test2_2 = buildList(new int[]{6, 3, 6, 6, 5});

        ListNode res2_1 = removeElementsOptimal(test2_1, 6);
        ListNode res2_2 = removeElementsRecursive(test2_2, 6);

        System.out.println("Test Case 2: [6, 3, 6, 6, 5], val = 6");
        System.out.println("Approach 1 (Dummy Sentinel) Result: " + toList(res2_1));
        System.out.println("Approach 2 (Recursive)      Result: " + toList(res2_2));
        boolean check2 = toList(res2_1).equals(Arrays.asList(3, 5)) &&
                toList(res2_2).equals(Arrays.asList(3, 5));
        System.out.println("Verification: " + (check2 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (All Elements Match [7, 7, 7, 7], val=7) ---
        ListNode test3_1 = buildList(new int[]{7, 7, 7, 7});
        ListNode test3_2 = buildList(new int[]{7, 7, 7, 7});

        ListNode res3_1 = removeElementsOptimal(test3_1, 7);
        ListNode res3_2 = removeElementsRecursive(test3_2, 7);

        System.out.println("Test Case 3: [7, 7, 7, 7], val = 7");
        System.out.println("Approach 1 (Dummy Sentinel) Result: " + toList(res3_1));
        System.out.println("Approach 2 (Recursive)      Result: " + toList(res3_2));
        boolean check3 = toList(res3_1).isEmpty() && toList(res3_2).isEmpty();
        System.out.println("Verification: " + (check3 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 109. Given an array of characters 'chars', compress it using the following algorithm

**Class:** `StringCompression`
**Source:** [`StringCompression.java`](StringCompression.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an array of characters 'chars', compress it using the following algorithm:
Begin with an empty string s. For each group of consecutive repeating characters in chars:
- If the group's length is 1, append the character to s [00:01:45].
- Otherwise, append the character followed by the group's length [00:00:44].
The compressed string s should not be returned separately, but instead, be stored in the input character array chars [00:01:00].
Note that group lengths that are 10 or longer will be split into multiple characters in chars [00:02:14].
You must write an algorithm that uses only constant extra space [00:02:26].
Return the new length of the array [00:01:19].
<p>
EXAMPLES & EXPLANATION:
Example 1: chars = ["a","a","b","b","c","c","c"] [00:00:30]
- Compressed groups: "a" appears 2 times -> "a2", "b" appears 2 times -> "b2", "c" appears 3 times -> "c3" [00:00:44].
- In-place update: chars becomes ["a","2","b","2","c","3", ...] [00:01:00].
- Return length: 6 [00:01:19].
<p>
Example 2: chars = ["a","b","b","b","c","d","d"] (Simulated inside the video explanation [00:11:13])
- Process:
- 'a' count = 1 -> Append "a" (no number appended for count 1) [00:01:45, 00:13:29].
- 'b' count = 3 -> Append "b3" [00:01:58, 00:13:30].
- 'c' count = 1 -> Append "c" [00:13:31].
- 'd' count = 2 -> Append "d2" [00:13:32].
- Overwrite original array with "ab3cd2" and return new length = 6 [00:14:15, 00:14:22].
- Result: 6
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - StringBuilder Grouping & In-Place Array Overwrite):
• Index Initialization: Pointer 'i' starts at index 1 and scans up to chars.length - 1 [00:07:57].
• Condition Boundaries:
- If `chars[i] != chars[i - 1]`, a character transition occurs [00:08:08].
- If `count > 1`, append count to string buffer before resetting `count = 1` [00:08:29, 00:09:00].
• Operational Steps:
1. Initialize `count = 1` and a `StringBuilder` buffer populated with `chars[0]` [00:07:15, 00:07:39].
2. Iterate from index 1 to the end of array [00:07:57].
3. If character matches previous, increment `count++` [00:08:23].
4. If character changes, append current `count` (if > 1), append new character, reset `count = 1` [00:08:34, 00:09:00].
5. After loop ends, handle remaining count for trailing group [00:09:12].
6. Write back buffered characters to original `chars` array and return buffer length [00:09:30, 00:10:08].
• Time Complexity: O(n) - Single pass to build compressed representation, O(k) write-back pass.
• Space Complexity: O(n) auxiliary space for StringBuilder buffer [00:07:22].
• LOGIC BEHIND THIS APPROACH:
To group consecutive matching characters, we compare adjacent elements [00:03:43].
Tracking run-length count allows appending exact repetition metrics [00:04:23].
Using a intermediate string buffer ensures clean handling of multi-digit count representations (e.g. 12 -> '1', '2')
before writing results back to the source array [00:02:14, 00:08:43].
<p>
---
VISUAL DRY RUN (APPROACH 1: StringBuilder Grouping - chars = ['a','a','b','b','b','c','d','d']):
Initial: SB = "a", count = 1 [00:11:25]
i=1 ('a'): chars[1] == chars[0] ('a'=='a') -> count = 2 [00:11:48]
i=2 ('b'): chars[2] != chars[1] ('b'!='a') -> count (2) > 1 -> SB.append(2) -> "a2" [00:12:04]
SB.append('b') -> "a2b", count reset to 1 [00:12:09]
i=3 ('b'): chars[3] == chars[2] ('b'=='b') -> count = 2 [00:12:21]
i=4 ('b'): chars[4] == chars[3] ('b'=='b') -> count = 3 [00:12:29]
i=5 ('c'): chars[5] != chars[4] ('c'!='b') -> count (3) > 1 -> SB.append(3) -> "a2b3" [00:12:35]
SB.append('c') -> "a2b3c", count reset to 1 [00:12:40]
i=6 ('d'): chars[6] != chars[5] ('d'!='c') -> count (1) !> 1 -> skip count [00:12:54]
SB.append('d') -> "a2b3cd", count reset to 1 [00:13:03]
i=7 ('d'): chars[7] == chars[6] ('d'=='d') -> count = 2 [00:13:15]
Post-Loop: count (2) > 1 -> SB.append(2) -> "a2b3cd2" [00:13:24]
Overwrite chars array with "a2b3cd2" -> ['a','2','b','3','c','d','2',...] [00:14:15]
Return SB.length() = 7 [00:14:22].
<p>
---
VISUAL DRY RUN (APPROACH 2: Two-Pointer Strict In-Place - chars = ['a','a','b','b','c','c','c']):
Pointers: write = 0, read = 0
Run 1 ('a'): anchor = 0. Advance read until chars[read] != 'a' -> read = 2.
chars[write++] = 'a' (write = 1).
len = 2 - 0 = 2. Append '2' -> chars[write++] = '2' (write = 2).
Run 2 ('b'): anchor = 2. Advance read until chars[read] != 'b' -> read = 4.
chars[write++] = 'b' (write = 3).
len = 4 - 2 = 2. Append '2' -> chars[write++] = '2' (write = 4).
Run 3 ('c'): anchor = 4. Advance read until chars[read] != 'c' -> read = 7.
chars[write++] = 'c' (write = 5).
len = 7 - 4 = 3. Append '3' -> chars[write++] = '3' (write = 6).
Output = write pointer = 6.
<p>
---
VISUAL DRY RUN (APPROACH 3: Stream Grouping Pipeline - chars = ['a','a','b','b','c','c','c']):
Step 1: IntStream.range over indices to group matching contiguous blocks.
Step 2: Form runs: [("a", 2), ("b", 2), ("c", 3)]
Step 3: Map to compressed string: "a2b3c3"
Step 4: Write to array and return length = 6.

APPROACH 1: StringBuilder Grouping & In-Place Array Overwrite (Anchor Strategy)
Single pass scanning for adjacent character transitions [00:07:57]
Process trailing group count after loop completes [00:09:12]
Write compressed buffer back to original array [00:09:30, 00:09:55]
APPROACH 2: Strict O(1) Memory Two-Pointer In-Place Strategy
Uses read and write pointers to achieve true O(1) auxiliary space without intermediate String representations.
Find end of current character group
Write character to array
Write count digits if count > 1
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Simulating contiguous character group reduction using functional streams
involves heavy object creation, but offers a declarative processing model.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Grouping) ---
--- TEST CASE 2 (From Video Board Explanation) ---
--- TEST CASE 3 (Single Character Groups) ---
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "a2b3c3"

index : 0 1 2 3 4 5
value : a 2 b 3 c 3
```

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: StringBuilder Grouping - chars = ['a','a','b','b','b','c','d','d']):
Initial: SB = "a", count = 1 [00:11:25]
i=1 ('a'): chars[1] == chars[0] ('a'=='a') -> count = 2 [00:11:48]
i=2 ('b'): chars[2] != chars[1] ('b'!='a') -> count (2) > 1 -> SB.append(2) -> "a2" [00:12:04]
SB.append('b') -> "a2b", count reset to 1 [00:12:09]
i=3 ('b'): chars[3] == chars[2] ('b'=='b') -> count = 2 [00:12:21]
i=4 ('b'): chars[4] == chars[3] ('b'=='b') -> count = 3 [00:12:29]
i=5 ('c'): chars[5] != chars[4] ('c'!='b') -> count (3) > 1 -> SB.append(3) -> "a2b3" [00:12:35]
SB.append('c') -> "a2b3c", count reset to 1 [00:12:40]
i=6 ('d'): chars[6] != chars[5] ('d'!='c') -> count (1) !> 1 -> skip count [00:12:54]
SB.append('d') -> "a2b3cd", count reset to 1 [00:13:03]
i=7 ('d'): chars[7] == chars[6] ('d'=='d') -> count = 2 [00:13:15]
Post-Loop: count (2) > 1 -> SB.append(2) -> "a2b3cd2" [00:13:24]
Overwrite chars array with "a2b3cd2" -> ['a','2','b','3','c','d','2',...] [00:14:15]
Return SB.length() = 7 [00:14:22].
<p>
---
VISUAL DRY RUN (APPROACH 2: Two-Pointer Strict In-Place - chars = ['a','a','b','b','c','c','c']):
Pointers: write = 0, read = 0
Run 1 ('a'): anchor = 0. Advance read until chars[read] != 'a' -> read = 2.
chars[write++] = 'a' (write = 1).
len = 2 - 0 = 2. Append '2' -> chars[write++] = '2' (write = 2).
Run 2 ('b'): anchor = 2. Advance read until chars[read] != 'b' -> read = 4.
chars[write++] = 'b' (write = 3).
len = 4 - 2 = 2. Append '2' -> chars[write++] = '2' (write = 4).
Run 3 ('c'): anchor = 4. Advance read until chars[read] != 'c' -> read = 7.
chars[write++] = 'c' (write = 5).
len = 7 - 4 = 3. Append '3' -> chars[write++] = '3' (write = 6).
Output = write pointer = 6.
<p>
---
VISUAL DRY RUN (APPROACH 3: Stream Grouping Pipeline - chars = ['a','a','b','b','c','c','c']):
Step 1: IntStream.range over indices to group matching contiguous blocks.
Step 2: Form runs: [("a", 2), ("b", 2), ("c", 3)]
Step 3: Map to compressed string: "a2b3c3"
Step 4: Write to array and return length = 6.

APPROACH 1: StringBuilder Grouping & In-Place Array Overwrite (Anchor Strategy)
Single pass scanning for adjacent character transitions [00:07:57]
Process trailing group count after loop completes [00:09:12]
Write compressed buffer back to original array [00:09:30, 00:09:55]
APPROACH 2: Strict O(1) Memory Two-Pointer In-Place Strategy
Uses read and write pointers to achieve true O(1) auxiliary space without intermediate String representations.
Find end of current character group
Write character to array
Write count digits if count > 1
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Simulating contiguous character group reduction using functional streams
involves heavy object creation, but offers a declarative processing model.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Standard Grouping) ---
--- TEST CASE 2 (From Video Board Explanation) ---
--- TEST CASE 3 (Single Character Groups) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Single pass to build compressed representation, O(k) write-back pass. |
| • Space Complexity: O(n) auxiliary space for StringBuilder buffer [00:07:22]. |

### Exact solution code

<details>
<summary>Open `StringCompression.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * PROBLEM STATEMENT:
 * Given an array of characters 'chars', compress it using the following algorithm:
 * Begin with an empty string s. For each group of consecutive repeating characters in chars:
 * - If the group's length is 1, append the character to s [00:01:45].
 * - Otherwise, append the character followed by the group's length [00:00:44].
 * The compressed string s should not be returned separately, but instead, be stored in the input character array chars [00:01:00].
 * Note that group lengths that are 10 or longer will be split into multiple characters in chars [00:02:14].
 * You must write an algorithm that uses only constant extra space [00:02:26].
 * Return the new length of the array [00:01:19].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: chars = ["a","a","b","b","c","c","c"] [00:00:30]
 * - Compressed groups: "a" appears 2 times -> "a2", "b" appears 2 times -> "b2", "c" appears 3 times -> "c3" [00:00:44].
 * - In-place update: chars becomes ["a","2","b","2","c","3", ...] [00:01:00].
 * - Return length: 6 [00:01:19].
 * <p>
 * Example 2: chars = ["a","b","b","b","c","d","d"] (Simulated inside the video explanation [00:11:13])
 * - Process:
 * - 'a' count = 1 -> Append "a" (no number appended for count 1) [00:01:45, 00:13:29].
 * - 'b' count = 3 -> Append "b3" [00:01:58, 00:13:30].
 * - 'c' count = 1 -> Append "c" [00:13:31].
 * - 'd' count = 2 -> Append "d2" [00:13:32].
 * - Overwrite original array with "ab3cd2" and return new length = 6 [00:14:15, 00:14:22].
 * - Result: 6
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - StringBuilder Grouping & In-Place Array Overwrite):
 * • Index Initialization: Pointer 'i' starts at index 1 and scans up to chars.length - 1 [00:07:57].
 * • Condition Boundaries:
 * - If `chars[i] != chars[i - 1]`, a character transition occurs [00:08:08].
 * - If `count > 1`, append count to string buffer before resetting `count = 1` [00:08:29, 00:09:00].
 * • Operational Steps:
 * 1. Initialize `count = 1` and a `StringBuilder` buffer populated with `chars[0]` [00:07:15, 00:07:39].
 * 2. Iterate from index 1 to the end of array [00:07:57].
 * 3. If character matches previous, increment `count++` [00:08:23].
 * 4. If character changes, append current `count` (if > 1), append new character, reset `count = 1` [00:08:34, 00:09:00].
 * 5. After loop ends, handle remaining count for trailing group [00:09:12].
 * 6. Write back buffered characters to original `chars` array and return buffer length [00:09:30, 00:10:08].
 * • Time Complexity: O(n) - Single pass to build compressed representation, O(k) write-back pass.
 * • Space Complexity: O(n) auxiliary space for StringBuilder buffer [00:07:22].
 * • LOGIC BEHIND THIS APPROACH:
 * To group consecutive matching characters, we compare adjacent elements [00:03:43].
 * Tracking run-length count allows appending exact repetition metrics [00:04:23].
 * Using a intermediate string buffer ensures clean handling of multi-digit count representations (e.g. 12 -> '1', '2')
 * before writing results back to the source array [00:02:14, 00:08:43].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: StringBuilder Grouping - chars = ['a','a','b','b','b','c','d','d']):
 * Initial: SB = "a", count = 1 [00:11:25]
 * i=1 ('a'): chars[1] == chars[0] ('a'=='a') -> count = 2 [00:11:48]
 * i=2 ('b'): chars[2] != chars[1] ('b'!='a') -> count (2) > 1 -> SB.append(2) -> "a2" [00:12:04]
 * SB.append('b') -> "a2b", count reset to 1 [00:12:09]
 * i=3 ('b'): chars[3] == chars[2] ('b'=='b') -> count = 2 [00:12:21]
 * i=4 ('b'): chars[4] == chars[3] ('b'=='b') -> count = 3 [00:12:29]
 * i=5 ('c'): chars[5] != chars[4] ('c'!='b') -> count (3) > 1 -> SB.append(3) -> "a2b3" [00:12:35]
 * SB.append('c') -> "a2b3c", count reset to 1 [00:12:40]
 * i=6 ('d'): chars[6] != chars[5] ('d'!='c') -> count (1) !> 1 -> skip count [00:12:54]
 * SB.append('d') -> "a2b3cd", count reset to 1 [00:13:03]
 * i=7 ('d'): chars[7] == chars[6] ('d'=='d') -> count = 2 [00:13:15]
 * Post-Loop: count (2) > 1 -> SB.append(2) -> "a2b3cd2" [00:13:24]
 * Overwrite chars array with "a2b3cd2" -> ['a','2','b','3','c','d','2',...] [00:14:15]
 * Return SB.length() = 7 [00:14:22].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Two-Pointer Strict In-Place - chars = ['a','a','b','b','c','c','c']):
 * Pointers: write = 0, read = 0
 * Run 1 ('a'): anchor = 0. Advance read until chars[read] != 'a' -> read = 2.
 * chars[write++] = 'a' (write = 1).
 * len = 2 - 0 = 2. Append '2' -> chars[write++] = '2' (write = 2).
 * Run 2 ('b'): anchor = 2. Advance read until chars[read] != 'b' -> read = 4.
 * chars[write++] = 'b' (write = 3).
 * len = 4 - 2 = 2. Append '2' -> chars[write++] = '2' (write = 4).
 * Run 3 ('c'): anchor = 4. Advance read until chars[read] != 'c' -> read = 7.
 * chars[write++] = 'c' (write = 5).
 * len = 7 - 4 = 3. Append '3' -> chars[write++] = '3' (write = 6).
 * Output = write pointer = 6.
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 3: Stream Grouping Pipeline - chars = ['a','a','b','b','c','c','c']):
 * Step 1: IntStream.range over indices to group matching contiguous blocks.
 * Step 2: Form runs: [("a", 2), ("b", 2), ("c", 3)]
 * Step 3: Map to compressed string: "a2b3c3"
 * Step 4: Write to array and return length = 6.
 */
public class StringCompression {

    // APPROACH 1: StringBuilder Grouping & In-Place Array Overwrite (Anchor Strategy)
    public static int compressOptimal(char[] chars) {
        if (chars == null || chars.length == 0) return 0;

        int count = 1; // Group frequency tracker [00:07:15]
        StringBuilder sb = new StringBuilder();
        sb.append(chars[0]); // Append initial character [00:07:39]

        // Single pass scanning for adjacent character transitions [00:07:57]
        for (int i = 1; i < chars.length; i++) {
            if (chars[i - 1] != chars[i]) {
                if (count > 1) {
                    sb.append(count); // Append occurrence count if > 1 [00:08:34]
                }
                sb.append(chars[i]); // Append new character group leader [00:08:55]
                count = 1; // Reset run counter [00:09:00]
            } else {
                count++; // Increment matching character group count [00:08:23]
            }
        }

        // Process trailing group count after loop completes [00:09:12]
        if (count > 1) {
            sb.append(count);
        }

        // Write compressed buffer back to original array [00:09:30, 00:09:55]
        for (int i = 0; i < sb.length(); i++) {
            chars[i] = sb.charAt(i);
        }

        return sb.length(); // Return new compressed array length [00:10:08]
    }

    // APPROACH 2: Strict O(1) Memory Two-Pointer In-Place Strategy
    // Uses read and write pointers to achieve true O(1) auxiliary space without intermediate String representations.
    public static int compressTwoPointer(char[] chars) {
        if (chars == null || chars.length == 0) return 0;

        int write = 0; // Pointer for writing compressed output in-place
        int read = 0;  // Pointer for reading input groups

        while (read < chars.length) {
            char currentChar = chars[read];
            int groupStart = read;

            // Find end of current character group
            while (read < chars.length && chars[read] == currentChar) {
                read++;
            }

            // Write character to array
            chars[write++] = currentChar;

            int groupLength = read - groupStart;
            // Write count digits if count > 1
            if (groupLength > 1) {
                for (char digit : String.valueOf(groupLength).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }

        return write;
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Simulating contiguous character group reduction using functional streams
    // involves heavy object creation, but offers a declarative processing model.
    public static int compressStream(char[] chars) {
        if (chars == null || chars.length == 0) return 0;

        List<String> runs = new ArrayList<>();
        int i = 0;

        while (i < chars.length) {
            final char current = chars[i];
            int start = i;
            while (i < chars.length && chars[i] == current) {
                i++;
            }
            int count = i - start;
            runs.add(String.valueOf(current) + (count > 1 ? count : ""));
        }

        String compressed = runs.stream().collect(Collectors.joining());

        for (int j = 0; j < compressed.length(); j++) {
            chars[j] = compressed.charAt(j);
        }

        return compressed.length();
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Standard Grouping) ---
        char[] test1_1 = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        char[] test1_2 = test1_1.clone();
        char[] test1_3 = test1_1.clone();

        int res1_1 = compressOptimal(test1_1);
        int res1_2 = compressTwoPointer(test1_2);
        int res1_3 = compressStream(test1_3);

        System.out.println("Test Case 1: ['a','a','b','b','c','c','c']");
        System.out.println("Approach 1 (StringBuilder) Result length: " + res1_1);
        System.out.println("Approach 2 (Two Pointer)   Result length: " + res1_2);
        System.out.println("Approach 3 (Stream API)    Result length: " + res1_3);
        System.out.println("Verification: " + (res1_1 == 6 && res1_2 == 6 && res1_3 == 6 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (From Video Board Explanation) ---
        char[] test2_1 = {'a', 'a', 'b', 'b', 'b', 'c', 'd', 'd'};
        char[] test2_2 = test2_1.clone();
        char[] test2_3 = test2_1.clone();

        int res2_1 = compressOptimal(test2_1);
        int res2_2 = compressTwoPointer(test2_2);
        int res2_3 = compressStream(test2_3);

        System.out.println("Test Case 2: ['a','a','b','b','b','c','d','d']");
        System.out.println("Approach 1 (StringBuilder) Result length: " + res2_1);
        System.out.println("Approach 2 (Two Pointer)   Result length: " + res2_2);
        System.out.println("Approach 3 (Stream API)    Result length: " + res2_3);
        System.out.println("Verification: " + (res2_1 == 7 && res2_2 == 7 && res2_3 == 7 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (Single Character Groups) ---
        char[] test3_1 = {'a'};
        char[] test3_2 = test3_1.clone();
        char[] test3_3 = test3_1.clone();

        int res3_1 = compressOptimal(test3_1);
        int res3_2 = compressTwoPointer(test3_2);
        int res3_3 = compressStream(test3_3);

        System.out.println("Test Case 3: ['a']");
        System.out.println("Approach 1 (StringBuilder) Result length: " + res3_1);
        System.out.println("Approach 2 (Two Pointer)   Result length: " + res3_2);
        System.out.println("Approach 3 (Stream API)    Result length: " + res3_3);
        System.out.println("Verification: " + (res3_1 == 1 && res3_2 == 1 && res3_3 == 1 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 110. A binary tree is univalued if every node in the tree has the same value [00:00:43].

**Class:** `UnivaluedBinaryTree`
**Source:** [`UnivaluedBinaryTree.java`](UnivaluedBinaryTree.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Shared Definition for Binary Tree Node.

PROBLEM STATEMENT:
A binary tree is univalued if every node in the tree has the same value [00:00:43].
Given the root of a binary tree, return true if the given tree is univalued, or false otherwise [00:01:08].
<p>
EXAMPLES & EXPLANATION:
Example 1: root = [1, 1, 1, 1, 1, null, 1] [00:01:31]
- Root val = 1.
- Every node in left and right subtrees has value 1.
- Result: true
<p>
Example 2: root = [2, 2, 2, 5, 2] (From video explanation [00:03:36, 00:09:50])
- Root val = 2.
- Subtree check encounters Node(5).
- Node(5).val (5) != 2 -> helper returns false [00:08:49].
- Result: false [00:10:21].
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Recursive DFS Helper Verification):
• Edge Cases:
- `if (root == null) return true` [00:04:55].
• Helper Method Parameters:
- `helper(TreeNode root, int val)` accepts current node and expected root value [00:04:37].
• Condition Boundaries:
- Base condition 1 (null node): `if (root == null) return true` [00:04:55].
- Base condition 2 (mismatch value): `if (root.val != val) return false` [00:06:00, 00:06:06].
- Subtree recursion: `leftAns = helper(root.left, val)`, `rightAns = helper(root.right, val)` [00:05:26, 00:05:45].
- Combination: `return leftAns && rightAns` [00:06:33].
• Operational Steps:
1. Initiate call `helper(root, root.val)` from main function [00:04:17].
2. If current `root == null`, return `true` [00:04:55].
3. If `root.val != val`, return `false` [00:06:06].
4. Traverse left child: `leftAns = helper(root.left, val)` [00:05:26].
5. Traverse right child: `rightAns = helper(root.right, val)` [00:05:45].
6. Return logical AND of left and right results (`leftAns && rightAns`) [00:06:33].
• Time Complexity: O(N) - Visits each node at most once during depth-first traversal.
• Space Complexity: O(H) - Call stack memory proportional to tree height H (O(N) worst-case skewed, O(log N) balanced).
• LOGIC BEHIND THIS APPROACH:
Passing `root.val` down as a constant scalar parameter guarantees every node is checked against the same anchor reference [00:02:35, 00:04:44].
The short-circuiting logical AND (`&&`) ensures that if any single node fails the match test, `false` propagates back up to the caller [00:06:33, 00:09:50].
<p>
---
VISUAL DRY RUN (APPROACH 1: Recursive Helper - root = [2, 2, 2, 2, 2]):
Frame 1: helper(Node(2_root), val=2)
- 2 == 2 (no mismatch).
- Call left: helper(Node(2_left), val=2)
- 2 == 2. Left/right children are null -> return true && true = true [00:11:59].
- Call right: helper(Node(2_right), val=2)
- 2 == 2. Left/right children are null -> return true && true = true [00:13:39].
- Frame 1 returns leftAns(true) && rightAns(true) -> true [00:13:54].
<p>
---
VISUAL DRY RUN (APPROACH 2: Parent-Child Comparative Direct Recursion):
isUnivalTree(root):
- If root == null -> true
- If root.left != null && root.left.val != root.val -> false
- If root.right != null && root.right.val != root.val -> false
- Return isUnivalTree(root.left) && isUnivalTree(root.right)

APPROACH 1: Recursive DFS Helper Verification (Anchor Strategy)
Delegate to helper function passing root value as target reference [00:04:17]
Base Case 1: Null node is valid [00:04:55]
Base Case 2: Value mismatch detected [00:06:00]
Recursively verify left and right subtrees [00:05:26, 00:05:45]
Both subtrees must be univalued [00:06:33]
APPROACH 2: Parent-Child Comparative Direct Recursion (Without Helper)
Directly compares each node's value with its left and right children.
Helper method to build a binary tree from level-order Integer array representation
Comprehensive Verification Test Suite
--- TEST CASE 1 (Valid Univalued Tree [1, 1, 1, 1, 1, null, 1]) ---
--- TEST CASE 2 (Invalid Tree with Node 5 [2, 2, 2, 5, 2] from Video Explanation) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: Recursive Helper - root = [2, 2, 2, 2, 2]):
Frame 1: helper(Node(2_root), val=2)
- 2 == 2 (no mismatch).
- Call left: helper(Node(2_left), val=2)
- 2 == 2. Left/right children are null -> return true && true = true [00:11:59].
- Call right: helper(Node(2_right), val=2)
- 2 == 2. Left/right children are null -> return true && true = true [00:13:39].
- Frame 1 returns leftAns(true) && rightAns(true) -> true [00:13:54].
<p>
---
VISUAL DRY RUN (APPROACH 2: Parent-Child Comparative Direct Recursion):
isUnivalTree(root):
- If root == null -> true
- If root.left != null && root.left.val != root.val -> false
- If root.right != null && root.right.val != root.val -> false
- Return isUnivalTree(root.left) && isUnivalTree(root.right)

APPROACH 1: Recursive DFS Helper Verification (Anchor Strategy)
Delegate to helper function passing root value as target reference [00:04:17]
Base Case 1: Null node is valid [00:04:55]
Base Case 2: Value mismatch detected [00:06:00]
Recursively verify left and right subtrees [00:05:26, 00:05:45]
Both subtrees must be univalued [00:06:33]
APPROACH 2: Parent-Child Comparative Direct Recursion (Without Helper)
Directly compares each node's value with its left and right children.
Helper method to build a binary tree from level-order Integer array representation
Comprehensive Verification Test Suite
--- TEST CASE 1 (Valid Univalued Tree [1, 1, 1, 1, 1, null, 1]) ---
--- TEST CASE 2 (Invalid Tree with Node 5 [2, 2, 2, 5, 2] from Video Explanation) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(N) - Visits each node at most once during depth-first traversal. |
| • Space Complexity: O(H) - Call stack memory proportional to tree height H (O(N) worst-case skewed, O(log N) balanced). |

### Exact solution code

<details>
<summary>Open `UnivaluedBinaryTree.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Shared Definition for Binary Tree Node.
 */


/**
 * PROBLEM STATEMENT:
 * A binary tree is univalued if every node in the tree has the same value [00:00:43].
 * Given the root of a binary tree, return true if the given tree is univalued, or false otherwise [00:01:08].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: root = [1, 1, 1, 1, 1, null, 1] [00:01:31]
 * - Root val = 1.
 * - Every node in left and right subtrees has value 1.
 * - Result: true
 * <p>
 * Example 2: root = [2, 2, 2, 5, 2] (From video explanation [00:03:36, 00:09:50])
 * - Root val = 2.
 * - Subtree check encounters Node(5).
 * - Node(5).val (5) != 2 -> helper returns false [00:08:49].
 * - Result: false [00:10:21].
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Recursive DFS Helper Verification):
 * • Edge Cases:
 * - `if (root == null) return true` [00:04:55].
 * • Helper Method Parameters:
 * - `helper(TreeNode root, int val)` accepts current node and expected root value [00:04:37].
 * • Condition Boundaries:
 * - Base condition 1 (null node): `if (root == null) return true` [00:04:55].
 * - Base condition 2 (mismatch value): `if (root.val != val) return false` [00:06:00, 00:06:06].
 * - Subtree recursion: `leftAns = helper(root.left, val)`, `rightAns = helper(root.right, val)` [00:05:26, 00:05:45].
 * - Combination: `return leftAns && rightAns` [00:06:33].
 * • Operational Steps:
 * 1. Initiate call `helper(root, root.val)` from main function [00:04:17].
 * 2. If current `root == null`, return `true` [00:04:55].
 * 3. If `root.val != val`, return `false` [00:06:06].
 * 4. Traverse left child: `leftAns = helper(root.left, val)` [00:05:26].
 * 5. Traverse right child: `rightAns = helper(root.right, val)` [00:05:45].
 * 6. Return logical AND of left and right results (`leftAns && rightAns`) [00:06:33].
 * • Time Complexity: O(N) - Visits each node at most once during depth-first traversal.
 * • Space Complexity: O(H) - Call stack memory proportional to tree height H (O(N) worst-case skewed, O(log N) balanced).
 * • LOGIC BEHIND THIS APPROACH:
 * Passing `root.val` down as a constant scalar parameter guarantees every node is checked against the same anchor reference [00:02:35, 00:04:44].
 * The short-circuiting logical AND (`&&`) ensures that if any single node fails the match test, `false` propagates back up to the caller [00:06:33, 00:09:50].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: Recursive Helper - root = [2, 2, 2, 2, 2]):
 * Frame 1: helper(Node(2_root), val=2)
 * - 2 == 2 (no mismatch).
 * - Call left: helper(Node(2_left), val=2)
 * - 2 == 2. Left/right children are null -> return true && true = true [00:11:59].
 * - Call right: helper(Node(2_right), val=2)
 * - 2 == 2. Left/right children are null -> return true && true = true [00:13:39].
 * - Frame 1 returns leftAns(true) && rightAns(true) -> true [00:13:54].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Parent-Child Comparative Direct Recursion):
 * isUnivalTree(root):
 * - If root == null -> true
 * - If root.left != null && root.left.val != root.val -> false
 * - If root.right != null && root.right.val != root.val -> false
 * - Return isUnivalTree(root.left) && isUnivalTree(root.right)
 */
public class UnivaluedBinaryTree {

    // APPROACH 1: Recursive DFS Helper Verification (Anchor Strategy)
    public static boolean isUnivalTreeOptimal(TreeNode root) {
        if (root == null) return true;
        // Delegate to helper function passing root value as target reference [00:04:17]
        return helper(root, root.val);
    }

    private static boolean helper(TreeNode root, int val) {
        // Base Case 1: Null node is valid [00:04:55]
        if (root == null) {
            return true;
        }

        // Base Case 2: Value mismatch detected [00:06:00]
        if (root.val != val) {
            return false; // Not a univalued tree [00:06:06]
        }

        // Recursively verify left and right subtrees [00:05:26, 00:05:45]
        boolean leftAns = helper(root.left, val);
        boolean rightAns = helper(root.right, val);

        // Both subtrees must be univalued [00:06:33]
        return leftAns && rightAns;
    }

    // APPROACH 2: Parent-Child Comparative Direct Recursion (Without Helper)
    // Directly compares each node's value with its left and right children.
    public static boolean isUnivalTreeDirect(TreeNode root) {
        if (root == null) return true;

        if (root.left != null && root.left.val != root.val) {
            return false;
        }

        if (root.right != null && root.right.val != root.val) {
            return false;
        }

        return isUnivalTreeDirect(root.left) && isUnivalTreeDirect(root.right);
    }

    // Helper method to build a binary tree from level-order Integer array representation
    private static TreeNode buildTree(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null) return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode curr = queue.poll();

            if (i < values.length && values[i] != null) {
                curr.left = new TreeNode(values[i]);
                queue.add(curr.left);
            }
            i++;

            if (i < values.length && values[i] != null) {
                curr.right = new TreeNode(values[i]);
                queue.add(curr.right);
            }
            i++;
        }

        return root;
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Valid Univalued Tree [1, 1, 1, 1, 1, null, 1]) ---
        TreeNode tree1_1 = buildTree(new Integer[]{1, 1, 1, 1, 1, null, 1});
        TreeNode tree1_2 = buildTree(new Integer[]{1, 1, 1, 1, 1, null, 1});

        boolean res1_1 = isUnivalTreeOptimal(tree1_1);
        boolean res1_2 = isUnivalTreeDirect(tree1_2);

        System.out.println("Test Case 1: root = [1, 1, 1, 1, 1, null, 1]");
        System.out.println("Approach 1 (DFS Helper) Result: " + res1_1);
        System.out.println("Approach 2 (Direct Ref) Result: " + res1_2);
        boolean check1 = res1_1 && res1_2;
        System.out.println("Verification: " + (check1 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (Invalid Tree with Node 5 [2, 2, 2, 5, 2] from Video Explanation) ---
        TreeNode tree2_1 = buildTree(new Integer[]{2, 2, 2, 5, 2});
        TreeNode tree2_2 = buildTree(new Integer[]{2, 2, 2, 5, 2});

        boolean res2_1 = isUnivalTreeOptimal(tree2_1);
        boolean res2_2 = isUnivalTreeDirect(tree2_2);

        System.out.println("Test Case 2: root = [2, 2, 2, 5, 2]");
        System.out.println("Approach 1 (DFS Helper) Result: " + res2_1);
        System.out.println("Approach 2 (Direct Ref) Result: " + res2_2);
        boolean check2 = !res2_1 && !res2_2;
        System.out.println("Verification: " + (check2 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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

## 111. A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and

**Class:** `ValidPalindrome`
**Source:** [`ValidPalindrome.java`](ValidPalindrome.java)
**Pattern:** Array, string, or simulation

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and
removing all non-alphanumeric characters, it reads the same forward and backward [00:00:52, 00:01:14].
Alphanumeric characters include letters and numbers [00:00:57].
Given a string 's', return true if it is a palindrome, or false otherwise [00:01:19].
<p>
EXAMPLES & EXPLANATION:
Example 1: s = "A man, a plan, a canal: Panama" [00:01:49]
- Process:
- Remove non-alphanumeric characters (commas, spaces, colons) and lowercase all characters [00:02:14].
- Filtered string: "amanaplanacanalpanama" [00:02:23].
- Check forward and backward: reads identical in both directions [00:02:30].
- Result: true
<p>
Example 2: s = "race a car" [00:01:25]
- Process:
- Filtered string: "raceacar" [00:01:30].
- Compare ends: 'r'=='r', 'a'=='a', 'c'=='c', 'e'!='a' -> mismatch at center [00:01:42].
- Result: false
<p>
Example 3: s = " "
- Process: Empty or whitespace-only string becomes "" after filtering. An empty string reads same forward/backward [00:02:41].
- Result: true
<p>
---
ANCHOR STRATEGY BREAKDOWN (Approach 1 - Filtered StringBuilder & Two-Pointer Verification):
• Index Initialization:
- Pre-pass loop 'i' iterates from 0 to s.length() - 1 [00:04:46].
- Two-pointer verification setup: `start = 0`, `end = sb.length() - 1` [00:11:02].
• Condition Boundaries:
- Lowercase letter ('a'-'z'): append directly [00:05:06, 00:05:24].
- Uppercase letter ('A'-'Z'): convert using `(char)(ch - 'A' + 'a')` and append [00:06:35, 00:07:43].
- Numeric digit ('0'-'9'): append directly [00:09:22, 00:09:34].
- Pointer check loop: `while (start < end)` [00:11:29].
• Operational Steps:
1. Handle base edge case: if `s.length() <= 1`, return true immediately [00:03:00, 00:03:12].
2. Iterate string and build lowercased alphanumeric `StringBuilder` [00:04:16, 00:04:46].
3. Perform two-pointer comparison from both ends toward center [00:10:10, 00:11:29].
4. If characters mismatch at `start` and `end`, return false [00:12:12].
5. Advance `start++` and `end--` until pointers cross [00:12:59].
6. Return true if all paired checks pass [00:12:23].
• Time Complexity: O(n) - Linear scan to filter string + linear two-pointer check pass [00:04:46].
• Space Complexity: O(n) auxiliary space - Space used to construct filtered StringBuilder buffer [00:04:16].
• LOGIC BEHIND THIS APPROACH:
Filtering first isolates pure alphanumeric components, removing formatting noise [00:01:08, 00:03:42].
Two-pointer validation directly tests palindromic symmetry by checking matching characters from opposing ends [00:10:10].
<p>
---
VISUAL DRY RUN (APPROACH 1: StringBuilder & Two-Pointer - s = "R1a,2D:r"):
Filtering Pass:
i=0 ('R'): Uppercase -> 'R'-'A'+'a' = 'r'. sb = "r" [00:15:28]
i=1 ('1'): Digit -> sb = "r1" [00:15:38]
i=2 ('a'): Lowercase -> sb = "r1a" [00:15:43]
i=3 (','): Symbol -> skip [00:16:12]
i=4 ('2'): Digit -> sb = "r1a2" [00:15:49]
i=5 ('D'): Uppercase -> 'd'. sb = "r1a2d" [00:16:03]
i=6 (':'): Symbol -> skip [00:16:08]
i=7 ('r'): Lowercase -> sb = "r1a2dr" [00:16:17]
<p>
Two-Pointer Pass (sb = "r1a2dr", start=0, end=5):
Step 1: sb[0] ('r') == sb[5] ('r') -> start++ (1), end-- (4) [00:16:36]
Step 2: sb[1] ('1') != sb[4] ('d') -> Mismatch! Return false [00:16:50].
<p>
---
VISUAL DRY RUN (APPROACH 2: Strict In-Place Two-Pointer - s = "A man, a plan..."):
Pointers: left = 0 ('A'), right = 29 ('a')
Step 1: Character.isLetterOrDigit('A') & ('a') -> compare lowercase('A')=='a' -> match. left++ (1), right-- (28)
Step 2: s[left]=' ' (non-alphanumeric) -> left++ until valid char ('m')
Step 3: s[right]='m' -> compare 'm'=='m' -> match.
Continues without extra memory allocations until left >= right.
Output = true.
<p>
---
VISUAL DRY RUN (APPROACH 3: Stream Pipeline - s = "race a car"):
Step 1: Filter alphanumeric chars -> Stream['r','a','c','e','a','c','a','r']
Step 2: Convert to String -> "raceacar"
Step 3: Compare with reverse("raceacar") -> "racaecar" != "raceacar"
Output = false.

APPROACH 1: Filtered StringBuilder & Two-Pointer Verification (Anchor Strategy)
Single-character or empty strings are valid palindromes [00:03:00]
Process characters and convert to lowercased alphanumeric buffer [00:04:46]
Lowercase character check [00:05:06]
Uppercase character conversion check [00:06:35]
Numeric digit check [00:09:22]
All non-alphanumeric symbols/spaces are skipped naturally [00:09:41]
Two-pointer symmetry validation pass [00:11:02]
APPROACH 2: Strict O(1) Space In-Place Two-Pointer Strategy
Avoids creating an intermediate StringBuilder buffer by filtering and skipping
invalid characters directly during the two-pointer traversal.
Skip non-alphanumeric characters from left
Skip non-alphanumeric characters from right
Compare case-insensitively
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Filtering characters into a stream and comparing against its reverse
creates multiple String objects, adding GC pressure compared to direct pointer manipulation.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Valid Palindrome Phrase) ---
--- TEST CASE 2 (Invalid Palindrome) ---
--- TEST CASE 3 (From Video Board Explanation - Numbers & Mismatch) ---
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
VISUAL DRY RUN (APPROACH 1: StringBuilder & Two-Pointer - s = "R1a,2D:r"):
Filtering Pass:
i=0 ('R'): Uppercase -> 'R'-'A'+'a' = 'r'. sb = "r" [00:15:28]
i=1 ('1'): Digit -> sb = "r1" [00:15:38]
i=2 ('a'): Lowercase -> sb = "r1a" [00:15:43]
i=3 (','): Symbol -> skip [00:16:12]
i=4 ('2'): Digit -> sb = "r1a2" [00:15:49]
i=5 ('D'): Uppercase -> 'd'. sb = "r1a2d" [00:16:03]
i=6 (':'): Symbol -> skip [00:16:08]
i=7 ('r'): Lowercase -> sb = "r1a2dr" [00:16:17]
<p>
Two-Pointer Pass (sb = "r1a2dr", start=0, end=5):
Step 1: sb[0] ('r') == sb[5] ('r') -> start++ (1), end-- (4) [00:16:36]
Step 2: sb[1] ('1') != sb[4] ('d') -> Mismatch! Return false [00:16:50].
<p>
---
VISUAL DRY RUN (APPROACH 2: Strict In-Place Two-Pointer - s = "A man, a plan..."):
Pointers: left = 0 ('A'), right = 29 ('a')
Step 1: Character.isLetterOrDigit('A') & ('a') -> compare lowercase('A')=='a' -> match. left++ (1), right-- (28)
Step 2: s[left]=' ' (non-alphanumeric) -> left++ until valid char ('m')
Step 3: s[right]='m' -> compare 'm'=='m' -> match.
Continues without extra memory allocations until left >= right.
Output = true.
<p>
---
VISUAL DRY RUN (APPROACH 3: Stream Pipeline - s = "race a car"):
Step 1: Filter alphanumeric chars -> Stream['r','a','c','e','a','c','a','r']
Step 2: Convert to String -> "raceacar"
Step 3: Compare with reverse("raceacar") -> "racaecar" != "raceacar"
Output = false.

APPROACH 1: Filtered StringBuilder & Two-Pointer Verification (Anchor Strategy)
Single-character or empty strings are valid palindromes [00:03:00]
Process characters and convert to lowercased alphanumeric buffer [00:04:46]
Lowercase character check [00:05:06]
Uppercase character conversion check [00:06:35]
Numeric digit check [00:09:22]
All non-alphanumeric symbols/spaces are skipped naturally [00:09:41]
Two-pointer symmetry validation pass [00:11:02]
APPROACH 2: Strict O(1) Space In-Place Two-Pointer Strategy
Avoids creating an intermediate StringBuilder buffer by filtering and skipping
invalid characters directly during the two-pointer traversal.
Skip non-alphanumeric characters from left
Skip non-alphanumeric characters from right
Compare case-insensitively
APPROACH 3: Functional Streams API Pipeline Strategy
Runtime Trade-off Note: Filtering characters into a stream and comparing against its reverse
creates multiple String objects, adding GC pressure compared to direct pointer manipulation.
Comprehensive Verification Test Suite
--- TEST CASE 1 (Valid Palindrome Phrase) ---
--- TEST CASE 2 (Invalid Palindrome) ---
--- TEST CASE 3 (From Video Board Explanation - Numbers & Mismatch) ---
```

#### Pattern lens

`input -> scan/transform -> tracked state -> output`. Make one row for each iteration and record the variables that change; the invariant explains why the next row is safe.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| • Time Complexity: O(n) - Linear scan to filter string + linear two-pointer check pass [00:04:46]. |
| • Space Complexity: O(n) auxiliary space - Space used to construct filtered StringBuilder buffer [00:04:16]. |

### Exact solution code

<details>
<summary>Open `ValidPalindrome.java`</summary>

```java
package DSA.Coding.DSABasic;

import java.util.stream.Collectors;

/**
 * PROBLEM STATEMENT:
 * A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and
 * removing all non-alphanumeric characters, it reads the same forward and backward [00:00:52, 00:01:14].
 * Alphanumeric characters include letters and numbers [00:00:57].
 * Given a string 's', return true if it is a palindrome, or false otherwise [00:01:19].
 * <p>
 * EXAMPLES & EXPLANATION:
 * Example 1: s = "A man, a plan, a canal: Panama" [00:01:49]
 * - Process:
 * - Remove non-alphanumeric characters (commas, spaces, colons) and lowercase all characters [00:02:14].
 * - Filtered string: "amanaplanacanalpanama" [00:02:23].
 * - Check forward and backward: reads identical in both directions [00:02:30].
 * - Result: true
 * <p>
 * Example 2: s = "race a car" [00:01:25]
 * - Process:
 * - Filtered string: "raceacar" [00:01:30].
 * - Compare ends: 'r'=='r', 'a'=='a', 'c'=='c', 'e'!='a' -> mismatch at center [00:01:42].
 * - Result: false
 * <p>
 * Example 3: s = " "
 * - Process: Empty or whitespace-only string becomes "" after filtering. An empty string reads same forward/backward [00:02:41].
 * - Result: true
 * <p>
 * ---
 * ANCHOR STRATEGY BREAKDOWN (Approach 1 - Filtered StringBuilder & Two-Pointer Verification):
 * • Index Initialization:
 * - Pre-pass loop 'i' iterates from 0 to s.length() - 1 [00:04:46].
 * - Two-pointer verification setup: `start = 0`, `end = sb.length() - 1` [00:11:02].
 * • Condition Boundaries:
 * - Lowercase letter ('a'-'z'): append directly [00:05:06, 00:05:24].
 * - Uppercase letter ('A'-'Z'): convert using `(char)(ch - 'A' + 'a')` and append [00:06:35, 00:07:43].
 * - Numeric digit ('0'-'9'): append directly [00:09:22, 00:09:34].
 * - Pointer check loop: `while (start < end)` [00:11:29].
 * • Operational Steps:
 * 1. Handle base edge case: if `s.length() <= 1`, return true immediately [00:03:00, 00:03:12].
 * 2. Iterate string and build lowercased alphanumeric `StringBuilder` [00:04:16, 00:04:46].
 * 3. Perform two-pointer comparison from both ends toward center [00:10:10, 00:11:29].
 * 4. If characters mismatch at `start` and `end`, return false [00:12:12].
 * 5. Advance `start++` and `end--` until pointers cross [00:12:59].
 * 6. Return true if all paired checks pass [00:12:23].
 * • Time Complexity: O(n) - Linear scan to filter string + linear two-pointer check pass [00:04:46].
 * • Space Complexity: O(n) auxiliary space - Space used to construct filtered StringBuilder buffer [00:04:16].
 * • LOGIC BEHIND THIS APPROACH:
 * Filtering first isolates pure alphanumeric components, removing formatting noise [00:01:08, 00:03:42].
 * Two-pointer validation directly tests palindromic symmetry by checking matching characters from opposing ends [00:10:10].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 1: StringBuilder & Two-Pointer - s = "R1a,2D:r"):
 * Filtering Pass:
 * i=0 ('R'): Uppercase -> 'R'-'A'+'a' = 'r'. sb = "r" [00:15:28]
 * i=1 ('1'): Digit -> sb = "r1" [00:15:38]
 * i=2 ('a'): Lowercase -> sb = "r1a" [00:15:43]
 * i=3 (','): Symbol -> skip [00:16:12]
 * i=4 ('2'): Digit -> sb = "r1a2" [00:15:49]
 * i=5 ('D'): Uppercase -> 'd'. sb = "r1a2d" [00:16:03]
 * i=6 (':'): Symbol -> skip [00:16:08]
 * i=7 ('r'): Lowercase -> sb = "r1a2dr" [00:16:17]
 * <p>
 * Two-Pointer Pass (sb = "r1a2dr", start=0, end=5):
 * Step 1: sb[0] ('r') == sb[5] ('r') -> start++ (1), end-- (4) [00:16:36]
 * Step 2: sb[1] ('1') != sb[4] ('d') -> Mismatch! Return false [00:16:50].
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 2: Strict In-Place Two-Pointer - s = "A man, a plan..."):
 * Pointers: left = 0 ('A'), right = 29 ('a')
 * Step 1: Character.isLetterOrDigit('A') & ('a') -> compare lowercase('A')=='a' -> match. left++ (1), right-- (28)
 * Step 2: s[left]=' ' (non-alphanumeric) -> left++ until valid char ('m')
 * Step 3: s[right]='m' -> compare 'm'=='m' -> match.
 * Continues without extra memory allocations until left >= right.
 * Output = true.
 * <p>
 * ---
 * VISUAL DRY RUN (APPROACH 3: Stream Pipeline - s = "race a car"):
 * Step 1: Filter alphanumeric chars -> Stream['r','a','c','e','a','c','a','r']
 * Step 2: Convert to String -> "raceacar"
 * Step 3: Compare with reverse("raceacar") -> "racaecar" != "raceacar"
 * Output = false.
 */
public class ValidPalindrome {

    // APPROACH 1: Filtered StringBuilder & Two-Pointer Verification (Anchor Strategy)
    public static boolean isPalindromeOptimal(String s) {
        if (s == null) return false;

        // Single-character or empty strings are valid palindromes [00:03:00]
        if (s.length() <= 1) {
            return true;
        }

        StringBuilder sb = new StringBuilder();

        // Process characters and convert to lowercased alphanumeric buffer [00:04:46]
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Lowercase character check [00:05:06]
            if (ch >= 'a' && ch <= 'z') {
                sb.append(ch);
            }
            // Uppercase character conversion check [00:06:35]
            else if (ch >= 'A' && ch <= 'Z') {
                char lowerCh = (char) (ch - 'A' + 'a'); // Manual ASCII shift to lowercase [00:07:43]
                sb.append(lowerCh);
            }
            // Numeric digit check [00:09:22]
            else if (ch >= '0' && ch <= '9') {
                sb.append(ch);
            }
            // All non-alphanumeric symbols/spaces are skipped naturally [00:09:41]
        }

        // Two-pointer symmetry validation pass [00:11:02]
        int start = 0;
        int end = sb.length() - 1;

        while (start < end) {
            char startChar = sb.charAt(start);
            char endChar = sb.charAt(end);

            if (startChar != endChar) {
                return false; // Character mismatch breaking symmetry [00:12:12]
            }

            start++; // Move left pointer forward [00:12:59]
            end--;   // Move right pointer backward [00:12:59]
        }

        return true; // Symmetric balance verified [00:12:23]
    }

    // APPROACH 2: Strict O(1) Space In-Place Two-Pointer Strategy
    // Avoids creating an intermediate StringBuilder buffer by filtering and skipping
    // invalid characters directly during the two-pointer traversal.
    public static boolean isPalindromeInPlace(String s) {
        if (s == null) return false;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric characters from left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Skip non-alphanumeric characters from right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare case-insensitively
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    // APPROACH 3: Functional Streams API Pipeline Strategy
    // Runtime Trade-off Note: Filtering characters into a stream and comparing against its reverse
    // creates multiple String objects, adding GC pressure compared to direct pointer manipulation.
    public static boolean isPalindromeStream(String s) {
        if (s == null) return false;

        String filtered = s.chars()
                .filter(Character::isLetterOrDigit)
                .mapToObj(ch -> String.valueOf((char) Character.toLowerCase(ch)))
                .collect(Collectors.joining());

        String reversed = new StringBuilder(filtered).reverse().toString();

        return filtered.equals(reversed);
    }

    // Comprehensive Verification Test Suite
    public static void main(String[] args) {
        System.out.println("================ RUNNING DSA TEST SUITE ================\n");

        // --- TEST CASE 1 (Valid Palindrome Phrase) ---
        String test1 = "A man, a plan, a canal: Panama";
        boolean res1_1 = isPalindromeOptimal(test1);
        boolean res1_2 = isPalindromeInPlace(test1);
        boolean res1_3 = isPalindromeStream(test1);

        System.out.println("Test Case 1: \"A man, a plan, a canal: Panama\"");
        System.out.println("Approach 1 (StringBuilder) Result: " + res1_1);
        System.out.println("Approach 2 (In-Place)      Result: " + res1_2);
        System.out.println("Approach 3 (Stream API)    Result: " + res1_3);
        System.out.println("Verification: " + (res1_1 && res1_2 && res1_3 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 2 (Invalid Palindrome) ---
        String test2 = "race a car";
        boolean res2_1 = isPalindromeOptimal(test2);
        boolean res2_2 = isPalindromeInPlace(test2);
        boolean res2_3 = isPalindromeStream(test2);

        System.out.println("Test Case 2: \"race a car\"");
        System.out.println("Approach 1 (StringBuilder) Result: " + res2_1);
        System.out.println("Approach 2 (In-Place)      Result: " + res2_2);
        System.out.println("Approach 3 (Stream API)    Result: " + res2_3);
        System.out.println("Verification: " + (!res2_1 && !res2_2 && !res2_3 ? "PASSED" : "FAILED") + "\n");

        // --- TEST CASE 3 (From Video Board Explanation - Numbers & Mismatch) ---
        String test3 = "R1a,2D:r";
        boolean res3_1 = isPalindromeOptimal(test3);
        boolean res3_2 = isPalindromeInPlace(test3);
        boolean res3_3 = isPalindromeStream(test3);

        System.out.println("Test Case 3: \"R1a,2D:r\"");
        System.out.println("Approach 1 (StringBuilder) Result: " + res3_1);
        System.out.println("Approach 2 (In-Place)      Result: " + res3_2);
        System.out.println("Approach 3 (Stream API)    Result: " + res3_3);
        System.out.println("Verification: " + (!res3_1 && !res3_2 && !res3_3 ? "PASSED" : "FAILED") + "\n");

        System.out.println("========================================================");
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
