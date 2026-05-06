package com.testing.assignment6;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest {

    @Test
    public void startServer() {
        System.out.println("Starting server...");

        // intentionally failing this test
        Assert.fail("Server failed to start!");
    }

    @Test(dependsOnMethods = "startServer")
    public void runAPITests() {
        System.out.println("Running API tests...");
    }

    @Test(dependsOnMethods = "runAPITests")
    public void stopServer() {
        System.out.println("Stopping server...");
    }
}