package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * NewCustomerPage - Page Object for the Add New Customer form.
 */
public class NewCustomerPage extends BasePage {

    // ──── Form Fields ─────────────────────────────────────────────────────────
    @FindBy(name = "name")
    private WebElement customerNameField;

    @FindBy(xpath = "//input[@name='dob']")
    private WebElement dateOfBirthField;

    @FindBy(name = "addr")
    private WebElement addressField;

    @FindBy(name = "city")
    private WebElement cityField;

    @FindBy(name = "state")
    private WebElement stateField;

    @FindBy(name = "pinno")
    private WebElement pinField;

    @FindBy(name = "telephoneno")
    private WebElement mobileNumberField;

    @FindBy(name = "emailid")
    private WebElement emailField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(name = "sub")
    private WebElement submitButton;

    @FindBy(name = "res")
    private WebElement resetButton;

    // ──── Result Elements ─────────────────────────────────────────────────────
    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successHeading;

    @FindBy(xpath = "//td[text()='Customer ID']/following-sibling::td")
    private WebElement customerIdValue;

    @FindBy(xpath = "//td[text()='Customer Name']/following-sibling::td")
    private WebElement customerNameValue;

    // ──── Validation Error Elements ───────────────────────────────────────────
    @FindBy(id = "message")
    private WebElement nameError;

    @FindBy(id = "message24")
    private WebElement dobError;

    @FindBy(id = "message3")
    private WebElement addressError;

    @FindBy(id = "message4")
    private WebElement cityError;

    @FindBy(id = "message5")
    private WebElement pinError;

    @FindBy(id = "message6")
    private WebElement mobileError;

    @FindBy(id = "message7")
    private WebElement emailError;

    @FindBy(id = "message18")
    private WebElement passwordError;

    // ──── Actions ─────────────────────────────────────────────────────────────

    public NewCustomerPage enterCustomerName(String name) {
        type(customerNameField, name);
        return this;
    }

    public NewCustomerPage enterDateOfBirth(String dob) {
        type(dateOfBirthField, dob);
        return this;
    }

    public NewCustomerPage enterAddress(String address) {
        type(addressField, address);
        return this;
    }

    public NewCustomerPage enterCity(String city) {
        type(cityField, city);
        return this;
    }

    public NewCustomerPage enterState(String state) {
        type(stateField, state);
        return this;
    }

    public NewCustomerPage enterPin(String pin) {
        type(pinField, pin);
        return this;
    }

    public NewCustomerPage enterMobileNumber(String mobile) {
        type(mobileNumberField, mobile);
        return this;
    }

    public NewCustomerPage enterEmail(String email) {
        type(emailField, email);
        return this;
    }

    public NewCustomerPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    public NewCustomerPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public NewCustomerPage clickReset() {
        click(resetButton);
        return this;
    }

    /**
     * Fills the entire new customer form with provided data.
     */
    public NewCustomerPage fillForm(String name, String dob, String address, String city,
                                     String state, String pin, String mobile,
                                     String email, String password) {
        enterCustomerName(name);
        enterDateOfBirth(dob);
        enterAddress(address);
        enterCity(city);
        enterState(state);
        enterPin(pin);
        enterMobileNumber(mobile);
        enterEmail(email);
        enterPassword(password);
        return this;
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successHeading) && getText(successHeading).contains("Customer Registered");
    }

    public String getCustomerId() {
        return getText(customerIdValue);
    }

    public String getRegisteredCustomerName() {
        return getText(customerNameValue);
    }

    public boolean isNameErrorDisplayed()     { return isDisplayed(nameError); }
    public boolean isDobErrorDisplayed()      { return isDisplayed(dobError); }
    public boolean isCityErrorDisplayed()     { return isDisplayed(cityError); }
    public boolean isPinErrorDisplayed()      { return isDisplayed(pinError); }
    public boolean isMobileErrorDisplayed()   { return isDisplayed(mobileError); }
    public boolean isEmailErrorDisplayed()    { return isDisplayed(emailError); }
    public boolean isPasswordErrorDisplayed() { return isDisplayed(passwordError); }

    public String getNameErrorText()     { return getText(nameError); }
    public String getPinErrorText()      { return getText(pinError); }
    public String getMobileErrorText()   { return getText(mobileError); }
    public String getEmailErrorText()    { return getText(emailError); }
}
