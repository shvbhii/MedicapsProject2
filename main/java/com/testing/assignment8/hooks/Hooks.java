package com.testing.assignment8.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp(){

        DriverFactory.initDriver();

        DriverFactory.getDriver()
                .get("https://demowebshop.tricentis.com/");
    }

    @After
    public void tearDown(){

        DriverFactory.quitDriver();
    }
}