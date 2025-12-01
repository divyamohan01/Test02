package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BooksPage extends BasePage {
	
	

	public BooksPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//span[text()=\"Login\"]")
	private WebElement link_Login;

	public void click_Login() {
		link_Login.click();
	}

}
