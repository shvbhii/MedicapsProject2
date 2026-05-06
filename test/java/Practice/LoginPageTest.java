package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class LoginPageTest {
    @Test
    public void Login(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        if(driver.getTitle().contains("Login")){
            System.out.println("Title validated");
        }else {
            System.out.println("Validation Failed");
        }

        driver.findElement(By.id("username")).sendKeys("Shubhi");
        driver.findElement(By.id("password")).sendKeys("sharma");

        driver.findElement(By.id("signInBtn")).click();

        By errorLocator = By.xpath("//div[contains(@class,'alert-danger')]/strong");

        WebDriverWait wait = new WebDriverWait(driver ,Duration.ofSeconds(10));

        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator));
        Assert.assertEquals(errorMessage.getText(),"Incorrect","You should get an Incorrect Login Message");

        WebElement ddown = driver.findElement(By.xpath("//select[@class = 'form-control']"));

        Select select = new     Select(ddown);
//
//        for(WebElement options : select.getOptions()){
//            System.out.println(options.getText());
//        }
        List<String> expected = Arrays.asList("Student", "Teacher", "Consultant");
        for(WebElement options : select.getOptions()){
            Assert.assertTrue(expected.contains(options.getText()));
        }

        driver.quit();
    }
}
