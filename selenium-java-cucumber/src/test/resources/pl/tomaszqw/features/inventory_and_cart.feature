@saucedemo @cart @inventory
Feature: Inventory & Cart Management

  As a customer of the SauceLabs store,
  I want to browse available products and manage my shopping cart,
  So that I can select items for purchase and maintain my cart state while navigating the application.

  Business Value:
  Verifies product discovery, cart operations, item count consistency,
  and cart state persistence during user navigation.


  Background:
    Given User initializes browser context and navigates to login page

  # =========================================================================
  # INVENTORY / CART
  # =========================================================================

  @cart @smoke @tc2 @tc3
  Scenario: Add multiple products to cart and verify badge count
    Given User is authenticated as "standard_user"
    When User adds products to the cart:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    Then Cart badge should display "3" items

  @cart @regression @tc9
  Scenario: Cart state retention across navigation
    Given User is authenticated as "standard_user"
    And User adds product to cart "Sauce Labs Backpack"
    When User navigates to product details page for "Sauce Labs Fleece Jacket"
    And User returns to inventory page
    Then Cart badge should display "1" items
