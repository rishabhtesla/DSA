package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P86: BINARY TREE RIGHT SIDE VIEW
 *
 * The final node removed from each breadth-first level is visible from the
 * right side.
 */
object P86_BinaryTreeRightSideView {
  def rightSideView(root: TreeNode): List[Int] = {
    val output = mutable.ListBuffer.empty[Int]
    if (root == null) return output.toList

    val queue = mutable.Queue.empty[TreeNode]
    queue.enqueue(root)
    while (queue.nonEmpty) {
      var rightmost: TreeNode = null
      val nodesThisLevel = queue.size
      for (_ <- 0 until nodesThisLevel) {
        rightmost = queue.dequeue()
        if (rightmost.left != null) queue.enqueue(rightmost.left)
        if (rightmost.right != null) queue.enqueue(rightmost.right)
      }
      output += rightmost.value
    }
    output.toList
  }

  def main(args: Array[String]): Unit =
    println(rightSideView(new TreeNode(1)))
}
