package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponentsUtilities.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{
	
WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className = "hero-primary")
	private WebElement confirmText;

	
	public String getConfirmText() {
		return confirmText.getText();
	}
		

}
