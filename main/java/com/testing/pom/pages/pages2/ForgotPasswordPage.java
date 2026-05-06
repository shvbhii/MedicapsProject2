package com.testing.pom.pages.pages2;

import com.testing.pom.pages.pages1.HomePage;
import com.testing.pom.pages.pages1.LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ForgotPasswordPage {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://practice-login-page-for-test-automation.onrender.com/practice-test-login/");
    }

    @Test
    public void verifyLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("student");
        loginPage.enterPassword("Password123");
        loginPage.clickLogin();

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isLoginSuccessful());
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}