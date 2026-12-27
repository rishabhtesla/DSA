package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P64: REMOVE DUPLICATES FROM SORTED LIST II
 *
 * Remove every value that occurs more than once from a sorted list.
 * Time: O(n); space: O(1).
 */
object P64_RemoveDuplicatesFromSortedListII {
  def deleteDuplicates(head: ListNode): ListNode = {
    val dummy = new ListNode(0, head)
    var previous = dummy
    var current = head
    while (current != null) {
      if (current.next != null && current.value == current.next.value) {
        val duplicateValue = current.value
        while (current != null && current.value == duplicateValue)
          current = current.next
        previous.next = current
      } else {
        previous = current
        current = current.next
      }
    }
    dummy.next
  }

  def main(args: Array[String]): Unit =
    println(deleteDuplicates(new ListNode(1, new ListNode(1, new ListNode(2)))).value)
}
