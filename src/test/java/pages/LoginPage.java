package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

	AndroidDriver driver;
	WebDriverWait wait;

	public LoginPage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// Locators
	By username = AppiumBy.accessibilityId("test-Username");
	By password = AppiumBy.accessibilityId("test-Password");
	By loginBtn = AppiumBy.accessibilityId("test-LOGIN");

	By errorMsg = AppiumBy.xpath("//android.widget.TextView[contains(@text,'Username and password do not match')]");

	public void login(String user, String pass) {

		wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
		wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
		wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
	}

	// Verify error message displayed
	public boolean isErrorDisplayed() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).isDisplayed();
	}

}