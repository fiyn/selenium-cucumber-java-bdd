@purchase
Feature: Purchase Speaker Product

  As a registered customer
  I want to purchase a speaker product using credit card
  So that I can complete a successful online transaction

  Background:
    Given I am on the Advantage Online Shopping homepage

  @smoke @credit-card
  Scenario: Purchase a speaker using credit card payment
    Given I am logged in with valid credentials
    When I navigate to the SPEAKERS category
    And I select the first available speaker product
    And I add the product to the cart
    And I proceed to cart page and verify the product is added to the cart
    And I proceed to checkout
    And I enter credit card payment details
      | cardNumber       | cvv | expiryMonth | expiryYear | cardHolder  |
      | 123456789101 | 718 | 06        | 2032      | Test User   |
    And I submit the payment
    Then the order should be placed successfully
    And I logout from the application