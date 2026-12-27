package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P82: MAXIMUM DEPTH OF BINARY TREE
 *
 * Return the number of nodes on the longest root-to-leaf path.
 */
object P82_MaximumDepthOfBinaryTree {
  def maxDepth(root: TreeNode): Int =
    if (root == null) 0
    else 1 + math.max(maxDepth(root.left), maxDepth(root.right))

  def main(args: Array[String]): Unit =
    println(maxDepth(new TreeNode(1)))
}
