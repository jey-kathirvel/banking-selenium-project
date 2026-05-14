package com.banking.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtil - Centralized explicit wait utilities.
 */
public class WaitUtil {

    private static final Logger logger = LogManager.getLogger(WaitUtil.class);
    private static final int DEFAULT_TIMEOUT = ConfigReader.getInstance().getExplicitWait();

    private WaitUtil() {}

    private static WebDriverWait getWait(WebDriver driver, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public static WebElement waitForVisibility(WebDriver driver, WebElement element) {
        logger.debug("Waiting for element visibility...");
        return getWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        logger.debug("Waiting for locator visibility: {}", locator);
        return getWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickability(WebDriver driver, WebElement element) {
        logger.debug("Waiting for element to be clickable...");
        return getWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static boolean waitForAlert(WebDriver driver) {
        try {
            getWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (Exception e) {
            logger.warn("Alert not present within timeout.");
            return false;
        }
    }

    public static boolean waitForUrlContains(WebDriver driver, String urlFragment) {
        return getWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.urlContains(urlFragment));
    }

    public static boolean waitForTextPresent(WebDriver driver, WebElement element, String text) {
        return getWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public static void hardWait(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
