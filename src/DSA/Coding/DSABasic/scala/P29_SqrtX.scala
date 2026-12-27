package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P29: SQRT X
 *
 * Binary search returns floor(sqrt(x)) without a square-root library.
 */
// An object provides a singleton home for this stateless algorithm.
object P29_SqrtX {
  // def declares the public square-root method.
  def mySqrt(x: Int): Int = {
    // var lets the binary-search boundaries change as the search narrows.
    var start = 0L
    var end = x.toLong
    while (start <= end) {
      val mid = (start + end) / 2
      if (mid * mid <= x) start = mid + 1
      else end = mid - 1
    }
    end.toInt
  }

  def main(args: Array[String]): Unit =
    println(mySqrt(8))
}
