package com.banking.listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.banking.utils.ExtentReportManager;
import com.banking.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener - Hooks into TestNG lifecycle to log results and capture screenshots.
 */
public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        logger.info("========== TEST SUITE STARTED: {} ==========", context.getName());
        // Ensure report directory exists
        new java.io.File("reports/").mkdirs();
        new java.io.File("screenshots/").mkdirs();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        logger.info("----- Test Started: {} -----", testName);
        ExtentReportManager.createTest(testName, description);
        ExtentReportManager.getTest().log(Status.INFO, "Test started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.info("✅ PASSED: {}", testName);
        ExtentReportManager.getTest().log(Status.PASS, "Test PASSED: " + testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.error("❌ FAILED: {} - {}", testName, result.getThrowable().getMessage());

        ExtentReportManager.getTest().log(Status.FAIL,
                "Test FAILED: " + result.getThrowable().getMessage());

        // Capture screenshot on failure
        String screenshotPath = ScreenshotUtil.capture(testName);
        if (screenshotPath != null) {
            try {
                ExtentReportManager.getTest().fail("Screenshot on failure:",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception e) {
                logger.warn("Could not attach screenshot to report: {}", e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.warn("⚠️ SKIPPED: {}", testName);
        ExtentReportManager.getTest().log(Status.SKIP,
                "Test SKIPPED: " + (result.getThrowable() != null ? result.getThrowable().getMessage() : "No reason"));
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("========== TEST SUITE FINISHED: {} ==========", context.getName());
        logger.info("Passed: {} | Failed: {} | Skipped: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentReportManager.flushReports();
    }
}
