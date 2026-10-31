package main

import (
	"fmt"
	"time"
)

func squares(ch chan string) {
	fmt.Println("Square Goroutine Started")
	time.Sleep(2 * time.Second)

	result := "Squares: "
	for i := 1; i <= 5; i++ {
		result += fmt.Sprintf("%d ", i*i)
	}

	ch <- result
	fmt.Println("Square Goroutine Completed")
}

func cubes(ch chan string) {
	fmt.Println("Cube Goroutine Started")
	time.Sleep(1 * time.Second)

	result := "Cubes: "
	for i := 1; i <= 5; i++ {
		result += fmt.Sprintf("%d ", i*i*i)
	}

	ch <- result
	fmt.Println("Cube Goroutine Completed")
}

func fibonacci(ch chan string) {
	fmt.Println("Fibonacci Goroutine Started")
	time.Sleep(3 * time.Second)

	a, b := 0, 1
	result := "Fibonacci: "

	for i := 1; i <= 5; i++ {
		result += fmt.Sprintf("%d ", a)
		a, b = b, a+b
	}

	ch <- result
	fmt.Println("Fibonacci Goroutine Completed")
}

func main() {
	fmt.Println("Main function started")

	// Create a channel
	ch := make(chan string, 3)

	go squares(ch)
	go cubes(ch)
	go fibonacci(ch)

	// Collect and print results
	for i := 0; i < 3; i++ {
		fmt.Println(<-ch)
	}

	fmt.Println("Main function completed")
}
