package driverManager;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class DriverManager {

    public static AndroidDriver driver;

    public static AndroidDriver initDriver() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("udid", "emulator-5554");
        caps.setCapability("platformVersion", "16");
        caps.setCapability("appPackage","com.swaglabsmobileapp");
        caps.setCapability("appActivity","com.swaglabsmobileapp.MainActivity");
        
        caps.setCapability("app",System.getProperty("user.dir") + "/app/SauceLabAndroid.apk");

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/wd/hub"), caps);

        return driver;
    }
}