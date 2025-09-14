package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {".//Features/Customer.feature",".//Features/LoginFeature.feature"},
//		features = ".//Features/",
		glue = "StepDefinition",
		dryRun = false,
		monochrome = false,
		tags = "@sanity",
		plugin = {"pretty", "junit:target/cucumber-reports/report_xml.xml"}
		)
//plugin = {"pretty", "html:target/cucumber-reports/reports1.html"}
public class Run {

}
