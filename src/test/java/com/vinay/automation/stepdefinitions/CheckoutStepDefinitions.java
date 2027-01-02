
package com.vinay.automation.stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import com.vinay.automation.context.TestContext;
import com.vinay.automation.pages.LoginPage;
import com.vinay.automation.pages.ProductsPage;
import com.vinay.automation.pages.CartPage;
import com.vinay.automation.pages.CheckoutPage;
import com.vinay.automation.pages.CheckoutOverviewPage;
import com.vinay.automation.pages.CheckoutCompletePage;

public class CheckoutStepDefinitions {

    private final TestContext context;

    public CheckoutStepDefinitions(TestContext context) {
        this.context = context;
    }

    @Given("the user is logged into SauceDemo")
    public void theUserIsLoggedIntoSauceDemo() {

        LoginPage loginPage = new LoginPage(context.getDriver());

        loginPage.login("standard_user", "secret_sauce");

        loginPage.waitForSuccessfulLogin();

    }

    @When("the user adds a product to the cart")
    public void theUserAddsAProductToTheCart() {

        ProductsPage productsPage =
                new ProductsPage(context.getDriver());

        productsPage.addBackpackToCart();

    }

    @When("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {

        ProductsPage productsPage =
                new ProductsPage(context.getDriver());

        productsPage.openCart();

        CartPage cartPage = new CartPage(context.getDriver());

        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page was not displayed!"
        );

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack",
                "Incorrect product in cart!"
        );

        cartPage.clickCheckout();

    }

    @When("the user enters valid customer information")
    public void theUserEntersValidCustomerInformation() {

        CheckoutPage checkoutPage =
                new CheckoutPage(context.getDriver());

        checkoutPage.enterCustomerInformation(
                "vinay",
                "kumar",
                "500001"
        );

    }

    @When("the user confirms the order")
    public void theUserConfirmsTheOrder() {

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(context.getDriver());

        Assert.assertEquals(
                overviewPage.getOverviewPageTitle(),
                "Checkout: Overview",
                "Checkout overview page was not displayed!"
        );

        overviewPage.clickFinish();

    }

    @Then("the order confirmation message should be displayed")
    public void theOrderConfirmationMessageShouldBeDisplayed() {

        CheckoutCompletePage completePage =
                new CheckoutCompletePage(context.getDriver());

        Assert.assertEquals(
                completePage.getConfirmationMessage(),
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!",
                "Order confirmation was not displayed!"
        );

    }

    @Given("the user triggers a temporary failure for screenshot testing")
public void triggerTemporaryFailureForScreenshotTesting() {
    Assert.fail("TEMPORARY FAILURE: Testing Jenkins screenshot capture");
}
}
