package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P94: BALANCE BST
 *
 * Inorder traversal gives sorted values; midpoint recursion rebuilds the tree.
 */
object P94_BalanceBST {
  def balanceBST(root: TreeNode): TreeNode = {
    val values = mutable.ListBuffer.empty[Int]
    in(root, values)
    build(values, 0, values.length - 1)
  }

  private def in(node: TreeNode, values: mutable.ListBuffer[Int]): Unit = {
    // Recursively collect left values, root, then right values.
    if (node == null) return
    in(node.left, values)
    values += node.value
    in(node.right, values)
  }

  private def build(values: mutable.ListBuffer[Int], left: Int, right: Int): TreeNode = {
    if (left > right) return null
    val middle = left + (right - left) / 2
    new TreeNode(
      values(middle),
      build(values, left, middle - 1),
      build(values, middle + 1, right)
    )
  }

  def main(args: Array[String]): Unit =
    println(balanceBST(new TreeNode(1)).value)
}
