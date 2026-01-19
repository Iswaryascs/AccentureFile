package Learning.SeleniumFrameworkDesign.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import SeleniumFrameworkDesign.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) 
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (css=".form-group input")
	WebElement country;
	@FindBy (xpath="//button[contains(@class,'ta-item')][2]")
	WebElement countryButton;
	@FindBy (css=".action__submit")
	WebElement submit;
	
	
	By results = By.cssSelector(".ta-results");
	
	public void selectCountry(String countryInd)
	{
		//WebElement country = driver.findElement(By.cssSelector(".form-group input"));
		sendKeys(country,countryInd);
		waitForElementToAppearBy(results);
		countryButton.click();
	}
	public ConfirmationPage submit() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele = driver.findElement(By.cssSelector(".action__submit"));
		js.executeScript("arguments[0].click()", ele);
		//js.executeScript("window.scrollBy(0,200)");
		
		//submit.click();
		return new ConfirmationPage(driver);
	}
	
	

	
	
	
	
	
}
