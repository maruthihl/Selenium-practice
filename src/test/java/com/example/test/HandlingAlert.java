package com.example.test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;
public class HandlingAlert 
{
    public static void main(String[] args) 
    {
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://the-internet.herokuapp.com/javascript_alerts");
       //impicit wait till the web page is loaded
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
       WebElement simpleAlert = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
       simpleAlert.click();
       wait.until(ExpectedConditions.alertIsPresent());
       //switch to alert
       Alert alert1 = driver.switchTo().alert();
       String alertText=alert1.getText();
       System.out.println("Alert text is: "+alertText);
       alert1.accept();
    }
    
}
