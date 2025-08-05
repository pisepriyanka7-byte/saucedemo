package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class FinalCheckout 
{
	@FindBy (id="back-to-products")
	private WebElement backHome;
	
	@FindBy (xpath="//h2[@class='complete-header']")
	private WebElement thankyou;
	private Wait<WebDriver> wait;
	@FindBy (id="react-burger-menu-btn")
     private WebElement menu;
	@FindBy (id="logout_sidebar_link")
    private  WebElement logout;
	// private Wait<WebDriver> Webdriverwait;
	private WebDriver driver;
	@FindBy (xpath="//span[text()='Checkout: Complete!']")
    private  WebElement checkoutcomp;
	
	 public FinalCheckout(WebDriver driver)
	 {
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
		 wait=new WebDriverWait(driver,Duration.ofMillis(3000));
	 }
	 
	public void backtoHomeBtnClick()
	{
		try
		{
		 wait.until(ExpectedConditions.elementToBeClickable(this.backHome));
		 this.backHome.click();
		 System.out.println("User click on backHome button");
		}
		catch(Exception e)
		{
			System.err.println("user Fail to click on backHome button");
			e.printStackTrace();
			
		}
	}
	
	public String validatePage()
	{
		try
		{
		wait.until(ExpectedConditions.visibilityOf(this.thankyou));
		System.out.println("Geting text of finish page");
		return this.thankyou.getText();
		
		}
		catch(Exception e)
		{
			System.err.println("Fail to get text of finish page");
			e.printStackTrace();
			
		}
		return null;
	}
	public void menuBtn()
	{
		try
		{
		wait.until(ExpectedConditions.elementToBeClickable(this.menu));
		this.menu.click();
		System.out.println("User click on 3 line (Menu) button");
		}
		catch(Exception e)
		{
			System.err.println("Fail to click on 3 line (Menu) button");
			e.printStackTrace();
			
		}
		
	}
	
	public void logOutBtn()
	{
		try
		{
		wait.until(ExpectedConditions.elementToBeClickable(this.logout));
		this.logout.click();
		System.out.println("User click on logOut button");
		}
		catch(Exception e)
		{
			System.err.println("Fail to click logout button");
			e.printStackTrace();
			
		}
		
	}
	public void finalpageUrl()
	{
		try
		{
		String s="https://www.saucedemo.com/checkout-complete.html";
		String result=driver.getCurrentUrl();
		Assert.assertEquals(result,s);
//		if(s.equals(result))
//		{
//			System.out.println("Checkout Complete page verify url :PASS");
//		}
//		else
//		{
//			System.out.println("Checkout Complete page  NOT verify url :FAIL");
//		}
		System.out.println("Verify Checkout Complete page url :PASS");
		}
		catch(Exception e)
		{
			System.err.println("Fail  to verify Checkout Complete page url :FAIL");
			e.printStackTrace();
			
		}

		
	}
	public void verifyCheckoutcomp()
	{
		try
		{
		wait.until(ExpectedConditions.visibilityOf(this.checkoutcomp));
		Assert.assertTrue(this.checkoutcomp.isDisplayed());
//		if(this.checkoutcomp.isDisplayed())
//		{
//			System.out.println("User on complete checkout page:PASS");
//		}
//		else
//		{
//			System.out.println("User NOT on complete checkout page:FAIL");
//		}
		System.out.println("verify User on complete checkout page:PASS");
		}
		catch(Exception e)
		{
			System.err.println("Fail to verify User on complete checkout page:FAIL");
			e.printStackTrace();
			
		}
	}
	public void orderPlace(String geteledata)
	{
		try
		{
		 String finalpath="Thank you for your order!";
		// String getEleText=finalcheckout.validatePage();
		 Assert.assertEquals(geteledata, finalpath);
//		 if(finalpath.equals(geteledata))
//		 {
//			 System.out.println("order palce sucessfully:PASS");
//		 }
//		 else
//		 {
//			 System.out.println("order  Not palced try again:FAIL");
//		 }
		 System.out.println("order palce sucessfully:PASS");
		}
		catch(Exception e)
		{
			System.err.println("Fail to palce order try again:FAIL");
			e.printStackTrace();
			
		}
	}
	public void logoutVerify()
	{
		try
		{
		String s="https://www.saucedemo.com/";
		Assert.assertEquals(driver.getCurrentUrl(),s);
//		if(driver.getCurrentUrl().equals(s))
//		{
//			System.out.println("Log out");
//		}
//		else
//		{
//			System.out.println("Not Log Out");
//		}
		System.out.println("User log out succesfully");
		}
		catch(Exception e)
		{
			System.err.println(" user Fail to log out");
			e.printStackTrace();
			
		}
		
	}

}
