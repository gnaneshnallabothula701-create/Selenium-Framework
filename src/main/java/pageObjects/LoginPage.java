package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponentsUtilities.AbstractComponent;

public class LoginPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "userEmail")
	private WebElement emailField;
	
	@FindBy(id = "userPassword")
	private WebElement passwordField;
	
	@FindBy(id = "login")
	private WebElement loginButton;
	
	@FindBy(id = "toast-container") //or also we can use (css = "[class*='flyInOut']")
	private WebElement toastMessage;
	
	
	public ProductCatalogPage loginWithCredentials(String email,String pwd) {
		emailField.sendKeys(email);
		passwordField.sendKeys(pwd);
		loginButton.click();
		return new ProductCatalogPage(driver);
	}
	
	public void goTo(String url) {
		driver.get(url);
	}
	
	public String getToastMessage() {
		waitForElementToAppear(toastMessage);
		return toastMessage.getText();
	}
	
	

}
