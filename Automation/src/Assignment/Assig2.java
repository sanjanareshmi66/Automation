package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assig2 {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.flipkart.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			
		    driver.findElement(By.xpath("//span[@role='button']")).click();
		    WebElement searchbox = driver.findElement(By.xpath("//input[contains(@type,'text')]"));
		    searchbox.sendKeys("iphone 17");
		    //driver.findElement(By.xpath("button[@type='button']")).click();
		    driver.findElement(By.xpath("(//button[contains(@title,'Search for Products')])")).click();
}
}