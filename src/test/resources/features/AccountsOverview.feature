@AccountsOverview @Regression
Feature: Accounts Overview
  As a logged in user
  I want to view my accounts overview
  So that I can see my account details and balances

  Background:
    Given I navigate to ParaBank application
    And I login with valid credentials

  @VerifyAccountsPage @Smoke
  Scenario: Verify account overview page after login
    Then I should be on Accounts Overview page
    And I should see account overview title
    And I should see account table

  @VerifyAccountDetails
  Scenario: Verify account details and balances are displayed
    When I am on Accounts Overview page
    Then I should see my account numbers
    And I should see account balances
    And I should see total balance
