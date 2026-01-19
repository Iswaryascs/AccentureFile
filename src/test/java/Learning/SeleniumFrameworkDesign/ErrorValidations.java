package Learning.SeleniumFrameworkDesign;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import Learning.SeleniumFrameworkDesign.PageObjects.CartPage;
import Learning.SeleniumFrameworkDesign.PageObjects.CheckoutPage;
import Learning.SeleniumFrameworkDesign.PageObjects.ConfirmationPage;
import Learning.SeleniumFrameworkDesign.PageObjects.ProductCatalogue;
import SeleniumFrameworkDesign.TestComponents.BaseTest;

public class ErrorValidations extends BaseTest {

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=SeleniumFrameworkDesign.TestComponents.Retry.class)
	public void LoginErrorValidation() throws IOException
	{
		
		
		
	    landingpage.loginApplication("ish10@gmail.com", "Selenium10");//invalid credentials
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
		
	}
	
	@Test
	public void productErrorValidation()
	{
		
	
	String countryInd ="india";
	String productName = "ZARA COAT ";
	ProductCatalogue productCatalogue= landingpage.loginApplication("ish10@gmail.com", "Selenium10" );
	List<WebElement> products = productCatalogue.getProductList();
	productCatalogue.addToCart(productName);
	CartPage cartpage = productCatalogue.goToCartPage();
	
	Boolean match = cartpage.verifyProductDisplay(productName);
	Assert.assertTrue(match);
	CheckoutPage checkoutpage = cartpage.goToCheckOut();
	checkoutpage.selectCountry(countryInd);
	ConfirmationPage confirmationPage = checkoutpage.submit();
	String confirmMessage = confirmationPage.confirmMsg();
	Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}

}
