package com.example.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;


public class Flipcart 
{
    public static void main(String[] args) throws InterruptedException
     {
    WebDriver driver= new ChromeDriver();
    driver.get("https://www.flipkart.com/");
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    WebElement searchField=driver.findElement(By.xpath("//input[contains(@placeholder,\"Search for Products\")]"));
    searchField.sendKeys("mobile phones");
    searchField.sendKeys(Keys.ENTER);
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    try {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("cPHDOP")));
        System.out.println("Element found");
        try {
        List<WebElement>  searchResult= driver.findElements(By.cssSelector("div._75nlfW"));
        if (searchResult.size()>=5) 
        {
             WebElement fifthElement= searchResult.get(4);
             fifthElement.click();
            //driver.findElement(By.xpath("//button[text()='Add to cart']")).click();   
            System.out.println("All search results found");
            
        } else {
            System.out.println("Less than 5 results found.");
            
        }
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("search result not found");
        }
    } catch (Exception e) 
    {
        // TODO: handle exception
        System.out.println("Element not found");
    }
    Thread.sleep(3000);
    

   

    driver.quit();
    }
}
