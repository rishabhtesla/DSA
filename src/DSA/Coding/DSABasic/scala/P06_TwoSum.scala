package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P06: TWO SUM
 *
 * Store each previously seen value and its index. For the current value,
 * look up target - value before storing it. Time: O(n); space: O(n).
 */
// `object` keeps the method callable without constructing a class instance.
object P06_TwoSum {
  // `def` is the Scala keyword for defining a method.
  def twoSum(nums: Array[Int], target: Int): Array[Int] = {
    // A `val` reference is immutable, while the mutable map it points to can change.
    val indices = scala.collection.mutable.Map.empty[Int, Int]
    // Scala uses parentheses for array indexing, such as nums(index).
    for (index <- nums.indices) {
      // Map.get returns `Option`: Some(value) means present, None means absent.
      indices.get(target - nums(index)) match {
        case Some(previousIndex) => return Array(previousIndex, index)
        case None =>
      }
      indices(nums(index)) = index
    }
    Array.empty[Int]
  }

  def main(args: Array[String]): Unit = {
    println(twoSum(Array(2, 7, 11, 15), 9).mkString("[", ", ", "]"))
  }
}
