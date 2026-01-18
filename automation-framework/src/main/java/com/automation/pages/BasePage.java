package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Wait for element to be visible
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ✅ Click element
    protected void click(By locator) {
        waitForVisibility(locator).click();
    }

    // ✅ Type text
    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    // ✅ Type text + ENTER
    protected void typeAndEnter(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text + Keys.ENTER);
    }

    // ✅ Get text
    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    // ✅ Wait for page title
    protected void waitForTitleContains(String keyword) {
        wait.until(ExpectedConditions.titleContains(keyword));
    }
}
