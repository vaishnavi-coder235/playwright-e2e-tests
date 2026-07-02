package com.automation.pages;

import com.automation.core.BasePage;
import com.microsoft.playwright.Page;

/**
 * Search Page - Page Object for search page
 */
public class SearchPage extends BasePage {

    // Locators
    private static final String SEARCH_BOX = "input[placeholder='Search']";
    private static final String SEARCH_BUTTON = "button[type='submit']";
    private static final String SEARCH_RESULTS = ".search-results";
    private static final String RESULT_ITEM = ".result-item";
    private static final String NO_RESULTS = ".no-results";
    private static final String FILTER_BUTTON = ".filter-btn";
    private static final String SORT_DROPDOWN = ".sort-options";

    /**
     * Constructor
     */
    public SearchPage(Page page) {
        super(page);
    }

    /**
     * Navigate to search page
     */
    public void navigateToSearch() {
        logger.info("Navigating to search page");
        navigateTo("https://www.lambdatest.com/search");
    }

    /**
     * Search for keyword
     */
    public void search(String keyword) {
        logger.info("Searching for: {}", keyword);
        typeText(SEARCH_BOX, keyword);
        click(SEARCH_BUTTON);
        waitForNavigation();
    }

    /**
     * Get search results count
     */
    public int getSearchResultsCount() {
        logger.info("Getting search results count");
        return getElementCount(RESULT_ITEM);
    }

    /**
     * Check if search results are displayed
     */
    public boolean areSearchResultsDisplayed() {
        logger.info("Checking if search results are displayed");
        return isElementVisible(SEARCH_RESULTS);
    }

    /**
     * Check if no results message is displayed
     */
    public boolean isNoResultsDisplayed() {
        logger.info("Checking if no results message is displayed");
        return isElementVisible(NO_RESULTS);
    }

    /**
     * Click on filter button
     */
    public void clickFilterButton() {
        logger.info("Clicking filter button");
        click(FILTER_BUTTON);
    }

    /**
     * Sort results
     */
    public void sortResults(String sortOption) {
        logger.info("Sorting results by: {}", sortOption);
        selectDropdownOption(SORT_DROPDOWN, sortOption);
    }

    /**
     * Get first search result text
     */
    public String getFirstResultText() {
        logger.info("Getting first search result text");
        return getText(RESULT_ITEM);
    }
}

