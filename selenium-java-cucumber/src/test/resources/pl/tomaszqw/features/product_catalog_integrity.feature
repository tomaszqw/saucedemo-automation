@saucedemo @catalog
Feature: Product Catalog Integrity

  As a customer of the SauceLabs store,
  I want to see accurate and complete product information,
  So that I can make informed purchasing decisions based on the catalog contents.

  Business Value:
  Verifies product catalog integrity, correctness of displayed names,
  descriptions and prices, and ensures that customers receive
  consistent product information after authentication.

  Background:
    Given User initializes browser context and navigates to login page

  # =========================================================================
  # PRODUCT CATALOG INTEGRITY
  # =========================================================================

  @inventory @smoke @contract @tc1-contract
  Scenario: Inventory page displays all products after login
    Given User is authenticated as "standard_user"
    Then User should see main page with products:
      | Product title                     | Product description                                                                                                                                                    | Product price |
      | Sauce Labs Backpack               | carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.                                 | $29.99        |
      | Sauce Labs Bike Light             | A red light isn't the desired state in testing but it sure helps when riding your bike at night. Water-resistant with 3 lighting modes, 1 AAA battery included.        | $9.99         |
      | Sauce Labs Bolt T-Shirt           | Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.                        | $15.99        |
      | Sauce Labs Fleece Jacket          | It's not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office. | $49.99        |
      | Sauce Labs Onesie                 | Rib snap infant onesie for the junior automation engineer in development. Reinforced 3-snap bottom closure, two-needle hemmed sleeved and bottom won't unravel.        | $7.99         |
      | Test.allTheThings() T-Shirt (Red) | This classic Sauce Labs t-shirt is perfect to wear when cozying up to your keyboard to automate a few tests. Super-soft and comfy ringspun combed cotton.              | $15.99        |
