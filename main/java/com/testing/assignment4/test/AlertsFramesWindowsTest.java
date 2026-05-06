package com.testing.assignment4.test;

import com.testing.assignment4.locators.AlertsFramesWindowsLocators;
import com.testing.assignment4.urls.AlertsFramesWindowsUrls;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;
import java.util.logging.Logger;
public class AlertsFramesWindowsTest {

    private static final Logger logger =
            Logger.getLogger(AlertsFramesWindowsTest.class.getName());

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            handleAlerts(driver);
            handleFrames(driver);
            handleWindows(driver);

        } catch (Exception e) {

            logger.severe("Test failed: " + e.getMessage());
            e.printStackTrace();

        } finally {

            if (driver != null) {
                driver.quit();
                logger.info("Driver closed successfully.");
            }
        }
    }

    // Alerts

    private static void handleAlerts(WebDriver driver) {

        driver.get(AlertsFramesWindowsUrls.ALERTS);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        // simple alert
        driver.findElement(AlertsFramesWindowsLocators.SIMPLE_ALERT_BTN).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        logger.info("Simple alert handled.");

        // timed alert
        driver.findElement(AlertsFramesWindowsLocators.TIMED_ALERT_BTN).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        logger.info("Timed alert handled.");

        // confirm alert
        driver.findElement(AlertsFramesWindowsLocators.CONFIRM_ALERT_BTN).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().dismiss();
        logger.info("Confirm alert dismissed.");

        // prompt alert
        driver.findElement(AlertsFramesWindowsLocators.PROMPT_ALERT_BTN).click();
        wait.until(ExpectedConditions.alertIsPresent());

        Alert prompt = driver.switchTo().alert();
        String inputText = "SeleniumTest";
        prompt.sendKeys(inputText);
        prompt.accept();

        String result =
                driver.findElement(AlertsFramesWindowsLocators.PROMPT_RESULT)
                        .getText();

        if (!result.contains(inputText)) {
            throw new RuntimeException("Prompt validation failed.");
        }

        logger.info("Prompt alert validated successfully.");
    }

    // Frames

    private static void handleFrames(WebDriver driver) {

        driver.get(AlertsFramesWindowsUrls.FRAMES);

        // Frame 1
        driver.switchTo().frame(
                driver.findElement(AlertsFramesWindowsLocators.FRAME1));

        String frame1Text =
                driver.findElement(AlertsFramesWindowsLocators.FRAME_HEADING)
                        .getText();

        if (!frame1Text.contains("This is a sample page")) {
            throw new RuntimeException("Frame1 validation failed.");
        }

        logger.info("Frame1 validated.");

        driver.switchTo().defaultContent();

        // Frame 2
        driver.switchTo().frame(
                driver.findElement(AlertsFramesWindowsLocators.FRAME2));

        String frame2Text =
                driver.findElement(AlertsFramesWindowsLocators.FRAME_HEADING)
                        .getText();

        if (!frame2Text.contains("This is a sample page")) {
            throw new RuntimeException("Frame2 validation failed.");
        }

        logger.info("Frame2 validated.");

        driver.switchTo().defaultContent();
    }

    //  Windows

    private static void handleWindows(WebDriver driver) {

        driver.get(AlertsFramesWindowsUrls.WINDOWS);

        String parentWindow = driver.getWindowHandle();

        driver.findElement(AlertsFramesWindowsLocators.NEW_TAB_BTN).click();

        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        String childText =
                driver.findElement(AlertsFramesWindowsLocators.CHILD_TEXT)
                        .getText();

        if (!childText.contains("This is a sample page")) {
            throw new RuntimeException("Child window validation failed.");
        }

        logger.info("Child window validated.");

        driver.close(); // Close child only

        driver.switchTo().window(parentWindow);

        if (!driver.getCurrentUrl()
                .equals(AlertsFramesWindowsUrls.WINDOWS)) {

            throw new RuntimeException("Parent window validation failed.");
        }

        logger.info("Returned to parent window successfully.");
    }
}