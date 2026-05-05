package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGerRect {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		Rectangle value = driver.findElement(By.id("newsletter-subscribe-button")).getRect();
		System.out.println(value.getHeight());
		System.out.println(value.getWidth());
		System.out.println(value.getX());
		System.out.println(value.getY());
		
	}

}
