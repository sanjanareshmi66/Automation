package pageobjectmodel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnTestScriptLogin {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fis = new FileInputStream("./TestData/commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String url = prop.getProperty("url");
		prop.getProperty("email");
		prop.getProperty("password");
		
		driver.get(url);
		HomePage hp = new HomePage(driver);
		hp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmailtextfield().sendKeys("reshmisanjan598@gmail.com");
		lp.getPasswordtextfield().sendKeys("demooshop");
	}

}
