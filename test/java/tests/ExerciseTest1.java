package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.CartPage;
import pages.Homepage;
import pages.ProductsPage;
import pages.SignupLoginPage;
import utils.TestDataReader;

public class ExerciseTest1 extends BaseTest {
//  @Test
  @Epic("Login Feature")
  @Feature("Valid Login")
  @Story("User logs in with valid credentials")
  @Severity(SeverityLevel.CRITICAL)
  @Test(description = "Exercise test 1")
  public void FashionShop() {
	  Homepage homePage = new Homepage(getDriver());
	  ProductsPage productsPage = new ProductsPage(getDriver(), wait);
	  CartPage cartPage = new CartPage(getDriver());
	  SignupLoginPage signupLoginPage = new SignupLoginPage(getDriver());
	  
	  //2. Navigate to url 
	  homePage.navigate();
	  //3. Click on 'Products' button
	  homePage.ClickProducts();
	  //4. Verify user is navigated to ALL PRODUCTS page successfully
	  productsPage.verifyAllProducts();
	  //5. Enter product name in search input and click search button
	  productsPage.enterSearchBox("for women");
	  //6. Verify 'SEARCHED PRODUCTS' is visible
	  productsPage.verifySearchProduct();
	  //7. Verify all the products related to search are visible
	  productsPage.checkVisibleProd();
	  //8. Add those products to cart
	  productsPage.addToCart();
	  //9. Click 'Cart' button and verify that products are visible in cart
	  productsPage.clickOnCart();
	  //10. Click 'Signup / Login' button and submit login details
	  String email = TestDataReader.get("emailBTVN");
	  String password = TestDataReader.get("passwordBTVN");
	  signupLoginPage.login(email, password);
	  //11. Again, go to Cart page
	  productsPage.clickOnCart();
	  //12. Verify that those products are visible in cart after login as well
	  
  }
}
