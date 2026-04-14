import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;

import javax.xml.stream.events.Characters;


public class HomeWork4Best {

	public static void main(String[] args) {
		
//Program to calculate the area of rectangle
		
		/*int width=5;  
		int height=10;  
		int area=width*height;  
	    System.out.println("Area of rectangle="+area);*/  

		
//Program to find the volume of cylinder	
		
		/*int height=38;  
		int radius=35;  
		double pie=3.14285714286;  
		double volume=pie*(radius*radius)*height;  
	    System.out.println("Volume of the cylinder="+volume);  */
		
//Program to convert Celsius into Fahrenheit
		
		/*float Fahrenheit, Celsius;  
		Celsius= 13;  
		Fahrenheit =((Celsius*9)/5)+32;  
		System.out.println("Temperature in Fahrenheit is: "+Fahrenheit);  */
		
//Program to convert Fahrenheit into Celsius
		
		/*float Fahrenheit, Celsius;  
		Fahrenheit = 43;  
		Celsius  = ((Fahrenheit-32)*5)/9;  
		System.out.println("Temperature in celsius is: "+Celsius);  */
		
//Program to copy all the elements of one array into another array
		
		  
		/*int [] arr1 = new int [] {1, 2, 3, 4, 5};   
		int arr2[] = new int[arr1.length];  
		
		for (int i = 0; i < arr1.length; i++) 
		{   
		arr2[i] = arr1[i]; 
		}
		System.out.println("Elements of original array: ");  
		
		for (int i = 0; i < arr1.length; i++) 
		{   
		System.out.print(arr1[i] + " ");  
		}   
		System.out.println();  
			        
		System.out.println("Elements of new array: ");  
		for (int i = 0; i < arr2.length; i++) 
		{   
		System.out.print(arr2[i] + " ");  
		 }   */
		
	//another way -Using Arrays.copyOf() (Best Practice)
		
	
	/*
	 * int[] arr1 = {10, 20, 30, 40, 50};
	 * 
	 * int[] arr2 = Arrays.copyOf(arr1, arr1.length);
	 * 
	 * System.out.println(Arrays.toString(arr2));
	 */
	 
			
	// one tricky program	
		
		/*String test="a1b2c3";
		String[] str=test.split("\\D");   //capital D for digits and small d for alphabet
		for(String i:str)
		{
			System.out.print(i);    //123
		}*/

		/*String str = "ab111cd1234sfd";
		String[] part = str.split("(?<=\\D)(?=\\d)");  //splited when number found - ab, 111cd,1234sfd
		//String[] part = str.split("(?<=\\d)(?=\\D)");  //splited when alphabet found - ab111, cd1234, sfd
		System.out.println(part[2]);   
		System.out.println(str.substring(2, 7));   //111cd
		System.out.println(str.substring(7, 14)); */  //1234sfd
		 
		/*String str = "abcd1234";
		String[] part = str.split("(?<=\\D)(?=\\d)");
		System.out.println(part[0]);
		System.out.println(part[1]);*/
		
		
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
		
		
		/*// Count the special chars from the string and print the string without special chars.
		
		String str="CloudeTech#$@";
		int count=0;
		String withoutSpecialChar="";
		
		for(int i=0; i<str.length(); i++)
		{
			
			if(!Character.isDigit(str.charAt(i)) && !Character.isAlphabetic(str.charAt(i)) && !Character.isWhitespace(str.charAt(i)))
			{
				count++;
			}
			else
			{
				withoutSpecialChar=withoutSpecialChar+str.charAt(i);
			}
			
		}
		if(count==0)
		{
			System.out.println("There is not special char in the string");
		}
		else
		{
		System.out.println("Number of special chars in the string :" +count);
		}
		
		System.out.println("String without special chars:" + withoutSpecialChar);*/
		
		
//another way- good one
		
//		String str = "Hello@123#Java$%!";
//        int specialCount = 0;
//        String result = "";
//
//        for (int i = 0; i < str.length(); i++) {
//
//            char ch = str.charAt(i);
//
//            // Check if character is letter or digit
//            if (Character.isLetterOrDigit(ch)) {
//                result = result + ch;
//            } else {
//                specialCount++;
//            }
//        }
//
//        System.out.println("Original String : " + str);
//        System.out.println("Special Characters Count : " + specialCount);
//        System.out.println("String without Special Characters : " + result);
		
		
// one string and same second string in one string. So change 1st string to Upper case and 2nd string to lower case.
		
		/*String str="This is Cloude This is Cloude";
		
		int mid=str.length()/2;
		System.out.println(mid);
		
		String lowerCase="";
		String upperCase="";
		
		for(int i=0; i<str.length(); i++)
		{
			if(i<mid)
			{
				lowerCase=lowerCase + Character.toLowerCase(str.charAt(i));
			}
			else
			{
				upperCase=upperCase + Character.toUpperCase(str.charAt(i));
			}
			
			
		}
		
		System.out.println(lowerCase + upperCase);*/
		
		
///Some string examples
//		String str="Mr. Narendra Modi";
//		
//		System.out.println(str.toLowerCase());
//		System.out.println(str.toUpperCase());
//		System.out.println(str.length());
//		System.out.println(str.indexOf("Narendra"));
//		System.out.println(str.charAt(4));
//		System.out.println(str.startsWith("Mr."));  true
//		System.out.println(str.endsWith("Modi")); true
//		System.out.println(str.contains("Nare")); true
//		
//		
//		String p="Your order no. is XX1234545455534534534354435435435350 have been placed successfully";
//		System.out.println(p.substring(p.indexOf("is")+2, p.indexOf("have")).trim());
//		Output: XX1234545455534534534354435435435350
		
	/*// 2 Strings A,B,C and P:Q, add both strings and then add prefix and suffix like [ and ]  
		
		String str1="A,B,C";
		String str2="P:Q";
		
		// System.out.println("New String is:" +(str1 + "," + str2));  -- this is easy way
		
		StringJoiner sj1=new StringJoiner(",","[","]");
			
		sj1.add("A").add("B").add("C");
		
		System.out.println(sj1);
		
		StringJoiner sj2=new StringJoiner(":");
		
		sj2.add("P").add("Q");
		
		System.out.println(sj2);
		
		sj1.merge(sj2);
		System.out.println(sj1);*/
		
	
		
		
		
		
	///Find out missing number from the Array
		
		/*int arr[] = new int[] {1,2,3,4,6,7,8,9,10};   // 5 is missing and need to find out
		
		int sum=10*11/2;
		System.out.println(sum);
		
		int actualSum=0;
		
		for(int i=0; i<arr.length; i++)
		{
			actualSum=actualSum+arr[i];
			
		}
		System.out.println(actualSum);
		
		System.out.println("Missing number:" + (sum-actualSum));*/
		
		    
		
		
	///Program to print the duplicate elements of an array
		
		 //Initialize array   
		/*int [] arr = new int [] {1, 2, 3, 4, 2, 7, 8, 8, 3};   
		System.out.println("Duplicate elements in given array: ");  
		//Searches for duplicate element  
		for(int i = 0; i < arr.length; i++) 
		{  
		   for(int j = i + 1; j < arr.length; j++) 
		   {  
		     if(arr[i] == arr[j])  
		     System.out.println(arr[j]);  
		   }
		}*/
		
	///Program to print the elements of an array
		
		/*int [] arr = new int [] {1, 2, 3, 4, 5};   
		
		System.out.print("Elements of array are:");
		for(int i=0; i<=arr.length-1; i++)
		{
			 System.out.print(arr[i]+" ");
		}*/
		
	///Program to print the elements of an array in reverse order
		
		//int [] arr = new int [] {1, 2, 3, 4, 5};   
		/*int [] arr = {1, 2, 3, 4, 5};   
		
		System.out.print("Original Array order is: ");
		for(int i=0; i<=arr.length-1; i++)
		{
			System.out.print(arr[i]+" ");
		}
				
		System.out.print("Reverse order is:");
		for(int i=arr.length-1; i>=0; i--)
		{
			System.out.print(arr[i]+ " ");
		}*/
		
///Program to print the elements of an array present on even position
		
		/*int [] arr = new int [] {1, 2, 3, 4, 5};   
		
		System.out.print("Elements of given array present on even position: ");  
		
		for(int i=1; i<=arr.length-1; i=i+2)
		{
			System.out.print(arr[i]+ " ");
		}*/
		
		
///Program to print the largest element present in an array
		
		/*int [] arr = new int [] {25, 11, 7, 75, 56};   
		
		int max=arr[0];
		
		for(int i=0; i<=arr.length-1; i++)
		{
			if(arr[i]>max)
			{
			max=arr[i];
			}
		}
		System.out.println("Largest number from the array is:" +max);*/
		
		
///Program to print the sum of all the elements of an array
		
		/*int [] arr = new int [] {1, 2, 3, 4, 5};   
		int sum=0;
		
		for(int i=0; i<=arr.length-1; i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("Sum of all elements is :" +sum);*/
		
		
///Program to sort the elements of an array in ascending order
		
		/*int [] arr = new int [] {5, 2, 8, 7, 1};   
		int temp=0;
		
		for(int i=0; i<=arr.length-1; i++)
		{
			for(int j=i+1; j<=arr.length-1; j++)
			{
				if(arr[i]>arr[j])
				{
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		
		}
		System.out.println();
		for(int i=0; i<=arr.length-1; i++)
		{
			System.out.println("Sorting array order is: " +arr[i]+" ");
		}*/
		
	///OR--USING sorting method
		
		/*int [] arr = new int [] {5, 2, 8, 7, 1};
		Arrays.sort(arr);
		System.out.print("Sorting array order is: ");
		for(int i=0; i<=arr.length-1; i++)
		{
			System.out.print(arr[i]+" ");
		}
		*/
		
///another way using sorting
//		 	int[] arr = {5, 2, 8, 1, 9};
//	        Arrays.sort(arr);
//	        System.out.println(Arrays.toString(arr));
		
///Program to count the total number of punctuation characters exists in a string
		
		/*String str = "Good Morning! Mr. James Potter. Had your breakfast?";  
		
		int totalPuncMarks=0;
		
		for(int i=0; i<=str.length()-1; i++)
		{
			if(str.charAt(i) == '!' || str.charAt(i) == ',' || str.charAt(i) == ';' || str.charAt(i) == '.' || str.charAt(i) == '?' || str.charAt(i) == '-' ||  
				str.charAt(i) == '\'' || str.charAt(i) == '\"' || str.charAt(i) == ':')
			{
				totalPuncMarks++;
			}

		}
		System.out.println("Total number of punctuation chars are :" +totalPuncMarks);
		
*/	
		
///Other way
		//String str = "Good Morning! Mr. James Potter. Had your breakfast?";  
//				Scanner sc=new Scanner(System.in);
//				System.out.print("Enter any string: ");
//				String str=sc.nextLine();
//				int count=0;
//				for(char ch : str.toCharArray())
//				{
//					if(String.valueOf(ch).matches("\\p{Punct}"))
//					{
//						count++;
//					}
//				}
//				System.out.println("Total number of punctuations characters: " +count);
		
	
///Program to count the total number of vowels and consonants in a string
		
		/*String str = "This is a really simple sentence";  
		
		int vCount=0;
		int cCount=0;
		
		str=str.toLowerCase();
		
		for(int i = 0; i < str.length(); i++) 
		{
			if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u') 
			{
				vCount++;
			}
			else if(str.charAt(i)>'a' && str.charAt(i)<='z')
			{
				cCount++;
			}
		}
		
		System.out.println("Number of vowels: " + vCount);  
		System.out.println("Number of consonants: " + cCount);*/ 
		
		
///Program to replace lower-case characters with upper-case and vice versa
		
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
		
///other way using Scanner
		
//		Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String str = sc.nextLine();
//
//        String result = "";
//
//        for (int i = 0; i < str.length(); i++) {
//            char ch = str.charAt(i);
//
//            if (Character.isLowerCase(ch)) {
//                result += Character.toUpperCase(ch);
//            } 
//            else if (Character.isUpperCase(ch)) {
//                result += Character.toLowerCase(ch);
//            } 
//            else {
//                result += ch; // keep special characters same
//            }
//        }
//
//        System.out.println("After toggling case: " + result);
    

/// reverse string using string builder
		
				/*String input = "Geeks for Geeks";
				 
		        StringBuilder input1 = new StringBuilder();
		        
		        input1.append(input);
		        input1.reverse();
		        System.out.println(input1);*/
			      
/// reverse string using array
						
				/*String input="ILove You";
				char[] newString= input.toCharArray();
				for(int i=newString.length-1; i>0; i--)
					System.out.print(newString[i]);*/
				
/// reverse string using scanner
				
				/*Scanner scan = new Scanner(System.in);
				System.out.println("Enter any string: ");
				String str=scan.nextLine();
				
				for(int i=str.length()-1; i>=0; i--)
				System.out.print(str.charAt(i));*/
		
		
///Program to replace the spaces of a string with a specific character
		
		/*String string = "Once in a blue moon";  
		char ch = '-'; 
		
		string = string.replace(' ', ch);  
		System.out.println("String after replacing spaces with given character: ");  
		System.out.println(string); */ 
		
///Another way using StringBuilder
//		String str = "Once in a blue moon";  
//		char ch='-';
//		StringBuilder sb=new StringBuilder(str);
//		for(int i=0; i<sb.length(); i++)
//		{
//			if(sb.charAt(i)==' ')
//			{
//				sb.setCharAt(i, ch);
//			}
//		}
//		System.out.println("Modified String: " + sb);
		
		
///Program to Count the Total Number of Characters in a String
		
		/*String str = "The best of both worlds"; 
		
		int count=0;
		
		for(int i=0; i<=str.length()-1; i++)
		{
			if(str.charAt(i)!=' ')
			count++;			
		}

		System.out.println("Total number of characters in a string: " + count);*/  
		
		
///Program to Count the Total Number of Words in a String
		
		/*String str = "Beauty lies in the eyes of beholder";  
		
		String[] arr=str.split(" ");
		int count=0;
		
		for(String i: arr)
		{
			count++;
		}

		System.out.println("Number of words are :" +count);*/
		
		
///Program to Find the Duplicate Words in a String  ---logic need to check once again
		
		/*String str = "Big black bug bit a big black dog on his big black nose"; 
		str=str.toLowerCase();
		int count;
		String[] arr=str.split(" ");
		System.out.println("Duplicate words in a given string : ");   
						
		for(int i=0; i<=arr.length-1; i++)
		{
			count=1;
			for(int j=i+1; j<=arr.length-1; j++)
			{
				if(arr[i].equals(arr[j]))
				{
					count++;
					//Set words[j] to 0 to avoid printing visited word  
				arr[j]="0";
				}
			}
			//Displays the duplicate word if count is greater than 1  
			if(count > 1 && arr[i] != "0")  
				System.out.println(arr[i]);
		}*/
		
///Factorial number
		
		/*int num=6;
		long fact=1;
		int i=1;
		
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		System.out.println("Factorial of "+num+" is:" +fact);*/
		
		
///Using for Loop
		
		/*int fact=1;
		int num=5;
		
		for(int i=1; i<=num; i++)
		{
			fact=fact*i;
		}
		System.out.println("Factorial of number: " + fact);*/
		
				
///anagram string - same chars in both the strings but sequence will be different
		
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
		
		
///update string with lower to upper and upper to lower case each alphabet in sequence
		
	/*  String str="Great Power";  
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
		
			
	/*// Find out the duplicate values from the 2 strings like 80, 60 and 25 (need to use method duplicate as well)
		
		int arr1[] = new int[] {80, 25, 46, 35, 60, 70};
		int arr2[] = new int[] {45, 60, 90, 80, 25};
		        
		//duplicate(arr1,arr2);
		
		Set<Integer> s=new HashSet<>();
		
		for(int i=0; i<arr1.length; i++)
		{
			s.add(arr1[i]);
		}
		for(int i=0; i<arr2.length; i++)
		{
			if(s.contains(arr2[i]))
			{
				System.out.println(arr2[i]+ "");
			}
		}*/
		
	///another way using HashSet
		
//		String str1 = "programming";
//        String str2 = "gaming";
//
//        HashSet<Character> set1 = new HashSet<>();
//        HashSet<Character> duplicate = new HashSet<>();
//
//        // Store characters of first string
//        for (char ch : str1.toCharArray()) {
//            set1.add(ch);
//        }
//
//        // Check common characters
//        for (char ch : str2.toCharArray()) {
//            if (set1.contains(ch)) {
//                duplicate.add(ch);
//            }
//        }
//
//        System.out.println("Duplicate characters: " + duplicate);
    
		
	///another way using without collections
	
//		String str1 = "programming";
//        String str2 = "gaming";
//
//        for (int i = 0; i < str1.length(); i++) {
//            for (int j = 0; j < str2.length(); j++) {
//
//                if (str1.charAt(i) == str2.charAt(j)) {
//                    System.out.print(str1.charAt(i) + " ");
//                    break;
//                }
//            }
//        }
//		
	///another way using collection hashSet and split

//		  String str1 = "java is easy";
//	      String str2 = "java is powerful";
//	      
//	      
//	      String[] arr1=str1.split(" ");
//	      String[] arr2=str2.split(" ");
//	      
//	      Set<String> set =new HashSet<>();
//	      Set<String> duplicate=new HashSet<>();
//	      
//	      for(String word:arr1)
//	      {
//	    	  set.add(word);
//	      }
//	      for(String word:arr2) {
//	    	  if(set.contains(word)) {
//	    		  duplicate.add(word);
//	    	  }
//	      }
//	      System.out.println(duplicate);
		
///How to iterate values if we use Set and HashSet collection- There are 4 ways
		
//		Set<String> set = new HashSet<>();
//        set.add("A");
//        set.add("B");
//        set.add("C");
//        
        ///using enhance for loop
//       for(String value : set)
//        {
//        	System.out.println(value);
//        }
//        
       ///using Iterator
//        
//        Iterator<String>  iter = set.iterator();
//        while(iter.hasNext())
//        {
//        	System.out.println(iter.next());
//        }
//        
       ///using forEach
//        
//        set.forEach(value -> System.out.println(value));
//		
	///using Stream API
//        set.stream().forEach(System.out :: println);
		
		
///How to iterate values if we use List and ArrayList collection- There are 4 ways

//		List<String> lst = new ArrayList<String>();
//		lst.add("A");
//		lst.add("B");
//		lst.add("C");
		
		///using Enhanced For Loop
		
//		for (String value : lst) 
//		{
//		    System.out.println(value);
//		}
		
		///Using Traditional For Loop (Index-based)
//		for (int i = 0; i < lst.size(); i++) 
//		{
//			System.out.println(lst.get(i));
//		}
		
		///Using Iterator
		
//		Iterator<String> itr = lst.iterator();
//
//		while (itr.hasNext()) 
//		{
//		System.out.println(itr.next());
//		}
		
		///Using forEach
//		lst.forEach(value -> System.out.println(value));
        
		///Using Stream API
//		lst.stream().forEach(System.out::println);
		
		
		///How can you remove only even/odd numbers from the list of numbers and only stay odd numbers?
				
//				ArrayList<Integer> numbers=new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
//				numbers.removeIf(num->num%2==0);   //for odd just num!=0
//				System.out.println(numbers);   //[1, 3, 5, 7, 9]

///  How to retain one value having manytime repeated in the array?
				
//				ArrayList<String> numbers1=new ArrayList<String>(Arrays.asList("QA","Selenium","Test","QA"));
//			    numbers1.retainAll(Collections.singleton("QA"));
//			    System.out.println(numbers1);
		
		
		
		
	/*//Find out the union of 2 arrays but no duplicate values.
		
		int arr1[] = new int[] {80, 25, 46, 35, 60, 70};
		int arr2[] = new int[] {45, 60, 90, 80, 25};
		
		Set<Integer> s=new HashSet<>();
		
		for(int i=0; i<arr1.length; i++)
		{
			s.add(arr1[i]);
		}
		for(int i=0; i<arr2.length; i++)
		{
			s.add(arr2[i]);
		}
		
		System.out.println("Union of arrays without duplicate:" +s);*/
		
///another way using for each loop

//		int[] arr1 = {1, 2, 3, 4, 5};
//        int[] arr2 = {4, 5, 6, 7, 8};
//
//        Set<Integer> set = new HashSet<>();
//
//        // Add first array elements
//        for (int num : arr1) {
//        	set.add(num);
//        }
//
//        // Add second array elements
//        for (int num : arr2) {
//        	set.add(num);
//        }
//
//        System.out.println("Union of arrays (no duplicates): " + set);
    
		
		
///Find out the Even numbers first and then Odd numbers from the given array
		
		/*int[] arr= {1, 2, 5, 4, 7, 8, 11, 20};
		
		int[] a=new int[arr.length];
		
		int index=0;
		
		// for even numbers
		for(int i=0; i<arr.length; i++ )
		{
			if(arr[i] % 2 ==0)
			{
				a[index]=arr[i];
				index++;
			}
					
		}
		
		// for odd numbers
				for(int i=0; i<arr.length; i++ )
				{
					if(arr[i] % 2 !=0)
					{
						a[index]=arr[i];
						index++;
					}
				
				}
				for(int i=0; i<a.length; i++ )
				{
					System.out.print(a[i]+", ");
				}*/
		
	///another easy way
	 
//		int[] arr= {1, 2, 5, 4, 7, 8, 11, 20};
//		
//		System.out.println("Even numbers are: ");
//		for(int num:arr)
//		{
//			if(num%2==0) {
//				System.out.print(num+ " ");
//			}
//		}
//		System.out.println("\nOdd numbers are: ");
//		for(int num:arr)
//		{
//			if(num%2!=0) {
//				System.out.print(num+ " ");
//			}
//		}	
		
/// Remove char c from the string and print new string
		
		/*String str="CloudeTeCh";
		
		//System.out.println(str.replaceAll("C", ""));  //easy method inbuild
		
		String newString="";
				
		for(int i=0; i<str.length(); i++)
		{
			if(str.charAt(i) !='C')
			{
				newString=newString+str.charAt(i);
					
			}
		}
		System.out.print(newString);*/
		
		
	
///Find the both arrays are equals or not equals if the length of the arrays are equals but no matter the sequences.
		
		/*int[] arr1= {2, 3, 5, 7};
		int[] arr2= {3, 2, 5, 7};
		
	Arrays.sort(arr1);
	Arrays.sort(arr2);
	
	for(int i=0; i<arr1.length; i++)
	{
		if(arr1[i] != arr2[i])
		{
			System.out.println("Both the arrays are not equals");
		}
		
	}
	System.out.println("Both the arrays are equals");*/
		
		
///another way but result is perfect and easy and logic works properly
 
//		int[] arr1= {2, 3, 5, 7};
//		int[] arr2= {3, 2, 5, 7};
//		
//		Arrays.sort(arr1);
//		Arrays.sort(arr2);
//		
//		if (Arrays.equals(arr1, arr2)) {
//            System.out.println("Arrays are equal");
//        } else {
//            System.out.println("Arrays are NOT equal");
//        }		
		
		
///Find out the largest number from the 2 numbers without using if condition - Use Ternary operators
		
		/*int a=10;
		int b=20, max;
		
		max=(a>b)?a:b;
		
		System.out.println("Largest number is: " +max);*/
		
///Find out the count of upper and lower case chars from the string
		
		/*String str="My Name Is Ritesh";
		int upperCase=0;
		int lowerCase=0;
		
		int n=str.length();
	
		for(int i=0; i<n; i++)
		{
			char ch=str.charAt(i);
			
			if(ch>='A' && ch<='Z')
				upperCase++;
			else
				lowerCase++;
			
		}
		
		System.out.println("Uppper case letters : " + upperCase);
		System.out.println("Lower case letters : " + lowerCase);*/
		
		
/// OR OR OR
		
		
		/*String str="My Name Is Ritesh";
		int upperCase=0;
		int lowerCase=0;
		
		int n=str.length();
	
		for(int i=0; i<n; i++)
		{
			if(Character.isUpperCase(str.charAt(i)))
			{
				upperCase++;
			}
			else
				lowerCase++;
		}
		System.out.println("Uppper case letters : " + upperCase);
		System.out.println("Lower case letters : " + lowerCase);*/
		
		
//Count frequency of Elements in Array ---good one
		/*int arr[] = {20,20,5,35,5,9,35};
		
		Map<Integer, Integer> map=new HashMap<>();
		
		for(int i=0; i<arr.length; i++)
		{
			if(map.containsKey(arr[i]))
			{
				map.put(arr[i], map.get(arr[i])+1);
			}
			else
			{
				map.put(arr[i], 1);
			}
					
		}
		
		for(Map.Entry<Integer, Integer> entry:map.entrySet())
		{
			System.out.println(entry.getKey()+ " " +entry.getValue());
		}*/
		
	///another way but almost same -- good one
 
//		int arr[] = {20,20,5,35,5,9,35};
//		
//		Map<Integer, Integer> map=new HashMap<>();
//		
//		for(int i=0; i<arr.length; i++)
//		{
//			if(map.containsKey(arr[i]))
//			{
//				map.put(arr[i], map.get(arr[i])+1);
//			}
//			else
//			{
//				map.put(arr[i], 1);
//			}
//					
//		}
//		
//		for(Map.Entry<Integer, Integer> entry:map.entrySet())
//		{
//			System.out.println(entry.getKey()+ " " +entry.getValue());
//		}	
//		
		
		///How to iterate values using Map and HashMap and LinkedHashMap
		
//		Map<String,String> hm=new LinkedHashMap<String,String>();
//		
//		hm.put("Name", "Narendra");
//		hm.put("Party", "BJP");
//		hm.put("Country", "India");
//		hm.put("wife", null);
//		hm.put(null, "Hmmm");
//		
//		//System.out.println(hm.get("wife"));
//		//System.out.println(hm.get(null));
//		
//		Set<String> keys =  hm.keySet();
//		for(String i : keys)
//		{
//			System.out.println(hm.get(i));
//		}
//		System.out.println("===================");
//		
//		for(Map.Entry<String, String> m : hm.entrySet())
//		{
//			System.out.println(m.getKey() +":"+ m.getValue());
//		}
//		
//		System.out.println("===================");
//		
//		//Fetching key  
//	       System.out.println("Keys: "+hm.keySet());  
//	     //Fetching value  
//	       System.out.println("Values: "+hm.values());  
//	       //Fetching key-value pair  
//	       System.out.println("Key-Value pairs: "+hm.entrySet());
	       

///Stream (Lambda) Api in java 8- Means series of object or sequence of objects and below are diff types of api of stream
		
		///Intermediate operator: map, filter and sorted
		///Terminal operator: forEach and collect etc
		
///Find out the each digit multiply by 2 from the array
		
		/*List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		
		numbers.stream().map(x -> x * 2).forEach(System.out :: println);*/
		
		///OR easy
//		int[] numbers= {1,2,3,4,5};
//		Arrays.stream(numbers).map(x -> x*2).forEach(System.out :: println);
		
/// Find out the numbers greater than 2 from the array
		
	/*	List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		
		numbers.stream().filter(x -> x>2).forEach(System.out :: println);*/
		
		///OR easy
//		int[] numbers= {1,2,3,4,5};
//		Arrays.stream(numbers).filter(x -> x>2).forEach(System.out :: println);
		
/// Find out the sorted list from the array
		
		/* List<Integer> numbers = Arrays.asList(1,2,8,3,9,4,5);
				
		List<Integer> sortedList = numbers.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);*/
		
	///OR easy 
//		int[] arr= {1,2,8,3,9,4,5};
//		Arrays.stream(arr).sorted().forEach(System.out::println);
		
	///OR Using Collections.sort()	
	
//		List<Integer> numbers = Arrays.asList(1,2,8,3,9,4,5);
//		Collections.sort(numbers);
//		System.out.println(numbers);	

		
		
///Find out the min and max number from the array
		
		/*List<Integer> numbers = Arrays.asList(1,2,8,3,9,4,5);
		
		int minimum = numbers.stream().min((x,y)->x-y).get();
		System.out.println("minimum number: " +minimum);
		
		int maximum = numbers.stream().max((x,y)->x-y).get();
		System.out.println("maximum number: " +maximum);*/
		
/// another way easy
//		int arr[] = {5, 2, 8, 1, 3};
//
//        int min = Arrays.stream(arr).min().getAsInt();
//        int max = Arrays.stream(arr).max().getAsInt();
//
//        System.out.println("Minimum: " + min);
//        System.out.println("Maximum: " + max);
			
		
		
///Find out the count of numbers from the array
		
		/*List<Integer> numbers = Arrays.asList(1,2,8,3,9,4,5);
		
		long count = numbers.stream().count();
		System.out.println("Count of number: " +count);*/
		
///OR easy way
//		  int numbers[] = {5, 2, 8, 1, 3};
//
//        long count = Arrays.stream(numbers).count();
//
//        System.out.println("Total numbers in array: " + count);
		
///Lambda expression
		// (Arguement list) -> { implementation }   - -> is known as array token
			
			/*Drawable dLambda = (int width) -> System.out.println("Drawing from lambda :" +width);
			
			dLambda.draw(10);*/
			
			
//Find count of sub array that sums up to K. Logic like input= 1, 2, 3; K=3; Logic 1,2 and 3 ; Output =2
			
			/*int arr[] = {1, 2, 3};
			int k = 3;
			int result=0;
			int n=arr.length;
			
			for(int i=0; i<n; i++)
			{
				int sum=0;
				
				for(int j=i; j<n; j++)
				{
					sum=sum+arr[j];
					if(sum == k)
					result++;
					
				}
					
			}
			System.out.println("Count of sub array up to " +k+ " is " +result);*/
			
			
			
/// Find all the words that starts and ends with same character
			
			/*List<String> str = Arrays.asList("ab", "aba", "xyx", "mno", "xyz", "pop");
			
			str.stream().filter(x -> x.length() > 0 && x.endsWith(String.valueOf(x.charAt(0)))).forEach(System.out::println);*/
			
		// output
		//	aba
		//	xyx
		//	pop
		
/// OR easy way
//		List<String> str = Arrays.asList("ab", "aba", "xyx", "mno", "xyz", "pop");
//
//		str.stream().filter(x -> x.charAt(0) == x.charAt(x.length() - 1)).forEach(System.out::println);
		
/// OR using loop
//		List<String> str = Arrays.asList("ab", "aba", "xyx", "mno", "xyz", "pop");
//
//        for(String word : str) 
//        {
//            if(word.charAt(0) == word.charAt(word.length()-1)) 
//            {
//                System.out.println(word);
//            }
//        }
		
		
			
/// Count number of 1s and number of 0s from the list
			
			/*List<Integer> numbers = Arrays.asList(0,1,1,0,0,1,1,0,1,1,1);
			Integer sum= numbers.stream().reduce(0, Integer::sum);
			
			System.out.println("Number of 1s are : " +sum);
			System.out.println("Number of 0s are : " + (numbers.size()- sum));*/
			
		// Output
			//Number of 1s are : 7
			 //Number of 0s are : 4
		
///OR - easy way
//		List<Integer> list = Arrays.asList(1,0,1,1,0,0,1);
//
//        long count0 = list.stream().filter(x -> x == 0).count();
//        long count1 = list.stream().filter(x -> x == 1).count();
//
//        System.out.println("Number of 0s: " + count0);
//        System.out.println("Number of 1s: " + count1);	
		
		
///OR using loop
//		 List<Integer> list = Arrays.asList(1,0,1,1,0,0,1);
//
//	        int count0 = 0;
//	        int count1 = 0;
//
//	        for(int num : list)
//	        {
//	            if(num == 0)
//	            {
//	                count0++;
//	            }
//	            else if(num == 1)
//	            {
//	                count1++;
//	            }
//	        }
//
//	        System.out.println("Number of 0s: " + count0);
//	        System.out.println("Number of 1s: " + count1);
			
/// Print the occurrence of each letter from the given string "My name is Ritesh Gedam"--- asked in intervew
/// 
//		String str = "My name is Ritesh Gedam";
//        str = str.toLowerCase();
//
//        Map<Character, Integer> map = new HashMap<>();
//
//        for (char ch : str.toCharArray()) {
//            if (ch != ' ') {
//                map.put(ch, map.getOrDefault(ch, 0) + 1);
//            }
//        }
//
//        System.out.println(map);		
		
	///	OR  -- Easy steps
		
//		   String str = "My name is Ritesh Gedam";
		
//		          // Convert to lowercase and remove spaces
//        str = str.toLowerCase().replaceAll(" ", "");
//
//        Map<Character, Integer> map = new HashMap<>();
//
//        for (int i = 0; i < str.length(); i++) {
//            char ch = str.charAt(i);
//
//            if (map.containsKey(ch)) {
//                map.put(ch, map.get(ch) + 1);
//            } else {
//                map.put(ch, 1);
//            }
//        }
//
//        // Print occurrences
//        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }
		
	///OR - using Set collection
	
//		String str = "My name is Ritesh Gedam";
//		
//	          // Convert to lowercase and remove spaces
//		str = str.toLowerCase().replaceAll(" ", "");
//	
//		Set<Character> set = new HashSet<>();
//
//        for (char ch : str.toCharArray()) {
//            set.add(ch);
//        }
//
//        // Count occurrences
//        for (char ch : set) {
//            int count = 0;
//
//            for (char c : str.toCharArray()) {
//                if (c == ch) {
//                    count++;
//                }
//            }
//
//            System.out.println(ch + " : " + count);
//        }
		
		
		/// find occurrences of character in a string
		
//		String input = "aaaabbccAAdd";
//		  char search = 'a';             // Character to search is 'a'.
//		  
//		  int count=0;
//		  for(int i=0; i<input.length(); i++)
//		  {
//		      if(input.charAt(i) == search)
//		      count++;
//		  }
//		  
//		  System.out.println("The Character '"+search+"' appears "+count+" times.");
//		  }
		
		///Find Duplicate Characters count from the String
		
//		String str="programming";
//		char[] arr = str.toCharArray();
//		
//		Map<Character,Integer> map = new HashMap<Character,Integer>();
//		
//		for(int i=0; i<str.length(); i++)
//		{
//			if(!map.containsKey(arr[i]))
//			{
//				map.put(arr[i], 1);
//			}
//			else
//			{
//				map.put(arr[i], map.get(arr[i])+1);
//			}
//		}
//		
//		for(Character key : map.keySet() )
//		{
//			if(map.get(key)>1)
//			{
//				System.out.println(key +":" +map.get(key));
//			}
//		}
		       
			
/// Add sum of array to each element of the array
			//Input:10,20,30,40,50
				
				//sum=150
				//Output:160,170,180,190,200
				
		
			/*List<Integer> numbers = Arrays.asList(10,20,30,40,50);
			Integer sum = numbers.stream().reduce(0, Integer::sum);
			
			List<Integer> transformedList = numbers.stream().map(x ->x+sum).collect(Collectors.toList());
			
			System.out.println(transformedList);*/
		
///OR easy way
//		int[] arr= {10,20,30,40,50};
//		
//		int sum = Arrays.stream(arr).sum();
//		for(int i=0; i<arr.length; i++)
//		{
//			arr[i]=arr[i]+sum;
//		}
//		System.out.println(Arrays.toString(arr));
			
			
// Convert all the countries names to upper case and separate it by comma
			
			/*List<String> countries = Arrays.asList("USA", "Canada", "Japan", "Germony");
			String str=countries.stream().map(x -> x.toUpperCase()).collect(Collectors.joining(", "));
			System.out.println(str);*/
			
			//Output= USA, CANADA, JAPAN, GERMONY
			

//Palindrome number
		
		/*int remainder=0;
		int revNumber=0;
		int num=454;
		
		int temp = num;
		
		while(num>0)
		{
			remainder = num % 10;
			revNumber = (revNumber * 10) + remainder;
			num = num / 10;
		}
		if (temp == revNumber )
		{
			System.out.println("Number is palindrome");
		}
		else
		{
			System.out.println("Number is NOT palindrome");
		}*/
		
///OR - easy way using stringBuffer
 
//		String str="NitiN";
//		
//		StringBuffer sb=new StringBuffer(str);
//		sb.reverse();
//		String newStr =sb.toString();
//			
//		if(str.equals(newStr))
//		{
//			System.out.println("palindrom");
//		}
//		else
//		{
//			System.out.println("not palindrom");
//		}
		
	


		
		
		
		
		
		
	//Java program to Reverse a string keeping special characters as is.  --- Need to complet it
		
		/*String str = "ri%t#es*h";
		
		int len = str.length();
	    char[] revStrArr = new char[len];
	    int j = len-1;
	    for (int i=0; i <= j; ) {
	        if(!Character.isAlphabetic(str.charAt(i))) {
	            revStrArr[i] = str.charAt(i);
	            i++;
	        } else if (!Character.isAlphabetic(str.charAt(j))) {
	            revStrArr[j] = str.charAt(j);
	            j--;
	        } else {
	            revStrArr[j] = str.charAt(i);
	            revStrArr[i] = str.charAt(j);
	            j--;
	            i++;
	        }
	    }

	    //return new String(revStrArr);
	
	    System.out.println("Actual str:  "+str);
	    System.out.println("Reverse str: "+reverseStrSpecial(str));*/
		
		
		
		
	
	
	/*static void duplicate(int arr1[], int arr2[])
	{
		Set<Integer> s=new HashSet<>();
		
		for(int i=0; i<arr1.length; i++)
		{
			s.add(arr1[i]);
		}
		for(int i=0; i<arr2.length; i++)
		{
			if(s.contains(arr2[i]))
			{
				System.out.println(arr2[i]+ "");
			}
		}
		
		
	}*/
				
				
	
	}
}
