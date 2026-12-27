package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P100: BEST TIME TO BUY AND SELL STOCK
 *
 * Keep the lowest earlier price and the best profit as a rolling DP state.
 */
object P100_BestTimeToBuyAndSellStock {
  def maxProfit(nums: Array[Int]): Int = {
    var minimum = Int.MaxValue
    var answer = 0
    nums.foreach { price =>
      minimum = math.min(minimum, price)
      answer = math.max(answer, price - minimum)
    }
    answer
  }

  def main(args: Array[String]): Unit =
    println(maxProfit(Array(7, 1, 5, 3, 6, 4)))
}
