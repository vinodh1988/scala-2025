class Counter(var value: Int) {
    // Overloading unary plus operator
    def unary_+ : Counter = {
        value += 1
        this
    }

    // Overloading unary minus operator
    def unary_- : Counter = {
        value -= 1
        this
    }

    override def toString: String = s"Counter($value)"
}

// Usage example
object OperatorOverloadDemo extends App {
    val c = new Counter(10)
    //println(2 + c) // Counter(12)
    println(-c) // Counter(10)
}

