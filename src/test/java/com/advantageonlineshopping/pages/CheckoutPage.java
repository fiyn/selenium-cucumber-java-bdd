package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {

    //Shipping Details
    @FindBy(xpath = "//div[@class='mobileBtnHandler']//button[@id='next_btn']")
    private WebElement nextButton;

    // Payment section - Credit Card
    @FindBy(xpath = "//input[@name='masterCredit']")
    private WebElement creditCardRadio;

    @FindBy(xpath = "//label[normalize-space()='Edit']")
    private WebElement editCreditCardDetails;

    @FindBy(css = "#creditCard")
    private WebElement cardNumberField;

    @FindBy(css = "input[name='cvv_number']")
    private WebElement cvvField;

    @FindBy(xpath = "//select[@name='mmListbox']")
    private WebElement expiryMonthDropdown;

    @FindBy(xpath = "//select[@name='yyyyListbox']")
    private WebElement expiryYearDropdown;

    @FindBy(xpath = "//input[@name='cardholder_name']")
    private WebElement cardHolderNameField;

    @FindBy(xpath = "//button[@id='pay_now_btn_ManualPayment']")
    private WebElement payNowButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterCreditCardDetails(String cardNumber, String cvv,
                                       String month, String year, String name) {
        waitForLoaderToDisappear();
        click(nextButton); 
        
        // wait.until(ExpectedConditions.visibilityOf(creditCardRadio));

        // click(creditCardRadio);

        try {
            if (isDisplayed(editCreditCardDetails)) {
                jsClick(editCreditCardDetails);
            }
        } catch (Exception e) {
            // Proceed if edit button isn't present on screen
        }

        // type(cardNumberField, cardNumber);
        typeSlowly(cardNumberField, cardNumber);

        try { Thread.sleep(500); } catch (InterruptedException ignored) {}

        type(cvvField, cvv);

        // Select expiry month
        wait.until(ExpectedConditions.visibilityOf(expiryMonthDropdown));
        new org.openqa.selenium.support.ui.Select(expiryMonthDropdown)
                .selectByVisibleText(month);

        wait.until(ExpectedConditions.visibilityOf(expiryYearDropdown));
        new org.openqa.selenium.support.ui.Select(expiryYearDropdown)
                .selectByVisibleText(year);

        type(cardHolderNameField, name);
    }

    public void submitPayment() {
        click(payNowButton);
    }
}