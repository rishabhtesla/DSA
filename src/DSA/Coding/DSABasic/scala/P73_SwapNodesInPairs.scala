package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P73: SWAP NODES IN PAIRS
 *
 * Rewire every adjacent pair without changing node values.
 * Time: O(n); space: O(1).
 */
object P73_SwapNodesInPairs {
  def swapPairs(head: ListNode): ListNode = {
    val dummy = new ListNode(0, head)
    var predecessor = dummy
    while (predecessor.next != null && predecessor.next.next != null) {
      val first = predecessor.next
      val second = first.next
      first.next = second.next
      second.next = first
      predecessor.next = second
      predecessor = first
    }
    dummy.next
  }

  def main(args: Array[String]): Unit =
    println(swapPairs(new ListNode(1, new ListNode(2))).value)
}
