package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.pages.HomePage;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Login Tests - test cases for login functionality
 */
public class LoginTests extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(LoginTests.class);

    /**
     * Test - Valid login
     */
    @Test(priority = 1, description = "Test valid user login")
    public void testValidLogin() {
        logger.info("Starting test: Valid Login");

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLogin();

        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Login button should be visible");

        loginPage.login("testuser@example.com", "TestPassword123");

        HomePage homePage = new HomePage(page);
        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in");

        logger.info("Test passed: Valid Login");
    }

    /**
     * Test - Invalid login
     */
    @Test(priority = 2, description = "Test invalid user login")
    public void testInvalidLogin() {
        logger.info("Starting test: Invalid Login");

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLogin();

        loginPage.login("invalid@example.com", "WrongPassword");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");

        logger.info("Test passed: Invalid Login");
    }

    /**
     * Test - Login page elements
     */
    @Test(priority = 3, description = "Test login page elements visibility")
    public void testLoginPageElements() {
        logger.info("Starting test: Login Page Elements");

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLogin();

        Assert.assertTrue(loginPage.isUsernameFieldVisible(), "Username field should be visible");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Login button should be visible");

        logger.info("Test passed: Login Page Elements");
    }

    /**
     * Test - Login with remember me
     */
    @Test(priority = 4, description = "Test login with remember me option")
    public void testLoginWithRememberMe() {
        logger.info("Starting test: Login With Remember Me");

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLogin();

        loginPage.loginWithRememberMe("testuser@example.com", "TestPassword123");

        HomePage homePage = new HomePage(page);
        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in");

        logger.info("Test passed: Login With Remember Me");
    }

    /**
     * Test - Logout functionality
     */
    @Test(priority = 5, description = "Test logout functionality")
    public void testLogout() {
        logger.info("Starting test: Logout");

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLogin();
        loginPage.login("testuser@example.com", "TestPassword123");

        HomePage homePage = new HomePage(page);
        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in");

        homePage.logout();

        Assert.assertFalse(homePage.isUserLoggedIn(), "User should be logged out");

        logger.info("Test passed: Logout");
    }
}

