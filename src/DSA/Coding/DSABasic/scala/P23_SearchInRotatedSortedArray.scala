package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P23: SEARCH IN ROTATED SORTED ARRAY
 *
 * Identify which half is sorted, then discard the half that cannot contain
 * target. Time: O(log n); space: O(1).
 */
// Scala's singleton `object` is the static-style entry point.
object P23_SearchInRotatedSortedArray {
  // `def` declares the rotated-array search method.
  def search(nums: Array[Int], target: Int): Int = {
    // The `var`s are the inclusive bounds of the remaining search interval.
    var start = 0
    var end = nums.length - 1
    while (start <= end) {
      // A `val` midpoint is immutable for this iteration.
      val middle = start + (end - start) / 2
      // Array values are indexed as nums(middle) in Scala.
      if (nums(middle) == target) {
        return middle
      } else if (nums(start) <= nums(middle)) {
        if (nums(start) <= target && target < nums(middle)) {
          end = middle - 1
        } else {
          start = middle + 1
        }
      } else if (nums(middle) < target && target <= nums(end)) {
        start = middle + 1
      } else {
        end = middle - 1
      }
    }
    -1
  }

  def main(args: Array[String]): Unit = {
    println(search(Array(4, 5, 6, 7, 0, 1, 2), 0))
  }
}
