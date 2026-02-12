@Logout @Regression
Feature: Logout Functionality
  As a logged in user
  I want to logout from my account
  So that my session is terminated securely

  Background:
    Given I navigate to ParaBank application
    And I login with valid credentials

  @ValidLogout @Smoke
  Scenario: Verify logout functionality
    When I click on Logout link
    Then I should be logged out successfully
    And I should be on login page

  @SessionTermination
  Scenario: Verify session termination after logout
    When I logout from the application
    Then my session should be terminated
    And I should not be able to access account pages without login
