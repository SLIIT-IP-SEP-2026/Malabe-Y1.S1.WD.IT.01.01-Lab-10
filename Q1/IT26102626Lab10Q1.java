import java.util.Scanner;
public class IT26102626Lab10Q1{

	public static void main (String[]args){
		
		
		//Creating a Scanner object for input
		Scanner input = new Scanner(System.in);
		
		int mark;
		char grade;
		
		//Getting user input
		System.out.print("Enter the mark (0-100): ");
		mark = input.nextInt();
		
		//Using assertion to check if mark is in the valid range  
		assert (mark>=0 && mark<=100):"Invalid mark";
		
		//Determine grade based on mark
		if(mark>=75){
			grade = 'A';
		}else if(mark>=60){
			grade = 'B';
		}else if(mark>=50){
			grade = 'C';
		}else if(mark>=40){
			grade = 'D';
		}else{
			grade = 'F';
		}
		
		
		//Using assertion to check if the correct grade is assigned
		assert(mark >=75 && grade == 'A') ||
		(mark >=60 && mark <75 && grade == 'B') ||
		(mark >=50 && mark <60 && grade == 'C') ||
		(mark >=40 && mark <50 && grade == 'D') ||
		(mark <40 && grade == 'F'):"Incorrect Grade Assigned";
		
		//Displaying output
		System.out.println();
		System.out.println("Mark is Validated");
		System.out.println("The Grade for the Entered Mark is: " + grade);
	}
	
}