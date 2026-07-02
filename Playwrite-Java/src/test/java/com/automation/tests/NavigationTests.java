package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Navigation Tests - test cases for navigation functionality
 */
public class NavigationTests extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(NavigationTests.class);

    /**
     * Test - Navigate to home page
     */
    @Test(priority = 1, description = "Test navigation to home page")
    public void testNavigateToHome() {
        logger.info("Starting test: Navigate to Home");

        page.navigate("https://www.lambdatest.com");

        Assert.assertNotNull(page.url(), "Should be on a page");
        Assert.assertTrue(page.url().contains("lambdatest"), "Should be on LambdaTest domain");

        logger.info("Test passed: Navigate to Home");
    }

    /**
     * Test - Navigate to login page
     */
    @Test(priority = 2, description = "Test navigation to login page")
    public void testNavigateToLogin() {
        logger.info("Starting test: Navigate to Login");

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLogin();

        Assert.assertTrue(page.url().contains("login"), "Should be on login page");

        logger.info("Test passed: Navigate to Login");
    }

    /**
     * Test - Page back navigation
     */
    @Test(priority = 3, description = "Test page back navigation")
    public void testPageBackNavigation() {
        logger.info("Starting test: Page Back Navigation");

        page.navigate("https://www.lambdatest.com");
        page.navigate("https://www.lambdatest.com/login");

        String currentUrl = page.url();
        page.goBack();

        String previousUrl = page.url();
        Assert.assertNotEquals(currentUrl, previousUrl, "URL should change after going back");

        logger.info("Test passed: Page Back Navigation");
    }

    /**
     * Test - Page forward navigation
     */
    @Test(priority = 4, description = "Test page forward navigation")
    public void testPageForwardNavigation() {
        logger.info("Starting test: Page Forward Navigation");

        page.navigate("https://www.lambdatest.com");
        page.navigate("https://www.lambdatest.com/login");
        page.goBack();

        String urlAfterGoBack = page.url();
        page.goForward();

        String urlAfterGoForward = page.url();
        Assert.assertNotEquals(urlAfterGoBack, urlAfterGoForward, "URL should change after going forward");

        logger.info("Test passed: Page Forward Navigation");
    }

    /**
     * Test - Page reload
     */
    @Test(priority = 5, description = "Test page reload")
    public void testPageReload() {
        logger.info("Starting test: Page Reload");

        page.navigate("https://www.lambdatest.com");
        String urlBefore = page.url();

        page.reload();

        String urlAfter = page.url();
        Assert.assertEquals(urlBefore, urlAfter, "URL should remain same after reload");

        logger.info("Test passed: Page Reload");
    }
}

