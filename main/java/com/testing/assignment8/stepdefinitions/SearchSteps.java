package com.testing.assignment8.stepdefinitions;

import com.testing.assignment8.hooks.DriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;

public class SearchSteps {

    @Given("user is on homepage")
    public void user_is_on_homepage() {

        DriverFactory.getDriver()
                .get("https://demowebshop.tricentis.com/");
    }

    @When("user searches for {string}")
    public void user_searches_for(String product) {

        DriverFactory.getDriver()
                .findElement(By.id("small-searchterms"))
                .sendKeys(product);

        DriverFactory.getDriver()
                .findElement(By.cssSelector("input.search-box-button"))
                .click();
    }

    @Then("search results should be displayed")
    public void search_results_should_be_displayed() {

        Assert.assertTrue(
                DriverFactory.getDriver()
                        .getPageSource()
                        .contains("Search")
        );
    }
}
