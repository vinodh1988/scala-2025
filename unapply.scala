class PersonX(val name: String, val age: Int)

object PersonX {
    def apply(name: String, age: Int): PersonX = new PersonX(name, age)
        new PersonX(name, age)
    
    def unapply(p: PersonX): Option[(String, Int)] = Some((p.name, p.age))
}

object UnapplyExample extends App {
    val p = PersonX("Alice", 30)

    p match {
        case PersonX(name, age) =>
            println(s"Name: $name, Age: $age")
        case _ =>
            println("Not a person")
    }
}