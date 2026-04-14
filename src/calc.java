
public class calc {
	
	int a=-5;
	int b=4;
	
	String str="Hello ";
	
	public void setdata()
	{
		System.out.println(str.trim());
	}
	
	public void sum(int x, int y)
	{		
		int c=x+y;
		System.out.println(c);
	}
	
	public static void output()
	{
		System.out.println("Output");
	}
	
	public void sub()
	{
		int c=a-b;
		System.out.println(c);
	}
	
	public void operation()
	{
		calc c=new calc();
		c.sub();
		//c.sum();
	}
	
	public String getGold(String al)
	{
		System.out.println("Converting Aloo into GOld.....");
		return "Congrats "+al+" GolD";
	}
	
	
	public void processGOld(String out)
	{
		System.out.println("Processing Gold:"+out);
	}
	
	public void get(String url)
	{
		System.out.println("You have passed URL:"+url);
	}
	
	
	public void getColor(int c)
	{
		if(c==1)
		{
			System.out.println("Today is Sunday");
		}
		if(c==2)
		{
			System.out.println("Today is Monday");
		}
	}
	
	

}
