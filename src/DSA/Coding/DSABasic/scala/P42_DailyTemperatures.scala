package DSA.Coding.DSABasic.scala

/*
 * DSA BASIC P42: DAILY TEMPERATURES
 *
 * A decreasing stack of indices records days waiting for warmer temperatures.
 */
// An object is a singleton, which is enough for this stateless solution.
object P42_DailyTemperatures {
  // def declares the public temperature-search method.
  def dailyTemperatures(temperatures: Array[Int]): Array[Int] = {
    // vals keep references fixed while the result and stack contents change.
    val result = Array.fill(temperatures.length)(0)
    val stack = scala.collection.mutable.Stack.empty[Int]
    temperatures.indices.foreach { day =>
      while (stack.nonEmpty && temperatures(day) > temperatures(stack.top)) {
        val previousDay = stack.pop()
        result(previousDay) = day - previousDay
      }
      stack.push(day)
    }
    result
  }

  def main(args: Array[String]): Unit =
    println(dailyTemperatures(Array(73, 74, 75, 71, 69, 72, 76, 73)).mkString("[", ", ", "]"))
}
