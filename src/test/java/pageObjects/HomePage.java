package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	// constructor, locators, action methods
	

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//h5[text()=\"Book Store Application\"]")
	WebElement link_Bookstore;

	public void click_Bookstore() throws InterruptedException {
		
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].scrollIntoView(true)");

		Actions a = new Actions(driver);
		a.scrollToElement(link_Bookstore).perform();
		Thread.sleep(10);
		link_Bookstore.click();
	}

}
