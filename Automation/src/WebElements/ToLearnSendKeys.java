package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSendKeys {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://newme.asia/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("(//button[contains(@class,'customButton customButton-')])[2]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Jewellery", Keys.ENTER);

	}

}
