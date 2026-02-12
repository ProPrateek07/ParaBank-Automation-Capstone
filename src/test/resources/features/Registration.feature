@Registration @Regression
Feature: User Registration
  As a new user
  I want to register for ParaBank
  So that I can access banking services

  Background:
    Given I navigate to ParaBank application

  @ValidRegistration @Smoke
  Scenario: Register new user with valid details
    When I click on Register link
    Then I should be on registration page
    When I fill registration form with valid details
      | FirstName | LastName | Address        | City     | State | ZipCode | Phone      | SSN         |
      | John      | Doe      | 123 Test St    | TestCity | CA    | 12345   | 1234567890 | 123-45-6789 |
    And I enter new username and password
    And I click on Register button
    Then I should see registration success message

  @MissingMandatoryFields
  Scenario: Register user with missing mandatory fields
    When I click on Register link
    Then I should be on registration page
    When I leave mandatory fields blank
    And I click on Register button
    Then I should see validation errors

  @NavigateToRegistration
  Scenario: Navigate to user registration page
    When I click on Register link
    Then I should be on registration page
    And I should see registration form fields
