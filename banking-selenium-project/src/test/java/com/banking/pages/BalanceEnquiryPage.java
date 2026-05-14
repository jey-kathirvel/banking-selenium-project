package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * BalanceEnquiryPage - Page Object for checking account balance.
 */
public class BalanceEnquiryPage extends BasePage {

    @FindBy(name = "accountno")
    private WebElement accountNumberField;

    @FindBy(name = "AccSubmit")
    private WebElement submitButton;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement resultHeading;

    @FindBy(xpath = "//td[text()='Account No']/following-sibling::td")
    private WebElement accountNoValue;

    @FindBy(xpath = "//td[text()='Type']/following-sibling::td")
    private WebElement accountTypeValue;

    @FindBy(xpath = "//td[text()='Balance']/following-sibling::td")
    private WebElement balanceValue;

    @FindBy(id = "message2")
    private WebElement accountError;

    public BalanceEnquiryPage enterAccountNumber(String accountNo) {
        type(accountNumberField, accountNo);
        return this;
    }

    public BalanceEnquiryPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public boolean isBalanceDisplayed() {
        return isDisplayed(balanceValue);
    }

    public String getAccountNo()    { return getText(accountNoValue); }
    public String getAccountType()  { return getText(accountTypeValue); }
    public String getBalance()      { return getText(balanceValue); }
    public boolean isAccountErrorDisplayed() { return isDisplayed(accountError); }
}
