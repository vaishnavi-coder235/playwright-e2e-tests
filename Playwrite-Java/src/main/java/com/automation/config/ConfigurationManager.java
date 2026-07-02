package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Configuration Manager - loads and manages application properties
 */
public class ConfigurationManager {
    private static final Logger logger = LoggerFactory.getLogger(ConfigurationManager.class);
    private static Properties properties;
    private static final String CONFIG_FILE = "config.properties";

    static {
        loadProperties();
    }

    /**
     * Loads properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = ConfigurationManager.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                logger.warn("Configuration file not found: {}", CONFIG_FILE);
                return;
            }
            properties.load(input);
            logger.info("Configuration loaded successfully");
        } catch (IOException e) {
            logger.error("Error loading configuration", e);
        }
    }

    /**
     * Gets property value
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found: {}", key);
        }
        return value;
    }

    /**
     * Gets property with default value
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Gets integer property
     */
    public static int getIntProperty(String key, int defaultValue) {
        try {
            return Integer.parseInt(properties.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.warn("Invalid integer property: {}", key);
            return defaultValue;
        }
    }

    /**
     * Gets boolean property
     */
    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        return Boolean.parseBoolean(properties.getProperty(key, String.valueOf(defaultValue)));
    }

    // Convenience methods
    public static String getBrowserName() {
        return getProperty("browser.name", "chromium");
    }

    public static boolean getHeadless() {
        return getBooleanProperty("browser.headless", false);
    }

    public static String getBaseUrl() {
        return getProperty("base.url", "https://www.lambdatest.com");
    }

    public static int getTimeout() {
        return getIntProperty("timeout.element", 10000);
    }

    public static int getPageLoadTimeout() {
        return getIntProperty("timeout.page.load", 30000);
    }

    public static boolean isScreenshotEnabled() {
        return getBooleanProperty("screenshot.enabled", true);
    }

    public static boolean isVideoEnabled() {
        return getBooleanProperty("video.enabled", true);
    }

    public static String getScreenshotPath() {
        return getProperty("screenshot.path", "test-output/screenshots/");
    }

    public static String getVideoPath() {
        return getProperty("video.path", "test-output/videos/");
    }
}

