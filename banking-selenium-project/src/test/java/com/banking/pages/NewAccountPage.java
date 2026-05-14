package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * NewAccountPage - Page Object for opening a new bank account.
 */
public class NewAccountPage extends BasePage {

    @FindBy(name = "cusid")
    private WebElement customerIdField;

    @FindBy(name = "selaccount")
    private WebElement accountTypeDropdown;

    @FindBy(name = "inideposit")
    private WebElement initialDepositField;

    @FindBy(name = "button2")
    private WebElement submitButton;

    @FindBy(name = "reset")
    private WebElement resetButton;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successHeading;

    @FindBy(xpath = "//td[text()='Account ID']/following-sibling::td")
    private WebElement accountIdValue;

    @FindBy(xpath = "//td[text()='Customer ID']/following-sibling::td")
    private WebElement customerIdValue;

    @FindBy(xpath = "//td[text()='Account Type']/following-sibling::td")
    private WebElement accountTypeValue;

    @FindBy(xpath = "//td[text()='Current Amount']/following-sibling::td")
    private WebElement currentAmountValue;

    public NewAccountPage enterCustomerId(String customerId) {
        type(customerIdField, customerId);
        return this;
    }

    public NewAccountPage selectAccountType(String type) {
        selectByVisibleText(accountTypeDropdown, type);
        return this;
    }

    public NewAccountPage enterInitialDeposit(String amount) {
        type(initialDepositField, amount);
        return this;
    }

    public NewAccountPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public boolean isAccountCreatedSuccessfully() {
        return isDisplayed(successHeading) && getText(successHeading).contains("Account Generated");
    }

    public String getAccountId()      { return getText(accountIdValue); }
    public String getCustomerId()     { return getText(customerIdValue); }
    public String getAccountType()    { return getText(accountTypeValue); }
    public String getCurrentAmount()  { return getText(currentAmountValue); }
}
