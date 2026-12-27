package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P54: VALID ANAGRAM
 *
 * Increment counts for the first string and decrement them for the second.
 * Time: O(n); space: O(1) for the fixed alphabet.
 */
object P54_ValidAnagram {
  def isAnagram(first: String, second: String): Boolean = {
    if (first.length != second.length) false
    else {
      val counts = Array.fill(26)(0)
      for (index <- first.indices) {
        counts(first.charAt(index) - 'a') += 1
        counts(second.charAt(index) - 'a') -= 1
      }
      // forall is a higher-order method: it checks a predicate for every count.
      counts.forall(_ == 0)
    }
  }

  def main(args: Array[String]): Unit =
    println(isAnagram("anagram", "nagaram"))
}
