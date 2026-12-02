package com.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final String URL = "https://www.saucedemo.com/";

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public void login(String usernameValue, String passwordValue) {
        visible(username).sendKeys(usernameValue);
        visible(password).sendKeys(passwordValue);
        clickable(loginButton).click();
    }

    public boolean isErrorDisplayed() {
        return visible(errorMessage).isDisplayed();
    }
}
