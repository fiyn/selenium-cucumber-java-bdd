package com.advantageonlineshopping.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(xpath = "//li[@data-ng-mouseenter='enterCart()']")
    private WebElement cartButton;

    @FindBy(xpath = "//button[@id='checkOutButton']")
    private WebElement checkoutButton;

    @FindBy(css = "#shoppingCartLink > span.cart")
    private WebElement cartCountBadge;



    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void proceedToCart() {
        click(cartButton);
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }

    public int getCartItemCount() {
        waitForLoaderToDisappear();
        
        // If it's displayed, parse the text number (e.g. "1"), otherwise it's empty (0)
        if (isDisplayed(cartCountBadge)) {
            return Integer.parseInt(getText(cartCountBadge).trim());
        }
        return 0;
    }

    public boolean isProductInCartTable(String expectedProductName) {
        waitForLoaderToDisappear(); 
        
        // Enforce upper-case matching since this app tends to render text in all-caps
        String upperCaseName = expectedProductName.toUpperCase();
        String dynamicXpath = String.format("//table[contains(@class,'fixedTableEdgeCompatibility')]//label[contains(@class,'productName') and normalize-space()='%s']", upperCaseName);
        
        try {
            WebElement productLabel = driver.findElement(By.xpath(dynamicXpath));
            return isDisplayed(productLabel);
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean hasItems() {
        return isDisplayed(cartCountBadge) && !getText(cartCountBadge).equals("0");
    }
    
}