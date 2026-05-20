package automationframework;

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

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest2 {

	public static void main(String[] args) throws InterruptedException {

		String ProductName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("imjyoti@yahoo.com");
		driver.findElement(By.id("userPassword")).sendKeys("Imjyoti@26");
		driver.findElement(By.id("login")).click();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".mb-3")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		System.out.println(products.size());

		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst()
				.orElse(null);
		// System.out.println(prod.getText());

		JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("arguments[0].scrollIntoView(true);", prod);

		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", prod);

		WebElement addToCart = prod.findElement(By.xpath(".//button[contains(.,'Add To Cart')]"));

		wait.until(ExpectedConditions.elementToBeClickable(addToCart));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCart);
		addToCart.click();

		// prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		// wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		// wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

		// Wait for spinner to appear (optional but stabilizes timing)
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
		} catch (Exception e) {
			// ignore if it doesn't appear
		}

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));

		WebElement ClickOnCart = driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']"));
		// js.executeScript("arguments[0].scrollIntoView({block: 'center'});",
		// ClickOnCart);
		ClickOnCart.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));

		List<WebElement> cart = driver.findElements(By.cssSelector(".cartSection h3"));

		boolean match = cart.stream().map(e -> e.getText().trim()).peek(System.out::println) // debug
				.anyMatch(name -> name.equalsIgnoreCase(ProductName));

		Assert.assertTrue(match);

		/*
		 * 
		 * List<WebElement> cart = driver.findElements(By.cssSelector(".cart h3"));
		 * cart.forEach(item -> System.out.println("Cart item: " + item.getText() ));
		 * System.out.println("Expected: " + ProductName);
		 * System.out.println("Cart size: " + cart.size());
		 * 
		 * 
		 * Boolean cartPage = cart.stream().anyMatch(c ->
		 * c.getText().equalsIgnoreCase(ProductName)); cart.forEach(item ->
		 * System.out.println("Cart item: " + item.getText()));
		 * System.out.println("Expected: " + ProductName); Assert.assertTrue(cartPage);
		 */

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div[class*='overlay']")));

		By checkoutLocator = By.xpath("//li[contains(@class,'totalRow')]//button[text()='Checkout']");
		WebElement checkoutBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutLocator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", checkoutBtn);
		Thread.sleep(500);

		wait.until(ExpectedConditions.elementToBeClickable(checkoutLocator));

		checkoutBtn.click();

		/*
		 * WebElement checkoutBtn = wait.until( ExpectedConditions.elementToBeClickable(
		 * By.xpath("//*[normalize-space(text())='Checkout']") ) );
		 * js.executeScript("arguments[0].scrollIntoView({block: 'center'});",
		 * checkoutBtn); checkoutBtn.click();
		 */

		/*
		 * WebElement dynamicdropdown=
		 * driver.findElement(By.xpath("//input[@placeholder='Select Country']"));
		 * dynamicdropdown.sendKeys("IND");
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(
		 * By.cssSelector(".ta-results")));
		 * 
		 * List<WebElement> countries = driver.findElements(By.cssSelector(".ta-item"));
		 * 
		 * 
		 * WebElement conuntryIND = countries.stream() .filter(c ->
		 * c.getText().trim().equalsIgnoreCase("India")) .findFirst() .orElse(null);
		 * 
		 * conuntryIND.click();
		 */

		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[contains(@class, 'ta-item')][2]")).click();

		driver.findElement(By.xpath("//a[contains(@class,'action__submit') and contains(.,'Place Order')]")).click();
		Thread.sleep(500);

		System.out.println(driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText());
		driver.close();

	}

}
