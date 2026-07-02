package com.automation.pages;

import com.automation.core.BasePage;
import com.microsoft.playwright.Page;

/**
 * Home Page - Page Object for home page
 */
public class HomePage extends BasePage {

    // Locators
    private static final String USER_PROFILE_ICON = ".profile-icon";
    private static final String LOGOUT_BUTTON = "button:has-text('Logout')";
    private static final String DASHBOARD_LINK = "a:has-text('Dashboard')";
    private static final String SETTINGS_LINK = "a:has-text('Settings')";
    private static final String WELCOME_MESSAGE = ".welcome-text";
    private static final String NAVIGATION_MENU = ".navbar";

    /**
     * Constructor
     */
    public HomePage(Page page) {
        super(page);
    }

    /**
     * Check if user is logged in
     */
    public boolean isUserLoggedIn() {
        logger.info("Checking if user is logged in");
        return isElementVisible(USER_PROFILE_ICON);
    }

    /**
     * Click on user profile
     */
    public void clickUserProfile() {
        logger.info("Clicking on user profile");
        click(USER_PROFILE_ICON);
    }

    /**
     * Logout user
     */
    public void logout() {
        logger.info("Logging out");
        clickUserProfile();
        click(LOGOUT_BUTTON);
        waitForNavigation();
    }

    /**
     * Navigate to dashboard
     */
    public void navigateToDashboard() {
        logger.info("Navigating to dashboard");
        click(DASHBOARD_LINK);
        waitForNavigation();
    }

    /**
     * Navigate to settings
     */
    public void navigateToSettings() {
        logger.info("Navigating to settings");
        click(SETTINGS_LINK);
        waitForNavigation();
    }

    /**
     * Get welcome message
     */
    public String getWelcomeMessage() {
        logger.info("Getting welcome message");
        return getText(WELCOME_MESSAGE);
    }

    /**
     * Check if navigation menu is visible
     */
    public boolean isNavigationMenuVisible() {
        logger.info("Checking if navigation menu is visible");
        return isElementVisible(NAVIGATION_MENU);
    }

    /**
     * Get page title
     */
    public String getHomePageTitle() {
        logger.info("Getting home page title");
        return getPageTitle();
    }
}

