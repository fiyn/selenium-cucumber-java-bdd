@login
Feature: Login into Advantage Online Shopping

  As a registered customer
  I want to login into the Advantage Online Shopping application
  So that I can access my account and perform transactions

  Background:
    Given I am on the Advantage Online Shopping login landing page

  @smoke
  Scenario: Login with valid credentials
    When I click on the user icon
    And I enter valid credentials
    Then I should be logged in successfully