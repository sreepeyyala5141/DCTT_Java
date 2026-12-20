package com.dctt.pages;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.dctt.config.ConfigReader;
import com.dctt.utils.ParseUtils;

public class DashboardPage extends BasePage {

    // CONFIRM THESE LOCATORS in Chrome DevTools
    private static final By WELCOME = By.xpath(
            "//*[contains(translate(normalize-space(text()),"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'welcome')]");

    private static final By TOTAL_VALUE = By.xpath(
            "//*[@data-testid='stat-card' and @data-metric='net-worth']"
                    + "//p[contains(normalize-space(.), '$')]");

    private static final By RECENT_TX_HEADING =
            By.xpath("//*[normalize-space(text())='Recent Transactions']");

    private static final By RECENT_TX_ROWS = By.xpath(
            "//*[normalize-space(text())='Recent Transactions']"
                    + "/ancestor::*[.//tr[td] or .//li][1]//*[self::tr[td] or self::li]");

    public DashboardPage(WebDriver driver) { super(driver); }

    private By accountBalance(String label) {
        return By.xpath("(//*[contains(normalize-space(text()),'" + label + "')]"
                + "/following::*[contains(text(),'$')])[1]");
    }

    public void openDashboard() {
        if (!currentUrl().toLowerCase().contains("dashboard")) {
            open(ConfigReader.get("base.url") + "/dashboard");
        }
    }

    public void openAccounts() {
        if (!currentUrl().toLowerCase().contains("/accounts")) {
            open(ConfigReader.get("base.url") + "/accounts");
        }
    }

    public boolean isWelcomeMessageVisible() { return isVisible(WELCOME, 15); }

    public BigDecimal getAccountBalance(String label) {
        return ParseUtils.parseMoney(getText(accountBalance(label)));
    }

    public BigDecimal getTotalBalance() {
        return ParseUtils.parseMoney(getText(TOTAL_VALUE));
    }

    public boolean isRecentTransactionsWidgetVisible() { return isVisible(RECENT_TX_HEADING, 10); }

    public List<String> getRecentTransactionRows() {
        find(RECENT_TX_ROWS);
        return driver.findElements(RECENT_TX_ROWS).stream()
                .map(WebElement::getText)
                .filter(text -> !text.isBlank())
                .collect(Collectors.toList());
    }
    public void debugAccountElements() {

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());

        driver.findElements(By.xpath("//*[contains(.,'Checking')]"))
              .forEach(element -> {
                  System.out.println("CHECKING HTML: "
                          + element.getAttribute("outerHTML"));
              });

        driver.findElements(By.xpath("//*[contains(.,'Savings')]"))
              .forEach(element -> {
                  System.out.println("SAVINGS HTML: "
                          + element.getAttribute("outerHTML"));
              });
    }
    public List<LocalDate> getRecentTransactionDates() {
        return getRecentTransactionRows().stream()
                .map(ParseUtils::extractDate)
                .collect(Collectors.toList());
    }
}