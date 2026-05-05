package windowmethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetPosition {
	public static void main(String[] args) {
		
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().getPosition();
		 driver.get("https://www.myntra.com/");
		 
		   //Point coordinates= driver.manage().window().getPosition();
		 
		// System.out.println(coordinates);
		 //System.out.println(coordinates.getX();
		 System.out.println(coordinates.getY());
		 
		 
		 
		 
	}

}
