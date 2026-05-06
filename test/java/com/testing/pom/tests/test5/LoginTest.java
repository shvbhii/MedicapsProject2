package com.testing.pom.tests.test5;

import com.testing.pom.data5.Credentials;
import com.testing.pom.pages.pages5.LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.*;

import java.time.Duration;

public class LoginTest {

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

        Credentials user = new Credentials("student", "password123");

        loginPage.loginAs(user);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}