package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P98: MAXIMUM SUBARRAY
 *
 * Kadane's rolling state stores the best sum ending at the current element
 * and the best sum seen anywhere.
 */
object P98_MaximumSubarray {
  def maxSubArray(nums: Array[Int]): Int = {
    var best = nums(0)
    var endingHere = 0
    nums.foreach { value =>
      endingHere = math.max(value, endingHere + value)
      best = math.max(best, endingHere)
    }
    best
  }

  def main(args: Array[String]): Unit =
    println(maxSubArray(Array(-2, 1, -3, 4, -1, 2, 1, -5, 4)))
}
