package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class PurchaseFlowTest extends BaseTest {

	@Test
	public void completePurchaseFlow() {

		LoginPage login = new LoginPage(driver);
		ProductListPage products = new ProductListPage(driver);
		ProductDetailsPage details = new ProductDetailsPage(driver);
		CartPage cart = new CartPage(driver);
		CheckoutPage checkout = new CheckoutPage(driver);
		CheckoutOverviewPage overview = new CheckoutOverviewPage(driver);
		CheckoutCompletePage complete = new CheckoutCompletePage(driver);

		// Step 1 — Launch & Login
		login.login("standard_user", "secret_sauce");
		Assert.assertTrue(products.isProductListPageDisplayed(), "Login failed or Product list page not displayed");

		//Step 2 — Product Selection
		products.openFirstProduct();
		Assert.assertTrue(details.isProductDetailsDisplayed(), "Product details page not loaded");
		Assert.assertTrue(details.isProductNameDisplayed(), "Product name not visible");
		Assert.assertTrue(details.isProductPriceDisplayed(), "Product price not visible");

		String productName = details.getProductName();
		String productPrice = details.getProductPrice();

		//Step 3 — Add To Cart
		details.scrollToAddToCart();
		details.clickAddToCart();
		details.openCart();

		Assert.assertTrue(cart.isCartPageDisplayed(), "Cart page not loaded");
		Assert.assertEquals(cart.getProductName(), productName, "Product name mismatch in cart");
		Assert.assertEquals(cart.getProductPrice(), productPrice, "Product price mismatch in cart");
		Assert.assertEquals(cart.getProductQuantity(), "1", "Product quantity incorrect");

		//Step 4 — Checkout
		cart.checkout();

		// Validate checkout information page loaded
		Assert.assertTrue(driver.getPageSource().contains("CHECKOUT"), "Checkout information page not loaded");

		// Fill checkout information
		checkout.fillCheckoutInfo("Pritesh", "Rathod", "380001");


		//Step 5 — Overview Validation
		Assert.assertTrue(overview.isOverviewPageDisplayed(), "Checkout overview page not loaded");

		// Validate product details
		Assert.assertTrue(overview.validateProductDetails(productName, productPrice),
				"Product details mismatch on overview page");

		// Finish order
		overview.clickFinish();

		//Step 6 — Order Confirmation
		Assert.assertTrue(complete.isOrderConfirmationDisplayed(), "Order confirmation page not displayed");

		// Validate confirmation message
		Assert.assertTrue(complete.getOrderStatusMessage().contains("THANK YOU"),
				"Order success message not displayed");

		// Navigate back to home
		complete.clickBackToHome();
	}
}