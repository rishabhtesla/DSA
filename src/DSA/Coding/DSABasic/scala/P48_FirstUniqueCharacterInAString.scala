package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P48: FIRST UNIQUE CHARACTER IN A STRING
 *
 * Count letters first, then return the first index whose count is one.
 */
// An object is a singleton for this frequency lookup.
object P48_FirstUniqueCharacterInAString {
  // def declares the public method.
  def firstUniqChar(s: String): Int = {
    // val keeps the array reference fixed while counts are updated.
    val frequency = Array.fill(26)(0)
    s.foreach(character => frequency(character - 'a') += 1)
    s.indices.find(index => frequency(s(index) - 'a') == 1).getOrElse(-1)
  }

  def main(args: Array[String]): Unit =
    println(firstUniqChar("leetcode"))
}
