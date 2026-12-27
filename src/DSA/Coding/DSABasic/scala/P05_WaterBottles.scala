package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P05: WATER BOTTLES
 *
 * Drink every available bottle, then exchange empty bottles while enough
 * empties remain. Time: O(n); space: O(1).
 */
// Scala `object` supplies the singleton used for this static-style solution.
object P05_WaterBottles {
  // `def` declares a method and its return type.
  def numWaterBottles(numBottles: Int, numExchange: Int): Int = {
    // The `var`s represent the changing number of bottles and total consumed.
    var bottles = numBottles
    var total = 0
    while (bottles >= numExchange) {
      total += bottles
      bottles = bottles / numExchange + bottles % numExchange
    }
    total + bottles
  }

  def main(args: Array[String]): Unit = {
    println(numWaterBottles(9, 3))
  }
}
