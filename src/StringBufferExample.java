
public class StringBufferExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String str="Automation Test Hub";
		String str1=str.replace("Test", "QA");
		System.out.println(str1);
		
		
		
		
		StringBuffer sb=new StringBuffer("Automation Test Hub");
		sb.append(" Pune");
		//can append, insert and delete any string
		System.out.println(sb);
		
		StringBuilder stb=new StringBuilder("Automation QA Hub");
		stb.append(" Pune");
		System.out.println(stb);
		
		//Palindrome
		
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
		
		

	}

}
