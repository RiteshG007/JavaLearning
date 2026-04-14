
public class ExceptionHandling {
	
	
	public static void main(String[] args) throws Throwable   {
		// TODO Auto-generated method stub
		
		
		//throw and throws
		/*
		1. Checked Exception--Compilation time exception
		2. Unchecked Exception--Runtime exception		
		*/
		
		Thread.sleep(1000);
		
		System.out.println("Execution started");
		int num1=10;
		int num2=0;
		int result=0;
		int ar[]=new int[2];
		
		try
		{
		result=num1/num2;		
		}
		catch(Throwable a)
		{
			//System.out.println(a.getMessage());
			a.printStackTrace();
			//System.exit(0);
		}
		finally
		{
			System.out.println("I m finally block");
		}
		
		
		System.out.println("Result="+result);
		
		System.out.println("Execution Completed");
		

	}

}
