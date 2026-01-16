package com.shaffan.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features", // Where are the .feature files?
        glue = "com.shaffan.stepdefs",            // Where are the Step Defs & Hooks?
        plugin = {
                "pretty",                         // Prints nice logs in console
                "html:target/cucumber-reports.html" // Generates a basic HTML report
        },
        monochrome = true,
        tags = "@smoke"                           // Only run scenarios with this tag
)
public class TestRunner extends AbstractTestNGCucumberTests {

	@Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
