class Test {
    def greet(): Unit = {
        println("Hello from Test class!")
    }
}

object Test {
    def apply(): Test = new Test()

    def main(args: Array[String]): Unit = {
        val t = Test()
        t.greet()
    }
}