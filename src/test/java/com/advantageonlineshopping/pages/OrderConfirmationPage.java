package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderConfirmationPage extends BasePage {

    @FindBy(css = "label[translate='thank_you']")
    private WebElement thankYouMessage;

    @FindBy(css = ".order-number")
    private WebElement orderNumber;

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOrderSuccessful() {
        return isDisplayed(thankYouMessage);
    }

    public String getOrderNumber() {
        return getText(orderNumber);
    }
}