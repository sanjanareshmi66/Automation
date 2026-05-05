package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearncssSector {
	public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("small-searchterms")).sendKeys("Mobile");
		
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		
		
		
		
	
		
	}

}
