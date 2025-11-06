class NormalClass(val x: Int, val y: Int)

case class CaseClass(x: Int, y: Int)

object ClassDemo extends App {
    // Creating instances
    val normal1 = new NormalClass(1, 2)
    val normal2 = new NormalClass(1, 2)
    val case1 = CaseClass(1, 2)
    val case2 = CaseClass(1, 2)

    // Comparing instances
    println(s"NormalClass equality: ${normal1 == normal2}") // false
    println(s"CaseClass equality: ${case1 == case2}")       // true

    // Copy method
    // println(normal1.copy(x = 3)) // Error: NormalClass has no copy method
    println(case1.copy(x = 3))     // CaseClass(x = 3, y = 2)

    // toString method
    println(s"NormalClass toString: $normal1") // prints object reference
    println(s"CaseClass toString: $case1")     // prints CaseClass(1,2)

    // Pattern matching
   
}