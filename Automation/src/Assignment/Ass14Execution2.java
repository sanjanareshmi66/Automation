package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Ass14Execution2 {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://blazedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//select[@class='form-inline']")).sendKeys("Mexico City");
		driver.findElement(By.xpath("//select[@name='toPort']")).sendKeys("London");
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		driver.findElement(By.xpath("//input[@class='btn btn-small']")).click();
		driver.findElement(By.id("inputName")).sendKeys("Sanjana R");
		driver.findElement(By.id("address")).sendKeys("Basava Nagar");
		driver.findElement(By.id("city")).sendKeys("Bijapur");
		driver.findElement(By.id("state")).sendKeys("Karanataka");
		driver.findElement(By.id("zipCode")).sendKeys("586128");
		driver.findElement(By.id("cardType")).sendKeys("American Express");
		driver.findElement(By.id("creditCardNumber")).sendKeys("1234657");
		driver.findElement(By.id("creditCardMonth")).click();
		driver.findElement(By.id("creditCardYear")).click();
		driver.findElement(By.id("nameOnCard")).sendKeys("Divya");
		driver.findElement(By.id("rememberMe")).click();
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("./SCREENSHOT/test.png");
		FileHandler.copy(temp, perm);
		
		
		
		
		
		
	}

}
