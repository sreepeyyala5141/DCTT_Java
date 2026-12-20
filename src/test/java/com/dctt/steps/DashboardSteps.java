package com.dctt.steps;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.testng.Assert;

import com.dctt.context.TestContext;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashboardSteps {
    private final TestContext context;
    private BigDecimal expectedSum;

    public DashboardSteps(TestContext context) { this.context = context; }

    @When("the user navigates to the dashboard")
    public void theUserNavigatesToTheDashboard() { context.dashboard().openDashboard(); }

    @Then("the welcome message should be visible")
    public void theWelcomeMessageShouldBeVisible() {
        Assert.assertTrue(context.dashboard().isWelcomeMessageVisible(),
                "Welcome message was not visible. Current URL: " + context.dashboard().currentUrl());
    }

    @When("the user adds up the checking and savings account balances")
    public void theUserAddsUpTheAccountBalances() {
        context.dashboard().openAccounts();
        BigDecimal checking = context.dashboard().getAccountBalance("Checking");
        BigDecimal savings = context.dashboard().getAccountBalance("Savings");
        expectedSum = checking.add(savings);
        context.dashboard().openDashboard();
    }

    @Then("the total balance should equal the sum of the account balances")
    public void theTotalBalanceShouldEqualTheSum() {
        BigDecimal actual = context.dashboard().getTotalBalance();
        Assert.assertEquals(actual.compareTo(expectedSum), 0,
                "Total balance " + actual + " does not match the sum of accounts " + expectedSum);
    }

    @When("the user locates the recent transactions widget")
    public void theUserLocatesTheRecentTransactionsWidget() {
        Assert.assertTrue(context.dashboard().isRecentTransactionsWidgetVisible(),
                "Recent Transactions widget was not found");
    }

    @Then("at most {int} transactions should be shown")
    public void atMostTransactionsShouldBeShown(int max) {
        List<String> rows = context.dashboard().getRecentTransactionRows();
        Assert.assertFalse(rows.isEmpty(), "No transactions were found in the widget");
        Assert.assertTrue(rows.size() <= max,
                "Expected at most " + max + " transactions but found " + rows.size());
    }

    @Then("the transactions should be sorted by date descending")
    public void theTransactionsShouldBeSortedByDateDescending() {
        List<LocalDate> dates = context.dashboard().getRecentTransactionDates();
        for (int i = 0; i < dates.size() - 1; i++) {
            Assert.assertFalse(dates.get(i).isBefore(dates.get(i + 1)),
                    "Not sorted descending at position " + i + ": " + dates);
        }
    }
}