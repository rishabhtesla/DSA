package DSA.Coding.DSABasic.scala

import scala.util.Sorting

/*
 * DSA BASIC P44: BOATS TO SAVE PEOPLE
 *
 * Pair the lightest and heaviest people whenever their weights fit.
 */
// An object is a singleton; the method does not need instance state.
object P44_BoatsToSavePeople {
  // def declares the public minimum-boat calculation.
  def numRescueBoats(people: Array[Int], limit: Int): Int = {
    Sorting.quickSort(people)
    // var represents pointers that move inward through the sorted array.
    var light = 0
    var heavy = people.length - 1
    var boats = 0
    while (light <= heavy) {
      if (people(light) + people(heavy) <= limit) light += 1
      heavy -= 1
      boats += 1
    }
    boats
  }

  def main(args: Array[String]): Unit =
    println(numRescueBoats(Array(3, 2, 2, 1), 3))
}
