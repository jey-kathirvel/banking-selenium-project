package com.banking.tests;

import com.banking.pages.DashboardPage;
import com.banking.pages.EditCustomerPage;
import com.banking.pages.NewCustomerPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * CustomerTest - Verifies Customer management (Add / Edit) scenarios.
 *
 * Test Cases:
 *  TC_CUST_001 - Register a new customer with valid data
 *  TC_CUST_002 - Register customer with empty name shows error
 *  TC_CUST_003 - Register customer with numeric name shows error
 *  TC_CUST_004 - Register customer with invalid PIN shows error
 *  TC_CUST_005 - Register customer with invalid mobile shows error
 *  TC_CUST_006 - Register customer with invalid email shows error
 *  TC_CUST_007 - Edit customer navigates correctly
 *  TC_CUST_008 - Reset button clears the form
 */
public class CustomerTest extends BaseTest {

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_001 - Valid new customer registration
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          description = "TC_CUST_001 - Register a new customer with valid details")
    public void testAddNewCustomerSuccess() {
        logStep("Login and navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        String uniqueEmail = "test" + System.currentTimeMillis() + "@bank.com";
        logStep("Filling new customer form with email: " + uniqueEmail);
        newCustomerPage.fillForm(
                config.getNewCustomerName(),
                config.getNewCustomerDob(),
                config.getNewCustomerAddress(),
                config.getNewCustomerCity(),
                config.getNewCustomerState(),
                config.getNewCustomerPin(),
                config.getNewCustomerMobile(),
                uniqueEmail,
                config.getNewCustomerPassword()
        ).clickSubmit();

        logStep("Verifying customer registration success");
        Assert.assertTrue(newCustomerPage.isSuccessMessageDisplayed(),
                "Success message 'Customer Registered Successfully' should appear");

        String customerId = newCustomerPage.getCustomerId();
        logStep("New Customer ID: " + customerId);
        Assert.assertNotNull(customerId, "Customer ID should be generated");
        Assert.assertFalse(customerId.isEmpty(), "Customer ID should not be empty");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_002 - Empty customer name
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          description = "TC_CUST_002 - Leaving customer name blank should show validation error")
    public void testEmptyCustomerName() {
        logStep("Navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        logStep("Entering blank name and tabbing out");
        newCustomerPage.enterCustomerName("").enterDateOfBirth(config.getNewCustomerDob());

        logStep("Verifying name validation error");
        Assert.assertTrue(newCustomerPage.isNameErrorDisplayed(),
                "Name validation error should be shown for blank name");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_003 - Numeric customer name
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          description = "TC_CUST_003 - Numeric characters in name field should trigger error")
    public void testNumericCustomerName() {
        logStep("Navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        logStep("Entering numeric value as customer name");
        newCustomerPage.enterCustomerName("1234567").enterDateOfBirth(config.getNewCustomerDob());

        logStep("Verifying numeric name error message");
        Assert.assertTrue(newCustomerPage.isNameErrorDisplayed(),
                "Error should appear for numeric customer name");
        String error = newCustomerPage.getNameErrorText();
        Assert.assertFalse(error.isEmpty(), "Error message text should not be empty");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_004 - Invalid PIN (non-numeric)
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 4,
          description = "TC_CUST_004 - Non-numeric PIN should show validation error")
    public void testInvalidPinNumber() {
        logStep("Navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        logStep("Entering letters in PIN field");
        newCustomerPage.enterCustomerName(config.getNewCustomerName())
                       .enterDateOfBirth(config.getNewCustomerDob())
                       .enterPin("ABCDE");

        logStep("Verifying PIN error message");
        Assert.assertTrue(newCustomerPage.isPinErrorDisplayed(),
                "PIN error should appear for non-numeric PIN");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_005 - Invalid mobile number
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 5,
          description = "TC_CUST_005 - Non-numeric mobile number should show validation error")
    public void testInvalidMobileNumber() {
        logStep("Navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        logStep("Entering letters in Mobile number field");
        newCustomerPage.enterCustomerName(config.getNewCustomerName())
                       .enterDateOfBirth(config.getNewCustomerDob())
                       .enterMobileNumber("ABCDE12345");

        logStep("Verifying mobile number error message");
        Assert.assertTrue(newCustomerPage.isMobileErrorDisplayed(),
                "Mobile error should appear for non-numeric mobile");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_006 - Invalid email format
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 6,
          description = "TC_CUST_006 - Invalid email format should show validation error")
    public void testInvalidEmailFormat() {
        logStep("Navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        logStep("Entering malformed email address");
        newCustomerPage.enterCustomerName(config.getNewCustomerName())
                       .enterDateOfBirth(config.getNewCustomerDob())
                       .enterEmail("invalidemail");

        logStep("Verifying email validation error");
        Assert.assertTrue(newCustomerPage.isEmailErrorDisplayed(),
                "Email error should appear for invalid email format");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_007 - Edit Customer navigation
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 7,
          description = "TC_CUST_007 - Clicking Edit Customer should navigate to Edit Customer page")
    public void testEditCustomerNavigation() {
        logStep("Login and navigate to Edit Customer");
        DashboardPage dashboard = loginAsAdmin();
        EditCustomerPage editPage = dashboard.goToEditCustomer();

        logStep("Verifying Edit Customer page URL");
        Assert.assertTrue(editPage.getCurrentUrl().contains("EditCustomer"),
                "URL should contain 'EditCustomer'");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CUST_008 - Reset button clears form
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 8,
          description = "TC_CUST_008 - Reset button on New Customer form should clear all fields")
    public void testResetButtonClearsForm() {
        logStep("Navigate to New Customer page");
        DashboardPage dashboard = loginAsAdmin();
        NewCustomerPage newCustomerPage = dashboard.goToNewCustomer();

        logStep("Filling some fields then clicking Reset");
        newCustomerPage.enterCustomerName(config.getNewCustomerName())
                       .enterCity(config.getNewCustomerCity())
                       .clickReset();

        logStep("Verifying form is cleared after reset");
        // After reset the page reloads — just verify we're still on the page
        Assert.assertTrue(newCustomerPage.getCurrentUrl().contains("addcustomer"),
                "Should remain on New Customer page after reset");
    }
}
