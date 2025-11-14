package actualTests;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponentUtility.BaseTest;
import pageObjects.CartPage;
import pageObjects.ProductCatalogPage;

public class ErrorValidationTest extends BaseTest {
	//comments.
	@Test(groups = {"ErrorHandling"})  //retryAnalyzer = IRetry.class)
	public void loginErrorValidationTest() {
		
		loginPage.loginWithCredentials("shivan@gmail.com", "Shiva1997");
		String tMsgText = loginPage.getToastMessage();
		Assert.assertEquals(tMsgText, "Incorrect email or password.");

	}
	
	@Test
	public void productValidationTest() {
		
		String prodName = "ADIDAS ORIGINAL";
		
		ProductCatalogPage catalogPage = loginPage.loginWithCredentials("dummy123990@gmail.com", "Dummy123");
		
		catalogPage.productsFind(prodName);
		catalogPage.addProducttoCart(prodName);
		CartPage cartPage = catalogPage.cartButtonClick();
		
		boolean match = cartPage.checkProductCorrectlyAdded("ADIDAS 1 ORIGINAL");
		Assert.assertFalse(match);
		
		
	}

}
