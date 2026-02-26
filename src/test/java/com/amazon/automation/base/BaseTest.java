package com.amazon.automation.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.amazon.automation.utils.ConfigReader;


public class BaseTest {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver getDriver() {
	    return driver.get();
	}

	public void setUp() {

		 driver.set(DriverFactory.createDriver());
		 getDriver().manage().window().maximize();
		 getDriver().get(ConfigReader.get("url"));
	}
	
	protected void waitForTitleContains(String text) {
	    WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.titleContains(text));
	}
	

	public void teardown() {
		
		if (getDriver() != null) {
			getDriver().quit();	
			driver.remove();
		}
	}
}
