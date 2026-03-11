package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

	AndroidDriver driver;
	WebDriverWait wait;

	public CartPage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	private By cartPageTitle = AppiumBy.accessibilityId("test-Cart Content");
	private By cartItem = AppiumBy.accessibilityId("test-Item");
	private By productName = By
			.xpath("//android.view.ViewGroup[@content-desc='test-Description']/android.widget.TextView[1]");
	private By productPrice = By.xpath("//android.view.ViewGroup[@content-desc='test-Price']/android.widget.TextView");
	private By productQuantity = By
			.xpath("//android.view.ViewGroup[@content-desc='test-Amount']/android.widget.TextView");
	private By checkoutBtn = AppiumBy.accessibilityId("test-CHECKOUT");

	public boolean isCartPageDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageTitle)).isDisplayed();
	}

	public String getProductName() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText().trim();
	}

	public String getProductPrice() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText().trim();
	}

	public String getProductQuantity() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productQuantity)).getText().trim();
	}

	public void checkout() {

		wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
	}
}