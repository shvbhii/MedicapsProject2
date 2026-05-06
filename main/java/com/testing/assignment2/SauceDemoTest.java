package com.testing.assignment2;

import com.testing.assignment2.locators.SauceDemoTestLocators;
import com.testing.assignment2.urls.SauceDemoTestUrls;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get(SauceDemoTestUrls.BASE_URL);

        driver.findElement(SauceDemoTestLocators.USERNAME)
                .sendKeys("standard_user");

        driver.findElement(SauceDemoTestLocators.PASSWORD)
                .sendKeys("secret_sauce");

        driver.findElement(SauceDemoTestLocators.LOGIN_BUTTON)
                .click();

        verifyInventoryPage(driver);

        browserNavigation(driver);

        driver.quit();
    }

    static void verifyInventoryPage(WebDriver driver) {

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("inventory")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
    }

    static void browserNavigation(WebDriver driver) {

        driver.navigate().back();
        System.out.println("Navigated Back");

        driver.navigate().forward();
        System.out.println("Navigated Forward");

        driver.navigate().refresh();
        System.out.println("Page Refreshed");
    }
}