package com.example.test;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonMob
{
    public static void main(String[] args) 
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
      WebElement searchField= driver.findElement(By.id("twotabsearchtextbox"));
      searchField.sendKeys("mobile phone");
     // driver.findElement(By.id("nav-search-submit-button")).click();
      driver.findElement(By.id("nav-search-submit-button")).click();
      try {
      List<WebElement>searchResult=  driver.findElements(By.xpath("//div[@data-component-type='s-search-result']"));
      if (searchResult.size()>=5) 
      {
        WebElement fifthElement=searchResult.get(4);
        fifthElement.click();
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
      } else 
      {
        System.out.println("Less than 5 results found.");
      }
      } catch (Exception e) {
        // TODO: handle exception
        e.printStackTrace();
      }
    }
}

