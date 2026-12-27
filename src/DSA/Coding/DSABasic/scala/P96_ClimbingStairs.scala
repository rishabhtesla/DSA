package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P96: CLIMBING STAIRS
 *
 * Keep only the two previous recurrence values: ways(n)=ways(n-1)+ways(n-2).
 */
object P96_ClimbingStairs {
  def climbStairs(n: Int): Int = {
    var previous = 1
    var current = 1
    // Rolling DP state avoids storing an array of all earlier answers.
    for (_ <- 0 until n) {
      val next = previous + current
      previous = current
      current = next
    }
    previous
  }

  def main(args: Array[String]): Unit =
    println(climbStairs(3))
}
