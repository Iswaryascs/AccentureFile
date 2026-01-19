package SeleniumFrameworkDesign.StepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Learning.SeleniumFrameworkDesign.PageObjects.CartPage;
import Learning.SeleniumFrameworkDesign.PageObjects.CheckoutPage;
import Learning.SeleniumFrameworkDesign.PageObjects.ConfirmationPage;
import Learning.SeleniumFrameworkDesign.PageObjects.LandingPage;
import Learning.SeleniumFrameworkDesign.PageObjects.ProductCatalogue;
import SeleniumFrameworkDesign.TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionImpl extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	@Given ("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage= launchApplication();
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username, String password)
	{
	
		productCatalogue = landingPage.loginApplication(username,password);
	}
	
	@When ("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String productName )
	{
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addToCart(productName);
	}
	
	
	@When ("^And checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) 
	{
        CartPage cartpage = productCatalogue.goToCartPage();
		Boolean match = cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckOut();
		checkoutpage.selectCountry("india");
	    confirmationPage = checkoutpage.submit();
	}
	
 
	@Then ("{string} message is displayed on ConfirmationPage")
	public void message_displayed_on_ConfirmationPage(String string)
	{
		String confirmMessage = confirmationPage.confirmMsg();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		
	}
	@Then ("{string} message is displayed")
	public void something_message_displayed(String strArg1)
	{
		Assert.assertEquals(strArg1, landingpage.getErrorMessage());
		driver.close();
	};
	
}
