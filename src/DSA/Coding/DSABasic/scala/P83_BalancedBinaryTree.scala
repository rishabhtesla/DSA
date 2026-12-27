package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P83: BALANCED BINARY TREE
 *
 * Return -1 from a subtree as soon as it is unbalanced, avoiding rescans.
 */
object P83_BalancedBinaryTree {
  def isBalanced(root: TreeNode): Boolean = height(root) >= 0

  private def height(node: TreeNode): Int = {
    // Null children have height zero, which is the recursion base case.
    if (node == null) return 0
    val leftHeight = height(node.left)
    val rightHeight = height(node.right)
    if (leftHeight < 0 || rightHeight < 0 ||
        math.abs(leftHeight - rightHeight) > 1) -1
    else 1 + math.max(leftHeight, rightHeight)
  }

  def main(args: Array[String]): Unit =
    println(isBalanced(new TreeNode(1)))
}
