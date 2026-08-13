package main

import "fmt"

func main() {
	var a, b, c float64
	var op string

	fmt.Println("Simple Calculator")
	fmt.Println("Enter 1 to 3 numbers:")
	fmt.Print("Number 1: ")
	fmt.Scan(&a)

	fmt.Print("Number 2: ")
	fmt.Scan(&b)

	fmt.Print("Number 3 (optional): ")
	fmt.Scan(&c)

	fmt.Print("Choose operation (+, -, *, /): ")
	fmt.Scan(&op)

	if op == "+" {
		fmt.Println("Result:", a+b+c)
	} else if op == "-" {
		fmt.Println("Result:", a-b-c)
	} else if op == "*" {
		fmt.Println("Result:", a*b*c)
	} else if op == "/" {
		fmt.Println("Result:", a/b/c)
	} else {
		fmt.Println("Invalid operation")
	}
}
