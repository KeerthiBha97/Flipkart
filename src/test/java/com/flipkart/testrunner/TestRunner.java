package com.flipkart.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features ="C:\\Users\\Keerthana\\eclipse\\java-2024-122\\eclipse\\Flipkart\\src\\test\\resources\\Features\\Search.feature",
                 glue ="com.filpkart.stepdefinition",
                 monochrome =true,
                 dryRun=false,
                 plugin = {"html:target/index.html","json:target/report.json"},
                 tags="@Search"
                 )



public class TestRunner {

}
