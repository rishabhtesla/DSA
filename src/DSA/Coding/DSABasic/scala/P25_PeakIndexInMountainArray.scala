package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P25: PEAK INDEX IN MOUNTAIN ARRAY
 *
 * If the midpoint rises toward its next value, move right; otherwise keep the
 * midpoint on the candidate side. Time: O(log n); space: O(1).
 */
// A Scala `object` gives this method a singleton, static-style home.
object P25_PeakIndexInMountainArray {
  // `def` declares the public peak-search method.
  def peakIndexInMountainArray(nums: Array[Int]): Int = {
    // Mutable `var`s keep the current mountain-search boundaries.
    var start = 0
    var end = nums.length - 1
    while (start < end) {
      // A `val` midpoint is immutable within this iteration.
      val middle = start + (end - start) / 2
      // Array indexing uses parentheses, including nums(middle + 1).
      if (nums(middle) < nums(middle + 1)) {
        start = middle + 1
      } else {
        end = middle
      }
    }
    start
  }

  def main(args: Array[String]): Unit = {
    println(peakIndexInMountainArray(Array(0, 2, 1, 0)))
  }
}
