package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CheckoutOverview 
{
	private double addPrice=0;
	@FindBy (xpath="//div[@class='inventory_item_price']")
	private List<WebElement> cartItem;
	@FindBy (xpath="//div[@data-test='subtotal-label']")
	private WebElement totalPrice;
	@FindBy (id="finish")
	private WebElement finishBtn;
	@FindBy (id="back-to-products")
	private WebElement backHome;
	private Wait<WebDriver> wait;
	 private Wait<WebDriver> Webdriverwait;
	 @FindBy (xpath="//span[text()='Checkout: Overview']")
	 private WebElement overviewverify;
	private WebDriver driver;
	public CheckoutOverview(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
		wait=new WebDriverWait(driver,Duration.ofMillis(3000));
	}
	
	public double getAdditemTotalPrice()
	{
		try
		{
		wait.until(ExpectedConditions.visibilityOfAllElements(this.cartItem));
		for(int i=0;i<this.cartItem.size();i++)
		{
			String str=this.cartItem.get(i).getText().replace("$", "");
		    double price=Double.parseDouble(str);
			this.addPrice=this.addPrice+price;
		}
		System.out.println("Perform addition of all product added in cart list "+this.addPrice);
		return this.addPrice;
		}
		catch(Exception e)
		{
			System.err.println("Fail to Perform addition of all product added in cart list");
			e.printStackTrace();
			
		}
		return 0;
	}
	public double getitemTotalPrice()
	{
		try
		{
		wait.until(ExpectedConditions.visibilityOf(this.totalPrice));
		String itemTotal=this.totalPrice.getText().replace("Item total: $", "");
		System.out.println(itemTotal);
		double itemTotalPrice=Double.parseDouble(itemTotal);
		System.out.println("Geting total price show on checkout page"+itemTotalPrice);
		return itemTotalPrice;
		}
		catch(Exception e)
		{
			System.err.println("Fail to Get total price show on checkout page");
			e.printStackTrace();
			
		}
		return 0;
		
	}
	
	public void finishBtnClick()
	{
		try
		{
		 wait.until(ExpectedConditions.elementToBeClickable(this.finishBtn));
		 this.finishBtn.click();
		 System.out.println("User click on finish button");
		}
		catch(Exception e)
		{
			System.err.println(" User Fail to click on finish button");
			e.printStackTrace();
		}
		
	}
	public void backtoHomeBtnClick()
	{
		try
		{
		 wait.until(ExpectedConditions.elementToBeClickable(this.finishBtn));
		 this.backHome.click();
		 System.out.println("User click on BackToHome button");
		}
		catch(Exception e)
		{
			System.err.println(" User Fail to click on BacktoHome button");
			e.printStackTrace();
		}
	}
	public void overviewPageUrl()
	{
		try
		{
		String str="https://www.saucedemo.com/checkout-step-two.html";
		String s=driver.getCurrentUrl();
		Assert.assertEquals(s,str);
//		if(s.equals(str))
//		{
//			System.out.println("User on OverviewPage url :PASS");
//		}
//		else
//		{
//			System.out.println("User NOT on OverviewPage url:FAIL");
//		}
		System.out.println("Verify User on OverviewPage url :PASS");
		}
		catch(Exception e)
		{
			System.err.println(" Fail to verify User on OverviewPage url:FAIL");
			e.printStackTrace();
		}
	}
	
	public void overviewpageVerify()
	{
		try
		{
		wait.until(ExpectedConditions.visibilityOf(this.overviewverify));
		Assert.assertTrue(this.overviewverify.isDisplayed());
//		if(this.overviewverify.isDisplayed())
//		{
//			System.out.println("User on OverviewPage :PASS");
//		}
//		else
//		{
//			System.out.println("User NOT on OverviewPage  :FAIL");
//		}
		System.out.println("verify User on OverviewPage :PASS");
		}
		catch(Exception e)
		{
			System.err.println(" Fail to verify User on OverviewPage :FAIL");
			e.printStackTrace();
		}
		
	}
	public void VerifyTotalPrice(double addItemPrice,double totalPrice)
	{
		try
		{
			//double addItemPrice=getAdditemTotalPrice();
			//double totalPrice=getitemTotalPrice();
			
			Assert.assertEquals(addItemPrice,totalPrice);
//		 if(addItemPrice==totalPrice)
//			{
//				System.out.println("Total price matches:PASS");
//			}
//			else
//			{
//				System.out.println("Total price Not matches:FAIL");
//			}
		 System.out.println("Verify Total price matches:PASS");
		}
		catch(Exception e)
		{
			System.err.println("Fail to Verify Total price matches:FAIL");
			e.printStackTrace();
			
		}
	}

}
