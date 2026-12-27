package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P57: TRANSPOSE MATRIX
 *
 * Return the transpose of a rectangular matrix.
 * Time: O(rows * columns); space: O(rows * columns) for the result.
 */
object P57_TransposeMatrix {
  def transpose(matrix: Array[Array[Int]]): Array[Array[Int]] = {
    val result = Array.ofDim[Int](matrix(0).length, matrix.length)
    for {
      row <- matrix.indices
      column <- matrix(0).indices
    } result(column)(row) = matrix(row)(column)
    result
  }

  def main(args: Array[String]): Unit =
    println(transpose(Array(Array(1, 2, 3), Array(4, 5, 6))).map(_.mkString("[", ",", "]")).mkString("[", ",", "]"))
}
