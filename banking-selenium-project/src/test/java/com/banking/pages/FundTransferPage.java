package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * FundTransferPage - Page Object for transferring funds between accounts.
 */
public class FundTransferPage extends BasePage {

    @FindBy(name = "payersaccount")
    private WebElement fromAccountField;

    @FindBy(name = "payeeaccount")
    private WebElement toAccountField;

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

    @FindBy(xpath = "//td[text()='From Account Number']/following-sibling::td")
    private WebElement fromAccountValue;

    @FindBy(xpath = "//td[text()='To Account Number']/following-sibling::td")
    private WebElement toAccountValue;

    @FindBy(xpath = "//td[text()='Amount']/following-sibling::td")
    private WebElement amountTransferredValue;

    public FundTransferPage enterFromAccount(String accountNo) {
        type(fromAccountField, accountNo);
        return this;
    }

    public FundTransferPage enterToAccount(String accountNo) {
        type(toAccountField, accountNo);
        return this;
    }

    public FundTransferPage enterAmount(String amount) {
        type(amountField, amount);
        return this;
    }

    public FundTransferPage enterDescription(String description) {
        type(descriptionField, description);
        return this;
    }

    public FundTransferPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public boolean isTransferSuccessful() {
        return isDisplayed(successHeading) && getText(successHeading).contains("Fund Transfer Details");
    }

    public String getFromAccount()          { return getText(fromAccountValue); }
    public String getToAccount()            { return getText(toAccountValue); }
    public String getAmountTransferred()    { return getText(amountTransferredValue); }
}
