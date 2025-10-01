case class NumberPrinter(numbers: Int*) {
  def print(): Unit = numbers.foreach(println)
}
