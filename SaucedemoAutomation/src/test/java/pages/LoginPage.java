package pages;


import java.time.Duration;

import javax.swing.plaf.synth.SynthOptionPaneUI;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage 
{
	@FindBy (xpath="//input[@id='user-name']")
	private WebElement userName;
	@FindBy (xpath="//input[@name='password']")
	private WebElement password;
	@FindBy (xpath="//input[@type='submit']")
	private WebElement LoginBtn;
	@FindBy (xpath="//h4[text()='Accepted usernames are:']")
  private WebElement loginpageverify;
	
	private WebDriver driver;
	private Wait<WebDriver> wait;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
	    wait=new WebDriverWait(driver,Duration.ofMillis(3000));
		
	}
	
	public void verifyLoginPage()
	{
		try
		{
		wait.until(ExpectedConditions.visibilityOf(this.loginpageverify));
		boolean result=loginpageverify.isDisplayed();
		Assert.assertTrue(result);
//		if(result)
//	     {
//			System.out.println("User is on login page: pass");
//		}
//		else
//		{
//			System.out.println("User not on login page:fail");
//		}
		System.out.println("verify user on login page");
		}
		catch(Exception e)
		{
			System.err.println("Fail to verify login page");  //err print error msg 
			                                                  //in red color
			e.printStackTrace();
		}
	}

	
	public void sendUserName (String userName)
	{
		try
		{
		System.out.println("Entering username");
		wait.until(ExpectedConditions.visibilityOf(this.userName));
		this.userName.sendKeys(userName);
		
		}
		catch(Exception e)
		{
			System.err.println("Fail to enter username");
			e.printStackTrace();
		}
	}
	public void sendPassword (String password)
	{
		try
		{
		System.out.println("Entering  password");
		wait.until(ExpectedConditions.visibilityOf(this.password));
		this.password.sendKeys(password);
		}
		catch(Exception e)
		{
			System.err.println("Fail to enter password");
			e.printStackTrace();
		}
	}
	public void loginButton ()
	{
		try
		{
		System.out.println("user click Son login button");
		wait.until(ExpectedConditions.elementToBeClickable(this.LoginBtn));
		this.LoginBtn.click();
		}
		catch(Exception e)
		{
			System.err.println("Fail to click on login button");
			e.printStackTrace();
			
		}
	}

}
