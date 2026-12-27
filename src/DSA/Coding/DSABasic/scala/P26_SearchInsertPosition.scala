package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P26: SEARCH INSERT POSITION
 *
 * Binary search returns target's index, or the position where it belongs.
 */
object P26_SearchInsertPosition {
  // An object is a singleton, so its algorithm can be called without new.
  // A def declares a method; Array[Int] is Scala's integer-array type.
  def searchInsert(nums: Array[Int], target: Int): Int = {
    // val names an immutable reference; the values below never need reassignment.
    var start = 0
    var end = nums.length - 1
    while (start <= end) {
      val mid = start + (end - start) / 2
      if (nums(mid) == target) return mid
      else if (target > nums(mid)) start = mid + 1
      else end = mid - 1
    }
    start
  }

  def main(args: Array[String]): Unit =
    println(searchInsert(Array(1, 3, 5, 6), 5))
}
