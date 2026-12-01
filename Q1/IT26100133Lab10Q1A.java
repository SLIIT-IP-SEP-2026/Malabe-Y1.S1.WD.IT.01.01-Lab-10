import java.util.Scanner;

public class IT26100133Lab10Q1A{
	
	public static void main(String[] args){
		
		// Declaring variables
		int marks;
		
		// Creating Scanner input 
		Scanner input = new Scanner (System.in);
		
		// Getting user input
		System.out.print("Enter the mark (0 - 100): ");
		marks = input.nextInt();
		
		// Validating the marks
		assert (marks >= 0 && marks <= 100): "Invalid Mark";
		System.out.println("Mark is Validated");
	}
}