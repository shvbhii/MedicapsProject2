package com.testing.assignment3.test;

import com.testing.assignment3.urls.WaitsUrls;
import com.testing.assignment3.locators.WaitsLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitsTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(2));

        testDynamicControls(driver);
        testDynamicLoading(driver);

        driver.quit();
    }

    private static void testDynamicControls(WebDriver driver) {

        driver.get(WaitsUrls.DYNAMIC_CONTROLS);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement checkbox =
                driver.findElement(WaitsLocators.CHECKBOX);

        driver.findElement(WaitsLocators.REMOVE_BUTTON).click();

        wait.until(ExpectedConditions.stalenessOf(checkbox));

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                WaitsLocators.MESSAGE, "It's gone!"));

        System.out.println("Checkbox removal validated ");


// 🔥 CRITICAL → Wait until button becomes ADD
        WebElement addButton =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Add']")));

        addButton.click();

        WebElement newCheckbox =
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        WaitsLocators.CHECKBOX));

        wait.until(ExpectedConditions.elementToBeClickable(newCheckbox));

        assertCondition(newCheckbox.isDisplayed(),
                "Checkbox did not reappear");

        System.out.println("Checkbox reappearance validated");

        driver.findElement(WaitsLocators.ENABLE_BUTTON).click();

        WebElement inputField =
                wait.until(ExpectedConditions.elementToBeClickable(
                        WaitsLocators.INPUT_FIELD));

        inputField.sendKeys("Selenium Waits ");

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                WaitsLocators.MESSAGE, "It's enabled!"));

        System.out.println("Input enable validated ✅");
    }

    private static void testDynamicLoading(WebDriver driver) {

        driver.get(WaitsUrls.DYNAMIC_LOADING);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(WaitsLocators.START_BUTTON).click();

        WebElement helloWorld =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        WaitsLocators.HELLO_WORLD));

        assertCondition(helloWorld.getText().equals("Hello World!"),
                "Hello World text mismatch");

        System.out.println("Dynamic loading validated");
    }

    private static void assertCondition(boolean condition, String message) {

        if (!condition) {
            throw new RuntimeException("ASSERTION FAILED " + message);
        }
    }

    private static void safeClick(WebDriver driver, By locator) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement element =
                wait.until(ExpectedConditions.presenceOfElementLocated(locator));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

        wait.until(ExpectedConditions.elementToBeClickable(element));

        try {
            element.click();
        }
        catch (ElementClickInterceptedException e) {

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);

            System.out.println("JS fallback click used ");
        }
    }
}