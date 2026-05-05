package pageobjectmodel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnStaleElementRefferenceException {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
		List<WebElement> check = driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		for(WebElement ele:check) {
			System.out.println(ele.getText());
			ele.click();
		}
		driver.navigate().to("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
		driver.findElement(By.xpath("//a[text()='Prompt']")).click();
		
		 List<WebElement> check1 = driver.findElements(By.xpath("//input[@type='checkbox']"));
		 for(WebElement ele1:check1) {
			 System.out.println(ele1.getText());
			 ele1.click();
		 }
	}

}
