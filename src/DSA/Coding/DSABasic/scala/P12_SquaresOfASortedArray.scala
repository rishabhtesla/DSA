package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P12: SQUARES OF A SORTED ARRAY
 *
 * Compare absolute values at both ends and fill the result from right to
 * left. Time: O(n); space: O(n) for the returned array.
 */
// This `object` groups the stateless algorithm and its small example.
object P12_SquaresOfASortedArray {
  // `def` declares the method and its returned array type.
  def sortedSquares(nums: Array[Int]): Array[Int] = {
    // A `val` reference stays fixed while the returned array is filled.
    val result = Array.ofDim[Int](nums.length)
    // These `var`s are the two moving input pointers and output position.
    var left = 0
    var right = nums.length - 1
    var writeIndex = right
    while (left <= right) {
      val leftAbs = math.abs(nums(left))
      val rightAbs = math.abs(nums(right))
      // Scala array indexing and updating both use parentheses.
      if (leftAbs > rightAbs) {
        result(writeIndex) = leftAbs * leftAbs
        left += 1
      } else {
        result(writeIndex) = rightAbs * rightAbs
        right -= 1
      }
      writeIndex -= 1
    }
    result
  }

  def main(args: Array[String]): Unit = {
    println(sortedSquares(Array(-4, -1, 0, 3, 10)).mkString("[", ", ", "]"))
  }
}
