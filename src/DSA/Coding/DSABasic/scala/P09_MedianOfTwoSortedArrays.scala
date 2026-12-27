package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P09: MEDIAN OF TWO SORTED ARRAYS
 *
 * Combine and sort the arrays, then choose the middle value or average the
 * two middle values. Time: O(n log n); space: O(n).
 */
// `object` provides a single namespace for this public algorithm method.
object P09_MedianOfTwoSortedArrays {
  // `def` declares a method; `Double` is its return type.
  def findMedianSortedArrays(firstArray: Array[Int], secondArray: Array[Int]): Double = {
    // `val` is immutable, so the sorted reference cannot be reassigned.
    val combined = (firstArray ++ secondArray).sorted
    val length = combined.length
    // Array indexing in Scala also uses parentheses, for example combined(mid).
    if (length % 2 == 1) {
      combined(length / 2).toDouble
    } else {
      (combined(length / 2 - 1) + combined(length / 2)) / 2.0
    }
  }

  def main(args: Array[String]): Unit = {
    println(findMedianSortedArrays(Array(1, 3), Array(2)))
  }
}
