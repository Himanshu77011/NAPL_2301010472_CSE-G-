package main

import (
	"fmt"
	"lab2/exp2/utils"
)

func main() {
	fmt.Println("=== String Manipulation Functions ===")

	// Test Reverse function
	originalStr := "Hello"
	reversedStr := utils.Reverse(originalStr)
	fmt.Printf("Original String: %s\n", originalStr)
	fmt.Printf("Reversed String: %s\n\n", reversedStr)

	// Test CountVowels function
	testStr := "Programming"
	vowelCount := utils.CountVowels(testStr)
	fmt.Printf("String: %s\n", testStr)
	fmt.Printf("Vowel Count: %d\n\n", vowelCount)

	fmt.Println("=== Mathematical Utility Functions ===")

	// Test Factorial function
	num := 5
	fact := utils.Factorial(num)
	fmt.Printf("Factorial of %d: %d\n", num, fact)

	// Test Power function
	base := 2
	exp := 8
	result := utils.Power(base, exp)
	fmt.Printf("%d raised to power %d: %d\n", base, exp, result)
}
