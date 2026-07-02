package com.automation.core;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

/**
 * Base Page Object - contains common methods for all page objects
 */
public class BasePage {
    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);
    protected Page page;

    /**
     * Constructor
     */
    public BasePage(Page page) {
        this.page = page;
    }

    /**
     * Get page instance
     */
    public Page getPage() {
        return page;
    }

    /**
     * Navigate to URL
     */
    public void navigateTo(String url) {
        logger.info("Navigating to: {}", url);
        page.navigate(url);
    }

    /**
     * Wait for element to be visible
     */
    public void waitForElement(String selector) {
        logger.info("Waiting for element: {}", selector);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
            .setTimeout(30000));
    }

    /**
     * Click element
     */
    public void click(String selector) {
        logger.info("Clicking element: {}", selector);
        page.click(selector);
    }

    /**
     * Type text
     */
    public void typeText(String selector, String text) {
        logger.info("Typing text in: {}", selector);
        page.fill(selector, text);
    }

    /**
     * Get text from element
     */
    public String getText(String selector) {
        logger.info("Getting text from: {}", selector);
        return page.textContent(selector);
    }

    /**
     * Get attribute value
     */
    public String getAttribute(String selector, String attributeName) {
        logger.info("Getting attribute: {} from: {}", attributeName, selector);
        return page.getAttribute(selector, attributeName);
    }

    /**
     * Check if element is visible
     */
    public boolean isElementVisible(String selector) {
        try {
            logger.info("Checking if element is visible: {}", selector);
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(5000));
            return true;
        } catch (Exception e) {
            logger.warn("Element not visible: {}", selector);
            return false;
        }
    }

    /**
     * Check if element is enabled
     */
    public boolean isElementEnabled(String selector) {
        logger.info("Checking if element is enabled: {}", selector);
        return !page.isDisabled(selector);
    }

    /**
     * Get element count
     */
    public int getElementCount(String selector) {
        logger.info("Getting element count for: {}", selector);
        return page.locator(selector).count();
    }

    /**
     * Select dropdown option
     */
    public void selectDropdownOption(String selector, String optionValue) {
        logger.info("Selecting dropdown option: {} from: {}", optionValue, selector);
        page.selectOption(selector, optionValue);
    }

    /**
     * Hover over element
     */
    public void hoverElement(String selector) {
        logger.info("Hovering over: {}", selector);
        page.hover(selector);
    }

    /**
     * Double click element
     */
    public void doubleClick(String selector) {
        logger.info("Double clicking: {}", selector);
        page.dblclick(selector);
    }

    /**
     * Right click element
     */
    public void rightClick(String selector) {
        logger.info("Right clicking: {}", selector);
        page.click(selector, new Page.ClickOptions().setButton("right"));
    }

    /**
     * Scroll to element
     */
    public void scrollToElement(String selector) {
        logger.info("Scrolling to element: {}", selector);
        page.locator(selector).scrollIntoViewIfNeeded();
    }

    /**
     * Wait for navigation
     */
    public void waitForNavigation() {
        logger.info("Waiting for navigation");
        page.waitForLoadState("networkidle");
    }

    /**
     * Take screenshot
     */
    public void takeScreenshot(String screenshotName) {
        logger.info("Taking screenshot: {}", screenshotName);
        PlaywrightFactory.takeScreenshot(screenshotName);
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return page.title();
    }

    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return page.url();
    }

    /**
     * Reload page
     */
    public void reloadPage() {
        logger.info("Reloading page");
        page.reload();
    }

    /**
     * Go back
     */
    public void goBack() {
        logger.info("Going back");
        page.goBack();
    }

    /**
     * Go forward
     */
    public void goForward() {
        logger.info("Going forward");
        page.goForward();
    }

    /**
     * Wait for timeout
     */
    public void waitForTimeout(long milliseconds) {
        logger.info("Waiting for: {} ms", milliseconds);
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
            Thread.currentThread().interrupt();
        }
    }
}

