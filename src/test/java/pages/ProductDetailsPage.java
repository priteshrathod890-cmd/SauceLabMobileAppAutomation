package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailsPage {

	AndroidDriver driver;
	WebDriverWait wait;

	public ProductDetailsPage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// Locators
	By productPage = AppiumBy.accessibilityId("test-Inventory item page");
	By productName = AppiumBy
			.xpath("//android.view.ViewGroup[@content-desc='test-Description']//android.widget.TextView[1]");
	By productPrice = AppiumBy.accessibilityId("test-Price");
	By addToCart = AppiumBy.accessibilityId("test-ADD TO CART");
	By cartIcon = AppiumBy.accessibilityId("test-Cart");

	public boolean isProductDetailsDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPage)).isDisplayed();
	}

	public boolean isProductNameDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed();
	}

	public String getProductName() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
	}

	public boolean isProductPriceDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).isDisplayed();
	}

	public String getProductPrice() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
	}

	// Scroll until Add to Cart visible
	public void scrollToAddToCart() {

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().description(\"test-ADD TO CART\"))"));
	}

	public void clickAddToCart() {
		wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
	}

	public void openCart() {
		wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
	}

}