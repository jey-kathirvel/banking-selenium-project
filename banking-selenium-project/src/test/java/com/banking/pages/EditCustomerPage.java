package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * EditCustomerPage - Page Object for editing existing customer details.
 */
public class EditCustomerPage extends BasePage {

    @FindBy(name = "cusid")
    private WebElement customerIdField;

    @FindBy(name = "AccSubmit")
    private WebElement submitButton;

    @FindBy(name = "addr")
    private WebElement addressField;

    @FindBy(name = "city")
    private WebElement cityField;

    @FindBy(name = "state")
    private WebElement stateField;

    @FindBy(name = "pinno")
    private WebElement pinField;

    @FindBy(name = "telephoneno")
    private WebElement mobileField;

    @FindBy(name = "emailid")
    private WebElement emailField;

    @FindBy(name = "sub")
    private WebElement updateButton;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successHeading;

    @FindBy(xpath = "//td[text()='Customer ID']/following-sibling::td")
    private WebElement customerIdValue;

    public EditCustomerPage enterCustomerId(String customerId) {
        type(customerIdField, customerId);
        return this;
    }

    public EditCustomerPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public EditCustomerPage updateAddress(String address) {
        type(addressField, address);
        return this;
    }

    public EditCustomerPage updateCity(String city) {
        type(cityField, city);
        return this;
    }

    public EditCustomerPage updateState(String state) {
        type(stateField, state);
        return this;
    }

    public EditCustomerPage updatePin(String pin) {
        type(pinField, pin);
        return this;
    }

    public EditCustomerPage updateMobile(String mobile) {
        type(mobileField, mobile);
        return this;
    }

    public EditCustomerPage updateEmail(String email) {
        type(emailField, email);
        return this;
    }

    public EditCustomerPage clickUpdate() {
        click(updateButton);
        return this;
    }

    public boolean isUpdateSuccessful() {
        return isDisplayed(successHeading) && getText(successHeading).contains("Customer details updated");
    }

    public String getCustomerIdValue() {
        return getText(customerIdValue);
    }
}
