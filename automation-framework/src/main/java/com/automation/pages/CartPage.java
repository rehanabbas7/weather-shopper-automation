package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    public void verifyItemsInCart(int expectedCount) {
        By cartItems = By.cssSelector("table.table tbody tr");

        wait.until(ExpectedConditions.numberOfElementsToBe(cartItems, expectedCount));

        int actualCount = driver.findElements(cartItems).size();

        if (actualCount != expectedCount) {
            throw new AssertionError(
                    "Expected " + expectedCount + " items in cart but found " + actualCount
            );
        }
    }

    public void proceedToCheckoutAndPay(
            String email,
            String cardNumber,
            String expDate,
            String cvc,
            String zip
    ) {

    	// Pay button
    	click(By.xpath("//span[contains(text(),'Pay with Card')]"));
    	
        // Wait for Stripe iframe to load
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe[src*='stripe']")
        ));
     // Email (outside iframe)
        type(By.id("email"), email);
        // Stripe creates multiple inner iframes
        List<WebElement> stripeFrames = driver.findElements(By.tagName("iframe"));

        for (WebElement frame : stripeFrames) {
            driver.switchTo().frame(frame);
            if (driver.findElements(By.name("cardnumber")).size() > 0) {
                driver.findElement(By.name("cardnumber")).sendKeys(cardNumber);
                driver.switchTo().parentFrame();
                break;
            }
            driver.switchTo().parentFrame();
        }

        for (WebElement frame : stripeFrames) {
            driver.switchTo().frame(frame);
            if (driver.findElements(By.name("exp-date")).size() > 0) {
                driver.findElement(By.name("exp-date")).sendKeys(expDate);
                driver.switchTo().parentFrame();
                break;
            }
            driver.switchTo().parentFrame();
        }

        for (WebElement frame : stripeFrames) {
            driver.switchTo().frame(frame);
            if (driver.findElements(By.name("cvc")).size() > 0) {
                driver.findElement(By.name("cvc")).sendKeys(cvc);
                driver.switchTo().parentFrame();
                break;
            }
            driver.switchTo().parentFrame();
        }

        for (WebElement frame : stripeFrames) {
            driver.switchTo().frame(frame);
            if (driver.findElements(By.name("postal")).size() > 0) {
                driver.findElement(By.name("postal")).sendKeys(zip);
                driver.switchTo().parentFrame();
                break;
            }
            driver.switchTo().parentFrame();
        }

        driver.switchTo().defaultContent();

        
        
    }
    //public void verifyPaymentSuccess() {
  //      By successMessage = By.xpath("//*[contains(text(),'Payment successful')]");

    //    wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
   // }
    public void verifyStripeCheckoutOpened() {
        By stripeFrame = By.cssSelector("iframe[name*='stripe']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(stripeFrame));
    }

}
