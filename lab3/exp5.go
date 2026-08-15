package main

import "fmt"

type Student struct {
	Name  string
	Roll  int
	Marks float64
}

func modifyValue(num *int) {
	fmt.Println("Inside function before change:", *num)
	*num = 50
	fmt.Println("Inside function after change:", *num)
}

func main() {
	// (1) declare a variable, print address using & and access value using *
	value := 10
	fmt.Println("Original value:", value)
	fmt.Println("Address of value:", &value)
	fmt.Println("Value accessed via pointer:", *(&value))

	// (2) pass-by-reference using pointer parameter
	fmt.Println("\nBefore calling modifyValue:", value)
	modifyValue(&value)
	fmt.Println("After calling modifyValue:", value)

	// (3) allocate a struct using new() and access/modify fields through pointer
	student := new(Student)
	student.Name = "Alice"
	student.Roll = 101
	student.Marks = 92.5

	fmt.Println("\nStudent details after initialization:")
	fmt.Println("Name:", student.Name)
	fmt.Println("Roll:", student.Roll)
	fmt.Println("Marks:", student.Marks)

	student.Name = "Bob"
	student.Roll = 102
	student.Marks = 95.0

	fmt.Println("\nStudent details after modification:")
	fmt.Printf("Name: %s\n", student.Name)
	fmt.Printf("Roll: %d\n", student.Roll)
	fmt.Printf("Marks: %.2f\n", student.Marks)
}
