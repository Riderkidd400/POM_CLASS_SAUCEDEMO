package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logInPage {
	
	@FindBy(id="user-name")WebElement usernametab;
	@FindBy(id="password")WebElement passwordtab;
	@FindBy(id="login-button")WebElement loginbutton;
	@FindBy(css = "span.title")WebElement title;

	public logInPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void login(String u_name, String p_word) {
		
		usernametab.sendKeys(u_name);
		passwordtab.sendKeys(p_word);
		loginbutton.click();
		
				
	}
	
	public boolean isOnProducts(String TitleName) {
		
		TitleName = title.getText();
		
		System.out.println(TitleName);
		
		return title.isDisplayed();
	}
	

}
