import java.util.Scanner;

  public class IT26102671Lab10Q1 {
  
     public static void main(String[] args) {
	 
       Scanner input = new Scanner(System.in);
	   System.out.print ("Enter the marks: ");
	   
	   int marks= input.nextInt();
	   
	   assert (marks >= 0 && marks <= 100) : "Invalid Marks";
	   
	   System.out.print ("Mark is validated:");
	  char grade;

        if (marks >= 75) {
            grade = 'A';
        } 
        else if (marks >= 60) {
            grade = 'B';
        } 
        else if (marks >= 50) {
            grade = 'C';
        } 
        else if (marks >= 40) {
            grade = 'D';
        } 
        else {
            grade = 'F';
        }

        // Verify the assigned grade using assertions
        assert (
            (marks >= 75 && grade == 'A') ||
            (marks >= 60 && marks <= 74 && grade == 'B') ||
            (marks >= 50 && marks <= 59 && grade == 'C') ||
            (marks >= 40 && marks <= 49 && grade == 'D') ||
            (marks < 40 && grade == 'F')
        ) : "Incorrect Grade Assigned";

        System.out.println("Your Grade is: " + grade);

        input.close();
    }
}
	 
	   
	 
	 
	 