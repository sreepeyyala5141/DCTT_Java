@transfer
Feature: Bank transfer

  Background:
    Given the user is logged in as "standard_user"

  @TC-XFER-001 @smoke @P1 @high
  Scenario: Verify Internal Transfer Form Load
    When the user navigates to the transfer page
    Then the from account and to account dropdowns should be present
    And the amount input should be present

  # BLOCKED: the UI cannot reach this state. When the same account is chosen in From,
  # the To box switches automatically, so "same account" cannot be selected.
  # Reported on: <date>. Unblock when the test case is rewritten or the UI changes.
  @TC-XFER-002 @blocked @regression @P2 @medium
  Scenario: Verify Same Account Validation
    When the user navigates to the transfer page
    And the user selects the same account "High-Yield Savings" for from and to
    And the user enters the amount "100"
    And the user clicks review transfer
    Then the error "From and To accounts must be different" should be displayed
    
    @Tc-XFER-003 @regression @p2 @medium
    
    @TC-XFER-003 @regression @P2 @medium
   Scenario: Verify Insufficient Funds Validation
    When the user navigates to the transfer page
    And the user selects from account "Everyday Checking" and to account "High-Yield Savings"
    And the user enters an amount greater than the from account balance
    And the user clicks review transfer
    And the user confirms the transfer
    Then the error "Insufficient funds" should be displayed