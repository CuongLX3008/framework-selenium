package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupLoginPage {
	private WebDriver driver;
	private By login = By.xpath("//button[@data-qa='login-button']");
	private By email = By.xpath("//input[@data-qa='login-email']");
	private By password = By.xpath("//input[@data-qa='login-password']");
	
	
	public SignupLoginPage (WebDriver driver) {
		this.driver = driver;
	}
	
	public void submitLogin (String emailAddr, String pass) {
		driver.findElement(login).sendKeys(emailAddr);		
		driver.findElement(password).sendKeys(pass);
	}
	public void clickBtnSignUp() {
		driver.findElement(login).click();
	}
	public void login (String emailAddr, String pass) {
		this.submitLogin(emailAddr, pass);
		this.clickBtnSignUp();
	}
	
	
}
