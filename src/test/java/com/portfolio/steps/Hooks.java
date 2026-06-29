package com.portfolio.steps;

import com.portfolio.driver.DriverFactory;
import io.cucumber.java.After;

public class Hooks {
    @After
    public void tearDown() { DriverFactory.quit(); }
}
