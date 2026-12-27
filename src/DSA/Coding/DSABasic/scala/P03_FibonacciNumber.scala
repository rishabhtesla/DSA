package DSA.Coding.DSABasic.scala

/*
 * LEETCODE 509: FIBONACCI NUMBER
 *
 * Keep the previous two Fibonacci values and advance them iteratively.
 * Time: O(n); space: O(1).
 */
// `object` gives this algorithm a single reusable namespace.
object P03_FibonacciNumber {
  // A `def` is Scala's method declaration syntax.
  def fib(n: Int): Int = {
    if (n == 0) {
      0
    } else if (n == 1) {
      1
    } else {
      // These `var`s are updated as the sequence advances.
      var first = 0
      var second = 1
      for (_ <- 1 to n) {
        // A `val` is an immutable local binding.
        val next = first + second
        first = second
        second = next
      }
      first
    }
  }

  def main(args: Array[String]): Unit = {
    println(fib(6))
  }
}
