package com.testing.assignment2.locators;

import org.openqa.selenium.By;

public class DemoQALocators {

    // Input Fields
    public static final By FIRST_NAME = By.id("firstName");
    public static final By LAST_NAME = By.id("lastName");
    public static final By EMAIL = By.id("userEmail");

    // Radio Button
    public static final By GENDER_FEMALE =
            By.xpath("//label[text()='Female']");

    // Checkboxes
    public static final By HOBBY_SPORTS =
            By.xpath("//label[text()='Sports']");

    public static final By HOBBY_READING =
            By.xpath("//label[text()='Reading']");

    public static final By HOBBY_MUSIC =
            By.xpath("//label[text()='Music']");

    // Submit Button
    public static final By SUBMIT_BUTTON = By.id("submit");

    // Confirmation Modal
    public static final By CONFIRMATION_MODAL =
            By.id("example-modal-sizes-title-lg");

}