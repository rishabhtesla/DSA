package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P71: PALINDROME LINKED LIST
 *
 * Copy values into an array and compare symmetric positions.
 * Time: O(n); space: O(n).
 */
object P71_PalindromeLinkedList {
  def isPalindrome(head: ListNode): Boolean = {
    val values = scala.collection.mutable.ArrayBuffer.empty[Int]
    var current = head
    while (current != null) {
      values += current.value
      current = current.next
    }
    var left = 0
    var right = values.length - 1
    while (left < right) {
      if (values(left) != values(right)) return false
      left += 1
      right -= 1
    }
    true
  }

  def main(args: Array[String]): Unit =
    println(isPalindrome(new ListNode(1, new ListNode(1))))
}
