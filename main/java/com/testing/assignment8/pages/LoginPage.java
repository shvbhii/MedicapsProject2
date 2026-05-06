package com.testing.assignment8.pages;

import com.testing.assignment8.hooks.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver = DriverFactory.getDriver();

    By emailField = By.id("Email");
    By passwordField = By.id("Password");
    By loginBtn = By.cssSelector("input.login-button");
    By errorMessage = By.cssSelector(".validation-summary-errors");

    public boolean isAt(){

        return driver.getTitle().contains("Login");
    }

    public LoginPage enterUsername(String username){

        driver.findElement(emailField).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password){

        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    public void clickLogin(){

        driver.findElement(loginBtn).click();
    }

    public boolean isErrorDisplayed(){

        return driver.findElement(errorMessage).isDisplayed();
    }
}