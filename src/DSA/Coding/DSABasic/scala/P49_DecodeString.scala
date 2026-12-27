package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P49: DECODE STRING
 *
 * Stacks preserve repeat counts and text while nested brackets are being decoded.
 */
// An object is a singleton for this stateless decoder.
object P49_DecodeString {
  // def declares the public decoding method.
  def decodeString(s: String): String = {
    // These vals refer to mutable stacks whose contents change during parsing.
    val repeatCounts = scala.collection.mutable.Stack.empty[Int]
    val previousTexts = scala.collection.mutable.Stack.empty[String]
    val decoded = new StringBuilder
    var repeat = 0

    s.foreach {
      case character if character.isDigit =>
        repeat = repeat * 10 + character - '0'
      case '[' =>
        repeatCounts.push(repeat)
        previousTexts.push(decoded.result())
        decoded.clear()
        repeat = 0
      case ']' =>
        val text = decoded.result()
        decoded.clear()
        decoded.append(previousTexts.pop())
        decoded.append(text * repeatCounts.pop())
      case character =>
        decoded.append(character)
    }
    decoded.result()
  }

  def main(args: Array[String]): Unit =
    println(decodeString("3[a2[c]]"))
}
