package com.omrbranch.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(tags="@login",dryRun=false,plugin={"pretty","json:target//output.json"},glue = "com.omrbranch.stepdefinitionpackage", 
features = "C:\\Users\\user\\eclipse-workspace\\OmrBranchHotelAppProject\\src\\test\\resources\\Features")


public class TestRunnerClass {

}
