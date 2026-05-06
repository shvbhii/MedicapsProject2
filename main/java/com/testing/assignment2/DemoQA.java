package com.testing.assignment2;

import com.testing.assignment2.locators.DemoQALocators;
import com.testing.assignment2.urls.DemoQAUrls;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQA {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(DemoQAUrls.BASE_URL);

        fillForm(driver);
        selectGender(driver);
        selectHobbies(driver);
        submitForm(driver);
        verifyModal(driver);

        driver.quit();
    }

    static void fillForm(WebDriver driver) {

        driver.findElement(DemoQALocators.FIRST_NAME)
                .sendKeys("Shubhi");

        driver.findElement(DemoQALocators.LAST_NAME)
                .sendKeys("Sharma");

        driver.findElement(DemoQALocators.EMAIL)
                .sendKeys("shubhi@email.com");

        System.out.println("Input fields filled ");
    }

    static void selectGender(WebDriver driver) {

        driver.findElement(DemoQALocators.GENDER_FEMALE)
                .click();

        System.out.println("Gender selected");
    }

    static void selectHobbies(WebDriver driver) {

        driver.findElement(DemoQALocators.HOBBY_SPORTS).click();
        driver.findElement(DemoQALocators.HOBBY_READING).click();

        System.out.println("Hobbies selected ");
    }

    static void submitForm(WebDriver driver) {

        WebElement submit =
                driver.findElement(DemoQALocators.SUBMIT_BUTTON);

        // Scroll
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", submit);

        submit.click();

        System.out.println("Form submitted");
    }

    static void verifyModal(WebDriver driver) {

        WebElement modal =
                driver.findElement(DemoQALocators.CONFIRMATION_MODAL);

        if (modal.isDisplayed()) {
            System.out.println("Confirmation Modal Appeared ");
        } else {
            System.out.println("Modal NOT Appeared ");
        }
    }
}