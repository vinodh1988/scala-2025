class Person(val name: String, val age: Int) {
    // Overloaded constructor with only name
    def this(name: String) = this(name, 0)

    // Overloaded constructor with no parameters
    def this() = this("Unknown", 0)
}

object Main extends App {
    val p1 = new Person("Alice", 30)
    val p2 = new Person("Bob")
    val p3 = new Person()

    println(s"${p1.name}, ${p1.age}")
    println(s"${p2.name}, ${p2.age}")
    println(s"${p3.name}, ${p3.age}")
}