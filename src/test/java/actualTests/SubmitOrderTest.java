package actualTests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import TestComponentUtility.BaseTest;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.OrdersPage;
import pageObjects.ProductCatalogPage;

public class SubmitOrderTest extends BaseTest{
	

	String prodName = "ZARA COAT 3";
	
	@Test(dataProvider = "loginData",groups = {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws InterruptedException, IOException {
		
		ProductCatalogPage catalogPage = loginPage.loginWithCredentials(input.get("email"), input.get("password"));
		
		catalogPage.productsFind(input.get("productName"));
		catalogPage.addProducttoCart(input.get("productName"));
		CartPage cartPage = catalogPage.cartButtonClick();
		
		boolean match = cartPage.checkProductCorrectlyAdded(input.get("productName"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage  = cartPage.clickCheckout();
		
		checkoutPage.selectCountryDropDown("India");
		ConfirmationPage confirmPage = checkoutPage.submitOrder();
		
		//selenium searches for visible text not the one in dom
		String text = confirmPage.getConfirmText();
		Assert.assertEquals(text,"THANKYOU FOR THE ORDER.");
	}
	
	@Test(dependsOnMethods = {"submitOrder"} )
	public void checkOrder() {
		//here we above to use same credentials because this method is depending on the above method and if
		//this method runs first order is not created at first
        ProductCatalogPage catalogPage = loginPage.loginWithCredentials("shivan@gmail.com", "Shiva@1997");
		OrdersPage ordersPage = catalogPage.ordersButtonClick();
		boolean match = ordersPage.checkProductCorrectlyAddedInOrders(prodName);
		Assert.assertTrue(match);	
	}
	
	
	@DataProvider
	public Object[][] loginData() throws IOException {
		
		List<HashMap<String, String>> data = readJsonFileToHashMap(System.getProperty("user.dir")+"\\src\\test\\java\\testData\\LoginData.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
		
		
//		Map<String,String> map = new HashMap<String, String>();
//		map.put("email", "shivan@gmail.com");
//		map.put("password", "Shiva@1997");
//		map.put("productName", "ZARA COAT 3");
//		
//		Map<String,String> map1 = new HashMap<String, String>();
//		map1.put("email", "dummy123990@gmail.com");
//		map1.put("password", "Dummy123");
//		map1.put("productName", "IPHONE 13 PRO");
//		
//		return new Object[][] {{map},{map1}};
//		return new Object[][] {
//			{"shivan@gmail.com", "Shiva@1997","ZARA COAT 3"},
//			{"dummy123990@gmail.com", "Dummy123","ADIDAS ORIGINAL"}
//		};
	}

}
