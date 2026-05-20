package automationframework.LandingPage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automationframework.AbstractComponent.AbstractPage;

public class CartPage extends AbstractPage {

	WebDriver driver;

	public CartPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> CartProducts;

	@FindBy(css = ".totalRow button")
	WebElement CheckOutBotton;

	public Boolean VerifyProductDisplay(String productName) {
		Boolean match = CartProducts.stream().map(e -> e.getText().trim()).peek(System.out::println)
				.anyMatch(name -> name.equalsIgnoreCase(productName));
		return match;

	}

	public CheckoutPage goTocheckOut() {

		waitForElementToBeClickable(CheckOutBotton);

		waitForWebElementToDisappear(spinner);

		CheckOutBotton.click();

		return new CheckoutPage(driver);
	}

}
