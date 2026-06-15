package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    // Payment section - Credit Card
    @FindBy(id = "creditCard")
    private WebElement creditCardRadio;

    @FindBy(id = "creditCardNumber")
    private WebElement cardNumberField;

    @FindBy(id = "cvv")
    private WebElement cvvField;

    @FindBy(id = "mmDefaultSelect")
    private WebElement expiryMonthDropdown;

    @FindBy(id = "yyyyDefaultSelect")
    private WebElement expiryYearDropdown;

    @FindBy(id = "card_holder_name")
    private WebElement cardHolderNameField;

    @FindBy(css = "button[ng-click='pay()']")
    private WebElement payNowButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterCreditCardDetails(String cardNumber, String cvv,
                                       String month, String year, String name) {
        click(creditCardRadio);
        type(cardNumberField, cardNumber);
        type(cvvField, cvv);

        // Select expiry month
        new org.openqa.selenium.support.ui.Select(expiryMonthDropdown)
                .selectByVisibleText(month);
        new org.openqa.selenium.support.ui.Select(expiryYearDropdown)
                .selectByVisibleText(year);

        type(cardHolderNameField, name);
    }

    public void submitPayment() {
        click(payNowButton);
    }
}