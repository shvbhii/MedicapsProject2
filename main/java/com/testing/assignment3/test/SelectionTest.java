package com.testing.assignment3.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import com.testing.assignment3.locators.SelectionLocators;
import com.testing.assignment3.urls.SelectionUrls;

import java.time.Duration;
import java.util.List;

public class SelectionTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        testRadioButtons(driver);
        testCheckboxTree(driver);

        driver.quit();
    }

    private static void testRadioButtons(WebDriver driver) {

        driver.get(SelectionUrls.RADIO);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement yesRadio =
                wait.until(ExpectedConditions.elementToBeClickable(
                        SelectionLocators.YES_RADIO));

        yesRadio.click();

        String result =
                driver.findElement(SelectionLocators.RESULT_TEXT)
                        .getText();

        assertCondition(result.equals("Yes"),
                "YES radio validation failed");

        System.out.println("YES radio validated ");

        WebElement noRadio =
                driver.findElement(SelectionLocators.NO_RADIO);

        assertCondition(!noRadio.isEnabled(),
                "NO radio should be disabled");

        assertCondition(!noRadio.isSelected(),
                "Disabled radio got selected ");

        System.out.println("Disabled NO radio handled correctly ");
    }

    private static void testCheckboxTree(WebDriver driver) {

        driver.get(SelectionUrls.CHECKBOX);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                SelectionLocators.HOME_EXPAND)).click();

        System.out.println("Tree expanded");

        wait.until(ExpectedConditions.elementToBeClickable(
                SelectionLocators.DESKTOP_CHECKBOX)).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                SelectionLocators.DOCUMENTS_CHECKBOX)).click();

        System.out.println("Checkboxes selected");

        List<WebElement> results =
                driver.findElements(SelectionLocators.RESULT_TAGS);

        boolean desktopFound = false;
        boolean documentsFound = false;

        for (WebElement result : results) {

            String text = result.getText().toLowerCase();

            if (text.contains("desktop"))
                desktopFound = true;

            if (text.contains("documents"))
                documentsFound = true;
        }

        assertCondition(desktopFound && documentsFound,
                "Checkbox selection validation failed");

        System.out.println("Checkbox tree validated ");
    }

    private static void assertCondition(boolean condition, String message) {

        if (!condition) {
            throw new RuntimeException("ASSERTION FAILED " + message);
        }
    }
}