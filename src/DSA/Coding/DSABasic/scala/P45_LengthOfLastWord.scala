package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P45: LENGTH OF LAST WORD
 *
 * Trim trailing whitespace and measure the final whitespace-separated token.
 */
// An object is a singleton for this string utility.
object P45_LengthOfLastWord {
  // def declares a concise expression-bodied method.
  def lengthOfLastWord(s: String): Int =
    s.trim.split("\\s+").last.length

  def main(args: Array[String]): Unit =
    println(lengthOfLastWord("Hello World"))
}
