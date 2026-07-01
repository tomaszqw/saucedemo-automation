@saucedemo @state @session
Feature: Session Persistence & State Management

  As an authenticated user,
  I want my session and application state to remain consistent across browser events,
  So that my work is not interrupted by page reloads or navigation actions.

  Business Value:
  Verifies session resilience, authentication persistence,
  browser state restoration, and retention of user-specific data
  during application lifecycle events.


  Background:
    Given User initializes browser context and navigates to login page

  # =========================================================================
  # SESSION / STATE
  # =========================================================================

  @state @session @advanced @tc8
  Scenario: Session state persistence after page reload
    Given User is authenticated as "standard_user"
    And User adds product to cart "Sauce Labs Backpack"
    And Cart badge should display "1" items
    When User reloads the page
    Then User should see Main inventory page
    And  Cart badge should display "1" items
