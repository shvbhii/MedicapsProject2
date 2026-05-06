package com.testing.assignment2.locators;

import org.openqa.selenium.By;

public class WaitsLocators {

    public static final By START_BUTTON =
            By.cssSelector("#start button");

    public static final By HELLO_WORLD_TEXT =
            By.id("finish");

    public static final By ENABLE_BUTTON =
            By.xpath("//button[text()='Enable']");

    public static final By DISABLE_BUTTON =
            By.xpath("//button[text()='Disable']");

    public static final By INPUT_FIELD =
            By.cssSelector("#input-example input");

    public static final By START_PROGRESS_BUTTON =
            By.id("startStopButton");

    public static final By PROGRESS_BAR =
            By.cssSelector(".progress-bar");

}