
open System

let task1 = async {
    printfn "Task 1: Download Started"
    do! Async.Sleep(3000)
    printfn "Task 1: Download Completed"
    return "Download Result: File downloaded successfully"
}

let task2 = async {
    printfn "Task 2: Database Operation Started"
    do! Async.Sleep(2000)
    printfn "Task 2: Database Operation Completed"
    return "Database Result: Data fetched successfully"
}

let task3 = async {
    printfn "Task 3: File Processing Started"
    do! Async.Sleep(1000)
    printfn "Task 3: File Processing Completed"
    return "File Result: File processed successfully"
}

let mainWorkflow = async {
    printfn "\nStarting all tasks concurrently...\n"

    let! results =
        Async.Parallel [| task1; task2; task3 |]

    printfn "\nAll tasks completed!"
    printfn "\n----- TASK RESULTS -----"

    for result in results do
        printfn "%s" result
}

Async.RunSynchronously mainWorkflow

printfn "\nMain program completed."
