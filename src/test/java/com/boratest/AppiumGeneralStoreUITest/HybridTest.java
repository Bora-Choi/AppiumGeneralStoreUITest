package com.boratest.AppiumGeneralStoreUITest;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class HybridTest extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(HybridTest.class);

    @Test
    public void doHybrid() throws InterruptedException {
        logger.info("[START] Hybrid Test started");

        logger.info("[ACTION] Selecting country");
        driver.findElement(By.id("android:id/text1")).click();
        scrollToElement("Armenia").click();
        
        String selectedCountry = driver.findElement(By.id("android:id/text1")).getText();
        logger.info("[VERIFY] Selected country: {}", selectedCountry);
        Assert.assertEquals(selectedCountry, "Armenia", "Selected country should be Armenia");

        logger.info("[ACTION] Typing name: Bora");
        driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Bora");

        logger.info("[ACTION] Hiding keyboard");
        driver.hideKeyboard();

        logger.info("[ACTION] Clicking 'Let's Shop'");
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();

        logger.info("[ACTION] Scrolling to 'Air Jordan 9 Retro'");
        scrollToElement("Air Jordan 9 Retro");

        logger.info("[ACTION] Searching product list and clicking target item");
        List<WebElement> productNames = driver.findElements(By.id("com.androidsample.generalstore:id/productName"));
        List<WebElement> addToCarts = driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart"));

        boolean itemAdded = false;
        for (int i = 0; i < productNames.size(); i++) {
            String name = productNames.get(i).getText();
            logger.info("    -> Found product: {}", name);
            if (name.equalsIgnoreCase("Air Jordan 9 Retro")) {
                logger.info("[ACTION] Clicking 'Add to Cart' for: {}", name);
                addToCarts.get(i).click();
                itemAdded = true;
                break;
            }
        }
        
        Assert.assertTrue(itemAdded, "'Air Jordan 9 Retro' should be added to cart");


        logger.info("[ACTION] Going to cart");
        driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
        Thread.sleep(2000);

        logger.info("[ACTION] Proceeding to WebView");
        driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
        Thread.sleep(7000);

        logger.info("[ACTION] Logging available context handles");
        Set<String> contextNames = driver.getContextHandles();
        for (String context : contextNames) {
            logger.info("    -> Context found: {}", context);
        }

        logger.info("[ACTION] Switching to WebView context");
        driver.context("WEBVIEW_com.androidsample.generalstore");
        Thread.sleep(5000);

        logger.info("[ACTION] Typing 'nike shoes' in WebView search");
        driver.findElement(By.name("q")).sendKeys("nike shoes");
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        Thread.sleep(5000);

        logger.info("[ACTION] Pressing BACK key");
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(5000);

        logger.info("[ACTION] Switching back to Native context");
        driver.context("NATIVE_APP");
        
        logger.info("[VERIFY]Checking if current context is 'NATIVE_APP' before verifying toast message");
        String currentContext = driver.getContext();
        Assert.assertEquals(currentContext, "NATIVE_APP", "Context should be switched to NATIVE_APP");

        logger.info("[END] Hybrid Test completed successfully");
    }
}
