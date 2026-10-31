package main

import (
	"fmt"
	"math"
	"strings"
)

// Function 1: Division
func divide(a, b float64) (float64, error) {
	if b == 0 {
		return 0, fmt.Errorf("division error: denominator cannot be zero")
	}
	return a / b, nil
}

// Function 2: Square root
func squareRoot(n float64) (float64, error) {
	if n < 0 {
		return 0, fmt.Errorf("square root error: cannot calculate square root of a negative number")
	}
	return math.Sqrt(n), nil
}

// Function 3: Validate input
func validateInput(input string) error {
	if strings.TrimSpace(input) == "" {
		return fmt.Errorf("input error: input cannot be empty")
	}
	return nil
}

// Main function
func main() {
	fmt.Println("--- Error Handling Demonstration ---")

	// Division
	result, err := divide(10, 2)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("10 / 2 =", result)
	}

	// Division by zero
	_, err = divide(10, 0)
	if err != nil {
		fmt.Println("Error:", err)
	}

	// Square root
	result, err = squareRoot(25)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Square root of 25 =", result)
	}

	// Negative square root
	_, err = squareRoot(-9)
	if err != nil {
		fmt.Println("Error:", err)
	}

	// Valid input
	err = validateInput("Hello Go")
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Input is valid")
	}

	// Empty input
	err = validateInput("   ")
	if err != nil {
		fmt.Println("Error:", err)
	}
}
