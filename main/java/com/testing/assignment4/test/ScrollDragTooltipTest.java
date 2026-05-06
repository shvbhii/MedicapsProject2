package com.testing.assignment4.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import com.testing.assignment4.urls.ScrollDragTooltipUrls;
import com.testing.assignment4.locators.ScrollDragTooltipLocators;

import java.time.Duration;
import java.util.logging.Logger;

public class ScrollDragTooltipTest {

    private static final Logger logger =
            Logger.getLogger(ScrollDragTooltipTest.class.getName());

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            performScrolling(driver);
            performDragAndDrop(driver);
            performTooltips(driver);
            performAdvancedDragDrop(driver);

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


    //Scrolling


    private static void performScrolling(WebDriver driver) {

        driver.get(ScrollDragTooltipUrls.HOME);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // window.scrollBy
        js.executeScript("window.scrollBy(0, 600);");

        WebElement formsCard =
                driver.findElement(ScrollDragTooltipLocators.FORMS_CARD);

        // scrollIntoView
        js.executeScript("arguments[0].scrollIntoView(true);", formsCard);

        if (!formsCard.isDisplayed()) {
            throw new RuntimeException("Scrolling failed.");
        }

        formsCard.click();

        logger.info("Scrolling and click validated successfully.");
    }

    // Drag & Drop

    private static void performDragAndDrop(WebDriver driver) {

        driver.get(ScrollDragTooltipUrls.DROPPABLE);

        Actions actions = new Actions(driver);

        WebElement source =
                driver.findElement(ScrollDragTooltipLocators.DRAG_BOX);

        WebElement target =
                driver.findElement(ScrollDragTooltipLocators.DROP_BOX);

        actions.dragAndDrop(source, target).perform();

        String dropText = target.getText();

        if (!dropText.contains("Dropped!")) {
            throw new RuntimeException("Drag and Drop validation failed.");
        }

        logger.info("Drag and Drop validated successfully.");
    }


    // Tooltips


    private static void performTooltips(WebDriver driver) {

        driver.get(ScrollDragTooltipUrls.TOOLTIPS);

        Actions actions = new Actions(driver);

        WebElement button =
                driver.findElement(ScrollDragTooltipLocators.TOOLTIP_BUTTON);

        actions.moveToElement(button).perform();

        String tooltipId = button.getAttribute("aria-describedby");

        WebElement tooltip =
                driver.findElement(By.id(tooltipId));

        String tooltipText = tooltip.getText();

        if (!tooltipText.contains("You hovered over the Button")) {
            throw new RuntimeException("Tooltip button validation failed.");
        }

        logger.info("Button tooltip validated.");

        WebElement textField =
                driver.findElement(ScrollDragTooltipLocators.TOOLTIP_TEXT_FIELD);

        actions.moveToElement(textField).perform();

        String tooltipId2 = textField.getAttribute("aria-describedby");

        WebElement tooltip2 =
                driver.findElement(By.id(tooltipId2));

        String tooltipText2 = tooltip2.getText();

        if (!tooltipText2.contains("You hovered over the text field")) {
            throw new RuntimeException("Tooltip text field validation failed.");
        }

        logger.info("Text field tooltip validated.");
    }


    // iFrame


    private static void performAdvancedDragDrop(WebDriver driver) {

        driver.get(ScrollDragTooltipUrls.JQUERY_DROPPABLE);

        driver.switchTo().frame(
                driver.findElement(ScrollDragTooltipLocators.IFRAME));

        Actions actions = new Actions(driver);

        WebElement source =
                driver.findElement(ScrollDragTooltipLocators.JQ_DRAG);

        WebElement target =
                driver.findElement(ScrollDragTooltipLocators.JQ_DROP);

        actions.dragAndDrop(source, target).perform();

        String text = target.getText();

        if (!text.contains("Dropped!")) {
            throw new RuntimeException("Advanced DragDrop failed.");
        }

        driver.switchTo().defaultContent();

        logger.info("Advanced DragDrop validated successfully.");
    }
}