private fun describePerson(
    name: String,
    role: String = "Student",
    greeting: String = "Hello"
) {
    println("$greeting, $name! Role: $role")
}

private fun printNumbers(vararg numbers: Int) {
    println("Numbers: ${numbers.joinToString()}")
}

private fun transformNumbers(numbers: List<Int>, transform: (Int) -> Int): List<Int> =
    numbers.map(transform)

fun main() {
    describePerson("Asha")
    describePerson("Ravi", role = "Teaching Assistant", greeting = "Welcome")

    describePerson(greeting = "Good morning", name = "Mina", role = "Instructor")

    printNumbers(2, 4, 6)
    printNumbers()

    val values = listOf(1, 2, 3, 4)
    val doubled = transformNumbers(values) { it * 2 }
    println("Original values: $values")
    println("Doubled values: $doubled")
}
