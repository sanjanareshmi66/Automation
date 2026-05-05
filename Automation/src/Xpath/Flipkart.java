package Xpath;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("(//Input[@type=\'text\'])[1]")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("(//div[text()='Bank Offer'])[1]")).click();
		  
		
		Set<String> allwinds = driver.getWindowHandles();
		for(String id:allwinds) {
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			
			if(url.contains("https://www.flipkart.com/vivo-t5x-5g-cyb")) {
				String price = driver.findElement(By.xpath("(//div[text()='₹18,999'])[1]")).getText();
				System.out.println(price);
				}
		}
		
	}

}
