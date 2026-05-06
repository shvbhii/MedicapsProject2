package com.testing.assignment4.locators;

import org.openqa.selenium.By;

public class ScrollDragTooltipLocators {

    // Home Page
    public static final By FORMS_CARD =
            By.xpath("//h5[text()='Forms']");

    // DemoQA drop
    public static final By DRAG_BOX =
            By.id("draggable");

    public static final By DROP_BOX =
            By.id("droppable");

    // Tooltips
    public static final By TOOLTIP_BUTTON =
            By.id("toolTipButton");

    public static final By TOOLTIP_TEXT_FIELD =
            By.id("toolTipTextField");

    // iframe page
    public static final By IFRAME =
            By.cssSelector(".demo-frame");

    public static final By JQ_DRAG =
            By.id("draggable");

    public static final By JQ_DROP =
            By.id("droppable");
}