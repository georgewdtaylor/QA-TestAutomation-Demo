@cart
Feature: Cart functionality


  Scenario: Add highest priced item to cart
    Given the user is on the SauceDemo login page
    And the user logs in with username "standard_user" and password "secret_sauce"
    And the inventory page is displayed
    When the user selects the highest priced item
    And the user is on the inventory item page
    And the selected inventory item name is "Sauce Labs Fleece Jacket"
    And the user adds the selected item to the cart
    Then the selected item is in the cart
