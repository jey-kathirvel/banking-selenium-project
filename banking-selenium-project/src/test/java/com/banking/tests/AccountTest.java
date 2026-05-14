package com.banking.tests;

import com.banking.pages.DashboardPage;
import com.banking.pages.NewAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * AccountTest - Verifies bank account creation scenarios.
 *
 * Test Cases:
 *  TC_ACC_001 - Create a Savings account successfully
 *  TC_ACC_002 - Create a Current account successfully
 *  TC_ACC_003 - Empty customer ID shows error
 *  TC_ACC_004 - Invalid customer ID shows error
 *  TC_ACC_005 - Zero initial deposit shows error
 *  TC_ACC_006 - Non-numeric initial deposit shows error
 */
public class AccountTest extends BaseTest {

    // ──────────────────────────────────────────────────────────────────────────
    // TC_ACC_001 - Create Savings account
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          description = "TC_ACC_001 - Create a new Savings account with valid customer ID")
    public void testCreateSavingsAccount() {
        logStep("Login and navigate to New Account page");
        DashboardPage dashboard = loginAsAdmin();
        NewAccountPage newAccountPage = dashboard.goToNewAccount();

        // NOTE: Replace with a real customer ID from your test environment
        String customerId = System.getProperty("test.customer.id", "68195");
        logStep("Creating Savings account for Customer ID: " + customerId);

        newAccountPage.enterCustomerId(customerId)
                      .selectAccountType("Savings")
                      .enterInitialDeposit(config.getInitialDeposit())
                      .clickSubmit();

        logStep("Verifying account creation success");
        Assert.assertTrue(newAccountPage.isAccountCreatedSuccessfully(),
                "Savings account should be created successfully");

        logStep("Account ID: " + newAccountPage.getAccountId());
        Assert.assertFalse(newAccountPage.getAccountId().isEmpty(),
                "Account ID should not be empty after creation");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_ACC_002 - Create Current account
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          description = "TC_ACC_002 - Create a new Current account with valid customer ID")
    public void testCreateCurrentAccount() {
        logStep("Login and navigate to New Account page");
        DashboardPage dashboard = loginAsAdmin();
        NewAccountPage newAccountPage = dashboard.goToNewAccount();

        String customerId = System.getProperty("test.customer.id", "68195");
        logStep("Creating Current account for Customer ID: " + customerId);

        newAccountPage.enterCustomerId(customerId)
                      .selectAccountType("Current")
                      .enterInitialDeposit(config.getInitialDeposit())
                      .clickSubmit();

        logStep("Verifying Current account creation");
        Assert.assertTrue(newAccountPage.isAccountCreatedSuccessfully(),
                "Current account should be created successfully");
        Assert.assertEquals(newAccountPage.getAccountType(), "Current",
                "Account type should be 'Current'");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_ACC_003 - Empty customer ID
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          description = "TC_ACC_003 - Empty Customer ID field should prevent form submission")
    public void testEmptyCustomerId() {
        logStep("Navigate to New Account page");
        DashboardPage dashboard = loginAsAdmin();
        NewAccountPage newAccountPage = dashboard.goToNewAccount();

        logStep("Leaving customer ID blank and submitting");
        newAccountPage.enterCustomerId("")
                      .selectAccountType("Savings")
                      .enterInitialDeposit(config.getInitialDeposit())
                      .clickSubmit();

        logStep("Verifying that account was NOT created");
        Assert.assertFalse(newAccountPage.isAccountCreatedSuccessfully(),
                "Account should NOT be created with empty Customer ID");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_ACC_004 - Invalid customer ID
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 4,
          description = "TC_ACC_004 - Non-existent Customer ID should show an error alert")
    public void testInvalidCustomerId() {
        logStep("Navigate to New Account page");
        DashboardPage dashboard = loginAsAdmin();
        NewAccountPage newAccountPage = dashboard.goToNewAccount();

        logStep("Entering invalid customer ID: 9999999");
        newAccountPage.enterCustomerId("9999999")
                      .selectAccountType("Savings")
                      .enterInitialDeposit(config.getInitialDeposit())
                      .clickSubmit();

        logStep("Handling alert and verifying error");
        String alertText = newAccountPage.getAlertText();
        newAccountPage.acceptAlert();
        Assert.assertNotNull(alertText, "An alert should appear for invalid customer ID");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_ACC_005 - Zero initial deposit
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 5,
          description = "TC_ACC_005 - Zero initial deposit should show validation error")
    public void testZeroInitialDeposit() {
        logStep("Navigate to New Account page");
        DashboardPage dashboard = loginAsAdmin();
        NewAccountPage newAccountPage = dashboard.goToNewAccount();

        String customerId = System.getProperty("test.customer.id", "68195");
        logStep("Entering zero as initial deposit");
        newAccountPage.enterCustomerId(customerId)
                      .selectAccountType("Savings")
                      .enterInitialDeposit("0")
                      .clickSubmit();

        logStep("Verifying zero deposit is not accepted");
        Assert.assertFalse(newAccountPage.isAccountCreatedSuccessfully(),
                "Account should NOT be created with zero initial deposit");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_ACC_006 - Non-numeric initial deposit
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 6,
          description = "TC_ACC_006 - Non-numeric initial deposit should trigger validation error")
    public void testNonNumericInitialDeposit() {
        logStep("Navigate to New Account page");
        DashboardPage dashboard = loginAsAdmin();
        NewAccountPage newAccountPage = dashboard.goToNewAccount();

        String customerId = System.getProperty("test.customer.id", "68195");
        logStep("Entering letters as initial deposit");
        newAccountPage.enterCustomerId(customerId)
                      .selectAccountType("Savings")
                      .enterInitialDeposit("abc")
                      .clickSubmit();

        logStep("Verifying non-numeric deposit is not accepted");
        Assert.assertFalse(newAccountPage.isAccountCreatedSuccessfully(),
                "Account should NOT be created with non-numeric deposit");
    }
}
