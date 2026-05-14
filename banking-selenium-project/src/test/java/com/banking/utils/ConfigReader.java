package com.banking.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads configuration from config.properties file.
 * Singleton pattern ensures single instance across the framework.
 */
public class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    private ConfigReader() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
            logger.info("Configuration loaded successfully from: {}", CONFIG_PATH);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", CONFIG_PATH, e);
            throw new RuntimeException("Cannot load config.properties: " + e.getMessage());
        }
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    public String getProperty(String key) {
        // System property overrides config file (useful for CI/CD)
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isEmpty()) {
            return sysValue;
        }
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property '{}' not found in config.properties", key);
        }
        return value;
    }

    public String getBaseUrl()           { return getProperty("base.url"); }
    public String getAdminUsername()     { return getProperty("admin.username"); }
    public String getAdminPassword()     { return getProperty("admin.password"); }
    public String getBrowser()           { return getProperty("browser"); }
    public boolean isHeadless()          { return Boolean.parseBoolean(getProperty("headless")); }
    public int getImplicitWait()         { return Integer.parseInt(getProperty("implicit.wait")); }
    public int getExplicitWait()         { return Integer.parseInt(getProperty("explicit.wait")); }
    public int getPageLoadTimeout()      { return Integer.parseInt(getProperty("page.load.timeout")); }
    public String getScreenshotPath()    { return getProperty("screenshot.path"); }
    public String getReportPath()        { return getProperty("report.path"); }
    public String getReportName()        { return getProperty("report.name"); }
    public boolean takeScreenshotOnFail(){ return Boolean.parseBoolean(getProperty("screenshot.on.failure")); }

    // Test Data getters
    public String getNewCustomerName()    { return getProperty("new.customer.name"); }
    public String getNewCustomerDob()     { return getProperty("new.customer.dob"); }
    public String getNewCustomerAddress() { return getProperty("new.customer.address"); }
    public String getNewCustomerCity()    { return getProperty("new.customer.city"); }
    public String getNewCustomerState()   { return getProperty("new.customer.state"); }
    public String getNewCustomerPin()     { return getProperty("new.customer.pin"); }
    public String getNewCustomerMobile()  { return getProperty("new.customer.mobile"); }
    public String getNewCustomerEmail()   { return getProperty("new.customer.email"); }
    public String getNewCustomerPassword(){ return getProperty("new.customer.password"); }
    public String getInitialDeposit()     { return getProperty("initial.deposit"); }
    public String getDepositAmount()      { return getProperty("deposit.amount"); }
    public String getWithdrawalAmount()   { return getProperty("withdrawal.amount"); }
    public String getTransferAmount()     { return getProperty("transfer.amount"); }
}
