package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSize {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Dimension size = driver.findElement(By.xpath("//img[@class='nivo-main-image']")).getSize();
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
	}

}
