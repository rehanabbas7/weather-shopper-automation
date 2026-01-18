package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By temperatureText = By.id("temperature"); // Update if the website ID changes
    private By buyMoisturizersButton = By.xpath("//button[text()='Buy moisturizers']");
    private By buySunscreensButton = By.xpath("//button[text()='Buy sunscreens']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openApplication() {
        driver.get("https://weathershopper.pythonanywhere.com/");
    }

    public int getCurrentTemperature() {
        String tempText = waitForVisibility(temperatureText).getText();
        // Extract number from text
        return Integer.parseInt(tempText.replaceAll("[^0-9]", ""));
    }

    public void navigateBasedOnTemperature(int temperature) {
        if (temperature < 19) {
            click(buyMoisturizersButton);
        } else if (temperature > 34) {
            click(buySunscreensButton);
        } else {
            throw new RuntimeException("Temperature between 19 and 34. No shopping required.");
        }
    }
}
