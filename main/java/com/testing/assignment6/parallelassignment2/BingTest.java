package com.testing.assignment6.parallelassignment2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BingTest {

    @Test
    public void openBing() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.bing.com");

        System.out.println("Bing opened on Thread ID: " + Thread.currentThread().getId());

        driver.quit();
    }
}