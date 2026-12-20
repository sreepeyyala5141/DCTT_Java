@dashboard
Feature: Bank dashboard

  Background:
    Given the user is logged in as "standard_user"

  @TC-DASH-001 @smoke @P1 @high
  Scenario: Verify Dashboard Load
    When the user navigates to the dashboard
    Then the welcome message should be visible

  @TC-DASH-002 @smoke @P1 @high
  Scenario: Verify Total Balance Display
    When the user navigates to the dashboard
    And the user adds up the checking and savings account balances
    Then the total balance should equal the sum of the account balances

  @TC-DASH-003 @regression @P2 @medium
  Scenario: Verify Recent Transactions Widget
    When the user navigates to the dashboard
    And the user locates the recent transactions widget
    Then at most 5 transactions should be shown
    And the transactions should be sorted by date descending