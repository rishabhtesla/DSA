package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P69: DELETE NODE IN A LINKED LIST
 *
 * Copy the successor into the supplied node, then bypass that successor.
 * The supplied node is guaranteed not to be the tail.
 * Time: O(1); space: O(1).
 */
object P69_DeleteNodeInALinkedList {
  def deleteNode(node: ListNode): Unit = {
    node.value = node.next.value
    node.next = node.next.next
  }

  def main(args: Array[String]): Unit = {
    val head = new ListNode(1, new ListNode(2))
    deleteNode(head)
    println(head.value)
  }
}
