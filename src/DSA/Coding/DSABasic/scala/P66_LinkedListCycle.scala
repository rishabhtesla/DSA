package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P66: LINKED LIST CYCLE
 *
 * Floyd's slow and fast pointers meet exactly when a cycle exists.
 * Time: O(n); space: O(1).
 */
object P66_LinkedListCycle {
  def hasCycle(head: ListNode): Boolean = {
    var slow = head
    var fast = head
    while (fast != null && fast.next != null) {
      slow = slow.next
      fast = fast.next.next
      if (slow eq fast) return true
    }
    false
  }

  def main(args: Array[String]): Unit = {
    val node = new ListNode(1)
    node.next = node
    println(hasCycle(node))
  }
}
