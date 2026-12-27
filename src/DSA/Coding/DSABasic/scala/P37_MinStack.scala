package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P37: MIN STACK
 *
 * A parallel stack keeps the minimum at every depth.
 */
// A class creates an instance because each stack must retain its own state.
class P37_MinStack {
  // Stack is a mutable collection: push and pop change its contents.
  // val is an immutable reference to a mutable collection.
  private val values = scala.collection.mutable.Stack.empty[Int]
  private val minimums = scala.collection.mutable.Stack.empty[Int]

  // def declares an operation on the stack instance.
  def push(value: Int): Unit = {
    values.push(value)
    minimums.push(if (minimums.isEmpty) value else value min minimums.top)
  }

  def pop(): Unit = {
    values.pop()
    minimums.pop()
  }

  def top(): Int = values.top

  def getMin(): Int = minimums.top
}

// The companion object is a singleton used for the small runnable example.
object P37_MinStack {
  def main(args: Array[String]): Unit = {
    val stack = new P37_MinStack
    stack.push(2)
    stack.push(1)
    println(stack.getMin())
  }
}
