package com.testing.assignment2;

import com.testing.assignment2.urls.WaitsUrls;
import com.testing.assignment2.locators.WaitsLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitsTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Implicit Wait
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        testDynamicLoading(driver);
        testDynamicControls(driver);
        testProgressBar(driver);

        driver.quit();
    }

    static void testDynamicLoading(WebDriver driver) {

        driver.get(WaitsUrls.DYNAMIC_LOADING);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        // Wait
        WebElement startBtn =
                wait.until(ExpectedConditions.elementToBeClickable(
                        WaitsLocators.START_BUTTON));

        startBtn.click();
        System.out.println("Start button clicked");

        // Wait for Hello World
        WebElement helloText =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        WaitsLocators.HELLO_WORLD_TEXT));

        if (helloText.isDisplayed()) {
            System.out.println("Dynamic Text Appeared");
        }
    }


    static void testDynamicControls(WebDriver driver) {

        driver.get(WaitsUrls.DYNAMIC_CONTROLS);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement inputField =
                driver.findElement(WaitsLocators.INPUT_FIELD);

        driver.findElement(WaitsLocators.ENABLE_BUTTON).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                WaitsLocators.INPUT_FIELD));

        System.out.println("Input Enabled");

        driver.findElement(WaitsLocators.DISABLE_BUTTON).click();

        // Wait until input disabled
        wait.until(ExpectedConditions.not(
                ExpectedConditions.elementToBeClickable(
                        WaitsLocators.INPUT_FIELD)));

        System.out.println("Input Disabled");
    }


    static void testProgressBar(WebDriver driver) {

        driver.get(WaitsUrls.PROGRESS_BAR);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(WaitsLocators.START_PROGRESS_BUTTON).click();

        // Wait for progress completion
        wait.until(ExpectedConditions.attributeToBe(
                WaitsLocators.PROGRESS_BAR,
                "aria-valuenow",
                "100"));

        System.out.println("Progress Bar Completed");

        String progressValue =
                driver.findElement(WaitsLocators.PROGRESS_BAR)
                        .getAttribute("aria-valuenow");

        if (progressValue.equals("100")) {
            System.out.println("Final UI State Validated");
        }
    }
}