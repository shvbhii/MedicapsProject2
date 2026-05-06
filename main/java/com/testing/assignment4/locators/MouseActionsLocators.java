package com.testing.assignment4.locators;

import org.openqa.selenium.By;

public class MouseActionsLocators {

    // Buttons page
    public static final By DOUBLE_CLICK_BTN =
            By.id("doubleClickBtn");

    public static final By RIGHT_CLICK_BTN =
            By.id("rightClickBtn");

    public static final By DYNAMIC_CLICK_BTN =
            By.xpath("//button[text()='Click Me']");

    public static final By DOUBLE_CLICK_MSG =
            By.id("doubleClickMessage");

    public static final By RIGHT_CLICK_MSG =
            By.id("rightClickMessage");

    public static final By DYNAMIC_CLICK_MSG =
            By.id("dynamicClickMessage");

    // Menu page
    public static final By MAIN_ITEM_2 =
            By.xpath("//a[text()='Main Item 2']");

    public static final By SUB_SUB_LIST =
            By.xpath("//a[text()='SUB SUB LIST »']");

    public static final By SUB_SUB_ITEM_2 =
            By.xpath("//a[text()='Sub Sub Item 2']");

    // Text box page
    public static final By FULL_NAME_INPUT =
            By.id("userName");
}