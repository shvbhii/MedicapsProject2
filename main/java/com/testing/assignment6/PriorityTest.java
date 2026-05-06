package com.testing.assignment6;

import org.testng.annotations.Test;

public class PriorityTest {

    @Test(priority = 3)
    public void testPriorityThree() {
        System.out.println("Test with priority = 3");
    }

    @Test(priority = 1)
    public void testPriorityOne() {
        System.out.println("Test with priority = 1");
    }

    @Test(priority = 2)
    public void testPriorityTwo() {
        System.out.println("Test with priority = 2");
    }

    @Test
    public void testDefaultPriority() {
        System.out.println("Test with default priority = 0");
    }
}