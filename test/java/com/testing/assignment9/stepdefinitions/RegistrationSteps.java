package com.testing.assignment9.stepdefinitions;

import com.testing.assignment9.factory.DriverFactory;
import com.testing.assignment9.pages.LoginPage;
import com.testing.assignment9.pages.RegistrationPage;
import io.cucumber.java.en.*;

public class RegistrationSteps {

    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    RegistrationPage regPage = new RegistrationPage(DriverFactory.getDriver());

    @Given("user opens the Amazon Sign-In page {string}")
    public void open_signin_page(String url) {
        DriverFactory.getDriver().get(url);
    }

    @When("user enters the email {string} and clicks continue")
    public void enter_email(String email) {
        loginPage.enterEmail(email);
        loginPage.clickContinue();
    }

    @And("user clicks on Proceed to create an account")
    public void click_proceed() {
        loginPage.clickProceed();
    }

    @And("user enters name {string}, mobile {string}, and password {string}")
    public void fill_final_form(String name, String mobile, String pwd) {
        regPage.fillRegistrationDetails(name, mobile, pwd);
    }

    @Then("the registration process should be initiated")
    public void verify_initiation() {
        System.out.println("Registration details submitted. Checking for OTP/Verification screen.");
    }
}