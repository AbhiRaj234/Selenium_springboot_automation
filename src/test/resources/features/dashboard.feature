Feature: Dashboard functionality

  @smoke @dashboard
  Scenario: Dashboard should be displayed after successful login
    Given User navigates to login page
    When User login with credentials "student" and "Password123"
    Then Login should be successful

  @regression @dashboard
  Scenario: User can view dashboard information
    Given User navigates to login page
    When User login with credentials "student" and "Password123"
    Then Login should be successful

