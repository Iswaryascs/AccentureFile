package Learning.SeleniumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Learning.SeleniumFrameworkDesign.PageObjects.CartPage;
import Learning.SeleniumFrameworkDesign.PageObjects.CheckoutPage;
import Learning.SeleniumFrameworkDesign.PageObjects.ConfirmationPage;
import Learning.SeleniumFrameworkDesign.PageObjects.LandingPage;
import Learning.SeleniumFrameworkDesign.PageObjects.OrderPage;
import Learning.SeleniumFrameworkDesign.PageObjects.ProductCatalogue;
import SeleniumFrameworkDesign.AbstractComponents.AbstractComponents;
import SeleniumFrameworkDesign.TestComponents.BaseTest;

public class SubmitOrder extends BaseTest {

	String zProduct = "ZARA COAT 3";
	@Test(dataProvider="getData",groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input  ) throws IOException
	{
		String countryInd ="india";
		
		ProductCatalogue productCatalogue= landingpage.loginApplication(input.get("email"), input.get("password") );
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addToCart(input.get("product"));
		CartPage cartpage = productCatalogue.goToCartPage();
		
		Boolean match = cartpage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckOut();
		checkoutpage.selectCountry(countryInd);
		ConfirmationPage confirmationPage = checkoutpage.submit();
		String confirmMessage = confirmationPage.confirmMsg();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	
//	public String getScreenShot(String testCaseName) throws IOException
//	{
//		TakesScreenshot ts = (TakesScreenshot) driver;
//		File source = ts.getScreenshotAs(OutputType.FILE);
//		File file = new File(System.getProperty("user.dir")+"//reports//"+ testCaseName + ".png");
//		FileUtils.copyFile(source, file);
//		return System.getProperty("user.dir")+"//reports//"+ testCaseName + ".png";
//		
//		
//	}
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
		    List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\SeleniumFrameworkDesign\\data\\PurchaseOrder.json");
			return new Object [][] {{data.get(0)},{data.get(1)}};			
		}
}
//@Test(dependsOnMethods={"submitOrder"}) //Dependency Method

		/*
		 * public void OrderHistoryTest() { ProductCatalogue productCatalogue=
		 * landingpage.loginApplication("ish10@gmail.com", "Selenium@10"); OrderPage
		 * orderpage = productCatalogue.goToOrdersPage();
		 * Assert.assertTrue(orderpage.verifyOrderDisplay(zProduct));
		 * 
		 * }
		 */
		
//		@DataProvider
//		public Object[][] getData()
//		{
//			return new Object [][] {{"ish10@gmail.com","Selenium@10","ZARA COAT 3"},
//				{"ish10@gmail.com","Selenium@10","ADIDAS ORIGINAL"}};
//		}
//HashMap <String,String> map= new HashMap<String, String>();
//map.put("email", "ish10@gmail.com");
//map.put("password", "Selenium@10");
//map.put("zProduct", "ZARA COAT 3");
//
//HashMap <String,String> map1= new HashMap<String, String>();
//map1.put("email", "ish10@gmail.com");
//map1.put("password", "Selenium@10");
//map1.put("zProduct", "ADIDAS ORIGINAL");
//		