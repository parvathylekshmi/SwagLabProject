package pagepkge;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	
	WebDriver driver;
	
	
	@FindBy(xpath="//input[@id='user-name']")
	WebElement userNameField;
	@FindBy(xpath="//input[@id='password']")
	WebElement passwordField;
	@FindBy(xpath="//input[@id='login-button']")
	WebElement loginButton;
	
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void enterValues(String username,String password) {
		
		userNameField.sendKeys(username);
		passwordField.sendKeys(password);
		
	}
	
	public void clickLoginButton() {
		
		loginButton.click();
	}
	
	
	
	
	
	
	
	
	

}
