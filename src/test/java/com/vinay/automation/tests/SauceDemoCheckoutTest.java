package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.base.BaseTest;
import com.vinay.automation.pages.CartPage;
import com.vinay.automation.pages.CheckoutCompletePage;
import com.vinay.automation.pages.CheckoutOverviewPage;
import com.vinay.automation.pages.CheckoutPage;
import com.vinay.automation.pages.LoginPage;
import com.vinay.automation.pages.ProductsPage;

public class SauceDemoCheckoutTest extends BaseTest
{
    @Test
    public void VerifyCompleteCheckoutFlow()
    {
        // 1 Open application
        driver.get(baseUrl);

        // 2 Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");
        loginPage.waitForSuccessfulLogin();



        // 3 Add product to cart
        ProductsPage productsPage  =  new ProductsPage(driver);
        productsPage.addBackpackToCart();

        //4 open cart
        productsPage.openCart();

        // 5 verify cart contents
        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(cartPage.isCartPageDisplayed(),"Cart page was not displayed!");

        Assert.assertEquals(cartPage.getProductName(),"Sauce Labs Backpack", "Incorrect product in cart!");

        Assert.assertEquals(cartPage.getProductQuantity(),"1","Incorrect product quantity!");


        // 6 proceed to checkout
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerInformation("vinay", "kumar", "500001");

        System.out.println(
                "Current URL after Continue: " + driver.getCurrentUrl()
        );

        System.out.println(
                "Checkout error: " + checkoutPage.getErrorMessage()
        );


        //7 verify checkout overview
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);

        Assert.assertEquals(overviewPage.getOverviewPageTitle(),"Checkout: Overview", "Checkout overview page was not displayed!");

        String productName  = overviewPage.getProductName();
        String productPrice  = overviewPage.getProductPrice();
        String subtotal  = overviewPage.getSubtotal();
        String tax  = overviewPage.getTax();
        String total  = overviewPage.getTotal();


        System.out.println("Product: "+productName);
        System.out.println("Product price: "+productPrice);
        System.out.println("Subtotal: "+subtotal);
        System.out.println("Tax: "+tax);
        System.out.println("Total: "+total);


        Assert.assertEquals(productPrice, "$29.99", "Incorrect product price!");

        // 8 convert displayed currency values into numbers

        double productAmount = parseAmount(productPrice);
        double subtotalAmount = parseAmount(subtotal);
        double taxAmount = parseAmount(tax);
        double totalAmount = parseAmount(total);



        // 9 Validate Price calculations
        Assert.assertEquals(subtotalAmount, productAmount, 0.01, "Subtotal doesn't match product price!");
        Assert.assertTrue(taxAmount>0, "Tax should be greater than zero!");
        Assert.assertEquals(totalAmount,subtotalAmount + taxAmount, 0.01, "Final total calcuation is incorrect1");


        // 10 Finish order
        overviewPage.clickFinish();

        // 11 Verify Order confirmation
        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);

        Assert.assertEquals(completePage.getConfirmationMessage(),"Your order has been dispatched, and will arrive just as fast as the pony can get there!", "Order confirmation was not displayed!");


        System.out.println("Order confirmation: "+ completePage.getConfirmationMessage());

    }


    // convert displayed currency text into a numeric amount
    private double parseAmount(String currencyText)
    {
        String numericValue = currencyText.replaceAll("[^0-9.]","");
        return Double.parseDouble(numericValue);
    }




}
