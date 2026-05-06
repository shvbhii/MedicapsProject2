package com.testing.assignment8.stepdefinitions;

import com.testing.assignment8.hooks.DriverFactory;
import io.cucumber.java.en.*;

import org.testng.Assert;
import com.testing.assignment8.pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("user is on login page")
    public void user_is_on_login_page() {

        DriverFactory.getDriver()
                .get("https://demowebshop.tricentis.com/login");

        Assert.assertTrue(loginPage.isAt());
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {

        loginPage.enterUsername(username);
    }

    @And("user enters password {string}")
    public void user_enters_password(String password) {

        loginPage.enterPassword(password);
    }

    @And("user clicks login button")
    public void user_clicks_login_button() {

        loginPage.clickLogin();
    }

    @Then("user should be logged in")
    public void user_should_be_logged_in() {

        Assert.assertTrue(
                DriverFactory.getDriver()
                        .getTitle()
                        .contains("Demo Web Shop")
        );
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {

        Assert.assertTrue(loginPage.isErrorDisplayed());
    }
}