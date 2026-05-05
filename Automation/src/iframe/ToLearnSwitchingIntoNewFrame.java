package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchingIntoNewFrame {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.rediff.com/");
		driver.manage().window().maximize();
		
		//driver.switchTo().frame("moneyiframe");
		
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='moneyiframe']"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//span[text()='NSE']")).click();
		driver.switchTo().defaultContent();

		driver.findElement(By.linkText("Create Account")).click();
		
		
	}

}
