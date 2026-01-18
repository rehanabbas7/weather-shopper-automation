package com.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SunscreensPage extends BasePage {

    public SunscreensPage(WebDriver driver) {
        super(driver);
    }

    // Add least expensive sunscreen by SPF
    public void addLeastExpensiveProduct(String spfKeyword) {
        // Get all product containers
        List<WebElement> products = driver.findElements(By.cssSelector(".text-center.col-4"));

        int minPrice = Integer.MAX_VALUE;
        WebElement cheapestProduct = null;

        for (WebElement product : products) {
            String name = product.findElement(By.tagName("p")).getText();
            if (name.contains(spfKeyword)) {
                String priceText = product.findElements(By.tagName("p")).get(1).getText(); // "Price: 250"
                int price = Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
                if (price < minPrice) {
                    minPrice = price;
                    cheapestProduct = product;
                }
            }
        }

        if (cheapestProduct != null) {
            cheapestProduct.findElement(By.tagName("button")).click();
        } else {
            throw new RuntimeException("No sunscreen found with SPF: " + spfKeyword);
        }
    }

    // Go to cart
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Cart')]")
        )).click();
    }
}
