package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P38: IMPLEMENT STACK USING QUEUES
 *
 * Rotating a queue after each push makes its front the stack top.
 */
// A class keeps one queue per stack instance.
class P38_ImplementStackUsingQueues {
  // Queue is a mutable FIFO collection used to implement the LIFO API.
  // val fixes the reference while the mutable queue contents change.
  private val queue = scala.collection.mutable.Queue.empty[Int]

  // def declares the stack operation.
  def push(value: Int): Unit = {
    queue.enqueue(value)
    var index = 1
    while (index < queue.size) {
      queue.enqueue(queue.dequeue())
      index += 1
    }
  }

  def pop(): Int = queue.dequeue()

  def top(): Int = queue.front

  def empty(): Boolean = queue.isEmpty
}

// This companion object supplies a small main example.
object P38_ImplementStackUsingQueues {
  def main(args: Array[String]): Unit = {
    val stack = new P38_ImplementStackUsingQueues
    stack.push(1)
    stack.push(2)
    println(stack.pop())
  }
}
