Feature: Verify saucedemo application

Scenario: Verify login with valid username and password
Given User is on Login page
When user enter username and password
And clicks on login button
Then User should be navigated to the Home page

Scenario: Verify login with Invalid username and valid password
Given user on login page for invalid data
When user enter username "locked_out_user" and password "secret_sauce"
And user click on Login button
Then User should Not redirect to home or product page

Scenario: Verify Sort products from low to high
Given user is on product page
When user click on filter and select option low to high
Then All Products should  be display in  ascending order of according to their price

Scenario: Verify Add to cart and Remove product
Given user is add and remove  product page1
When user add some products and remove product
Then Cart icon should show 3 number

Scenario: Verify checkout page
Given user on Your Cart page
When click on checkout button
Then verify user on Checkout: Your Information

Scenario: User fill all checkout information
Given verify user on Checkout: Your Information page
          
          |Field       |Value   |
          |First Name  |Priyanka|
          |Last Name   |Khare   |
          |Postal Code |412356  |
          
When click on  Continue button
Then Verify user land on Checkout: Overview page
And verify addition of price all product added in cart  matches to its total price 
And Click on Finish button
And user land on Checkout: Complete! page 
And verify message display on the page
And user click on three line Menu and click on Log out
And User redirect to login page

