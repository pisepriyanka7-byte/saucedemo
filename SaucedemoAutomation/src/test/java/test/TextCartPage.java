package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;

public class TextCartPage 
{
	public static void main(String[] args) throws InterruptedException {
		
	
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
	 homepage.removeProduct();
	 homepage.goToCartpage();
  CartPage cartpage=new CartPage(driver);
	  cartpage.cartPageVerify();
	  cartpage.cartpageUrlVerify();
	 int getsize=cartpage.getlistSize();
	 System.out.println(getsize);
	  String carttext=cartpage.getCartText();
	 System.out.println(carttext);
	  cartpage.cartItemVerify();
	 
	  Thread.sleep(3000);
	 
	 driver.quit();
	 
	}	 

}
