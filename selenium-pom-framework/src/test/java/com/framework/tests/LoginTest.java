package com.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.framework.base.BaseTest;
import com.framework.constants.AppConstants;
import com.framework.pages.DashboardPage;
import com.framework.pages.LoginPage;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

/**
 * Login tests demonstrating the Page Object Model with Allure reporting.
 * Each test extends BaseTest which handles browser lifecycle.
 */
@Epic("Web Automation")
@Feature("Login Functionality")
public class LoginTest extends BaseTest {

    @Test
    @Story("Successful Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify a standard user can log in successfully and reach the products page")
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        DashboardPage dashboard = loginPage.login(
                AppConstants.STANDARD_USER,
                AppConstants.VALID_PASSWORD);

        Assert.assertTrue(dashboard.isPageLoaded(),
                "Dashboard page should load after successful login");
        Assert.assertEquals(dashboard.getPageTitleText(), "Products",
                "Page title should be 'Products'");
    }

    @Test
    @Story("Invalid Login")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify an error message is shown when logging in with an invalid password")
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(AppConstants.STANDARD_USER);
        loginPage.enterPassword(AppConstants.INVALID_PASSWORD);
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        Assert.assertNotNull(error, "Error message should be displayed for invalid credentials");
        Assert.assertTrue(error.contains("username and password do not match"),
                "Error should indicate mismatched credentials");
    }

    @Test
    @Story("Locked Out User")
    @Severity(SeverityLevel.MINOR)
    @Description("Verify a locked out user cannot log in and sees an error message")
    public void lockedOutUserTest() {
        LoginPage loginPage = new LoginPage(driver);

        DashboardPage dashboard = loginPage.login(
                AppConstants.LOCKED_OUT_USER,
                AppConstants.VALID_PASSWORD);

        Assert.assertFalse(dashboard.isPageLoaded(),
                "Locked out user should not reach the dashboard");
        Assert.assertNotNull(loginPage.getErrorMessage(),
                "Error message should be shown for locked out user");
    }
}
