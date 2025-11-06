class StringEnhancer(val str: String) {
    // Overload unary '!' operator to append a character, e.g., '!'
    def unary_! : String = str + "!"
}

object OperatorOverloadingDemo extends App {
    val enhanced = new StringEnhancer("Hello")
    println(!enhanced) // Output: Hello!
}