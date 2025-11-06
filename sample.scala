class SampleX(val name: String, val age: Int) {
    def greet(): String = s"Hello, my name is $name and I am $age years old."
}


@main def runSampleX(): Unit = {
    val sample = new SampleX("Alice", 30)
            //Samplex() evaluate to new Samplex() by default from scala 3
    println(sample.greet())
}