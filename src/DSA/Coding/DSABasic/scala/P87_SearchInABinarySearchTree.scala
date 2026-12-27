package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P87: SEARCH IN A BINARY SEARCH TREE
 *
 * Use BST ordering to discard one subtree at each step.
 */
object P87_SearchInABinarySearchTree {
  def searchBST(root: TreeNode, value: Int): TreeNode = {
    var current = root
    while (current != null && current.value != value) {
      current = if (value < current.value) current.left else current.right
    }
    current
  }

  def main(args: Array[String]): Unit =
    println(searchBST(new TreeNode(2), 2).value)
}
