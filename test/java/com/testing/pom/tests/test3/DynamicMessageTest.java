package com.testing.pom.tests.test3;

import com.testing.pom.pages.pages3.DynamicMessagePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DynamicMessageTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(2));

        driver.get("https://practice-login-page-for-test-automation.onrender.com/practice-test-login/");
    }

    @Test
    public void verifyStartMessage() {

        DynamicMessagePage page = new DynamicMessagePage(driver);

        page.clickStart();

        String message = page.getStartMessage();

        Assert.assertEquals(message, "Hello World!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}