package main

import (
	"fmt"
	"time"
)

type Result struct {
	Task  string
	Value int
}

func main() {
	results := make(chan Result, 3)

	go func() {
		fmt.Println("Squares goroutine started")
		time.Sleep(100 * time.Millisecond)
		sum := 0
		for number := 1; number <= 5; number++ {
			sum += number * number
		}
		fmt.Println("Squares goroutine completed")
		results <- Result{Task: "Sum of squares (1-5)", Value: sum}
	}()

	go func() {
		fmt.Println("Cubes goroutine started")
		time.Sleep(100 * time.Millisecond)
		sum := 0
		for number := 1; number <= 5; number++ {
			sum += number * number * number
		}
		fmt.Println("Cubes goroutine completed")
		results <- Result{Task: "Sum of cubes (1-5)", Value: sum}
	}()

	go func() {
		fmt.Println("Fibonacci goroutine started")
		time.Sleep(100 * time.Millisecond)
		previous, current := 0, 1
		for index := 0; index < 10; index++ {
			previous, current = current, previous+current
		}
		fmt.Println("Fibonacci goroutine completed")
		results <- Result{Task: "10th Fibonacci number", Value: previous}
	}()

	for count := 0; count < 3; count++ {
		result := <-results
		fmt.Printf("%s: %d\n", result.Task, result.Value)
	}
}
