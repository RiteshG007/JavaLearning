import java.util.Scanner;


public class elseifelseifExapmle {
	
	public static void main(String[] args) {
		
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter first number");
		int num1=scan.nextInt();
		
		System.out.println("Pls enter second number");
		int num2=scan.nextInt();
		
		System.out.println("Pls enter action");
		String act=scan.next();
		
		int result=0;
		
		if(act.equals("+"))
		{
			result=num1+num2;
			System.out.println("Sum="+result);
		}
		else if(act.equals("-"))
		{
			result=num1-num2;
			System.out.println("Sub="+result);
		}
		else if(act.equals("*"))
		{
			result=num1*num2;
			System.out.println("Mul="+result);
		}
		else if(act.equals("/"))
		{
			result=num1/num2;
			System.out.println("Div="+result);
		}
		else
		{
			System.out.println("Wrong action");
		}
		
		
		
		
		
		
		
	}

}
