package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @FindBy(css = "div.loader")
    private WebElement globalLoader;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    protected void waitForLoaderToDisappear() {
        try {
            wait.until(ExpectedConditions.invisibilityOf(globalLoader));
        } catch (Exception e) {
            // Log it or ignore if it's already gone, preventing test crashes
        }
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
        element.sendKeys(text);
    }

    protected void typeSlowly(WebElement element, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
        el.click();
        el.clear();
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        for (char c : text.toCharArray()) {
            el.sendKeys(String.valueOf(c));
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
    }
}

    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void jsClick(WebElement element) {
        // Still wait for it to be present and active in the background DOM
        wait.until(ExpectedConditions.elementToBeClickable(element));
        
        // Cast the driver to JavascriptExecutor and fire a native browser click
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", element);
    }
}