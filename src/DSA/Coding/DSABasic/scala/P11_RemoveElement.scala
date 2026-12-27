package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P11: REMOVE ELEMENT
 *
 * Compact every value different from val into the front of the same array and
 * return the compacted length. Time: O(n); space: O(1).
 */
// `object` creates the singleton that exposes the public method.
object P11_RemoveElement {
  // `def` is Scala's syntax for declaring a method.
  def removeElement(nums: Array[Int], valueToRemove: Int): Int = {
    // A `var` is appropriate because writeIndex advances during compaction.
    var writeIndex = 0
    for (value <- nums) {
      if (value != valueToRemove) {
        // Array update uses nums(index) = value in Scala.
        nums(writeIndex) = value
        writeIndex += 1
      }
    }
    writeIndex
  }

  def main(args: Array[String]): Unit = {
    // This `val` reference is immutable; the array contents can still update.
    val nums = Array(3, 2, 2, 3)
    println(removeElement(nums, 3))
  }
}
