class MyMath {
    def instance():Unit = print("This is an instance method.")
}   


object MyMath {
    val pi: Double = 3.14159
    def factorial(n: Int): Int = if (n <= 1) 1 else n * factorial(n - 1)
    def square(n: Int): Int = n * n
    def cube(n: Int): Int = n * n * n
}

// Usage examples:
object TestMyMath extends App {

    println(MyMath.factorial(5)) // 120
    println(MyMath.square(4))    // 16
    println(MyMath.cube(3))      // 27
    print(MyMath.pi)  
    val instance= MyMath()
    instance.instance()         // 3.14159
}