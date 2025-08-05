package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CartPage 
{	
	@FindBy (xpath="//div[@class='cart_item']")
	private List<WebElement> itemList;
	
    @FindBy (xpath="//span[@class='shopping_cart_badge']")
	private WebElement cartCount;
    private Wait<WebDriver> wait;
    @FindBy (id="checkout")
    private WebElement checkout;
    @FindBy (xpath="//span[text()='Your Cart']")
    private WebElement cartpageverify;
    private WebDriver driver;
    
   public CartPage (WebDriver driver)
   {
	   this.driver=driver;
	   PageFactory.initElements( driver,this);
	   	wait=new WebDriverWait(driver,Duration.ofMillis(3000));
   }
   public void cartPageVerify()
     {
	   try
	   {
	   wait.until(ExpectedConditions.visibilityOf(this.cartpageverify));
	   Assert.assertTrue(this.cartpageverify.isDisplayed());
//	   if(this.cartpageverify.isDisplayed())
//	   {
//		   System.out.println("User on Cart Page: PASS");
//	   }
//	   else
//	   {
//		   System.out.println("User NOT on Cart Page:FAIL");
//	   }
	   System.out.println("verifyed User on Cart Page: PASS");
	   }
	   catch(Exception e)
	   {
		  System.err.println(" Fail to verify User on Cart Page: PASS"); 
		  e.printStackTrace();
	   }
	   
     }
    
   public int getlistSize() 
   {
	   try
	   {
	 wait.until(ExpectedConditions.visibilityOfAllElements(this.itemList));
	 System.out.println("verify count of item in list");
	 return this.itemList.size();
	   }
	   catch(Exception e)
	   {
		   System.err.println("Fail to verify count of item in list");
		   e.printStackTrace();
	   }
	   return 0;
   }
   
   public String getCartText()
   {
	   try
	   {
	   wait.until(ExpectedConditions.visibilityOf(this.cartCount));
	   System.out.println(" Geting number from cart icon  ");
	   return this.cartCount.getText();
	   }
	   catch(Exception e)
	   {
		   System.err.println("Fail to geting number from cart icon  ");
		   e.printStackTrace();
	   }
	   return null;
	   
   }
   public void checkoutBtn()
   {
	   try
	   {
	   wait.until(ExpectedConditions.elementToBeClickable(this.checkout));
	   
	   this.checkout.click();
	   System.out.println("User click on checkout button");
	   }
	   catch(Exception e)
	   {
		   System.err.println("Fail to click on checkout button ");
		   e.printStackTrace();
	   }
   }
   public void cartpageUrlVerify()
   {
	   try
	   {
	   String str="https://www.saucedemo.com/cart.html";
	   Assert.assertEquals(this.driver.getCurrentUrl(),str);
//	   if(this.driver.getCurrentUrl().equals(str))
//	   {
//		   System.out.println("Cart page url verify:PASS");
//	   }
//	   else
//	   {
//		   System.out.println("Cart page url NOT verify:FAIL");
//	   }
	   System.out.println("verify Cart page url");
	   }
	   catch(Exception e)
	   {
		   System.err.println("Fail to verifying Cart page url ");
		   e.printStackTrace();
	   }
	   
   }
   
   public void cartItemVerify()
   {
	   try
	   {
		   int addProduct=getlistSize();
		   String cartProduct=getCartText();
	   int number=Integer.parseInt(cartProduct);
		 Assert.assertEquals(addProduct, number);
//		 if(addProduct==number)
//		 {
//			 System.out.println("Cart Item Match list item :PASS");
//		 }
//		 else
//		 {
//			 System.out.println("Cart Item NOT Match list item :FAIL");
//		 }
		 System.out.println("verifying Cart Item and list item are equal :PASS");
	   }
	   catch(Exception e)
	   {
		   System.err.println("Fail verifying Cart Item and list item are equal :FAIL");
		   e.printStackTrace();
	   }
		 
   }
   

}
