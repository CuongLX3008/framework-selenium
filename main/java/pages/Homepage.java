package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class Homepage extends BaseTest {
	private WebDriver driver;
	private By productsBtn = By.xpath("//a[@href='/products']");
	
	public Homepage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void navigate() {
		driver.navigate().to("https://automationexercise.com/");
	}
	
	//step 3: click on Product
	public void ClickProducts() {
		driver.findElement(productsBtn).click();
	}
	
}

