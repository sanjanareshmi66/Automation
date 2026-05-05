package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToSearch {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("computers");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		driver.navigate().to("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//input[@data-aos='zoom-in']")).click();
		
		
		
		
	}

}
