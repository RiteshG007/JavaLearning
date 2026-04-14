import java.util.Arrays;
import java.util.Scanner;

public class StringFunctions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*String str="Mr. Narendra Modi";
		String str3="Mr. narendra Modi";
		
		String p="Your order no. is XX1234545455534534534354435435435350 have been placed successfully";
		
		System.out.println(p.trim());
		
		String newstr=str.toLowerCase();		
		System.out.println(newstr);
		
		System.out.println(str.toLowerCase());
		System.out.println(str.toUpperCase());
		System.out.println(str.length());
		System.out.println(str.indexOf("Narendra"));
		System.out.println(str.charAt(4));
		
		
		System.out.println(str.substring(4));
		
		System.out.println(str.substring(4,12));		
		System.out.println(p.substring(p.indexOf("is")+2,p.indexOf("have")).trim()); */
		
		
		//find out count of char "a" from str string
		
		/*int count=str.length();
		String str2=str.replace("a", "");
		System.out.println(str2);
		int count2=str2.length();
		System.out.println("Char count of a="+(count-count2));*/
		
		 
		//find out count of char "a" from str string usiing loop
		
		/*
		 int counter=0;
		for(int i=0;i<str.length();i++)
		{
			String ch=str.substring(i,i+1);
			if(ch.equals("a"))
			{
				counter=counter+1;
			}
		}
		
		System.out.println("Char a count="+counter);
		
		
		System.out.println(str.replace("Modi", "Damodar Das Modi"));
		
		
		System.out.println(str.equals(str3));
		System.out.println(str.equalsIgnoreCase(str3));
		
		System.out.println(str.startsWith("Mr."));
		System.out.println(str.endsWith("Modi"));
		System.out.println(str.contains("Nare"));*/
				
		// find occurrences of character in a string
		
		/*String input = "aaaabbccAAdd";
		  char search = 'a';             // Character to search is 'a'.
		  
		  int count1=0;
		  for(int i=0; i<input.length(); i++)
		  {
		      if(input.charAt(i) == search)
		      count1++;
		  }
		  
		  System.out.println("The Character '"+search+"' appears "+count1+" times.");
		  }*/
		
		//Capital letter only from the string
				
		/*Scanner in = new Scanner(System.in);
	      String isUp = "";
	      System.out.print("Please give a string: ");
	      String x = in.next();
	      int z = x.length();
	      for(int y = 0; y<z; y++){
	         if(Character.isUpperCase(x.charAt(y))){
	            char w = x.charAt(y);
	            isUp = isUp + w + " ";
	         }
	      }
	      System.out.println("The uppercase characters are " + isUp);*/
		
		// reverse string using string builder
		
		/*String input = "Geeks for Geeks";
		 
        StringBuilder input1 = new StringBuilder();
        
        input1.append(input);
        input1.reverse();
        System.out.println(input1);*/
	      
     // reverse string using array
				
		/*String input="ILove You";
		char[] newString= input.toCharArray();
		for(int i=newString.length-1; i>0; i--)
			System.out.print(newString[i]);*/
		
		// reverse string using scanner
		
		/*Scanner scan = new Scanner(System.in);
		System.out.println("Enter any string: ");
		String str=scan.nextLine();
		
		for(int i=str.length()-1; i>=0; i--)
		System.out.print(str.charAt(i));*/
		
		//print alternate characters from the string
		
		/*String str="RiteshGedam";
		
		//for(int i=0; i<str.length(); i+=2)
		//System.out.print(str.charAt(i));
		
		for(int i=0; i<str.length(); i++)
		if(i%2==0)
		{
			System.out.print(str.charAt(i));
		}*/
		
		//Sort particular array in java
		
		/*int[] arr=new int[] {20,10,50,6,9,100};
		//int arr[]=new int[] {20,10,50,6,9,100};
		
		Arrays.sort(arr);
		System.out.println("Elements of array sorted in ascending order: ");  
		for (int i = 0; i < arr.length; i++)   
		System.out.println(arr[i]);*/
		
		//Palindrome from string
		
		/*String str="NitiN";
		
		StringBuffer sb=new StringBuffer(str);
		sb.reverse();
		String newStr =sb.toString();
			
		if(str.equals(newStr))
		{
			System.out.println("palindrom");
		}
		else
		{
			System.out.println("not palindrom");
		}*/
		
		//==========================
		
		// How to Find a word or substring in String
		
		/*String str = "This sentance contains find me string";
		System.out.println(str);
		String find = "find me";
		int i = str.indexOf(find);
		if(i>0)
			System.out.println(str.substring(i, i+find.length()));
		else 
			System.out.println("string not found");*/
		
		//====================
		
		/*String str = "This sentance contains find me string";
		System.out.println(str);
		String str1 = "find me";
		boolean val = str.contains(str1);
		if(val)
			System.out.println("String found: "+str1);
		else 
			System.out.println("string not found");*/
		
		
	//How to concat multiple strings
		
		/*String str1 = "Hello";  
        String str2 = "Javatpoint";  
        String str3 = "Reader";  
        // Concatenating one string   
        //String str4 = str1.concat(str2);          
       // System.out.println(str4);  
        // Concatenating multiple strings  
        String str5 = str1.concat(str2).concat(str3);  
        System.out.println(str5);  */
		
		
		

		
		
		
		

	}

}
