package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/Feature Files", //folder path of feature file
		glue= {"stepsDef","hooks"}, //with step defination and hooks => folder name of step def classes and hooks classes
		plugin= { "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },
		monochrome = true
		)
public class TestRunner extends AbstractTestNGCucumberTests {

}
