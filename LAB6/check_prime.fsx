
open System
let isPrime n =
    let rec check divisor =
        if n <= 1 then
            false
        elif divisor * divisor > n then
            true
        elif n % divisor = 0 then
            false
        else
            check (divisor + 1)

    check 2

printf "Enter an integer: "
let num = int (Console.ReadLine())

if isPrime num then
    printfn "%d is a Prime Number." num
else
    printfn "%d is Not a Prime Number." num
