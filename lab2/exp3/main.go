package main

import "fmt"

func main() {
	students := []string{"Alice", "Bob", "Charlie"}

	fmt.Println("Initial slice:", students)

	students = append(students, "David")
	fmt.Println("After adding David:", students)

	index := 1
	students = append(students[:index], students[index+1:]...)
	fmt.Println("After removing index 1:", students)

	students[1] = "Eve"
	fmt.Println("After updating index 1:", students)

	marks := map[string]int{
		"Math":    85,
		"Science": 90,
		"English": 78,
	}

	fmt.Println("\nInitial map:", marks)

	marks["Computer"] = 95
	fmt.Println("After inserting Computer:", marks)

	delete(marks, "English")
	fmt.Println("After deleting English:", marks)

	subject := "Math"
	mark, exists := marks[subject]

	if exists {
		fmt.Printf("Lookup %s: %d\n", subject, mark)
	} else {
		fmt.Printf("Lookup %s: subject not found\n", subject)
	}

	fmt.Println("Final map:", marks)
}
