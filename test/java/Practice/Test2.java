package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test2 {
    @Test
    public void CheckBoxTest(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/checkbox");

        WebElement checkBox = driver.findElement(By.cssSelector(".rc-tree-checkbox"));
        checkBox.click();

        WebElement selectedBox = driver.findElement(By.id("result"));
        Assert.assertTrue(selectedBox.isDisplayed(), "selected message isn't displayed");

        driver.quit();
    }
}
