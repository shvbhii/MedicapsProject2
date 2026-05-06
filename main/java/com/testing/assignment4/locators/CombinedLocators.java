package com.testing.assignment4.locators;

import org.openqa.selenium.By;

public class CombinedLocators {

    // Home
    public static final By ALERTS_FRAME_WINDOWS_CARD =
            By.xpath("//h5[text()='Alerts, Frame & Windows']");

    // Alerts
    public static final By SIMPLE_ALERT_BTN = By.id("alertButton");

    // Frames
    public static final By FRAME1 = By.id("frame1");
    public static final By FRAME_TEXT = By.id("sampleHeading");

    // Windows
    public static final By NEW_TAB_BTN = By.id("tabButton");

    // Buttons (right click)
    public static final By RIGHT_CLICK_BTN = By.id("rightClickBtn");
    public static final By RIGHT_CLICK_MSG = By.id("rightClickMessage");

    // Drag & drop
    public static final By DRAG_BOX = By.id("draggable");
    public static final By DROP_BOX = By.id("droppable");

    // Tooltips
    public static final By TOOLTIP_BUTTON = By.id("toolTipButton");
}