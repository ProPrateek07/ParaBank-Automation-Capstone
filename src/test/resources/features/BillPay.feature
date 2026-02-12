@BillPay @Regression
Feature: Bill Payment
  As a logged in user
  I want to pay bills
  So that I can manage my bill payments

  Background:
    Given I navigate to ParaBank application
    And I login with valid credentials

  @NavigateToBillPay
  Scenario: Navigate to bill pay page
    When I click on Bill Pay link
    Then I should be on Bill Pay page

  @ValidBillPay @Smoke
  Scenario: Pay bill using valid details
    When I click on Bill Pay link
    And I fill bill payment form with valid details
      | PayeeName | Address     | City     | State | ZipCode | Phone      | Account | Amount |
      | ABC Corp  | 456 Main St | BillCity | NY    | 54321   | 9876543210 | 12345   | 75     |
    And I verify account number
    And I select from account
    And I click on Send Payment button
    Then I should see payment complete message

  @InvalidBillPay
  Scenario: Pay bill using invalid details
    When I click on Bill Pay link
    And I fill incomplete bill payment form
    And I click on Send Payment button
    Then I should see validation errors for bill pay

  @PaymentConfirmation
  Scenario: Verify bill payment confirmation message
    When I complete a bill payment transaction
    Then I should see bill payment confirmation
    And confirmation should contain payment details
