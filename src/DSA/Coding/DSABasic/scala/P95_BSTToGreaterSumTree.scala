package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P95: BST TO GREATER SUM TREE
 *
 * Reverse inorder visits values from greatest to smallest while a running sum
 * is stored and each mutable node is updated.
 */
object P95_BSTToGreaterSumTree {
  private var sum = 0

  def bstToGst(root: TreeNode): TreeNode = {
    sum = 0
    go(root)
    root
  }

  private def go(node: TreeNode): Unit = {
    // Null is the recursion base case; there is no value to add.
    if (node == null) return
    go(node.right)
    sum += node.value
    node.value = sum
    go(node.left)
  }

  def main(args: Array[String]): Unit =
    println(bstToGst(new TreeNode(1)).value)
}
