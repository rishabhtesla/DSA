package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P24: FIND MINIMUM IN ROTATED SORTED ARRAY
 *
 * Compare the midpoint with the right endpoint to decide which side contains
 * the minimum. Time: O(log n); space: O(1).
 */
// `object` is a singleton, appropriate for this stateless algorithm.
object P24_FindMinimumInRotatedSortedArray {
  // `def` declares the minimum-finding method.
  def findMin(nums: Array[Int]): Int = {
    // The `var`s delimit the shrinking candidate interval.
    var start = 0
    var end = nums.length - 1
    while (start < end) {
      // This `val` midpoint is fixed until the next loop iteration.
      val middle = start + (end - start) / 2
      // Scala accesses array elements with parentheses.
      if (nums(middle) > nums(end)) {
        start = middle + 1
      } else {
        end = middle
      }
    }
    nums(start)
  }

  def main(args: Array[String]): Unit = {
    println(findMin(Array(3, 4, 5, 1, 2)))
  }
}
