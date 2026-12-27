package com.framework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Singleton-style driver manager responsible for creating, holding, and quitting
 * the WebDriver instance. Uses WebDriverManager to download the matching browser
 * driver binary automatically.
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
        // Utility class — prevent instantiation
    }

    /**
     * Initializes the WebDriver for the given browser name.
     *
     * @param browser "chrome" or "firefox"
     * @return the WebDriver instance
     */
    public static WebDriver initDriver(String browser) {
        // Clean up any leftover driver instance to avoid stale/window-closed issues
        quitDriver();

        WebDriver webDriver;
        switch (browser == null ? "chrome" : browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                webDriver = new FirefoxDriver();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                webDriver = new ChromeDriver();
                break;
        }

        webDriver.manage().window().maximize();
        driver.set(webDriver);
        return webDriver;
    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call DriverManager.initDriver() first.");
        }
        return driver.get();
    }

    /**
     * Quits the driver and removes it from the ThreadLocal.
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
