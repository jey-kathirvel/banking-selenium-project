package com.banking.pages;

import com.banking.utils.DriverManager;
import com.banking.utils.WaitUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/**
 * BasePage - Parent class for all Page Objects.
 * Contains reusable low-level Selenium actions.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    private static final Logger logger = LogManager.getLogger(BasePage.class);

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        WaitUtil.waitForClickability(driver, element);
        element.click();
        logger.debug("Clicked on element: {}", element);
    }

    protected void type(WebElement element, String text) {
        WaitUtil.waitForVisibility(driver, element);
        element.clear();
        element.sendKeys(text);
        logger.debug("Typed '{}' into element", text);
    }

    protected String getText(WebElement element) {
        WaitUtil.waitForVisibility(driver, element);
        return element.getText().trim();
    }

    protected void selectByVisibleText(WebElement element, String text) {
        WaitUtil.waitForVisibility(driver, element);
        new Select(element).selectByVisibleText(text);
        logger.debug("Selected '{}' from dropdown", text);
    }

    protected void selectByValue(WebElement element, String value) {
        WaitUtil.waitForVisibility(driver, element);
        new Select(element).selectByValue(value);
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected void acceptAlert() {
        if (WaitUtil.waitForAlert(driver)) {
            String alertText = driver.switchTo().alert().getText();
            logger.debug("Accepting alert: {}", alertText);
            driver.switchTo().alert().accept();
        }
    }

    protected String getAlertText() {
        WaitUtil.waitForAlert(driver);
        return driver.switchTo().alert().getText();
    }

    protected void dismissAlert() {
        if (WaitUtil.waitForAlert(driver)) {
            driver.switchTo().alert().dismiss();
        }
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void navigateTo(String url) {
        driver.get(url);
        logger.info("Navigated to: {}", url);
    }
}
