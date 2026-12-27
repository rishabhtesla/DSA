package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P88: INSERT INTO A BINARY SEARCH TREE
 *
 * Follow comparisons to a null child, then attach a new mutable node there.
 */
object P88_InsertIntoABinarySearchTree {
  def insertIntoBST(root: TreeNode, value: Int): TreeNode = {
    if (root == null) return new TreeNode(value)
    // Assigning child links mutates the existing tree while recursion returns.
    if (value < root.value) root.left = insertIntoBST(root.left, value)
    else root.right = insertIntoBST(root.right, value)
    root
  }

  def main(args: Array[String]): Unit =
    println(insertIntoBST(new TreeNode(2), 1).left.value)
}
