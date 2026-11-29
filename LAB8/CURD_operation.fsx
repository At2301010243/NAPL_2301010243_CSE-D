
#r "nuget: Microsoft.Data.Sqlite"

open System
open Microsoft.Data.Sqlite

// Connect to SQLite database
let connection =
    new SqliteConnection("Data Source=students.db")

connection.Open()

printfn "Connected to SQLite Database Successfully!"

// Create Student table
let createTable =
    connection.CreateCommand()

createTable.CommandText <-
    """
    CREATE TABLE IF NOT EXISTS Students (
        Id INTEGER PRIMARY KEY,
        Name TEXT NOT NULL,
        Age INTEGER NOT NULL,
        Course TEXT NOT NULL
    )
    """

createTable.ExecuteNonQuery() |> ignore

// Function to display all students
let displayStudents () =
    use command = connection.CreateCommand()

    command.CommandText <-
        "SELECT Id, Name, Age, Course FROM Students"

    use reader = command.ExecuteReader()

    printfn "\n--- Student Records ---"

    while reader.Read() do
        printfn "ID: %d | Name: %s | Age: %d | Course: %s"
            (reader.GetInt32(0))
            (reader.GetString(1))
            (reader.GetInt32(2))
            (reader.GetString(3))

// CREATE operation
let insertCommand = connection.CreateCommand()

insertCommand.CommandText <-
    """
    INSERT INTO Students (Id, Name, Age, Course)
    VALUES (1, 'Rahul', 21, 'Computer Science')
    """

insertCommand.ExecuteNonQuery() |> ignore

printfn "\n1. CREATE: Student inserted successfully"
displayStudents()

// READ operation
printfn "\n2. READ: Fetching student records"
displayStudents()

// UPDATE operation
let updateCommand = connection.CreateCommand()

updateCommand.CommandText <-
    """
    UPDATE Students
    SET Name = 'Aman', Age = 22
    WHERE Id = 1
    """

updateCommand.ExecuteNonQuery() |> ignore

printfn "\n3. UPDATE: Student record updated successfully"
displayStudents()

// DELETE operation
let deleteCommand = connection.CreateCommand()

deleteCommand.CommandText <-
    "DELETE FROM Students WHERE Id = 1"

deleteCommand.ExecuteNonQuery() |> ignore

printfn "\n4. DELETE: Student record deleted successfully"
displayStudents()

printfn "\nSQLite CRUD Operations Completed!"

connection.Close()
