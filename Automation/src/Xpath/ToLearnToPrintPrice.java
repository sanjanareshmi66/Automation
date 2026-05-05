package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnToPrintPrice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://blazedemo.com/reserve.php");
		driver.manage().window().maximize();
		
		String price = driver.findElement(By.xpath("//td[text()='Aer Lingus']/following-sibling::td[3]")).getText();
		System.out.println(price);
		driver.findElement(By.xpath("//td[text()='Aer Lingus']/preceding-sibling::td[2]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		
		
		
		
		
	}

}
