package pom1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login extends Baseclass{
	
	public Login() {
		   
		PageFactory.initElements(driver, this);
	}
	
	@FindBy( xpath = "(//input[@placeholder='First Name'])")
	private  WebElement firstname;
	
	@FindBy(xpath = "(//input[@type='text'])[2]")
	private WebElement lastname;

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}
	

}
