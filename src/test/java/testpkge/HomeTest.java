package testpkge;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkge.BaseClass;

public class HomeTest extends BaseClass{
	
	
	@Test
	
	
	public void titleVerificationTest() {
		
		String actualTitle=ob1.titleVerification();
		System.out.println(driver.getTitle());
		Assert.assertEquals(actualTitle, "Swag Labs","Title Mismatch");
		
		
	}
	
	@Test
	
	public void swagLabsDisplayedTest() {
		
		boolean swaglabs =ob1.swagLabsTextDisplayed();
		Assert.assertTrue(swaglabs,"Not Displayed");
	}	
		

	@Test
	
	public void selectFilterTest() {
		
		ob1.selectFilterDropDown("Price (low to high)");
		
		
		
	}
	
	@Test
	
	public void clickAllProductToCart() throws Exception {
		
		ob1.clickAllProductToCart();
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
