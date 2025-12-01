package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class LoginPage extends BasePage {

	

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "userName")
	WebElement txt_UseName;

	@FindBy(id = "password")
	WebElement txt_Password;

	@FindBy(id = "login")
	WebElement btn_Login;

	@FindBy(xpath = "//button[text()=\"Log out\"]")
	WebElement btn_Logout;

	public void set_UserName() {
		txt_UseName.sendKeys("DivyaMohan");
	}

	public void set_Password() {
		txt_Password.sendKeys("Divya@1995");
	}

	public void click_Login() {
		btn_Login.click();
	}

	public void verify_Logout() {
		boolean status = btn_Logout.isDisplayed();
		Assert.assertTrue(status, "Login failed");

	}

	public void goToLogin() {
		set_UserName();
		set_Password();
		click_Login();
	}
}
