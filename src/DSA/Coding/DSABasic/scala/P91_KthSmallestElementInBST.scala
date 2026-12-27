package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P91: KTH SMALLEST ELEMENT IN BST
 *
 * Iterative inorder traversal visits BST values in sorted order.
 */
object P91_KthSmallestElementInBST {
  def kthSmallest(root: TreeNode, k: Int): Int = {
    val stack = mutable.Stack.empty[TreeNode]
    var current = root
    var remaining = k
    while (true) {
      while (current != null) {
        stack.push(current)
        current = current.left
      }
      current = stack.pop()
      remaining -= 1
      if (remaining == 0) return current.value
      current = current.right
    }
    0 // Unreachable for the stated contract, which guarantees a valid k.
  }

  def main(args: Array[String]): Unit =
    println(kthSmallest(new TreeNode(2, new TreeNode(1), new TreeNode(3)), 1))
}
