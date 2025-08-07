package com.boratest.AppiumGeneralStoreUITest;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GeneralStoreTest extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(GeneralStoreTest.class);

    @Test
    public void dropDownTest() {
        logger.info("[START] dropDownTest");

        driver.findElement(By.id("android:id/text1")).click();
        logger.info("Clicked country dropdown");

        scrollToElement("Canada").click();
        logger.info("Selected country: Canada");

        driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Bora");
        logger.info("Entered name: Bora");

        driver.hideKeyboard();
        logger.info("Keyboard hidden");

        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
        logger.info("Selected gender: Female");

        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
        logger.info("Clicked 'Let's Shop' button");

        boolean isDisplayed = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("com.androidsample.generalstore:id/toolbar_title"))).isDisplayed();

        Assert.assertTrue(isDisplayed, "Failed to navigate to the Products screen.");
        logger.info("Successfully navigated to Products screen");

        logger.info("[END] dropDownTest");
    }

    @Test
    public void toastMsgTest() {
        logger.info("[START] toastMsgTest");

        driver.findElement(By.id("android:id/text1")).click();
        logger.info("Clicked country dropdown");

        scrollToElement("Bahamas").click();
        logger.info("Selected country: Bahamas");

        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
        logger.info("Selected gender: Female");

        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
        logger.info("Clicked 'Let's Shop' button without entering name");

        logger.info("[VERIFY] Expect toast message: 'Please enter your name'");
        getToastMessage("Please enter your name");

        logger.info("[END] toastMsgTest");
    }
}
