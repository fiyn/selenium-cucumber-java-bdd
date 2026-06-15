package com.advantageonlineshopping.stepdefinitions;

import com.advantageonlineshopping.hooks.Hooks;
import com.advantageonlineshopping.pages.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PurchaseSteps {

    // Reuse driver from Hooks — single source of truth
    private final HomePage homePage = new HomePage(Hooks.driver);
    private final LoginPage loginPage = new LoginPage(Hooks.driver);
    private final SpeakersPage speakersPage = new SpeakersPage(Hooks.driver);
    private final ProductPage productPage = new ProductPage(Hooks.driver);
    private final CartPage cartPage = new CartPage(Hooks.driver);
    private final CheckoutPage checkoutPage = new CheckoutPage(Hooks.driver);
    private final OrderConfirmationPage confirmationPage = new OrderConfirmationPage(Hooks.driver);

    @Given("I am on the Advantage Online Shopping homepage")
    public void iAmOnTheHomepage() {
        // Driver already navigated in Hooks @Before
        assertThat(Hooks.driver.getTitle()).isNotEmpty();
    }

    @Given("I am logged in with valid credentials")
    public void iAmLoggedInWithValidCredentials() throws Exception {
        java.util.Properties config = new java.util.Properties();
        config.load(new java.io.FileInputStream("src/test/resources/config.properties"));

        homePage.clickUserIcon();
        loginPage.login(
            config.getProperty("username"),
            config.getProperty("password")
        );
        assertThat(homePage.isUserLoggedIn())
            .as("User should be logged in after entering valid credentials")
            .isTrue();
    }

    @When("I navigate to the SPEAKERS category")
    public void iNavigateToSpeakers() {
        homePage.navigateToSpeakers();
    }

    @When("I select the first available speaker product")
    public void iSelectFirstSpeaker() {
        speakersPage.selectFirstProduct();
    }

    @When("I add the product to the cart")
    public void iAddProductToCart() {
        productPage.addToCart();
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        // Navigate to cart page first, then checkout
        Hooks.driver.get("https://advantageonlineshopping.com/#/shoppingCart");
        assertThat(cartPage.hasItems())
            .as("Cart should contain items before checkout")
            .isTrue();
        cartPage.proceedToCheckout();
    }

    @When("I enter credit card payment details")
    public void iEnterCreditCardDetails(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        Map<String, String> payment = rows.get(0);

        checkoutPage.enterCreditCardDetails(
            payment.get("cardNumber"),
            payment.get("cvv"),
            payment.get("expiryMonth"),
            payment.get("expiryYear"),
            payment.get("cardHolder")
        );
    }

    @When("I submit the payment")
    public void iSubmitPayment() {
        checkoutPage.submitPayment();
    }

    @Then("the order should be placed successfully")
    public void orderShouldBeSuccessful() {
        assertThat(confirmationPage.isOrderSuccessful())
            .as("Order confirmation page should display a thank you message")
            .isTrue();
    }

    @Then("I logout from the application")
    public void iLogout() {
        homePage.logout();
    }
}