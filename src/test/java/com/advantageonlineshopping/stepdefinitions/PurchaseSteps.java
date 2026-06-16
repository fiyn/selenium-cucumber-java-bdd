package com.advantageonlineshopping.stepdefinitions;

import com.advantageonlineshopping.hooks.Hooks;
import com.advantageonlineshopping.pages.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PurchaseSteps {

    private static final Logger log = LoggerFactory.getLogger(PurchaseSteps.class);

    // Reuse driver from Hooks — single source of truth
    private final HomePage homePage = new HomePage(Hooks.driver);
    private final LoginPage loginPage = new LoginPage(Hooks.driver);
    private final SpeakersPage speakersPage = new SpeakersPage(Hooks.driver);
    private final ProductPage productPage = new ProductPage(Hooks.driver);
    private final CartPage cartPage = new CartPage(Hooks.driver);
    private final CheckoutPage checkoutPage = new CheckoutPage(Hooks.driver);
    private final OrderConfirmationPage confirmationPage = new OrderConfirmationPage(Hooks.driver);
    String productName;

    @Given("I am on the Advantage Online Shopping homepage")
    public void iAmOnTheHomepage() {
        // Driver already navigated in Hooks @Before
        assertThat(Hooks.driver.getTitle()).isNotEmpty();
    }

    @Given("I am logged in with valid credentials")
    public void iAmLoggedInWithValidCredentials() throws Exception {

        homePage.clickUserIcon();
        loginPage.login(
            Hooks.getProperty("username"),
            Hooks.getProperty("password")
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
        speakersPage.clickProductImageByName("Bose SoundLink Wireless Speaker");
        // speakersPage.selectFirstProduct();
    }

    @When("I add the product to the cart")
    public void iAddProductToCart() {
        productName = productPage.getProductName();
        log.info("Selected product: {}", productName);
        productPage.addToCart();
    }

    @When("I proceed to cart page and verify the product is added to the cart")
    public void iVerifyProductAddedToCart() {
        log.info("Verifying product in cart: {}", productName);
        assertThat(cartPage.getCartItemCount())
            .as("Expected item count in cart")
            .isEqualTo(1);

        cartPage.proceedToCart();
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        assertThat(cartPage.isProductInCartTable(productName))
            .as("Product should be in the cart")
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