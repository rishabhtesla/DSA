package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P58: SPIRAL MATRIX II
 *
 * Fill an n by n matrix in clockwise spiral order.
 * Time: O(n²); space: O(n²) for the result.
 */
object P58_SpiralMatrixII {
  def generateMatrix(n: Int): Array[Array[Int]] = {
    val matrix = Array.ofDim[Int](n, n)
    var top = 0
    var bottom = n - 1
    var left = 0
    var right = n - 1
    var value = 1
    while (top <= bottom) {
      for (column <- left to right) {
        matrix(top)(column) = value
        value += 1
      }
      top += 1
      for (row <- top to bottom) {
        matrix(row)(right) = value
        value += 1
      }
      right -= 1
      if (top <= bottom) {
        for (column <- right to left by -1) {
          matrix(bottom)(column) = value
          value += 1
        }
        bottom -= 1
      }
      if (left <= right) {
        for (row <- bottom to top by -1) {
          matrix(row)(left) = value
          value += 1
        }
        left += 1
      }
    }
    matrix
  }

  def main(args: Array[String]): Unit =
    println(generateMatrix(3).map(_.mkString("[", ",", "]")).mkString("[", ",", "]"))
}
