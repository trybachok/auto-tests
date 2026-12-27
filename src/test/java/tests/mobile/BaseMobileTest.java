package tests.mobile;

import config.Config;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URI;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setAppPackage(Config.getAppPackage())
            .setAppActivity(Config.getAppActivity())
            .setNoReset(true)
            .setForceAppLaunch(true)
            .setShouldTerminateApp(true);

        driver = new AndroidDriver(
            URI.create(Config.getAppiumUrl()).toURL(),
            options
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
