object QuotesAndExpressionsDemo extends App {
    // 1. String interpolation using s""
    val name = "Vinodh"
    val age = 30
    println(s"My name is $name and I am $age years old.")

    // 2. Expression interpolation using s"${}"
    println(s"In five years, I will be ${age + 5} years old.")

    // 3. Raw string interpolation using raw""
    println(raw"This is a raw string: \n will not be interpreted as newline.")

    // 4. Multiline string using triple quotes
    val multiline = """This is
a multiline
string."""
    println(multiline)

    // 5. Symbol literals using single quotes (deprecated in Scala 3)
    val symbol = 'mySymbol
    println(s"Symbol: $symbol")

    // 6. f-interpolator for formatted strings
    val height = 1.82
    println(f"My height is $height%.2f meters.")

    // 7. Custom interpolator example
    implicit class UpperCaseInterpolator(val sc: StringContext) extends AnyVal {
        def up(args: Any*): String = sc.s(args: _*).toUpperCase
    }
    println(up"hello $name")
}