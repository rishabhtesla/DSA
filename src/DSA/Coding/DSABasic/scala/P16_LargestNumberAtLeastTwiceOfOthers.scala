package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P16: LARGEST NUMBER AT LEAST TWICE OF OTHERS
 *
 * Track the largest and runner-up indices, then compare their values.
 * Time: O(n); space: O(1).
 */
// Scala's `object` provides the singleton namespace for this method.
object P16_LargestNumberAtLeastTwiceOfOthers {
  // `def` declares the public method.
  def dominantIndex(nums: Array[Int]): Int = {
    // The `var`s track the largest and second-largest positions.
    var largestIndex = 0
    var secondIndex = -1
    for (index <- 1 until nums.length) {
      // Array indexing uses parentheses, for example nums(index).
      if (nums(index) > nums(largestIndex)) {
        secondIndex = largestIndex
        largestIndex = index
      } else if (secondIndex < 0 || nums(index) > nums(secondIndex)) {
        secondIndex = index
      }
    }
    if (secondIndex < 0 || nums(largestIndex) >= 2 * nums(secondIndex)) {
      largestIndex
    } else {
      -1
    }
  }

  def main(args: Array[String]): Unit = {
    println(dominantIndex(Array(3, 6, 1, 0)))
  }
}
