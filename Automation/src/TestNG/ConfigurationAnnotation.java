package TestNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class ConfigurationAnnotation {
	@BeforeSuite
	public void beforesuit() {
		Reporter.log("beforesuit execute",true);
	}
	
	@AfterSuite
	public void  aftersuite() {
		Reporter.log("aftersuit execute",true);
		
	}
	@BeforeTest
	public void beforesuite() {
		Reporter.log("beforetest execute",true);
	}
	@AfterTest
	public void aftertest() {
		Reporter.log("aftertest execution",true);
		
	}
	@BeforeClass
	public void beforeclass() {
		Reporter.log("beforeclass execute",true);
	}
	@AfterClass
	public void afterclass()  {
		Reporter.log("afterclass execute",true);
	}
	@BeforeMethod
	public void beforemethod() {
		Reporter.log("beforemethod",true);
	}
	@AfterMethod
	public void aftermethod() {
		Reporter.log("aftermethod",true);
	}
	@Test
	public void test() {
		Reporter.log("Test is execute",true);
	}
	
	
	}


