package com.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= {"src/test/resources/Feature/facebooklogin.feature"},glue= {"com.stepdefinition"},dryRun=false,monochrome=true,
plugin= {"pretty","html:target/report.html","json:target/reportnew.json"},tags="@Ezhil")
public class TestRunner {

}
