
open System
open Microsoft.Data.Sqlite

type Student = {
    Id: int
    Name: string
    Age: int
    Marks: float
}

module StudentFunctions =

    let filterPassed students =
        students
        |> List.filter (fun s -> s.Marks >= 60.0)

    let calculateAverage students =
        match students with
        | [] -> 0.0
        | _ ->
            let total =
                students
                |> List.fold (fun sum s -> sum + s.Marks) 0.0
            total / float students.Length

    let getNames students =
        students |> List.map (fun s -> s.Name)

type StudentRepository(connectionString: string) =

    do
        use connection = new SqliteConnection(connectionString)
        connection.Open()

        use command = connection.CreateCommand()
        command.CommandText <-
            """CREATE TABLE IF NOT EXISTS Students (
                Id INTEGER PRIMARY KEY AUTOINCREMENT,
                Name TEXT NOT NULL,
                Age INTEGER NOT NULL,
                Marks REAL NOT NULL
            )"""
        command.ExecuteNonQuery() |> ignore

    member _.AddStudent(student: Student) =
        use connection = new SqliteConnection(connectionString)
        connection.Open()

        use command = connection.CreateCommand()
        command.CommandText <-
            "INSERT INTO Students (Name, Age, Marks) VALUES ($name, $age, $marks)"

        command.Parameters.AddWithValue("$name", student.Name) |> ignore
        command.Parameters.AddWithValue("$age", student.Age) |> ignore
        command.Parameters.AddWithValue("$marks", student.Marks) |> ignore

        command.ExecuteNonQuery() |> ignore
        printfn "Student added successfully!"

    member _.GetAllStudents() =
        use connection = new SqliteConnection(connectionString)
        connection.Open()

        use command = connection.CreateCommand()
        command.CommandText <- "SELECT Id, Name, Age, Marks FROM Students"

        use reader = command.ExecuteReader()
        let students = ResizeArray<Student>()

        while reader.Read() do
            students.Add({
                Id = reader.GetInt32(0)
                Name = reader.GetString(1)
                Age = reader.GetInt32(2)
                Marks = reader.GetDouble(3)
            })

        List.ofSeq students

    member _.UpdateMarks(id: int, marks: float) =
        use connection = new SqliteConnection(connectionString)
        connection.Open()

        use command = connection.CreateCommand()
        command.CommandText <-
            "UPDATE Students SET Marks = $marks WHERE Id = $id"

        command.Parameters.AddWithValue("$marks", marks) |> ignore
        command.Parameters.AddWithValue("$id", id) |> ignore

        let rows = command.ExecuteNonQuery()

        if rows > 0 then
            printfn "Student marks updated!"
        else
            printfn "Student not found!"

    member _.DeleteStudent(id: int) =
        use connection = new SqliteConnection(connectionString)
        connection.Open()

        use command = connection.CreateCommand()
        command.CommandText <- "DELETE FROM Students WHERE Id = $id"
        command.Parameters.AddWithValue("$id", id) |> ignore

        let rows = command.ExecuteNonQuery()

        if rows > 0 then
            printfn "Student deleted successfully!"
        else
            printfn "Student not found!"

[<EntryPoint>]
let main argv =

    let connectionString = "Data Source=students.db"
    let repository = StudentRepository(connectionString)
    let mutable running = true

    while running do

        printfn "\n========== STUDENT MANAGEMENT SYSTEM =========="
        printfn "1. Add Student"
        printfn "2. Display All Students"
        printfn "3. Display Students Scoring Above 60"
        printfn "4. Calculate Average Marks"
        printfn "5. Display Student Names"
        printfn "6. Update Student Marks"
        printfn "7. Delete Student"
        printfn "8. Exit"
        printf "Enter your choice: "

        try
            let choice = Console.ReadLine()

            match choice with

            | "1" ->
                printf "Enter name: "
                let name = Console.ReadLine()

                printf "Enter age: "
                let age = Int32.Parse(Console.ReadLine())

                printf "Enter marks: "
                let marks = Double.Parse(Console.ReadLine())

                let student = {
                    Id = 0
                    Name = name
                    Age = age
                    Marks = marks
                }

                repository.AddStudent(student)

            | "2" ->
                let students = repository.GetAllStudents()

                students
                |> List.iter (fun s ->
                    printfn "ID: %d | Name: %s | Age: %d | Marks: %.2f"
                        s.Id s.Name s.Age s.Marks)

            | "3" ->
                let students = repository.GetAllStudents()
                let passed = StudentFunctions.filterPassed students

                passed
                |> List.iter (fun s ->
                    printfn "%s - %.2f" s.Name s.Marks)

            | "4" ->
                let students = repository.GetAllStudents()
                let average = StudentFunctions.calculateAverage students
                printfn "Average Marks: %.2f" average

            | "5" ->
                let students = repository.GetAllStudents()
                let names = StudentFunctions.getNames students
                printfn "Student Names: %A" names

            | "6" ->
                printf "Enter student ID: "
                let id = Int32.Parse(Console.ReadLine())

                printf "Enter new marks: "
                let marks = Double.Parse(Console.ReadLine())

                repository.UpdateMarks(id, marks)

            | "7" ->
                printf "Enter student ID to delete: "
                let id = Int32.Parse(Console.ReadLine())
                repository.DeleteStudent(id)

            | "8" ->
                running <- false
                printfn "Exiting application..."

            | _ ->
                printfn "Invalid choice! Try again."

        with
        | :? FormatException ->
            printfn "Invalid input! Please enter valid numbers."

        | ex ->
            printfn "Error: %s" ex.Message

    0
