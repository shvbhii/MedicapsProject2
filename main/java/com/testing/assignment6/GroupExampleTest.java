package com.testing.assignment6;

import org.testng.annotations.Test;

public class GroupExampleTest {

    @Test(groups = "smoke")
    public void loginTest() {
        System.out.println("Login Test executed (Smoke)");
    }

    @Test(groups = "regression")
    public void addUserTest() {
        System.out.println("Add User Test executed (Regression)");
    }

    @Test(groups = {"regression", "sanity"})
    public void deleteUserTest() {
        System.out.println("Delete User Test executed (Regression + Sanity)");
    }
}