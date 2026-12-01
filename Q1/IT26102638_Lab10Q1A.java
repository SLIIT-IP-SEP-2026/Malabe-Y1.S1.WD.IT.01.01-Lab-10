import java.util.Scanner;
 
 public class IT26102638_Lab10Q1A{
	public static void main(String[] args){
        
		Scanner input = new Scanner(System.in);
	
		int mark;
	
		System.out.print("Enter the mark : ");
		mark = input.nextInt();
	
		assert (mark <= 100 && mark >= 0) : "Invalid Mark";
		System.out.println("Mark is validated");
	
	}
 
 }