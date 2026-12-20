package com.dctt.driver;

import com.dctt.config.ConfigReader;
import java.net.MalformedURLException;
import java.net.URI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Creates one WebDriver per thread (ThreadLocal), so scenarios can run in parallel safely.
 * Selenium 4 downloads the matching browser driver by itself (Selenium Manager).
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void initDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        String remote = ConfigReader.get("remote.url");
        WebDriver driver;

        try {
            switch (browser) {
                case "chrome": {
                    ChromeOptions options = new ChromeOptions();
                    if (headless) {
                        options.addArguments("--headless=new");
                    }
                    options.addArguments("--window-size=1366,768", "--disable-gpu", "--no-sandbox",
                            "--disable-dev-shm-usage");
                    driver = remote.isEmpty()
                            ? new ChromeDriver(options)
                            : new RemoteWebDriver(URI.create(remote).toURL(), options);
                    break;
                }
                case "firefox": {
                    FirefoxOptions options = new FirefoxOptions();
                    if (headless) {
                        options.addArguments("-headless");
                    }
                    options.addArguments("--width=1366", "--height=768");
                    driver = remote.isEmpty()
                            ? new FirefoxDriver(options)
                            : new RemoteWebDriver(URI.create(remote).toURL(), options);
                    break;
                }
                case "edge": {
                    EdgeOptions options = new EdgeOptions();
                    if (headless) {
                        options.addArguments("--headless=new");
                    }
                    options.addArguments("--window-size=1366,768");
                    driver = remote.isEmpty()
                            ? new EdgeDriver(options)
                            : new RemoteWebDriver(URI.create(remote).toURL(), options);
                    break;
                }
                default:
                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browser + ". Use chrome, firefox or edge.");
            }
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid remote.url: " + remote, e);
        }

        DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Driver is not initialised. Hooks.setUp must run first.");
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
