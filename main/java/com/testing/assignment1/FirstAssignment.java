package com.testing.assignment1;

import com.testing.utils.JsonUtils;
import com.testing.utils.LocatorFactory;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.*;
import org.json.JSONObject;

import java.time.Duration;
import java.util.*;

public class FirstAssignment {


    static final JSONObject CONFIG =
            JsonUtils.readJson("config.json");

    static final JSONObject LOCATORS =
            JsonUtils.readJson("locators.json");

    static final int WAIT_TIME =
            CONFIG.getInt("waitTime");

    public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(WAIT_TIME));

        driver.get(CONFIG.getString("baseUrl"));

        validateTitle(driver);
        negativeLogin(driver);
        positiveLogin(driver);
        checkBoxAndDropDown(driver);
        numberOfButtons(driver);

        driver.quit();
    }

    static void validateTitle(WebDriver driver) {

        if (driver.getTitle().contains("Login")) {
            System.out.println("Title Validated");
        } else {
            System.out.println("Title Validation Failed");
        }
    }

    static void negativeLogin(WebDriver driver) {

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "username"))
                .sendKeys("wrongUser");

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "password"))
                .sendKeys("wrongPass");

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "signInBtn"))
                .click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));

        WebElement error =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        LocatorFactory.getLocator(LOCATORS, "errorMessage")));

        if (error.isDisplayed()) {
            System.out.println("Negative Login Passed");
        }
    }

    static void positiveLogin(WebDriver driver) {

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "username"))
                .clear();

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "username"))
                .sendKeys(CONFIG.getString("validUsername"));

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "password"))
                .clear();

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "password"))
                .sendKeys(CONFIG.getString("validPassword"));

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "signInBtn"))
                .click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));

        wait.until(ExpectedConditions.urlContains("shop"));

        System.out.println("Positive Login Passed");

        driver.navigate().back();
    }

    static void checkBoxAndDropDown(WebDriver driver) {

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "userRadio"))
                .click();

        driver.findElement(LocatorFactory.getLocator(LOCATORS, "okayBtn"))
                .click();

        WebElement checkbox =
                driver.findElement(LocatorFactory.getLocator(LOCATORS, "termsCheckbox"));

        checkbox.click();

        if (checkbox.isSelected()) {
            System.out.println("Checkbox Selected");
        }

        Select select =
                new Select(driver.findElement(
                        LocatorFactory.getLocator(LOCATORS, "dropdown")));

        System.out.println("Dropdown Options:");

        for (WebElement option : select.getOptions()) {
            System.out.println(option.getText());
        }

        select.selectByVisibleText("Consultant");
    }

    static void numberOfButtons(WebDriver driver) {

        List<WebElement> buttons = driver.findElements(By.tagName("button"));

        System.out.println("Buttons Count: " + buttons.size());

        for (WebElement btn : buttons) {
            System.out.println(btn.getText());
        }



    }
}