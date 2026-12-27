package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P65: INTERSECTION OF TWO LINKED LISTS
 *
 * Switch each pointer to the other head at the end, equalizing path lengths.
 * Intersection is by node reference, not by node value.
 * Time: O(n); space: O(1).
 */
object P65_IntersectionOfTwoLinkedLists {
  def getIntersectionNode(firstHead: ListNode, secondHead: ListNode): ListNode = {
    var first = firstHead
    var second = secondHead
    while (first ne second) {
      first = if (first == null) secondHead else first.next
      second = if (second == null) firstHead else second.next
    }
    first
  }

  def main(args: Array[String]): Unit = {
    val shared = new ListNode(7)
    println(getIntersectionNode(shared, shared).value)
  }
}
