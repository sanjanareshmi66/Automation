package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assigment {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
	    driver.findElement(By.xpath("//span[@role='button']")).click();
	    driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("Iphone");
	    driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	    driver.findElement(By.xpath("//div[contains(text(),'Bank Offer')]")).click();
	    
	   
	}

}
