package com.dctt.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.dctt.config.ConfigReader;

public class SendMoneyPage extends BasePage{

	protected SendMoneyPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	private static final By SendMoneyMenu = By.xpath("//span[text()='Send Money']");

	private static final By FROM_ACCOUNT = By.xpath(
	        "(//*[contains(normalize-space(text()),'From Account')]/following::*[@role='combobox'][1])[1]");
	private static final By PAYEE_DROPDOWN = By.xpath(
	        "(//*[normalize-space(text())='Payee']/following::*[@role='combobox'][1])[1]");
	private static final By ADD_PAYEE_LINK = By.xpath(
	        "(//*[normalize-space(text())='Payee']/following::*[self::button or self::a]"
	                + "[contains(normalize-space(.),'Add')])[1]");
	
	public void openTransferPage() {
        click(SendMoneyMenu);
        if (!urlContains("(?i)transfer", 5)) {
            open(ConfigReader.get("base.url") + "/transfer");
        }
    }
	
	 public boolean isSendMoneyPageDisplayed() {
		 return urlContains("(?i)sendmoney",15);
	 }
	 
	 public boolean areFromAndToDropdownsPresent() {
		return isVisible(FROM_ACCOUNT,10) && isVisible(PAYEE_DROPDOWN,10);
		 
	 }
	 
	 public boolean isAddPayeeLinkPresent() {
		 return isVisible(ADD_PAYEE_LINK,10);
	 }
	public void clickAddPayeeLink() {
		click(ADD_PAYEE_LINK);
	}
	
	public boolean isAddPayeePageDisplayed() {
		return  urlContains("(?i)addpayee",15);
		
	}
	
}