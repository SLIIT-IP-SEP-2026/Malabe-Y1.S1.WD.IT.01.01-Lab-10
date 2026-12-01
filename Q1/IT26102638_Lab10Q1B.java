import java.util.Scanner;
 
 public class IT26102638_Lab10Q1B{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
	
		System.out.print("Enter the mark (0 - 100) : ");
		mark = input.nextInt();
	
		assert (mark <= 100 && mark >= 0) : "Invalid Mark";
		System.out.println("Mark is validated");
	
		char grade;
		if (mark >= 75){
			grade = 'A';
		} else if (mark >= 60){
			grade = 'B';
		} else if (mark >= 50){
			grade = 'C';
		} else if (mark >= 40){
			grade = 'D';
		} else {
			grade = 'F';
		}
		
		assert(
			(mark >= 75 && grade == 'A') ||
			(mark >= 60 && mark <=74 && grade =='B') ||
			(mark >= 50 && mark <=64 && grade =='C') ||
			(mark >= 40 && mark <=49 && grade =='D') ||
			(mark < 40 && grade grade == 'F')
			) : "Incorrect Grade Assingned";
			
			System.out.println("Grade is:" + grade);
	}
 }