package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToClickOnBooks extends BaseClass{
	@Test
	public void clickonbook() {
		driver.findElement(By.partialLinkText("Books")).click();
		Reporter.log("Books are dispalyed",true);
	}

}
