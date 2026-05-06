package com.testing.pom.pages.pages1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By successMessage = By.id("success");

    public boolean isLoginSuccessful() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}