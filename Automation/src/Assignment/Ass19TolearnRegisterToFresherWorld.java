package Assignment;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ass19TolearnRegisterToFresherWorld {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fils = new FileInputStream("./TestData/fresherworld.properties");
		Properties prop = new Properties();
		prop.load(fils);
		
		String url = prop.getProperty("url");
		String name = prop.getProperty("Name");
		String email = prop.getProperty("Email");
		String mob = prop.getProperty("mobile");
		String age = prop.getProperty("Age");
		
		driver.get(url);
		driver.findElement(By.id("firstname")).sendKeys(name);
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("mobile")).sendKeys(mob);
		driver.findElement(By.id("datepicker")).sendKeys(age);
	
		
		WebElement qualification = driver.findElement(By.id("course"));
		Select s = new Select(qualification);
		s.selectByVisibleText("BE/B.Tech");
		
		driver.findElement(By.id("hasWorkExp0"));
		
		
		
		
		
		
		
		
		
	}

}
