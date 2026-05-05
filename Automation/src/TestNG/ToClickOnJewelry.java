package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToClickOnJewelry extends BaseClass{
	@Test
	public void clickonjew() {
		driver.findElement(By.partialLinkText("Jewelry")).click();
		Reporter.log("Jew are displayed",true);
	}

}
