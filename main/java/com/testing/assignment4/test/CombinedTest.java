package com.testing.assignment4.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import com.testing.assignment4.locators.CombinedLocators;
import com.testing.assignment4.urls.CombinedUrls;

import java.time.Duration;
import java.util.Set;
import java.util.logging.Logger;

public class CombinedTest {

    private static final Logger logger =
            Logger.getLogger(CombinedTest.class.getName());

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            Actions actions = new Actions(driver);
            JavascriptExecutor js = (JavascriptExecutor) driver;

            driver.get(CombinedUrls.HOME);

            WebElement card =
                    driver.findElement(CombinedLocators.ALERTS_FRAME_WINDOWS_CARD);

            js.executeScript("arguments[0].scrollIntoView(true);", card);

            logger.info("Scrolled to Alerts, Frame & Windows card.");

            // handle Alert
            driver.get(CombinedUrls.ALERTS);
            driver.findElement(CombinedLocators.SIMPLE_ALERT_BTN).click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            logger.info("Alert handled successfully.");

            // sitch to frame
            driver.get(CombinedUrls.FRAMES);

            driver.switchTo().frame(
                    driver.findElement(CombinedLocators.FRAME1));

            String frameText =
                    driver.findElement(CombinedLocators.FRAME_TEXT).getText();

            if (!frameText.contains("This is a sample page")) {
                throw new RuntimeException("Frame validation failed.");
            }

            driver.switchTo().defaultContent();
            logger.info("Frame handled successfully.");

            //  Open new window
            driver.get(CombinedUrls.WINDOWS);

            String parentWindow = driver.getWindowHandle();

            driver.findElement(CombinedLocators.NEW_TAB_BTN).click();

            Set<String> windows = driver.getWindowHandles();

            for (String window : windows) {
                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            driver.close();
            driver.switchTo().window(parentWindow);

            logger.info("Window handling completed.");

            // right click
            driver.get(CombinedUrls.BUTTONS);

            WebElement rightBtn =
                    driver.findElement(CombinedLocators.RIGHT_CLICK_BTN);

            actions.contextClick(rightBtn).perform();

            String rightMsg =
                    driver.findElement(CombinedLocators.RIGHT_CLICK_MSG)
                            .getText();

            if (!rightMsg.contains("You have done a right click")) {
                throw new RuntimeException("Right click validation failed.");
            }

            logger.info("Right click validated.");

            // Drag & Drop
            driver.get(CombinedUrls.DROPPABLE);

            WebElement source =
                    driver.findElement(CombinedLocators.DRAG_BOX);

            WebElement target =
                    driver.findElement(CombinedLocators.DROP_BOX);

            actions.dragAndDrop(source, target).perform();

            if (!target.getText().contains("Dropped!")) {
                throw new RuntimeException("Drag & Drop failed.");
            }

            logger.info("Drag & Drop validated.");

            // extract Tooltip
            driver.get(CombinedUrls.TOOLTIPS);

            WebElement tooltipBtn =
                    driver.findElement(CombinedLocators.TOOLTIP_BUTTON);

            actions.moveToElement(tooltipBtn).perform();

            String tooltipId =
                    tooltipBtn.getAttribute("aria-describedby");

            WebElement tooltip =
                    driver.findElement(By.id(tooltipId));

            String tooltipText = tooltip.getText();

            if (!tooltipText.contains("You hovered over the Button")) {
                throw new RuntimeException("Tooltip validation failed.");
            }

            logger.info("Tooltip validated successfully.");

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
}