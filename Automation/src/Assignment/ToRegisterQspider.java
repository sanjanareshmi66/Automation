package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToRegisterQspider {
	public static void main(String[] args) throws InterruptedException {
		 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		
		Thread.sleep(2000);
	
		driver.findElement(By.id("name")).sendKeys("Sanjana");
		driver.findElement(By.name("email")).sendKeys("reshmisanjana598@gmail.com");
		
		driver.findElement(By.name("password")).sendKeys("Vaishnavi@123");
		driver.findElement(By.id("Register")).click();
		
	}

}
