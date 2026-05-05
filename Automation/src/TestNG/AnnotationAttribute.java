package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AnnotationAttribute {
	@Test(enabled=false,priority=-8)
	public void demo( ) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("Welcome page is displayed",true);
		}
@Test(priority = 2, dependsOnMethods = "Register")
public void login() {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/login");
	Reporter.log("Loginpage is displayed",true);
	}
@Test(priority = 1)
public void register() {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/register");
	Reporter.log("Register is displayed",true);
}


}
