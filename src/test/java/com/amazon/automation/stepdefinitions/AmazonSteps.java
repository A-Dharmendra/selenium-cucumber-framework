package com.amazon.automation.stepdefinitions;

import com.amazon.automation.base.BaseTest;
import com.amazon.automation.pages.AmazonHomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class AmazonSteps extends BaseTest {

    @Given("User launches the Amazon application")
    public void user_launches_the_amazon_application() {
        
    }

    @Then("Amazon homepage should be displayed")
    public void amazon_homepage_should_be_displayed() {
        waitForTitleContains("Amazon");
        AmazonHomePage homePage = new AmazonHomePage(getDriver());
        Assert.assertTrue(homePage.isLoaded());
    }
}