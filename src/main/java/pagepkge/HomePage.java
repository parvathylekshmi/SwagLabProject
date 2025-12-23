package pagepkge;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	
	
	WebDriver driver;
	
	
	
	@FindBy(xpath="//div[@class='header_label']//div[text()='Swag Labs']")
	WebElement SwagLabstext;
	@FindBy(xpath="//div[@class='right_component']//span//select[@class='product_sort_container']")
	WebElement Namedropdown_Element;
	
	public HomePage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
		
	}
	
	
	public String titleVerification() {
		return driver.getTitle();
		
		
		
		
	}
	
	public boolean swagLabsTextDisplayed() {
		return SwagLabstext.isDisplayed();
		
		
		
	}
	
	public void selectFilterDropDown(String text) {
		
		Select select= new Select(Namedropdown_Element);
		select.selectByVisibleText(text);
		
	}
	public void clickAllProductToCart() throws Exception {
		
		List<WebElement> addToCartButton=driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));
		for(WebElement button:addToCartButton)
		{
			button.click();
			Thread.sleep(2000);
		}
		
		
	}
	
	
	
	

}
