package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P93: CONVERT SORTED LIST TO BST
 *
 * Copy the sorted list values, then use midpoint recursion as in P90.
 */
object P93_ConvertSortedListToBST {
  def sortedListToBST(head: ListNode): TreeNode = {
    val values = mutable.ArrayBuffer.empty[Int]
    var current = head
    while (current != null) {
      values += current.value
      current = current.next
    }
    build(values, 0, values.length - 1)
  }

  private def build(values: mutable.ArrayBuffer[Int], left: Int, right: Int): TreeNode = {
    // The empty range is the recursion base case.
    if (left > right) return null
    val middle = left + (right - left) / 2
    new TreeNode(
      values(middle),
      build(values, left, middle - 1),
      build(values, middle + 1, right)
    )
  }

  def main(args: Array[String]): Unit =
    println(sortedListToBST(new ListNode(1, new ListNode(2, new ListNode(3)))).value)
}
