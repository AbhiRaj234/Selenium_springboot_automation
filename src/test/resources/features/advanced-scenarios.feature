Feature: Advanced Automation Scenarios

  @advanced @navigation
  Scenario: Navigation between pages
    Given User opens browser
    When User navigates to "https://practicetestautomation.com/practice-test-login/"
    Then Page title should be "Test Login Page"
    And Page URL should contain "practice-test-login"

  @advanced @elements
  Scenario: Element visibility verification
    Given User navigates to login page
    Then Element with id "user-name" should be visible
    And Element with id "password" should be visible
    And Element with id "login-button" should be visible

  @advanced @text-input
  Scenario: Text input and verification
    Given User navigates to login page
    When User enters "testuser" in element with id "user-name"
    And User enters "testpassword" in element with id "password"
    Then Element with id "user-name" should be visible

  @advanced @wait
  Scenario: Wait and verification
    Given User navigates to login page
    When User waits for 2 seconds
    Then Login page should be displayed

  @advanced @browser-actions
  Scenario: Browser window management
    Given User opens browser
    When User navigates to "https://practicetestautomation.com/practice-test-login/"
    And User maximizes browser window
    Then Page title should be "Test Login Page"

