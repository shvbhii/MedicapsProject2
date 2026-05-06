package com.testing.assignment4.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import com.testing.assignment4.locators.MouseActionsLocators;
import com.testing.assignment4.urls.MouseActionsUrls;

import java.time.Duration;
import java.util.logging.Logger;

public class MouseActionsTest {

    private static final Logger logger =
            Logger.getLogger(MouseActionsTest.class.getName());

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            performMouseClicks(driver);
            performHoverActions(driver);
            performKeyboardActions(driver);

        } catch (Exception e) {

            logger.severe("Test failed: " + e.getMessage());
            e.printStackTrace();

        } finally {

            if (driver != null) {
                driver.quit();
                logger.info("Driver closed successfully.");
            }
        }
    }

    // mouse click actions

    private static void performMouseClicks(WebDriver driver) {

        driver.get(MouseActionsUrls.BUTTONS);

        Actions actions = new Actions(driver);

        // double Click
        WebElement doubleBtn =
                driver.findElement(MouseActionsLocators.DOUBLE_CLICK_BTN);

        actions.doubleClick(doubleBtn).perform();

        String doubleMsg =
                driver.findElement(MouseActionsLocators.DOUBLE_CLICK_MSG)
                        .getText();

        if (!doubleMsg.contains("You have done a double click")) {
            throw new RuntimeException("Double click validation failed.");
        }

        logger.info("Double click validated.");

        // right Click
        WebElement rightBtn =
                driver.findElement(MouseActionsLocators.RIGHT_CLICK_BTN);

        actions.contextClick(rightBtn).perform();

        String rightMsg =
                driver.findElement(MouseActionsLocators.RIGHT_CLICK_MSG)
                        .getText();

        if (!rightMsg.contains("You have done a right click")) {
            throw new RuntimeException("Right click validation failed.");
        }

        logger.info("Right click validated.");

        // dynamic Click
        driver.findElement(MouseActionsLocators.DYNAMIC_CLICK_BTN).click();

        String dynamicMsg =
                driver.findElement(MouseActionsLocators.DYNAMIC_CLICK_MSG)
                        .getText();

        if (!dynamicMsg.contains("You have done a dynamic click")) {
            throw new RuntimeException("Dynamic click validation failed.");
        }

        logger.info("Dynamic click validated.");
    }

    // Hover actions

    private static void performHoverActions(WebDriver driver) {

        driver.get(MouseActionsUrls.MENU);

        Actions actions = new Actions(driver);

        WebElement mainItem2 =
                driver.findElement(MouseActionsLocators.MAIN_ITEM_2);

        WebElement subSubList =
                driver.findElement(MouseActionsLocators.SUB_SUB_LIST);

        WebElement subSubItem2 =
                driver.findElement(MouseActionsLocators.SUB_SUB_ITEM_2);

        actions.moveToElement(mainItem2)
                .moveToElement(subSubList)
                .moveToElement(subSubItem2)
                .perform();

        if (!subSubItem2.isDisplayed()) {
            throw new RuntimeException("Hover submenu validation failed.");
        }

        logger.info("Hover submenu validated successfully.");
    }

    // keyboard actions

    private static void performKeyboardActions(WebDriver driver) {

        driver.get(MouseActionsUrls.TEXTBOX);

        Actions actions = new Actions(driver);

        WebElement input =
                driver.findElement(MouseActionsLocators.FULL_NAME_INPUT);

        input.sendKeys("SeleniumAutomation");

        // CTRL + A
        actions.keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .perform();

        // CTRL + C
        actions.keyDown(Keys.CONTROL)
                .sendKeys("c")
                .keyUp(Keys.CONTROL)
                .perform();

        // CTRL + V
        actions.keyDown(Keys.CONTROL)
                .sendKeys("v")
                .keyUp(Keys.CONTROL)
                .perform();

        String finalText = input.getAttribute("value");

        if (!finalText.equals("SeleniumAutomationSeleniumAutomation")) {
            throw new RuntimeException("Keyboard copy-paste validation failed.");
        }

        logger.info("Keyboard actions validated successfully.");
    }
}