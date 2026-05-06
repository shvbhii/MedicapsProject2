package com.testing.assignment3.test;

import com.testing.assignment3.locators.DropdownLocators;
import com.testing.assignment3.urls.DropdownUrls;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DropdownTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        testInternetDropdown(driver);
        testDemoQaDropdowns(driver);

        driver.quit();
    }


    private static void testInternetDropdown(WebDriver driver) {

        driver.get(DropdownUrls.INTERNET_DROPDOWN);

        WebElement dropdownElement =
                driver.findElement(DropdownLocators.SIMPLE_DROPDOWN);

        Select dropdown = new Select(dropdownElement);

        dropdown.selectByVisibleText("Option 1");

        assertCondition(
                dropdown.getFirstSelectedOption().getText().equals("Option 1"),
                "Option 1 selection failed"
        );

        System.out.println("Option 1 validated");

        dropdown.selectByValue("2");

        assertCondition(
                dropdown.getFirstSelectedOption().getText().equals("Option 2"),
                "Option 2 selection failed"
        );

        System.out.println("Option 2 validated ");
    }

    private static void testDemoQaDropdowns(WebDriver driver) {

        driver.get(DropdownUrls.DEMOQA_SELECT_MENU);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0, 400);");

        Select oldStyle =
                new Select(driver.findElement(DropdownLocators.OLD_STYLE_SELECT));

        oldStyle.selectByIndex(2);

        assertCondition(
                oldStyle.getFirstSelectedOption().getText().equals("Green"),
                "Green selection failed"
        );

        System.out.println("Old Style Select validated ");

        Select multiSelect =
                new Select(driver.findElement(DropdownLocators.MULTI_SELECT));

        multiSelect.selectByVisibleText("Volvo");
        multiSelect.selectByVisibleText("Audi");

        List<WebElement> selectedOptions =
                multiSelect.getAllSelectedOptions();

        boolean volvoSelected = false;
        boolean audiSelected = false;

        for (WebElement option : selectedOptions) {

            String text = option.getText();

            if (text.equals("Volvo"))
                volvoSelected = true;

            if (text.equals("Audi"))
                audiSelected = true;
        }

        assertCondition(
                volvoSelected && audiSelected,
                "Multi-select validation failed"
        );

        System.out.println("Multi Select validated");
    }


    private static void assertCondition(boolean condition, String message) {

        if (!condition) {
            throw new RuntimeException("ASSERTION FAILED " + message);
        }
    }
}