package com.automation.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleHomePage extends BasePage {

    private By searchBox = By.name("q");

    public GoogleHomePage(WebDriver driver) {
        super(driver); // call BasePage constructor
    }

    public void getvalue()
    {
    	driver.findElement(By.id("temperature"));
    }

    public void openGoogle() {
        driver.get("https://weathershopper.pythonanywhere.com/");
    }

    public void searchFor(String text) {
        typeAndEnter(searchBox, text); // now using BasePage method
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void waitForTitleContainsKeyword(String keyword) {
        waitForTitleContains(keyword); // BasePage method
    }
}
