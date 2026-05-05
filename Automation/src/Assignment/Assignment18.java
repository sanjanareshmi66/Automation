package Assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Assignment18 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.abhibus.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//WebElement ele = driver.findElement(By.xpath("//h2[text()='Popular Bus Routes']"));
		//Actions act = new Actions(driver);
		//act.scrollToElement(ele).perform();
		
		WebElement route = driver.findElement(By.xpath("(//div[text()='Bangalore '])[1]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false)", route);
		
		//clicking on route bus
		driver.findElement(By.xpath("(//div[text()='Bangalore '])[1]/..//a[text()='View Buses']")).click();
		
		WebElement partner = driver.findElement(By.xpath("//span[text()='Bus Partner']"));
		js.executeScript("arguments[0].scrollIntoView(true)", partner);
		partner.click();
		
		driver.findElement(By.xpath("//label[text()='BigBus']/..//input[@type='checkbox']")).click();
		Thread.sleep(15000);
		
		driver.findElement(By.xpath("//label[text()='DNR Express']/..//input[@type='checkbox']")).click();
		List<WebElement> busname = driver.findElements(By.xpath("//h5[text()='A1 Transports']"));
		WebElement depttime = driver.findElement(By.xpath("//span[contains(@class,'departure-time text-neutral-500')]"));
		//driver.
		
		

	
		
		
		
		
		
		//(//div[@class='row card-body  light  sm'])[8]
		
		
		
		
		
		
		
		
        
	}

}
