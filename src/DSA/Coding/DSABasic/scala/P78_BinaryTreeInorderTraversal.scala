package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P78: BINARY TREE INORDER TRAVERSAL
 *
 * Visit left subtree, root, then right subtree.
 */
object P78_BinaryTreeInorderTraversal {
  def inorderTraversal(root: TreeNode): List[Int] = {
    val output = mutable.ListBuffer.empty[Int]
    in(root, output)
    output.toList
  }

  private def in(node: TreeNode, output: mutable.ListBuffer[Int]): Unit = {
    // Recursion stops at a missing child before reading its fields.
    if (node == null) return
    in(node.left, output)
    output += node.value
    in(node.right, output)
  }

  def main(args: Array[String]): Unit =
    println(inorderTraversal(new TreeNode(1)))
}
