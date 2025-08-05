package test;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import pages.HomePage;
import pages.LoginPage;

public class TestClass 
{
	public static void main(String[] args) throws InterruptedException
	{
		System.out.println("welcome");
		
		ChromeOptions options=new ChromeOptions();
		//options.addArguments("--incognito");
		//options.addArguments("--disable-save-password-bubble");
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-popup-blocking");
	  //  options.addArguments("disable-infobars");
		
	    WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
	    driver.get("https://www.saucedemo.com");
	    
	    LoginPage loginPage=new LoginPage(driver);
		    
		   loginPage.verifyLoginPage();
		   loginPage.sendUserName("standard_user");    //invalid ="locked_out_user"
		   loginPage.sendPassword("secret_sauce");
		   loginPage.loginButton();
		  
		HomePage homepage=new HomePage(driver);
		 
		    homepage.homepageUrlVerify();
		    homepage.homePageVerifymethod();
		    List<Double> getsortlist= homepage.getsortListofPrice();
		    Thread.sleep(3000);
		    homepage.aplyfilterLowToHigh();
		    Thread.sleep(3000);
		    List<Double>  afterfilter= homepage.getListafterLowToHigh();
		    Thread.sleep(3000);
		    homepage.lowTohighVerify(getsortlist,afterfilter);
		    
		    Thread.sleep(3000);
	 // driver.quit();
		// homepage.addProduct();
		 
//		 for(int i=0;i<getsortlist.size();i++)
//		 {
//			 System.out.println(getsortlist.get(i));
//		 }
//		 Collections.sort(getsortlist);
		
		 
//		 System.out.println("After sorting");
//		 for(int i=0;i<afterfilter.size();i++)
//		 {
//			 System.out.println(afterfilter.get(i));
//		 }
//		 
//		 if( getsortlist.equals(afterfilter))
//		 {
//			 System.out.println("Test case pass for low to high price");
//		 }
//		 else
//		 {
//			 System.out.println("Test case fail for low to high price");
//		 }
		 //for high to low
		// Collections.reverseOrder();
		
		   
	}

}
