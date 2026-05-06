package com.testing.assignment6;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDataProviderTest {

    @DataProvider(name = "credentials")
    public Object[][] getLoginData() {

        return new Object[][]{
                {"admin", "admin123"},
                {"user1", "user123"},
                {"guest", "guest123"}
        };
    }

    @Test(dataProvider = "credentials")
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Login test executed\n");
    }
}