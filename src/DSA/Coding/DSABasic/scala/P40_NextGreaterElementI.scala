package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P40: NEXT GREATER ELEMENT I
 *
 * A decreasing monotonic stack resolves values when a larger value arrives.
 */
// An object is a singleton, so this stateless method needs no instance.
object P40_NextGreaterElementI {
  // def declares the public next-greater lookup.
  def nextGreaterElement(findNums: Array[Int], nums: Array[Int]): Array[Int] = {
    // vals keep references fixed; the map and stack themselves are mutable.
    val next = scala.collection.mutable.Map.empty[Int, Int]
    val stack = scala.collection.mutable.Stack.empty[Int]
    nums.foreach { value =>
      while (stack.nonEmpty && stack.top < value) next.update(stack.pop(), value)
      stack.push(value)
    }
    findNums.map(value => next.getOrElse(value, -1))
  }

  def main(args: Array[String]): Unit =
    println(nextGreaterElement(Array(4, 1, 2), Array(1, 3, 4, 2)).mkString("[", ", ", "]"))
}
