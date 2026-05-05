package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//Declaration
	@FindBy(id="Email")
	private WebElement EmailTextFiled;
	
	@FindBy(id="Password")
	private WebElement PasswordTextField;
	
	@FindBy(xpath = "(//input[@type='submit'])[2]")
	private WebElement LoginButton;
		
	//Initialization
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//call gettermethods
	
	public WebElement getEmailtextfield() {
		return EmailTextFiled;
		
}
      public WebElement getPasswordtextfield() {
		return PasswordTextField;
		
    	  
      }	
	
	
	
	

}
