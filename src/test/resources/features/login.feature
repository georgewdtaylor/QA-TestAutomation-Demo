@login
Feature: Login
  As a SauceDemo customer
  I want to log in
  So that I can browse the inventory

  @smoke
  Scenario: Successful login with standard user
    Given the user is on the SauceDemo login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the inventory page is displayed

  Scenario Outline: Login fails for invalid credentials
    Given the user is on the SauceDemo login page
    When the user logs in with username "<username>" and password "<password>"
    Then a login error is displayed

    Examples:
      | username      | password      |
      | invalid_user  | secret_sauce  |
      | standard_user | wrong_password|
