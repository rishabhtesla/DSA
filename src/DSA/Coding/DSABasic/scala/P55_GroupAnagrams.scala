package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P55: GROUP ANAGRAMS
 *
 * Words with the same sorted characters belong to the same group.
 * Time: O(n log n) per word; space: O(n).
 */
object P55_GroupAnagrams {
  def groupAnagrams(words: Array[String]): List[List[String]] = {
    // A mutable Map lets each canonical key accumulate its words efficiently.
    val groups = mutable.LinkedHashMap.empty[String, mutable.ListBuffer[String]]
    words.foreach { word =>
      val key = word.toCharArray.sorted.mkString
      groups.getOrElseUpdate(key, mutable.ListBuffer.empty) += word
    }
    // map converts each mutable bucket into an immutable result list.
    groups.values.map(_.toList).toList
  }

  def main(args: Array[String]): Unit =
    println(groupAnagrams(Array("eat", "tea", "tan", "ate", "nat", "bat")))
}
