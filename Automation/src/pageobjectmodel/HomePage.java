package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	//Declaration
    @FindBy(linkText = "Log in")
    private WebElement LoginLink;
    
    @FindBy(linkText = "Register")
    private WebElement registerLink;
    
    @FindBy(linkText = "Search store")
    private WebElement SearchTextField;
    
    @FindBy(linkText = "q")
    private WebElement name;
    
    
    //Initialization
    public HomePage(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    }
    
    public WebElement getregisterlink() {
    	return registerLink;
    	
    }
    public WebElement getLoginLink() {
    	return LoginLink;
    	
    }
    public WebElement getsearchname() {
    	return name;
    }
    
		
	}

