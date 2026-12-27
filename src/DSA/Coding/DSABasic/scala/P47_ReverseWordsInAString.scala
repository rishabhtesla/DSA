package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P47: REVERSE WORDS IN A STRING
 *
 * Split words, reverse their order, and join them with one space.
 */
// An object is a singleton, so no instance is required.
object P47_ReverseWordsInAString {
  // def declares the public word-reversal method.
  def reverseWords(s: String): String =
    s.trim.split("\\s+").reverse.mkString(" ")

  def main(args: Array[String]): Unit =
    println(reverseWords("the sky is blue"))
}
