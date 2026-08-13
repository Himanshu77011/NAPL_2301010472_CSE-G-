package main

import "fmt"

func main() {
	var a, b, c float64
	var op string

	fmt.Println("enter first number:")
	fmt.Scanln(&a)

	fmt.Println("enter second number:")
	fmt.Scanln(&b)

	fmt.Println("enter third number:")
	fmt.Scanln(&c)

	fmt.Println("enter operator (+ - * /):")
	fmt.Scanln(&op)

	if op == "+" {
		fmt.Println(a + b + c)
	} else if op == "-" {
		fmt.Println(a - b - c)
	} else if op == "*" {
		fmt.Println(a * b * c)
	} else if op == "/" {
		fmt.Println(a / b / c)
	} else {
		fmt.Println("invalid operator")
	}
}
