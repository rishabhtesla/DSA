package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P46: REMOVE DUPLICATE LETTERS
 *
 * A monotonic stack produces the smallest subsequence containing each letter once.
 */
// An object is a singleton for this stateless string algorithm.
object P46_RemoveDuplicateLetters {
  // def declares the public method.
  def removeDuplicateLetters(s: String): String = {
    // val names an immutable reference; the array it points to is mutable.
    val remaining = Array.fill(26)(0)
    s.foreach(character => remaining(character - 'a') += 1)
    val used = Array.fill(26)(false)
    // ArrayBuffer is a mutable collection used here as a stack via its last item.
    val stack = scala.collection.mutable.ArrayBuffer.empty[Char]

    s.foreach { character =>
      val letter = character - 'a'
      remaining(letter) -= 1
      if (!used(letter)) {
        while (stack.nonEmpty &&
          stack.last > character &&
          remaining(stack.last - 'a') > 0) {
          used(stack.remove(stack.length - 1) - 'a') = false
        }
        stack += character
        used(letter) = true
      }
    }
    stack.mkString
  }

  def main(args: Array[String]): Unit =
    println(removeDuplicateLetters("cbacdcbc"))
}
