data class Student(val name: String, val course: String, val percentage: Double)

fun main() {
    val readOnlyList: List<Int> = listOf(1, 2, 3)
    val mutableList: MutableList<Int> = mutableListOf(1, 2, 3)
    mutableList.add(4)
    mutableList.remove(2)
    println("Read-only list contains 2: ${readOnlyList.contains(2)}")
    println("Read-only list first element: ${readOnlyList[0]}")
    println("Mutable list after add/remove: $mutableList")

    val readOnlySet: Set<String> = setOf("Kotlin", "Clojure")
    val mutableSet: MutableSet<String> = mutableSetOf("Kotlin", "Clojure")
    mutableSet.add("Java")
    mutableSet.remove("Clojure")
    println("Read-only set contains Kotlin: ${readOnlySet.contains("Kotlin")}")
    println("Mutable set contains Java: ${mutableSet.contains("Java")}")
    println("Mutable set after add/remove: $mutableSet")

    val readOnlyMap: Map<String, Int> = mapOf("IT" to 10, "HR" to 5)
    val mutableMap: MutableMap<String, Int> = mutableMapOf("IT" to 10, "HR" to 5)
    mutableMap["Finance"] = 7
    mutableMap.remove("HR")
    println("Read-only map IT value: ${readOnlyMap["IT"]}")
    println("Read-only map contains HR: ${readOnlyMap.containsKey("HR")}")
    println("Mutable map IT value: ${mutableMap["IT"]}")
    println("Mutable map after add/remove: $mutableMap")

    val numbers = listOf(1, 2, 3, 4, 5)
    val doubled = numbers.map { it * 2 }
    val evenDoubled = doubled.filter { it % 4 == 0 }
    val total = evenDoubled.reduce { sum, value -> sum + value }
    println("Mapped values: $doubled")
    println("Filtered values: $evenDoubled")
    println("Reduced total: $total")

    val students = listOf(
        Student("Asha", "Kotlin", 91.5),
        Student("Ravi", "Clojure", 84.0),
        Student("Mina", "Kotlin", 88.0),
        Student("Dev", "Clojure", 78.5)
    )
    println("Students sorted by percentage:")
    students.sortedByDescending { it.percentage }.forEach(::println)
    println("Students grouped by course:")
    students.groupBy { it.course }.forEach { (course, courseStudents) ->
        println("$course: ${courseStudents.map { it.name }}")
    }
}
