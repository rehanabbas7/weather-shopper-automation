package com.automation.ui;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.automation.pages.CartPage;
import com.automation.pages.HomePage;
import com.automation.pages.MoisturizersPage;
import com.automation.pages.SunscreensPage;

public class WeatherShopperTest {

    @Test
    public void weatherShopperEndToEndTest() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // 1. Open Home Page
            HomePage homePage = new HomePage(driver);
            homePage.openApplication();

            // 2. Get current temperature
            int temperature = homePage.getCurrentTemperature();

            // 3. Navigate based on temperature
            homePage.navigateBasedOnTemperature(temperature);

            // 4. Moisturizers scenario
            if (temperature < 19) {
                MoisturizersPage moisturizersPage = new MoisturizersPage(driver);
                moisturizersPage.addLeastExpensiveProduct("Aloe");
                moisturizersPage.addLeastExpensiveProduct("Almond");
                moisturizersPage.goToCart();

                // Proceed to Cart and Payment
                CartPage cartPage = new CartPage(driver);
                cartPage.verifyItemsInCart(2); // verify 2 items
                cartPage.proceedToCheckoutAndPay("test@example.com",
                	    "4242 4242 4242 4242",
                "1230",
                "123",
                "12345");
               // cartPage.verifyPaymentSuccess();

            // 5. Sunscreens scenario
            } else if (temperature > 34) {
                SunscreensPage sunscreensPage = new SunscreensPage(driver);
                sunscreensPage.addLeastExpensiveProduct("SPF-50");
                sunscreensPage.addLeastExpensiveProduct("SPF-30");
                sunscreensPage.goToCart();

                // Proceed to Cart and Payment
                CartPage cartPage = new CartPage(driver);
                cartPage.verifyItemsInCart(2); // verify 2 items
                cartPage.proceedToCheckoutAndPay("test@example.com",
                	    "4242424242424242",
                "1230",
                "123",
                "12345");
                //cartPage.verifyPaymentSuccess();
                cartPage.verifyStripeCheckoutOpened();
            }

        } finally {
            // 6. Close browser
            driver.quit();
        }
    }
}
