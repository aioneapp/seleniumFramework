package automationframework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;



public class StandAloneAmazon {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup(); 
		WebDriver driver = new ChromeDriver();
	    driver.get("https://www.amazon.in/");
	    driver.manage().window().maximize();
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
	    //searchBox.sendKeys("shoes");
	    //serachBox.sendKeys(Keys.ENTER);
	    searchBox.sendKeys("shoes" + Keys.ENTER); //best approach
	   //driver.findElement(By.id("nav-search-submit-button")).click();
	   List<WebElement> products = driver.findElements(By.xpath("//div[@data-component-type='s-search-result']"));
	   
	     
	   products.stream().filter(p -> p.findElement(By.xpath(".//h2")).getText().contains("Nike")).findFirst().orElse(null);
	   
	   
		/*
		 * JavascriptExecutor js = (JavascriptExecutor) driver;
		 * 
		 * for (int i = 0; i < 5; i++) { try { WebElement nike =
		 * driver.findElement(By.xpath("//*[contains(text(),'Nike')]")); if
		 * (nike.isDisplayed()) { break; } } catch (Exception e) {
		 * js.executeScript("window.scrollBy(0, 1000)"); } }
		 */

		
	}

}
