package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P21: BINARY SEARCH
 *
 * Compare the target with the midpoint and discard the impossible half.
 * Time: O(log n); space: O(1).
 */
// A singleton Scala `object` exposes the search without an instance.
object P21_BinarySearch {
  // `def` declares the binary-search method.
  def search(nums: Array[Int], target: Int): Int = {
    // These `var`s are the inclusive search boundaries.
    var start = 0
    var end = nums.length - 1
    while (start <= end) {
      // A `val` is immutable, so this midpoint stays fixed for the iteration.
      val middle = start + (end - start) / 2
      // Scala array indexing uses parentheses: nums(middle).
      if (nums(middle) == target) {
        return middle
      } else if (nums(middle) < target) {
        start = middle + 1
      } else {
        end = middle - 1
      }
    }
    -1
  }

  def main(args: Array[String]): Unit = {
    println(search(Array(-1, 0, 3, 5, 9, 12), 9))
  }
}
