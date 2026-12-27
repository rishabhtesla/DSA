package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P62: MERGE TWO SORTED LISTS
 *
 * Merge two sorted linked lists by reusing their existing nodes.
 * Time: O(n); space: O(1).
 */
object P62_MergeTwoSortedLists {
  def mergeTwoLists(firstList: ListNode, secondList: ListNode): ListNode = {
    val dummy = new ListNode()
    var tail = dummy
    var first = firstList
    var second = secondList
    while (first != null && second != null) {
      if (first.value <= second.value) {
        tail.next = first
        first = first.next
      } else {
        tail.next = second
        second = second.next
      }
      tail = tail.next
    }
    tail.next = if (first == null) second else first
    dummy.next
  }

  def main(args: Array[String]): Unit =
    println(mergeTwoLists(new ListNode(1), new ListNode(2)).value)
}
