package hooks;

import core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utility.ScreenshotUtils;

public class CoreHooks extends DriverFactory
{
	@Before
	public void luanchBrowser()
	{
		super.setup();    //launching browse written in driverfactory
		
	}
	
	
	@After
	public void clearScenario(Scenario scenario) throws InterruptedException
	{
		if(scenario.isFailed())
		{
			ScreenshotUtils.captureScreenshot(driver, scenario.getName());
		}
			Thread.sleep(3000);
		super.tearDown();    //this method contains code for close browser
	}

}
