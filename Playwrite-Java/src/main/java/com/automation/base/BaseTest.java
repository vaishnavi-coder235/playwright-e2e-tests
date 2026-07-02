package com.automation.base;

import com.automation.core.PlaywrightFactory;
import com.automation.listeners.TestListener;
import com.microsoft.playwright.Page;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base Test Class - setup and teardown for all tests
 */
public class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected Page page;

    /**
     * Setup method - runs before each test class
     */
    @BeforeClass
    public void setUp() {
        try {
            logger.info("="*60);
            logger.info("Test Setup Started");

            PlaywrightFactory.initializeBrowser();
            page = PlaywrightFactory.getPage();

            logger.info("Browser initialized successfully");
            logger.info("="*60);
        } catch (Exception e) {
            logger.error("Error during test setup", e);
            throw new RuntimeException("Failed to setup test", e);
        }
    }

    /**
     * Teardown method - runs after each test class
     */
    @AfterClass
    public void tearDown() {
        try {
            logger.info("="*60);
            logger.info("Test Teardown Started");

            PlaywrightFactory.closeBrowser();

            logger.info("Browser closed successfully");
            logger.info("="*60);
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        }
    }
}

