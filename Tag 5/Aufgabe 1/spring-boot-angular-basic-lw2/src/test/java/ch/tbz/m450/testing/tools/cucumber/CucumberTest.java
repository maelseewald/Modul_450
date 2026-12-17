package ch.tbz.m450.testing.tools.cucumber;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.JUNIT_PLATFORM_NAMING_STRATEGY_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

// Runner: startet die Cucumber-Engine über JUnit 5, damit "mvn test" bzw. IntelliJ die Features ausführt.
// - SelectClasspathResource: wo die .feature-Dateien liegen
// - GLUE: in welchem Package die Step-Definitionen liegen
// - PLUGIN: "pretty" gibt die Szenarien lesbar in der Konsole aus
// - NAMING_STRATEGY "long": nötig, damit Maven Surefire die Szenarien zählt und fehlgeschlagene den Build rot machen
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "ch.tbz.m450.testing.tools.cucumber")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
@ConfigurationParameter(key = JUNIT_PLATFORM_NAMING_STRATEGY_PROPERTY_NAME, value = "long")
public class CucumberTest {
}
