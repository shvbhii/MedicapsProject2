package com.testing.assignment6;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class XMLParamTest {

    @Parameters({"browser", "appUrl"})
    @Test
    public void openApp(String browser, String url) {

        System.out.println("Browser: " + browser);
        System.out.println("URL: " + url);
    }
}