package Learning.SeleniumFrameworkDesign.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import SeleniumFrameworkDesign.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	WebDriver driver;

	public CartPage(WebDriver driver) 
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy (css=".cartSection h3")
	List<WebElement> cartProduct;
	
	@FindBy (css=".totalRow button")
	WebElement checkout;
	
	By totalRow = By.cssSelector(".totalRow button");
	
	public Boolean verifyProductDisplay(String zProduct) 
	{
		//List <WebElement> cartProduct = driver.findElements(By.cssSelector(".cartSection h3"));		
		Boolean match =cartProduct.stream().anyMatch(cartProducts->cartProducts.getText().equalsIgnoreCase(zProduct));
		return match;
	}
	public CheckoutPage goToCheckOut()
	{
		//WebElement checkout =driver.findElement(By.cssSelector(".totalRow button"));
	
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		waitForElementToAppearBy(totalRow);
		checkout.click();
		
		return new CheckoutPage(driver);
	}
  }
