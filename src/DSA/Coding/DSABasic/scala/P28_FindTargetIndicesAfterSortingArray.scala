package DSA.Coding.DSABasic.scala

import scala.util.Sorting

/*
 * DSA BASIC P28: FIND TARGET INDICES AFTER SORTING ARRAY
 *
 * Sort in place and collect every index containing target.
 */
// An object is a singleton, so no instance is needed for this solution.
object P28_FindTargetIndicesAfterSortingArray {
  // def declares a method; its List result is an immutable Scala collection.
  def targetIndices(nums: Array[Int], target: Int): List[Int] = {
    // Sorting.quickSort mutates the supplied array, like Java's Arrays.sort.
    Sorting.quickSort(nums)
    // List is an immutable Scala collection; map/filter express the scan clearly.
    nums.indices.filter(i => nums(i) == target).toList
  }

  def main(args: Array[String]): Unit =
    println(targetIndices(Array(1, 2, 5, 2, 3), 2))
}
