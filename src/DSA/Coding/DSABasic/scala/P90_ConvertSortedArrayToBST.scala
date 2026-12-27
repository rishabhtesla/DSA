package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P90: CONVERT SORTED ARRAY TO BST
 *
 * Choose each range's midpoint as the root of a balanced subtree.
 */
object P90_ConvertSortedArrayToBST {
  def sortedArrayToBST(nums: Array[Int]): TreeNode =
    build(nums, 0, nums.length - 1)

  private def build(nums: Array[Int], left: Int, right: Int): TreeNode = {
    // An empty range is the recursion base case.
    if (left > right) return null
    val middle = left + (right - left) / 2
    new TreeNode(
      nums(middle),
      build(nums, left, middle - 1),
      build(nums, middle + 1, right)
    )
  }

  def main(args: Array[String]): Unit =
    println(sortedArrayToBST(Array(-10, -3, 0, 5, 9)).value)
}
