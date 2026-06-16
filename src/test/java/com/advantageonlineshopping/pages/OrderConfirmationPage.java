package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

public class OrderConfirmationPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(OrderConfirmationPage.class);

    @FindBy(xpath = "//span[@translate='Thank_you_for_buying_with_Advantage']")
    private WebElement successHeader;

    @FindBy(id = "orderNumberLabel")
    private WebElement orderNumber;

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessage() {
        waitForLoaderToDisappear();
        return getText(successHeader);
    }

    public boolean isOrderSuccessful() {
        try {
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(30));
            longWait.until(ExpectedConditions.visibilityOf(successHeader));
            return successHeader.isDisplayed();
        } catch (Exception e) {
            log.error("Order confirmation element not found", e);
            return false;
        }
    }

    public String getOrderNumber() {
        waitForLoaderToDisappear();
        return getText(orderNumber);
    }
}