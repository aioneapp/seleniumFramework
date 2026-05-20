package automationframework.LandingPage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automationframework.AbstractComponent.AbstractPage;

public class ProductCatalogue extends AbstractPage {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	/*
	 * Real-world analogy By productBy → address (location of shop) products →
	 * actual items in the shop Pehle confirm karte ho shop open hai (wait) phir
	 * andar jaake items lete ho (elements)
	 */

	// @FindBy(css = ".mb-3")
	// List<WebElement> products;

	By productBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");

	public List<WebElement> getProduct() {

		waitForElementToAppear(productBy);

		// Suggested by ChatGpt- @FindBy cached reference kabhi Jenkins me sync nahi
		// hota.

		// driver.findElements() fresh DOM se data uthata hai.

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		waitForAllWebElementsToAppear(products);
		System.out.println("Total products: " + products.size());

		for (WebElement p : products) {
			System.out.println(p.findElement(By.cssSelector("b")).getText());
		}

		return products;
	}

	// 🔥 STEP 1: FIND PRODUCT (STREAM LOGIC HERE)
	public WebElement getProductByName(String productName) {

		/*
		 * WebElement prod = getProduct().stream() .filter(product ->
		 * product.findElement(By.cssSelector("b")).getText().equals(productName)).
		 * findFirst() .orElse(null);
		 * 
		 * return prod;
		 */

		return getProduct().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().trim()
						.equalsIgnoreCase(productName.trim()))
				.findFirst().orElseThrow(() -> new RuntimeException("Product not found: " + productName));
	
	}

	public void addToCart(String productName) {

		WebElement prod = getProductByName(productName);

		prod.findElement(addToCart).click();

		waitForWebElementToDisappear(spinner);
	}

	/*
	 * @FindBy(css = "b") WebElement ProductNameZ;
	 * 
	 * By ProductNameZara = By.cssSelector("b");
	 * 
	 * public WebElement findProduct() {
	 * 
	 * products.getFirst().findElement(ProductNameZara);
	 * 
	 * return ProductNameZ;
	 * 
	 * }
	 */
}
