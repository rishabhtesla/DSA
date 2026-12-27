package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P15: BULB SWITCHER
 *
 * Only perfect squares have an odd number of divisors, so the answer is the
 * integer square root of n. Time: O(1); space: O(1).
 */
// A singleton `object` is enough because the method keeps no object state.
object P15_BulbSwitcher {
  // `def` declares the method and its integer result type.
  def bulbSwitch(n: Int): Int = {
    math.sqrt(n.toDouble).toInt
  }

  def main(args: Array[String]): Unit = {
    println(bulbSwitch(3))
  }
}
