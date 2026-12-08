class Student(
    var rollNo: Int,
    var name: String,
    var course: String,
    var percentage: Double
) {
    fun acceptOrUpdateData() {
        rollNo = readRequiredLine("Roll number: ").toIntOrNull()
            ?: throw IllegalArgumentException("Roll number must be an integer.")
        name = readRequiredLine("Name: ")
        course = readRequiredLine("Course: ")
        percentage = readRequiredLine("Percentage: ").toDoubleOrNull()
            ?: throw IllegalArgumentException("Percentage must be a number.")
    }

    fun displayDetails() {
        println(
            "Roll No: $rollNo | Name: $name | Course: $course | " +
                "Percentage: ${"%.2f".format(percentage)}%"
        )
    }
}

private fun readRequiredLine(prompt: String): String {
    print(prompt)
    return readLine() ?: throw IllegalArgumentException("Input was not provided.")
}

fun main() {
    val first = Student(1, "Student One", "New Age Programming", 0.0)
    val second = Student(2, "Student Two", "New Age Programming", 0.0)

    println("Enter details for the first student:")
    first.acceptOrUpdateData()
    first.displayDetails()

    println("\nEnter details for the second student:")
    second.acceptOrUpdateData()
    second.displayDetails()
}
