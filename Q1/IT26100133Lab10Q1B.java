import java.util.Scanner;

public class IT26100133Lab10Q1B{
	
	public static void main(String[] args){
		
		// Declaring variables
		int marks;
		
		// Creating Scanner input 
		Scanner input = new Scanner (System.in);
		
		// Getting user input
		System.out.print("Enter the mark (0 - 100): ");
		marks = input.nextInt();
		System.out.println(" ");
		
		// Validating the marks
		assert (marks >= 0 && marks <= 100): "Invalid Mark";
		System.out.println("Mark is Validated");
		
		// Declaring grades
		char grade;
		
		if (marks >= 75)
			grade = 'A';
		else if (marks >= 60)
			grade = 'B';
		else if (marks >= 50)
			grade = 'C';
		else if (marks >= 40)
			grade = 'D';
		else
			grade = 'F';
		
		// Verifying the grades
		assert (
		(marks >= 75 && grade == 'A') ||
		(marks >= 60 && grade == 'B') ||
		(marks >= 50 && grade == 'C') ||
		(marks >= 40 && grade == 'D') ||
		(marks < 40 && grade == 'F')
		): "Incorrect Grade Assigned";
		
		System.out.println("The Grade for the Entered Mark is: " + grade );
		
		
	}
	

}