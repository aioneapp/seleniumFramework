package automationframework.LandingPage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automationframework.AbstractComponent.AbstractPage;

public class CheckoutPage extends AbstractPage {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[placeholder='Select Country']")
	WebElement Country;
	
	@FindBy(xpath = "//button[contains(@class, 'ta-item')][2]")
	WebElement SelectCountry;

	@FindBy(css = ".action__submit")
	WebElement submitbutton;
	
	
	By ResultList = By.cssSelector(".ta-results");

	public void selectCounty(String countryName) {

		Actions a = new Actions(driver);
		a.sendKeys(Country, countryName).build().perform();
		waitForElementToAppear(ResultList);
		SelectCountry.click();
		

	}

	public ConfirmationCartPage submitButton() {

	    waitForWebElementToDisappear(spinner);

	    waitForElementToBeClickable(submitbutton);

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", submitbutton);

	    return new ConfirmationCartPage(driver);
	}
}
