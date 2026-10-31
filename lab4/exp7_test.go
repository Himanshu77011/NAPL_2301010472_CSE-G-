package main

import "testing"

func TestDivide(t *testing.T) {
	got, err := Divide(12, 3)
	if err != nil {
		t.Fatalf("Divide(12, 3) returned an unexpected error: %v", err)
	}
	if got != 4 {
		t.Errorf("Divide(12, 3) = %g, want 4", got)
	}

	if _, err := Divide(12, 0); err == nil {
		t.Fatal("Divide(12, 0) should return an error")
	} else if err.Error() != "cannot divide by zero" {
		t.Errorf("Divide(12, 0) error = %q, want a division-by-zero message", err)
	}
}

func TestSquareRoot(t *testing.T) {
	got, err := SquareRoot(25)
	if err != nil {
		t.Fatalf("SquareRoot(25) returned an unexpected error: %v", err)
	}
	if got != 5 {
		t.Errorf("SquareRoot(25) = %g, want 5", got)
	}

	if _, err := SquareRoot(-4); err == nil {
		t.Fatal("SquareRoot(-4) should return an error")
	} else if err.Error() != "cannot calculate the square root of a negative number: -4" {
		t.Errorf("SquareRoot(-4) error = %q, want a negative-number message", err)
	}
}

func TestParseInput(t *testing.T) {
	got, err := ParseInput(" 42.5 ")
	if err != nil {
		t.Fatalf("ParseInput with a number returned an unexpected error: %v", err)
	}
	if got != 42.5 {
		t.Errorf("ParseInput(\" 42.5 \" ) = %g, want 42.5", got)
	}

	if _, err := ParseInput(" \t\n "); err == nil {
		t.Fatal("ParseInput with empty input should return an error")
	} else if err.Error() != "input cannot be empty" {
		t.Errorf("ParseInput empty-input error = %q, want an empty-input message", err)
	}

	if _, err := ParseInput("not a number"); err == nil {
		t.Fatal("ParseInput with non-numeric input should return an error")
	}
}
