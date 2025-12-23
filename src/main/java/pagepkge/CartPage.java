package pagepkge;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//div//a[@class='shopping_cart_link']")
	WebElement clickYourCartButton;
		
	@FindBy(xpath="//span[text()='Your Cart']")
	WebElement yourCartText;
	
	@FindBy(xpath="//div[@class='cart_footer']//button[text()='Checkout']")
	WebElement clickCheckOutButton;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
	}
	
	
	public void clickYourCart() {
		
		clickYourCartButton.click();
		
	}
	
	public boolean yourCartTextDisplayed() {
		return yourCartText.isDisplayed();
		
		
	}
	
	public void clickCheckOut() {
		
		wait.until(ExpectedConditions.elementToBeClickable(clickCheckOutButton));
		clickCheckOutButton.click();
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
