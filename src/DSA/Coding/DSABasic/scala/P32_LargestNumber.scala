package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P32: LARGEST NUMBER
 *
 * Sort string representations by the concatenation that produces the larger value.
 */
// An object is a singleton, which gives this utility a static-style home.
object P32_LargestNumber {
  // def declares the public string-building method.
  def largestNumber(nums: Array[Int]): String = {
    // val keeps each intermediate result immutable after it is calculated.
    val parts = nums.map(_.toString).sortWith((left, right) =>
      left + right > right + left
    )
    val result = parts.mkString
    if (result.head == '0') "0" else result
  }

  def main(args: Array[String]): Unit =
    println(largestNumber(Array(3, 30, 34, 5, 9)))
}
