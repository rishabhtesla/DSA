package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P19: ROTATE ARRAY
 *
 * Reverse the whole array, then reverse the first k values and the
 * remaining values. This mutates the input in place. Time: O(n); space: O(1).
 */
// A Scala `object` replaces the Java class used only for static methods.
object P19_RotateArray {
  // `def` declares a method; `Unit` means it mutates the input and returns no value.
  def rotate(nums: Array[Int], rotationCount: Int): Unit = {
    // The `var` is normalized so the three reversals use valid ranges.
    var count = rotationCount % nums.length
    rev(nums, 0, nums.length - 1)
    rev(nums, 0, count - 1)
    rev(nums, count, nums.length - 1)
  }

  def rev(nums: Array[Int], leftStart: Int, rightStart: Int): Unit = {
    var left = leftStart
    var right = rightStart
    while (left < right) {
      // Array indexing reads with parentheses and updates with assignment.
      // This `val` keeps the value being swapped immutable.
      val temporary = nums(left)
      nums(left) = nums(right)
      nums(right) = temporary
      left += 1
      right -= 1
    }
  }

  def main(args: Array[String]): Unit = {
    val nums = Array(1, 2, 3, 4, 5, 6, 7)
    rotate(nums, 3)
    println(nums.mkString("[", ", ", "]"))
  }
}
