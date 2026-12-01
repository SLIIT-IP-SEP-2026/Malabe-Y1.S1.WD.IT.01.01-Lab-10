import java.util.Scanner;

public class IT26102656Lab10Q1A{
    public static void main (String[]args){
		Scanner input = new Scanner(System.in);
		
		int mark;
		
		System.out.print("Enter the mark : ");
		mark = input.nextInt();
		
		assert (mark >= 0 && mark <= 100): "Invalid Mark";
		

		System.out.println("Mark is Validated");
	}
}