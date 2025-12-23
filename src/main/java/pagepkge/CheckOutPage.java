package pagepkge;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
	
	
	WebDriver driver;
	
	
	@FindBy(xpath="//input[@id='first-name']")
	WebElement firstNameField;
	@FindBy(xpath="//input[@id='last-name']")
	WebElement lastNameField;
	@FindBy(xpath="//input[@id='postal-code']")
	WebElement zip_PostalCodeField;
	@FindBy(xpath="//input[@id='continue']")
	WebElement continueButton;
	@FindBy(xpath="//button[@id='finish']")
	WebElement finishButton;
	@FindBy(xpath="//button[@id='back-to-products']")
	WebElement backHomeButton;
	@FindBy(xpath="//div[@class='bm-burger-button']//button")
	WebElement menuButton;
	@FindBy(xpath="//div[@class='bm-menu']//a[@id='logout_sidebar_link']")
	WebElement logOutButton;
	
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void enterValues(String firstname,String lastname,String postalcode) {
		
		firstNameField.sendKeys(firstname);
		lastNameField.sendKeys(lastname);
		zip_PostalCodeField.sendKeys(postalcode);
		
		
	}
	
	public void clickContinueButton() {
		
		continueButton.click();
		
	}
	public void clickFinishButton() {
		
		finishButton.click();
		
		
	}
	public void clickBackHome() {
		
		backHomeButton.click();
				
	}
	
	public void clickSideMenu() {
		
		menuButton.click();
		
	}
	
	public void clickLogOut() {
		
		logOutButton.click();
		
	}

}
