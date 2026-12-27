package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P36: TOP K FREQUENT ELEMENTS
 *
 * Count values, order distinct values by descending frequency, and take k.
 */
// An object is a singleton; this frequency algorithm stores no object state.
object P36_TopKFrequentElements {
  // def declares the public method.
  def topKFrequent(nums: Array[Int], k: Int): Array[Int] = {
    // A mutable map lets each occurrence update its existing count efficiently.
    // val fixes the map reference while the mutable map entries are updated.
    val counts = scala.collection.mutable.Map.empty[Int, Int]
    nums.foreach(value => counts.update(value, counts.getOrElse(value, 0) + 1))
    // A map entry is a tuple: (value, frequency). Pattern matching in this
    // block names both parts without index lookups.
    counts.toSeq.sortBy { case (_, frequency) => -frequency }
      .take(k)
      .map { case (value, _) => value }
      .toArray
  }

  def main(args: Array[String]): Unit =
    println(topKFrequent(Array(1, 1, 1, 2, 2, 3), 2).mkString("[", ", ", "]"))
}
