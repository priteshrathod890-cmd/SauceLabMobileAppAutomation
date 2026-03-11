package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductListPage;

public class LoginTest extends BaseTest {

	@Test
	public void validLogin() {

		LoginPage login = new LoginPage(driver);
		ProductListPage products = new ProductListPage(driver);

		login.login("standard_user", "secret_sauce");

		// Validate successful login
		Assert.assertTrue(products.isProductListPageDisplayed(), "Login failed - Product List page not displayed");
	}

	@Test
	public void invalidLogin() {

		LoginPage login = new LoginPage(driver);

		login.login("invalid", "wrong");

		// Validate error message displayed
		Assert.assertTrue(login.isErrorDisplayed(), "Error message not displayed for invalid login");
	}
}