import java.util.Scanner;


public class mainclass {

	
	
	
	public void add()
	{
		
		System.out.println("add method");
	}
	
/*static
{
	System.out.println("Hi I am static block");
}*/
	
	
	
public static void main(String[] args) {	
	/*	
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter URL");
	String url=scan.next();*/
		
		//calc c=new calc();
		/*c.a=100;
		c.b=50;
		c.sum(100,5);
		c.getColor(1);
		c.get(url);*/
		/*
		String out=c.getGold("5KG");
		System.out.println(out);
		c.processGOld(out);
		c.output();*/
		
		
		
		/*calc c1=new calc();
		c1.sub();
		
		mainclass mc=new mainclass();
		mc.add();
		
		login l=new login();
		l.launchbrowser();
		//l.verifylogo();
		l.validlogin();*/
	/*
	vtiger.launchApp();
	
	vtiger vt=new vtiger();
	vt.launchApp();
	boolean x=vt.login();
	if(x)
	{
		vt.createlead();
		vt.logout();
	}
	else
	{
		System.out.println("Login Unsuccessful");
	}*/
	
	String str="Hello";
	
	
//	str.repl
	
	/*
	Calc2 p1=new Calc2();
	p1.sum();
	
	
	Calc2 p2=new Calc2();
	p2.a=100;
	p2.b=50;
	p2.sum();
	

	Calc2 p3=new Calc2();
	p3.sum();*/
	
	
/*	overloading ol=new overloading(1,2,3,4);		
	ol.sum();
	
	overloading ol2=new overloading(2,4,6,8);
		
	ol2.sum();
	*/
	
	AutoTesting at=new AutoTesting(1,2,3);
	at.TestingType();
	
	Encapsulation enc=new Encapsulation();
	enc.setCardNumber(1234);
	
	
	//abstraction abs=new abstraction();
	
	useAbstraction uas=new useAbstraction();
	uas.sum();
	uas.sub();
	uas.div();
	uas.useAbstractionM();
	
	
	
	inter2 u=new useInterface();
	//u.sub();
	//u.sum();
	u.calc1();
	
	
	overloading ol=new overloading();
	ol.mob(3, 4);
	ol.mob(3, 4);
	ol.mob(3, 4);
	ol.mob(3, "asdfa");
	
	
	//square of any number using functional interface. Square is interface
	
	Square square= (int x)-> x * x;
	
	int value = square.calculate(5);
	System.out.println(value);
	
	
	
	//Drawable is interface
	
	Drawable d = new Drawable()
			{

				@Override
				public void draw(int width) {
					System.out.println("Drawing " +width);
					
				}
		
			};
			d.draw(5);
	
	
	
	
	

	}
}
