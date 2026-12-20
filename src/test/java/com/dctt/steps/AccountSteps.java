package com.dctt.steps;

import com.dctt.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AccountSteps {

    private final TestContext context;

    public AccountSteps(TestContext context) {
        this.context = context;
    }

    @When("the user navigates to the accounts page")
    public void theUserNavigatesToTheAccountsPage() {
        context.accounts().openAccountsPage();
        Assert.assertTrue(context.accounts().isAccountsPageDisplayed(),
                "Accounts page did not open. Current URL: " + context.accounts().currentUrl());
    }

    @Then("the checking and savings accounts should be listed")
    public void theCheckingAndSavingsAccountsShouldBeListed() {
        Assert.assertTrue(context.accounts().isCheckingAccountListed(), "Checking account is not listed");
        Assert.assertTrue(context.accounts().isSavingsAccountListed(), "Savings account is not listed");
    }

    // ---------- TC-ACC-022 ----------
    @When("the user clicks on the checking account")
    public void theUserClicksOnTheCheckingAccount() {
        context.accounts().clickCheckingAccount();
    }

    @Then("the account details should be displayed")
    public void theAccountDetailsShouldBeDisplayed() {
        Assert.assertTrue(context.accounts().isAccountDetailsDisplayed(),
                "Account details were not displayed. URL: " + context.accounts().currentUrl()
                        + "\nPage text after click: " + context.accounts().pageSnapshot());
    }

    @Then("the account name should be visible")
    public void theAccountNameShouldBeVisible() {
        Assert.assertTrue(context.accounts().isAccountNameVisible(),
                "Account name is not visible.\nPage text: " + context.accounts().pageSnapshot());
    }

    @Then("the account type should be visible")
    public void theAccountTypeShouldBeVisible() {
        Assert.assertTrue(context.accounts().isAccountTypeVisible(),
                "Account type is not visible.\nPage text: " + context.accounts().pageSnapshot());
    }

    @Then("the account number should be masked")
    public void theAccountNumberShouldBeMasked() {
        Assert.assertTrue(context.accounts().isAccountNumberMasked(),
                "Account number is not masked (expected ****1234).\nPage text: "
                        + context.accounts().pageSnapshot());
    }

    // ---------- TC-ACC-003 ----------
    @Then("the overdraft warning indicator should be present on the checking account")
    public void theOverdraftWarningIndicatorShouldBePresentOnTheCheckingAccount() {
        Assert.assertTrue(context.accounts().isOverdraftIndicatorShownOnCheckingAccount(),
                "No overdraft indicator found on the checking account."
                        + "\nChecking row: " + context.accounts().checkingRowText()
                        + "\nPage text: " + context.accounts().pageSnapshot());
    }
}