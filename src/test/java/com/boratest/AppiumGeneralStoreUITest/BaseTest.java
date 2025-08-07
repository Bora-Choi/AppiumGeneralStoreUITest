package com.boratest.AppiumGeneralStoreUITest;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    protected AndroidDriver driver;
    protected AppiumDriverLocalService service;

    private static final String DEVICE_NAME = "Pixel 4";
    private static final String PLATFORM_NAME = "Android";
    private static final int IMPLICIT_WAIT_SEC = 10;
    private static final int SERVER_TIMEOUT_SEC = 60;
    private static final String APPIUM_JS_PATH = "C:\\Users\\Bora\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js";
    private static final String APP_PATH = System.getProperty("user.dir") + "/src/test/resources/General-Store.apk";
    private static final String SERVER_URL = "http://127.0.0.1:4723";

    @BeforeClass
    public void setup() throws MalformedURLException {
        logger.info("Start: Appium server setup");

        service = new AppiumServiceBuilder()
                .withAppiumJS(new File(APPIUM_JS_PATH))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .withTimeout(Duration.ofSeconds(SERVER_TIMEOUT_SEC))
                .withArgument(GeneralServerFlag.ALLOW_INSECURE, "chromedriver_autodownload")
                .build();

        service.start();
        logger.info("Appium server started");

        logger.info("Initializing Android driver");
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(DEVICE_NAME)
                .setPlatformName(PLATFORM_NAME)
                .setApp(APP_PATH);

        driver = new AndroidDriver(new URL(SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_SEC));

        logger.info("Android driver initialized with implicit wait: {} seconds", IMPLICIT_WAIT_SEC);
        logger.info("End: Appium server setup");
    }
    
    @BeforeMethod
    public void restartApp() {
        logger.info("Restarting app before test");
        if (driver != null) {
            try {
                driver.terminateApp("com.androidsample.generalstore");
                driver.activateApp("com.androidsample.generalstore");
                logger.info("App restarted successfully");
            } catch (Exception e) {
                logger.error("Failed to restart app", e);
            }
        }
    }

    /**
     * Scrolls to a visible element by its text.
     *
     * @param text Visible text to scroll to
     * @return WebElement once found
     */
    public WebElement scrollToElement(String text) {
        logger.info("[ACTION] Scrolling to element with text: '{}'", text);
        WebElement element = driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(text(\"" + text + "\"))"
        ));
        logger.info("[ACTION] Found element with text: '{}'", text);
        return element;
    }

    /**
     * Captures and returns the visible toast message.
     * Fails test if it does not match expected.
     *
     * @param expected Expected toast message
     * @return Actual toast message
     */
    public String getToastMessage(String expected) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Toast")));

        String toastMsg = toast.getAttribute("text");
        if (toastMsg == null || toastMsg.isEmpty()) {
            toastMsg = toast.getAttribute("name");  // Fallback
        }
        if (toastMsg == null || toastMsg.isEmpty()) {
            toastMsg = toast.getText(); 
        }

        logger.info("[TOAST] Captured message: {}", toastMsg);
        AssertJUnit.assertEquals("Toast message does not match!", expected, toastMsg);
        return toastMsg;
    }


	@AfterClass
    public void tearDown() {
        logger.info("Start: Test environment cleanup");

        if (driver != null) {
            driver.quit();
            logger.info("Android driver stopped");
        }

        if (service != null && service.isRunning()) {
            service.stop();
            logger.info("Appium server stopped");
        }

        logger.info("End: Test environment cleanup");
    }
}
