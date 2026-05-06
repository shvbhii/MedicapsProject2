package com.testing.utils;

import org.openqa.selenium.By;
import org.json.JSONObject;

public class LocatorFactory {

    public static By getLocator(JSONObject locators, String key) {

        JSONObject element = locators.getJSONObject(key);

        String type = element.getString("type");
        String value = element.getString("value");

        switch (type.toLowerCase()) {

            case "id":
                return By.id(value);

            case "css":
                return By.cssSelector(value);

            case "xpath":
                return By.xpath(value);

            case "name":
                return By.name(value);

            default:
                throw new RuntimeException("Invalid locator type: " + type);
        }
    }
}