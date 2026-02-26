package com.amazon.automation.stepdefinitions;

import com.amazon.automation.base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {

    @Before
    public void setUpScenario() {
        setUp();
    }

    @After
    public void tearDownScenario() {
        teardown();
        }
    }
