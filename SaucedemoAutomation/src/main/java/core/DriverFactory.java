package core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;
import config.EnvironmentConfig;

//other name given to this class ->Base,BaseTest,DriverTest.DriverFactory
public class DriverFactory 
{
  public static WebDriver driver;
  public static EnvironmentConfig envConfig;
  
  //launchBrowser / browesrSetup
  public void setup()
  {  
	  envConfig=ConfigReader.getActiveEnvironment();
	  driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  String baseURL=envConfig.getBaseURL();
	  driver.get(baseURL);
	}
  //closeBrowser /endBrowser / endSession
  public void tearDown()
  {
	  if(driver!=null)
	  {
		  driver.quit();
	  }
  }
}
