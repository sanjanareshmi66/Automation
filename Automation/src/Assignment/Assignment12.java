package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment12 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 driver.get("https://demoapps.qspiders.com/");
		 driver.manage().window().maximize();
		 Thread.sleep(5000);
		 
		 driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		 driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		 driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
		 WebElement ele = driver.findElement(By.id("select-multiple-native"));
		 Thread.sleep(1000);
		 
		 Select s1 = new Select(ele);
		 s1.selectByVisibleText("White Gold Plated Pr...");
		 s1.selectByVisibleText("DANVOUY Womens T Shi...");
	 s1.selectByVisibleText("Opna Women's Short S...");
	 driver.findElement(By.xpath("//button[text()='Add']")).click();
	 
	 driver.findElement(By.xpath("//a[text()='Search With Select']")).click();
	 
	 
	 
		 
		 
		 
	}

}
