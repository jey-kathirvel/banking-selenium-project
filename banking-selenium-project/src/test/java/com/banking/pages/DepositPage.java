package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * DepositPage - Page Object for depositing funds into an account.
 */
public class DepositPage extends BasePage {

    @FindBy(name = "accountno")
    private WebElement accountNumberField;

    @FindBy(name = "ammount")
    private WebElement amountField;

    @FindBy(name = "desc")
    private WebElement descriptionField;

    @FindBy(name = "AccSubmit")
    private WebElement submitButton;

    @FindBy(name = "res")
    private WebElement resetButton;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successHeading;

    @FindBy(xpath = "//td[text()='Account No']/following-sibling::td")
    private WebElement accountNoValue;

    @FindBy(xpath = "//td[text()='Amount Credited']/following-sibling::td")
    private WebElement amountCreditedValue;

    @FindBy(xpath = "//td[text()='Current Balance']/following-sibling::td")
    private WebElement currentBalanceValue;

    @FindBy(id = "message2")
    private WebElement accountError;

    @FindBy(id = "message1")
    private WebElement amountError;

    public DepositPage enterAccountNumber(String accountNo) {
        type(accountNumberField, accountNo);
        return this;
    }

    public DepositPage enterAmount(String amount) {
        type(amountField, amount);
        return this;
    }

    public DepositPage enterDescription(String description) {
        type(descriptionField, description);
        return this;
    }

    public DepositPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public DepositPage clickReset() {
        click(resetButton);
        return this;
    }

    public boolean isDepositSuccessful() {
        return isDisplayed(successHeading) && getText(successHeading).contains("Transaction details of Deposit");
    }

    public String getAccountNo()        { return getText(accountNoValue); }
    public String getAmountCredited()   { return getText(amountCreditedValue); }
    public String getCurrentBalance()   { return getText(currentBalanceValue); }
    public String getAccountError()     { return getText(accountError); }
    public String getAmountError()      { return getText(amountError); }
    public boolean isAccountErrorDisplayed() { return isDisplayed(accountError); }
    public boolean isAmountErrorDisplayed()  { return isDisplayed(amountError); }
}
