package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class CartPage extends BaseTest {
	private WebDriver driver;
	private By signupLogin = By.xpath("//a[@href='/login']");
	
	
	public CartPage (WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickSignupLogin () {
		driver.findElement(signupLogin).click();
	}
	
	
	
	
}
