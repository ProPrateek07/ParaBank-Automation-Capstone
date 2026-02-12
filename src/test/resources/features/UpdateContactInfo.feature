@UpdateContactInfo @Regression
Feature: Update Contact Information
  As a logged in user
  I want to update my contact information
  So that my profile is up to date

  Background:
    Given I navigate to ParaBank application
    And I login with valid credentials

  @NavigateToUpdateContact
  Scenario: Navigate to update contact information page
    When I click on Update Contact Info link
    Then I should be on Update Contact Info page

  @ValidUpdate @Smoke
  Scenario: Update contact details with valid data
    When I click on Update Contact Info link
    And I update contact information with valid details
      | FirstName | LastName | Address         | City        | State | ZipCode | Phone      |
      | Jane      | Smith    | 789 Updated Ave | UpdatedCity | TX    | 67890   | 5551234567 |
    And I click on Update Profile button
    Then I should see profile updated message

  @InvalidUpdate
  Scenario: Update contact details with invalid data
    When I click on Update Contact Info link
    And I update contact information with invalid data
    And I click on Update Profile button
    Then I should see validation errors for contact info

  @VerifyUpdate
  Scenario: Verify updated contact information
    When I update my contact information
    Then my contact details should be updated successfully
    And I should be able to see new contact information
