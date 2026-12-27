package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P60: ROTATE IMAGE
 *
 * Transpose a square matrix and reverse each row to rotate it clockwise.
 * Time: O(n²); space: O(1).
 */
object P60_RotateImage {
  def rotate(matrix: Array[Array[Int]]): Unit = {
    val n = matrix.length
    for {
      row <- 0 until n
      column <- row until n
    } {
      val saved = matrix(row)(column)
      matrix(row)(column) = matrix(column)(row)
      matrix(column)(row) = saved
    }
    for (row <- matrix) {
      var left = 0
      var right = n - 1
      while (left < right) {
        val saved = row(left)
        row(left) = row(right)
        row(right) = saved
        left += 1
        right -= 1
      }
    }
  }

  def main(args: Array[String]): Unit = {
    val matrix = Array(Array(1, 2), Array(3, 4))
    rotate(matrix)
    println(matrix.map(_.mkString("[", ",", "]")).mkString("[", ",", "]"))
  }
}
