package DSA.Coding.DSABasic.scala

/*
 * LEETCODE 231: POWER OF TWO
 *
 * Repeatedly divide by two while the number is even. The final value is one
 * exactly when every factor was two. Time: O(log n); space: O(1).
 */
// An `object` is Scala's singleton equivalent of a class containing static methods.
object P02_PowerOfTwo {
  // `def` introduces a method; its result type follows the parameter list.
  def isPowerOfTwo(n: Int): Boolean = {
    if (n == 0) {
      false
    } else {
      // A `var` lets the loop update the current value.
      var current = n
      while (current % 2 == 0) {
        current /= 2
      }
      current == 1
    }
  }

  def main(args: Array[String]): Unit = {
    println(isPowerOfTwo(16))
  }
}
