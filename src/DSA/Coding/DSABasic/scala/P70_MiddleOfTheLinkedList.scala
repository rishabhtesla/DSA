package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P70: MIDDLE OF THE LINKED LIST
 *
 * The slow pointer moves one node while fast moves two, yielding the second
 * middle node for an even-length list.
 * Time: O(n); space: O(1).
 */
object P70_MiddleOfTheLinkedList {
  def middleNode(head: ListNode): ListNode = {
    var slow = head
    var fast = head
    while (fast != null && fast.next != null) {
      slow = slow.next
      fast = fast.next.next
    }
    slow
  }

  def main(args: Array[String]): Unit =
    println(middleNode(new ListNode(1, new ListNode(2))).value)
}
