package stepsDef;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import core.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CheckoutOverview;
import pages.CheckoutPage;
import pages.FinalCheckout;
import pages.HomePage;
import pages.LoginPage;

public class StepDefination extends DriverFactory
{
	//Given,When,Then --->Gharkin language keyword
	//@Given @When @Then--->cucumber annotation
	
	//WebDriver driver=DriverFactory.driver; // this is optional for extends
 private LoginPage loginpage;
 private HomePage homepage;
 private CartPage  cartpage;
 private CheckoutPage checkoutpage;
 private CheckoutOverview checkoutoverview;
 private FinalCheckout finalcheckout;
	
	
	@Given("User is on Login page") 
	public void loginPageVerify() throws InterruptedException
	{
		System.out.println("login First Scenario");
		//Thread.sleep(5000);
		loginpage=new LoginPage(driver);
		loginpage.verifyLoginPage();
	}
@When("user enter username and password")
	public void loginpageDetails()
	{
		loginpage=new LoginPage(driver);
		loginpage.sendUserName(envConfig.getUserName());
		loginpage.sendPassword(envConfig.getpassword());
	}
	

	@When("clicks on login button")
	 public void loginBtn() throws InterruptedException
	 {
		
		loginpage=new LoginPage(driver);
		//Thread.sleep(5000);
		loginpage.loginButton();
		Thread.sleep(5000);
	  }
	@Then("User should be navigated to the Home page")
	  public void login()
	  {
		 homepage=new HomePage(driver);
		 homepage.homepageUrlVerify();
	  }
	
	
	//2)Login with Invalid username
    //scenario:Verify login with Invalid username and valid password
   @Given("user on login page for invalid data")
    public void loginPageVerifyInvalid() throws InterruptedException
    {
	   loginPageVerify();
    }
   @When("user enter username {string} and password {string}")
   public void loginpageDetailsInvalid(String userName,String password)
   {
	   loginpage=new LoginPage(driver);
	   loginpage.sendUserName(userName);
	   loginpage.sendPassword(password);
	   
   }
   @When("user click on Login button")
   public void loginBtnInvalid() throws InterruptedException
   {
	    loginBtn() ;
   }
   @Then("User should Not redirect to home or product page")
   public void loginInvalid() throws InterruptedException
   {
	  // loginPageVerify();
	   login();
	   System.out.println("Not log in");
   }
//3)Sort (Filter)
  // Scenario: Verify Sort products from low to high	
   @Given("user is on product page")
   public void useronHomePage() throws InterruptedException
   {
	   System.out.println("Second scenario:home");
	   loginpageDetails();
	  // Thread.sleep(3000);
	   loginBtn();
	   homepage=new HomePage(driver);
	   homepage.homePageVerifymethod();
   }
   @When("user click on filter and select option low to high")
   public void selectOption() throws InterruptedException
   {
	   homepage=new HomePage(driver);
	   //Thread.sleep(3000);
	   homepage.aplyfilterLowToHigh();
   }
   @Then("All Products should  be display in  ascending order of according to their price")
    public void verifyFilter() throws InterruptedException
    {
	   homepage=new HomePage(driver);
	   homepage.lowTohighVerify(homepage.getsortListofPrice(),homepage.getListafterLowToHigh());
   }
  // 4)Add To Card and Remove
   //Scenario: Verify Add to cart and Remove product
   @Given("user is add and remove  product page1")
    public void useronHomePageforAdd() throws InterruptedException
    {
	   System.out.println("Scenario 3:add and remove");
	   
	   useronHomePage();
    }
   @When("user add some products and remove product")
   public void addProduct()
   {
	   homepage=new HomePage(driver);
	   homepage.addProductBackpack();
	   homepage.addProductBikelight();
	   homepage.addProductJacket();
	   homepage.addProductTshirt();
	   homepage.removeProduct();
   }
   
