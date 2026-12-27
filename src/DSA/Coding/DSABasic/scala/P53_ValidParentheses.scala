package DSA.Coding.DSABasic.scala

import scala.collection.mutable

/*
 * DSA BASIC P53: VALID PARENTHESES
 *
 * Check whether brackets are correctly nested and matched.
 * Time: O(n); space: O(n).
 */
object P53_ValidParentheses {
  def isValid(s: String): Boolean = {
    // A mutable Stack is a natural LIFO representation for open brackets.
    val stack = mutable.Stack.empty[Char]
    s.foreach {
      case opening @ ('(' | '[' | '{') => stack.push(opening)
      case closing =>
        if (stack.isEmpty) return false
        val opening = stack.pop()
        val matches =
          (closing == ')' && opening == '(') ||
            (closing == ']' && opening == '[') ||
            (closing == '}' && opening == '{')
        if (!matches) return false
    }
    stack.isEmpty
  }

  def main(args: Array[String]): Unit =
    println(isValid("()[]{}"))
}
