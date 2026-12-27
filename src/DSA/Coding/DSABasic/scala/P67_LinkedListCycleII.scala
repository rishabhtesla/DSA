package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P67: LINKED LIST CYCLE II
 *
 * After a Floyd meeting, reset one pointer to the head; their next meeting is
 * the cycle entry.
 * Time: O(n); space: O(1).
 */
object P67_LinkedListCycleII {
  def detectCycle(head: ListNode): ListNode = {
    var slow = head
    var fast = head
    while (fast != null && fast.next != null) {
      slow = slow.next
      fast = fast.next.next
      if (slow eq fast) {
        slow = head
        while (slow ne fast) {
          slow = slow.next
          fast = fast.next
        }
        return slow
      }
    }
    null
  }

  def main(args: Array[String]): Unit =
    println(detectCycle(null))
}
