package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Ass13Execution1 {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
        
        driver.findElement(By.xpath("//a[text()='Twitter']")).click();
        Set<String> allwinids = driver.getWindowHandles();
        for(String s:allwinids) {
        	driver.switchTo().window(s);
        }
        driver.findElement(By.xpath("//span[text()='Create account']")).click();
        
        driver.findElement(By.xpath("//input[@autocomplete='name'] ")).sendKeys("Sanjana P Reshmi");
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("reshmisanjana598@gmail.com");
         WebElement month = driver.findElement(By.id("SELECTOR_1"));
        Select s1 = new Select(month);
        s1.selectByIndex(8);
        WebElement date = driver.findElement(By.id("SELECTOR_2"));
       Select s2 = new Select(date);
       s2.selectByIndex(9);
      WebElement year = driver.findElement(By.id("SELECTOR_3"));
      Select s3 = new Select(year);
      s3.selectByVisibleText("2003");
        
        
         TakesScreenshot ts =(TakesScreenshot)driver;
          File temp = ts.getScreenshotAs(OutputType.FILE);
          File perm = new File("./SCREENSHOT/img.png");
          FileHandler.copy(temp, perm);
          
                      
               
         
		
	}

}
