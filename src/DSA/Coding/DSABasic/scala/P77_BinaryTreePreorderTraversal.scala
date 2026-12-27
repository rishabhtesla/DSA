package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P77: BINARY TREE PREORDER TRAVERSAL
 *
 * Visit root, left subtree, then right subtree.
 */
object P77_BinaryTreePreorderTraversal {
  def preorderTraversal(root: TreeNode): List[Int] = {
    val output = mutable.ListBuffer.empty[Int]
    pre(root, output)
    output.toList
  }

  private def pre(node: TreeNode, output: mutable.ListBuffer[Int]): Unit = {
    // A null child is the recursion base case: there is nothing to visit.
    if (node == null) return
    output += node.value
    pre(node.left, output)
    pre(node.right, output)
  }

  def main(args: Array[String]): Unit =
    println(preorderTraversal(new TreeNode(1)))
}
