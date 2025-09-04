package com.dc.bdd.common.runner_files;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.dc.bdd.integrations.NG_listners.MobileEvent;
import com.dc.bdd.integrations.NG_listners.SuiteEvent;
import io.cucumber.testng.CucumberFeatureWrapper;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.PickleEventWrapper;
import io.cucumber.testng.TestNGCucumberRunner;

@Listeners({ SuiteEvent.class, MobileEvent.class })
@CucumberOptions(features = { "src/test/resources/MobileFeatures" }, glue = { "com/dc/bdd/mobile/step_definitions",
		"com/dc/bdd/common/hooks" }, tags = { "@IOSAPP" }, plugin = { "pretty", "html:target/site/cucumber-pretty",
				"json:target/cucumber/cucumber.json" }, monochrome = true, strict = true, dryRun = false)
public class MobileRunner {

	private TestNGCucumberRunner testNGCucumberRunner;

	@BeforeClass(alwaysRun = true)
	public void setUpClass() throws Exception {
		testNGCucumberRunner = new TestNGCucumberRunner(this.getClass());
		System.out.println("@Before class mobile runner");
	}

	@Parameters({"plartform", "udid", "systemPort", "deviceName"})
	@Test(groups = "cucumber", description = "Run Cucumber Scenario", dataProvider = "scenarios")
	public void scenario(PickleEventWrapper pickleEventWrapper, CucumberFeatureWrapper cucumberFeatureWrapper)
			throws Throwable {
		testNGCucumberRunner.runScenario(pickleEventWrapper.getPickleEvent());
		System.out.println("@test test mobile runner");
	}

	@DataProvider(parallel = false)
	public Object[][] scenarios() {
		System.out.println("@Data provider mobile runner");
		return testNGCucumberRunner.provideScenarios();
	}

	@AfterClass(alwaysRun = true)
	public void tearDownClass() {
		System.out.println("@Afterclass mobile runner");
		testNGCucumberRunner.finish();
	}
}