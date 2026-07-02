package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.SearchPage;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Search Tests - test cases for search functionality
 */
public class SearchTests extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(SearchTests.class);

    /**
     * Test - Basic search
     */
    @Test(priority = 1, description = "Test basic search functionality")
    public void testBasicSearch() {
        logger.info("Starting test: Basic Search");

        SearchPage searchPage = new SearchPage(page);
        searchPage.navigateToSearch();

        searchPage.search("Playwright");

        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), "Search results should be displayed");
        Assert.assertTrue(searchPage.getSearchResultsCount() > 0, "Should have search results");

        logger.info("Test passed: Basic Search");
    }

    /**
     * Test - Search with no results
     */
    @Test(priority = 2, description = "Test search with no results")
    public void testSearchNoResults() {
        logger.info("Starting test: Search No Results");

        SearchPage searchPage = new SearchPage(page);
        searchPage.navigateToSearch();

        searchPage.search("xyzabc123notfound");

        Assert.assertTrue(searchPage.isNoResultsDisplayed() || searchPage.getSearchResultsCount() == 0,
            "Should show no results message");

        logger.info("Test passed: Search No Results");
    }

    /**
     * Test - Search result count
     */
    @Test(priority = 3, description = "Test search result count")
    public void testSearchResultCount() {
        logger.info("Starting test: Search Result Count");

        SearchPage searchPage = new SearchPage(page);
        searchPage.navigateToSearch();

        searchPage.search("Automation");

        int resultCount = searchPage.getSearchResultsCount();
        Assert.assertTrue(resultCount > 0, "Should have at least one search result");

        logger.info("Found {} search results", resultCount);
        logger.info("Test passed: Search Result Count");
    }

    /**
     * Test - Filter search results
     */
    @Test(priority = 4, description = "Test filter search results")
    public void testFilterSearchResults() {
        logger.info("Starting test: Filter Search Results");

        SearchPage searchPage = new SearchPage(page);
        searchPage.navigateToSearch();

        searchPage.search("Testing");
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), "Initial results should be displayed");

        searchPage.clickFilterButton();

        logger.info("Test passed: Filter Search Results");
    }

    /**
     * Test - Sort search results
     */
    @Test(priority = 5, description = "Test sort search results")
    public void testSortSearchResults() {
        logger.info("Starting test: Sort Search Results");

        SearchPage searchPage = new SearchPage(page);
        searchPage.navigateToSearch();

        searchPage.search("Framework");
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), "Search results should be displayed");

        searchPage.sortResults("relevance");

        logger.info("Test passed: Sort Search Results");
    }
}

