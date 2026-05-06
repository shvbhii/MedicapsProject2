package com.testing.assignment3.test;

import com.testing.assignment3.urls.NavigationUrls;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import com.testing.assignment3.locators.NavigationLocators;

import java.time.Duration;
import java.util.Set;

public class NavigationTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        testNavigation(driver);
        testWindowHandling(driver);

        driver.quit();
    }


    private static void testNavigation(WebDriver driver) {

        driver.get(NavigationUrls.HOME);

        assertCondition(driver.getTitle().contains("Internet"),
                "Home page title validation failed");

        driver.navigate().to(NavigationUrls.STATUS_CODES);

        assertCondition(driver.getCurrentUrl().contains("status_codes"),
                "Navigation to Status Codes failed");

        String statusTitle = driver.getTitle();

        driver.navigate().back();

        assertCondition(driver.getCurrentUrl().equals(NavigationUrls.HOME),
                "Back navigation failed");

        driver.navigate().forward();

        assertCondition(driver.getTitle().equals(statusTitle),
                "Forward navigation failed");

        driver.navigate().refresh();

        assertCondition(driver.getTitle().equals(statusTitle),
                "Refresh validation failed");

        System.out.println("Navigation validations PASSED");
    }

    private static void testWindowHandling(WebDriver driver) {

        driver.navigate().to(NavigationUrls.WINDOWS);

        driver.findElement(NavigationLocators.CLICK_HERE_BUTTON)
                .click();

        String parentHandle = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {

            if (!handle.equals(parentHandle)) {

                driver.switchTo().window(handle);

                String headerText =
                        driver.findElement(NavigationLocators.CHILD_HEADER)
                                .getText();

                assertCondition(headerText.equals("New Window"),
                        "Child window validation failed");

                System.out.println("Child window validated");

                driver.close();

                break;
            }
        }

        driver.switchTo().window(parentHandle);

        assertCondition(driver.getTitle().contains("Internet"),
                "Session did not continue in parent");

        System.out.println("Returned to parent window");
    }

    private static void assertCondition(boolean condition, String message) {

        if (!condition) {
            throw new RuntimeException("ASSERTION FAILED " + message);
        }
    }
}