package com.automation.ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.core.BaseTest;
import com.automation.pages.GoogleHomePage;

public class GoogleTest extends BaseTest {

    @Test
    public void googleSearchTest() {

        // Create page object
        GoogleHomePage googlePage = new GoogleHomePage(driver);

        // Step 1: Open Google
        googlePage.openGoogle();

        // Step 2: Search for text
        googlePage.searchFor("temperature");

        googlePage.getvalue();


        // Step 3: Wait for title to update
        googlePage.waitForTitleContainsKeyword("Selenium");

        // Step 4: Assertion
        Assert.assertTrue(
                googlePage.getPageTitle().contains("Selenium"),
                "Page title does not contain expected text"
        );
    }
}
