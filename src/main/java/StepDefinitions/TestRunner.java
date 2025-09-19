package StepDefinitions;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features",glue={"StepDefinitions"},
monochrome = true,
        //plugin = {"pretty","html:target/HtmlReport"
//plugin = {"pretty","json:target/JSONReport"
//plugin={"pretty","json:target/JSONReport/report.json"}
plugin={"pretty","junit:target/JUnitReport/report.xml"},
        tags = "@smoketest"

        )

public class TestRunner {
}
