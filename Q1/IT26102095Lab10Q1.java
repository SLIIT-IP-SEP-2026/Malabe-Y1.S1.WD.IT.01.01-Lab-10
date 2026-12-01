import java.util.Scanner;

public class IT26102095Lab10Q1 {
    public static void main(String[] args) {
		
		Scanner input=new Scanner(System.in);
		int mark;
		System.out.print("Enter the mark : ");
		mark=input.nextInt();
		assert mark>=0 && mark<=100 :"Invalid marks";
		System.out.println("Mark is Validated");
		
		char grade;
		if(mark>=75){
			grade='A';
	}
	else if(mark>=60){
		   grade='B';
	}
	else if(mark>=50){
	       grade='C';
    }else if(mark>=40){
           grade='D';
	}
	else{
		grade='F';
	}
	assert (mark>=75 && mark<=100 && grade=='A')
	 || (mark>=60 && mark<75 && grade=='B')
	 || (mark>=50 && mark<60 && grade=='C')
	 || (mark>=40 && mark<50 && grade=='D')
	 || (mark<40 && grade=='F')
	 :"Incorrect Grade Assigned";
	 System.out.println("The grade for the entered mark  is:" +grade);
}
}
		
		
		