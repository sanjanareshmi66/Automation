package pageobjectmodel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ToRegister {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fis = new FileInputStream("./TestData/commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		String url = prop.getProperty("url");
		//String firstname = prop.getProperty("Firstname");
		//String lastname = prop.getProperty("Lastname");
		String email = prop.getProperty("email");
		String pass = prop.getProperty("password");
		//String confpass = prop.getProperty("ConfirmPassword");
		
		driver.get(url);
		HomePage hp = new HomePage(driver);
		hp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmailtextfield().sendKeys(email);
		lp.getPasswordtextfield().sendKeys(pass);		
		
		
		
	}

}
