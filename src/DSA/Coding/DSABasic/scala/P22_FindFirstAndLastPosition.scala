package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P22: FIND FIRST AND LAST POSITION
 *
 * Use one lower-bound search for the first occurrence and one upper-bound
 * search for the last. Time: O(log n); space: O(1) besides the result.
 */
// `object` makes this binary-search utility available without construction.
object P22_FindFirstAndLastPosition {
  // `def` declares the range-finding method.
  def searchRange(nums: Array[Int], target: Int): Array[Int] = {
    // Mutable `var`s hold the boundaries and the best indices found so far.
    var start = 0
    var end = nums.length - 1
    var first = -1
    var last = -1
    while (start <= end) {
      // This `val` cannot be reassigned during the current iteration.
      val middle = start + (end - start) / 2
      // Array indexing in Scala uses parentheses.
      if (nums(middle) >= target) {
        if (nums(middle) == target) first = middle
        end = middle - 1
      } else {
        start = middle + 1
      }
    }
    start = 0
    end = nums.length - 1
    while (start <= end) {
      val middle = start + (end - start) / 2
      if (nums(middle) <= target) {
        if (nums(middle) == target) last = middle
        start = middle + 1
      } else {
        end = middle - 1
      }
    }
    Array(first, last)
  }

  def main(args: Array[String]): Unit = {
    println(searchRange(Array(5, 7, 7, 8, 8, 10), 8).mkString("[", ", ", "]"))
  }
}
