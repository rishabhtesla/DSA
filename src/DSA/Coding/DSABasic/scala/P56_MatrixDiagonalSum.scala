package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P56: MATRIX DIAGONAL SUM
 *
 * Sum both diagonals of a square matrix without double-counting its center.
 * Time: O(n); space: O(1).
 */
object P56_MatrixDiagonalSum {
  def diagonalSum(matrix: Array[Array[Int]]): Int = {
    val n = matrix.length
    var sum = 0
    for (row <- 0 until n)
      sum += matrix(row)(row) + matrix(row)(n - 1 - row)
    if (n % 2 == 1) sum -= matrix(n / 2)(n / 2)
    sum
  }

  def main(args: Array[String]): Unit =
    println(diagonalSum(Array(Array(1, 2, 3), Array(4, 5, 6), Array(7, 8, 9))))
}
