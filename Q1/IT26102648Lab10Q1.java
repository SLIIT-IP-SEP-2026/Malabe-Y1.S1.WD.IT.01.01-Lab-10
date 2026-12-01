import java.util.Scanner;

public class IT26102648Lab10Q1{
	
	public static char gradeDetermination(int mark){
		//checking the grade
		if (mark>=75){
			return 'A';
		} else if (mark>=60){
			return 'B';
		} else if (mark>= 50){
			return 'C';
		} else if (mark>=40){
			return 'D';
		} else{
			return 'F';
		}
	}
	
	public static void testGradeDetermination(int mark, char grade){
		assert (mark >= 75 && grade == 'A')||
				(mark >= 60 && mark < 75 && grade == 'B')||
				(mark >= 50 && mark < 60 && grade == 'C')||
				(mark >= 40 && mark < 50 && grade == 'D')||
				(mark < 40 && grade =='F') : "Incorrect Grade Assigned";
	}
	
	public static void main(String[]args){
		//scanner declaration
		Scanner input = new Scanner(System.in);
		
		//getting the input for marks
		System.out.print("Enter the mark (0 - 100): ");
		int mark = input.nextInt();
		
		//testing the mark validation
		assert ((mark <= 100)&&(mark >= 0)) : "Invalid Mark";
		System.out.println("Mark is Validated");
		
		//grade determination
		char grade = gradeDetermination(mark);
		
		//testing the grade determinations
		testGradeDetermination(mark,grade);
		
		//printing the grade
		System.out.println("The Grade for the Entered Mark is: "+ grade);
	}
}