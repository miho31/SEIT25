package io.cucumber;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource ("io/cucumber/features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "io.cucumber.glue, io.cucumber.core")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report/cucumber.html")
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@BasicAuth or @SortableTable1 or @ListOfExpectedLinks")
public class RunCucumberTest {
}
