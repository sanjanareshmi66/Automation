package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCreateHandlingDisabledElement {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		
		WebElement nameTF = driver.findElement(By.id("name"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].removeAttribute('Disabled')", nameTF);
		nameTF.sendKeys("Sanjana Reshmi");
		
		 WebElement mail = driver.findElement(By.id("email")); 
		js.executeScript("arguments[0].value='reshmisanjana598'", mail);//instead of sendkeys we can use this method 
		
		     
		
	}

}
