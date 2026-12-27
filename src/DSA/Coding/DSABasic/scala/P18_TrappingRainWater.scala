package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P18: TRAPPING RAIN WATER
 *
 * Two pointers maintain the highest wall seen from each side. Process the
 * side with the lower current wall. Time: O(n); space: O(1).
 */
// `object` creates the singleton used to call this static-style method.
object P18_TrappingRainWater {
  // `def` declares the public water-counting method.
  def trap(heights: Array[Int]): Int = {
    // The `var`s are mutable pointers, wall maxima, and accumulated water.
    var left = 0
    var right = heights.length - 1
    var leftMax = 0
    var rightMax = 0
    var trapped = 0
    while (left < right) {
      // Scala array indexing is written heights(left), not heights[left].
      if (heights(left) < heights(right)) {
        leftMax = math.max(leftMax, heights(left))
        trapped += leftMax - heights(left)
        left += 1
      } else {
        rightMax = math.max(rightMax, heights(right))
        trapped += rightMax - heights(right)
        right -= 1
      }
    }
    trapped
  }

  def main(args: Array[String]): Unit = {
    println(trap(Array(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1)))
  }
}
