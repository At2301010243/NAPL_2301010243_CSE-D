package main

import "testing"

// Test 1: Valid division
func TestDivide(t *testing.T) {
	got, err := divide(10, 2)

	if err != nil {
		t.Fatalf("Unexpected error: %v", err)
	}

	if got != 5 {
		t.Errorf("Expected 5, got %v", got)
	}
}

// Test 2: Division by zero
func TestDivideByZero(t *testing.T) {
	_, err := divide(10, 0)

	if err == nil {
		t.Error("Expected division by zero error")
	}
}

// Test 3: Valid square root
func TestSquareRoot(t *testing.T) {
	got, err := squareRoot(25)

	if err != nil {
		t.Fatalf("Unexpected error: %v", err)
	}

	if got != 5 {
		t.Errorf("Expected 5, got %v", got)
	}
}

// Test 4: Negative square root
func TestNegativeSquareRoot(t *testing.T) {
	_, err := squareRoot(-9)

	if err == nil {
		t.Error("Expected negative square root error")
	}
}

// Test 5: Valid input
func TestValidateInput(t *testing.T) {
	err := validateInput("Hello Go")

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}
}

// Test 6: Empty input
func TestEmptyInput(t *testing.T) {
	err := validateInput(" ")

	if err == nil {
		t.Error("Expected empty input error")
	}
}
