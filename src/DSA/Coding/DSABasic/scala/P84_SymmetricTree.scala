package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P84: SYMMETRIC TREE
 *
 * Compare opposite children recursively to check whether the tree is a mirror.
 */
object P84_SymmetricTree {
  def isSymmetric(root: TreeNode): Boolean =
    root == null || same(root.left, root.right)

  private def same(first: TreeNode, second: TreeNode): Boolean = {
    // Both missing nodes match; exactly one missing node does not.
    if (first == null || second == null) return first eq second
    first.value == second.value &&
      same(first.left, second.right) &&
      same(first.right, second.left)
  }

  def main(args: Array[String]): Unit =
    println(isSymmetric(new TreeNode(1)))
}
