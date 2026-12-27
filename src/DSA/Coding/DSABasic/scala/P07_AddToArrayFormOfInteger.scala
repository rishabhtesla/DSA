package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P07: ADD TO ARRAY FORM OF INTEGER
 *
 * Add from the least-significant ends, carrying through k. The result is
 * prepended as each digit is computed. Time: O(n); space: O(n).
 */
// This singleton `object` is the Scala home for the algorithm.
object P07_AddToArrayFormOfInteger {
  // `def` declares the public method and its result type.
  def addToArrayForm(nums: Array[Int], k: Int): List[Int] = {
    // `var` values are changed while the carry moves from right to left.
    var index = nums.length - 1
    var carry = k
    var result = List.empty[Int]
    while (index >= 0 || carry > 0) {
      if (index >= 0) {
        // Scala reads an array element with parentheses: nums(index).
        carry += nums(index)
        index -= 1
      }
      result = (carry % 10) :: result
      carry /= 10
    }
    result
  }

  def main(args: Array[String]): Unit = {
    println(addToArrayForm(Array(1, 2, 0, 0), 34))
  }
}
