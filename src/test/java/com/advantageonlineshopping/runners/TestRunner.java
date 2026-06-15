package com.advantageonlineshopping.runners;

import org.junit.platform.suite.api.*;
import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
// 1. Tell JUnit exactly where to look for feature files in src/test/resources
@SelectClasspathResource("com/advantageonlineshopping/features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, 
        value = "pretty, html:target/cucumber-reports/cucumber.html, json:target/cucumber-reports/cucumber.json")
// 2. Point glue strictly to your stepdefinitions package path
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, 
        value = "com.advantageonlineshopping.stepdefinitions, com.advantageonlineshopping.hooks")
// 3. Make sure the tag matches a tag that actually exists in your login.feature file
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@login") 
public class TestRunner {
}