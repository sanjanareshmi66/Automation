package Assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnPrintPriceOfIphone {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@role='button']")).click();
        driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("Iphone 17");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[contains(@title,'Search for')]")).click();
        driver.findElement(By.xpath("//div[contains(text(),'Bank Offer')]")).click();
        
       Set<String> ids = driver.getWindowHandles();
       
       for(String id : ids) {
    	   driver.switchTo().window(id);
    	   
       }
          String price = driver.findElement(By.xpath("//div[contains(text(),'₹')]")).getText();
          System.out.println(price);
        
        
        
        
        
		
	}

}
