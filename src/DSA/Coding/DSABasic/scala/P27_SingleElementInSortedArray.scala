package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P27: SINGLE ELEMENT IN SORTED ARRAY
 *
 * Pair-aligned binary search finds the only value that appears once.
 */
// An object is a singleton, useful for a stateless algorithm.
object P27_SingleElementInSortedArray {
  // def declares the public method that callers can invoke.
  def singleNonDuplicate(nums: Array[Int]): Int = {
    // var is a mutable reference used for the changing search bounds.
    var start = 0
    var end = nums.length - 1
    while (start < end) {
      var mid = (start + end) / 2
      if ((mid & 1) == 1) mid -= 1
      // Array elements are read with parentheses in Scala.
      if (nums(mid) == nums(mid + 1)) start = mid + 2
      else end = mid
    }
    nums(start)
  }

  def main(args: Array[String]): Unit =
    println(singleNonDuplicate(Array(1, 1, 2, 3, 3)))
}
