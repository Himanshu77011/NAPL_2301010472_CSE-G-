package main

import "fmt"

func main() {
	var mark int
	for {
		fmt.Print("Enter marks (0-100): ")
		_, err := fmt.Scan(&mark)
		if err != nil {
			fmt.Println("Invalid input: please enter a number")
			continue
		}
		if mark < 0 || mark > 100 {
			fmt.Println("Out of range: marks must be between 0 and 100")
			continue
		}
		break
	}

	if mark >= 90 {
		fmt.Println("Grade: A")
	} else if mark >= 80 {
		fmt.Println("Grade: B")
	} else if mark >= 70 {
		fmt.Println("Grade: C")
	} else if mark >= 60 {
		fmt.Println("Grade: D")
	} else if mark >= 40 {
		fmt.Println("Grade: E")
	} else {
		fmt.Println("Grade: F")
	}
}
