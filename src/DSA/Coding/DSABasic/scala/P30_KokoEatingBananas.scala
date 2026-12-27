package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P30: KOKO EATING BANANAS
 *
 * Binary search finds the smallest speed that finishes all piles in time.
 */
// An object is Scala's singleton equivalent of a static utility holder.
object P30_KokoEatingBananas {
  // def declares the public minimum-speed method.
  def minEatingSpeed(piles: Array[Int], hours: Int): Int = {
    // Mutable vars represent the current binary-search interval.
    var start = 1
    var end = piles.max
    // A val is an immutable reference to the hours-calculation function.
    val requiredHoursAt = (speed: Int) =>
      piles.foldLeft(0L) { (total, pile) => total + (pile + speed - 1) / speed }
    while (start < end) {
      val mid = start + (end - start) / 2
      if (requiredHoursAt(mid) <= hours) end = mid
      else start = mid + 1
    }
    start
  }

  def main(args: Array[String]): Unit =
    println(minEatingSpeed(Array(3, 6, 7, 11), 8))
}
