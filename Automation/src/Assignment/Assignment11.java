package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment11 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 driver.get("https://www.myntra.com/");
		 
		 JavascriptExecutor js = (JavascriptExecutor)driver;
		 WebElement ele = driver.findElement(By.xpath("//a[text()=' Contact Us ']"));
		 js.executeScript("arguments[0].scrollIntoView(false)", ele);
		 Thread.sleep(1000);

		 driver.findElement(By.xpath("//a[text()=' Contact Us ']")).click();
		 driver.findElement(By.xpath("//input[@autocomplete='new-password']")).sendKeys("9987654321");
		 driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		 driver.findElement(By.xpath("//div[contains (text(),'CONTINUE')]")).click();
		 
		 
		 
		 
		 
		 
		 
		 
	}

}
