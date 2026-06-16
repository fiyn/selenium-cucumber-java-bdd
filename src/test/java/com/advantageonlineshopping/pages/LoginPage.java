package com.advantageonlineshopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[@name='username']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@id='sign_in_btn']")
    private WebElement signInButton;

    @FindBy(xpath = "//label[normalize-space()='Username field is required']")
    private WebElement loginUsernameError;

    @FindBy(xpath = "//label[normalize-space()='Password field is required']")
    private WebElement loginPasswordError;

    @FindBy(xpath = "//input[@name='remember_me']")
    private WebElement rememberMeCheckbox;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        // Type credentials safely
        waitForLoaderToDisappear();
        
        type(usernameField, username);
        type(passwordField, password);

        waitForLoaderToDisappear();
        click(rememberMeCheckbox);
        
        // BYPASS THE LOADER: Force the click via JavaScript
        jsClick(signInButton);

        waitForLoaderToDisappear();
    }
}