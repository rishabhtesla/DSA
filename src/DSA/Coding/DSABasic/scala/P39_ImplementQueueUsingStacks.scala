package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P39: IMPLEMENT QUEUE USING STACKS
 *
 * Values move lazily to the output stack, which reverses them into FIFO order.
 */
// A class is appropriate because each queue needs independent mutable state.
class P39_ImplementQueueUsingStacks {
  // val holds mutable stacks whose contents change as values move.
  private val input = scala.collection.mutable.Stack.empty[Int]
  private val output = scala.collection.mutable.Stack.empty[Int]

  // def declares the queue operation.
  def push(value: Int): Unit = input.push(value)

  private def move(): Unit = {
    if (output.isEmpty) {
      while (input.nonEmpty) output.push(input.pop())
    }
  }

  def pop(): Int = {
    move()
    output.pop()
  }

  def peek(): Int = {
    move()
    output.top
  }

  def empty(): Boolean = input.isEmpty && output.isEmpty
}

// The companion object is a singleton containing the runnable example.
object P39_ImplementQueueUsingStacks {
  def main(args: Array[String]): Unit = {
    val queue = new P39_ImplementQueueUsingStacks
    queue.push(1)
    queue.push(2)
    println(queue.peek())
  }
}
