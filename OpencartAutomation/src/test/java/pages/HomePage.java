package pages;
import org.openqa.selenium.*;
public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver = driver;
		
	}
	By searchBox = By.name("Search");
	By searchBtn = By.cssSelector("button.btn-default");
	
	public void searchProduct(String product)
	{
		driver.findElement(searchBox).sendKeys(product);
		((WebElement) driver.findElements(searchBtn)).click();
		
	}

}
