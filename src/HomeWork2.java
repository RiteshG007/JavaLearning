import java.util.Scanner;


public class HomeWork2 {

	public static void main(String[] args) {
		
		//Program for Student Marks
		
		/*Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter Marks of student between 0 to 100:");
		int marks=scan.nextInt();
		
		if(marks>=80 && marks<=100)
		{
			System.out.println("Student is Very good");
		}
		else if(marks>=60 && marks<80)
		{
			System.out.println("Student is Good");
		}
		else if(marks>=35 && marks<=60)
		{
			System.out.println("Student is Average");
		}
		else if(marks<=35 && marks>=0)
		{
			System.out.println("Student is failed");
		}
		else 
		{
			System.out.println("Wrong input. You must enter number between 0 to 100 only");
		}
		*/
		
		
		
		//Program to find out largest from 3 numbers
		
        /*Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter First Number:");
		double num1=scan.nextDouble();
		
		System.out.println("Enter Second Number:");
		double num2=scan.nextDouble();
		
		System.out.println("Enter Third Number:");
		double num3=scan.nextDouble();
		
		if(num1>num2 && num1>num3)
		{
			System.out.println("Largest number is:" +num1);
		}
		else if(num2>num3 && num2>num1)
		{
			System.out.println("Largest number is:" +num2);
		}
		else
		{
			System.out.println("Largest number is:" +num3);
		}*/
			
		
		//Program to check number is positive or negative
		
		/*Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter any Number:");
		double num=scan.nextDouble();
		
		if(num>=0)
		{
			System.out.println("Number is positive");
		}
		else
		{
			System.out.println("Number is negative");
		}*/
		
		
		//Program to check number is even or odd
		
		/*Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter any Number:");
		double num=scan.nextDouble();
		
		if(num%2==0)
		{
			System.out.println("Entered number is Even");
		}
		else
		{
			System.out.println("Entered number is Odd");
		}*/
		
		
		//Sunday to Monday print using number 1 to 7 using else if else if
		
		/*Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter any Number:");
		double num=scan.nextDouble();
		
		if(num==1)
		{
			System.out.println("Today is Sunday");
		}
		else if(num==2)
			{
				System.out.println("Today is Monday");
			}
		else if(num==3)
		{
			System.out.println("Today is Tuesday");
		}
		else if(num==4)
		{
			System.out.println("Today is Wednesday"); 
		}
		else if(num==5)
		{
			System.out.println("Today is Thursday");
		}
		else if(num==6)
		{
			System.out.println("Today is Friday");
		}
		else if(num==7)
		{
			System.out.println("Today is Saturday");
		}
		else
		{
			System.out.println("Wrong number entered");
		}
		*/
		
		//Program for Calculator using Switch
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter first number");
		double num1=scan.nextDouble();
		
		System.out.println("Pls enter second number");
		double num2=scan.nextDouble();
		
		System.out.println("Pls enter action");
		String act=scan.next();
		
		double result=0;
		
		switch(act)
		{
		case "+":
			result=num1+num2;
			System.out.println("Sum=" +result);
			break;
		case "-":
			result=num1-num2;
			System.out.println("Sub=" +result);
			break;
		case "*":
			result=num1*num2;
			System.out.println("Mul=" +result);
			break;
		case "/":
			result=num1/num2;
			System.out.println("Div=" +result);
			break;
		default :
			System.out.println("Wrong Entry");
			
		}*/
		
		
		//Program to find the factorial of any given number using while loop
				
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter any positive number");
		int num=scan.nextInt();
		
		long fact=1;
		int i=1;
		
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		System.out.println("Factorial of number:" +fact);*/
		
		
		//Program to find the factorial of any given number using for loop
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter any positive number");
		int num=scan.nextInt();
		
		long fact=1;
		int i;
		
		for (i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		System.out.println("Factorial of number:" +fact);
		*/
		
		//program to Print the all even numbers between given range.
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter starting number");
		int num1=scan.nextInt();
		
		System.out.println("Pls enter end number");
		int num2=scan.nextInt();
		
		System.out.println("The Even Numbers are:");
		int i;
		
		for(i=num1; i<=num2; i++)
		{
			if(i%2==0)
			{
				System.out.print(i + " ");
				
			}
		 
		}*/
		
		
		
		//Program for to print all prime number btw given range - output getting wrong
		
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter starting number");
		int num1=scan.nextInt();
		
		System.out.println("Pls enter end number");
		int num2=scan.nextInt();
		
		System.out.println("All prime numbers are:");
		
		int count=0, i,j;
		
		for(i=num1;i<=num2;i++)
		{
			for(j=2;j<i;j++)
			{
				if(i%j==0)
				{
					count=0;
					break;
				}
				else
				{
					count=1;
				}
				if(count==1);
				{
					System.out.println(i);
				}
			}
		}*/
		
		
		//Print table of number 2 in 2*1=2 format
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter any number");
		int n=scan.nextInt();
		int i;
		
		for(i=1;i<=10;i++ )
		{
			System.out.println(n+"*"+i+"="+n*i);
		}*/
		
		
		
		
		//Program for Displaying Fibonacci Sequence using while loop
		
		/*int count = 7, num1 = 0, num2 = 1;
        System.out.print("Fibonacci Series of "+count+" numbers:");

        int i=1;
        while(i<=count)
        {
            System.out.print(num1+" ");
            int sumOfPrevTwo = num1 + num2;
            num1 = num2;
            num2 = sumOfPrevTwo;
            i++;
        }*/
		
		//Program for verify input number is Fibonacci or not using while loop
		
		/*Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter positive number :");
         
        int inputNumber = sc.nextInt();
                 
        int num1 = 0;
         
        int num2 = 1;
         
        int num3 = 0;
         
        while (num3 < inputNumber)
        {
            num3 = num1 + num2;
             
            num1 = num2;
             
            num2 = num3;
        }
         
        if(num3 == inputNumber)
        {
            System.out.println("Number belongs to Fibonacci series");
        }
        else
        {
            System.out.println("Number doesn't belongs to Fibonacci series");
        }*/
		
		
		
		
		
		
		
		
		
		
		
	}

}
