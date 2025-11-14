package actualTests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneECommerceE2ETest {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("shivan@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Shiva@1997");
		driver.findElement(By.id("login")).click();
		
		String prodName = "ADIDAS ORIGINAL";
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4")));
		
		List<WebElement> productNames = driver.findElements(By.xpath("//div[contains(@class,'col-lg-4')]"));
		WebElement product = productNames.stream()
		.filter(prod->prod.findElement(By.cssSelector("b")).getText().equals(prodName)).findFirst().orElse(null);
		//here filter returns stream of elements from them select first or null
		product.findElement(By.cssSelector("button:last-of-type")).click();
				
		//wait till toast message is visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container"))); 
		
		//wait till spinner gets invisible  //.ng-animating
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ngx-spinner-overlay"))));

		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartProductNames = driver.findElements(By.cssSelector("[class='cartSection'] h3"));
		boolean bool = cartProductNames.stream().anyMatch(cartProd->cartProd.getText().equalsIgnoreCase(prodName));
		Assert.assertTrue(bool);
		
		driver.findElement(By.cssSelector("[class='totalRow'] button")).click();
		
		//Actions ac = new Actions(driver);
		WebElement autoDD = driver.findElement(By.cssSelector("[placeholder='Select Country']"));
		//ac.sendKeys(autoDD, "India").build().perform();
		autoDD.sendKeys("India");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class*='ta-results']"))); 
		autoDD.sendKeys(Keys.DOWN);
		autoDD.sendKeys(Keys.DOWN);
		autoDD.sendKeys(Keys.ENTER);
		
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("[class*='ta-results']"))); 
			
		Thread.sleep(3000);
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		//selenium searches for visible text not the one in dom
		Assert.assertTrue(driver.findElement(By.className("hero-primary")).getText().equalsIgnoreCase("Thankyou for the order."));
	}

}
