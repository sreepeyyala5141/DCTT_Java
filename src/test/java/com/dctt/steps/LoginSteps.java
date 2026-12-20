package com.dctt.steps;

import com.dctt.config.ConfigReader;
import com.dctt.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private final TestContext context;

    // PicoContainer injects TestContext here
    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user is on the bank login page")
    public void theUserIsOnTheBankLoginPage() {
        context.bankLogin().openPage();
    }

 // Reusable login for any feature that needs a logged in user
    @Given("the user is logged in as {string}")
    public void theUserIsLoggedInAs(String username) {

        String password = ConfigReader.get("demo.password");
        if (password.isEmpty()) {
            throw new IllegalStateException(
                "demo.password is not set. Run with -Ddemo.password=... or set DEMO_PASSWORD");
        }

        context.bankLogin().openPage();
        context.bankLogin().login(username, password);

        Assert.assertTrue(
            context.bankLogin().isDashboardDisplayed(),
            "Login failed for user " + username +
            ". Current URL: " + context.bankLogin().currentUrl()
        );
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String username, String password) {
        context.bankLogin().login(username, password);
    }

    @When("the user submits the login form with empty fields")
    public void theUserSubmitsEmptyForm() {
        context.bankLogin().login("", "");
    }

    @Then("the dashboard should be displayed")
    public void theDashboardShouldBeDisplayed() {
        Assert.assertTrue(context.bankLogin().isDashboardDisplayed(),
                "Dashboard was not displayed. Current URL: " + context.bankLogin().currentUrl());
    }

    @Then("the login error should be displayed")
    public void theLoginErrorShouldBeDisplayed() {
        Assert.assertTrue(context.bankLogin().isErrorDisplayed(), "Login error banner was not displayed");
    }

    @Then("the user should stay on the login page")
    public void theUserShouldStayOnTheLoginPage() {
        Assert.assertTrue(context.bankLogin().isOnLoginPage(),
                "Expected to stay on login page. Current URL: " + context.bankLogin().currentUrl());
    }
}