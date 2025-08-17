package com.webtester;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SimpleWebsiteTester {
    private WebDriver driver; // Declare a webdriver instance
    /*
    * This method will be used to test the website before each test method.
    * It sets up the browser driver and creates a new Chrome instance.
    **/

    @BeforeEach
    void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void testandcheckWbsite(){
        String url = "https://yopmail.com/";
        driver.get(url);
        System.out.println("Successfully navigated to " + url);
        String title = "YOPmail - Disposable Email Address - Anonymous and temporary inbox";
        String actualTitle = driver.getTitle();
        System.out.println("Actual title is " + actualTitle);
        assertEquals(title,actualTitle,"The page title is incorrect!");
    }

    @AfterEach
    void tearDown(){
        if (driver != null) {
            driver.quit();
        }
    }




}
