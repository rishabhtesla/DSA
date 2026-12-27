package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P20: FIND LUCKY INTEGER
 *
 * Count frequencies, then inspect possible values from largest to smallest.
 * Time: O(n); space: O(1) for the fixed value range.
 */
// `object` is a singleton namespace for this frequency-counting method.
object P20_FindLuckyInteger {
  // `def` declares the public method.
  def findLucky(nums: Array[Int]): Int = {
    // `val` fixes the array reference; its counters are updated in place.
    val frequencies = Array.ofDim[Int](501)
    for (value <- nums) {
      // Array indexing and update use parentheses in Scala.
      frequencies(value) += 1
    }
    for (candidate <- 500 to 1 by -1) {
      if (frequencies(candidate) == candidate) {
        return candidate
      }
    }
    -1
  }

  def main(args: Array[String]): Unit = {
    println(findLucky(Array(2, 2, 3, 4)))
  }
}
