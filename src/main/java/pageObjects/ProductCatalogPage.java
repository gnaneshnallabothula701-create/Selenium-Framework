package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponentsUtilities.AbstractComponent;

public class ProductCatalogPage extends AbstractComponent{
		
	WebDriver driver;
	
	public ProductCatalogPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	By productsInPage = By.cssSelector(".col-lg-4");
	By actProduct = By.cssSelector("button:last-of-type");
	By toastMessage = By.id("toast-container");
	
	@FindBy(xpath = "//div[contains(@class,'col-lg-4')]")
	private List<WebElement> products;
	
	@FindBy(css = ".ngx-spinner-overlay")
	private WebElement spinner;
	
	@FindBy(css = "[routerlink*='cart']")
	private WebElement cartButton;
	
	
	public WebElement productsFind(String productName) {
		
		waitForElementToAppear(productsInPage);
		WebElement product = products.stream()
		.filter(prod->prod.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return product;
	}
	
	public void addProducttoCart(String productName) {
		WebElement product = productsFind(productName);
		product.findElement(actProduct).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisAppear(spinner);
	}
	
	
	
	

}
