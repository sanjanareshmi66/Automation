package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToSearch extends BaseClass{
	@Test
	public void search() {
		driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
		Reporter.log("Lapotop displayed",true);
		
	}

}
