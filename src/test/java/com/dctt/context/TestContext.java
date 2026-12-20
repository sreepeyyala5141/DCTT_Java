package com.dctt.context;

import com.dctt.driver.DriverFactory;
import com.dctt.pages.LoginPage;
import com.dctt.pages.TransferPage;
import com.dctt.pages.AccountPage;
import com.dctt.pages.DashboardPage;

/**
 * One TestContext is created per scenario and injected into step classes by PicoContainer.
 * Register every page object here (created lazily, when a step first asks for it).
 */
public class TestContext {

    private LoginPage bankLoginPage;
    private DashboardPage dashboardPage;
    private AccountPage accountPage;
    private TransferPage transferPage;

    public LoginPage bankLogin() {
        if (bankLoginPage == null) {
            bankLoginPage = new LoginPage(DriverFactory.getDriver());
        }
        return bankLoginPage;
    }

    public DashboardPage dashboard() {
        if (dashboardPage == null) {
            dashboardPage = new DashboardPage(DriverFactory.getDriver());
        }
        return dashboardPage;
    }
    
    public AccountPage accounts() {
        if (accountPage == null) {
            accountPage = new AccountPage(DriverFactory.getDriver());
        }
        return accountPage;
    }
    public TransferPage transfer() {
        if (transferPage == null) {
            transferPage = new TransferPage(DriverFactory.getDriver());
        }
        return transferPage;
    }
}