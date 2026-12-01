import java.util.Scanner;
public class IT26102407Lab10Q1{
	
	public static void main(String[]args){
		
		Scanner input = new Scanner(System.in);
		
		int marks;
		char grade;
		
		System.out.print("Enter the marks (0 - 100): ");
		marks = input.nextInt();
		
		System.out.println(" ");
		
		assert (marks <= 100) : "Invalid Mark";
		assert (marks >= 0) : "Invalid Mark";
		
		System.out.println("Mark is Validated");
		
		if (marks >= 75) {
            grade = 'A';
        } else if (marks >= 60) {
            grade = 'B';
        } else if (marks >= 50) {
            grade = 'C';
        } else if (marks >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }
		
		assert (
                (marks >= 75 && grade == 'A') ||
                (marks >= 60 && marks <= 74 && grade == 'B') ||
                (marks >= 50 && marks <= 59 && grade == 'C') ||
                (marks >= 40 && marks <= 49 && grade == 'D') ||
                (marks < 40 && grade == 'F')
        ) : "Incorrect Grade Assigned";

        System.out.println("The Grade for the Entered Mark is: " + grade);
		
	}
	
}