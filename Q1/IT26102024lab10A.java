import java.util.Scanner;

public class Lab10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the mark");
		int mark = input.nextInt();
		
		assert (mark >= 0 && mark <= 100): "invalid mark";
		
		System.out.println("Mark is Validated");
	}
	
}
		