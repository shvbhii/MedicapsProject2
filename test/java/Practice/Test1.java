package Practice;

import jdk.jfr.Timespan;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {

    @Test
    public void inputBoxTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        Actions action = new Actions(driver);

        driver.get("https://demoqa.com/text-box");
        driver.findElement(By.id("userName")).sendKeys("Shubhi Sharma");
        driver.findElement(By.id("userEmail")).sendKeys("shubhi@gamil.com");
        driver.findElement(By.id("currentAddress")).sendKeys("xyz");
        driver.findElement(By.id("permanentAddress")).sendKeys("abc");

        WebElement submit = driver.findElement(By.id("submit"));
        // action.moveToElement(submit).perform();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", submit);

        WebElement outputBox = driver.findElement(By.id("output"));
        Assert.assertTrue(outputBox.isDisplayed(), "message not displayed");
        driver.quit();
    }
}




