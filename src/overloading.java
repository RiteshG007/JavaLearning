
public class overloading {
	
	
	public int a=5;
	public int b=5;
	public int c=5;
	public int d=5;
	
	public overloading(int x,int y,int c,int d)
	{
		this.a=x;
		this.b=y;
		this.c=c;
		this.d=d;
		System.out.println("Double parameter Constructor");
	}
	
	public overloading()
	{
		
		System.out.println("Default Constructor");
	}
	
	public overloading(int a)
	{
		System.out.println("Single parameter Constructor");
	}
	
	public overloading(int a,int b)
	{
		System.out.println("Double parameter Constructor");
	}
	
	
	
	
	public void sum()
	{		
		int sum=a+b+c+d;
		System.out.println("sum="+sum);
	}
	
	public void sum(int a)
	{
		System.out.println("This is sum");
	}
	
	/*public int sum(int a)
	{
		System.out.println("This is sum");
		return 5;
	}
	*/
	
	public void sum(String a)
	{
		System.out.println("This is sum");
	}
	
	public void sum(int a,int b)
	{
		
		System.out.println("This is sum");
	}
	
	
	public String mob(int a, int b)
	{
		return null;
		
	}
	public Integer mob(int a, String b)
	{
		return a;
		
	}
	
	 public static void show()
	 {
	        System.out.printf("Static method from parent class");
	 }
	
	

}
