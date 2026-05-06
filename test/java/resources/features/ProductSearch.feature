@Search
Feature: Amazon Product Search via External Data

  Scenario: Execute product searches from Excel
    Given user is on the Amazon home page
    When user searches for all products from the excel file "AmazonProducts.xlsx"
    Then all search results should be successfully verified