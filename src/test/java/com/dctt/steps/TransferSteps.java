package com.dctt.steps;

import com.dctt.context.TestContext;
import com.dctt.utils.ParseUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import org.testng.Assert;

public class TransferSteps {

    private final TestContext context;

    public TransferSteps(TestContext context) {
        this.context = context;
    }

    @When("the user navigates to the transfer page")
    public void theUserNavigatesToTheTransferPage() {
        context.transfer().openTransferPage();
        Assert.assertTrue(context.transfer().isTransferPageDisplayed(),
                "Transfer page did not open. Current URL: " + context.transfer().currentUrl());
    }

    // ---------- TC-XFER-001 ----------
    @Then("the from account and to account dropdowns should be present")
    public void theFromAndToDropdownsShouldBePresent() {
        Assert.assertTrue(context.transfer().areFromAndToDropdownsPresent(),
                "From Account / To Account dropdowns were not found.\nPage text: "
                        + context.transfer().pageSnapshot());
    }

    @Then("the amount input should be present")
    public void theAmountInputShouldBePresent() {
        Assert.assertTrue(context.transfer().isAmountInputPresent(),
                "Amount input was not found.\nPage text: " + context.transfer().pageSnapshot());
    }

    // ---------- TC-XFER-002 ----------
    @When("the user selects the same account {string} for from and to")
    public void theUserSelectsTheSameAccountForFromAndTo(String account) {
        // The To list hides the account that is chosen in From, so choose To first, then From.
        context.transfer().selectToAccount(account);
        context.transfer().selectFromAccount(account);
    }

    // ---------- TC-XFER-003 ----------
    @When("the user selects from account {string} and to account {string}")
    public void theUserSelectsFromAndToAccounts(String from, String to) {
        context.transfer().selectFromAccount(from);
        context.transfer().selectToAccount(to);
    }

    @When("the user enters an amount greater than the from account balance")
    public void theUserEntersAnAmountGreaterThanTheFromAccountBalance() {
        // The chosen option text looks like "Everyday Checking — $4,250.00".
        // Keep only the money part, from the "$" sign, so a hyphen in the name is ignored.
        String fromText = context.transfer().selectedFromText();
        BigDecimal balance = ParseUtils.parseMoney(fromText.substring(fromText.indexOf('$')));
        String tooMuch = balance.add(BigDecimal.ONE).setScale(2).toPlainString();
        context.transfer().enterAmount(tooMuch);
    }

    // ---------- shared ----------
    @When("the user enters the amount {string}")
    public void theUserEntersTheAmount(String amount) {
        context.transfer().enterAmount(amount);
    }

    @When("the user clicks review transfer")
    public void theUserClicksReviewTransfer() {
        context.transfer().clickReviewTransfer();
    }
    
    @When("the user confirms the transfer")
    public void theUserConfirmsTheTransfer() {
        context.transfer().ClickConfirmTransfer();
    }

    @Then("the error {string} should be displayed")
    public void theErrorShouldBeDisplayed(String message) {
        Assert.assertTrue(context.transfer().isErrorDisplayed(message),
                "Error '" + message + "' was not displayed."
                        + "\nOption chosen in From: " + context.transfer().selectedFromText()
                        + "\nOption chosen in To:   " + context.transfer().selectedToText()
                        + "\nFrom box shows now: " + context.transfer().rawFromBoxText()
                        + "\nTo box shows now:   " + context.transfer().rawToBoxText()
                        + "\nPage text: " + context.transfer().pageSnapshot());
    }
}