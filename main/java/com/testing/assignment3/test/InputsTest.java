package com.testing.assignment3.test;

import com.testing.assignment3.urls.InputsUrls;
import com.testing.assignment3.locators.InputsLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class InputsTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get(InputsUrls.TEXT_BOX);

        testValidSubmission(driver);
        testInvalidEmail(driver);
        testIdempotency(driver);

        driver.quit();
    }


    private static void testValidSubmission(WebDriver driver) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.visibilityOfElementLocated(InputsLocators.FULL_NAME));

        driver.findElement(InputsLocators.FULL_NAME)
                .sendKeys("Shubhi Sharma");

        driver.findElement(InputsLocators.EMAIL)
                .sendKeys("shubhi@email.com");

        driver.findElement(InputsLocators.CURRENT_ADDRESS)
                .sendKeys("Gurgaon, India");

        clickSubmit(driver);

        String outputName =
                driver.findElement(InputsLocators.OUTPUT_NAME).getText();

        String outputEmail =
                driver.findElement(InputsLocators.OUTPUT_EMAIL).getText();

        assertCondition(outputName.equals("Name:Shubhi Sharma"),
                "Name output mismatch");

        assertCondition(outputEmail.equals("Email:shubhi@email.com"),
                "Email output mismatch");

        System.out.println("Valid submission validated ");
    }

    private static void testInvalidEmail(WebDriver driver) {

        clearField(driver, InputsLocators.EMAIL);

        WebElement emailField =
                driver.findElement(InputsLocators.EMAIL);

        emailField.sendKeys("abc@");

        clickSubmit(driver);

        String validationMessage =
                emailField.getAttribute("validationMessage");

        assertCondition(validationMessage != null && !validationMessage.isEmpty(),
                "Invalid email validation FAILED");

        System.out.println("Invalid email validation PASSED ");
    }

    private static void testIdempotency(WebDriver driver) {

        clearField(driver, InputsLocators.EMAIL);

        driver.findElement(InputsLocators.EMAIL)
                .sendKeys("valid@email.com");

        String cssClass =
                driver.findElement(InputsLocators.EMAIL)
                        .getAttribute("class");

        assertCondition(!cssClass.contains("form-control is-invalid"),
                "Validation state did NOT reset");

        clickSubmit(driver);

        WebElement outputEmail =
                driver.findElement(InputsLocators.OUTPUT_EMAIL);

        assertCondition(outputEmail.isDisplayed(),
                "Success output missing");

        System.out.println("Idempotency validation PASSED ");
    }


    private static void clickSubmit(WebDriver driver) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement submit =
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        InputsLocators.SUBMIT_BUTTON));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "const rect = arguments[0].getBoundingClientRect();" +
                        "window.scrollBy(0, rect.top - window.innerHeight/2);",
                submit);

        wait.until(ExpectedConditions.elementToBeClickable(submit));

        try {
            submit.click();
        }
        catch (ElementClickInterceptedException e) {

            js.executeScript("arguments[0].click();", submit);

            System.out.println("JS Click fallback used ");
        }
    }

    private static void clearField(WebDriver driver, By locator) {

        WebElement element = driver.findElement(locator);
        element.clear();
    }

    private static void assertCondition(boolean condition, String message) {

        if (!condition) {
            throw new RuntimeException("ASSERTION FAILED " + message);
        }
    }
}