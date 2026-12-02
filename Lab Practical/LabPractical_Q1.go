package main

import "fmt"

func main() {

	var n int
	fmt.Print("Enter number of elements: ")
	fmt.Scan(&n)

	num := make([]int, n)

	for i := 0; i < n; i++ {
		fmt.Scan(&num[i])
	}

	fmt.Println("Slice:", num)
	max := num[0]
	min := num[0]

	for i := 0; i < n; i++ {

		if num[i] > max {
			max = num[i]
		}

		if num[i] < min {
			min = num[i]
		}
	}
	fmt.Println("Largest:", max)
	fmt.Println("Smallest:", min)
	frequency := make(map[int]int)

	for i := 0; i < n; i++ {
		frequency[num[i]]++
	}

	fmt.Println("Number and Frequency:")

	for key, value := range frequency {
		fmt.Println(key, "=", value)
	}
	var index int

	fmt.Print("Enter index to remove: ")
	fmt.Scan(&index)

	if index < 0 || index >= len(num) {
		fmt.Println("Invalid index")
	} else {
		num = append(num[:index], num[index+1:]...)
		fmt.Println("Updated Slice:", num)
	}
}
