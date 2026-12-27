package com.framework.constants;

/**
 * Centralized constants for the automation framework.
 * Holds URLs, timeouts, and other fixed values used across pages and tests.
 */
public final class AppConstants {

    private AppConstants() {
        // Prevent instantiation of utility/constants class
    }

    // Application under test
    public static final String BASE_URL = "https://www.saucedemo.com";
    public static final String LOGIN_PATH = "/";

    // Default timeouts (in seconds)
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 15;
    public static final int PAGE_LOAD_WAIT = 30;

    // Browser
    public static final String DEFAULT_BROWSER = "chrome";

    // Test user credentials (Sauce Demo)
    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String INVALID_PASSWORD = "wrong_password";

    // Allure
    public static final String ALLURE_RESULTS_DIR = "target/allure-results";
}
