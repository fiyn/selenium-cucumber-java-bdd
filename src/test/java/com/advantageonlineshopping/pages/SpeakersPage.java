package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class SpeakersPage extends BasePage {

    @FindBy(css = "div.thumbnail img")
    private List<WebElement> productImages;

    @FindBy(css = "div.thumbnail")
    private List<WebElement> productCards;

    public SpeakersPage(WebDriver driver) {
        super(driver);
    }

    public void selectFirstProduct() {
        wait.until(d -> !productCards.isEmpty());
        click(productCards.get(0));
    }
}