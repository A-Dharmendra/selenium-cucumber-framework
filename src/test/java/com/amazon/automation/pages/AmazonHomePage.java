package com.amazon.automation.pages;

import org.openqa.selenium.WebDriver;

public class AmazonHomePage {

	
	private WebDriver driver;
	
	public AmazonHomePage(WebDriver driver) {

	this.driver=driver;
		
	}
	
	public String getPageTitle() {
		return driver.getTitle();

	}
	
	
	public boolean isLoaded() {
	    return driver.getTitle().contains("Amazon") &&
	           driver.getCurrentUrl().contains("amazon");
	}
	
}

