package com.advantageonlineshopping.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

    @FindBy(xpath = "//button[normalize-space()='ADD TO CART']")
    private WebElement addToCartButton;

    @FindBy(css = "#Description > h1")
    private WebElement productName;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        waitForLoaderToDisappear();
        click(addToCartButton);
    }

    public String getProductName() {
        waitForLoaderToDisappear();
        return getText(productName);
    }

    public boolean isProductHeaderDisplayed(String expectedProductName) {
        // Converts the string to uppercase if the website enforces all-caps rendering
        String upperCaseName = expectedProductName.toUpperCase();
        
        String dynamicXpath = String.format("//h1[contains(@class, 'roboto-regular') and normalize-space()='%s']", upperCaseName);
        WebElement productHeader = driver.findElement(By.xpath(dynamicXpath));
        
        return isDisplayed(productHeader); // Uses your clean BasePage display check!
    }
}