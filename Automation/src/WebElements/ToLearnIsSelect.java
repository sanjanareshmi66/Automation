package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnIsSelect {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.manage().window().maximize();
		WebElement radiobutton = driver.findElement(By.xpath("//label[text() = 'Good']/preceding-sibling::input"));
		boolean status = radiobutton.isSelected();
		System.out.println(status);
		radiobutton.click();
		boolean status1 = radiobutton.isSelected();
		System.out.println(status1);
	}
}
