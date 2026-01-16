Feature: Login Functionality
  As a user, I want to login so that I can access the admin dashboard.

  @smoke
  Scenario: Login with valid credentials
    Given I am on the OrangeHRM login page
    When I enter username "Admin" and password "admin123"
    And I click on the login button
    Then I should be redirected to the dashboard