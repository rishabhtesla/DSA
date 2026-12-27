package DSA.Coding.DSABasic.scala

/*
 * LEETCODE 9: PALINDROME NUMBER
 *
 * A negative number cannot be a palindrome because its minus sign cannot
 * appear at the end. Reverse the digits and compare the result with x.
 * Time: O(log10(x)); space: O(1).
 */
// `object` creates one singleton value, which is a natural home for static-style methods.
object P01_PalindromeNumber {
  // `def` declares a method; the Boolean result is written after the parameter list.
  def isPalindrome(x: Int): Boolean = {
    if (x < 0) {
      false
    } else {
      // `var` is a mutable local value, useful for the digit-by-digit loop.
      var n = x
      var reversed = 0
      while (n > 0) {
        val digit = n % 10
        reversed = reversed * 10 + digit
        n /= 10
      }
      reversed == x
    }
  }

  def main(args: Array[String]): Unit = {
    println(isPalindrome(121))
  }
}
