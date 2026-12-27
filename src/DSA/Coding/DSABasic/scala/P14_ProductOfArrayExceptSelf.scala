package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P14: PRODUCT OF ARRAY EXCEPT SELF
 *
 * Store products to the left of each index, then multiply by a right-to-left
 * suffix product. Time: O(n); space: O(n) for the returned array.
 */
// `object` gives this algorithm a static-style singleton entry point.
object P14_ProductOfArrayExceptSelf {
  // `def` declares the public array-producing method.
  def productExceptSelf(nums: Array[Int]): Array[Int] = {
    // `val` means this result-array reference cannot be reassigned, while its
    // elements remain updateable.
    val result = Array.fill(nums.length)(1)
    var prefix = 1
    for (index <- nums.indices) {
      // Scala reads and updates an array with parentheses.
      result(index) = prefix
      prefix *= nums(index)
    }
    var suffix = 1
    for (index <- nums.indices.reverse) {
      result(index) *= suffix
      suffix *= nums(index)
    }
    result
  }

  def main(args: Array[String]): Unit = {
    println(productExceptSelf(Array(1, 2, 3, 4)).mkString("[", ", ", "]"))
  }
}
