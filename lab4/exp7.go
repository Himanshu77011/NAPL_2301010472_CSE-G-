package main

import (
	"fmt"
	"math"
	"strconv"
	"strings"
)

func Divide(numerator, denominator float64) (float64, error) {
	if denominator == 0 {
		return 0, fmt.Errorf("cannot divide by zero")
	}
	return numerator / denominator, nil
}

func SquareRoot(value float64) (float64, error) {
	if value < 0 {
		return 0, fmt.Errorf("cannot calculate the square root of a negative number: %g", value)
	}
	return math.Sqrt(value), nil
}

func ParseInput(input string) (float64, error) {
	trimmed := strings.TrimSpace(input)
	if trimmed == "" {
		return 0, fmt.Errorf("input cannot be empty")
	}

	value, err := strconv.ParseFloat(trimmed, 64)
	if err != nil {
		return 0, fmt.Errorf("invalid numeric input %q: %w", input, err)
	}
	return value, nil
}
