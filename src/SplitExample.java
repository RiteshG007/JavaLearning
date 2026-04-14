
public class SplitExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String str="Mr. Narendra Modi";
		
		String[] ar=str.split(" ");
			
		/*for(String i:ar)
		{
			System.out.println(i);
		}*/
		
		int ln=ar.length-1;
		//System.out.println(ln);
		for(int i=ln;i>=0;i--)
		{
			System.out.print(" ");
			System.out.print(ar[i]);
		}
		
		//============================
		
		/*String str1="My Name is Ritesh";
		String newStr[]=str1.split(" ");
		for(String i:newStr)
			System.out.println(i);*/
		
		

	}

}
