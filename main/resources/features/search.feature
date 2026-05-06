@Regression
Feature: Product Search

Scenario: Search for a product

Given user is on homepage
When user searches for "laptop"
Then search results should be displayed