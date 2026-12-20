package com.dctt.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.dctt.config.ConfigReader;

public class AccountPage extends BasePage {

    // ---------- accounts list ----------
    private static final By Checking = By.xpath("//span[text()='Checking']");
    private static final By Savings = By.xpath("//span[text()='Savings']");
    private static final By AccountButton = By.xpath("//span[text()='Accounts']");

    private static final By VIEW_CHECKING = By.xpath(
            "(//tr[.//p[text()='****4321']]//*[normalize-space(text())='View'])[1]");
    private static final By VIEW_SAVINGS = By.xpath(
            "(//tr[.//p[text()='****8765']]//*[normalize-space(text())='View'])[1]");

    // ---------- account details ----------
    private static final By DETAILS_PANEL = By.xpath("//*[@role='dialog' or @aria-modal='true']");
    private static final By DETAILS_HEADING = By.xpath(
            "//*[contains(normalize-space(text()),'Account Details')"
                    + " or contains(normalize-space(text()),'Account Information')]");
    private static final By ACCOUNT_NAME = By.xpath(
            "//*[normalize-space(text())='Everyday Checking']");
    private static final By ACCOUNT_TYPE_LABEL = By.xpath(
            "//*[normalize-space(text())='Checking']");
    private static final By MASKED_NUMBERS = By.xpath("//*[contains(text(),'****')]");

    // ---------- overdraft (TC-ACC-003) ----------
    // The table row of the account whose type is Checking
    private static final By CHECKING_ROW = By.xpath(
            "//tr[.//*[normalize-space(text())='Checking']]");
    // Any text containing "overdr" (Overdrawn, Overdraft) inside that row, ignoring letter case
    private static final By OVERDRAFT_INDICATOR_IN_CHECKING_ROW = By.xpath(
            "//tr[.//*[normalize-space(text())='Checking']]"
                    + "//*[contains(translate(normalize-space(text()),"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'overdr')]");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    // ---------- TC-ACC-001 ----------
    public void openAccountsPage() {
        click(AccountButton);
        if (!urlContains("(?i)accounts", 5)) {
            open(ConfigReader.get("base.url") + "/accounts");   // the click did not register, go directly
        }
    }

    public boolean isAccountsPageDisplayed() {
        return urlContains("(?i)accounts", 15);
    }

    public boolean isCheckingAccountListed() {
        return isVisible(Checking, 10);
    }

    public boolean isSavingsAccountListed() {
        return isVisible(Savings, 10);
    }

    // ---------- TC-ACC-022 ----------
    public void clickCheckingAccount() {
        click(VIEW_CHECKING);
    }

    public void clickSavingsAccount() {
        click(VIEW_SAVINGS);
    }

    public boolean isAccountDetailsDisplayed() {
        return urlContains("(?i)accounts/[^/?#]+", 5)
                || isVisible(DETAILS_PANEL, 5)
                || isVisible(DETAILS_HEADING, 5);
    }

    public boolean isAccountNameVisible() {
        return isVisible(ACCOUNT_NAME, 10);
    }

    public boolean isAccountTypeVisible() {
        return isVisible(ACCOUNT_TYPE_LABEL, 10);
    }

    public boolean isAccountNumberMasked() {
        find(MASKED_NUMBERS);
        List<WebElement> numbers = driver.findElements(MASKED_NUMBERS);
        for (WebElement number : numbers) {
            if (!number.getText().trim().matches("\\*{4}\\d{4}")) {
                return false;
            }
        }
        return !numbers.isEmpty();
    }

    // ---------- TC-ACC-003 ----------
    public boolean isOverdraftIndicatorShownOnCheckingAccount() {
        return isVisible(OVERDRAFT_INDICATOR_IN_CHECKING_ROW, 10);
    }

    // Text of the checking row, used in failure messages so you can see what is really shown
    public String checkingRowText() {
        try {
            return driver.findElement(CHECKING_ROW).getText().replace("\n", " | ");
        } catch (NoSuchElementException e) {
            return "(no table row with a Checking account was found)";
        }
    }

    // Shows what is on the screen. Used in failure messages.
    public String pageSnapshot() {
        String text = driver.findElement(By.tagName("body")).getText().replace("\n", " | ");
        return text.substring(0, Math.min(800, text.length()));
    }
}