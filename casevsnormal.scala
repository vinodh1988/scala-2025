class NormalClass(val x: Int, val y: Int)

case class CaseClass(x: Int, y: Int)

object ClassDemo extends App {
    // Creating instances
    val normal1 = new NormalClass(1, 2)
    val normal2 = new NormalClass(1, 2)
    val case1 = CaseClass(1, 2)
    val case2 = CaseClass(1, 2)
    val case3 = case1.copy(x=3)

    // Comparing instances
    println(s"NormalClass equality: ${normal1 == normal2}") // false
    println(s"CaseClass equality: ${case1 == case2}")       // true

    // Copy method
    // println(normal1.copy(x = 3)) // Error: NormalClass has no copy method
    println(case1) //1,2
    println(case3)  //3,2   // CaseClass(x = 3, y = 2)
    println(case1.hashCode())
    println(case3.hashCode())

    // toString method
    println(s"NormalClass toString: $normal1") // prints object reference
    println(s"CaseClass toString: $case1")     // prints CaseClass(1,2)

    // Pattern matching
    case1 match {
        case CaseClass(x, y) => println(s"Matched CaseClass with x = $x, y = $y")
        case _ => println("No match")
    }

    normal1 match {
        case n: NormalClass if n.x == 1 && n.y == 2 => println(s"Matched NormalClass with x = ${n.x}, y = ${n.y}")
        case _ => println("No match")
    }
   
}