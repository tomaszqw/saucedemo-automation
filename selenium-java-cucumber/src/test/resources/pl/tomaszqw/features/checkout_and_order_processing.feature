@saucedemo @checkout
Feature: Checkout & Order Processing

  As a customer of the SauceLabs store,
  I want to complete the checkout process with accurate pricing calculations,
  So that I can successfully place orders and trust the financial information presented by the application.

  Business Value:
  Verifies end-to-end purchasing workflows, checkout data handling,
  order review accuracy, tax calculations, total price validation,
  and successful order completion.

  Background:
    Given User initializes browser context and navigates to login page

  # =========================================================================
  # CHECKOUT
  # =========================================================================

  @checkout @smoke @tc4
  Scenario: Complete checkout E2E with price validation
    Given User is authenticated as "standard_user"
    When User adds products to the cart:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And User proceeds to checkout
    And User fills valid checkout information
    Then Checkout overview should display selected products:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And Order summary should match calculations:
      | Item total: $39.98 |
      | Tax: $3.20         |
      | Total: $43.18      |
    When User completes order
    Then Order confirmation page should display
