package com.automation.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.core.PlaywrightFactory;

/**
 * Custom TestNG Listener - listens to test execution events
 */
public class TestListener implements ITestListener {
    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);

    /**
     * Invoked before running all tests in this suite
     */
    @Override
    public void onStart(ITestContext context) {
        logger.info("="*80);
        logger.info("Test Suite Started: {}", context.getName());
        logger.info("Total Tests: {}", context.getAllTestMethods().length);
        logger.info("="*80);
    }

    /**
     * Invoked after all tests have run in this suite
     */
    @Override
    public void onFinish(ITestContext context) {
        logger.info("="*80);
        logger.info("Test Suite Finished: {}", context.getName());
        logger.info("Tests Passed: {}", context.getPassedTests().size());
        logger.info("Tests Failed: {}", context.getFailedTests().size());
        logger.info("Tests Skipped: {}", context.getSkippedTests().size());
        logger.info("="*80);
    }

    /**
     * Invoked each time before a test will be run
     */
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("-"*80);
        logger.info("Test Started: {}", result.getName());
        logger.info("Description: {}", result.getMethod().getDescription());
        logger.info("-"*80);
    }

    /**
     * Invoked each time a test succeeds
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("✓ TEST PASSED: {}", result.getName());
        long duration = result.getEndMillis() - result.getStartMillis();
        logger.info("Execution Time: {} ms", duration);
        logger.info("-"*80);
    }

    /**
     * Invoked each time a test fails
     */
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("✗ TEST FAILED: {}", result.getName());

        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            logger.error("Exception: {}", throwable.getMessage());
            throwable.printStackTrace();
        }

        // Take screenshot on failure
        try {
            String screenshotPath = PlaywrightFactory.takeScreenshot(result.getName() + "_FAILED");
            logger.error("Screenshot saved: {}", screenshotPath);
        } catch (Exception e) {
            logger.warn("Error taking screenshot: {}", e.getMessage());
        }

        long duration = result.getEndMillis() - result.getStartMillis();
        logger.error("Execution Time: {} ms", duration);
        logger.info("-"*80);
    }

    /**
     * Invoked each time a test is skipped
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("⊝ TEST SKIPPED: {}", result.getName());
        logger.warn("Skip Reason: {}", result.getSkipCausesMessage());
        logger.info("-"*80);
    }
}

