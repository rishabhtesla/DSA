package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P34: PLUS ONE
 *
 * Add one to a nonnegative integer represented by digits, mutating it when possible.
 */
// An object is a singleton, so callers can use the method directly.
object P34_PlusOne {
  // def declares the public method; the input Array may be mutated.
  def plusOne(nums: Array[Int]): Array[Int] = {
    // var is the changing index used while carrying from right to left.
    var index = nums.length - 1
    while (index >= 0) {
      nums(index) += 1
      if (nums(index) < 10) return nums
      nums(index) = 0
      index -= 1
    }
    // Array is mutable, but this new array is needed when every digit carried.
    Array(1) ++ Array.fill(nums.length)(0)
  }

  def main(args: Array[String]): Unit =
    println(plusOne(Array(1, 2, 9)).mkString("[", ", ", "]"))
}
