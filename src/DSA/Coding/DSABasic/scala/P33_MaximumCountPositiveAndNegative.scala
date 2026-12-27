package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P33: MAXIMUM COUNT POSITIVE AND NEGATIVE
 *
 * Count both signs and return the larger count, ignoring zero.
 */
// An object is a singleton for this stateless counting solution.
object P33_MaximumCountPositiveAndNegative {
  // def declares the public counting method.
  def maximumCount(nums: Array[Int]): Int = {
    // var allows the two counters to be incremented during the scan.
    var positive = 0
    var negative = 0
    nums.foreach { value =>
      if (value > 0) positive += 1
      else if (value < 0) negative += 1
    }
    positive max negative
  }

  def main(args: Array[String]): Unit =
    println(maximumCount(Array(-2, -1, -1, 1, 2, 3)))
}
