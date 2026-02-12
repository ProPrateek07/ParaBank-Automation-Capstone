@Login @Regression
Feature: Login Functionality
  As a ParaBank user
  I want to login to my account
  So that I can access banking services

  Background:
    Given I navigate to ParaBank application

  @ValidLogin @Smoke
  Scenario: Login with valid credentials
    When I enter valid username and password
    And I click on Login button
    Then I should be logged in successfully
    And I should see Accounts Overview page

  @InvalidUsername
  Scenario: Login with invalid username
    When I enter username "invaliduser123" and password "demo"
    And I click on Login button
    Then I should see error message
    And I should remain on login page

  @InvalidPassword
  Scenario: Login with invalid password
    When I enter username "john" and password "wrongpassword"
    And I click on Login button
    Then I should see error message
    And I should remain on login page

  @BlankCredentials
  Scenario: Login with blank credentials
    When I leave username and password blank
    And I click on Login button
    Then I should see error message
    And I should remain on login page

  @UIValidation
  Scenario: Verify all UI elements on login page
    Then I should see username field
    And I should see password field
    And I should see login button
    And I should see register link
    And I should see forgot login link

  @ErrorValidation
  Scenario Outline: Verify error messages for invalid login
    When I enter username "<username>" and password "<password>"
    And I click on Login button
    Then I should see error message containing "error"
    
    Examples:
      | username    | password    |
      | invalid     | invalid     |
      |             | demo        |
      | john        |             |
