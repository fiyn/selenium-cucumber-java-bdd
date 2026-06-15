package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = "button[ng-click='checkout()']")
    private WebElement checkoutButton;

    @FindBy(css = ".cart-item")
    private WebElement cartItem;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }

    public boolean hasItems() {
        return isDisplayed(cartItem);
    }
}