package com.banking.tests;

import com.banking.pages.DashboardPage;
import com.banking.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginTest - Verifies authentication scenarios for Guru99 Bank.
 *
 * Test Cases:
 *  TC_LGN_001 - Valid login redirects to dashboard
 *  TC_LGN_002 - Invalid username shows error
 *  TC_LGN_003 - Invalid password shows error
 *  TC_LGN_004 - Empty username shows error
 *  TC_LGN_005 - Empty password shows error
 *  TC_LGN_006 - Login page title is correct
 *  TC_LGN_007 - Successful logout returns to login page
 */
public class LoginTest extends BaseTest {

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_001 - Valid login
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          description = "TC_LGN_001 - Valid credentials should redirect to the Manager Dashboard")
    public void testValidLogin() {
        logStep("Opening Guru99 Bank login page");
        LoginPage loginPage = new LoginPage().open();

        logStep("Entering valid credentials: " + config.getAdminUsername());
        DashboardPage dashboard = loginPage.loginWith(
                config.getAdminUsername(), config.getAdminPassword());

        logStep("Verifying dashboard is displayed after login");
        Assert.assertTrue(dashboard.isDashboardDisplayed(),
                "Dashboard should be visible after valid login");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_002 - Invalid username
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          description = "TC_LGN_002 - Invalid username should show an error message")
    public void testInvalidUsername() {
        logStep("Opening login page with invalid username");
        LoginPage loginPage = new LoginPage().open();
        loginPage.enterUsername("INVALID_USER")
                 .enterPassword(config.getAdminPassword())
                 .clickLoginExpectingFailure();

        logStep("Verifying error is displayed for invalid username");
        // Guru99 shows an alert for wrong credentials
        String alertText = loginPage.getAlertText();
        loginPage.acceptAlert();
        Assert.assertTrue(alertText.toLowerCase().contains("invalid") ||
                          alertText.toLowerCase().contains("user") ||
                          alertText.toLowerCase().contains("password"),
                "Alert should mention invalid credentials. Actual: " + alertText);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_003 - Invalid password
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          description = "TC_LGN_003 - Invalid password should show an error alert")
    public void testInvalidPassword() {
        logStep("Opening login page with invalid password");
        LoginPage loginPage = new LoginPage().open();
        loginPage.enterUsername(config.getAdminUsername())
                 .enterPassword("WrongPass@999")
                 .clickLoginExpectingFailure();

        logStep("Verifying error alert for wrong password");
        String alertText = loginPage.getAlertText();
        loginPage.acceptAlert();
        Assert.assertNotNull(alertText, "An alert should appear for invalid password");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_004 - Empty username
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 4,
          description = "TC_LGN_004 - Submitting with empty username should trigger validation")
    public void testEmptyUsername() {
        logStep("Attempting login with empty username");
        LoginPage loginPage = new LoginPage().open();
        loginPage.enterUsername("")
                 .enterPassword(config.getAdminPassword())
                 .clickLoginExpectingFailure();

        logStep("Verifying browser/app validation prevents submission");
        // Guru99 shows alert or validation for empty fields
        boolean stayedOnLogin = loginPage.isLoginPageDisplayed();
        Assert.assertTrue(stayedOnLogin, "Should remain on login page when username is empty");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_005 - Empty password
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 5,
          description = "TC_LGN_005 - Submitting with empty password should trigger validation")
    public void testEmptyPassword() {
        logStep("Attempting login with empty password");
        LoginPage loginPage = new LoginPage().open();
        loginPage.enterUsername(config.getAdminUsername())
                 .enterPassword("")
                 .clickLoginExpectingFailure();

        logStep("Verifying page remains on login when password is empty");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Should remain on login page when password is empty");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_006 - Page title
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 6,
          description = "TC_LGN_006 - Login page title should be 'Guru99 Bank'")
    public void testLoginPageTitle() {
        logStep("Opening login page and verifying title");
        LoginPage loginPage = new LoginPage().open();
        String title = loginPage.getPageTitle();
        logStep("Page title: " + title);
        Assert.assertTrue(title.contains("Guru99"),
                "Page title should contain 'Guru99'. Actual: " + title);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_LGN_007 - Logout
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 7,
          description = "TC_LGN_007 - Clicking logout should return user to the login page")
    public void testLogout() {
        logStep("Logging in as admin");
        DashboardPage dashboard = loginAsAdmin();

        logStep("Clicking Logout");
        LoginPage loginPage = dashboard.logout();

        logStep("Verifying login page is displayed after logout");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed after logout");
    }
}