   @Then("Cart icon should show 3 number")
   public void verifyProductAdded()
   {
	   homepage=new HomePage(driver);
	   homepage.goToCartpage();
	   cartpage=new CartPage (driver);
	   cartpage.cartItemVerify();
   }
   //6)Checkout
 //  Scenario: Verify checkout page
   @Given("user on Your Cart page")
   public void cartpageverify() throws InterruptedException
   {
	   System.out.println("cart 4");
	   useronHomePage();
	  // Thread.sleep(3000);
	   addProduct();
	   verifyProductAdded();
	   //cartpage=new CartPage (driver);
	   //cartpage.cartpageUrlVerify();
	}
   @When("click on checkout button")
   public void clickCheckoutBtn()
   {
	   cartpage=new CartPage (driver);
	   cartpage.checkoutBtn();
	}
   @Then("verify user on Checkout: Your Information")
   public void verifycheckoutPage()
   {
	   checkoutpage=new CheckoutPage(driver);
	   checkoutpage.checkoutpageUrl();
	}
  // 7)Checkout Information   
  // Scenario: User fill all checkout information
   @Given( "verify user on Checkout: Your Information page")
   public void fillCheckoutInfo(DataTable datatable) throws InterruptedException
   {
	   
	   System.out.println("checkout 5");
	   cartpageverify();
	   //Thread.sleep(3000);
	   clickCheckoutBtn();
	   verifycheckoutPage();
	   Map<String,String> userInfo=datatable.asMap();
	   checkoutpage=new CheckoutPage(driver);
	   checkoutpage.sendfirstname(userInfo.get("First Name"));
	   checkoutpage.sendlastName(userInfo.get("Last Name"));
	   checkoutpage.sendPostalcode(userInfo.get("Postal Code"));
	  // Thread.sleep(3000);
   }
   @When("click on  Continue button")
   public void clickContinueBtn()
   {
	   checkoutpage=new CheckoutPage(driver);
	   checkoutpage.contiBtnclick();
  }
   @Then("Verify user land on Checkout: Overview page")
   public void verifyOverviewPage()
   {
	    checkoutoverview=new CheckoutOverview(driver);
	    checkoutoverview.overviewpageVerify();
   }
  // 8)Checkout Overview (Total Price)
  // Scenario: Verify Total price
//   @Given("user on Checkout: Overview page")
//   public void checkoutOverview1() throws InterruptedException
//   {
//	   System.out.println("overview 6");
//	   fillCheckoutInfo(datatable1);
//	   verifyOverviewPage();
//	   clickContinueBtn();
//	   Thread.sleep(3000);
//   }
   @Then("verify addition of price all product added in cart  matches to its total price")
     public void verifytotalprice() throws InterruptedException
     {
	   checkoutoverview=new CheckoutOverview(driver);
	   checkoutoverview.VerifyTotalPrice(checkoutoverview.getAdditemTotalPrice(),checkoutoverview.getitemTotalPrice());
	  // Thread.sleep(3000);
     }
  // 9)Checkout: Complete!
  // Scenario: Verify checkout complete
//   @Given("user on Checkout: Overview page for")
//   public void useroncheckoutPage() throws InterruptedException
//   {
//	   //fillCheckoutInfo();
//	   verifyOverviewPage();
//   }
   @Then("Click on Finish button")
   public void clickonFinishBtn() throws InterruptedException
   {
	   checkoutoverview=new CheckoutOverview(driver);
	   checkoutoverview.finishBtnClick();
	  // Thread.sleep(3000);
   }
   @Then("user land on Checkout: Complete! page")
   public void verifycompletepage() throws InterruptedException
   {
	   finalcheckout=new FinalCheckout(driver);
	   finalcheckout.finalpageUrl();
	  // Thread.sleep(3000);
   }
   @Then("verify message display on the page")
   public void verifymsg() throws InterruptedException
   {
	   finalcheckout=new FinalCheckout(driver);
	   finalcheckout.orderPlace(finalcheckout.validatePage());
	   //Thread.sleep(3000);
   }
  // 10)Log Out
 //  Scenario: Verify log out
//   @Given("User on final page")
//   public void useronfinalpage() throws InterruptedException
//   {
//	   verifycompletepage();
//   }
   @Then("user click on three line Menu and click on Log out")
   public void clickonMenuLogout() throws InterruptedException 
   {
	   finalcheckout=new FinalCheckout(driver);
	   finalcheckout.menuBtn();
	   finalcheckout.logOutBtn();
	  // Thread.sleep(3000);
   }
   @Then("User redirect to login page")
   public void userlogout() throws InterruptedException
   {
	   finalcheckout=new FinalCheckout(driver);
	   finalcheckout.logoutVerify();
	  // Thread.sleep(3000);
   }
}
