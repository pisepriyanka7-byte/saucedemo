package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;

public class TestCheckoutpage 
{
public static void main(String[] args) throws InterruptedException
{

	System.out.println("welcome");
	
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--disable-notifications");
	
	WebDriver driver=new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
	driver.get("https://www.saucedemo.com");
	
	LoginPage loginPage=new LoginPage(driver);
	
	   loginPage.sendUserName("standard_user");
	   loginPage.sendPassword("secret_sauce");
	   loginPage.loginButton();
	  
	   
	 HomePage homepage=new HomePage(driver);
	 homepage.addProductBackpack();
	 homepage.addProductBikelight();
	 homepage.addProductJacket();
	 homepage.addProductTshirt();
	 homepage.removeProduct();
	 homepage.goToCartpage();
	 
	 CartPage cartpage=new CartPage(driver);
	 Thread.sleep(3000);
	 cartpage.checkoutBtn();
	
	 CheckoutPage checkoutpage=new CheckoutPage(driver);
	 checkoutpage.checkoutpageUrl();
	 checkoutpage.checkoutPageVerify();
	 Thread.sleep(3000);
	 checkoutpage.sendfirstname("Priyanka");
	 checkoutpage.sendlastName("Khare");
	 checkoutpage.sendPostalcode("412356");
	 Thread.sleep(3000);
	 checkoutpage.contiBtnclick();
	 Thread.sleep(3000);
	 driver.quit();
	 
}
}
