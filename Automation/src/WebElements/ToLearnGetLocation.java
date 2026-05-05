package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetLocation {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
	 Point cooridnates = driver.findElement(By.xpath("//img[@class='nivo-main-image']")).getLocation();
	 System.out.println(cooridnates.getX());
	 System.out.println(cooridnates.getY());
		
	}

}
