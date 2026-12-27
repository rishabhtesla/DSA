package DSA.Coding.DSABasic.scala

import scala.util.Sorting

/*
 * DSA BASIC P35: KTH LARGEST ELEMENT
 *
 * Sort ascending and select the element at length - k.
 */
// An object is a singleton, giving this utility a static-style home.
object P35_KthLargestElement {
  // def declares the public selection method.
  def findKthLargest(nums: Array[Int], k: Int): Int = {
    Sorting.quickSort(nums)
    nums(nums.length - k)
  }

  def main(args: Array[String]): Unit =
    println(findKthLargest(Array(3, 2, 1, 5, 6, 4), 2))
}
