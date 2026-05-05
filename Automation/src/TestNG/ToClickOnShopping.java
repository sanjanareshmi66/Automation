package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToClickOnShopping extends BaseClass{
	@Test
	 public void shopping() {
		driver.findElement(By.linkText("Shopping cart")).click();
		Reporter.log("shopping page is displayed",true);
	}

}
