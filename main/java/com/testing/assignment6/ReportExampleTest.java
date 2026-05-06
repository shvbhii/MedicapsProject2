package com.testing.assignment6;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ReportExampleTest {

    // pass
    @Test
    public void passingTest() {
        System.out.println("This test will PASS");
        Assert.assertTrue(true);
    }

    // fail
    @Test
    public void failingTest() {
        System.out.println("This test will FAIL");
        Assert.assertTrue(false, "Intentional failure");
    }

    // skipped
    @Test(dependsOnMethods = "failingTest")
    public void skippedTest() {
        System.out.println("This test will be skipped");
    }
}