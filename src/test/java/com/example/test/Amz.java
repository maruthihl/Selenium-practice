package com.example.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Amz {
    public static void main(String[] args) {
        // Set path to your WebDriver executable if not on PATH
        // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // 1. Open Amazon (adjust region if needed, e.g., amazon.in, amazon.co.uk)
            driver.get("https://www.amazon.com/");

            // 2. Accept cookies / close modal if present (optional)
            // This step may vary by region; you can add a conditional close if exists
            try {
                WebElement acceptCookies = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@aria-label, 'Accept')]"))
                );
                acceptCookies.click();
            } catch (Exception e) {
                // Ignore if no cookie banner
            }

            // 3. Locate the search box and enter "mobile phone"
            WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox"))
            );
            searchBox.clear();
            searchBox.sendKeys("mobile phone");

            // 4. Submit the search
            WebElement searchBtn = driver.findElement(By.id("nav-search-submit-button"));
            searchBtn.click();

            // 5. Wait for search results to load and get the list of product results
            // Amazon uses dynamic content; adjust selectors as needed
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']")));

            List<WebElement> results = driver.findElements(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']"));

            if (results.size() < 5) {
                System.out.println("Less than 5 results found. Found: " + results.size());
                return;
            }

            // 6. Click on the 5th product (index 4)
            WebElement fifthResult = results.get(4);

            // Some results have the link inside an <a> tag; ensure we click the product link
            WebElement productLink = fifthResult.findElement(By.cssSelector("h2 a"));

            // Open the product page in the same tab
            productLink.click();

            // 7. On product page, click "Add to Cart"
            // Wait for the "Add to Cart" button to be clickable
            WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button"))
            );
            addToCartBtn.click();

            // Optional: verify item added to cart by checking cart count or cart page
            // E.g., wait for mini cart or toast/confirmation
            // This can be region-specific and may require additional selectors

            System.out.println("Added 5th product to cart (or attempted).");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser after a short delay to observe result (optional)
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ie) {
                // ignore
            }
            driver.quit();
        }
    }
}