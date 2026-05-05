package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnRegister {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		 
		 driver.findElement(By.linkText("Register")).click();
		 driver.findElement(By.id("gender-female")).click();
		 driver.findElement(By.id("FirstName")).sendKeys("Sanjana");
		 
		 driver.findElement(By.id("LastName")).sendKeys("Reshmi");
		 driver.findElement(By.name("Email")).sendKeys("reshmisanjana598@gmail.com");
		 
		 driver.findElement(By.name("Password")).sendKeys("Vaishnavi@456");
		 driver.findElement(By.name("ConfirmPassword")).sendKeys("Vaishnavi@456");
		 
		 driver.findElement(By.id("register-button")).click();
		 
		 
		 
		 
		
	}

}
