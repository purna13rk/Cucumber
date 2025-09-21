package com.sft.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features",
        glue = {"com/sft/steps", "com/sft/hooks"},
        tags = "@smoke and @bug"
)
public class WebRunner extends AbstractTestNGCucumberTests {
}
