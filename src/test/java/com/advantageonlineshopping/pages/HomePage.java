package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "div.loader")
    private WebElement globalLoader;
    
    @FindBy(xpath = "//a[@id='menuUserLink']")
    private WebElement userIcon;

    @FindBy(xpath = "//span[@id='speakersTxt']")
    private WebElement speakersCategory;

    @FindBy(xpath = "//label[@role='link'][normalize-space()='Sign out']")
    private WebElement logoutButton;

    @FindBy(xpath = "//span[@class='hi-user containMiniTitle ng-binding']")
    private WebElement usernameDisplay;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickUserIcon() {
        click(userIcon);
    }

    public void navigateToSpeakers() {
        click(speakersCategory);
    }

    public void logout() {
        click(usernameDisplay);   // open user dropdown first
        click(logoutButton);
    }

    public boolean isUserLoggedIn() {
        waitForLoaderToDisappear();
        return isDisplayed(usernameDisplay);
    }
}