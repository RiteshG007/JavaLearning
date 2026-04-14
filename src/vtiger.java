import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class vtiger {
	
	WebDriver driver;
	
	public static int a=5;
	
	
	public static void launchApp()
	{
		System.setProperty("webdriver.chrome.driver", "E:/Selenium/Selenium_Software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();		
		driver.get("http://localhost:100");		
		driver.manage().window().maximize();
	}
	
	public boolean login()
	{
	    driver.findElement(By.name("user_name")).sendKeys("admin");		
		driver.findElement(By.name("user_password")).sendKeys("admin");		
		driver.findElement(By.name("Login")).click();
		boolean val=driver.findElement(By.linkText("Logout")).isDisplayed();
		return val;
	}
	
	public void createlead()
	{
		System.out.println("CreateLead");
	}
	
	public void logout()
	{
		System.out.println("Logout");
	}

}
