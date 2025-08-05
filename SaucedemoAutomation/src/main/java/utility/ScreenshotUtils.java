package utility;

import java.io.File;


import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtils 
{
	public static void captureScreenshot(WebDriver driver,String scenarioName)
	{
	//String timestamp1=LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
	    //or
	String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	scenarioName=scenarioName.replaceAll("[^a-zA-Z0-9]","_");
	String screenshotName=scenarioName+"_"+timestamp+ ".png";
	String path="target/AllureScreenshot/"+screenshotName;
	
	//TakesScreenshot t=(TakesScreenshot)driver;
	File srcFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File desFile=Paths.get(path).toFile();
	try
	{
	FileHandler.copy(srcFile, desFile);
	      //or
	//FileUtils.copyFile(srcFile, desFile);
	}
	catch(IOException e)
	{
		System.err.println("Failed to copy screenshot");
		e.printStackTrace();
	}
	
    }
}
