package com.testing.assignment3.locators;

import org.openqa.selenium.By;

public class WaitsLocators {

    public static final By CHECKBOX =
            By.cssSelector("input[type='checkbox']");

    public static final By REMOVE_BUTTON =
            By.xpath("//button[text()='Remove']");

    public static final By ADD_BUTTON =
            By.xpath("//button[text()='Add']");

    public static final By MESSAGE =
            By.id("message");

    public static final By ENABLE_BUTTON =
            By.xpath("//button[text()='Enable']");

    public static final By INPUT_FIELD =
            By.cssSelector("#input-example input");

    // Dynamic Loading
    public static final By START_BUTTON =
            By.xpath("//button[text()='Start']");

    public static final By HELLO_WORLD =
            By.cssSelector("#finish h4");
}
