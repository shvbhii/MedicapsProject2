package com.testing.assignment5;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAssertionTest {

    @Test
    public void validateLoginAssertions() {

        String expectedUsername = "admin";
        String actualUsername = "admin";

        boolean isLoggedIn = true;

        String sessionToken = "ABC123TOKEN";

        // assertEquals

        Assert.assertEquals(actualUsername, expectedUsername,
                "Username does not match!");

        //assertTrue

        Assert.assertTrue(isLoggedIn,
                "User is not logged in!");

        // assertNotNull

        Assert.assertNotNull(sessionToken,
                "Session token is null!");

        System.out.println("All assertions passed successfully.");
    }
}