package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponentsUtilities.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "[placeholder='Select Country']")
	private WebElement autoSuggestDropDown;
	
	By dropDownCountries = By.cssSelector("[class*='ta-results']");
	
	@FindBy(css = ".action__submit")
	private WebElement placeOrdertButton;
	
	@FindBy(css = "[class*='ta-results']")
	private WebElement dropDownCountriesDummy; // dummy of line 25 element
	
	
	
	
	public void selectCountryDropDown(String country) {
		autoSuggestDropDown.sendKeys(country);
		waitForElementToAppear(dropDownCountries);
		autoSuggestDropDown.sendKeys(Keys.DOWN);
		autoSuggestDropDown.sendKeys(Keys.DOWN);
		autoSuggestDropDown.sendKeys(Keys.ENTER);
	}
	
	public ConfirmationPage submitOrder() throws InterruptedException {
		
		//or we can wait till dropDownCountries to disappear
		scrollIntoView(); //or we can use scroll to element and wait using Thread.sleep
		//waitForElementToDisAppear(dropDownCountriesDummy);
		Thread.sleep(3000);
		placeOrdertButton.click();
		return new ConfirmationPage(driver);
	}
	
	

}
