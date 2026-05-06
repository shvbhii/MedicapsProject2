package com.testing.pom.pages.pages3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicMessagePage {

    private WebDriver driver;

    public DynamicMessagePage(WebDriver driver) {
        this.driver = driver;
    }

    private By startButton = By.id("start");
    private By messageText = By.id("message");

    public void clickStart() {
        driver.findElement(startButton).click();
    }

    public String getStartMessage() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(messageText)
        ).getText();
    }
}