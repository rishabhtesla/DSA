package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P59: SEARCH A 2D MATRIX
 *
 * Treat the globally ordered matrix as one sorted flat array.
 * Time: O(log(rows * columns)); space: O(1).
 */
object P59_SearchA2DMatrix {
  def searchMatrix(matrix: Array[Array[Int]], target: Int): Boolean = {
    val columns = matrix(0).length
    var low = 0
    var high = matrix.length * columns - 1
    while (low <= high) {
      val middle = low + (high - low) / 2
      val value = matrix(middle / columns)(middle % columns)
      if (value == target) return true
      if (value < target) low = middle + 1
      else high = middle - 1
    }
    false
  }

  def main(args: Array[String]): Unit =
    println(searchMatrix(Array(Array(1, 3, 5), Array(7, 9, 11)), 9))
}
