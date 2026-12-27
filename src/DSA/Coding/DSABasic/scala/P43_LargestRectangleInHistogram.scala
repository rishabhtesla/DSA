package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P43: LARGEST RECTANGLE IN HISTOGRAM
 *
 * An increasing stack identifies each bar's widest possible rectangle.
 */
// An object is a singleton for this stateless histogram calculation.
object P43_LargestRectangleInHistogram {
  // def declares the public area method.
  def largestRectangleArea(heights: Array[Int]): Int = {
    // val keeps the mutable stack reference fixed while its contents change.
    val stack = scala.collection.mutable.Stack.empty[Int]
    var answer = 0
    var index = 0
    while (index <= heights.length) {
      val height = if (index == heights.length) 0 else heights(index)
      while (stack.nonEmpty && height < heights(stack.top)) {
        val bar = stack.pop()
        val width = if (stack.isEmpty) index else index - stack.top - 1
        answer = answer max (heights(bar) * width)
      }
      stack.push(index)
      index += 1
    }
    answer
  }

  def main(args: Array[String]): Unit =
    println(largestRectangleArea(Array(2, 1, 5, 6, 2, 3)))
}
