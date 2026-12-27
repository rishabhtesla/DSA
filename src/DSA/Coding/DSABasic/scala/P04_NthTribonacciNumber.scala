package DSA.Coding.DSABasic.scala

/*
 * LEETCODE 1137: N-TH TRIBONACCI NUMBER
 *
 * Keep the previous three values and shift them after calculating each sum.
 * Time: O(n); space: O(1).
 */
// A singleton `object` is used instead of creating an instance for this utility.
object P04_NthTribonacciNumber {
  // `def` declares the public algorithm method.
  def tribonacci(n: Int): Int = {
    if (n == 0) {
      0
    } else if (n == 1 || n == 2) {
      1
    } else {
      // Mutable `var`s make the three-value rolling window clear.
      var first = 0
      var second = 1
      var third = 1
      for (_ <- 1 to n) {
        // `val` binds the next sum without allowing reassignment.
        val next = first + second + third
        first = second
        second = third
        third = next
      }
      first
    }
  }

  def main(args: Array[String]): Unit = {
    println(tribonacci(4))
  }
}
