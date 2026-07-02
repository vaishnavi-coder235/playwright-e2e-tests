package com.automation.pages;

import com.automation.core.BasePage;
import com.microsoft.playwright.Page;

/**
 * Login Page - Page Object for login page
 */
public class LoginPage extends BasePage {

    // Locators
    private static final String USERNAME_INPUT = "input[name='username']";
    private static final String PASSWORD_INPUT = "input[name='password']";
    private static final String LOGIN_BUTTON = "button[type='submit']";
    private static final String ERROR_MESSAGE = ".error-message";
    private static final String REMEMBER_ME = "input[type='checkbox']";

    /**
     * Constructor
     */
    public LoginPage(Page page) {
        super(page);
    }

    /**
     * Navigate to login page
     */
    public void navigateToLogin() {
        logger.info("Navigating to login page");
        navigateTo("https://www.lambdatest.com/login");
    }

    /**
     * Login with credentials
     */
    public void login(String username, String password) {
        logger.info("Logging in with username: {}", username);
        typeText(USERNAME_INPUT, username);
        typeText(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
        waitForNavigation();
    }

    /**
     * Login and remember
     */
    public void loginWithRememberMe(String username, String password) {
        logger.info("Logging in with remember me option");
        typeText(USERNAME_INPUT, username);
        typeText(PASSWORD_INPUT, password);
        click(REMEMBER_ME);
        click(LOGIN_BUTTON);
        waitForNavigation();
    }

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        logger.info("Checking if error message is displayed");
        return isElementVisible(ERROR_MESSAGE);
    }

    /**
     * Get error message text
     */
    public String getErrorMessage() {
        logger.info("Getting error message");
        return getText(ERROR_MESSAGE);
    }

    /**
     * Check if login button is visible
     */
    public boolean isLoginButtonVisible() {
        logger.info("Checking if login button is visible");
        return isElementVisible(LOGIN_BUTTON);
    }

    /**
     * Check if username field is visible
     */
    public boolean isUsernameFieldVisible() {
        logger.info("Checking if username field is visible");
        return isElementVisible(USERNAME_INPUT);
    }
}

