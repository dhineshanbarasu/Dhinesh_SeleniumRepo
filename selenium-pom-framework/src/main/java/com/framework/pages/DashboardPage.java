package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.framework.base.BasePage;
import com.framework.constants.AppConstants;

import io.qameta.allure.Step;

/**
 * Page Object for the Sauce Demo products (dashboard) page.
 * Represents the page a user lands on after a successful login.
 */
public class DashboardPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartLink;

    @FindBy(className = "bm-burger-button")
    private WebElement menuButton;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                java.time.Duration.ofSeconds(AppConstants.EXPLICIT_WAIT));
        org.openqa.selenium.support.PageFactory.initElements(driver, this);
    }

    /**
     * Verifies the dashboard page has loaded by checking the title element.
     */
    @Step("Verify dashboard page is loaded")
    public boolean isPageLoaded() {
        waitForVisible(pageTitle);
        return pageTitle.isDisplayed();
    }

    /**
     * Returns the visible page title text.
     */
    public String getPageTitleText() {
        return pageTitle.getText();
    }

    /**
     * Clicks the shopping cart link.
     */
    @Step("Open shopping cart")
    public void openShoppingCart() {
        click(shoppingCartLink);
    }

    /**
     * Opens the side navigation menu.
     */
    @Step("Open side menu")
    public void openMenu() {
        click(menuButton);
    }
}
