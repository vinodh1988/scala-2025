object OptionAndSomeExample {
    def main(args: Array[String]): Unit = {
        // Creating Some and None
        val someValue: Option[Int] = Some(42)
        val noneValue: Option[Int] = None

        // Pattern matching
        someValue match {
            case Some(v) => println(s"Value is: $v")
            case None    => println("No value")
        }

        // Using getOrElse
        println(someValue.getOrElse(0)) // prints 42
        println(noneValue.getOrElse(0)) // prints 0

}