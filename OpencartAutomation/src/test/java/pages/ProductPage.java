package pages;
import org.openqa.selenium.*;
public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		
	}
	By firstProduct = By.cssSelector(".product-thumb h4 a");
	By addToCart = By.id("button-cart");
	
	public void selectProduct() {
		driver.findElement(firstProduct).click();
		
	}
	public void addToCart()
	{
		driver.findElement(addToCart).click()
;
		}

}
