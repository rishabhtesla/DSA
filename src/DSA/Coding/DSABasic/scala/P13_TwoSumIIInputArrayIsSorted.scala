package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P13: TWO SUM II INPUT ARRAY IS SORTED
 *
 * Move the left pointer up when the sum is too small and the right pointer
 * down when it is too large. Time: O(n); space: O(1).
 */
// A Scala `object` is a singleton and needs no explicit constructor.
object P13_TwoSumIIInputArrayIsSorted {
  // `def` declares this public two-pointer method.
  def twoSum(nums: Array[Int], target: Int): Array[Int] = {
    // Mutable `var`s make the two-pointer movement explicit.
    var left = 0
    var right = nums.length - 1
    while (left < right) {
      // Array indexing uses parentheses in Scala: nums(left).
      // This `val` cannot be reassigned after the sum is calculated.
      val sum = nums(left) + nums(right)
      if (sum == target) {
        return Array(left + 1, right + 1)
      } else if (sum < target) {
        left += 1
      } else {
        right -= 1
      }
    }
    Array.empty[Int]
  }

  def main(args: Array[String]): Unit = {
    println(twoSum(Array(2, 7, 11, 15), 9).mkString("[", ", ", "]"))
  }
}
