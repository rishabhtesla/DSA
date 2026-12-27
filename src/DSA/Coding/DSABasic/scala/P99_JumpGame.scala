package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P99: JUMP GAME
 *
 * Track the farthest index reachable from all positions visited so far.
 */
object P99_JumpGame {
  def canJump(nums: Array[Int]): Boolean = {
    var reach = 0
    var index = 0
    while (index < nums.length && index <= reach) {
      reach = math.max(reach, index + nums(index))
      index += 1
    }
    reach >= nums.length - 1
  }

  def main(args: Array[String]): Unit =
    println(canJump(Array(2, 3, 1, 1, 4)))
}
