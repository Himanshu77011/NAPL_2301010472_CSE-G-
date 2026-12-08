import kotlin.math.abs

private fun readRequiredLine(prompt: String): String {
    print(prompt)
    return readLine() ?: throw IllegalArgumentException("Input was not provided.")
}

private fun employeeBonus(deptCode: String, yearsOfExperience: Int, salary: Double): Double {
    val bonusRate = when (deptCode.trim().toUpperCase()) {
        "IT" -> if (yearsOfExperience > 5) 0.20 else 0.10
        "HR" -> if (yearsOfExperience > 3) 0.15 else 0.08
        "FINANCE" -> if (yearsOfExperience > 4) 0.18 else 0.09
        else -> 0.10
    }
    return salary * bonusRate
}

private fun averageOfDigits(number: Int): Double {
    var remaining = abs(number.toLong())
    var digitSum = 0
    var digitCount = 0

    do {
        digitSum += (remaining % 10).toInt()
        digitCount++
        remaining /= 10
    } while (remaining > 0)

    return digitSum.toDouble() / digitCount
}

fun main() {
    println("Hello Kotlin!!!")

    val department = readRequiredLine("Department code (IT, HR, FINANCE, or other): ")
    val experience = readRequiredLine("Years of experience: ").toIntOrNull()
        ?: throw IllegalArgumentException("Years of experience must be an integer.")
    val salary = readRequiredLine("Salary: ").toDoubleOrNull()
        ?: throw IllegalArgumentException("Salary must be a number.")
    println("Employee bonus: ${employeeBonus(department, experience, salary)}")

    val number = readRequiredLine("Enter an integer to average its digits: ").toIntOrNull()
        ?: throw IllegalArgumentException("The value must be an integer.")
    println("Average of digits: ${averageOfDigits(number)}")
}
