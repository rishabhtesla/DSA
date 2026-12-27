package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P61: REVERSE LINKED LIST
 *
 * Reverse the links of a singly linked list in place.
 * Time: O(n); space: O(1).
 */
object P61_ReverseLinkedList {
  def reverseList(head: ListNode): ListNode = {
    var current = head
    var previous: ListNode = null
    while (current != null) {
      val following = current.next
      current.next = previous
      previous = current
      current = following
    }
    previous
  }

  def main(args: Array[String]): Unit = {
    val head = new ListNode(1, new ListNode(2))
    println(reverseList(head).value)
  }
}
