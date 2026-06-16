package com.advantageonlineshopping.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class SpeakersPage extends BasePage {

    @FindBy(css = "img.imgProduct")
    private List<WebElement> productImages;

    @FindBy(css = "div.thumbnail")
    private List<WebElement> productCards;

    public SpeakersPage(WebDriver driver) {
        super(driver);
    }

    public void selectFirstProduct() {
        wait.until(d -> !productImages.isEmpty());
        click(productImages.get(0));
    }

    public void clickProductImageByName(String productName) {
        waitForLoaderToDisappear();
        String dynamicXpath = String.format("//a[normalize-space()='%s']/ancestor::li//img[@class='imgProduct']", productName);
        WebElement targetImage = driver.findElement(By.xpath(dynamicXpath));
        click(targetImage); // Utilizing your awesome updated BasePage click wrapper!
    }
}