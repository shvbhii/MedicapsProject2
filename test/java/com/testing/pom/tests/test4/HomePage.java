package com.testing.pom.tests.test4;

import com.testing.pom.component4.HeaderComponent;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;
    private HeaderComponent header;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.header = new HeaderComponent(driver);
    }

    public HeaderComponent header() {
        return header;
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}