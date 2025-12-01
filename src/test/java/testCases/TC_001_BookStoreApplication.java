package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageObjects.BooksPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;

public class TC_001_BookStoreApplication extends BaseClass {

	
	HomePage hp;
	BooksPage bp;
	LoginPage lp;

	@Test(priority = 1)
	public void books_homepage() {
		hp = new HomePage(driver);
		hp.click_Bookstore();

		bp = new BooksPage(driver);
		bp.click_Login();

	}

	@Test(priority = 2)
	public void books_Loginpage() {
		lp = new LoginPage(driver);
		lp.goToLogin();

	}

	@Test(dependsOnMethods = "books_Loginpage")
	public void verfiy_loginpage() {
		lp.verify_Logout();

	}

}
