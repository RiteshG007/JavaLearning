
public class AutoTesting extends Testing {
	
	public AutoTesting(int a, int b, int c)
	{
		super(a,6,c);
		System.out.println("AutoTesting constructor");
		
	}
	
	
	//child extends parent
	//derivedclass extends baseclass
	//subclass extends superclass
	
	//1. Single level
	//2. Multi level
	//3. Multiple 
	
	public void Testingtool()
	{
		System.out.println("Testingtool");
	}
	
	public void TestingType()
	{
		super.TestingType();
		System.out.println("AutoTesting");
	}

}
