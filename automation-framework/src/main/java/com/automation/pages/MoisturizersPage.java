package com.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MoisturizersPage extends BasePage {

    private By productNames = By.cssSelector(".text-left.col-4 h4"); // Product names
    private By productPrices = By.cssSelector(".text-left.col-4 p"); // Product prices
    private By addToCartButtons = By.cssSelector(".btn.btn-primary"); // Add buttons

    public MoisturizersPage(WebDriver driver) {
        super(driver);
    }

    // Add the least expensive moisturizer matching a keyword (e.g., Aloe, Almond)
    public void addLeastExpensiveProduct(String keyword) {
        // Get all products containing the keyword
        List<WebElement> products = driver.findElements(By.xpath("//p[contains(text(),'" + keyword + "')]/following-sibling::p"));
        List<WebElement> buttons = driver.findElements(By.xpath("//p[contains(text(),'" + keyword + "')]/following-sibling::button"));

        if (products.isEmpty()) {
            throw new RuntimeException("No product found with keyword: " + keyword);
        }

        // Find the least expensive
        int minPrice = Integer.MAX_VALUE;
        int index = -1;
        for (int i = 0; i < products.size(); i++) {
            String priceText = products.get(i).getText().replaceAll("[^0-9]", "");
            int price = Integer.parseInt(priceText);
            if (price < minPrice) {
                minPrice = price;
                index = i;
            }
        }

        // Click corresponding button
        buttons.get(index).click();
    }
    // Navigate to Cart page
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Cart')]")
        )).click();
    }
}
