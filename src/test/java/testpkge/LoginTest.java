package testpkge;

import org.testng.annotations.Test;

import basepkge.BaseClass;

public class LoginTest extends BaseClass{
	
	
	@Test
	
	public void loginTest() {
		
		ob.enterValues("standard_user", "secret_sauce");
		ob.clickLoginButton();
	}
	
	
	

}
