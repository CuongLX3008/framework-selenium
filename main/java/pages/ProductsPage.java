package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BaseTest;

public class ProductsPage extends BaseTest {
	private WebDriver driver;
	// locator
	private By clickCart = By.xpath("//li//a[@href='/view_cart']");
	private By titleAllProduct = By.xpath("//h2[@class='title text-center']");
	private By searchBox = By.id("search_product");
	private By searchBtn = By.id("submit_search");
	private By verifySearchProduct = By.xpath("//h2[contains(text(),'Searched Products')]");
	private By visibleProd = By.xpath("//div[contains(@class, 'productinfo')]");
	private By addProducts = By.xpath("//a[contains(text(),'Add to cart')]");
	private By verifyAdded = By.xpath("//h4[contains(text(), 'Added!')]");
	private By continueShopping = By.xpath("//button[@class = 'btn btn-success close-modal btn-block']");
	private By viewProduct = By.xpath("//a[@href='/product_details/1']");
	private By verifyReview = By.xpath("//a[@href='#reviews']");
	private By yourName = By.id("name");
	private By emailAdrress = By.id("email");
	private By addReview = By.id("review");
	private By submitBtn = By.id("button-review");
	private By messageReview = By.xpath("//span[contains(text(), 'Thank you for your review.')]");
	
	protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	
	public ProductsPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	//BT 1 -> step 1.4: Verify user is navigated to ALL PRODUCTS page successfully
	public void verifyAllProducts() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(titleAllProduct));
		String allProd = driver.findElement(titleAllProduct).getText();
		Assert.assertEquals(allProd, "ALL PRODUCTS");
	}
	//1.5: Enter product name in search input and click search button
	public void enterSearchBox(String keySearch) {
		driver.findElement(searchBox).sendKeys(keySearch);
		driver.findElement(searchBtn).click();
	}
	//1.6: Verify 'SEARCHED PRODUCTS' is visible
	public void verifySearchProduct() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifySearchProduct));
	}
	//1.7: Verify all the products related to search are visible
	public void checkVisibleProd() {
		//wait until searched products is visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(visibleProd));
		//add searched products into list
		List<WebElement> products = driver.findElements(visibleProd);
		By keySearch = By.xpath("//input[@value='for women']");
		//wait until keySearch is visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(keySearch));
		
		for(WebElement i : products) {
			Assert.assertTrue(i.isDisplayed());
		}
	}
	//1.8: Add those products to cart
	public void addToCart() {
		List<WebElement> listProducts = driver.findElements(visibleProd);
		for (WebElement i : listProducts) {
			driver.findElement(addProducts).click();
			driver.findElement(continueShopping).click();
		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyAdded));
	}
	//1.9: Click 'Cart' button and verify that products are visible in cart
	public void clickOnCart () {
		driver.findElement(clickCart).click();
	}
	//BT 2 -> step 2.5: Click on 'View Product' button
	public void viewProd() {
		driver.findElement(viewProduct).click();
	}
	//2.6: Verify 'Write Your Review' is visible
	public void verifyReview () {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyReview));
		String title = driver.findElement(verifyReview).getText();
		Assert.assertEquals(title, "WRITE YOUR REVIEW");
	}
	//2.7: Enter name, email and review
	public void writeReview(String name, String email, String review) {
		driver.findElement(yourName).sendKeys(name);
		driver.findElement(emailAdrress).sendKeys(email);
		driver.findElement(addReview).sendKeys(review);
	}
	//2.8:  Click 'Submit' button
	public void clickSubmit() {
		driver.findElement(submitBtn).click();
	}
	//2.9: Verify success message 'Thank you for your review.'
	public void verifyMessage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(messageReview));
		String message = driver.findElement(messageReview).getText();
		Assert.assertEquals(message, "Thank you for your review.");
	}

}
