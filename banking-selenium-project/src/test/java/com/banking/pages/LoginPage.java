package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage - Page Object for the Guru99 Bank Login page.
 * URL: https://demo.guru99.com/V4/
 */
public class LoginPage extends BasePage {

    // ──── Page URL ────────────────────────────────────────────────────────────
    private static final String PAGE_URL = "https://demo.guru99.com/V4/";

    // ──── Web Elements ────────────────────────────────────────────────────────
    @FindBy(name = "uid")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(name = "btnLogin")
    private WebElement loginButton;

    @FindBy(xpath = "//p[@class='barone']")
    private WebElement pageHeading;

    @FindBy(xpath = "//td[@class='heading3']")
    private WebElement errorMessage;

    // ──── Actions ─────────────────────────────────────────────────────────────

    public LoginPage open() {
        navigateTo(PAGE_URL);
        return this;
    }

    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    public DashboardPage clickLogin() {
        click(loginButton);
        return new DashboardPage();
    }

    public LoginPage clickLoginExpectingFailure() {
        click(loginButton);
        return this;
    }

    public DashboardPage loginWith(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(usernameField) && isDisplayed(passwordField);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getHeading() {
        return getText(pageHeading);
    }
}
