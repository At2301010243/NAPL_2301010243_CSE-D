
open System
open System.Text.RegularExpressions

let reverseString (str: string) =
    str |> Seq.rev |> Seq.toArray |> String

let isPalindrome (str: string) =
    let reversed = reverseString str
    str.Equals(reversed, StringComparison.OrdinalIgnoreCase)

let transformString (str: string) =
    match str with
    | s when s.Length > 0 && s |> Seq.forall Char.IsLetter ->
        s.ToUpper()
    | s when s.Length > 0 && s |> Seq.forall Char.IsDigit ->
        s + s
    | _ -> str

let isValidEmail (email: string) =
    Regex.IsMatch(
        email,
        @"^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$"
    )

printfn "----- STRING PROCESSING IN F# -----"

printfn "\n1. Reverse and Palindrome Checking"

let strings = ["madam"; "hello"; "level"]

for s in strings do
    printfn "String: %s" s
    printfn "Reverse: %s" (reverseString s)
    printfn "Palindrome: %b" (isPalindrome s)

printfn "\n2. String Transformation"

let inputs = ["hello"; "1234"; "hello123"]

for s in inputs do
    printfn "Input: %s -> Output: %s" s (transformString s)

printfn "\n3. Email Validation"

let emails = [
    "user@gmail.com"
    "student123@yahoo.com"
    "invalid-email"
]

for email in emails do
    if isValidEmail email then
        printfn "%s : Valid Email" email
    else
        printfn "%s : Invalid Email" email
