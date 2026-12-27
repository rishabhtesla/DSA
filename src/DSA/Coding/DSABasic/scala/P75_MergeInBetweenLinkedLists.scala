package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P75: MERGE IN BETWEEN LINKED LISTS
 *
 * Replace nodes from startIndex through endIndex in list1 with list2.
 * Time: O(n); space: O(1).
 */
object P75_MergeInBetweenLinkedLists {
  def mergeInBetween(
      list1: ListNode,
      startIndex: Int,
      endIndex: Int,
      list2: ListNode
  ): ListNode = {
    var beforeRange = list1
    for (_ <- 1 until startIndex) beforeRange = beforeRange.next
    var afterRange = beforeRange
    for (_ <- startIndex to endIndex) afterRange = afterRange.next
    beforeRange.next = list2
    var list2Tail = list2
    while (list2Tail.next != null) list2Tail = list2Tail.next
    list2Tail.next = afterRange.next
    list1
  }

  def main(args: Array[String]): Unit = {
    val list1 = new ListNode(0, new ListNode(1, new ListNode(2)))
    println(mergeInBetween(list1, 1, 1, new ListNode(9)).next.value)
  }
}
