package com.testing.assignment9.stepdefinitions;

import com.testing.assignment9.factory.DriverFactory;
import com.testing.assignment9.pages.LoginPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("user is on the Amazon login page")
    public void user_is_on_the_amazon_login_page() {
        DriverFactory.getDriver().get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3Ftag%3Dmsndeskabkin-21%26ref%3Dnav_ya_signin%26adgrpid%3D1317216540160148%26hvadid%3D82326299627209%26hvnetw%3Do%26hvqmt%3De%26hvbmt%3Dbe%26hvdev%3Dc%26hvlocint%3D%26hvlocphy%3D224283%26hvtargid%3Dkwd-82326918609608%3Aloc-90%26hydadcr%3D5623_2377284%26mcid%3Df13fcffd1964377ea436bb8da9e6f147%26msclkid%3D7619b696feff1e11e054df27ba3ba0db&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
    }

    @When("user enters email {string}")
    public void user_enters_email(String email) {

        loginPage.enterEmail(email);
    }

    @And("clicks on the continue button")
    public void clicks_continue() {

        loginPage.clickContinue();
    }

    @And("user enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @And("clicks on the login button")
    public void clicks_login() {
        loginPage.clickLogin();
    }

    @Then("the user should be logged in successfully")
    public void verify_login() {
        Assert.assertTrue(DriverFactory.getDriver().getTitle().contains("Amazon"));
    }

    @Then("user should see the error message {string}")
    public void verify_error(String expectedError) {
        String actualError = loginPage.getErrorMessageText();
        Assert.assertTrue(actualError.contains(expectedError));
    }
}