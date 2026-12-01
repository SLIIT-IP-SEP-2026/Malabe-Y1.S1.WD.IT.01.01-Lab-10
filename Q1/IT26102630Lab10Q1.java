import java.util.Scanner;

public class IT26102630Lab10Q1 {

    public static void main(String[] args) {
		
		// Create a Scanner object for input
		Scanner input = new Scanner(System.in);
	
		System.out.println();
        System.out.print("Enter the mark (0 - 100): ");
		
        int mark = input.nextInt();
        
		 // Assertion: the mark must be within 0 to 100
        assert mark >= 0 && mark <= 100 : "Invalid Mark";

        System.out.println("Mark is Validated");

        // Determine the grade and print
        if (mark >= 75) {
            assert mark >= 75 && mark <= 100 : "Incorrect Grade Assigned";
            System.out.println("The Grade for the Entered Mark is: A");
			
        } 
		else if (mark >= 60) {
            assert mark >= 60 && mark <= 74 : "Incorrect Grade Assigned";
            System.out.println("The Grade for the Entered Mark is: B");
			
        } 
		else if (mark >= 50) {
            assert mark >= 50 && mark <= 59 : "Incorrect Grade Assigned";
            System.out.println("The Grade for the Entered Mark is: C");
			
        } 
		else if (mark >= 40) {
            assert mark >= 40 && mark <= 49 : "Incorrect Grade Assigned";
            System.out.println("The Grade for the Entered Mark is: D");
			
        } 
		else {
            assert mark >= 0 && mark <= 39 : "Incorrect Grade Assigned";
            System.out.println("The Grade for the Entered Mark is: F");
        }
	}
}