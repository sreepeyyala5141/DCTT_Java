@smoke @login
Feature: Bank login

  Background:
    Given the user is on the bank login page

  Scenario: Successful login with a valid user
    When the user logs in with username "standard_user" and password "bank_sauce"
    Then the dashboard should be displayed

  Scenario: Invalid password shows an error
    When the user logs in with username "standard_user" and password "wrong_pass"
    Then the login error should be displayed

  Scenario: Locked user is blocked
    When the user logs in with username "locked_user" and password "bank_sauce"
    Then the login error should be displayed

  Scenario: Empty credentials do not log in
    When the user submits the login form with empty fields
    Then the user should stay on the login page
