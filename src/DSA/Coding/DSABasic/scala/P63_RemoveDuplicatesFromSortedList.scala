package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P63: REMOVE DUPLICATES FROM SORTED LIST
 *
 * Collapse each repeated value to one node in place.
 * Time: O(n); space: O(1).
 */
object P63_RemoveDuplicatesFromSortedList {
  def deleteDuplicates(head: ListNode): ListNode = {
    var current = head
    while (current != null && current.next != null) {
      if (current.value == current.next.value) current.next = current.next.next
      else current = current.next
    }
    head
  }

  def main(args: Array[String]): Unit =
    println(deleteDuplicates(new ListNode(1, new ListNode(1))).value)
}
