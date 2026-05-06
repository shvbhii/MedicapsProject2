package com.testing.assignment9.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By nameField = By.id("ap_customer_name");
    private By mobileField = By.id("ap_phone_number");
    private By passwordField = By.id("ap_password");
    private By continueBtn = By.id("continue");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillRegistrationDetails(String name, String mobile, String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys("Shubhi Sharma");
        driver.findElement(mobileField).sendKeys("6266545208");
        driver.findElement(passwordField).sendKeys("shubhi123");
        driver.findElement(continueBtn).click();
    }
}