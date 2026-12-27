package DSA.Coding.DSABasic.scala

import scala.collection.mutable
import scala.math.Ordered.orderingToOrdered

/*
 * DSA BASIC P76: MERGE K SORTED LISTS
 *
 * Keep the first unmerged node from every list in a min-heap.  Each time a
 * node is removed, its successor becomes the next candidate.
 */
object P76_MergeKSortedLists {
  def mergeKLists(lists: Array[ListNode]): ListNode = {
    // Ordering describes heap priority; reverse makes PriorityQueue a min-heap.
    val queue = mutable.PriorityQueue.empty[ListNode](using Ordering.by[ListNode, Int](_.value).reverse)

    lists.foreach(node => if (node != null) queue.enqueue(node))

    val dummy = new ListNode()
    var tail = dummy
    while (queue.nonEmpty) {
      val node = queue.dequeue()
      // The nodes themselves are mutable, so link the existing node in place.
      tail.next = node
      tail = node
      if (node.next != null) queue.enqueue(node.next)
    }
    dummy.next
  }

  def main(args: Array[String]): Unit =
    println(mergeKLists(Array(new ListNode(1), new ListNode(2))).value)
}
