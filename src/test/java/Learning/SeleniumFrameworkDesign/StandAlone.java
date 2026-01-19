package Learning.SeleniumFrameworkDesign;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Learning.SeleniumFrameworkDesign.PageObjects.LandingPage;

public class StandAlone {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		

		driver.findElement(By.id("userEmail")).sendKeys("ish10@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Selenium@10");
		driver.findElement(By.id("login")).click();
		
		//Explicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		String zProduct = "ZARA COAT 3";
		
		List<WebElement> products =  driver.findElements(By.cssSelector(".mb-3"));
		//Java Streams
		WebElement prod =products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(zProduct)).findFirst().get();
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type ")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='toast-container']")));	
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		//To Check if ZaraCoat is present in cart
		List <WebElement> cartProduct = driver.findElements(By.cssSelector(".cartSection h3"));		
		Boolean match =cartProduct.stream().anyMatch(cartProducts->cartProducts.getText().equalsIgnoreCase(zProduct));
		Assert.assertTrue(match);
		//To Click on Checkout
		WebElement checkout =driver.findElement(By.cssSelector(".totalRow button"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".totalRow button")));
		checkout.click();
		
		//select India in dropdown
		WebElement country = driver.findElement(By.cssSelector(".form-group input"));
		Actions a = new Actions(driver);
		a.sendKeys(country, "india").build().perform();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		js.executeScript("window.scrollBy(0,100)");
		driver.findElement(By.cssSelector(".action__submit")).click();
		//To Check confirm message 
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
		
		

	}

}
