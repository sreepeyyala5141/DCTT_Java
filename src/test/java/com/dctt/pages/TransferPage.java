package com.dctt.pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.dctt.config.ConfigReader;

public class TransferPage extends BasePage {

    private static final By TransferMenu = By.xpath("//span[text()='Transfer']");

    // Confirmed from your screenshots of the page HTML
    private static final By FROM_ACCOUNT = By.cssSelector("[data-testid='transfer-from-select']");
    private static final By TO_ACCOUNT = By.cssSelector("[data-testid='transfer-to-select']");

    // CONFIRM THESE in Chrome DevTools (not seen yet). Written from the labels on the page.
    private static final By AMOUNT_INPUT = By.xpath(
            "(//*[contains(normalize-space(text()),'Amount')]/following::input[1])[1]");
    private static final By REVIEW_BUTTON = By.xpath(
            "//button[normalize-space(.)='Review Transfer']");
    private static final By CONFIRM_BUTTON = By.xpath("//button[normalize-space(.)='Confirm Transfer']");
    private static final By ANY_OPTION = By.xpath("//*[@role='option']");

    // The full text of the option the test clicked, for example "Everyday Checking — $4,250.00".
    // The box itself shows only an internal id such as "acc-checking-1" after a choice.
    private String fromChoice;
    private String toChoice;

    public TransferPage(WebDriver driver) {
        super(driver);
    }

    // ---------- navigation ----------
    public void openTransferPage() {
        click(TransferMenu);
        if (!urlContains("(?i)transfer", 5)) {
            open(ConfigReader.get("base.url") + "/transfer");
        }
    }

    public boolean isTransferPageDisplayed() {
        return urlContains("(?i)transfer", 15);
    }

    // ---------- TC-XFER-001 ----------
    public boolean areFromAndToDropdownsPresent() {
        return isVisible(FROM_ACCOUNT, 10) && isVisible(TO_ACCOUNT, 10);
    }

    public boolean isAmountInputPresent() {
        return isVisible(AMOUNT_INPUT, 10);
    }

    // ---------- TC-XFER-002 and TC-XFER-003 ----------
    public void selectFromAccount(String partialText) {
        fromChoice = selectOption(FROM_ACCOUNT, partialText);
    }

    public void selectToAccount(String partialText) {
        toChoice = selectOption(TO_ACCOUNT, partialText);
    }

    public void enterAmount(String amount) {
        type(AMOUNT_INPUT, amount);
    }

    public void clickReviewTransfer() {
        click(REVIEW_BUTTON);
    }
    
    public void ClickConfirmTransfer() {
    	click(CONFIRM_BUTTON);
    	
    }

    public boolean isErrorDisplayed(String message) {
        By error = By.xpath("//*[contains(normalize-space(text()),'" + message + "')]");
        return isVisible(error, 10);
    }

    // The option the test chose, for example "Everyday Checking — $4,250.00".
    // If nothing was chosen yet, falls back to whatever the box shows.
    public String selectedFromText() {
        return fromChoice != null ? fromChoice : find(FROM_ACCOUNT).getText().trim();
    }

    public String selectedToText() {
        return toChoice != null ? toChoice : find(TO_ACCOUNT).getText().trim();
    }

    // What the boxes really show on screen right now (for failure messages)
    public String rawFromBoxText() {
        return find(FROM_ACCOUNT).getText().replace("\n", " ").trim();
    }

    public String rawToBoxText() {
        return find(TO_ACCOUNT).getText().replace("\n", " ").trim();
    }

    // Picks an option whose text contains partialText and returns that option's full text
    private String selectOption(By dropdown, String partialText) {
        WebElement element = find(dropdown);

        // A normal <select> element
        if ("select".equalsIgnoreCase(element.getTagName())) {
            Select select = new Select(element);
            List<String> available = new ArrayList<>();
            for (WebElement option : select.getOptions()) {
                String text = option.getText().replace("\n", " ").trim();
                available.add(text);
                if (text.contains(partialText)) {
                    select.selectByVisibleText(option.getText());
                    return text;
                }
            }
            throw new IllegalStateException(
                    "No option containing '" + partialText + "'. Options found: " + available);
        }

        // A custom dropdown (button with role=combobox): open it, then click the first VISIBLE match
        element.click();
        By optionLocator = By.xpath(
                "//*[@role='option'][contains(normalize-space(.),'" + partialText + "')]");
        WebElement chosen;
        try {
            chosen = wait.until((WebDriver d) -> {
                for (WebElement option : d.findElements(optionLocator)) {
                    if (option.isDisplayed()) {
                        return option;
                    }
                }
                return null;
            });
        } catch (TimeoutException e) {
            throw new IllegalStateException("No option containing '" + partialText
                    + "' in this dropdown. Options shown: " + visibleOptionTexts(), e);
        }

        String chosenText = chosen.getText().replace("\n", " ").trim();
        chosen.click();

        // The click worked if the dropdown button reports that it is closed again
        try {
            wait.until(ExpectedConditions.attributeToBe(dropdown, "aria-expanded", "false"));
        } catch (TimeoutException e) {
            throw new IllegalStateException("Clicked '" + chosenText
                    + "' but the dropdown did not close", e);
        }
        return chosenText;
    }

    private List<String> visibleOptionTexts() {
        List<String> texts = new ArrayList<>();
        for (WebElement option : driver.findElements(ANY_OPTION)) {
            if (option.isDisplayed()) {
                texts.add(option.getText().replace("\n", " ").trim());
            }
        }
        return texts;
    }

    // Shows what is on the screen. Used in failure messages.
    public String pageSnapshot() {
        String text = driver.findElement(By.tagName("body")).getText().replace("\n", " | ");
        return text.substring(0, Math.min(800, text.length()));
    }
}