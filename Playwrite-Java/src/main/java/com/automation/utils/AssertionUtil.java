package com.automation.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Assertion Utility - custom assertions with logging
 */
public class AssertionUtil {
    private static final Logger logger = LoggerFactory.getLogger(AssertionUtil.class);

    /**
     * Assert equality
     */
    public static void assertEquals(Object actual, Object expected, String message) {
        logger.info("Asserting equality - Expected: {}, Actual: {}", expected, actual);
        if (!actual.equals(expected)) {
            logger.error("Assertion failed - {}", message);
            throw new AssertionError(message + " - Expected: " + expected + ", Actual: " + actual);
        }
        logger.info("Assertion passed - {}", message);
    }

    /**
     * Assert true
     */
    public static void assertTrue(boolean condition, String message) {
        logger.info("Asserting condition is true - {}", message);
        if (!condition) {
            logger.error("Assertion failed - {}", message);
            throw new AssertionError(message);
        }
        logger.info("Assertion passed - {}", message);
    }

    /**
     * Assert false
     */
    public static void assertFalse(boolean condition, String message) {
        logger.info("Asserting condition is false - {}", message);
        if (condition) {
            logger.error("Assertion failed - {}", message);
            throw new AssertionError(message);
        }
        logger.info("Assertion passed - {}", message);
    }

    /**
     * Assert not null
     */
    public static void assertNotNull(Object object, String message) {
        logger.info("Asserting object is not null - {}", message);
        if (object == null) {
            logger.error("Assertion failed - {}", message);
            throw new AssertionError(message);
        }
        logger.info("Assertion passed - {}", message);
    }

    /**
     * Assert string contains
     */
    public static void assertStringContains(String actual, String expected, String message) {
        logger.info("Asserting string contains - Expected substring: {}, Actual: {}", expected, actual);
        if (!actual.contains(expected)) {
            logger.error("Assertion failed - {}", message);
            throw new AssertionError(message);
        }
        logger.info("Assertion passed - {}", message);
    }
}

