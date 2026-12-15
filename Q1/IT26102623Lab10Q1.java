import java.util.Scanner;
public class IT26102623Lab10Q1
{
	public static void main(String[]args)
	{
		//Create a new Scanner object
		Scanner input = new Scanner(System.in);
		
		//Get a user input
		System.out.print("Enter the mark : ");
		int marks = input.nextInt() ;
		char grade ; 
		
		//Validate the marks
		assert (marks <= 100)  : "Invalid marks" ;
		assert (marks >= 0) : "Invalid marks" ;
		System.out.println("Marks is validated") ;
		
		//Printing the results
		if(marks >= 75)
			grade = 'A' ;
		else if (marks >= 60)
			grade = 'B' ;
		else if (marks >= 50)
			grade = 'C' ;
		else if (marks >= 40)
			grade = 'S' ;
		else 
			grade = 'F' ;
		
		assert (grade== 'A' || grade== 'B' || grade== 'C' || grade== 'S' || grade== 'F') : "Invalid marks" ;
		
		System.out.println("The grade for the entered marks is : "+ grade);
		
		
	}
}