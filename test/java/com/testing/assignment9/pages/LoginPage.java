package com.testing.assignment9.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By emailField = By.id("ap_email_login");
    private By continueBtn = By.xpath("//input[@aria-labelledby='continue-announce']");;
    private By proceedBtn = By.xpath("//input[@aria-labelledby='intention-submit-button-announce']");;

    private By passwordField = By.id("ap_password");
    private By loginBtn = By.id("signInSubmit");
    private By errorAlert = By.xpath("//div[@id='auth-error-message-box']//span[@class='a-list-item']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public void clickProceed() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedBtn)).click();
    }


    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public String getErrorMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorAlert)).getText();
    }
}