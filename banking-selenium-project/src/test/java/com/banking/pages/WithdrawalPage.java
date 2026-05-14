package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * WithdrawalPage - Page Object for withdrawing funds from an account.
 */
public class WithdrawalPage extends BasePage {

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

    @FindBy(xpath = "//td[text()='Amount Debited']/following-sibling::td")
    private WebElement amountDebitedValue;

    @FindBy(xpath = "//td[text()='Current Balance']/following-sibling::td")
    private WebElement currentBalanceValue;

    @FindBy(id = "message2")
    private WebElement accountError;

    @FindBy(id = "message1")
    private WebElement amountError;

    public WithdrawalPage enterAccountNumber(String accountNo) {
        type(accountNumberField, accountNo);
        return this;
    }

    public WithdrawalPage enterAmount(String amount) {
        type(amountField, amount);
        return this;
    }

    public WithdrawalPage enterDescription(String description) {
        type(descriptionField, description);
        return this;
    }

    public WithdrawalPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public WithdrawalPage clickReset() {
        click(resetButton);
        return this;
    }

    public boolean isWithdrawalSuccessful() {
        return isDisplayed(successHeading) && getText(successHeading).contains("Transaction details of Withdrawal");
    }

    public String getAccountNo()        { return getText(accountNoValue); }
    public String getAmountDebited()    { return getText(amountDebitedValue); }
    public String getCurrentBalance()   { return getText(currentBalanceValue); }
    public boolean isAccountErrorDisplayed() { return isDisplayed(accountError); }
    public boolean isAmountErrorDisplayed()  { return isDisplayed(amountError); }
}
