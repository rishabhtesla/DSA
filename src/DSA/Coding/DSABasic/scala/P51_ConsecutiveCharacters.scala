package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P51: CONSECUTIVE CHARACTERS
 *
 * Return the maximum run length of one repeated character.
 * Time: O(n); space: O(1).
 */
object P51_ConsecutiveCharacters {
  def maxPower(s: String): Int = {
    var longest = 0
    var current = 0
    var previous = '\u0000'
    // foreach applies this small function to each character from left to right.
    s.foreach { character =>
      current = if (character == previous) current + 1 else 1
      previous = character
      longest = math.max(longest, current)
    }
    longest
  }

  def main(args: Array[String]): Unit =
    println(maxPower("abbcccddddeeeeedcba"))
}
