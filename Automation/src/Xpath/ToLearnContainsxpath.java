package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnContainsxpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("//input[contains(@title,'Search for ')]")).sendKeys("Dress");
		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
		
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div [contains(text(),'Demo Web Shop.')]"));
		
		
		
		driver.quit();
		
		
		
			
		
		
	}

}
