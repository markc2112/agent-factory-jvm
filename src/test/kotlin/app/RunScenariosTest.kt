package app

import io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME
import io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME
import org.junit.platform.suite.api.ConfigurationParameter
import org.junit.platform.suite.api.IncludeEngines
import org.junit.platform.suite.api.SelectClasspathResource
import org.junit.platform.suite.api.Suite

// Runs every .feature file under src/test/resources/features with the step definitions in app.steps.
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "app.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, junit:build/test-results/cucumber.xml")
class RunScenariosTest
