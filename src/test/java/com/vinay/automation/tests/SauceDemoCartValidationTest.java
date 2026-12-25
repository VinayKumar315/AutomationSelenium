package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.base.BaseTest;
import com.vinay.automation.pages.LoginPage;
import com.vinay.automation.pages.ProductsPage;
import com.vinay.automation.pages.CartPage;

public class SauceDemoCartValidationTest extends BaseTest {

    @Test
    public void verifyCartProductDetails() {

        // Step 1: Open application
        driver.get(baseUrl);

        // Step 2: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        loginPage.waitForSuccessfulLogin();

        // Step 3: Add backpack to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Step 4: Verify cart badge
        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                "1",
                "Cart badge count is incorrect!"
        );

        // Step 5: Open cart
        productsPage.openCart();

        // Step 6: Create Cart page object
        CartPage cartPage = new CartPage(driver);

        // Step 7: Verify cart page
        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page was not displayed!"
        );

        // Step 8: Verify product name
        String actualProductName = cartPage.getProductName();

        System.out.println("Product in cart: " + actualProductName);

        Assert.assertEquals(
                actualProductName,
                "Sauce Labs Backpack",
                "Incorrect product found in cart!"
        );

        // Step 9: Verify product quantity
        String actualQuantity = cartPage.getProductQuantity();

        System.out.println("Product quantity: " + actualQuantity);

        Assert.assertEquals(
                actualQuantity,
                "1",
                "Product quantity should be 1!"
        );
    }
}
