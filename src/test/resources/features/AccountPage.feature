@accounts
Feature: Bank accounts

  @TC-ACC-001 @smoke @P1 @high
  Scenario: Verify Accounts List Load
    Given the user is logged in as "standard_user"
    When the user navigates to the accounts page
    Then the checking and savings accounts should be listed

  @TC-ACC-022 @regression @P2 @high
  Scenario: Verify Account Details Load
    Given the user is logged in as "standard_user"
    When the user navigates to the accounts page
    And the user clicks on the checking account
    Then the account details should be displayed
    And the account name should be visible
    And the account type should be visible
    And the account number should be masked

  @TC-ACC-003 @regression @P2 @medium
  Scenario: Verify Overdraft Banner
    Given the user is logged in as "overdraft_user"
    When the user navigates to the accounts page
    Then the overdraft warning indicator should be present on the checking account
    
    