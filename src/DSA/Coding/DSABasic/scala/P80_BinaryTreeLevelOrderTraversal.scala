package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P80: BINARY TREE LEVEL ORDER TRAVERSAL
 *
 * A queue makes breadth-first traversal visit one tree depth at a time.
 */
object P80_BinaryTreeLevelOrderTraversal {
  def levelOrder(root: TreeNode): List[List[Int]] = {
    val output = mutable.ListBuffer.empty[List[Int]]
    if (root == null) return output.toList

    val queue = mutable.Queue.empty[TreeNode]
    queue.enqueue(root)
    while (queue.nonEmpty) {
      val level = mutable.ListBuffer.empty[Int]
      // Capture the current queue size so children belong to the next level.
      val nodesThisLevel = queue.size
      for (_ <- 0 until nodesThisLevel) {
        val node = queue.dequeue()
        level += node.value
        if (node.left != null) queue.enqueue(node.left)
        if (node.right != null) queue.enqueue(node.right)
      }
      output += level.toList
    }
    output.toList
  }

  def main(args: Array[String]): Unit =
    println(levelOrder(new TreeNode(1)))
}
