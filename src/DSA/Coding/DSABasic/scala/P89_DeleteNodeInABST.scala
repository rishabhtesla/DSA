package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P89: DELETE NODE IN ABST
 *
 * Replace a two-child node with its inorder successor, then remove that
 * successor from the right subtree.
 */
object P89_DeleteNodeInABST {
  def deleteNode(root: TreeNode, key: Int): TreeNode = {
    if (root == null) return null
    if (key < root.value) root.left = deleteNode(root.left, key)
    else if (key > root.value) root.right = deleteNode(root.right, key)
    else {
      if (root.left == null) return root.right
      if (root.right == null) return root.left
      var successor = root.right
      while (successor.left != null) successor = successor.left
      // TreeNode fields are mutable, so copy the successor value in place.
      root.value = successor.value
      root.right = deleteNode(root.right, successor.value)
    }
    root
  }

  def main(args: Array[String]): Unit =
    println(deleteNode(new TreeNode(1), 1))
}
