package abstractComponentsUtilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.CartPage;
import pageObjects.OrdersPage;

public class AbstractComponent {

	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css = "[routerlink*='cart']")
	private WebElement cartButton;
	
	@FindBy(css = "[routerlink*='myorders']")
	private WebElement ordersButton;
	
	public OrdersPage ordersButtonClick() {
		ordersButton.click();
		return new OrdersPage(driver);
	}
	
	
	public CartPage cartButtonClick() {
		cartButton.click();
		return new CartPage(driver);
	}
	
	public void scrollIntoView() {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("window.scrollBy(0,1000);");
	}
	

	public void waitForElementToAppear(By findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
	public void waitForElementToAppear(WebElement we) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(we));

	}

	public void waitForElementToDisAppear(WebElement we) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(we));
		
		//or use Thread.sleep(2000) instead of above wait because above spinner element to disappear its taking 5 seconds

	}

}
