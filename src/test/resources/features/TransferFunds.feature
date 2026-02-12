@TransferFunds @Regression
Feature: Transfer Funds
  As a logged in user
  I want to transfer funds between accounts
  So that I can manage my money

  Background:
    Given I navigate to ParaBank application
    And I login with valid credentials

  @NavigateToTransfer
  Scenario: Navigate to transfer funds page
    When I click on Transfer Funds link
    Then I should be on Transfer Funds page

  @ValidTransfer @Smoke
  Scenario: Transfer funds between accounts with valid data
    When I click on Transfer Funds link
    And I enter transfer amount "100"
    And I select source and destination accounts
    And I click on Transfer button
    Then I should see transfer complete message

  @InvalidAmount
  Scenario: Transfer funds with invalid amount
    When I click on Transfer Funds link
    And I enter transfer amount "-50"
    And I select source and destination accounts
    And I click on Transfer button
    Then I should see error message for invalid amount

  @SuccessMessage
  Scenario: Verify success message after fund transfer
    When I click on Transfer Funds link
    And I transfer "50" from account 0 to account 1
    Then I should see transfer complete confirmation
