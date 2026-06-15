package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

    @FindBy(css = "button[ng-click='addToCart()']")
    private WebElement addToCartButton;

    @FindBy(css = ".product-name h1")
    private WebElement productName;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public String getProductName() {
        return getText(productName);
    }
}