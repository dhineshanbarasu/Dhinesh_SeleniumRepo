package com.framework.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.framework.constants.AppConstants;
import com.framework.utils.ConfigReader;
import com.framework.utils.DriverManager;

/**
 * Base test class. Handles browser setup/teardown around each test method,
 * reads browser from testng.xml parameters (defaults to chrome), and exposes
 * the driver to test classes.
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        String browserValue = (browser == null || browser.isEmpty())
                ? ConfigReader.get("browser", AppConstants.DEFAULT_BROWSER)
                : browser;
        driver = DriverManager.initDriver(browserValue);
        driver.get(AppConstants.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
