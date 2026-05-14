package com.banking.tests;

import com.banking.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TransactionTest - Covers Deposit, Withdrawal, Fund Transfer, and Balance Enquiry.
 *
 * Test Cases:
 *  TC_TXN_001 - Deposit valid amount into account
 *  TC_TXN_002 - Deposit with empty account number shows error
 *  TC_TXN_003 - Deposit with non-numeric amount shows error
 *  TC_TXN_004 - Withdraw valid amount from account
 *  TC_TXN_005 - Withdrawal with insufficient funds shows error
 *  TC_TXN_006 - Fund transfer between two accounts
 *  TC_TXN_007 - Balance enquiry for a valid account
 *  TC_TXN_008 - Balance enquiry for invalid account shows error
 */
public class TransactionTest extends BaseTest {

    // NOTE: Replace these with real account IDs from your test environment
    private static final String TEST_ACCOUNT_1 = System.getProperty("test.account.id1", "138735");
    private static final String TEST_ACCOUNT_2 = System.getProperty("test.account.id2", "138736");

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_001 - Valid deposit
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          description = "TC_TXN_001 - Deposit a valid amount into an existing account")
    public void testDepositSuccess() {
        logStep("Login and navigate to Deposit page");
        DashboardPage dashboard = loginAsAdmin();
        DepositPage depositPage = dashboard.goToDeposit();

        logStep("Depositing " + config.getDepositAmount() + " into account: " + TEST_ACCOUNT_1);
        depositPage.enterAccountNumber(TEST_ACCOUNT_1)
                   .enterAmount(config.getDepositAmount())
                   .enterDescription("Automation deposit test")
                   .clickSubmit();

        logStep("Verifying deposit transaction success");
        Assert.assertTrue(depositPage.isDepositSuccessful(),
                "Deposit transaction should succeed");

        String balance = depositPage.getCurrentBalance();
        logStep("Current balance after deposit: " + balance);
        Assert.assertFalse(balance.isEmpty(), "Balance should be shown after deposit");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_002 - Deposit with empty account number
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          description = "TC_TXN_002 - Empty account number should show validation error")
    public void testDepositEmptyAccountNumber() {
        logStep("Navigate to Deposit page");
        DashboardPage dashboard = loginAsAdmin();
        DepositPage depositPage = dashboard.goToDeposit();

        logStep("Leaving account number blank");
        depositPage.enterAccountNumber("")
                   .enterAmount(config.getDepositAmount())
                   .clickSubmit();

        logStep("Verifying validation error for empty account");
        Assert.assertFalse(depositPage.isDepositSuccessful(),
                "Deposit should fail with empty account number");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_003 - Deposit with non-numeric amount
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          description = "TC_TXN_003 - Non-numeric deposit amount should show validation error")
    public void testDepositNonNumericAmount() {
        logStep("Navigate to Deposit page");
        DashboardPage dashboard = loginAsAdmin();
        DepositPage depositPage = dashboard.goToDeposit();

        logStep("Entering letters as deposit amount");
        depositPage.enterAccountNumber(TEST_ACCOUNT_1)
                   .enterAmount("abc")
                   .clickSubmit();

        logStep("Verifying amount error");
        Assert.assertTrue(depositPage.isAmountErrorDisplayed(),
                "Error message should appear for non-numeric deposit amount");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_004 - Valid withdrawal
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 4,
          description = "TC_TXN_004 - Withdraw a valid amount from an account with sufficient balance")
    public void testWithdrawalSuccess() {
        logStep("Login and navigate to Withdrawal page");
        DashboardPage dashboard = loginAsAdmin();
        WithdrawalPage withdrawalPage = dashboard.goToWithdrawal();

        logStep("Withdrawing " + config.getWithdrawalAmount() + " from account: " + TEST_ACCOUNT_1);
        withdrawalPage.enterAccountNumber(TEST_ACCOUNT_1)
                      .enterAmount(config.getWithdrawalAmount())
                      .enterDescription("Automation withdrawal test")
                      .clickSubmit();

        logStep("Verifying withdrawal transaction success");
        Assert.assertTrue(withdrawalPage.isWithdrawalSuccessful(),
                "Withdrawal transaction should succeed");

        String balance = withdrawalPage.getCurrentBalance();
        logStep("Current balance after withdrawal: " + balance);
        Assert.assertFalse(balance.isEmpty(), "Balance should be shown after withdrawal");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_005 - Withdrawal exceeding balance
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 5,
          description = "TC_TXN_005 - Withdrawing more than available balance should show error")
    public void testWithdrawalInsufficientFunds() {
        logStep("Navigate to Withdrawal page");
        DashboardPage dashboard = loginAsAdmin();
        WithdrawalPage withdrawalPage = dashboard.goToWithdrawal();

        logStep("Attempting to withdraw an excessively large amount");
        withdrawalPage.enterAccountNumber(TEST_ACCOUNT_1)
                      .enterAmount("9999999999")
                      .enterDescription("Overdraft attempt")
                      .clickSubmit();

        logStep("Verifying insufficient funds error");
        Assert.assertFalse(withdrawalPage.isWithdrawalSuccessful(),
                "Withdrawal should fail when amount exceeds balance");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_006 - Fund Transfer
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 6,
          description = "TC_TXN_006 - Transfer funds between two valid accounts")
    public void testFundTransferSuccess() {
        logStep("Login and navigate to Fund Transfer page");
        DashboardPage dashboard = loginAsAdmin();
        FundTransferPage fundTransferPage = dashboard.goToFundTransfer();

        logStep("Transferring " + config.getTransferAmount()
                + " from " + TEST_ACCOUNT_1 + " to " + TEST_ACCOUNT_2);
        fundTransferPage.enterFromAccount(TEST_ACCOUNT_1)
                        .enterToAccount(TEST_ACCOUNT_2)
                        .enterAmount(config.getTransferAmount())
                        .enterDescription("Automation fund transfer test")
                        .clickSubmit();

        logStep("Verifying fund transfer success");
        Assert.assertTrue(fundTransferPage.isTransferSuccessful(),
                "Fund transfer should succeed between valid accounts");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_007 - Balance enquiry valid account
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 7,
          description = "TC_TXN_007 - Balance enquiry should display current balance for valid account")
    public void testBalanceEnquirySuccess() {
        logStep("Login and navigate to Balance Enquiry page");
        DashboardPage dashboard = loginAsAdmin();
        BalanceEnquiryPage balancePage = dashboard.goToBalanceEnquiry();

        logStep("Checking balance for account: " + TEST_ACCOUNT_1);
        balancePage.enterAccountNumber(TEST_ACCOUNT_1).clickSubmit();

        logStep("Verifying balance is displayed");
        Assert.assertTrue(balancePage.isBalanceDisplayed(),
                "Balance should be displayed for valid account");

        String balance = balancePage.getBalance();
        logStep("Balance for account " + TEST_ACCOUNT_1 + ": " + balance);
        Assert.assertFalse(balance.isEmpty(), "Balance value should not be empty");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_TXN_008 - Balance enquiry invalid account
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 8,
          description = "TC_TXN_008 - Balance enquiry with invalid account should show error")
    public void testBalanceEnquiryInvalidAccount() {
        logStep("Navigate to Balance Enquiry page");
        DashboardPage dashboard = loginAsAdmin();
        BalanceEnquiryPage balancePage = dashboard.goToBalanceEnquiry();

        logStep("Entering invalid account number: 9999999");
        balancePage.enterAccountNumber("9999999").clickSubmit();

        logStep("Handling error response");
        Assert.assertFalse(balancePage.isBalanceDisplayed(),
                "Balance should NOT be shown for invalid account");
    }
}
