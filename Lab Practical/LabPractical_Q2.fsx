
let reverse (s: string) =
    new string(Array.rev (s.ToCharArray()))

// Check palindrome
let isPalindrome (s: string) =
    s = reverse s

// Part B: Transform string
let transform (s: string) =
    match s with
    | x when Seq.forall System.Char.IsLetter s -> s.ToUpper()
    | x when Seq.forall System.Char.IsDigit s -> s + s
    | _ -> s

// Part C: Test functions
printfn "Reverse: %s" (reverse "level")
printfn "Is Palindrome: %b" (isPalindrome "level")
printfn "Is Palindrome: %b" (isPalindrome "hello")

printfn "abc: %s" (transform "abc")
printfn "123: %s" (transform "123")
printfn "a1b: %s" (transform "a1b")
