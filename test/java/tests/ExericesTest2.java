package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.Homepage;
import pages.ProductsPage;

public class ExericesTest2 extends BaseTest {
	@Epic("Login Feature")
	  @Feature("Valid Login")
	  @Story("User logs in with valid credentials")
	  @Severity(SeverityLevel.CRITICAL)
	  @Test(description = "Exercise Test 2")
  public void Shop() {
	  Homepage homepage = new Homepage(getDriver());
	  ProductsPage productsPage = new ProductsPage(getDriver(), wait);
	  //Step 2 Navigate to url 'http://automationexercise.com'
	  homepage.navigate();
	  //Step 3  Click on 'Products' button
	  homepage.ClickProducts();
	  //Step 4 Verify user is navigated to ALL PRODUCTS page successfully
	  productsPage.verifyAllProducts();
	  //Step 5 Click on 'View Product' button
	  productsPage.viewProd();
	  //Step 6 Verify 'Write Your Review' is visible
	  productsPage.verifyReview();
	  //Step 7 Enter name, email and review
	  productsPage.writeReview("CuongLX", "CuongLX@wru.vn", "test review message");
	  //Step 8 Click 'Submit' button
	  productsPage.clickSubmit();
	  //Step 9 Verify success message 'Thank you for your review.'
	  productsPage.verifyMessage();
  }
}
