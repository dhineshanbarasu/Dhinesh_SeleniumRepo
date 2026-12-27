package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.framework.base.BasePage;
import com.framework.constants.AppConstants;
import com.framework.utils.ScreenshotUtil;

import io.qameta.allure.Step;

/**
 * Page Object for the Sauce Demo login page.
 * Encapsulates all locators and actions related to logging in.
 */
public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(className = "error-message-container")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                java.time.Duration.ofSeconds(AppConstants.EXPLICIT_WAIT));
        org.openqa.selenium.support.PageFactory.initElements(driver, this);
    }

    /**
     * Enters the username into the username field.
     */
    @Step("Enter username: {0}")
    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    /**
     * Enters the password into the password field.
     */
    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    /**
     * Clicks the login button and returns a DashboardPage instance.
     */
    @Step("Click login button")
    public DashboardPage clickLogin() {
        click(loginButton);
        return new DashboardPage(driver);
    }

    /**
     * Performs a full login: username, password, then click login.
     */
    @Step("Log in with user '{0}'")
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        ScreenshotUtil.capture(driver, "before_login");
        return clickLogin();
    }

    /**
     * Returns the error message text if login failed, else null.
     */
    public String getErrorMessage() {
        if (errorMessage != null && errorMessage.isDisplayed()) {
            return errorMessage.getText();
        }
        return null;
    }
}
