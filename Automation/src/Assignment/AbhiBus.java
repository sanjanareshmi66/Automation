package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbhiBus {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.abhibus.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//h2[contains(text(),'Popular Bus Routes')]")).click();
		
		
		
		
		
		
		
		
		
	}

}
