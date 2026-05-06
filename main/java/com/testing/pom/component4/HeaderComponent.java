package com.testing.pom.component4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderComponent {

    private WebDriver driver;

    public HeaderComponent(WebDriver driver) {
        this.driver = driver;
    }

    private By userMenu = By.cssSelector(".user-menu");
    private By logoutLink = By.cssSelector("[data-test='logout']");

    public void openUserMenu() {
        driver.findElement(userMenu).click();
    }

    public void logout() {
        openUserMenu();
        driver.findElement(logoutLink).click();
    }
}