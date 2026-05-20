package automationframework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPractice {

	public static void main(String[] args) {
		
		//static dropdwon
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		WebElement dropdown = driver.findElement(By.name("ctl00$mainContent$DropDownListCurrency"));
		
		Select select = new Select(dropdown);
		select.selectByIndex(1);
		System.out.println(select.getFirstSelectedOption().getText());
		select.selectByVisibleText("AED");
		System.out.println(select.getFirstSelectedOption().getText());
		select.selectByValue("USD");
		System.out.println(select.getFirstSelectedOption().getText());
		
		
		

	}

}
