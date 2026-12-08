fun main() {
    val nullableName: String? = "Kotlin learner"
    val requiredName: String = "Student"
    // requiredName = null // Does not compile: String is non-nullable.
    // nullableName.length // Does not compile: a nullable value needs a null check.
    println("Non-null value: $requiredName")

    val nullableLength = nullableName?.length
    println("Length using safe call: $nullableLength")

    val missingName: String? = null
    val displayName = missingName ?: "Guest"
    println("Name using Elvis operator: $displayName")

    try {
        val forcedName: String = missingName!!
        println(forcedName)
    } catch (error: NullPointerException) {
        println("Caught NullPointerException from !!: ${error.message}")
    }
}
