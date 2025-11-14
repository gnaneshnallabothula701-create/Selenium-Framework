package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponentsUtilities.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "[class='cartSection'] h3")
	private List<WebElement> cartProducts;
	
	@FindBy(css = "[class='totalRow'] button")
	private WebElement checkoutButton;
	
	
	
	public boolean checkProductCorrectlyAdded(String prodName) {
		boolean match = cartProducts.stream().anyMatch(cartProd->cartProd.getText().equalsIgnoreCase(prodName));
		return match;
	}
	
	public CheckoutPage clickCheckout() throws InterruptedException {
		scrollIntoView();
		Thread.sleep(2000);
		waitForElementToAppear(checkoutButton);
		checkoutButton.click();
		return new CheckoutPage(driver);
	}
	
	

}
