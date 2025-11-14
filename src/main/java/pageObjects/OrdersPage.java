package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponentsUtilities.AbstractComponent;

public class OrdersPage extends AbstractComponent{
	
	WebDriver driver;
	
	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "tr td:nth-child(3)")
	private List<WebElement> orderProducts;
	
	public boolean checkProductCorrectlyAddedInOrders(String prodName) {
		boolean match = orderProducts.stream().anyMatch(orderProd->orderProd.getText().equalsIgnoreCase(prodName));
		return match;
	}
	
	
	

}
