package com.automation.core;

import com.microsoft.playwright.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.config.ConfigurationManager;

/**
 * Playwright Factory - creates and manages Playwright browser instances
 */
public class PlaywrightFactory {
    private static final Logger logger = LoggerFactory.getLogger(PlaywrightFactory.class);
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    /**
     * Initialize Playwright and browser
     */
    public static void initializeBrowser() {
        try {
            logger.info("Initializing Playwright browser");
            playwright = Playwright.create();

            String browserName = ConfigurationManager.getBrowserName().toLowerCase();
            boolean headless = ConfigurationManager.getHeadless();

            logger.info("Launching browser: {} (headless: {})", browserName, headless);

            Browser.LaunchOptions launchOptions = new Browser.LaunchOptions()
                .setHeadless(headless)
                .setSlowMo(100);

            switch (browserName) {
                case "firefox":
                    browser = playwright.firefox().launch(launchOptions);
                    break;
                case "webkit":
                    browser = playwright.webkit().launch(launchOptions);
                    break;
                default: // chromium
                    browser = playwright.chromium().launch(launchOptions);
            }

            // Create context with recording
            BrowserContext.RecordVideoOptions recordVideoOptions = new BrowserContext.RecordVideoOptions()
                .setDir(Paths.get(ConfigurationManager.getVideoPath()));

            BrowserContext.RecordScreencastOptions recordScreencastOptions = new BrowserContext.RecordScreencastOptions()
                .setDir(Paths.get(ConfigurationManager.getVideoPath()));

            context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080)
                .setRecordVideoDir(Paths.get(ConfigurationManager.getVideoPath())));

            page = context.newPage();
            logger.info("Browser initialized successfully");

        } catch (Exception e) {
            logger.error("Error initializing browser", e);
            throw new RuntimeException("Failed to initialize browser", e);
        }
    }

    /**
     * Get current page instance
     */
    public static Page getPage() {
        if (page == null) {
            logger.error("Page is not initialized");
            throw new RuntimeException("Page is not initialized. Call initializeBrowser() first.");
        }
        return page;
    }

    /**
     * Get current browser instance
     */
    public static Browser getBrowser() {
        return browser;
    }

    /**
     * Get current context
     */
    public static BrowserContext getContext() {
        return context;
    }

    /**
     * Create new page
     */
    public static Page createNewPage() {
        Page newPage = context.newPage();
        logger.info("New page created");
        return newPage;
    }

    /**
     * Close current page
     */
    public static void closePage() {
        if (page != null) {
            page.close();
            logger.info("Page closed");
        }
    }

    /**
     * Close browser and cleanup
     */
    public static void closeBrowser() {
        try {
            if (page != null) {
                page.close();
                logger.info("Page closed");
            }
            if (context != null) {
                context.close();
                logger.info("Browser context closed");
            }
            if (browser != null) {
                browser.close();
                logger.info("Browser closed");
            }
            if (playwright != null) {
                playwright.close();
                logger.info("Playwright closed");
            }
        } catch (Exception e) {
            logger.error("Error closing browser", e);
        }
    }

    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        logger.info("Navigating to URL: {}", url);
        getPage().navigate(url);
    }

    /**
     * Take screenshot
     */
    public static String takeScreenshot(String screenshotName) {
        try {
            String path = ConfigurationManager.getScreenshotPath() + screenshotName + ".png";
            getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)));
            logger.info("Screenshot saved: {}", path);
            return path;
        } catch (Exception e) {
            logger.error("Error taking screenshot", e);
            return null;
        }
    }
}

import java.nio.file.Paths;

