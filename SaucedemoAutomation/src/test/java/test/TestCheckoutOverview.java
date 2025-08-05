package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.CartPage;
import pages.CheckoutOverview;
import pages.CheckoutPage;
import pages.FinalCheckout;
import pages.HomePage;
import pages.LoginPage;

public class TestCheckoutOverview 
{
	public static void main(String[] args) throws InterruptedException
	{

		System.out.println("welcome");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
		driver.get("https://www.saucedemo.com");
		
		LoginPage loginPage=new LoginPage(driver);
		   loginPage.sendUserName("standard_user");
		   loginPage.sendPassword("secret_sauce");
		   loginPage.loginButton();
		   Thread.sleep(3000);
	   HomePage homepage=new HomePage(driver);
	     homepage.addProductBackpack();
		 homepage.addProductBikelight();
		 homepage.addProductJacket();
		 homepage.addProductTshirt();
		 Thread.sleep(3000);
		  homepage.removeProduct();
		  homepage.goToCartpage();
	  CartPage cartpage=new CartPage(driver);
		 Thread.sleep(3000);
		 cartpage.checkoutBtn();
	  CheckoutPage checkoutpage=new CheckoutPage(driver);
		 checkoutpage.sendfirstname("Sanvi");
		 checkoutpage.sendlastName("Mohite");
		 checkoutpage.sendPostalcode("412356");
		 Thread.sleep(3000);
		 checkoutpage.contiBtnclick();
	 CheckoutOverview checkoutoverview=new CheckoutOverview(driver);
	    // checkoutoverview.overviewPageUrl();
	     checkoutoverview.overviewpageVerify();
		double additemprice= checkoutoverview.getAdditemTotalPrice();
		 Thread.sleep(3000);
		 double totalprice=checkoutoverview.getitemTotalPrice();
		 Thread.sleep(3000);
		 checkoutoverview.VerifyTotalPrice(additemprice,totalprice);
		 Thread.sleep(3000);
		 checkoutoverview.finishBtnClick();
	 FinalCheckout finalcheckout=new FinalCheckout(driver);
		   
		 String getEleText=finalcheckout.validatePage();
		 finalcheckout.finalpageUrl();
		 finalcheckout.verifyCheckoutcomp();
		 finalcheckout.orderPlace(getEleText);
		// finalcheckout.backtoHomeBtnClick();
		 finalcheckout.menuBtn();
		 Thread.sleep(3000);
		 finalcheckout.logOutBtn();
		 Thread.sleep(3000);
		 finalcheckout.logoutVerify();
			
			driver.quit();
		 
		 
	}

}
