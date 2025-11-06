class Complex(val real: Double, val imag: Double) {
    // Overload + operator
    def +(that: Complex): Complex =
        new Complex(this.real + that.real, this.imag + that.imag)

    // Overload - operator
    def -(that: Complex): Complex =
        new Complex(this.real - that.real, this.imag - that.imag)

    override def toString: String = s"$real + ${imag}i"
}

object OperatorOverloadingExample extends App {
    val c1 = new Complex(2.0, 3.0)
    val c2 = new Complex(1.5, 4.5)
    val sum = c1 + c2
    val diff = c1 - c2

    println(s"Sum: $sum")
    println(s"Difference: $diff")
}