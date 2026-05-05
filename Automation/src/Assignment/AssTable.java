package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssTable {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/kiran/OneDrive/Desktop/student.html");
	   String name = driver.findElement(By.xpath("//td[text()='Sanju']")).getText();
	   System.out.println(name);
	   
	 String course = driver.findElement(By.xpath("//td[text()='BCA']")).getText();
	 System.out.println(course);
		
	}

}
