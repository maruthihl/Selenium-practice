package com.example.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class AmazonMobileAddToCart {

    public static void main(String[] args) {
        // Set up ChromeDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // Go to Amazon
            driver.get("https://www.amazon.in/");

            // Search for mobile phone
            WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")));
            searchBox.sendKeys("mobile phone");
            driver.findElement(By.id("nav-search-submit-button")).click();

            // Wait for results to load and collect product links
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.s-main-slot")));

            List<WebElement> results = driver.findElements(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']"));
            
            if (results.size() >= 5) {
                // Click the 5th item (index 4)
                WebElement fifthItem = results.get(4).findElement(By.cssSelector("h2 a"));
                String productLink = fifthItem.getAttribute("href");
                driver.get(productLink);

                // Wait for "Add to Cart" button and click it
                WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
                addToCartBtn.click();

                System.out.println("5th item added to cart successfully.");
            } else {
                System.out.println("Less than 5 results found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Optional: Close the browser
            // driver.quit();
        }
    }
}
