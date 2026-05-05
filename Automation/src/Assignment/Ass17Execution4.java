package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ass17Execution4 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement scroll = driver.findElement(By.xpath("//button[@id='CIT-chart-submit']"));
		js.executeScript("arguments[0].scrollIntoView(false)", scroll);
		
		driver.findElement(By.xpath("(//button[@aria-label='Close'])[1]")).click();
		
		WebElement amount = driver.findElement(By.xpath("//input[@formcontrolname='cdAmount']"));
		amount.clear();
		amount.sendKeys("40,0000");
		
		WebElement len = driver.findElement(By.xpath("//input[@formcontrolname='cdLength']"));
		len.clear();
		len.sendKeys("49");
		
		WebElement rate = driver.findElement(By.xpath("//input[@formcontrolname='cdRate']"));
		rate.clear();
		rate.sendKeys("00.1%");
		
		WebElement comp = driver.findElement(By.xpath("//div[@class='mat-mdc-select-value']"));
		comp.clear();
		//comp.sendKeys("")
		
		
		
		
		
		
	}

}
