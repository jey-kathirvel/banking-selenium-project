package com.banking.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * DashboardPage - Page Object for the Guru99 Bank Manager Dashboard.
 * Contains navigation links to all major banking features.
 */
public class DashboardPage extends BasePage {

    // ──── Web Elements ────────────────────────────────────────────────────────
    @FindBy(xpath = "//marquee[@class='heading3']")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//a[text()='New Customer']")
    private WebElement newCustomerLink;

    @FindBy(xpath = "//a[text()='Edit Customer']")
    private WebElement editCustomerLink;

    @FindBy(xpath = "//a[text()='Delete Customer']")
    private WebElement deleteCustomerLink;

    @FindBy(xpath = "//a[text()='New Account']")
    private WebElement newAccountLink;

    @FindBy(xpath = "//a[text()='Edit Account']")
    private WebElement editAccountLink;

    @FindBy(xpath = "//a[text()='Delete Account']")
    private WebElement deleteAccountLink;

    @FindBy(xpath = "//a[text()='Deposit']")
    private WebElement depositLink;

    @FindBy(xpath = "//a[text()='Withdrawal']")
    private WebElement withdrawalLink;

    @FindBy(xpath = "//a[text()='Fund Transfer']")
    private WebElement fundTransferLink;

    @FindBy(xpath = "//a[text()='Balance Enquiry']")
    private WebElement balanceEnquiryLink;

    @FindBy(xpath = "//a[text()='Mini Statement']")
    private WebElement miniStatementLink;

    @FindBy(xpath = "//a[text()='Customised Statement']")
    private WebElement customisedStatementLink;

    @FindBy(xpath = "//a[text()='Log out']")
    private WebElement logoutLink;

    @FindBy(xpath = "//td[@class='heading3']")
    private WebElement managerIdText;

    // ──── Actions ─────────────────────────────────────────────────────────────

    public boolean isDashboardDisplayed() {
        return isDisplayed(welcomeMessage) || isDisplayed(newCustomerLink);
    }

    public String getWelcomeMessage() {
        return getText(welcomeMessage);
    }

    public String getManagerId() {
        return getText(managerIdText);
    }

    public NewCustomerPage goToNewCustomer() {
        click(newCustomerLink);
        return new NewCustomerPage();
    }

    public EditCustomerPage goToEditCustomer() {
        click(editCustomerLink);
        return new EditCustomerPage();
    }

    public NewAccountPage goToNewAccount() {
        click(newAccountLink);
        return new NewAccountPage();
    }

    public DepositPage goToDeposit() {
        click(depositLink);
        return new DepositPage();
    }

    public WithdrawalPage goToWithdrawal() {
        click(withdrawalLink);
        return new WithdrawalPage();
    }

    public FundTransferPage goToFundTransfer() {
        click(fundTransferLink);
        return new FundTransferPage();
    }

    public BalanceEnquiryPage goToBalanceEnquiry() {
        click(balanceEnquiryLink);
        return new BalanceEnquiryPage();
    }

    public LoginPage logout() {
        click(logoutLink);
        acceptAlert();
        return new LoginPage();
    }

    public boolean isNewCustomerLinkVisible() { return isDisplayed(newCustomerLink); }
    public boolean isDepositLinkVisible()     { return isDisplayed(depositLink); }
    public boolean isWithdrawalLinkVisible()  { return isDisplayed(withdrawalLink); }
    public boolean isFundTransferLinkVisible(){ return isDisplayed(fundTransferLink); }
}
