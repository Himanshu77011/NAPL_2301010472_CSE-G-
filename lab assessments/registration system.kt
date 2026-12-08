
data class Student(
    val id: Int,
    val name: String,
    val email: String?
)

data class Course(
    val code: String,
    val title: String,
    val fee: Double,
    val capacity: Int
)

data class Registration(
    val student: Student,
    val course: Course,
    val grade: Double?
)

fun Student.displayEmail(): String {
    return email ?: "Email not available"
}

fun Student.isValid(): Boolean {
    return name.isNotBlank() && id > 0
}

fun Course.isAffordable(budget: Double): Boolean {
    return fee <= budget
}

fun Course.discountedFee(discount: Double): Double {
    return fee - (fee * discount / 100)
}

class RegistrationSystem {
    private val registrations = mutableListOf<Registration>()

    fun register(student: Student, course: Course, grade: Double? = null) {
        if (!student.isValid()) {
            println("Invalid student details")
        } else if (registrations.count { it.course.code == course.code } >= course.capacity) {
            println("Course is full")
        } else if (registrations.any {
                it.student.id == student.id && it.course.code == course.code
            }) {
            println("Student already registered")
        } else {
            registrations.add(Registration(student, course, grade))
            println("${student.name} registered for ${course.title}")
        }
    }

    fun getAllRegistrations(): List<Registration> = registrations

    fun getPassedStudents(): List<Registration> {
        return registrations.filter { (it.grade ?: 0.0) >= 40.0 }
    }

    fun getStudentNames(): List<String> {
        return registrations.map { it.student.name }
    }

    fun getTotalFees(): Double {
        return registrations.map { it.course.fee }.reduceOrNull { a, b -> a + b } ?: 0.0
    }

    fun getCourseGroups(): Map<String, List<Registration>> {
        return registrations.groupBy { it.course.title }
    }
}

class RegistrationDSL {
    var collegeName: String = "My College"
    var semester: String = "Current Semester"
    var minimumGrade: Double = 40.0

    fun report(block: RegistrationDSL.() -> Unit): RegistrationDSL {
        this.block()
        return this
    }
}

fun generateReport(
    registrations: List<Registration>,
    config: RegistrationDSL
) {
    println("\n========== ${config.collegeName} ==========")
    println("Semester: ${config.semester}")
    println("Registration Report")

    registrations.forEach {
        println("Student: ${it.student.name}")
        println("Course: ${it.course.title}")
        println("Email: ${it.student.displayEmail()}")
        println("Grade: ${it.grade ?: "Not assigned"}")
        println("Status: ${
            if ((it.grade ?: 0.0) >= config.minimumGrade) "Passed"
            else "Pending/Failed"
        }")
        println("---------------------------")
    }
}

fun main() {

    val student1 = Student(1, "Himanshu", "himanshu@gmail.com")
    val student2 = Student(2, "Aman", null)
    val student3 = Student(3, "Rahul", "rahul@gmail.com")
    val student4 = Student(4, "Priya", null)

    val course1 = Course("K101", "Kotlin Programming", 5000.0, 3)
    val course2 = Course("K102", "Database Systems", 4000.0, 3)
    val course3 = Course("K103", "Web Development", 6000.0, 2)

    val system = RegistrationSystem()

    system.register(student1, course1, 85.0)
    system.register(student2, course1, 72.0)
    system.register(student3, course2, 35.0)
    system.register(student4, course3, 90.0)

    println("\n========== ALL STUDENTS ==========")
    system.getStudentNames().forEach { println(it) }

    println("\n========== PASSED STUDENTS ==========")
    system.getPassedStudents().forEach {
        println("${it.student.name} - ${it.grade}")
    }

    println("\n========== TOTAL FEES ==========")
    println(system.getTotalFees())

    println("\n========== COURSE GROUPS ==========")
    system.getCourseGroups().forEach { (course, students) ->
        println("$course: ${students.map { it.student.name }}")
    }

    println("\n========== EXTENSION FUNCTIONS ==========")
    println("Student Email: ${student1.displayEmail()}")
    println("Student Valid: ${student1.isValid()}")
    println("Affordable Course: ${course1.isAffordable(5500.0)}")
    println("Discounted Fee: ${course1.discountedFee(10.0)}")

    val config = RegistrationDSL().report {
        collegeName = "KR Mangalam University"
        semester = "Semester 5"
        minimumGrade = 40.0
    }

    generateReport(system.getAllRegistrations(), config)
}
