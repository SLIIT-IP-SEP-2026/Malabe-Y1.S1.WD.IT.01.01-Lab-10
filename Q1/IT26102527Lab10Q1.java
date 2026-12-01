import java.util.Scanner;

public class IT26102527Lab10Q1{
	public static void main(String [] args){
		
		
		//creating Scanner object
		
		Scanner input = new Scanner (System.in);
		int mark;
		char grade;
	
		//Obtaining user inputs
		
		System.out.print("Enter the marks(0-100): ");
		mark =  input.nextInt();
		
		//validating marks using assert
		
		assert (0<= mark && mark <=100):"Invalid Mark";
		
		System.out.println();
		System.out.println("Mark is Validated");
		
		
		//checking for grade
		
		if (mark >= 75){
			grade = 'A';
		}
		
		else if (mark >= 60){
			grade = 'B';
		}
		
		else if (mark >= 50){
			grade = 'C';
		}
		
		else if (mark >= 40){
			grade = 'D';
		}
		else{
			grade ='F';
		}
		
		//validating grade for assertion
		assert  (mark>= 75 && grade == 'A')||
				(mark>= 60 && grade == 'B')||
				(mark>= 50 && grade == 'C')||
				(mark>= 40 && grade == 'D')||
				(mark <40&& grade == 'F'):"Invalid Grade Assigned";
		System.out.println("The Grade for the entered mark is: "+ grade);
	}
	
	
	
	
}