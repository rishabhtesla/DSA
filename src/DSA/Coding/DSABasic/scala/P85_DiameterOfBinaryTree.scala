package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P85: DIAMETER OF BINARY TREE
 *
 * Postorder height calculation supplies the longest downward arm at each node.
 */
object P85_DiameterOfBinaryTree {
  private var best = 0

  def diameterOfBinaryTree(root: TreeNode): Int = {
    best = 0
    diameter(root)
    best
  }

  private def diameter(node: TreeNode): Int = {
    // A missing child contributes zero edges to a path.
    if (node == null) return 0
    val leftHeight = diameter(node.left)
    val rightHeight = diameter(node.right)
    best = math.max(best, leftHeight + rightHeight)
    1 + math.max(leftHeight, rightHeight)
  }

  def main(args: Array[String]): Unit =
    println(diameterOfBinaryTree(new TreeNode(1)))
}
