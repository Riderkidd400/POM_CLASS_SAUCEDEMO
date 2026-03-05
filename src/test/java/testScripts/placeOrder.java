package testScripts;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.TestBase;
import pages.CartPage;
import pages.CheckoutPage;
import pages.logInPage;
import pages.productlist;


public class placeOrder {
	
	WebDriver driver;
	logInPage loginpage;
	productlist productlist;
	CartPage cartpage;
	CheckoutPage checkoutpage;
	
	@BeforeTest
	public void setup() {
		
		TestBase.intidriver();
		driver = TestBase.getDriver();
		TestBase.OpenUrl("https://www.saucedemo.com/");
		
		loginpage = new logInPage(driver);
		productlist = new productlist(driver);
		cartpage =new CartPage(driver);
		checkoutpage = new CheckoutPage(driver);
		
	}
	
	@Test(priority = 1)
	public void login() {
		
		loginpage.login("standard_user", "secret_sauce" );
		
		Assert.assertTrue(loginpage.isOnProducts("Products"));
		
	}
	
	@Test(dependsOnMethods = "login")
	public void product() {
		
		productlist.addToCart();
		productlist.viewCart();
		
		
	}
	
	@Test(dependsOnMethods = "product")
	public void cart() {
		
		cartpage.isItemAdded();
		cartpage.checkoutItems();
				
	}
	
	@Test(dependsOnMethods = "cart")
	public void checkout() {
		
		checkoutpage.provideDetails("Mani", "Maran", "638102");
		checkoutpage.checkoutOrder();
		checkoutpage.isOrderSuccess();
		
				
	}
}
