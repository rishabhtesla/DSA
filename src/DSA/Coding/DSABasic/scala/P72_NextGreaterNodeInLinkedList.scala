package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P72: NEXT GREATER NODE IN LINKED LIST
 *
 * Resolve smaller pending values with a decreasing index stack.
 * Time: O(n); space: O(n).
 */
object P72_NextGreaterNodeInLinkedList {
  def nextLargerNodes(head: ListNode): Array[Int] = {
    val values = mutable.ArrayBuffer.empty[Int]
    var current = head
    while (current != null) {
      values += current.value
      current = current.next
    }
    val result = Array.fill(values.length)(0)
    // The mutable Stack stores indexes whose next greater value is unresolved.
    val pending = mutable.Stack.empty[Int]
    for (index <- values.indices) {
      while (pending.nonEmpty && values(pending.top) < values(index))
        result(pending.pop()) = values(index)
      pending.push(index)
    }
    result
  }

  def main(args: Array[String]): Unit =
    println(nextLargerNodes(new ListNode(2, new ListNode(1, new ListNode(5)))).mkString("[", ",", "]"))
}
