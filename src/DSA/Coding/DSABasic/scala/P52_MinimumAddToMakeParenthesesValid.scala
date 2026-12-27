package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P52: MINIMUM ADD TO MAKE PARENTHESES VALID
 *
 * Count unmatched closing parentheses as we scan, then add one closing
 * parenthesis for every opening parenthesis still unmatched.
 * Time: O(n); space: O(1).
 */
object P52_MinimumAddToMakeParenthesesValid {
  def minAddToMakeValid(s: String): Int = {
    var open = 0
    var additions = 0
    // Pattern matching keeps the three parenthesis cases easy to read.
    s.foreach {
      case '(' => open += 1
      case ')' if open > 0 => open -= 1
      case ')' => additions += 1
      case _ if open > 0 => open -= 1
      case _ => additions += 1
    }
    additions + open
  }

  def main(args: Array[String]): Unit =
    println(minAddToMakeValid("()))(("))
}
