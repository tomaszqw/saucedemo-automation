@saucedemo @auth
Feature: User Authentication & Session Management
  As a user of the SauceLabs Swag Labs store,
  I want to have a secure and reliable authentication system,
  So that my session state is correctly validated, unauthorized access is blocked,
  and I can safely terminate my session when needed.

  Business Value:
  Verifies the application's core security boundaries, credential validation rules,
  error handling mechanisms, and session state persistence across browser life cycles.

  Background:
    Given User go to Login Page

  # =========================================================================
  # AUTHENTICATION
  # =========================================================================

  @auth @smoke @tc1
  Scenario: Successful login as standard user
    When User logs in with credentials "standard_user" and "secret_sauce"
    Then User should see Main inventory page

  @auth @regression @tc6
  Scenario Outline: Login failures with invalid credentials
    When User logs in with credentials "<username>" and "<password>"
    Then User should see authentication error message "<error_message>"

    Examples:
      | username      | password     | error_message                                                             |
      | invalid_user  | secret_sauce | Epic sadface: Username and password do not match any user in this service |
      | standard_user | wrong_pass   | Epic sadface: Username and password do not match any user in this service |

  @auth @regression @tc7
  Scenario: Login failure for locked out user
    When User logs in with credentials "locked_out_user" and "secret_sauce"
    Then User should see authentication error message "Epic sadface: Sorry, this user has been locked out."

  @auth @regression @tc5
  Scenario: Logout from application
    Given User is authenticated as "standard_user"
    When User logs out of the application
    Then User should be on the login page
