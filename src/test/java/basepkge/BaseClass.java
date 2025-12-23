package basepkge;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkge.CartPage;
import pagepkge.CheckOutPage;
import pagepkge.HomePage;
import pagepkge.LoginPage;

public class BaseClass {
	
	public static WebDriver driver;
	public static LoginPage ob;
	public static HomePage ob1;
	public static CartPage ob2;
	public static CheckOutPage ob3;
	
	
	
	@BeforeTest
	
	public void setUp() {
		
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	
	public void  myPageClassObjectCreation() {
		
		
		ob= new LoginPage(driver);
		ob1=new HomePage(driver);
		ob2=new CartPage(driver);
		ob3=new CheckOutPage(driver);
		
		
		
	}
	
	
	/*@AfterTest
	
	public void tearDown() {
		
		driver.quit();
	}*/
	
	
	
	}
