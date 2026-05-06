package com.testing.assignment5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class GoogleSearchTest {

    private WebDriver driver;

    // runs before every @Test
    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://google.com");
    }

    // @Test

    @Test
    public void validateGoogleTitle() {

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Google"),
                "Google title validation failed!");
    }

    // runs after every @Test

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}