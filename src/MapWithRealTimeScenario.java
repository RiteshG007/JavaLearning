import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MapWithRealTimeScenario {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TLP 63\\Desktop\\Personal\\Selenium Practice\\Software\\ChromeDriver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://classic.crmpro.com/index.html");
		
		//driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("RiteshStaff");
		//driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Ritesh@123");
		
		System.out.println(getCredentialMap());
		System.out.println(getCredentialMap().get("StaffUser"));
		String staff_credentials= getCredentialMap().get("StaffUser");   //RiteshStaff:Ritesh@123
		
		//driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(staff_credentials.split(":")[0]);
		//driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(staff_credentials.split(":")[1]);
		
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(getUserName("PowerUser"));
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(getPassword("PowerUser"));

	}
	
	public static HashMap<String,String> getCredentialMap()
	{
		HashMap<String,String> userMap=new HashMap<String,String>();
		userMap.put("StaffUser", "RiteshStaff:Ritesh@123");
		userMap.put("PowerUser", "RiteshPower:Ritesh@123");
		userMap.put("AdminUser", "RiteshAdmin:Ritesh@123");
		userMap.put("StandardUser", "RiteshStandard:Ritesh@123");
		
		return userMap;
				
	}
	
	public static String getUserName(String role)
	{
		String credentials=getCredentialMap().get(role);
		return credentials.split(":")[0];
				
	}
	
	public static String getPassword(String role)
	{
		String credentials=getCredentialMap().get(role);
		return credentials.split(":")[1];
				
	}
	
	
	
	
	
	
	
	
	

}
