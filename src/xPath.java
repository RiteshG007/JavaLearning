import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class xPath {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:/Selenium/SeleniumSoftwares/FireFox Driver/geckodriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://localhost:100");
		
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='Login' and @type='submit']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='New Lead']")).click();
		
		driver.findElement(By.xpath("//select[@name='salutationtype']")).sendKeys("Mr.");
		
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Ritesh");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Gedam");
		
		driver.findElement(By.xpath("//input[@name='company']")).sendKeys("TechM");
		
		driver.findElements(By.xpath("//input[@name='assigntype']")).get(1).click();
		
		Thread.sleep(2000);
		
		driver.findElements(By.xpath("//input[@name='button']")).get(0).click();
		
		
		driver.findElement(By.xpath("//input[@name='Edit']")).click();
		
		driver.findElements(By.xpath("//input[@name='button']")).get(1).click();
		
		driver.findElement(By.xpath("//input[@name='Delete']")).click();
				
		driver.quit();
		

	}

}
