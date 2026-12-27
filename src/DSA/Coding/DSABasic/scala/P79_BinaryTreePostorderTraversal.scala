package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P79: BINARY TREE POSTORDER TRAVERSAL
 *
 * Visit left subtree, right subtree, then root.
 */
object P79_BinaryTreePostorderTraversal {
  def postorderTraversal(root: TreeNode): List[Int] = {
    val output = mutable.ListBuffer.empty[Int]
    post(root, output)
    output.toList
  }

  private def post(node: TreeNode, output: mutable.ListBuffer[Int]): Unit = {
    // The null-child base case makes the recursive walk safe at every leaf.
    if (node == null) return
    post(node.left, output)
    post(node.right, output)
    output += node.value
  }

  def main(args: Array[String]): Unit =
    println(postorderTraversal(new TreeNode(1)))
}
