package com.example.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.example.workonPrograms.excelReading;

public class ParaBankLogin
 {
    WebDriver driver;

    @BeforeClass
    public void setup()
    {
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
    }
    @DataProvider(name="loginData")
    public Object[][] getData()
    {
       String filepath = "C:\\Users\\sgari\\Desktop\\java-maven\\myproject\\src\\TestData\\para_bank.xlsx";
       String sheetName = "Sheet1";
       return excelReading.readData(filepath, sheetName);
    }
    @Test(dataProvider  = "loginData")
    public void testLogin(String username, String password)
    {
        System.out.println("ParaBank Login Test");
        System.out.println("Username: "+username+" | Password: "+password);
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@type='submit']")).click();   
    }

    @AfterClass
    public void teardown()
    {
        driver.quit();
    }
    
}
