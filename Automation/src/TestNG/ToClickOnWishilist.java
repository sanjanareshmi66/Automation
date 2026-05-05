package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToClickOnWishilist extends BaseClass {
	@Test
	public void wishilist() {
		driver.findElement(By.linkText("Wishlist")).click();
		Reporter.log("wishlist is displayed",true);
	}

}
