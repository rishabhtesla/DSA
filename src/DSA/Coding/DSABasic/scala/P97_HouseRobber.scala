package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P97: HOUSE ROBBER
 *
 * For each house, choose the best of skipping it or robbing it with the
 * best total from two houses earlier.
 */
object P97_HouseRobber {
  def rob(nums: Array[Int]): Int = {
    var twoBack = 0
    var oneBack = 0
    nums.foreach { amount =>
      // These two variables are the complete rolling DP state.
      val previous = oneBack
      oneBack = math.max(oneBack, twoBack + amount)
      twoBack = previous
    }
    oneBack
  }

  def main(args: Array[String]): Unit =
    println(rob(Array(2, 7, 9, 3, 1)))
}
