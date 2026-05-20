package automationframework.LandingPage;
import java.util.List;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automationframework.AbstractComponent.AbstractPage;


public class OrderPage extends AbstractPage {

	WebDriver driver;

	public OrderPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(css =".totalRow button")
	WebElement CheckOutBotton;

	
	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> productNames;
	
	public Boolean VerifyOrderDisplay(String productName) {
		Boolean match = productNames.stream().map(e ->e.getText().trim()).peek(System.out::println).anyMatch(name->name.equalsIgnoreCase(productName));
		return match;

	}
	
	

}
