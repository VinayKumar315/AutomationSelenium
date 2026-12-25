package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.base.BaseTest;
import com.vinay.automation.pages.LoginPage;
import com.vinay.automation.pages.ProductsPage;

public class SauceDemoCartTest extends BaseTest
{

    @Test
    public void verifyAddBackpackToCart()
    {
        // Step 1 Open application
        driver.get(baseUrl);

        //Step 2 Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        loginPage.waitForSuccessfulLogin();



        //Step 3 create productspage object
        ProductsPage productsPage = new ProductsPage(driver);

        //Step 4 verify products page
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page was not displayed!");


        //Step 5 Add backpack to cart
        productsPage.addBackpackToCart();

        //Step 6 verify cart badge
        String cartCount = productsPage.getCartBadgeCount();

        System.out.println("Cart item count: "+cartCount);


        Assert.assertEquals(cartCount,"1", "cart count shoudld be 1 after adding the backpack!");

    }

}
