package com.testing.assignment2;

import com.testing.assignment2.urls.HYRUrls;
import com.testing.assignment2.locators.HYRLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class HYR {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(HYRUrls.BASE_URL);

        handleDropdown(driver);
        printDropdownOptions(driver);

        driver.quit();
    }

    static void handleDropdown(WebDriver driver) {

        WebElement dropdownElement =
                driver.findElement(HYRLocators.COURSE_DROPDOWN);

        Select select = new Select(dropdownElement);

        select.selectByVisibleText("Java");
        System.out.println("Selected by Visible Text ");

        select.selectByValue("net");
        System.out.println("Selected by Value ");

        select.selectByIndex(2);
        System.out.println("Selected by Index ");
    }

    static void printDropdownOptions(WebDriver driver) {

        WebElement dropdownElement =
                driver.findElement(HYRLocators.COURSE_DROPDOWN);

        Select select = new Select(dropdownElement);

        List<WebElement> options = select.getOptions();

        System.out.println("\nDropdown Options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }
    }
}