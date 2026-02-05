package stepdefinitions;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
public class Steps {
	WebDriver driver;
	HomePage home;
	ProductPage product;
	
	public void openApp()
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demp.opencart.com/");
		home = new HomePage(driver);
		product = new ProductPage(driver);
		
	}
	public void search(String item) {
		home.searchProduct(item);
		product.selectProduct();
	}
	public void addToCart()
	{
		product.addToCart();
	}

}
