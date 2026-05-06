package com.testing.assignment9.stepdefinitions;

import com.testing.assignment9.factory.DriverFactory;
import com.testing.assignment9.pages.AmazonSearchPage;
import com.testing.assignment9.utilities.ExcelReader;
import io.cucumber.java.en.*;
import org.testng.Assert;
import java.util.List;

public class AmazonSearchSteps {

    private AmazonSearchPage searchPage = new AmazonSearchPage(DriverFactory.getDriver());
    private ExcelReader reader = new ExcelReader();

    @Given("user is on the Amazon home page")
    public void user_is_on_the_amazon_home_page() {
        DriverFactory.getDriver().get("https://www.amazon.in");
    }

    @When("user searches for all products from the excel file {string}")
    public void user_searches_from_excel(String fileName) {

        String path = "src/test/java/resources/testdata/" + fileName;

        List<String> productList = reader.getExcelData(path);

        for (String item : productList) {
            System.out.println("Processing Excel Item: " + item);


            searchPage.searchFor(item);

            String result = searchPage.getSearchResultText();
            Assert.assertTrue(result.contains(item), "Excel Search failed for: " + item);

            DriverFactory.getDriver().get("https://www.amazon.in");
        }
    }

    @Then("all search results should be successfully verified")
    public void verify_completion() {
        System.out.println("Excel loop completed successfully.");
    }
}