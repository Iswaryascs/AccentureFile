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

public class OrderPage extends AbstractComponents{
	WebDriver driver;

	public OrderPage(WebDriver driver) 
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy (css="tr td:nth-child(3)")
	List<WebElement> productNames;
	
	@FindBy (css=".totalRow button")
	WebElement checkout;
	
	By totalRow = By.cssSelector(".totalRow button");
	
	public Boolean verifyOrderDisplay(String zProduct) 
	{
		//List <WebElement> cartProduct = driver.findElements(By.cssSelector("tr td:nth-child(3)"));		
		Boolean match =productNames.stream().anyMatch(cartProducts->cartProducts.getText().equalsIgnoreCase(zProduct));
		return match;
	}
	
  }
