package com.dctt.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.dctt.steps", "com.dctt.hooks"},
        tags = "not @blocked",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/report.html",
                "json:target/cucumber-reports/report.json"
        },
        monochrome = true

)
public class TestRunner extends AbstractTestNGCucumberTests {

    // false = scenarios run one after another (reliable on a laptop).
    // Change to true only when you want parallel runs, and set the thread count in a testng.xml.
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}