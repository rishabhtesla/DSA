package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P50: REDISTRIBUTE CHARACTERS TO MAKE ALL STRINGS EQUAL
 *
 * Every total character frequency must be divisible by the number of words.
 */
// An object is a singleton, which is enough for this stateless check.
object P50_RedistributeCharactersToMakeAllStringsEqual {
  // def declares the public redistribution check.
  def makeEqual(words: Array[String]): Boolean = {
    // val keeps the frequency-array reference fixed while counts change.
    // A Set is useful for membership questions ("have I seen this?"), while
    // this problem needs an Array because it stores numeric frequencies.
    val frequency = Array.fill(26)(0)
    words.foreach(_.foreach(character => frequency(character - 'a') += 1))
    frequency.forall(_ % words.length == 0)
  }

  def main(args: Array[String]): Unit =
    println(makeEqual(Array("abc", "aabc", "bc")))
}
