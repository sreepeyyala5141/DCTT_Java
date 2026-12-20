
package com.dctt.pages;

import com.dctt.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By USERNAME =
            By.cssSelector("[data-testid='login-username-input']");

    private static final By PASSWORD =
            By.cssSelector("[data-testid='login-password-input']");

    private static final By SUBMIT =
            By.cssSelector("button[type='submit']");

    private static final By ERROR_BANNER =
            By.cssSelector("[data-testid='login-error-banner']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open(ConfigReader.get("base.url") + "/login");

        find(USERNAME);
        find(PASSWORD);
    }

    public void login(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(SUBMIT);
    }

    public boolean isDashboardDisplayed() {
        return urlContains("dashboard", 15);
    }

    public boolean isErrorDisplayed() {
        return isVisible(ERROR_BANNER, 10);
    }

    public boolean isOnLoginPage() {
        return currentUrl().toLowerCase().contains("login");
    }
}
