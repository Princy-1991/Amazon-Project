package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(features = "src/test/java/resources/features/login.feature", 
glue = { "Stepdefinition","hooks" }, 
plugin = { "pretty" },
monochrome = true

)
public class Testrunner extends AbstractTestNGCucumberTests {

}
