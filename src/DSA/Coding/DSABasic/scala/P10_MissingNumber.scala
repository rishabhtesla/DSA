package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P10: MISSING NUMBER
 *
 * XOR every index and value; equal pairs cancel, leaving the missing number.
 * Time: O(n); space: O(1).
 */
// The Scala singleton `object` replaces Java's class-with-static-method pattern.
object P10_MissingNumber {
  // `def` declares the method that computes the missing value.
  def missingNumber(nums: Array[Int]): Int = {
    // This `var` is updated with XOR as each array position is visited.
    var result = nums.length
    // Scala reads an array element as nums(index), not nums[index].
    for (index <- nums.indices) {
      result = result ^ index ^ nums(index)
    }
    result
  }

  def main(args: Array[String]): Unit = {
    println(missingNumber(Array(3, 0, 1)))
  }
}
