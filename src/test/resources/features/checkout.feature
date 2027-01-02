
Feature: SauceDemo checkout

  As a registered SauceDemo user
  I want to purchase a product
  So that I can complete an online order

  Scenario: Successfully complete a product checkout
    Given the user is logged into SauceDemo
    When the user adds a product to the cart
    And the user proceeds to checkout
    And the user enters valid customer information
    And the user confirms the order
    Then the order confirmation message should be displayed

  Scenario: TEMPORARY verify Jenkins failure screenshot
    Given the user triggers a temporary failure for screenshot testing
