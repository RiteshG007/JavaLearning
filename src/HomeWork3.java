import java.util.Scanner;


public class HomeWork3 {

	public static void main(String[] args) {
		
		//Small to capital and capital to small letters
		
		/*String str="mr. narendra modi";
		String str2="MR. NARENDRA MODI";
		
		System.out.println(str.toUpperCase());
		System.out.println(str2.toLowerCase());*/
		
		
		//Reverse order print without using any reverse function.
		
		/*String str="MR. NARENDRA MODI";
		
		int count=str.length();
		int i;
		
		for(i=count-1;i>=0;i--)
		{
			System.out.print(str.charAt(i));
								
		}*/
			
		//palindrome like radar, madam, nitin etc.
		
		/*String str, rev="";
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter any string:");
		str=scan.nextLine();
		
		for(int i=str.length()-1; i>=0;i--)
			rev=rev+str.charAt(i);
			{
			if(str.equals(rev))
				System.out.println(str+ " is palindrome");
			else
				System.out.println(str+ " is not palindrome");
			}*/
		
		
		//swap two string variables without using third variable
		
		/*String a = "Love";  
        String b = "You";  
        System.out.println("Before swap: " + a + " " + b);  
        a = a + b;  
        b = a.substring(0, a.length() - b.length());  
        a = a.substring(b.length());  
        System.out.println("After : " + a + " " + b); */
        
        
        //Print reverse string word wise using split and Arrays
		
		/*String str="Mr. Narendra Modi";
		
		String[] ar=str.split(" ");
		
		for(String i:ar)
		{
			System.out.println(i);
		}
		
		int ln=ar.length-1;
		//System.out.println(ln);
		for(int i=ln;i>=0;i--)
		{
			System.out.print(" ");
			System.out.print(ar[i]);
		}*/
		
        
		//Triky questions
		
				System.out.println(0.1+0.2);  //0.3000000000000000000003
				System.out.println(0.1+0.4);   //0.5
				
				System.out.println(0.0/0.0);  //NaN - Not a number means value can not decide
				System.out.println(9/0.0);  // Infinite
				
		
		
		
		
		
		
		
		
		

	}

}
