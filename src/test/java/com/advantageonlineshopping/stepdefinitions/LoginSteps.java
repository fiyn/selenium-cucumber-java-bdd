package com.advantageonlineshopping.stepdefinitions;

import com.advantageonlineshopping.hooks.Hooks;
import com.advantageonlineshopping.pages.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {
    private final HomePage homePage = new HomePage(Hooks.driver);
    private final LoginPage loginPage = new LoginPage(Hooks.driver);

    @Given("I am on the Advantage Online Shopping login landing page")
    public void iAmOnTheHomepage() {
        // Driver already navigated in Hooks @Before
        assertThat(Hooks.driver.getTitle()).isNotEmpty();
    }

    @When("I click on the user icon")
    public void iClickOnUserIcon() {
        homePage.clickUserIcon();
    }

    @When("I enter valid credentials")
    public void iEnterValidCredentials() throws Exception {
        loginPage.login(
            Hooks.getProperty("username"),
            Hooks.getProperty("password")
        );
    }

    @Then("I should be logged in successfully")
    public void iShouldBeLoggedIn() {
        assertThat(homePage.isUserLoggedIn())
            .as("User should be logged in after entering valid credentials")
            .isTrue();
    }
}
