package com.example.saucedemo.steps;

import static org.junit.Assert.assertTrue;

import com.example.saucedemo.pages.InventoryPage;
import com.example.saucedemo.pages.LoginPage;
import com.example.saucedemo.support.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("the user is on the SauceDemo login page")
    public void openLoginPage() {
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
    }

    @When("the user logs in with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the inventory page is displayed")
    public void verifyInventoryPage() {
        assertTrue("Inventory page should be displayed", new InventoryPage(DriverManager.getDriver()).isDisplayed());
    }

    @Then("a login error is displayed")
    public void verifyLoginError() {
        assertTrue("Login error should be displayed", loginPage.isErrorDisplayed());
    }
}
