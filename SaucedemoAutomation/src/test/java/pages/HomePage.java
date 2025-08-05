package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class HomePage 
{
	@FindBy (xpath="//select[@data-test='product-sort-container']")
	private WebElement filter;
	@FindBy (xpath="//div[@class='inventory_item_price']")
	private List<WebElement> priceOfProduct;
	@FindBy(xpath="//div[@class='inventory_item_price']")
	private List<WebElement> afterlowtohigh;
    private List <Double> sortPrices =new ArrayList<>();
    private   List <Double> afterfilter=new ArrayList<>();
    private Wait<WebDriver> wait;
    
   @FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")
    private WebElement addBackpack;
    @FindBy (xpath="//button[@id='add-to-cart-test.allthethings()-t-shirt-(red)']")
    private  WebElement addTshirt;
    @FindBy (xpath="//button[@id='add-to-cart-sauce-labs-fleece-jacket']")
    private  WebElement addJacket;
   @FindBy (xpath="//button[@id='add-to-cart-sauce-labs-bike-light']")
    private  WebElement addBikelight;
    @FindBy (xpath="//a[@class='shopping_cart_link']")
    private WebElement cart;
    @FindBy (xpath="//button[@data-test='remove-sauce-labs-fleece-jacket']")
    private WebElement removeJacket;
     @FindBy (xpath="//span[text()='Products']")
     private WebElement homepageverify;
    private WebDriver driver;
    
    public HomePage(WebDriver driver)
    {  
    	this.driver=driver;
    	PageFactory.initElements( driver,this);
   	    wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    
    public void homePageVerifymethod()
    {
    	try
    	{
    	
    	wait.until(ExpectedConditions.visibilityOf(homepageverify));
    	boolean result=homepageverify.isDisplayed();
    	Assert.assertTrue(result);
//    	if(result)
//    	{
//    		System.out.println("User on Home Page :PASS");
//    	}
//    	else
//    	{
//    		System.out.println("User NOT on Home page: FAIL");
//    	}
    	System.out.println("Verifyed  user on home page");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to verify user on Home page");
    		e.printStackTrace();
    	}
    	
    }
    
    public void homepageUrlVerify()
    {
    	try
    	{
    		
    	 String str="https://www.saucedemo.com/inventory.html";
    	 Assert.assertEquals(this.driver.getCurrentUrl(), str);
    	 System.out.println("Verifyed  home page url");
//		   if(this.driver.getCurrentUrl().equals(str))
//		   {
//			   System.out.println("Home page Url:PASS");
//		   }
//		   else
//		   {
//			   System.out.println("Home page Url : FAIL");
//		   }
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to verify  Home page url");
    		e.printStackTrace();
    	}
    }
    
    public List<Double> getsortListofPrice() throws InterruptedException
    {
    	try
    	{
    	wait.until(ExpectedConditions.visibilityOfAllElements(this.priceOfProduct));
    	Thread.sleep(3000);
    	for(int i=0;i<this.priceOfProduct.size();i++)
    	{
    		String str=this.priceOfProduct.get(i).getText().replace("$", "");
    		double price=Double.parseDouble(str);
    		this.sortPrices.add(price);
    	}
       Collections.sort(this.sortPrices);
       System.out.println("sort products");
       return this.sortPrices;
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to sort products");
    		e.printStackTrace();
    	}
    	return null;
    }
    
    public List<Double> getListafterLowToHigh()
    {
    	try
    	{
    	wait.until(ExpectedConditions.visibilityOfAllElements(this.afterlowtohigh));
    	for(int i=0;i<this.afterlowtohigh.size();i++) 
    	{
    	String str= this.afterlowtohigh.get(i).getText().replace("$", "");
    	double price=Double.parseDouble(str);
    	this.afterfilter.add(price);
    	}
    	System.out.println("After applying filter low to high price");
    	return this.afterfilter;
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to verify After apply filter low to high price");
    		e.printStackTrace();
    	}
    	return null;
    	
    }
    public void aplyfilterLowToHigh()
    {
    	try
    	{
    	wait.until(ExpectedConditions.elementToBeClickable(this.filter));
    	Select select=new Select(filter);
    	filter.click();
    	select.selectByVisibleText("Price (low to high)");
    	System.out.println("Selecting option low to high");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to select option low to high");
    		e.printStackTrace();
    	}
    	
     }
    public void lowTohighVerify(List<Double> getsortlist,List<Double>  afterfilter)
    {
    	try
    	{
    	/*List<Double> getsortlist=getsortListofPrice();
    		Thread.sleep(5000);
    	List<Double>  afterfilter=getListafterLowToHigh();
    	Thread.sleep(5000);*/
    	Assert.assertEquals(getsortlist, afterfilter);
       System.out.println("Verifying product after apply low  to high option");
//    	if( getsortlist1.equals(afterfilter1))
//		 {
//			 System.out.println("Filter low to high price:PASS");
//		 }
//		 else
//		 {
//			 System.out.println("Filter for low to high price:FAIL");
//		 }
         
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to sort product after appying option low to high");
    		e.printStackTrace();
    	}
    }
    
    public void aplyfilterHighToLow()
    {
    	try
    	{
    		System.out.println("Selecting option high to low");
    	wait.until(ExpectedConditions.elementToBeClickable(this.filter));
    	Select select=new Select(filter);
    	this.filter.click();
    	select.selectByVisibleText("Price (high to low)");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to select option high to low");
    		e.printStackTrace();
    	}
    	
     }
    public void addProductBackpack()
    {
    	try
    	{
    	wait.until(ExpectedConditions.elementToBeClickable(addBackpack));
        addBackpack.click();
        System.out.println("Verify  product Backpack added");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail verify  product Backpack added");
    		e.printStackTrace();
    	}
    	
    }
    public void addProductTshirt()
    {
    	try
    	{
    	wait.until(ExpectedConditions.elementToBeClickable(addTshirt));
    	addTshirt.click();
    	 System.out.println("verify product Tshirt is added");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to verify product Tshirt added");
    		e.printStackTrace();
    	}
    	
    }
    public void addProductJacket()
    {
    	try
    	{
    	wait.until(ExpectedConditions.elementToBeClickable(addJacket));
    	 addJacket.click();
    	 System.out.println("verify product Jacket is added");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to verify product Jacket added");
    		e.printStackTrace();
    	}
    	
    }
    public void addProductBikelight()
    {
    	try
    	{
    	wait.until(ExpectedConditions.elementToBeClickable(addBikelight));
    	 addBikelight.click();
    	 System.out.println("verify product Bikelight is added");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to verify product Bikelight added");
    		e.printStackTrace();
    	}
    	 
    }
    public void goToCartpage()
    {
    	try
    	{
    	wait.until(ExpectedConditions.elementToBeClickable(cart));
    	cart.click();
    	System.out.println("user click on cart icon");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to click on cart icon");
    		e.printStackTrace();
    	}
    	
    }
    public void removeProduct() 
    {
    	try
    	{
    	 wait.until(ExpectedConditions.elementToBeClickable(removeJacket));
         removeJacket.click();
         System.out.println("verifying product Jacket remove from cart");
    	}
    	catch(Exception e)
    	{
    		System.err.println("Fail to remove  product Jacket  from cart ");
    		e.printStackTrace();
    	}
    	 
     }
    
    
    
}
