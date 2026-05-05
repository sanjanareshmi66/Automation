package webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnNavigate {
	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.myntra.com/");
		 driver.manage().window().maximize();
		 
		 driver.navigate().back();
		 Thread.sleep(2000);
		 
		 driver.navigate().forward();
		 Thread.sleep(2000);
		 
		 driver.navigate().refresh();
		 Thread.sleep(2000);
		 
		 //driver.navigate().to("https://newme.asia/");
	
		 driver.navigate().to(new String("https://newme.asia/"));
		  
		 
		
	}

}
