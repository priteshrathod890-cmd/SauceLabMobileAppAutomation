package base;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import driverManager.DriverManager;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        driver = DriverManager.initDriver();
    }

    @AfterClass
    public void teardown(){

        if(driver!=null){
            driver.quit();
        }
    }
}