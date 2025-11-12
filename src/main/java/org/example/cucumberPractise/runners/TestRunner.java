package org.example.cucumberPractise.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/main/java/org/example/cucumberPractise/features/Login.feature",
        glue ={"org.example.cucumberPractise.stepDefinitions"},
        plugin = {"pretty","html:target/cucumber-report.html"},
        monochrome = true,
        publish = true,
        tags = "@Testing"

)
public class TestRunner {


}
