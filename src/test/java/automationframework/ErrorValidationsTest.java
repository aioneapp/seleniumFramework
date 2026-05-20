package automationframework;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import automationframework.LandingPage.CartPage;
import automationframework.LandingPage.CheckoutPage;
import automationframework.LandingPage.ConfirmationCartPage;
import automationframework.LandingPage.LandingPage;
import automationframework.LandingPage.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups = {"ErrorHandling"})
	public void loginErrorValidation() throws IOException
		{

			String ProductName = "ZARA COAT 3";
			String countryName = "india";

			landingPage.loginApplication("imjyoti@yahoo.com", "Imjyoti@26");
			Assert.assertEquals("Incorrect email or password. ", landingPage.getErrorMessage());
			
			
		}

		@Test
		public void productErrorValidation() throws IOException {
			{

				String ProductName = "ZARA COAT 33";
				String countryName = "india";

				ProductCatalogue ProductCatalogue = landingPage.loginApplication("imjyoti@yahoo.com", "Imjyoti@26");
				List<WebElement> products = ProductCatalogue.getProduct();
				ProductCatalogue.getProductByName(ProductName);
				ProductCatalogue.addToCart(ProductName);
				CartPage cartPage = ProductCatalogue.GotoCartPage();
				Boolean match = cartPage.VerifyProductDisplay(ProductName);
				Assert.assertTrue(match);
				

			}
		
		
	}

		
		
}
