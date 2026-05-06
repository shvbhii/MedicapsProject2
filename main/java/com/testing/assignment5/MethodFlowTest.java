package com.testing.assignment5;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class MethodFlowTest {

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before every test case");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After every test case");
    }

    @Test
    public void testA() {
        System.out.println("Test A executed");
    }

    @Test
    public void testB() {
        System.out.println("Test B executed");
    }
}