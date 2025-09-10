package com.example.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.example.page.LoginPage;


public class LoginTest
{
    WebDriver driver;
    @BeforeMethod
    public void setup()
    {
        // Setup code here
         driver = new ChromeDriver();  
         driver.manage().window().maximize();
         driver.get("https://www.saucedemo.com/");
    }
    @Test
    public void testLogin()
    {
        // Test code here
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();


        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        String actualUrl = driver.getCurrentUrl();      
        assert actualUrl.equals(expectedUrl) : "Login failed or URL mismatch!";
        System.out.println("Login successful and URL verified.");
        
        
    }
    @AfterMethod
    public void teardown()
    {
        // Teardown code here
        driver.quit();
    }
}
