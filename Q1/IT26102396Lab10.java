import java.util.Scanner;

public class IT26102396Lab10{
	
	public static void main (String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println();
		System.out.print("Enter The Mark: ");
		double mark = input.nextDouble();
		
		assert (mark >= 0 && mark <= 100) : "Invalid Mark";
		
		System.out.println("Mark is Validated");
	}

}