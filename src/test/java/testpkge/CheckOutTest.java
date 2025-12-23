package testpkge;

import org.testng.annotations.Test;

import basepkge.BaseClass;

public class CheckOutTest extends BaseClass{
	
	
	@Test(priority=1)
	
	public void userDetailsTest() {
		
		ob3.enterValues("Arya", "M", "697812");
		
		
	}
	
	@Test(priority=2)
	
	public void clickButton() {
		
		ob3.clickContinueButton();
		ob3.clickFinishButton();
		ob3.clickBackHome();
		
	}
	
	@Test(priority=3)
	
	public void clickMenuButton() {
		
		ob3.clickSideMenu();
		ob3.clickLogOut();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
