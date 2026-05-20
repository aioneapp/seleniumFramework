package automationframework;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import automationframework.LandingPage.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingPage;

	public WebDriver initializeBrowser() throws IOException {

		Properties properties = new Properties();
		// FileInputStream fs = new
		// FileInputStream("C:\\Users\\jykumari\\eclipse-workspace\\SeleniumFrameworkDesign\\src\\main\\java\\automationframework\\Resources\\resources.properties");

		FileInputStream fs = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/java/automationframework/Resources/resources.properties");
		properties.load(fs);
		// String browserName = System.getProperty("browser")!= null ?
		// System.getProperty("browser") :properties.getProperty("browser") ;
		// String browserName = System.getProperty("browser", "chrome");

		String browserName = System.getProperty("browser", properties.getProperty("browser"));

		// properties.getProperty("browser");
		if (browserName.contains("chrome")) {

			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if (browserName.contains("headless")) {

				options.addArguments("headless");
				options.addArguments("--window-size=1440,990");

			}
			driver = new ChromeDriver(options);
		}

		else if (browserName.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		if (!browserName.contains("headless")) {
			driver.manage().window().maximize();
		}

		return driver;
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeBrowser();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();

	}

}
