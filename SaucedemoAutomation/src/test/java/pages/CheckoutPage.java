package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CheckoutPage 
{
	@FindBy (id="first-name")
	private WebElement firstName;
	@FindBy (id="last-name")
	private WebElement lastName;
	@FindBy (id="postal-code")
	private WebElement postalCode;
	@FindBy (id="continue")
	private WebElement continueBtn;
	 private Wait<WebDriver> wait;
	 private Wait<WebDriver> Webdriverwait;
	private WebDriver driver;
	@FindBy (xpath="//span[text()='Checkout: Your Information']")
	private WebElement checkoutpage;
	 
	 public CheckoutPage (WebDriver driver)
	 {
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
		 wait=new WebDriverWait(driver,Duration.ofMillis(3000));
	 }
	 
	 public void sendfirstname(String firstName)
	 { 
		 try
		 {
		 wait.until(ExpectedConditions.visibilityOf(this.firstName));
		 this.firstName.sendKeys(firstName);
		 System.out.println("On checkout page user enter first name");
		 }
		 catch(Exception e)
		 {
			 System.err.println("Fail user to enter fist name on checkout page");
		 }
	 }
	 public void sendlastName(String lastName)
	 {
		 try
		 {
		 wait.until(ExpectedConditions.visibilityOf(this.lastName));
		 this.lastName.sendKeys(lastName);
		 System.out.println("On checkout page user enter last name");
		 }
		 catch(Exception e)
		 {
			 System.err.println("Fail user to enter last name on checkout page");
		 }
		 
	 }
	 public void sendPostalcode(String postalCode)
	 {
		 try
		 {
		 wait.until(ExpectedConditions.visibilityOf(this.postalCode));
		 this. postalCode.sendKeys(postalCode);
		 System.out.println("verify user to enter Postal code");
		 }
		 catch(Exception e)
		 {
			 System.err.println("Fail user to enter Postal code");
			 e.printStackTrace();
		 }
	 }
	 
	 public void contiBtnclick()
	 {
		 try
		 {
		wait.until(ExpectedConditions.elementToBeClickable(this.continueBtn));
		 continueBtn.click();
		 System.out.println("user click on continue button");
		 }
		 catch(Exception e)
		 {
			 System.err.println("Fail user click on continue button");
			 e.printStackTrace();
		 }
	 }
	 public void checkoutpageUrl()
	 {
		 try
		 {
		 String str="https://www.saucedemo.com/checkout-step-one.html";
		 Assert.assertEquals(this.driver.getCurrentUrl(),str);
//		 if(this.driver.getCurrentUrl().equals(str))
//		 {
//			 System.out.println("CheckoutPage Url verify:PASS");
//		 }
//		 else
//		 {
//			 System.out.println("CheckoutPage  Url NOT verify :FAIL");
//		 }
		 System.out.println("Verify CheckoutPage Url :PASS");
		 }
		 catch(Exception e)
		 {
			 System.err.println("Fail to verify  checkout page url:FAIL");
			 e.printStackTrace();
		 }
		 
	 }
	 public void checkoutPageVerify()
	 {
		 try
		 {
		 wait.until(ExpectedConditions.visibilityOf(checkoutpage));
		 Assert.assertTrue(checkoutpage.isDisplayed());
//		 if(checkoutpage.isDisplayed())
//		 {
//			 System.out.println("User on CheckoutPage : PASS");
//		 }
//		 else
//		 {
//			 System.out.println("User NOT on CheckoutPage : FAIL");
//		 }
		 System.out.println(" verify User on CheckoutPage : PASS");
		 }
		 catch(Exception e)
		 {
			 System.err.println("Fail to verify User  on CheckoutPage : FAIL");
			 
		 }
		 
	 }

}
