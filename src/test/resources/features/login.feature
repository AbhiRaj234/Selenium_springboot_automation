Feature: Login functionality for automation testing practice site

  Background:
    Given User navigates to login page

  @smoke @login
  Scenario: Successful login with valid credentials
    When User login with credentials "student" and "Password123"
    Then Login should be successful

  @smoke @login
  Scenario Outline: Login with various credentials
    When User enters username "<username>"
    And User enters password "<password>"
    And User clicks login button
    Then <result>

    Examples:
      | username | password     | result                    |
      | student  | Password123  | Login should be successful |
      | student  | wrongpassword | Error message should be displayed |

  @regression @login
  Scenario: Login page is displayed on initial navigation
    Then Login page should be displayed

