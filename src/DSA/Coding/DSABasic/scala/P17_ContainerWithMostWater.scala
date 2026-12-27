package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P17: CONTAINER WITH MOST WATER
 *
 * Start at both ends and discard the shorter wall after each area
 * calculation. Time: O(n); space: O(1).
 */
// An `object` is a single reusable holder for the public algorithm.
object P17_ContainerWithMostWater {
  // `def` declares the method and its integer return type.
  def maxArea(heights: Array[Int]): Int = {
    // Mutable `var`s represent the two pointers and best area.
    var left = 0
    var right = heights.length - 1
    var best = 0
    while (left < right) {
      // Array elements are accessed with parentheses in Scala.
      // This `val` stores one immutable area calculation.
      val area = math.min(heights(left), heights(right)) * (right - left)
      best = math.max(best, area)
      if (heights(left) < heights(right)) {
        left += 1
      } else {
        right -= 1
      }
    }
    best
  }

  def main(args: Array[String]): Unit = {
    println(maxArea(Array(1, 8, 6, 2, 5, 4, 8, 3, 7)))
  }
}
