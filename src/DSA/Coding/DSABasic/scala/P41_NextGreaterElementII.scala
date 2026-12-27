package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P41: NEXT GREATER ELEMENT II
 *
 * Scan twice so the monotonic stack can account for circular wrapping.
 */
// An object is a singleton for this circular-array algorithm.
object P41_NextGreaterElementII {
  // def declares the public method.
  def nextGreaterElements(nums: Array[Int]): Array[Int] = {
    // vals keep the result and mutable stack references fixed.
    val result = Array.fill(nums.length)(-1)
    val stack = scala.collection.mutable.Stack.empty[Int]
    var index = 0
    while (index < nums.length * 2) {
      val value = nums(index % nums.length)
      while (stack.nonEmpty && nums(stack.top) < value)
        result(stack.pop()) = value
      if (index < nums.length) stack.push(index)
      index += 1
    }
    result
  }

  def main(args: Array[String]): Unit =
    println(nextGreaterElements(Array(1, 2, 1)).mkString("[", ", ", "]"))
}
