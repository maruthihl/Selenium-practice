package com.example.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingStaticDropDown
{
 public static void main(String[] args) {
    System.out.println("Handling Static DropDown");
    WebDriver driver = new ChromeDriver();
    driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    WebElement dropDown = driver.findElement(By.xpath("//select"));
    Select select = new Select(dropDown);
    String FirstSelected = select.getFirstSelectedOption().getText();
    System.out.println("Default selected country is "+FirstSelected);
    if (FirstSelected.equals("Afghanistan")) 
    {
         System.out.println("✅ Test Passed: Default selection is correct.");
    } else {
         System.out.println("❌ Test Failed : Default selection is Incorrect."+FirstSelected);
    }
 }
}
