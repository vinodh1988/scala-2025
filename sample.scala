class Sample(val name: String, val age: Int) {
    def greet(): String = s"Hello, my name is $name and I am $age years old."
}

object Sample {
    def apply(name: String, age: Int): Sample = new Sample(name, age)
}

object Main {
    def main(args: Array[String]): Unit = {
        val sample = Sample("Alice", 30)
        println(sample.greet())
    }
}