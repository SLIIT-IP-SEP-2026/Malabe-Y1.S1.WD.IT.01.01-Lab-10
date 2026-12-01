import java.util.Scanner;

public class IT26102656Lab10Q1B{
    public static void main (String[]args){
		
		// Create Scanner object to get user inputs
		Scanner input = new Scanner(System.in);
		
		int mark;
		char grade;
		
		System.out.print("Enter the mark : ");
		mark = input.nextInt();
		
		// First Assertion - To check if the mark is valid
		assert (mark >= 0 && mark <= 100): "Invalid Mark";
		
		// Assigning a grade for the mark
		if (mark<40){
			grade = 'F';
		}else if (mark<50){
			grade = 'D';
		}else if (mark<60){
			grade = 'C';
		}else if (mark<70){
			grade = 'B';
		}else{
			grade = 'A';
		}
		
		// Second Assertion - To check if the grade is assigned correctly
		assert(
			(mark >= 75 && grade == 'A') ||
			(mark >= 60 && mark <=74 && grade =='B') ||
			(mark >= 50 && mark <=64 && grade =='C') ||
			(mark >= 40 && mark <=49 && grade =='D') ||
			(mark < 40 && grade == 'F')
			) : "Incorrect Grade Assingned";
		
		System.out.println();
		System.out.println("Mark is Validated");
		System.out.println("The Grade for the Entered Mark is: "+ grade);
	}
	
}