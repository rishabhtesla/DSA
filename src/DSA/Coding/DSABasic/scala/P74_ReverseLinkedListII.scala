package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P74: REVERSE LINKED LIST II
 *
 * Repeatedly move the node after the reversed segment to the segment front.
 * Positions are one-based and inclusive.
 * Time: O(n); space: O(1).
 */
object P74_ReverseLinkedListII {
  def reverseBetween(head: ListNode, leftPosition: Int, rightPosition: Int): ListNode = {
    val dummy = new ListNode(0, head)
    var prefixTail = dummy
    for (_ <- 1 until leftPosition) prefixTail = prefixTail.next
    val segmentTail = prefixTail.next
    for (_ <- 0 until rightPosition - leftPosition) {
      val moved = segmentTail.next
      segmentTail.next = moved.next
      moved.next = prefixTail.next
      prefixTail.next = moved
    }
    dummy.next
  }

  def main(args: Array[String]): Unit =
    println(reverseBetween(new ListNode(1, new ListNode(2)), 1, 2).value)
}
