package com.testing.assignment5;

import org.testng.annotations.Test;

public class PriorityTest {

    @Test(priority = 1)
    public void highPriorityTest() {
        System.out.println("High Priority Test (priority = 1)");
    }

    @Test(priority = 2)
    public void mediumPriorityTest() {
        System.out.println("Medium Priority Test (priority = 2)");
    }

    @Test(priority = 3)
    public void lowPriorityTest() {
        System.out.println("Low Priority Test (priority = 3)");
    }
}