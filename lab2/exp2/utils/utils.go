package utils

import (
	"strings"
)

// Reverse returns the reverse of the input string
func Reverse(s string) string {
	runes := []rune(s)
	for i, j := 0, len(runes)-1; i < j; i, j = i+1, j-1 {
		runes[i], runes[j] = runes[j], runes[i]
	}
	return string(runes)
}

// CountVowels counts the number of vowels in the input string
func CountVowels(s string) int {
	count := 0
	for _, char := range strings.ToLower(s) {
		if char == 'a' || char == 'e' || char == 'i' || char == 'o' || char == 'u' {
			count++
		}
	}
	return count
}

// Factorial calculates and returns the factorial of n
func Factorial(n int) int {
	if n < 0 {
		return -1 // Error case
	}
	if n == 0 || n == 1 {
		return 1
	}
	result := 1
	for i := 2; i <= n; i++ {
		result *= i
	}
	return result
}

// Power returns base raised to the power of exp (base^exp)
func Power(base, exp int) int {
	if exp < 0 {
		return 0 // Simplified for integers
	}
	result := 1
	for i := 0; i < exp; i++ {
		result *= base
	}
	return result
}
