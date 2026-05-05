package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToClickOnShoes extends BaseClass{
	@Test
	public void purchase() {
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
		Reporter.log("purchase shoes",true);
		
	}

}
