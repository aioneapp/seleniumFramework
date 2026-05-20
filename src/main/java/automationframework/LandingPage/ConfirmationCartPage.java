package automationframework.LandingPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automationframework.AbstractComponent.AbstractPage;

public class ConfirmationCartPage  extends AbstractPage{
	
	
	WebDriver driver;

	public ConfirmationCartPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h1[@class='hero-primary']")
	WebElement ConfirmationPage;
	//System.out.println(driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText()); driver.close();
	
	public String orderConfirmtion() {
		return ConfirmationPage.getText();
		
	}
			
			 

}
