package com.banking.tests;

import com.aventstack.extentreports.Status;
import com.banking.pages.DashboardPage;
import com.banking.pages.LoginPage;
import com.banking.utils.ConfigReader;
import com.banking.utils.DriverManager;
import com.banking.utils.ExtentReportManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

/**
 * BaseTest - Parent class for all test classes.
 * Handles WebDriver lifecycle, login, and report setup.
 */
public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigReader.getInstance();

    @BeforeSuite(alwaysRun = true)
    public void initSuite() {
        logger.info("============================================================");
        logger.info("  Banking Automation Suite Starting");
        logger.info("  App URL  : {}", config.getBaseUrl());
        logger.info("  Browser  : {}", config.getBrowser());
        logger.info("============================================================");
        // Initialise the Extent report so the reporter is attached before any test runs
        ExtentReportManager.getExtentReports();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        logger.info("--- Setting up test: {} ---", method.getName());
        DriverManager.initDriver(config.getBrowser());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("--- Tearing down driver ---");
        DriverManager.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        ExtentReportManager.flushReports();
        logger.info("============================================================");
        logger.info("  Banking Automation Suite Completed");
        logger.info("============================================================");
    }

    /**
     * Helper: perform login and return DashboardPage.
     */
    protected DashboardPage loginAsAdmin() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();
        DashboardPage dashboard = loginPage.loginWith(
                config.getAdminUsername(),
                config.getAdminPassword()
        );
        logger.info("Logged in as admin: {}", config.getAdminUsername());
        ExtentReportManager.getTest().log(Status.INFO,
                "Logged in as: " + config.getAdminUsername());
        return dashboard;
    }

    /**
     * Helper: log a step to the Extent report.
     */
    protected void logStep(String message) {
        logger.info(message);
        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().log(Status.INFO, message);
        }
    }
}
