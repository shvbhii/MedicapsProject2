package com.testing.assignment3.locators;

import org.openqa.selenium.By;

public class SelectionLocators {

    // Radio
    public static final By YES_RADIO =
            By.cssSelector("label[for='yesRadio']");

    public static final By NO_RADIO =
            By.id("noRadio");     // Direct ID → BEST ⭐⭐⭐

    public static final By RESULT_TEXT =
            By.cssSelector(".text-success");

    // Checkbox
    public static final By HOME_EXPAND =
            By.cssSelector(".rc-tree-switcher");

    public static final By DESKTOP_CHECKBOX =
            By.cssSelector("span[aria-label='Select Desktop']");

    public static final By DOCUMENTS_CHECKBOX =
            By.cssSelector("span[aria-label='Select Documents']");

    public static final By RESULT_TAGS =
            By.cssSelector(".text-success");
}