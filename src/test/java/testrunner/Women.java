package testrunner;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@Test
@CucumberOptions(
		features="C:\\Users\\Dell\\eclipse-workspace\\MonteCarlo2\\src\\test\\resources\\Women.feature",
		glue="StepDefinitions")

public class Women extends AbstractTestNGCucumberTests{

}
