@Regression
Feature: Amazon Login Functionality

  Background:
    Given user is on the Amazon login page

  @Smoke @Valid
  Scenario: Successful login with valid credentials
    When user enters email "en22cs301947@medicaps.ac.in"
    And clicks on the continue button
    And user enters password "shubhi 123"
    And clicks on the login button
    Then the user should be logged in successfully

  @Invalid
  Scenario Outline: Unsuccessful login with invalid credentials
    When user enters email "<email>"
    And clicks on the continue button
    And user enters password "<password>"
    And clicks on the login button
    Then user should see the error message "<error>"

    Examples:
      | email                       | password      | error                                      |
      | user_invalid             | pass123       | We cannot find an account with that email  |