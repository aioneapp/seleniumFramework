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
import automationframework.LandingPage.OrderPage;
import automationframework.LandingPage.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test
	public void submitOrder() throws IOException {

	
		String countryName = "india";

		ProductCatalogue ProductCatalogue = landingPage.loginApplication("imjyoti@yahoo.com", "Imjyoti@26");
		List<WebElement> products = ProductCatalogue.getProduct();
		ProductCatalogue.getProductByName(productName);
		ProductCatalogue.addToCart(productName);
		CartPage cartPage = ProductCatalogue.GotoCartPage();
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		CheckoutPage CheckoutPage = cartPage.goTocheckOut();
		CheckoutPage.selectCounty(countryName);
		ConfirmationCartPage ConfirmationCartPage = CheckoutPage.submitButton();
		String confirmation = ConfirmationCartPage.orderConfirmtion();
		Assert.assertTrue(confirmation.equalsIgnoreCase("Thankyou for the order."));

	}

	
	@Test(dependsOnMethods  = {"submitOrder"})
	public void OrderHistoryTest() {
		ProductCatalogue ProductCatalogue = landingPage.loginApplication("imjyoti@yahoo.com", "Imjyoti@26");
		OrderPage ordersPage = ProductCatalogue.goToOrderPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
		
		
	}	
	
}

