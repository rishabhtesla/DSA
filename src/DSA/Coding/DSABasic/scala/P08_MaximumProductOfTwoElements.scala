package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P08: MAXIMUM PRODUCT OF TWO ELEMENTS
 *
 * Track the largest and second-largest values in one pass.
 * Time: O(n); space: O(1).
 */
// An `object` is a singleton, so callers can use this method directly.
object P08_MaximumProductOfTwoElements {
  // `def` introduces the method that callers use.
  def maxProduct(nums: Array[Int]): Int = {
    // The `var`s hold the two largest values found so far.
    var largest = -1
    var secondLargest = -1
    // Array values are read with parentheses: nums(index).
    for (value <- nums) {
      if (value > largest) {
        secondLargest = largest
        largest = value
      } else if (value > secondLargest) {
        secondLargest = value
      }
    }
    (largest - 1) * (secondLargest - 1)
  }

  def main(args: Array[String]): Unit = {
    println(maxProduct(Array(3, 4, 5, 2)))
  }
}
