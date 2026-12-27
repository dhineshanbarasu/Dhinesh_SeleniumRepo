package com.framework.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Utility to capture screenshots to the allure-results directory so they are
 * embedded in Allure reports when attached via Allure addAttachment.
 */
public class ScreenshotUtil {

    private ScreenshotUtil() {
        // Utility class
    }

    /**
     * Captures a screenshot and saves it under target/allure-results/screenshots.
     * Returns the absolute file path.
     */
    public static String capture(WebDriver driver, String name) {
        if (!(driver instanceof TakesScreenshot)) {
            System.err.println("Driver does not support screenshots.");
            return null;
        }

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = name + "_" + timestamp + ".png";
        Path destDir = Paths.get("target", "allure-results", "screenshots");

        try {
            Files.createDirectories(destDir);
            Path destFile = destDir.resolve(fileName);
            Files.copy(srcFile.toPath(), destFile);
            return destFile.toAbsolutePath().toString();
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
            return null;
        }
    }
}
