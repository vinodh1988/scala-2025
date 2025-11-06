error id: file://<WORKSPACE>/staticMethods.scala:[66..67) in Input.VirtualFile("file://<WORKSPACE>/staticMethods.scala", "class MyMath {
    def // This class is intentionally left empty.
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
    print(MyMath.pi)           // 3.14159
}")
file://<WORKSPACE>/file:<WORKSPACE>/staticMethods.scala
file://<WORKSPACE>/staticMethods.scala:3: error: expected identifier; obtained rbrace
}   
^
#### Short summary: 

expected identifier; obtained rbrace