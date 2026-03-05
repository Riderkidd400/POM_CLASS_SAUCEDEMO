package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class productlist {
	
	public productlist(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement itemOne;
	
	@FindBy(id = "add-to-cart-sauce-labs-bike-light")
	WebElement itemTwo;
	
	@FindBy(id = "shopping_cart_container")
	WebElement cartIcon;
	

	public void addToCart() {
		itemOne.click();
		itemTwo.click();
	}
	
	public void viewCart() {
		cartIcon.click();
	}

}
