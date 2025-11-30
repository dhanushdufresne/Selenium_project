package pom1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Baseclass {
	
public static WebDriver driver;
	
	public static  void openChrome() {
      
		 driver =  new ChromeDriver();

	}
	
	public static  void maximize() {
		
		driver.manage().window().maximize();

	}
	
   public static  void launchURL(String url) {

        driver.get(url);

}
   public static void  passTheValue( WebElement ref ,String value) {

   
    ref.sendKeys(value);
    
}
   public static void  clickButton( WebElement ref) {

	   
	    ref.click();
	    
	}
   
	public void selectDropdownByValue(WebElement element, String value) {
	    Select s = new Select(element);
	    s.selectByValue(value);
	}
	
	
	public static  void selectDropdownByIndex(WebElement element, int index){
	    Select s = new Select(element);
	    s.selectByIndex(index);
	}
	
	
	public static void selectDropdownByVisibleText(WebElement element, String text) {
	    Select s = new Select(element);
	    s.selectByVisibleText(text);
	}
	
	
	public static void pageTitle(){
		String title =driver.getTitle();
		System.out.println(title);
	
	}

}
