import java.util.Scanner;


public class Operator {

	public static void main(String[] args) {
		
		double res=0;
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Please enter first number");
		double num1=scan.nextDouble();
				
		System.out.println("Please enter second number");
		double num2=scan.nextDouble();
		
		if((num1>0) && (num2>0))
		{
			res=num1/num2;
		}
		else
		{
			System.out.println("You cant pass 0 value");
		}
			
		System.out.println("Division=" +res);
		

	}

}
