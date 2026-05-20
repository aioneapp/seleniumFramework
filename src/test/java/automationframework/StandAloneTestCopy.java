package automationframework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTestCopy {
	
	
	    public static void main(String[] args) {

	        String productName = "ZARA COAT 3";

	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        driver.get("https://rahulshettyacademy.com/client/#/auth/login");

	        // Login
	        driver.findElement(By.id("userEmail")).sendKeys("imjyoti@yahoo.com");
	        driver.findElement(By.id("userPassword")).sendKeys("Imjyoti@26");
	        driver.findElement(By.id("login")).click();

	        // Wait for products
	        List<WebElement> products = wait.until(
	                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".mb-3"))
	        );

	        // Find product safely
	        WebElement prod = products.stream()
	                .filter(p -> p.findElement(By.cssSelector("b"))
	                        .getText().equalsIgnoreCase(productName))
	                .findFirst()
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        // Add to cart
	        WebElement addToCart = prod.findElement(By.cssSelector(".card-body button:last-of-type"));
	        wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();

	        // Wait for toast + animation
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

	        // Go to cart (no JS needed)
	        WebElement cartBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']"))
	        );
	        cartBtn.click();

	        // Verify product in cart
	        List<WebElement> cartItems = wait.until(
	                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".cartSection h3"))
	        );

	        boolean match = cartItems.stream()
	                .anyMatch(item -> item.getText().equalsIgnoreCase(productName));

	        Assert.assertTrue(match, "Product not found in cart");

	        // Checkout
	        WebElement checkoutBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//*[normalize-space()='Checkout']")
	                )
	        );
	        checkoutBtn.click();

	        driver.quit();
	    }
	}
	

