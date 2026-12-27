package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P81: BINARY TREE ZIGZAG LEVEL ORDER TRAVERSAL
 *
 * Breadth-first traversal still uses a queue; reverse every other level.
 */
object P81_BinaryTreeZigzagLevelOrderTraversal {
  def zigzagLevelOrder(root: TreeNode): List[List[Int]] = {
    val output = mutable.ListBuffer.empty[List[Int]]
    if (root == null) return output.toList

    val queue = mutable.Queue.empty[TreeNode]
    queue.enqueue(root)
    var reverse = false
    while (queue.nonEmpty) {
      val level = mutable.ListBuffer.empty[Int]
      val nodesThisLevel = queue.size
      for (_ <- 0 until nodesThisLevel) {
        val node = queue.dequeue()
        level += node.value
        if (node.left != null) queue.enqueue(node.left)
        if (node.right != null) queue.enqueue(node.right)
      }
      output += (if (reverse) level.toList.reverse else level.toList)
      reverse = !reverse
    }
    output.toList
  }

  def main(args: Array[String]): Unit =
    println(zigzagLevelOrder(new TreeNode(1)))
}
