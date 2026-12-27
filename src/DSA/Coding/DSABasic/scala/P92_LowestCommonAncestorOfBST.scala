package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P92: LOWEST COMMON ANCESTOR OF BST
 *
 * The first node between the target values is their lowest common ancestor.
 */
object P92_LowestCommonAncestorOfBST {
  def lowestCommonAncestor(
      root: TreeNode,
      firstNode: TreeNode,
      secondNode: TreeNode
  ): TreeNode = {
    var current = root
    while (current != null) {
      if (firstNode.value < current.value && secondNode.value < current.value)
        current = current.left
      else if (firstNode.value > current.value && secondNode.value > current.value)
        current = current.right
      else return current
    }
    null
  }

  def main(args: Array[String]): Unit =
    println(lowestCommonAncestor(
      new TreeNode(2, new TreeNode(1), new TreeNode(3)),
      new TreeNode(1),
      new TreeNode(3)
    ).value)
}
