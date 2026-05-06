package com.testing.assignment5;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    private int add(int a, int b) {
        return a + b;
    }

    private int subtract(int a, int b) {
        return a - b;
    }

    //  Case 1 - addition


    @Test
    public void testAddition() {

        int result = add(10, 5);

        Assert.assertEquals(result, 15,
                "Addition result is incorrect!");

    }

    // Case 2 — subtraction

    @Test
    public void testSubtraction() {

        int result = subtract(10, 5);

        Assert.assertEquals(result, 5,
                "Subtraction result is incorrect!");

    }
}