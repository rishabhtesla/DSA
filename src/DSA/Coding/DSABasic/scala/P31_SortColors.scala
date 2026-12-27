package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P31: SORT COLORS
 *
 * The Dutch National Flag pointers sort 0, 1, and 2 in place.
 */
// An object is a singleton; this in-place operation needs no instance state.
object P31_SortColors {
  // def declares the public method that mutates the supplied array.
  def sortColors(nums: Array[Int]): Unit = {
    // Mutable vars track the three Dutch National Flag regions.
    var low = 0
    var mid = 0
    var high = nums.length - 1
    // `match` is Scala's pattern-matching expression; `_` means any other
    // color and keeps the three cases easy to read.
    while (mid <= high) {
      nums(mid) match {
        case 0 =>
          val saved = nums(low)
          nums(low) = nums(mid)
          nums(mid) = saved
          low += 1
          mid += 1
        case 2 =>
          val saved = nums(mid)
          nums(mid) = nums(high)
          nums(high) = saved
          high -= 1
        case _ => mid += 1
      }
    }
  }

  def main(args: Array[String]): Unit = {
    val nums = Array(2, 0, 2, 1, 1, 0)
    sortColors(nums)
    println(nums.mkString("[", ", ", "]"))
  }
}
