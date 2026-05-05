package handlingdropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSingleSelect {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		driver.manage().window().maximize();
		
		WebElement sel = driver.findElement(By.id("select3"));
		Select s = new Select(sel);
		//s.selectByIndex(1);
		s.selectByValue("India");
		//s.selectByVisibleText(India);
		
	      List<WebElement> alloption = s.getOptions();
	      for(WebElement ele:alloption){
	    	  System.out.println(ele.getText());
	    	  
	      }
	      System.out.println();
	       
	      WebElement sel1 = driver.findElement(By.id("select5"));
	      Select st = new Select(sel1);
	      st.selectByVisibleText("Karnataka");
	      List<WebElement> alloptions1 = st.getOptions();
	      for(WebElement ss: alloptions1) {
	    	  System.out.println(ss.getText());
	      }
	      
	     WebElement sel2 = driver.findElement(By.className("Select City"));
	     Select s2 = new Select(sel2);
	     s2.selectByVisibleText("Bijapur");
	     List<WebElement> alloptions2 = s2.getOptions();
	     for(WebElement sl: alloptions2) {
	    	 System.out.println(sl.getText());
	     }
	                
	      
		
		
		
		
	}

}
