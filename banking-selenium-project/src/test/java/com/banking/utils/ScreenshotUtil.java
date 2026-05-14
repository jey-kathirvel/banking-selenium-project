package com.banking.utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil - Captures screenshots and returns file path for reporting.
 */
public class ScreenshotUtil {

    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    private ScreenshotUtil() {}

    /**
     * Captures a screenshot and saves it to the screenshots directory.
     * @param testName  Name used for the screenshot filename
     * @return Absolute path of the saved screenshot, or null on failure
     */
    public static String capture(String testName) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) {
            logger.warn("Driver is null — cannot capture screenshot for: {}", testName);
            return null;
        }

        try {
            File screenshotDir = new File(config.getScreenshotPath());
            if (!screenshotDir.exists()) screenshotDir.mkdirs();

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filename = testName.replaceAll("[^a-zA-Z0-9_]", "_") + "_" + timestamp + ".png";
            File destFile = new File(screenshotDir, filename);

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, destFile);

            logger.info("Screenshot saved: {}", destFile.getAbsolutePath());
            return destFile.getAbsolutePath();

        } catch (IOException e) {
            logger.error("Failed to capture screenshot for test: {}", testName, e);
            return null;
        }
    }
}
