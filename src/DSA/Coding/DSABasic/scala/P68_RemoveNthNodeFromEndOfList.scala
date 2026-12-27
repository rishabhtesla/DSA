package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P68: REMOVE NTH NODE FROM END OF LIST
 *
 * Keep the fast pointer n nodes ahead so the slow pointer reaches the
 * predecessor of the node to remove.
 * Time: O(n); space: O(1).
 */
object P68_RemoveNthNodeFromEndOfList {
  def removeNthFromEnd(head: ListNode, n: Int): ListNode = {
    val dummy = new ListNode(0, head)
    var fast = dummy
    var steps = 0
    while (steps < n) {
      fast = fast.next
      steps += 1
    }
    var slow = dummy
    while (fast.next != null) {
      fast = fast.next
      slow = slow.next
    }
    slow.next = slow.next.next
    dummy.next
  }

  def main(args: Array[String]): Unit =
    println(removeNthFromEnd(new ListNode(1, new ListNode(2)), 1).value)
}
