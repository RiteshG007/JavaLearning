import java.util.Scanner;


public class ifelseExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		Operator
		1. Condtional <,>,>=,<=,==
		2. Assignment num1=5;
		3. Arithmetic +,-,*,/,%
		4. Logical  && || !*/
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Please enter first number");
		int num1=scan.nextInt();
		
		System.out.println("Please enter second number");
		int num2=scan.nextInt();		
		if(num1>num2)
		{
			System.out.println("Num1 is greater then num2");
		}
		else
		{
			System.out.println("Num2 is greater then num1");
		}
		
		System.out.println("Done");

	}

}
