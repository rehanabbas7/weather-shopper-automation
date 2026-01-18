package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SuccessPage extends BasePage {

    private By successMessage = By.tagName("h2");

    public SuccessPage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessage() {
        return waitForVisibility(successMessage).getText();
    }
}
