import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.WebDriver;


public class PracticeTest {
	
	
	public static void main(String[] args) {
	
		/*WebDriver driver;	
	Set<String> set=driver.getWindowHandles();
	Iterator<String> iter=set.iterator();
	String firstWindow=iter.next();
	String secondWindow=iter.next();
	driver.switchTo().window(secondWindow);*/
	
	
		/*Scanner scan=new Scanner(System.in);
	System.out.println("Enter base of trianle:");
	double base=scan.nextDouble();
	
	System.out.println("Enter heght of trianle:");
	double height=scan.nextDouble();
	
	double Area=(base*height)/2;
	System.out.println("Area of Triangle:"+Area);*/
	
		/*int i,j,count=0;
		
		for(i=1;i<=10;i++)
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
				
			}
			if(count==1)
			{
				System.out.println(i);
			}
		}*/
		
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Enter any String:");
		String str=scan.nextLine();
		
		String rev="";
		int count=str.length();
		for(int i=count-1; i>=0; i--)
			rev=rev+str.charAt(i);
		if(str.equals(rev))
		{
			System.out.println("string is palindrom");
		}
		else
		{
			System.out.println("string is not palindrom");
		}*/
		
		
		//String[] arr={"1","2","3","4","5"};
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Enter first number: ");
		double num1=scan.nextDouble();
		
		System.out.println("Enter second number: ");
		double num2=scan.nextDouble();
		
		System.out.println("Enter third number: ");
		double num3=scan.nextDouble();
		
		if(num1>num2 || num1>num3)
		{
			System.out.println("highest number is :" +num1);
		}
		else
		{
			System.out.println("highest number is :" +num2);
		}*/
		
		/*int num=6;
		long fact=1;
		int i=1;
		
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		System.out.println("Factorial of "+num+" is:" +fact);*/
		
		
		/*
		*
		**
		***
		****
		***** */
		
		/*for(int i=0;i<5;i++)
		{
			for(int j=0;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}*/
		
		/*int i = 1;
		int num=7;
		int num1=0,num2=1;
		while(i<=num)
		{
			System.out.println(num1);
			int sumoftwo=num1+num2;
			num1=num2;
			num2=sumoftwo;
			i++;
			
		}*/
		
		/*1 2 3
		4 5 6
		7 8 9*/
		
		/*int number=1;
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				System.out.print(number+ "");
				++number;
			}
			System.out.println();
		}*/
		
		
		/*for(int i=1;i<=10;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(i*j+ "");
			}
			System.out.println();
		}
		*/
		
		
		/*String a = "Love";  
        String b = "You"; 
        System.out.println("Before swipe:" +a+ " " +b);
        a=a+b;
        System.out.println(a);
        b=a.substring(0, a.length()-b.length());
        System.out.println(b);
        a=a.substring(b.length());
        System.out.println(a);
        System.out.println("After swipe:" +a+ " " +b);*/
        
		
		/*String test="a1b2c3";
		String[] str=test.split("\\d");   //capital D for digits and small d for alphabet
		for(String i:str)
		{
			System.out.print(i);
		}*/
 
		
		//anagram string
		
		/*String str1="Brag";  
	    String str2="Grab"; 
	    
	    str1=str1.toLowerCase();
	    str2=str2.toLowerCase();
	    
	    //System.out.println(str1);
	    //System.out.println(str2);
	    
	    char[] string1=str1.toCharArray();
	    char[] string2=str2.toCharArray();
	    
	    Arrays.sort(string1);
	    Arrays.sort(string2);
	    
	    //System.out.println(string1);
	    //System.out.println(string2);
	    
	    if(Arrays.equals(string1, string2)==true)
	    {
	    	System.out.println("Strings are anagram");
	    }*/
		
        
		/*int [] arr = {1, 2, 3, 4, 5}; 
		System.out.print("original order is:");
		for(int i=0;i<arr.length-1;i++)
		{
			System.out.print(arr[i]+ " ");
		}
		System.out.println();
		System.out.print("Reverse order is:");
		for(int j=arr.length-1;j>0;j--)
		{
			System.out.print(arr[j]+ " ");
		}
		*/
		
		/*int [] arr = new int [] {5, 2, 8, 7, 1};  
		Arrays.sort(arr);
		for(int a:arr)
		System.out.println(a);*/
		
		
		/*
		 String str="Great Power";  
		StringBuffer newStr=new StringBuffer(str);
		
		for(int i=0;i<str.length();i++)
		{
			if(Character.isLowerCase(str.charAt(i)))
			{
				newStr.setCharAt(i, Character.toUpperCase(str.charAt(i)));
			}
			else
			{
				newStr.setCharAt(i, Character.toLowerCase(str.charAt(i)));
			}
				
		}
		System.out.println(newStr);*/
		
		
		/*ArrayList<String> ar1=new ArrayList<String>(Arrays.asList("QA","Selenium","Test"));
		  System.out.println(ar1);
		  Iterator<String> itr=ar1.iterator();
		  while(itr.hasNext())
		  {
			  System.out.println(itr.next());
		  }*/
		
		//How to split numbers, digits and special chars from the string
		
				/*String str="geeks01$$for02geeks03!@!!";
				
				StringBuffer alpha = new StringBuffer();
				StringBuffer  num = new StringBuffer();
				StringBuffer special = new StringBuffer();
				         
				        for (int i=0; i<str.length(); i++)
				        {
				            if (Character.isDigit(str.charAt(i)))
				                num.append(str.charAt(i));
				            else if(Character.isAlphabetic(str.charAt(i)))
				                alpha.append(str.charAt(i));
				            else
				                special.append(str.charAt(i));
				        }
				      
				        System.out.println(alpha);
				        System.out.println(num);
				        System.out.println(special);*/
		
		//Program to replace lower-case characters with upper-case and vice versa
		
				/*String str="Great Power";  
				
				StringBuffer newStr=new StringBuffer(str);
				
				for(int i=0; i<=str.length()-1; i++)
				{
					if(Character.isLowerCase(str.charAt(i)))
					{
						newStr.setCharAt(i, Character.toUpperCase(str.charAt(i)));
					}
					else if(Character.isUpperCase(str.charAt(i)))
					{
						newStr.setCharAt(i, Character.toLowerCase(str.charAt(i)));
					}
					
				}
				System.out.println("String after case conversion : " + newStr); */ 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
