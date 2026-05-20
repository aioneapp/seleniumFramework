package automationframework.AbstractComponent;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import automationframework.LandingPage.CartPage;
import automationframework.LandingPage.OrderPage;

public class AbstractPage {

	WebDriver driver;

	public AbstractPage(WebDriver driver) {

		this.driver = driver;
	}

	@FindBy(css = "[routerlink='/dashboard/cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink='/dashboard/myorders']")
	WebElement orderHeader;

	// By cart = By.cssSelector("button[routerlink='/dashboard/cart']);

	protected By spinner = By.cssSelector(".ngx-spinner-overlay");

	public void waitForElementToBeClickable(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void waitForSpinnerToDisappear() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
	}

	public void waitForElementToAppear(By findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	public void waitForWebElementToDisappear(By findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

//	    
//	    wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}

	public void waitForAllWebElementsToAppear(List<WebElement> elements) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	}
	
	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}

	public CartPage GotoCartPage() {

		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrderPage goToOrderPage() {

		orderHeader.click();
		OrderPage ordersPage = new OrderPage(driver);
		return ordersPage ;
	}


	@FindBy(css = ".mb-3")
	WebElement visiblity;

}
