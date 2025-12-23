package testpkge;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkge.BaseClass;

public class CartTest extends BaseClass{
	
	
	@Test(priority=1)
	
	public void clickYourCartTest()  {
		ob2.clickYourCart();
		
	}
	
	
	@Test(priority=2)
	
	public void yourCartTextDisplayed() {
		
		boolean yourCart=ob2.yourCartTextDisplayed();
		Assert.assertTrue(yourCart,"Not Displayed");
		
	}
	
	
	@Test(priority=3)
	
	public void clickCheckOutButtonTest() {
		
		ob2.clickCheckOut();
		
		
	}
	
	
	
	
	
	

}
